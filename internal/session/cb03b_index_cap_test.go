package session

import (
	"slices"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestCB03bSessionIndexTrimmedToCap_00028de2(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()

	for range sessionIndexMaxEntries + 50 {
		if _, err := catalog.CreateSession(ctx, "room", "user", "thread", mustNewSessionID(t)); err != nil {
			t.Fatalf("CreateSession() error = %v", err)
		}
	}

	count, err := client.Do(ctx, client.B().Zcard().Key(memoryv2.SessionIndexKey("room", "user")).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Zcard(index) error = %v", err)
	}

	if count > int64(sessionIndexMaxEntries) {
		t.Fatalf("session index size = %d, want <= %d (unbounded ZADD not trimmed)", count, sessionIndexMaxEntries)
	}
}

func TestCB03bSessionIndexKeepsNewest_ee71bffa(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()

	var lastID string

	for range sessionIndexMaxEntries + 10 {
		ref, err := catalog.CreateSession(ctx, "room", "user", "thread", mustNewSessionID(t))
		if err != nil {
			t.Fatalf("CreateSession() error = %v", err)
		}

		lastID = ref.SessionID
	}

	members, err := client.Do(ctx, client.B().Zrange().Key(memoryv2.SessionIndexKey("room", "user")).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if !slices.Contains(members, lastID) {
		t.Fatalf("newest session %q was trimmed; trim must keep newest entries", lastID)
	}
}
