package app

import (
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestOpenQuotaDBRejectsMissingDatabaseURL(t *testing.T) {
	t.Parallel()

	db, err := openQuotaDB(t.Context(), "", &config.Config{}, slog.New(slog.DiscardHandler))
	if db != nil || err == nil || !strings.Contains(err.Error(), "DATABASE_URL") {
		t.Fatalf("openQuotaDB() = (%v, %v), want nil DATABASE_URL error", db, err)
	}
}

func TestOpenQuotaDBRejectsInvalidDatabaseURL(t *testing.T) {
	t.Parallel()

	db, err := openQuotaDB(t.Context(), "://invalid", &config.Config{}, slog.New(slog.DiscardHandler))
	if db != nil || err == nil {
		t.Fatalf("openQuotaDB() = (%v, %v), want nil parse error", db, err)
	}
}
