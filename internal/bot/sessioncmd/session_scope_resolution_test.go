package sessioncmd

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestSessionKeyArgs_WithActiveSession(t *testing.T) {
	meta := &messageContext{
		RoomID:          "room1",
		ThreadID:        "thread1",
		UserID:          "user1",
		ActiveSessionID: "01JAXYZ123456789ABCDEFGHIJ",
	}

	assertSessionKeyArgs(t, meta, sessionStoreKeys{RoomID: "01JAXYZ123456789ABCDEFGHIJ"})
}

func TestSessionKeyArgs_Legacy(t *testing.T) {
	meta := &messageContext{
		RoomID:   "room1",
		ThreadID: "thread1",
		UserID:   "user1",
	}

	assertSessionKeyArgs(t, meta, sessionStoreKeys{RoomID: "room1", ThreadID: "thread1", UserID: "user1"})
}

func TestCaptureThreadID_WithActiveThread(t *testing.T) {
	meta := &messageContext{
		ThreadID:       "webhook-thread",
		ActiveThreadID: "origin-thread",
	}

	if got := meta.CaptureThreadID(); got != "origin-thread" {
		t.Fatalf("captureThreadID() = %q, want %q", got, "origin-thread")
	}
}

func TestCaptureThreadID_Legacy(t *testing.T) {
	meta := &messageContext{ThreadID: "webhook-thread"}

	if got := meta.CaptureThreadID(); got != "webhook-thread" {
		t.Fatalf("captureThreadID() = %q, want %q", got, "webhook-thread")
	}
}

func TestUserLockKey_SessionScope(t *testing.T) {
	meta := &messageContext{RoomID: "room1", ThreadID: "thread1", UserID: "user1"}
	got := userLockKey(meta, UserLockScopeSession)

	want := "bot:lock:session:room1:user1"
	if got != want {
		t.Fatalf("userLockKey(session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_AskWithActiveSessionID(t *testing.T) {
	meta := &messageContext{
		RoomID:          "room1",
		ThreadID:        "thread1",
		UserID:          "user1",
		ActiveSessionID: "SID123",
	}
	got := userLockKey(meta, UserLockScopeAsk)

	want := "bot:lock:ask:room1:SID123:user1"
	if got != want {
		t.Fatalf("userLockKey(ask+session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_ImageWithActiveSessionID(t *testing.T) {
	meta := &messageContext{
		RoomID:          "room1",
		ThreadID:        "thread1",
		UserID:          "user1",
		ActiveSessionID: "SID123",
	}
	got := userLockKey(meta, userLockScopeImage)

	want := "bot:lock:image:room1:SID123:user1"
	if got != want {
		t.Fatalf("userLockKey(image+session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_AskLegacy(t *testing.T) {
	meta := &messageContext{RoomID: "room1", ThreadID: "thread1", UserID: "user1"}
	got := userLockKey(meta, UserLockScopeAsk)

	want := "bot:lock:ask:room1:thread1:user1"
	if got != want {
		t.Fatalf("userLockKey(ask legacy) = %q, want %q", got, want)
	}
}

// --- promptCacheKey 테스트 ---

func TestPromptCacheKey_ActiveSession(t *testing.T) {
	meta := &messageContext{
		RoomID:          "room1",
		ThreadID:        "thread1",
		UserID:          "user1",
		ActiveSessionID: "SID-ABC",
	}

	got := promptCacheKey(meta)
	if got == "" {
		t.Fatal("promptCacheKey() returned empty")
	}

	want := "kakao:" + truncatedHash("SID-ABC")
	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

func TestPromptCacheKey_Legacy(t *testing.T) {
	meta := &messageContext{RoomID: "room1", ThreadID: "thread1", UserID: "user1"}
	got := promptCacheKey(meta)

	want := "kakao:" + truncatedHash("room1:thread1:user1")
	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

// --- resolveActiveSession 테스트 ---

func TestResolveActiveSession_CatalogNil(t *testing.T) {
	svc := newPartialServiceForTest(partialServiceForTest{})
	meta := &messageContext{ThreadID: "t1"}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.ActiveSessionID != "" {
		t.Fatalf("activeSessionID = %q, want empty", meta.ActiveSessionID)
	}
}

func TestResolveActiveSession_ExistingActive(t *testing.T) {
	catalog := &stubCatalogForResolve{activeSessionID: "SID-EXIST"}
	repo := &stubMetadataRepoForResolve{
		metas: []session.SessionMetadata{
			{SessionID: "SID-EXIST", ThreadID: "origin-thread"},
		},
	}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &messageContext{RoomID: "room1", ThreadID: "webhook-thread", UserID: "user1"}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.ActiveSessionID != "SID-EXIST" {
		t.Fatalf("activeSessionID = %q, want %q", meta.ActiveSessionID, "SID-EXIST")
	}

	if meta.ActiveThreadID != "origin-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.ActiveThreadID, "origin-thread")
	}
}

func TestResolveActiveSession_MigrateLegacy(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		migrateRef:      session.SessionRef{SessionID: "SID-MIGRATED"},
	}
	repo := &stubMetadataRepoForResolve{}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &messageContext{RoomID: "room1", ThreadID: "legacy-thread", UserID: "user1"}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.ActiveSessionID != "SID-MIGRATED" {
		t.Fatalf("activeSessionID = %q, want %q", meta.ActiveSessionID, "SID-MIGRATED")
	}

	// metadata 없을 때 webhook threadID로 fallback
	if meta.ActiveThreadID != "legacy-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.ActiveThreadID, "legacy-thread")
	}
}

func TestResolveActiveSession_MigrateLegacyBackfillsMetadata(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		migrateRef:      session.SessionRef{SessionID: "SID-MIGRATED"},
	}
	repo := &stubMetadataRepoForResolve{nextSeqVal: 7}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &messageContext{RoomID: "room1", ThreadID: "legacy-thread", UserID: "user1"}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if !repo.upsertCalled || repo.upsertMeta == nil {
		t.Fatal("expected metadata backfill upsert to be called")
	}

	if repo.upsertMeta.SessionID != "SID-MIGRATED" || repo.upsertMeta.ThreadID != "legacy-thread" || repo.upsertMeta.Seq != 7 {
		t.Fatalf("upsertMeta = %#v", repo.upsertMeta)
	}
}

func TestResolveActiveSession_MigrateError(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		migrateErr:      errors.New("valkey down"),
	}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog})
	meta := &messageContext{RoomID: "room1", ThreadID: "t1", UserID: "user1"}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("expected error, got nil")
	}
}

func TestResolveActiveSession_NewThreadCreatesFreshSession(t *testing.T) {
	assertResolveActiveSessionCreatesFreshSession(t, &messageContext{
		RoomID:      "room1",
		ThreadID:    "new-thread",
		ThreadScope: 2,
		UserID:      "user1",
	})
}

func TestResolveActiveSession_NewThreadCreatesFreshSessionWithoutThreadScope(t *testing.T) {
	assertResolveActiveSessionCreatesFreshSession(t, &messageContext{
		RoomID:           "room1",
		ThreadID:         "new-thread",
		ObservedThreadID: "new-thread",
		UserID:           "user1",
	})
}

// --- handleSessionLoadCommand 테스트 ---
