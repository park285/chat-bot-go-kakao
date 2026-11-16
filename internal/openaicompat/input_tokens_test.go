package openaicompat

import (
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestCountInputTokens(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v1/responses/input_tokens" {
			t.Fatalf("path = %q, want %q", r.URL.Path, "/v1/responses/input_tokens")
		}

		if got := r.Header.Get("Authorization"); !strings.HasPrefix(got, "Bearer ") {
			t.Fatalf("authorization = %q", got)
		}

		body := decodeRequestBody(t, r)
		assertInputTokenRequestBody(t, body)

		writeTestJSONResponse(t, w, `{"object":"response.input_tokens","input_tokens":456}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	got, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
			{Role: messageRoleAssistant, Content: "previous answer"},
			{Role: testRoleUser, Content: "follow-up"},
		},
		CacheKey:       testCacheKey,
		AllowWebSearch: true,
	})
	if err != nil {
		t.Fatalf("CountInputTokens() error = %v", err)
	}

	if got != 456 {
		t.Fatalf("CountInputTokens() = %d, want %d", got, 456)
	}
}

func assertInputTokenRequestBody(t *testing.T, body map[string]any) {
	t.Helper()

	if got := body["model"]; got != testModelName {
		t.Fatalf("model = %#v, want %#v", got, testModelName)
	}

	// /responses/input_tokens는 /responses 전용 인자를 400 unknown_parameter로 거부한다.
	for _, field := range []string{"stream", "temperature", "prompt_cache_key", payloadFieldMaxToolCalls, payloadFieldPromptCacheOpts} {
		if got, ok := body[field]; ok {
			t.Fatalf("%s = %#v, want omitted", field, got)
		}
	}

	if body["tool_choice"] != toolChoiceAuto {
		t.Fatalf("tool_choice = %#v, want %q", body["tool_choice"], toolChoiceAuto)
	}

	input, ok := body["input"].([]any)
	if !ok || len(input) != 4 {
		t.Fatalf("input = %#v, want 4 messages including conversation history", body["input"])
	}

	assertInputTokenTextMessage(t, input[0], messageRoleDeveloper, testLabeledInvariant, "input[0]")
	assertInputTokenTextMessage(t, input[1], testRoleUser, "hi", "input[1]")
	assertInputTokenTextMessage(t, input[2], messageRoleAssistant, "previous answer", "input[2]")
	assertInputTokenTextMessage(t, input[3], testRoleUser, "follow-up", "input[3]")
}

func assertInputTokenTextMessage(t *testing.T, raw any, role, text, label string) {
	t.Helper()

	message, ok := raw.(map[string]any)
	if !ok || message[payloadFieldType] != payloadTypeMessage || message[payloadFieldRole] != role {
		t.Fatalf("%s = %#v, want typed %s message", label, raw, role)
	}

	if role == messageRoleAssistant {
		if message[payloadFieldContent] != text {
			t.Fatalf("%s.content = %#v, want assistant easy message text %q", label, message[payloadFieldContent], text)
		}

		return
	}

	content, ok := message[payloadFieldContent].([]any)
	if !ok || len(content) != 1 {
		t.Fatalf("%s.content = %#v, want one typed text part", label, message[payloadFieldContent])
	}

	part, ok := content[0].(map[string]any)
	if !ok || part[payloadFieldType] != payloadTypeInputText || part["text"] != text {
		t.Fatalf("%s.content[0] = %#v, want input_text %q", label, content[0], text)
	}
}

func TestCountInputTokensEstimatesChatCompletionsProvider(t *testing.T) {
	t.Parallel()

	hits := 0
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits++

		writeTestJSONResponse(t, w, `{"input_tokens":456}`)
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", reasoningEffortLow, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	got, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: testRoleSystem, Content: "시스템"},
			{Role: testRoleUser, Content: "hello"},
		},
		ResponseFormat: &ai.ResponseFormat{
			Name:   "answer",
			Schema: map[string]any{payloadFieldType: "object"},
			Strict: true,
		},
	})
	if err != nil {
		t.Fatalf("CountInputTokens() error = %v", err)
	}

	if got < 64+8+len("시스템")+8+len("hello")+128 {
		t.Fatalf("CountInputTokens() = %d, want conservative estimate", got)
	}

	if hits != 0 {
		t.Fatalf("server hits = %d, want 0", hits)
	}
}

func TestCountInputTokensRejectsOversizedResponseBody(t *testing.T) {
	t.Parallel()

	padding := strings.Repeat("a", 8<<20)
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")

		// 상한을 넘긴 클라이언트가 읽기를 끊으면 이 Write는 reset으로 실패한다. 그게 통과 조건이다.
		if _, err := io.WriteString(w, `{"object":"response.input_tokens","input_tokens":456,"padding":"`+padding+`"}`); err != nil {
			return
		}
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: 10 * time.Second})

	got, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}},
	})
	if !errors.Is(err, ai.ErrResponseOutputTooLarge) {
		t.Fatalf("CountInputTokens() error = %v, want %v", err, ai.ErrResponseOutputTooLarge)
	}

	if got != 0 {
		t.Fatalf("CountInputTokens() = %d, want 0 on oversized body", got)
	}
}

func TestCountInputTokensAcceptsResponseAtSizeLimit(t *testing.T) {
	t.Parallel()

	envelope := `{"object":"response.input_tokens","input_tokens":456,"padding":"%s"}`
	padding := strings.Repeat("a", maxInputTokenResponseBytes-len(fmt.Sprintf(envelope, "")))
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestJSONResponse(t, w, fmt.Sprintf(envelope, padding))
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: 10 * time.Second})

	got, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}},
	})
	if err != nil {
		t.Fatalf("CountInputTokens() error = %v", err)
	}

	if got != 456 {
		t.Fatalf("CountInputTokens() = %d, want %d", got, 456)
	}
}

func TestNewImagesHTTPClientBoundsRequestDuration(t *testing.T) {
	t.Parallel()

	options := testClientOptions()
	client := newImagesHTTPClient(newTransport(&options), 0)

	if client.Timeout <= 0 {
		t.Fatalf("images client Timeout = %v, want a positive absolute bound", client.Timeout)
	}

	if client.Timeout < options.ResponseHeaderTimeout {
		t.Fatalf("images client Timeout = %v, want at least %v for slow image generation", client.Timeout, options.ResponseHeaderTimeout)
	}

	transport, ok := client.Transport.(*http.Transport)
	if !ok {
		t.Fatalf("images client Transport = %T, want *http.Transport", client.Transport)
	}

	if transport.TLSHandshakeTimeout <= 0 || transport.IdleConnTimeout <= 0 {
		t.Fatalf("images transport TLSHandshakeTimeout = %v IdleConnTimeout = %v, want positive",
			transport.TLSHandshakeTimeout, transport.IdleConnTimeout)
	}
}

func TestNewImagesHTTPClientHonorsConfiguredRequestTimeout(t *testing.T) {
	t.Parallel()

	options := testClientOptions()

	configured := newImagesHTTPClient(newTransport(&options), 9*time.Minute)
	if configured.Timeout != 9*time.Minute {
		t.Fatalf("images client Timeout = %v, want the configured 9m to reach the images path", configured.Timeout)
	}

	tightened := newImagesHTTPClient(newTransport(&options), 30*time.Second)
	if tightened.Timeout != minImagesRequestTimeout {
		t.Fatalf("images client Timeout = %v, want the %v floor to survive a shorter general timeout",
			tightened.Timeout, minImagesRequestTimeout)
	}
}

func TestCountInputTokensServerErrorStaysProviderStatus(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusBadGateway)
		writeTestJSONResponse(t, w, `{"error":{"message":"upstream","type":"server_error"}}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	_, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}},
	})
	if err == nil {
		t.Fatal("CountInputTokens() error = nil, want a provider status error")
	}

	if errors.Is(err, ai.ErrInputTokenCountUnsupported) {
		t.Fatalf("CountInputTokens() error = %v, want provider 502 without unsupported wrap", err)
	}

	status, ok := ai.ProviderStatusCode(err)
	if !ok || status != http.StatusBadGateway {
		t.Fatalf("ProviderStatusCode() = (%d, %t), want (%d, true)", status, ok, http.StatusBadGateway)
	}
}

func TestCountInputTokensErrorBodyUsesProviderErrorBodyLimit(t *testing.T) {
	t.Parallel()

	envelope := `{"error":{"message":"%s","type":"invalid_request_error","code":"unknown_parameter","param":"temperature"}}`
	paddingAtLimit := maxProviderErrorBodyBytes - len(fmt.Sprintf(envelope, ""))

	tests := []struct {
		name     string
		padding  int
		wantCode string
	}{
		{name: "at limit", padding: paddingAtLimit, wantCode: "unknown_parameter"},
		{name: "over limit", padding: paddingAtLimit + 1, wantCode: ""},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				w.WriteHeader(http.StatusBadRequest)
				writeTestJSONResponse(t, w, fmt.Sprintf(envelope, strings.Repeat("a", tt.padding)))
			}))
			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

			_, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{
				Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}},
			})
			if !errors.Is(err, ai.ErrInputTokenCountUnsupported) || !ai.IsProviderStatus(err, http.StatusBadRequest) {
				t.Fatalf("CountInputTokens() error = %v, want unsupported provider status 400", err)
			}

			if got := ai.ProviderErrorCode(err); got != tt.wantCode {
				t.Fatalf("ProviderErrorCode() = %q, want %q", got, tt.wantCode)
			}
		})
	}
}
