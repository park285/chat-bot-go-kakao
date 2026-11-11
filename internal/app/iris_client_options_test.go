package app

import (
	"bytes"
	"context"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestIrisClientOptionsSkipsH3DialGuardForHTTP1LoopbackDiagnostics(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{
		IrisTransport: "http1",
		IrisBaseURL:   "http://127.0.0.1:3000",
	}

	if _, err := irisClientOptions(t.Context(), cfg, nil); err != nil {
		t.Fatalf("irisClientOptions() error = %v", err)
	}
}

func TestIrisClientOptionsRetainsHTTPSBoundaryForH3DialGuard(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{
		IrisTransport: "h3",
		IrisBaseURL:   "http://127.0.0.1:3001",
	}

	if _, err := irisClientOptions(t.Context(), cfg, nil); err == nil {
		t.Fatal("irisClientOptions() error = nil, want H3 HTTPS rejection")
	}
}

func TestIrisH3DialGuardOptionSkipsEmptyBaseURL(t *testing.T) {
	t.Parallel()

	options, err := irisClientOptions(
		t.Context(),
		&config.Config{IrisBaseURL: "   "},
		slog.New(slog.DiscardHandler),
	)
	if err != nil {
		t.Fatalf("irisClientOptions() error = %v", err)
	}

	if len(options) != 4 {
		t.Fatalf("irisClientOptions() option count = %d, want 4", len(options))
	}
}

func TestIrisH3DialGuardOptionRejectsHostlessBaseURL(t *testing.T) {
	t.Parallel()

	options, err := irisClientOptions(
		t.Context(),
		&config.Config{IrisBaseURL: "https:///path"},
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
	options, err := irisClientOptions(
		ctx,
		&config.Config{IrisBaseURL: "https://iris-h3-guard.invalid:31001"},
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

	_, err := irisClientOptions(
		ctx,
		&config.Config{IrisBaseURL: "https://127.0.0.1:31001"},
		nil,
	)
	if err != nil {
		t.Fatalf("irisClientOptions() error = %v", err)
	}

	if logs.Len() != 0 {
		t.Fatalf("irisClientOptions() logged through default logger: %q", logs.String())
	}
}
