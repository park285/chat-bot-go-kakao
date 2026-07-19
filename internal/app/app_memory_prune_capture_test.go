package app

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

//nolint:wsl_v5 // horizon과 grace를 한 assertion에서 검증한다.
func TestCaptureRunRetentionExceedsDurableOutboxHorizon(t *testing.T) {
	t.Parallel()

	const outboxDays = 30
	got := captureRunRetention(outboxDays)
	if got != 31*24*time.Hour || got <= outboxDays*24*time.Hour {
		t.Fatalf("captureRunRetention(%d) = %v, want one-day grace beyond outbox horizon", outboxDays, got)
	}
}

func TestAgentMemoryPruneEnabled(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		cfg  *config.Config
		want bool
	}{
		{
			name: "memory only",
			cfg: &config.Config{
				MemoryStoreConfig: config.MemoryStoreConfig{
					MemoryRetention:     30 * 24 * time.Hour,
					MemoryPruneInterval: time.Hour,
				},
			},
			want: true,
		},
		{
			name: "capture runs only",
			cfg: &config.Config{
				AIUsageConfig: config.AIUsageConfig{AIUsageRetentionDays: 30},
				MemoryStoreConfig: config.MemoryStoreConfig{
					MemoryPruneInterval: time.Hour,
				},
			},
			want: true,
		},
		{
			name: "both disabled",
			cfg: &config.Config{
				MemoryStoreConfig: config.MemoryStoreConfig{MemoryPruneInterval: time.Hour},
			},
		},
		{
			name: "interval disabled",
			cfg: &config.Config{
				MemoryStoreConfig: config.MemoryStoreConfig{MemoryRetention: 30 * 24 * time.Hour},
				AIUsageConfig:     config.AIUsageConfig{AIUsageRetentionDays: 30},
			},
		},
		{name: "nil config"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := agentMemoryPruneEnabled(tc.cfg); got != tc.want {
				t.Fatalf("agentMemoryPruneEnabled() = %t, want %t", got, tc.want)
			}
		})
	}
}
