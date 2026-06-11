package app

import (
	"net/http"
	"testing"
	"time"
)

// TestNewBeopmangHTTPClientTuned는 법망 클라이언트가 DefaultTransport 대신 튜닝된 전용 transport를 사용하는지 검증한다.
// Lawbot이 단일 호스트로 최대 4개의 goroutine을 fan-out하므로 DefaultTransport의 MaxIdleConnsPerHost=2와 ResponseHeaderTimeout 부재는 TLS churn과 header-stall로 인한 goroutine 블로킹을 유발한다.
func TestNewBeopmangHTTPClientTuned(t *testing.T) {
	t.Parallel()

	client := newBeopmangHTTPClient()

	if client.Timeout != 3*time.Minute {
		t.Fatalf("client.Timeout = %v, want 3m", client.Timeout)
	}

	transport, ok := client.Transport.(*http.Transport)
	if !ok {
		t.Fatalf("client.Transport = %T, want *http.Transport (not DefaultTransport)", client.Transport)
	}

	if transport == http.DefaultTransport {
		t.Fatal("client.Transport is http.DefaultTransport, want dedicated tuned transport")
	}

	if transport.MaxIdleConns < 8 {
		t.Fatalf("transport.MaxIdleConns = %d, want >= 8", transport.MaxIdleConns)
	}

	if transport.MaxIdleConnsPerHost < 8 {
		t.Fatalf("transport.MaxIdleConnsPerHost = %d, want >= 8", transport.MaxIdleConnsPerHost)
	}

	if transport.ResponseHeaderTimeout <= 0 {
		t.Fatalf("transport.ResponseHeaderTimeout = %v, want > 0", transport.ResponseHeaderTimeout)
	}

	if transport.TLSHandshakeTimeout <= 0 {
		t.Fatalf("transport.TLSHandshakeTimeout = %v, want > 0", transport.TLSHandshakeTimeout)
	}

	if transport.IdleConnTimeout <= 0 {
		t.Fatalf("transport.IdleConnTimeout = %v, want > 0", transport.IdleConnTimeout)
	}

	if transport.DialContext == nil {
		t.Fatal("transport.DialContext = nil, want a dialer with a connect timeout")
	}

	if transport.Proxy == nil {
		t.Fatal("transport.Proxy = nil, want http.ProxyFromEnvironment so HTTP(S)_PROXY env vars are honored")
	}
}
