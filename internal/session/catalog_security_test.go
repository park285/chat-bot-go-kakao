package session

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestDeleteSessionRemovesLegacyBareTranscriptKey(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)
	legacyKey := memoryv2.LegacyRecentKey(sessionID)

	seedSessionIndex(ctx, t, client, "room", "user", sessionID, time.Now().UTC())
	seedStringKey(t, ctx, client, legacyKey, `[{"role":"user","content":"private"}]`)

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}

	assertKeyMissing(t, ctx, client, legacyKey)
}
