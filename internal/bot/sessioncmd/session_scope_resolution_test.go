package sessioncmd

import (
	"errors"
	"testing"

	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	testRoomID         = "room1"
	testUserID         = "user1"
	testThreadID       = "thread1"
	testNewThread      = "new-thread"
	testOriginThread   = "origin-thread"
	testWebhookThread  = "webhook-thread"
	testModelGPT54     = "gpt-5.4"
	testModelGPT54Mini = "gpt-5.4-mini"
	testSessionIDExist = "SID-EXIST"
)

func TestSessionKeyArgs_WithActiveSession(t *testing.T) {
	meta := &messageContext{
		RoomID:          testRoomID,
		ThreadID:        testThreadID,
		UserID:          testUserID,
		ActiveSessionID: "01JAXYZ123456789ABCDEFGHIJ",
	}

	assertSessionKeyArgs(t, meta, sessionStoreKeys{RoomID: "01JAXYZ123456789ABCDEFGHIJ"})
}

func TestSessionKeyArgs_Legacy(t *testing.T) {
	meta := &messageContext{
		RoomID:   testRoomID,
		ThreadID: testThreadID,
		UserID:   testUserID,
	}

	assertSessionKeyArgs(t, meta, sessionStoreKeys{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID})
}

func TestCaptureThreadID_WithActiveThread(t *testing.T) {
	meta := &messageContext{
		ThreadID:       testWebhookThread,
		ActiveThreadID: testOriginThread,
	}

	if got := meta.CaptureThreadID(); got != testOriginThread {
		t.Fatalf("captureThreadID() = %q, want %q", got, testOriginThread)
	}
}

func TestCaptureThreadID_Legacy(t *testing.T) {
	meta := &messageContext{ThreadID: testWebhookThread}

	if got := meta.CaptureThreadID(); got != testWebhookThread {
		t.Fatalf("captureThreadID() = %q, want %q", got, testWebhookThread)
	}
}

func TestUserLockKey_SessionScope(t *testing.T) {
	meta := &messageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
	got := userLockKey(meta, UserLockScopeSession)

	want := "bot:lock:session:room1:user1"
	if got != want {
		t.Fatalf("userLockKey(session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_AskWithActiveSessionID(t *testing.T) {
	meta := &messageContext{
		RoomID:          testRoomID,
		ThreadID:        testThreadID,
		UserID:          testUserID,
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
		RoomID:          testRoomID,
		ThreadID:        testThreadID,
		UserID:          testUserID,
		ActiveSessionID: "SID123",
	}
	got := userLockKey(meta, userLockScopeImage)

	want := "bot:lock:image:room1:SID123:user1"
	if got != want {
		t.Fatalf("userLockKey(image+session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_AskLegacy(t *testing.T) {
	meta := &messageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
	got := userLockKey(meta, UserLockScopeAsk)

	want := "bot:lock:ask:room1:thread1:user1"
	if got != want {
		t.Fatalf("userLockKey(ask legacy) = %q, want %q", got, want)
	}
}

// --- promptCacheKey 테스트 ---

func TestPromptCacheKey_ActiveSession(t *testing.T) {
	meta := &messageContext{
		RoomID:          testRoomID,
		ThreadID:        testThreadID,
		UserID:          testUserID,
		ActiveSessionID: "SID-ABC",
	}

	got := promptCacheKey(meta)
	if got == "" {
		t.Fatal("promptCacheKey() returned empty")
	}

	want := "kakao:" + stringutil.TruncatedLogHash("SID-ABC")
	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

func TestPromptCacheKey_Legacy(t *testing.T) {
	meta := &messageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
	got := promptCacheKey(meta)

	want := "kakao:" + stringutil.TruncatedLogHash("room1:thread1:user1")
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
	catalog := &stubCatalogForResolve{activeSessionID: testSessionIDExist}
	repo := &stubMetadataRepoForResolve{
		metas: []session.SessionMetadata{
			{SessionID: testSessionIDExist, ThreadID: testOriginThread},
		},
	}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &messageContext{RoomID: testRoomID, ThreadID: testWebhookThread, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.ActiveSessionID != testSessionIDExist {
		t.Fatalf("activeSessionID = %q, want %q", meta.ActiveSessionID, testSessionIDExist)
	}

	if meta.ActiveThreadID != testOriginThread {
		t.Fatalf("activeThreadID = %q, want %q", meta.ActiveThreadID, testOriginThread)
	}
}

func TestResolveActiveSession_CreatesWhenNoActive(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		createdRef:      session.SessionRef{SessionID: "SID-CREATED"},
	}
	repo := &stubMetadataRepoForResolve{}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &messageContext{RoomID: testRoomID, ThreadID: "fresh-thread", UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.ActiveSessionID != "SID-CREATED" {
		t.Fatalf("activeSessionID = %q, want %q", meta.ActiveSessionID, "SID-CREATED")
	}

	// metadata 없을 때 webhook threadID로 fallback
	if meta.ActiveThreadID != "fresh-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.ActiveThreadID, "fresh-thread")
	}
}

func TestResolveActiveSession_CreateBackfillsMetadata(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		createdRef:      session.SessionRef{SessionID: "SID-CREATED"},
	}
	repo := &stubMetadataRepoForResolve{nextSeqVal: 7}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &messageContext{RoomID: testRoomID, ThreadID: "fresh-thread", UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if !repo.upsertCalled || repo.upsertMeta == nil {
		t.Fatal("expected metadata backfill upsert to be called")
	}

	if repo.upsertMeta.SessionID != "SID-CREATED" || repo.upsertMeta.ThreadID != "fresh-thread" || repo.upsertMeta.Seq != 7 {
		t.Fatalf("upsertMeta = %#v", repo.upsertMeta)
	}
}

func TestResolveActiveSession_CreateError(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		createErr:       errors.New("valkey down"),
	}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog})
	meta := &messageContext{RoomID: testRoomID, ThreadID: "t1", UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("expected error, got nil")
	}
}

func TestResolveActiveSession_NewThreadCreatesFreshSession(t *testing.T) {
	assertResolveActiveSessionCreatesFreshSession(t, &messageContext{
		RoomID:      testRoomID,
		ThreadID:    testNewThread,
		ThreadScope: 2,
		UserID:      testUserID,
	})
}

func TestResolveActiveSession_NewThreadCreatesFreshSessionWithoutThreadScope(t *testing.T) {
	assertResolveActiveSessionCreatesFreshSession(t, &messageContext{
		RoomID:           testRoomID,
		ThreadID:         testNewThread,
		ObservedThreadID: testNewThread,
		UserID:           testUserID,
	})
}

// --- handleSessionLoadCommand 테스트 ---
