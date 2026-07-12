package app

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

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
