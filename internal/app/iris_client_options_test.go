package app

import (
	"bytes"
	"context"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestIrisH3DialGuardOptionSkipsEmptyBaseURL(t *testing.T) {
	t.Parallel()

	options, err := irisClientOptionsFromConfig(
		t.Context(),
		&config.Config{IrisBaseURL: "   "},
		slog.New(slog.DiscardHandler),
	)
	if err != nil {
		t.Fatalf("irisClientOptionsFromConfig() error = %v", err)
	}

	if len(options) != 4 {
		t.Fatalf("irisClientOptionsFromConfig() option count = %d, want 4", len(options))
	}
}

func TestIrisH3DialGuardOptionRejectsHostlessBaseURL(t *testing.T) {
	t.Parallel()

	options, err := irisClientOptionsFromConfig(
		t.Context(),
		&config.Config{IrisBaseURL: "https:///path"},
		slog.New(slog.DiscardHandler),
	)
	if err == nil {
		t.Fatal("irisClientOptionsFromConfig() error = nil")
	}

	if options != nil {
		t.Fatal("irisClientOptionsFromConfig() returned options for hostless base URL")
	}

	for _, want := range []string{
		"create Iris H3 dial guard option:",
		"iris: parse H3 dial guard base URL: base endpoint must include a host",
	} {
		if !strings.Contains(err.Error(), want) {
			t.Fatalf("irisClientOptionsFromConfig() error = %q, want it to contain %q", err, want)
		}
	}
}

func TestIrisClientOptionsRejectUnresolvableH3Host(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	// 초기 DNS 해석 실패를 deny-all로 넘기지 않고 기동 오류로 드러낸다.
	options, err := irisClientOptionsFromConfig(
		ctx,
		&config.Config{IrisBaseURL: "https://iris-h3-guard.invalid:31001"},
		slog.New(slog.DiscardHandler),
	)
	if err == nil {
		t.Fatalf("irisClientOptionsFromConfig() error = nil, options = %d", len(options))
	}
}

func TestIrisClientOptionsKeepNilLoggerSilent(t *testing.T) {
	var logs bytes.Buffer

	previous := slog.Default()

	slog.SetDefault(slog.New(slog.NewTextHandler(&logs, nil)))
	t.Cleanup(func() { slog.SetDefault(previous) })

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := irisClientOptionsFromConfig(
		ctx,
		&config.Config{IrisBaseURL: "https://127.0.0.1:31001"},
		nil,
	)
	if err != nil {
		t.Fatalf("irisClientOptionsFromConfig() error = %v", err)
	}

	if logs.Len() != 0 {
		t.Fatalf("irisClientOptionsFromConfig() logged through default logger: %q", logs.String())
	}
}
