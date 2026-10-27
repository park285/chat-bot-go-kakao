package openaicompat

import (
	"testing"
	"time"
)

func TestNewClientTrimsModelAndUsesDefaultTimeout(t *testing.T) {
	t.Parallel()

	client := newTestClient(t, "http://proxy.example/v1", "api-key", " model-name ", " medium ", &ClientOptions{})
	if client == nil || client.openai == nil {
		t.Fatal("NewClient() returned nil client")
	}

	if client.defaultModel != "model-name" {
		t.Fatalf("defaultModel = %q, want %q", client.defaultModel, "model-name")
	}

	if client.reasoningEffort != "medium" {
		t.Fatalf("reasoningEffort = %q, want %q", client.reasoningEffort, "medium")
	}

	timeoutClient := newTestClient(t, "http://proxy.example/v1", "api-key", "model", "", &ClientOptions{Timeout: 3 * time.Second})
	if timeoutClient == nil || timeoutClient.openai == nil {
		t.Fatal("NewClient() with timeout returned nil client")
	}
}

func TestWithDefaultClientOptions(t *testing.T) {
	t.Parallel()

	got := withDefaultClientOptions(&ClientOptions{})

	if got.Timeout != time.Minute {
		t.Fatalf("Timeout = %v, want %v", got.Timeout, time.Minute)
	}

	if got.DialTimeout != 3*time.Second {
		t.Fatalf("DialTimeout = %v, want %v", got.DialTimeout, 3*time.Second)
	}

	if got.ResponseHeaderTimeout != DefaultResponseHeaderTimeout {
		t.Fatalf("ResponseHeaderTimeout = %v, want %v", got.ResponseHeaderTimeout, DefaultResponseHeaderTimeout)
	}

	if got.IdleConnTimeout != 90*time.Second {
		t.Fatalf("IdleConnTimeout = %v, want %v", got.IdleConnTimeout, 90*time.Second)
	}

	if got.MaxIdleConns != 20 {
		t.Fatalf("MaxIdleConns = %d, want %d", got.MaxIdleConns, 20)
	}

	if got.MaxIdleConnsPerHost != 20 {
		t.Fatalf("MaxIdleConnsPerHost = %d, want %d", got.MaxIdleConnsPerHost, 20)
	}

	if got.BreakerInterval != time.Minute {
		t.Fatalf("BreakerInterval = %v, want %v", got.BreakerInterval, time.Minute)
	}

	if got.BreakerOpenTimeout != 30*time.Second {
		t.Fatalf("BreakerOpenTimeout = %v, want %v", got.BreakerOpenTimeout, 30*time.Second)
	}

	if got.BreakerFailureCount != 5 {
		t.Fatalf("BreakerFailureCount = %d, want %d", got.BreakerFailureCount, 5)
	}

	if got.BreakerHalfOpenMax != 1 {
		t.Fatalf("BreakerHalfOpenMax = %d, want %d", got.BreakerHalfOpenMax, 1)
	}
}

func TestWithDefaultClientOptionsPreservesExplicitValues(t *testing.T) {
	t.Parallel()

	want := ClientOptions{
		Timeout:               11 * time.Second,
		DialTimeout:           4 * time.Second,
		ResponseHeaderTimeout: 6 * time.Second,
		IdleConnTimeout:       99 * time.Second,
		MaxIdleConns:          7,
		MaxIdleConnsPerHost:   3,
		BreakerInterval:       2 * time.Minute,
		BreakerOpenTimeout:    40 * time.Second,
		BreakerFailureCount:   9,
		BreakerHalfOpenMax:    2,
	}

	got := withDefaultClientOptions(&want)

	if got != want {
		t.Fatalf("withDefaultClientOptions() = %#v, want %#v", got, want)
	}
}

func TestNewTransportHonorsEnvironmentProxy(t *testing.T) {
	t.Parallel()

	transport := newTransport(nil)

	if transport.Proxy == nil {
		t.Fatal("transport.Proxy = nil, want http.ProxyFromEnvironment so HTTP(S)_PROXY env vars are honored")
	}
}

// 기동 거부 조건과 오류 문구는 운영 로그 검색어이므로 검증 구현을 바꿔도 그대로 유지되어야 한다.
func TestNewClientResponsesPresetValidation(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		provider string
		apiKey   string
		model    string
		wantErr  string
	}{
		{name: "responses ready", provider: string(providerOpenAIResponses), apiKey: "api-key", model: testModelName},
		{
			name:     "responses blank model",
			provider: string(providerOpenAIResponses),
			apiKey:   "api-key",
			model:    "  ",
			wantErr:  "create responses preset client: openaipreset: model is empty",
		},
		{
			name:     "responses blank api key",
			provider: string(providerOpenAIResponses),
			apiKey:   "  ",
			model:    testModelName,
			wantErr:  "create responses preset client: open AI compatible JSON generator: llm: openai-compatible api key is empty",
		},
		{
			name:     "responses model checked before api key",
			provider: string(providerOpenAIResponses),
			wantErr:  "create responses preset client: openaipreset: model is empty",
		},
		{name: "chat completions provider skips responses checks", provider: string(providerDeepSeekChatCompletions)},
		{
			name:    "empty provider",
			apiKey:  "api-key",
			model:   testModelName,
			wantErr: `unsupported direct API provider ""`,
		},
		{
			name:     "unsupported provider",
			provider: "anthropic_messages",
			apiKey:   "api-key",
			model:    testModelName,
			wantErr:  `unsupported direct API provider "anthropic_messages"`,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			_, err := NewClient("http://proxy.example/v1", tt.apiKey, tt.model, "", &ClientOptions{Provider: tt.provider})

			if tt.wantErr == "" {
				if err != nil {
					t.Fatalf("NewClient() error = %v, want nil", err)
				}

				return
			}

			if err == nil || err.Error() != tt.wantErr {
				t.Fatalf("NewClient() error = %v, want %q", err, tt.wantErr)
			}
		})
	}
}
