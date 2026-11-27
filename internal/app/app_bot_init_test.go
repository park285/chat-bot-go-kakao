package app

import (
	"errors"
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestPrepareBotInitRequiresStateOrigin(t *testing.T) {
	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	t.Chdir(dir)

	cfg := newBotHTTPTransportConfig(paths)

	cfg.StateDBPath = statedbtest.Path(t)

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.DiscardHandler))
	if !errors.Is(err, statedb.ErrOriginMissing) {
		t.Fatalf("prepareBotInit() error = %v, want %v", err, statedb.ErrOriginMissing)
	}
}
