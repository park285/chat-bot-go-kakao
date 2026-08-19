package app

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestBuildWebhookInboxRuntimeRejectsMissingPostgres(t *testing.T) {
	_, err := buildWebhookInboxRuntime(t.Context(), nil, nil, nil, nil)
	if err == nil || !strings.Contains(err.Error(), "postgres pool is nil") {
		t.Fatalf("buildWebhookInboxRuntime() error = %v", err)
	}
}

func TestWebhookInboxProcessingLeaseUsesValidatedProfileValue(t *testing.T) {
	cfg := &config.Config{WorkerJobConfig: config.WorkerJobConfig{
		InboxProcessingLease: 24 * time.Minute,
	}}

	got := webhookInboxRuntimeConfig(cfg, nil).ProcessingLease
	if got != cfg.InboxProcessingLease {
		t.Fatalf("ProcessingLease = %v, want exact profile value %v", got, cfg.InboxProcessingLease)
	}
}
