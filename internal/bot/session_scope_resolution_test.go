package bot

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestSessionKeyArgs_WithActiveSession(t *testing.T) {
	meta := &messageContext{
		roomID:          "room1",
		threadID:        "thread1",
		userID:          "user1",
		activeSessionID: "01JAXYZ123456789ABCDEFGHIJ",
	}

	assertSessionKeyArgs(t, meta, sessionStoreKeys{roomID: "01JAXYZ123456789ABCDEFGHIJ"})
}

func TestSessionKeyArgs_Legacy(t *testing.T) {
	meta := &messageContext{
		roomID:   "room1",
		threadID: "thread1",
		userID:   "user1",
	}

	assertSessionKeyArgs(t, meta, sessionStoreKeys{roomID: "room1", threadID: "thread1", userID: "user1"})
}

func TestCaptureThreadID_WithActiveThread(t *testing.T) {
	meta := &messageContext{
		threadID:       "webhook-thread",
		activeThreadID: "origin-thread",
	}

	if got := meta.captureThreadID(); got != "origin-thread" {
		t.Fatalf("captureThreadID() = %q, want %q", got, "origin-thread")
	}
}

func TestCaptureThreadID_Legacy(t *testing.T) {
	meta := &messageContext{threadID: "webhook-thread"}

	if got := meta.captureThreadID(); got != "webhook-thread" {
		t.Fatalf("captureThreadID() = %q, want %q", got, "webhook-thread")
	}
}

func TestUserLockKey_SessionScope(t *testing.T) {
	meta := &messageContext{roomID: "room1", threadID: "thread1", userID: "user1"}
	got := userLockKey(meta, userLockScopeSession)

	want := "bot:lock:session:room1:user1"
	if got != want {
		t.Fatalf("userLockKey(session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_AskWithActiveSessionID(t *testing.T) {
	meta := &messageContext{
		roomID:          "room1",
		threadID:        "thread1",
		userID:          "user1",
		activeSessionID: "SID123",
	}
	got := userLockKey(meta, userLockScopeAsk)

	want := "bot:lock:ask:room1:SID123:user1"
	if got != want {
		t.Fatalf("userLockKey(ask+session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_ImageWithActiveSessionID(t *testing.T) {
	meta := &messageContext{
		roomID:          "room1",
		threadID:        "thread1",
		userID:          "user1",
		activeSessionID: "SID123",
	}
	got := userLockKey(meta, userLockScopeImage)

	want := "bot:lock:image:room1:SID123:user1"
	if got != want {
		t.Fatalf("userLockKey(image+session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_AskLegacy(t *testing.T) {
	meta := &messageContext{roomID: "room1", threadID: "thread1", userID: "user1"}
	got := userLockKey(meta, userLockScopeAsk)

	want := "bot:lock:ask:room1:thread1:user1"
	if got != want {
		t.Fatalf("userLockKey(ask legacy) = %q, want %q", got, want)
	}
}

// --- promptCacheKey 테스트 ---

func TestPromptCacheKey_ActiveSession(t *testing.T) {
	meta := &messageContext{
		roomID:          "room1",
		threadID:        "thread1",
		userID:          "user1",
		activeSessionID: "SID-ABC",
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
	meta := &messageContext{roomID: "room1", threadID: "thread1", userID: "user1"}
	got := promptCacheKey(meta)

	want := "kakao:" + truncatedHash("room1:thread1:user1")
	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

// --- resolveActiveSession 테스트 ---

func TestResolveActiveSession_CatalogNil(t *testing.T) {
	svc := newPartialServiceForTest(partialServiceForTest{})
	meta := &messageContext{threadID: "t1"}

	if err := (sessionController{svc}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.activeSessionID != "" {
		t.Fatalf("activeSessionID = %q, want empty", meta.activeSessionID)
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
	meta := &messageContext{roomID: "room1", threadID: "webhook-thread", userID: "user1"}

	if err := (sessionController{svc}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.activeSessionID != "SID-EXIST" {
		t.Fatalf("activeSessionID = %q, want %q", meta.activeSessionID, "SID-EXIST")
	}

	if meta.activeThreadID != "origin-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.activeThreadID, "origin-thread")
	}
}

func TestResolveActiveSession_MigrateLegacy(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		migrateRef:      session.SessionRef{SessionID: "SID-MIGRATED"},
	}
	repo := &stubMetadataRepoForResolve{}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &messageContext{roomID: "room1", threadID: "legacy-thread", userID: "user1"}

	if err := (sessionController{svc}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.activeSessionID != "SID-MIGRATED" {
		t.Fatalf("activeSessionID = %q, want %q", meta.activeSessionID, "SID-MIGRATED")
	}

	// metadata 없을 때 webhook threadID로 fallback
	if meta.activeThreadID != "legacy-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.activeThreadID, "legacy-thread")
	}
}

func TestResolveActiveSession_MigrateLegacyBackfillsMetadata(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		migrateRef:      session.SessionRef{SessionID: "SID-MIGRATED"},
	}
	repo := &stubMetadataRepoForResolve{nextSeqVal: 7}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &messageContext{roomID: "room1", threadID: "legacy-thread", userID: "user1"}

	if err := (sessionController{svc}).resolveActiveSession(t.Context(), meta); err != nil {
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
	meta := &messageContext{roomID: "room1", threadID: "t1", userID: "user1"}

	if err := (sessionController{svc}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("expected error, got nil")
	}
}

func TestResolveActiveSession_NewThreadCreatesFreshSession(t *testing.T) {
	assertResolveActiveSessionCreatesFreshSession(t, &messageContext{
		roomID:      "room1",
		threadID:    "new-thread",
		threadScope: 2,
		userID:      "user1",
	})
}

func TestResolveActiveSession_NewThreadCreatesFreshSessionWithoutThreadScope(t *testing.T) {
	assertResolveActiveSessionCreatesFreshSession(t, &messageContext{
		roomID:           "room1",
		threadID:         "new-thread",
		observedThreadID: "new-thread",
		userID:           "user1",
	})
}

// --- handleSessionLoadCommand 테스트 ---
