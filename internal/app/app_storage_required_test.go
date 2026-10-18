package app

import (
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestOpenQuotaPoolRejectsMissingDatabaseURL(t *testing.T) {
	t.Parallel()

	pool, err := openQuotaPool(t.Context(), "", &config.Config{}, slog.New(slog.DiscardHandler))
	if pool != nil || err == nil || !strings.Contains(err.Error(), "DATABASE_URL") {
		t.Fatalf("openQuotaPool() = (%v, %v), want nil DATABASE_URL error", pool, err)
	}
}

func TestOpenQuotaPoolRejectsInvalidDatabaseURL(t *testing.T) {
	t.Parallel()

	pool, err := openQuotaPool(t.Context(), "://invalid", &config.Config{DatabaseQuotaMaxOpenConns: 2}, slog.New(slog.DiscardHandler))
	if pool != nil || err == nil {
		t.Fatalf("openQuotaPool() = (%v, %v), want nil parse error", pool, err)
	}
}
