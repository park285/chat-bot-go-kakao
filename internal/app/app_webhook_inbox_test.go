package app

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestBuildWebhookInboxRuntimeRejectsMissingStateDatabase(t *testing.T) {
	_, err := buildWebhookInboxRuntime(t.Context(), nil, nil, nil, nil, nil, nil)
	if err == nil || !strings.Contains(err.Error(), "state database is nil") {
		t.Fatalf("buildWebhookInboxRuntime() error = %v", err)
	}
}

func TestBuildWebhookInboxRuntimeRejectsMissingConfig(t *testing.T) {
	_, err := buildWebhookInboxRuntime(t.Context(), statedbtest.Open(t), nil, nil, nil, nil, nil)
	if err == nil || !strings.Contains(err.Error(), "config is nil") {
		t.Fatalf("buildWebhookInboxRuntime() error = %v", err)
	}
}

func TestWebhookInboxProcessingLeaseUsesValidatedProfileValue(t *testing.T) {
	cfg := &config.Config{
		InboxProcessingLease: 24 * time.Minute,
	}

	got := webhookInboxPolicy(cfg).Lease
	if got != cfg.InboxProcessingLease {
		t.Fatalf("Lease = %v, want exact profile value %v", got, cfg.InboxProcessingLease)
	}
}
