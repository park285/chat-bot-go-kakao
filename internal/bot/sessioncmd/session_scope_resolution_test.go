package sessioncmd

import (
	"errors"
	"testing"

	stringutil "github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	testRoomID          = "room1"
	testUserID          = "user1"
	testThreadID        = "thread1"
	testNewThread       = "new-thread"
	testOriginThread    = "origin-thread"
	testWebhookThread   = "webhook-thread"
	testModelGPT54      = "gpt-5.4"
	testModelGPT54Mini  = "gpt-5.4-mini"
	testSessionIDExist  = "SID-EXIST"
	testRootSessionID   = "SID-ROOT"
	testOldSessionID    = "OLD-SID"
	testTargetSessionID = "TARGET-SID"
)

func TestSessionKeyArgs_WithActiveSession(t *testing.T) {
	meta := &types.MessageContext{
		RoomID:          testRoomID,
		ThreadID:        testThreadID,
		UserID:          testUserID,
		ActiveSessionID: "01JAXYZ123456789ABCDEFGHIJ",
	}

	assertSessionKeyArgs(t, meta, types.SessionStoreKeys{RoomID: "01JAXYZ123456789ABCDEFGHIJ"})
}

func TestSessionKeyArgs_Legacy(t *testing.T) {
	meta := &types.MessageContext{
		RoomID:   testRoomID,
		ThreadID: testThreadID,
		UserID:   testUserID,
	}

	assertSessionKeyArgs(t, meta, types.SessionStoreKeys{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID})
}

func TestUserLockKey_SessionScope(t *testing.T) {
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
	got := userLockKey(meta, types.LockScopeSession)

	want := "bot:lock:session:room1:user1"
	if got != want {
		t.Fatalf("userLockKey(session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_AskWithActiveSessionID(t *testing.T) {
	meta := &types.MessageContext{
		RoomID:          testRoomID,
		ThreadID:        testThreadID,
		UserID:          testUserID,
		ActiveSessionID: "SID123",
	}
	got := userLockKey(meta, types.LockScopeAsk)

	want := "bot:lock:ask:room1:SID123:user1"
	if got != want {
		t.Fatalf("userLockKey(ask+session) = %q, want %q", got, want)
	}
}

func TestUserLockKey_ImageWithActiveSessionID(t *testing.T) {
	meta := &types.MessageContext{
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
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
	got := userLockKey(meta, types.LockScopeAsk)

	want := "bot:lock:ask:room1:thread1:user1"
	if got != want {
		t.Fatalf("userLockKey(ask legacy) = %q, want %q", got, want)
	}
}

// --- promptCacheKey 테스트 ---

func TestPromptCacheKey_ActiveSession(t *testing.T) {
	meta := &types.MessageContext{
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
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
	got := promptCacheKey(meta)

	want := "kakao:" + stringutil.TruncatedLogHash("room1:thread1:user1")
	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

// --- resolveActiveSession 테스트 ---

func TestResolveActiveSession_CatalogNil(t *testing.T) {
	svc := newPartialServiceForTest(partialServiceForTest{})
	meta := &types.MessageContext{ThreadID: "t1"}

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
		byThread: &session.SessionMetadata{
			SessionID: testSessionIDExist,
			RoomID:    testRoomID,
			UserID:    testUserID,
			ThreadID:  testWebhookThread,
		},
	}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testWebhookThread, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.ActiveSessionID != testSessionIDExist {
		t.Fatalf("activeSessionID = %q, want %q", meta.ActiveSessionID, testSessionIDExist)
	}

	if meta.SessionOriginThreadID != testWebhookThread {
		t.Fatalf("activeThreadID = %q, want %q", meta.SessionOriginThreadID, testWebhookThread)
	}

	if repo.threadRoom != testRoomID || repo.threadUser != testUserID || repo.threadID != testWebhookThread {
		t.Fatalf("thread lookup = (%q,%q,%q), want (%q,%q,%q)",
			repo.threadRoom, repo.threadUser, repo.threadID, testRoomID, testUserID, testWebhookThread)
	}
}

func TestResolveActiveSession_ExactThreadBindingOverridesRoomUserActivePointer(t *testing.T) {
	catalog := &stubCatalogForResolve{activeSessionID: "SID-OTHER-THREAD"}
	repo := &stubMetadataRepoForResolve{byThread: &session.SessionMetadata{
		SessionID: "SID-EXACT-THREAD",
		RoomID:    testRoomID,
		UserID:    testUserID,
		ThreadID:  testThreadID,
	}}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, ThreadScope: 1, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("resolveActiveSession() error = %v", err)
	}

	if meta.ActiveSessionID != "SID-EXACT-THREAD" {
		t.Fatalf("ActiveSessionID = %q, want exact thread session", meta.ActiveSessionID)
	}

	if catalog.setActiveID != "SID-EXACT-THREAD" {
		t.Fatalf("SetActiveSession() session = %q, want exact thread session", catalog.setActiveID)
	}
}

func TestResolveActiveSession_DurableBindingRestoresSessionDespiteChangedActivePointer(t *testing.T) {
	catalog := &stubCatalogForResolve{activeSessionID: "SID-OTHER-THREAD"}
	repo := &stubMetadataRepoForResolve{
		byThread: &session.SessionMetadata{
			SessionID: testRootSessionID, RoomID: testRoomID, UserID: testUserID, ThreadID: testOriginThread,
		},
		threadSource: session.ThreadResolutionDurableBinding,
	}
	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: "reply-thread", ThreadScope: 2, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("resolveActiveSession() error = %v", err)
	}

	if meta.ActiveSessionID != testRootSessionID || meta.SessionOriginThreadID != testOriginThread {
		t.Fatalf("resolved session = (%q,%q), want durable root with immutable origin", meta.ActiveSessionID, meta.SessionOriginThreadID)
	}

	if catalog.setActiveID != testRootSessionID {
		t.Fatalf("restored active pointer = %q, want SID-ROOT", catalog.setActiveID)
	}
}

func TestResolveActiveSession_ImplicitReplyBindingRestoresRootOpenedThread(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "SID-OTHER-THREAD",
		createErr:       errors.New("create must not run for implicit reply continuation"),
	}
	repo := &stubMetadataRepoForResolve{
		byThread: &session.SessionMetadata{
			SessionID: testRootSessionID, RoomID: testRoomID, UserID: testUserID, ThreadID: testOriginThread,
		},
		threadSource: session.ThreadResolutionImplicitReply,
	}
	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: "reply-thread", ThreadScope: 3, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("resolveActiveSession() error = %v", err)
	}

	if meta.ActiveSessionID != testRootSessionID || meta.SessionOriginThreadID != testOriginThread {
		t.Fatalf("resolved session = (%q,%q), want implicit root with immutable origin", meta.ActiveSessionID, meta.SessionOriginThreadID)
	}

	if catalog.setActiveID != testRootSessionID {
		t.Fatalf("restored active pointer = %q, want SID-ROOT", catalog.setActiveID)
	}
}

func TestResolveActiveSession_ThreadMetadataFailureDoesNotReuseRoomUserActivePointer(t *testing.T) {
	catalog := &stubCatalogForResolve{activeSessionID: "SID-OTHER-THREAD"}
	repo := &stubMetadataRepoForResolve{threadErr: errors.New("metadata unavailable")}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, ThreadScope: 1, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("resolveActiveSession() error = nil, want metadata failure")
	}

	if meta.ActiveSessionID != "" {
		t.Fatalf("ActiveSessionID = %q, want empty after failed exact lookup", meta.ActiveSessionID)
	}
}

func TestResolveActiveSession_RejectsMetadataScopeMismatch(t *testing.T) {
	catalog := &stubCatalogForResolve{}
	repo := &stubMetadataRepoForResolve{byThread: &session.SessionMetadata{
		SessionID: "SID-WRONG-OWNER",
		RoomID:    "other-room",
		UserID:    testUserID,
		ThreadID:  testThreadID,
	}}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("resolveActiveSession() error = nil, want metadata scope mismatch")
	}

	if meta.ActiveSessionID != "" || catalog.setActiveID != "" {
		t.Fatalf("mismatched metadata was activated: meta=%q catalog=%q", meta.ActiveSessionID, catalog.setActiveID)
	}
}

func TestResolveActiveSession_ActivePointerRestoreFailureFailsClosed(t *testing.T) {
	catalog := &stubCatalogForResolve{setActiveErr: errors.New("valkey write failed")}
	repo := &stubMetadataRepoForResolve{byThread: &session.SessionMetadata{
		SessionID: "SID-EXACT-THREAD",
		RoomID:    testRoomID,
		UserID:    testUserID,
		ThreadID:  testThreadID,
	}}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("resolveActiveSession() error = nil, want active pointer restore failure")
	}

	if meta.ActiveSessionID != "" {
		t.Fatalf("ActiveSessionID = %q, want empty after failed restore", meta.ActiveSessionID)
	}
}

func TestResolveActiveSession_RequiresMetadataRepositoryForManagedSessions(t *testing.T) {
	svc := newPartialServiceForTest(partialServiceForTest{catalog: &stubCatalogForResolve{}})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("resolveActiveSession() error = nil, want missing metadata repository failure")
	}
}

func TestResolveActiveSession_CreatesWhenConversationScopeIsMissing(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
	}
	repo := &stubMetadataRepoForResolve{}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: "fresh-thread", UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if repo.upsertMeta == nil || !session.ValidateSessionID(meta.ActiveSessionID) || meta.ActiveSessionID != repo.upsertMeta.SessionID {
		t.Fatalf("activeSessionID = %q, metadata=%#v", meta.ActiveSessionID, repo.upsertMeta)
	}

	if meta.SessionOriginThreadID != "fresh-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.SessionOriginThreadID, "fresh-thread")
	}
}

func TestResolveActiveSession_CreatePersistsConversationScopeMetadata(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
	}
	repo := &stubMetadataRepoForResolve{nextSeqVal: 7}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: "fresh-thread", UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if !repo.upsertCalled || repo.upsertMeta == nil {
		t.Fatal("expected new session metadata upsert to be called")
	}

	if !session.ValidateSessionID(repo.upsertMeta.SessionID) || repo.upsertMeta.ThreadID != "fresh-thread" || repo.upsertMeta.Seq != 7 || meta.ActiveSessionID != repo.upsertMeta.SessionID {
		t.Fatalf("upsertMeta = %#v", repo.upsertMeta)
	}
}

func TestResolveActiveSession_CreateError(t *testing.T) {
	catalog := &stubCatalogForResolve{
		activeSessionID: "",
		createErr:       errors.New("valkey down"),
	}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: &stubMetadataRepoForResolve{}})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: "t1", UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("expected error, got nil")
	}
}

func TestResolveActiveSession_MetadataWriteFailureDoesNotPublishCatalogSession(t *testing.T) {
	catalog := &stubCatalogForResolve{}
	repo := &stubMetadataRepoForResolve{upsertErr: errors.New("metadata write failed")}

	svc := newPartialServiceForTest(partialServiceForTest{catalog: catalog, metadataRepo: repo})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("resolveActiveSession() error = nil, want metadata write failure")
	}

	if catalog.deletedID != "" || catalog.setActiveID != "" {
		t.Fatalf("metadata failure published session: deleted=%q active=%q", catalog.deletedID, catalog.setActiveID)
	}

	if meta.ActiveSessionID != "" {
		t.Fatalf("ActiveSessionID = %q, want empty after metadata failure", meta.ActiveSessionID)
	}
}

func TestResolveActiveSession_NewThreadCreatesFreshSession(t *testing.T) {
	assertResolveActiveSessionCreatesFreshSession(t, &types.MessageContext{
		RoomID:      testRoomID,
		ThreadID:    testNewThread,
		ThreadScope: 2,
		UserID:      testUserID,
	})
}

func TestResolveActiveSession_NewThreadCreatesFreshSessionWithoutThreadScope(t *testing.T) {
	assertResolveActiveSessionCreatesFreshSession(t, &types.MessageContext{
		RoomID:           testRoomID,
		ThreadID:         testNewThread,
		ObservedThreadID: testNewThread,
		UserID:           testUserID,
	})
}

// --- handleSessionLoadCommand 테스트 ---
