package config

import (
	"bytes"
	"context"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
)

func TestIrisClientOptionsPreserveExtraOptionsForHTTP1Probe(t *testing.T) {
	for _, status := range []int{http.StatusOK, http.StatusServiceUnavailable} {
		t.Run(http.StatusText(status), func(t *testing.T) {
			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				w.WriteHeader(status)
			}))
			t.Cleanup(server.Close)

			cfg := &IrisClientConfig{IrisBaseURL: "http://127.0.0.1:1", IrisTransport: iris.TransportHTTP1, IrisBotToken: "fixture-token"}

			options, err := cfg.ClientOptions(t.Context(), nil, iris.WithBaseURL(server.URL))
			if err != nil {
				t.Fatal(err)
			}

			client, err := iris.NewClient(options...)
			if err != nil {
				t.Fatal(err)
			}

			err = client.Ping(t.Context())
			if (err == nil) != (status == http.StatusOK) {
				t.Errorf("Ping status %d: %v", status, err)
			}

			if err := client.Close(); err != nil {
				t.Fatal(err)
			}
		})
	}
}

func TestIrisClientOptionsSkipsH3DialGuardForHTTP1LoopbackDiagnostics(t *testing.T) {
	t.Parallel()

	cfg := &IrisClientConfig{
		IrisTransport: "http1",
		IrisBaseURL:   "http://127.0.0.1:3000",
	}

	if _, err := cfg.ClientOptions(t.Context(), nil); err != nil {
		t.Fatalf("irisClientOptions() error = %v", err)
	}
}

func TestIrisClientOptionsRetainsHTTPSBoundaryForH3DialGuard(t *testing.T) {
	t.Parallel()

	cfg := &IrisClientConfig{
		IrisTransport: "h3",
		IrisBaseURL:   "http://127.0.0.1:3001",
	}

	if _, err := cfg.ClientOptions(t.Context(), nil); err == nil {
		t.Fatal("irisClientOptions() error = nil, want H3 HTTPS rejection")
	}
}

func TestIrisH3DialGuardOptionSkipsEmptyBaseURL(t *testing.T) {
	t.Parallel()

	options, err := (&IrisClientConfig{IrisBaseURL: " \t "}).ClientOptions(
		t.Context(),
		slog.New(slog.DiscardHandler),
	)
	if err != nil {
		t.Fatalf("irisClientOptions() error = %v", err)
	}

	if len(options) != 6 {
		t.Fatalf("irisClientOptions() option count = %d, want 6", len(options))
	}
}

func TestIrisH3DialGuardOptionRejectsHostlessBaseURL(t *testing.T) {
	t.Parallel()

	options, err := (&IrisClientConfig{IrisBaseURL: "https:///path"}).ClientOptions(
		t.Context(),
		slog.New(slog.DiscardHandler),
	)
	if err == nil {
		t.Fatal("irisClientOptions() error = nil")
	}

	if options != nil {
		t.Fatal("irisClientOptions() returned options for hostless base URL")
	}

	for _, want := range []string{
		"create Iris H3 dial guard option:",
		"iris: parse H3 dial guard base URL: base endpoint must include a host",
	} {
		if !strings.Contains(err.Error(), want) {
			t.Fatalf("irisClientOptions() error = %q, want it to contain %q", err, want)
		}
	}
}

func TestIrisClientOptionsRejectUnresolvableH3Host(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	// 초기 DNS 해석 실패를 deny-all로 넘기지 않고 기동 오류로 드러낸다.
	options, err := (&IrisClientConfig{IrisBaseURL: "https://iris-h3-guard.invalid:31001"}).ClientOptions(
		ctx,
		slog.New(slog.DiscardHandler),
	)
	if err == nil {
		t.Fatalf("irisClientOptions() error = nil, options = %d", len(options))
	}
}

func TestIrisClientOptionsKeepNilLoggerSilent(t *testing.T) {
	var logs bytes.Buffer

	previous := slog.Default()

	slog.SetDefault(slog.New(slog.NewTextHandler(&logs, nil)))
	t.Cleanup(func() { slog.SetDefault(previous) })

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := (&IrisClientConfig{IrisBaseURL: "https://127.0.0.1:31001"}).ClientOptions(
		ctx,
		nil,
	)
	if err != nil {
		t.Fatalf("irisClientOptions() error = %v", err)
	}

	if logs.Len() != 0 {
		t.Fatalf("irisClientOptions() logged through default logger: %q", logs.String())
	}
}
