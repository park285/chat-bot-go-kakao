package cliproxy

import (
	"testing"
	"time"
)

func TestNormalizeBaseURL(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		input   string
		wantURL string
	}{
		{name: "blank url stays blank", input: "   ", wantURL: ""},
		{name: "append version suffix", input: " http://proxy.example ", wantURL: "http://proxy.example/v1"},
		{name: "trim trailing slash", input: "http://proxy.example/", wantURL: "http://proxy.example/v1"},
		{name: "keep existing version suffix", input: "http://proxy.example/v1", wantURL: "http://proxy.example/v1"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := normalizeBaseURL(tt.input); got != tt.wantURL {
				t.Fatalf("normalizeBaseURL() = %q, want %q", got, tt.wantURL)
			}
		})
	}
}

func TestNewClientAutoDetectsGoogleChatProviderFromBaseURL(t *testing.T) {
	t.Parallel()

	client := NewClient(" https://generativelanguage.googleapis.com/v1beta/openai/ ", "api-key", "gemini-test", "", 0.2, &ClientOptions{})
	if client == nil || client.openai == nil {
		t.Fatal("NewClient() returned nil client")
	}

	if client.provider != providerGoogleChatCompletions {
		t.Fatalf("provider = %q, want %q", client.provider, providerGoogleChatCompletions)
	}

	if client.baseURL != "https://generativelanguage.googleapis.com/v1beta/openai" {
		t.Fatalf("baseURL = %q, want trimmed google openai endpoint", client.baseURL)
	}
}

func TestNewClientAutoDetectsMoonshotChatProviderFromBaseURL(t *testing.T) {
	t.Parallel()

	client := NewClient(" https://api.moonshot.ai/ ", "api-key", "kimi-k2.6", "", 0.2, &ClientOptions{})
	if client == nil || client.openai == nil {
		t.Fatal("NewClient() returned nil client")
	}

	if client.provider != providerMoonshotChatCompletions {
		t.Fatalf("provider = %q, want %q", client.provider, providerMoonshotChatCompletions)
	}

	if client.baseURL != "https://api.moonshot.ai/v1" {
		t.Fatalf("baseURL = %q, want %q", client.baseURL, "https://api.moonshot.ai/v1")
	}
}

func TestNewClientTrimsModelAndUsesDefaultTimeout(t *testing.T) {
	t.Parallel()

	client := NewClient("http://proxy.example", "api-key", " model-name ", " medium ", 0.2, &ClientOptions{})
	if client == nil || client.openai == nil {
		t.Fatal("NewClient() returned nil client")
	}

	if client.defaultModel != "model-name" {
		t.Fatalf("defaultModel = %q, want %q", client.defaultModel, "model-name")
	}

	if client.reasoningEffort != "medium" {
		t.Fatalf("reasoningEffort = %q, want %q", client.reasoningEffort, "medium")
	}

	if client.temperature != 1.0 {
		t.Fatalf("temperature = %v, want %v", client.temperature, 1.0)
	}

	timeoutClient := NewClient("http://proxy.example", "api-key", "model", "", 0, &ClientOptions{Timeout: 3 * time.Second})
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
