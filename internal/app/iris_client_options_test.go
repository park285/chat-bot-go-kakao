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
		&config.Config{IrisConfig: config.IrisConfig{IrisBaseURL: "   "}},
		slog.New(slog.DiscardHandler),
		"",
	)
	if err != nil {
		t.Fatalf("irisClientOptionsFromConfig() error = %v", err)
	}

	if len(options) != 10 {
		t.Fatalf("irisClientOptionsFromConfig() option count = %d, want 10", len(options))
	}
}

func TestIrisH3DialGuardOptionRejectsHostlessBaseURL(t *testing.T) {
	t.Parallel()

	options, err := irisClientOptionsFromConfig(
		t.Context(),
		&config.Config{IrisConfig: config.IrisConfig{IrisBaseURL: "https:///path"}},
		slog.New(slog.DiscardHandler),
		"",
	)
	if err == nil {
		t.Fatal("irisClientOptionsFromConfig() error = nil")
	}

	if options != nil {
		t.Fatal("irisClientOptionsFromConfig() returned options for hostless base URL")
	}

	if !strings.Contains(err.Error(), "create Iris H3 dial guard option: iris: H3 dial guard base URL must be absolute and include a host") {
		t.Fatalf("irisClientOptionsFromConfig() error = %q", err)
	}
}

func TestIrisClientOptionsUseLenientH3DialGuardInitialization(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	options, err := irisClientOptionsFromConfig(
		ctx,
		&config.Config{IrisConfig: config.IrisConfig{IrisBaseURL: "https://iris-h3-guard.invalid:31001"}},
		slog.New(slog.DiscardHandler),
		"",
	)
	if err != nil {
		t.Fatalf("irisClientOptionsFromConfig() error = %v", err)
	}

	if len(options) != 11 {
		t.Fatalf("irisClientOptionsFromConfig() option count = %d, want 11", len(options))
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
		&config.Config{IrisConfig: config.IrisConfig{IrisBaseURL: "https://iris-h3-guard.invalid:31001"}},
		nil,
		"",
	)
	if err != nil {
		t.Fatalf("irisClientOptionsFromConfig() error = %v", err)
	}

	if logs.Len() != 0 {
		t.Fatalf("irisClientOptionsFromConfig() logged through default logger: %q", logs.String())
	}
}
