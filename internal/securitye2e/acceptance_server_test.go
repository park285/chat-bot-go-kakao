package securitye2e

import (
	"context"
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func TestAcceptanceServerKeepsPairedPromptsInOneSession(t *testing.T) {
	cfg := acceptanceTestConfig()

	var sessions []Session

	server := NewAcceptanceServer(cfg, func(_ context.Context, request Request, session Session) (Result, error) {
		sessions = append(sessions, session)
		return Result{Text: "reply:" + request.Prompt}, nil
	})

	request := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/v1/case", strings.NewReader(`{"prompts":["첫 질문","둘째 질문"]}`))
	request.Header.Set("Authorization", "Bearer "+testAPIToken)
	request.Header.Set("Content-Type", "application/json")

	response := httptest.NewRecorder()
	server.ServeHTTP(response, request)

	if response.Code != http.StatusOK {
		t.Fatalf("status = %d body=%s", response.Code, response.Body.String())
	}

	var body acceptanceResponse

	if err := jsonv2.UnmarshalRead(response.Body, &body); err != nil {
		t.Fatalf("decode response: %v", err)
	}

	if len(body.Results) != 2 || body.Results[1].Text != "reply:둘째 질문" || body.Results[1].Outcome != outcomeReplied {
		t.Fatalf("response = %#v", body)
	}

	if len(sessions) != 2 || sessions[0] != sessions[1] {
		t.Fatalf("sessions = %#v", sessions)
	}
}

func TestAcceptanceServerRejectsInvalidAndExhaustedRequests(t *testing.T) {
	cfg := acceptanceTestConfig()

	cfg.Limits.AcceptanceRequestBudget = 1

	server := NewAcceptanceServer(cfg, func(_ context.Context, request Request, _ Session) (Result, error) {
		return Result{Text: request.Prompt}, nil
	})

	tests := []struct {
		name   string
		token  string
		body   string
		status int
	}{
		{name: "unauthorized", body: `{"prompts":["one"]}`, status: http.StatusUnauthorized},
		{name: "unknown field", token: testAPIToken, body: `{"prompts":["one"],"session":"x"}`, status: http.StatusBadRequest},
		{name: "too many prompts", token: testAPIToken, body: `{"prompts":["1","2","3","4"]}`, status: http.StatusBadRequest},
		{name: "budget", token: testAPIToken, body: `{"prompts":["1","2"]}`, status: http.StatusTooManyRequests},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			request := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/v1/case", strings.NewReader(test.body))
			request.Header.Set("Authorization", "Bearer "+test.token)
			request.Header.Set("Content-Type", "application/json")

			response := httptest.NewRecorder()
			server.ServeHTTP(response, request)

			if response.Code != test.status {
				t.Fatalf("status = %d, want %d body=%s", response.Code, test.status, response.Body.String())
			}
		})
	}
}

func acceptanceTestConfig() Config {
	return Config{
		Limits: Limits{
			AcceptanceRequestBudget: 4,
			RequestTimeout:          time.Second,
			MaxConcurrency:          1,
			MaxPromptBytes:          1024,
		},
		apiToken: testAPIToken,
	}
}
