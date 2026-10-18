package app

import (
	"log/slog"
	"strconv"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestRuntimePoolsRejectInvalidExplicitBoundsBeforeConnecting(t *testing.T) {
	t.Parallel()

	for _, maximum := range []int{-1, 0, 1, 2147483648} {
		t.Run(strconv.Itoa(maximum), func(t *testing.T) {
			t.Parallel()

			cfg := &config.Config{DatabaseMaxOpenConns: maximum, DatabaseQuotaMaxOpenConns: maximum}
			logger := slog.New(slog.DiscardHandler)

			if pool, err := openQuotaPool(t.Context(), "not-a-dsn", cfg, logger); pool != nil || err == nil || !strings.Contains(err.Error(), "max connections") {
				t.Fatalf("quota pool = %v, error = %v", pool, err)
			}

			if pool, _, err := openMetadataRepo(t.Context(), "not-a-dsn", cfg, logger); pool != nil || err == nil || !strings.Contains(err.Error(), "max connections") {
				t.Fatalf("metadata pool = %v, error = %v", pool, err)
			}
		})
	}
}
