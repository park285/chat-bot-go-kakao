package app

import (
	"encoding/base64"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newCLIProxyImageGenerationServer(t *testing.T) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v1/responses" {
			t.Fatalf("path = %q, want /v1/responses", r.URL.Path)
		}

		_ = decodeJSONRequestBody(t, r)
		writeCLIProxyImageSSE(t, w, "gpt-test", "aGVsbG8=")
	}))
}

func newIMA2ImageServerForAppTest(t *testing.T, wantPrompt string, fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		wantPrompt = withVisibleTextContract(wantPrompt)
		if promptText != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", promptText, wantPrompt)
		}
	}, fail)
}

func newIMA2ImageServerWithPromptCheck(t *testing.T, checkPrompt func(*testing.T, string), fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageServerWithRequestCheck(t, func(t *testing.T, body map[string]any) {
		t.Helper()

		promptText, ok := body["prompt"].(string)
		if !ok {
			t.Fatalf("prompt = %#v, want string", body["prompt"])
		}

		if checkPrompt != nil {
			checkPrompt(t, promptText)
		}
	}, fail)
}

func newIMA2ImageServerWithRequestCheck(t *testing.T, checkBody func(*testing.T, map[string]any), fail bool) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)
		if r.URL.Path != "/api/generate" {
			t.Fatalf("path = %q, want /api/generate", r.URL.Path)
		}

		if checkBody != nil {
			checkBody(t, body)
		}

		if got := body["provider"]; got != "oauth" {
			t.Fatalf("provider = %#v, want oauth", got)
		}

		w.Header().Set("Content-Type", "application/json")

		if fail {
			http.Error(w, "ima2 failed", http.StatusInternalServerError)

			return
		}

		if _, err := w.Write([]byte(`{"image":"data:image/png;base64,` + appTestTinyPNGBase64 + `"}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}
	}))
}

func newIMA2SafetyRefusalServerForAppTest(t *testing.T, wantPrompt string) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)
		if r.URL.Path != "/api/generate" {
			t.Fatalf("path = %q, want /api/generate", r.URL.Path)
		}

		wantPrompt = withVisibleTextContract(wantPrompt)
		if got := body["prompt"]; got != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", got, wantPrompt)
		}

		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusUnprocessableEntity)

		if _, err := w.Write([]byte(`{"error":"Content generation refused after retries","code":"SAFETY_REFUSAL","status":422}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}
	}))
}

func newIMA2ImageEditServerForAppTest(t *testing.T, wantPrompt string, wantImage []byte, wantMIMEType string, fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageEditServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		wantPrompt = withVisibleTextContract(wantPrompt)
		if promptText != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", promptText, wantPrompt)
		}
	}, wantImage, wantMIMEType, fail)
}

func newIMA2ImageEditServerWithPromptCheck(t *testing.T, checkPrompt func(*testing.T, string), wantImage []byte, wantMIMEType string, fail bool) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)

		assertIMA2EditRequestBody(t, r, body, checkPrompt, wantImage, wantMIMEType)
		writeIMA2EditResponse(t, w, fail)
	}))
}

func assertIMA2EditRequestBody(t *testing.T, r *http.Request, body map[string]any, checkPrompt func(*testing.T, string), wantImage []byte, wantMIMEType string) {
	t.Helper()

	if r.URL.Path != "/api/edit" {
		t.Fatalf("path = %q, want /api/edit", r.URL.Path)
	}

	promptText, ok := body["prompt"].(string)
	if !ok {
		t.Fatalf("prompt = %#v, want string", body["prompt"])
	}

	if checkPrompt != nil {
		checkPrompt(t, promptText)
	}

	if _, exists := body["input_fidelity"]; exists {
		t.Fatalf("input_fidelity = %#v, want omitted for ima2 edit", body["input_fidelity"])
	}

	wantImageURL := "data:" + wantMIMEType + ";base64," + base64.StdEncoding.EncodeToString(wantImage)
	if got := body["image"]; got != wantImageURL {
		t.Fatalf("image = %#v, want %q", got, wantImageURL)
	}
}

func writeIMA2EditResponse(t *testing.T, w http.ResponseWriter, fail bool) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	if fail {
		w.WriteHeader(http.StatusUnprocessableEntity)

		if _, err := w.Write([]byte(`{"error":"Content generation refused after retries","code":"SAFETY_REFUSAL","status":422}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}

		return
	}

	if _, err := w.Write([]byte(`{"image":"data:image/png;base64,` + appTestTinyPNGBase64 + `"}`)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}
}

type imageServerStep struct {
	check   func(t *testing.T, body map[string]any)
	respond func(t *testing.T, w http.ResponseWriter)
}

func newSequentialImageServer(t *testing.T, steps []imageServerStep) *httptest.Server {
	t.Helper()

	var reqCount atomic.Int32

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)

		index := int(reqCount.Add(1)) - 1
		if index < 0 || index >= len(steps) {
			t.Fatalf("unexpected request count = %d", reqCount.Load())
		}

		step := steps[index]
		step.check(t, body)
		step.respond(t, w)
	}))
}

func newCLIProxyImageRuntimeTestSetup(serverURL string) (*config.Config, *cliproxy.Client) {
	cfg := &config.Config{
		CLIProxyConfig: config.CLIProxyConfig{
			CLIProxyBaseURL:               serverURL,
			CLIProxyAPIKey:                "proxy-key",
			CLIProxyModel:                 "gpt-test",
			CLIProxyTimeout:               time.Second,
			CLIProxyDialTimeout:           time.Second,
			CLIProxyResponseHeaderTimeout: time.Second,
			CLIProxyIdleConnTimeout:       90 * time.Second,
			CLIProxyMaxIdleConns:          10,
			CLIProxyMaxIdleConnsPerHost:   10,
			CLIProxyBreakerEnabled:        false,
		},
	}

	return cfg, newCLIProxyImageRuntimeTestClient(cfg)
}
