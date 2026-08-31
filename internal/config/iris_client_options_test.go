package config

import "testing"

func TestIrisClientOptionsSkipsH3DialGuardForHTTP1LoopbackDiagnostics(t *testing.T) {
	t.Parallel()

	cfg := &Config{
		IrisTransport: protocolHTTP1,
		IrisBaseURL:   "http://127.0.0.1:3000",
	}

	if _, err := IrisClientOptions(t.Context(), cfg, nil, ""); err != nil {
		t.Fatalf("IrisClientOptions() error = %v", err)
	}
}

func TestIrisClientOptionsRetainsHTTPSBoundaryForH3DialGuard(t *testing.T) {
	t.Parallel()

	cfg := &Config{
		IrisTransport: "h3",
		IrisBaseURL:   "http://127.0.0.1:3001",
	}

	if _, err := IrisClientOptions(t.Context(), cfg, nil, ""); err == nil {
		t.Fatal("IrisClientOptions() error = nil, want H3 HTTPS rejection")
	}
}
