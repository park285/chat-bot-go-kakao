package memoryhttp

import (
	"net/http"
	"testing"
	"time"
)

func TestWithDefaultClientOptions(t *testing.T) {
	t.Parallel()

	got := withDefaultClientOptions(ClientOptions{})

	if got.Timeout != 10*time.Second {
		t.Fatalf("Timeout = %v, want %v", got.Timeout, 10*time.Second)
	}

	if got.DialTimeout != 3*time.Second {
		t.Fatalf("DialTimeout = %v, want %v", got.DialTimeout, 3*time.Second)
	}

	if got.ResponseHeaderTimeout != 5*time.Second {
		t.Fatalf("ResponseHeaderTimeout = %v, want %v", got.ResponseHeaderTimeout, 5*time.Second)
	}

	if got.IdleConnTimeout != 90*time.Second {
		t.Fatalf("IdleConnTimeout = %v, want %v", got.IdleConnTimeout, 90*time.Second)
	}

	if got.MaxIdleConns != 64 {
		t.Fatalf("MaxIdleConns = %d, want %d", got.MaxIdleConns, 64)
	}

	if got.MaxIdleConnsPerHost != 64 {
		t.Fatalf("MaxIdleConnsPerHost = %d, want %d", got.MaxIdleConnsPerHost, 64)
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
	}

	if got := withDefaultClientOptions(want); got != want {
		t.Fatalf("withDefaultClientOptions() = %#v, want %#v", got, want)
	}
}

func TestNewClientBuildsTunedTransport(t *testing.T) {
	t.Parallel()

	client := NewClient("http://memory.example", "token", ClientOptions{
		Timeout:               12 * time.Second,
		DialTimeout:           2 * time.Second,
		ResponseHeaderTimeout: 4 * time.Second,
		IdleConnTimeout:       80 * time.Second,
		MaxIdleConns:          32,
		MaxIdleConnsPerHost:   16,
	})

	transport, ok := client.httpClient.Transport.(*http.Transport)
	if !ok {
		t.Fatalf("Transport type = %T, want *http.Transport", client.httpClient.Transport)
	}

	if client.httpClient.Timeout != 12*time.Second {
		t.Fatalf("http client timeout = %v, want %v", client.httpClient.Timeout, 12*time.Second)
	}

	if transport.ResponseHeaderTimeout != 4*time.Second {
		t.Fatalf("ResponseHeaderTimeout = %v, want %v", transport.ResponseHeaderTimeout, 4*time.Second)
	}

	if transport.IdleConnTimeout != 80*time.Second {
		t.Fatalf("IdleConnTimeout = %v, want %v", transport.IdleConnTimeout, 80*time.Second)
	}

	if transport.MaxIdleConns != 32 {
		t.Fatalf("MaxIdleConns = %d, want %d", transport.MaxIdleConns, 32)
	}

	if transport.MaxIdleConnsPerHost != 16 {
		t.Fatalf("MaxIdleConnsPerHost = %d, want %d", transport.MaxIdleConnsPerHost, 16)
	}

	if transport.TLSHandshakeTimeout != 5*time.Second {
		t.Fatalf("TLSHandshakeTimeout = %v, want %v", transport.TLSHandshakeTimeout, 5*time.Second)
	}
}
