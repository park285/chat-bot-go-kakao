package openaicompat

import (
	"strings"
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

func TestNewClientRejectsNonPositiveOptions(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		mutate func(*ClientOptions)
	}{
		{name: "Timeout", mutate: func(o *ClientOptions) { o.Timeout = 0 }},
		{name: "DialTimeout", mutate: func(o *ClientOptions) { o.DialTimeout = -time.Second }},
		{name: "ResponseHeaderTimeout", mutate: func(o *ClientOptions) { o.ResponseHeaderTimeout = 0 }},
		{name: "IdleConnTimeout", mutate: func(o *ClientOptions) { o.IdleConnTimeout = 0 }},
		{name: "MaxIdleConns", mutate: func(o *ClientOptions) { o.MaxIdleConns = 0 }},
		{name: "MaxIdleConnsPerHost", mutate: func(o *ClientOptions) { o.MaxIdleConnsPerHost = -1 }},
		{name: "BreakerInterval", mutate: func(o *ClientOptions) { o.BreakerEnabled, o.BreakerInterval = true, 0 }},
		{name: "BreakerOpenTimeout", mutate: func(o *ClientOptions) { o.BreakerEnabled, o.BreakerOpenTimeout = true, 0 }},
		{name: "BreakerFailureCount", mutate: func(o *ClientOptions) { o.BreakerEnabled, o.BreakerFailureCount = true, 0 }},
		{name: "BreakerHalfOpenMax", mutate: func(o *ClientOptions) { o.BreakerEnabled, o.BreakerHalfOpenMax = true, 0 }},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			options := testClientOptions()
			tt.mutate(&options)

			_, err := NewClient("http://proxy.example/v1", "api-key", testModelName, "", &options)
			if err == nil || !strings.Contains(err.Error(), "must be positive: "+tt.name) {
				t.Fatalf("NewClient() error = %v, want rejection of %s", err, tt.name)
			}
		})
	}
}

func TestNewClientIgnoresBreakerValuesWhenBreakerDisabled(t *testing.T) {
	t.Parallel()

	options := testClientOptions()

	options.BreakerInterval, options.BreakerOpenTimeout, options.BreakerFailureCount, options.BreakerHalfOpenMax = 0, 0, 0, 0

	client, err := NewClient("http://proxy.example/v1", "api-key", testModelName, "", &options)
	if err != nil {
		t.Fatalf("NewClient() error = %v, want nil with breaker disabled", err)
	}

	if client.breaker != nil {
		t.Fatal("client.breaker != nil with breaker disabled")
	}
}

func TestNewClientRejectsNilOptions(t *testing.T) {
	t.Parallel()

	if _, err := NewClient("http://proxy.example/v1", "api-key", testModelName, "", nil); err == nil {
		t.Fatal("NewClient() error = nil with nil options")
	}
}

func TestNewTransportHonorsEnvironmentProxy(t *testing.T) {
	t.Parallel()

	options := testClientOptions()
	transport := newTransport(&options)

	if transport.Proxy == nil {
		t.Fatal("transport.Proxy = nil, want http.ProxyFromEnvironment so HTTP(S)_PROXY env vars are honored")
	}
}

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
			wantErr:  "responses model is empty",
		},
		{
			name:     "responses blank api key",
			provider: string(providerOpenAIResponses),
			apiKey:   "  ",
			model:    testModelName,
			wantErr:  "responses api key is empty",
		},
		{
			name:     "responses model checked before api key",
			provider: string(providerOpenAIResponses),
			wantErr:  "responses model is empty",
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

			options := testClientOptions()

			options.Provider = tt.provider

			_, err := NewClient("http://proxy.example/v1", tt.apiKey, tt.model, "", &options)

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
