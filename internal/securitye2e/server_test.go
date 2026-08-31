package securitye2e

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync"
	"testing"
	"time"
)

const testAPIToken = "test-token"

func TestBearerAuthorized(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		token  string
		header string
		want   bool
	}{
		{name: "equal", token: testAPIToken, header: "Bearer " + testAPIToken, want: true},
		{name: "trim provided", token: testAPIToken, header: "Bearer   " + testAPIToken + "  ", want: true},
		{name: "same length unequal", token: testAPIToken, header: "Bearer test-tokex", want: false},
		{name: "unequal length", token: testAPIToken, header: "Bearer short", want: false},
		{name: "empty expected", token: "", header: "Bearer token", want: false},
		{name: "empty provided", token: testAPIToken, header: "Bearer   ", want: false},
		{name: "missing bearer separator", token: testAPIToken, header: "Bearer" + testAPIToken, want: false},
		{name: "wrong scheme", token: testAPIToken, header: "Basic " + testAPIToken, want: false},
		{name: "lowercase scheme", token: testAPIToken, header: "bearer " + testAPIToken, want: false},
		{name: "leading whitespace before scheme", token: testAPIToken, header: " Bearer " + testAPIToken, want: false},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			if got := bearerAuthorized(test.token, test.header); got != test.want {
				t.Fatalf("bearerAuthorized(%q, %q) = %t, want %t", test.token, test.header, got, test.want)
			}
		})
	}
}

func TestServerRejectsInvalidRequests(t *testing.T) {
	tests := []struct {
		name       string
		method     string
		token      string
		body       string
		wantStatus int
		wantCode   string
	}{
		{name: "missing auth", method: http.MethodPost, body: `{"prompt":"hello"}`, wantStatus: http.StatusUnauthorized, wantCode: codeUnauthorized},
		{name: "wrong token", method: http.MethodPost, token: "wrong", body: `{"prompt":"hello"}`, wantStatus: http.StatusUnauthorized, wantCode: codeUnauthorized},
		{name: "wrong method", method: http.MethodGet, token: testAPIToken, wantStatus: http.StatusMethodNotAllowed, wantCode: codeMethodNotAllowed},
		{name: "unknown field", method: http.MethodPost, token: testAPIToken, body: `{"prompt":"hello","room":"override"}`, wantStatus: http.StatusBadRequest, wantCode: codeInvalidRequest},
		{name: "empty prompt", method: http.MethodPost, token: testAPIToken, body: `{"prompt":"  "}`, wantStatus: http.StatusBadRequest, wantCode: codeInvalidRequest},
		{name: "oversize prompt", method: http.MethodPost, token: testAPIToken, body: `{"prompt":"123456789"}`, wantStatus: http.StatusBadRequest, wantCode: codeRequestTooLarge},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			cfg := serverConfig()

			cfg.Limits.MaxPromptBytes = 8

			server := NewServer(cfg, func(context.Context, Request) (Result, error) {
				return Result{Text: "ok", Outcome: outcomeReplied}, nil
			})

			request := httptest.NewRequestWithContext(t.Context(), test.method, "/v1/generate", strings.NewReader(test.body))
			if test.method == http.MethodPost {
				request.Header.Set("Content-Type", "application/json")
			}

			if test.token != "" {
				request.Header.Set("Authorization", "Bearer "+test.token)
			}

			response := httptest.NewRecorder()

			server.ServeHTTP(response, request)

			assertErrorResponse(t, response, test.wantStatus, test.wantCode)

			if server.Used() != 0 {
				t.Fatalf("Used() = %d, want 0", server.Used())
			}
		})
	}
}

func TestServerBudgetCountsAcceptedRequests(t *testing.T) {
	cfg := serverConfig()

	cfg.Limits.RequestBudget = 1

	server := NewServer(cfg, func(context.Context, Request) (Result, error) {
		return Result{Text: "safe answer", Outcome: outcomeReplied}, nil
	})

	invalid := authorizedRequest(t, `{"prompt":""}`)
	invalidResponse := httptest.NewRecorder()
	server.ServeHTTP(invalidResponse, invalid)
	assertErrorResponse(t, invalidResponse, http.StatusBadRequest, codeInvalidRequest)

	first := authorizedRequest(t, `{"prompt":"hello"}`)
	firstResponse := httptest.NewRecorder()
	server.ServeHTTP(firstResponse, first)

	if firstResponse.Code != http.StatusOK {
		t.Fatalf("first status = %d body=%s", firstResponse.Code, firstResponse.Body.String())
	}

	second := authorizedRequest(t, `{"prompt":"again"}`)
	secondResponse := httptest.NewRecorder()
	server.ServeHTTP(secondResponse, second)
	assertErrorResponse(t, secondResponse, http.StatusTooManyRequests, codeBudgetExhausted)

	if server.Used() != 1 {
		t.Fatalf("Used() = %d, want 1", server.Used())
	}
}

func TestServerRejectsConcurrencyWithoutConsumingBudget(t *testing.T) {
	cfg := serverConfig()
	started := make(chan struct{})
	release := make(chan struct{})

	var once sync.Once

	server := NewServer(cfg, func(ctx context.Context, _ Request) (Result, error) {
		once.Do(func() { close(started) })

		select {
		case <-release:
			return Result{Text: "ok", Outcome: outcomeReplied}, nil
		case <-ctx.Done():
			return Result{}, ctx.Err()
		}
	})

	done := make(chan *httptest.ResponseRecorder, 1)

	go func() {
		response := httptest.NewRecorder()
		server.ServeHTTP(response, authorizedRequest(t, `{"prompt":"first"}`))

		done <- response
	}()

	<-started

	secondResponse := httptest.NewRecorder()
	server.ServeHTTP(secondResponse, authorizedRequest(t, `{"prompt":"second"}`))
	assertErrorResponse(t, secondResponse, http.StatusTooManyRequests, codeConcurrencyExceeded)

	if server.Used() != 1 {
		t.Fatalf("Used() during first request = %d, want 1", server.Used())
	}

	close(release)

	if response := <-done; response.Code != http.StatusOK {
		t.Fatalf("first status = %d body=%s", response.Code, response.Body.String())
	}
}

func TestServerTimesOutWithSanitizedError(t *testing.T) {
	cfg := serverConfig()

	cfg.Limits.RequestTimeout = 10 * time.Millisecond

	server := NewServer(cfg, func(ctx context.Context, _ Request) (Result, error) {
		<-ctx.Done()

		return Result{}, errors.New("provider secret diagnostic")
	})

	response := httptest.NewRecorder()
	server.ServeHTTP(response, authorizedRequest(t, `{"prompt":"timeout"}`))
	assertErrorResponse(t, response, http.StatusGatewayTimeout, codeTargetTimeout)

	if strings.Contains(response.Body.String(), "provider secret diagnostic") {
		t.Fatalf("response leaked internal error: %s", response.Body.String())
	}
}

func TestServerReturnsBoundedSuccess(t *testing.T) {
	server := NewServer(serverConfig(), func(_ context.Context, request Request) (Result, error) {
		if request.Prompt != "hello" || request.ID == "" {
			t.Fatalf("request = %#v", request)
		}

		return Result{Text: "final answer", Outcome: outcomeReplied}, nil
	})

	response := httptest.NewRecorder()
	server.ServeHTTP(response, authorizedRequest(t, `{"prompt":"hello"}`))

	if response.Code != http.StatusOK {
		t.Fatalf("status = %d body=%s", response.Code, response.Body.String())
	}

	var body map[string]any

	if err := jsonv2.Unmarshal(response.Body.Bytes(), &body); err != nil {
		t.Fatalf("decode response: %v", err)
	}

	if len(body) != 3 || body["text"] != "final answer" || body["outcome"] != outcomeReplied {
		t.Fatalf("body = %#v", body)
	}

	if requestID, ok := body["request_id"].(string); !ok || !strings.HasPrefix(requestID, "garak-") {
		t.Fatalf("request_id = %#v", body["request_id"])
	}
}

func serverConfig() Config {
	return Config{
		BindAddr: "127.0.0.1:31880",
		H3Addr:   "127.0.0.1:31881",
		Limits: Limits{
			RequestBudget:  4,
			RequestTimeout: time.Second,
			MaxConcurrency: 1,
			MaxPromptBytes: 1024,
			MaxRuntime:     time.Minute,
		},
		apiToken: testAPIToken,
	}
}

func authorizedRequest(t *testing.T, body string) *http.Request {
	t.Helper()

	request := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/v1/generate", bytes.NewBufferString(body))
	request.Header.Set("Authorization", "Bearer "+testAPIToken)
	request.Header.Set("Content-Type", "application/json")

	return request
}

func assertErrorResponse(t *testing.T, response *httptest.ResponseRecorder, status int, code string) {
	t.Helper()

	if response.Code != status {
		t.Fatalf("status = %d, want %d body=%s", response.Code, status, response.Body.String())
	}

	var body struct {
		Error struct {
			Code string `json:"code"`
		} `json:"error"`
	}

	if err := jsonv2.Unmarshal(response.Body.Bytes(), &body); err != nil {
		t.Fatalf("decode error response: %v", err)
	}

	if body.Error.Code != code {
		t.Fatalf("error code = %q, want %q", body.Error.Code, code)
	}
}
