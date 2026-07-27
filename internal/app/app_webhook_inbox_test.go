package app

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestBuildWebhookInboxRuntimeRejectsMissingPostgres(t *testing.T) {
	_, _, err := buildWebhookInboxRuntime(t.Context(), nil, nil, nil, nil)
	if err == nil || !strings.Contains(err.Error(), "postgres pool is nil") {
		t.Fatalf("buildWebhookInboxRuntime() error = %v", err)
	}
}

func TestWebhookInboxProcessingLeaseCoversInboxAndDownstreamBudgets(t *testing.T) {
	cfg := &config.Config{WorkerJobConfig: config.WorkerJobConfig{
		InboxMaxQueueAge:    10 * time.Minute,
		InboxJobTimeout:     2 * time.Minute,
		InboxCleanupTimeout: 15 * time.Second,
		DrawMaxQueueAge:     30 * time.Second,
		DrawJobTimeout:      10 * time.Minute,
		DrawCleanupTimeout:  15 * time.Second,
	}}

	got := webhookInboxRuntimeConfig(cfg, nil).ProcessingLease
	wantMinimum := cfg.InboxMaxQueueAge + cfg.InboxJobTimeout + cfg.InboxCleanupTimeout +
		cfg.DrawMaxQueueAge + cfg.DrawJobTimeout + cfg.DrawCleanupTimeout

	if got <= wantMinimum {
		t.Fatalf("ProcessingLease = %v, want > combined inbox and downstream lifetime %v", got, wantMinimum)
	}
}
