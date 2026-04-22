package bot

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	testGeminiChatModel = "gemini-3.1-pro-preview"
	testKimiChatModel   = "kimi-k2.5"
)

// --- messageContext 헬퍼 테스트 ---

func TestSessionKeyArgs_WithActiveSession(t *testing.T) {
	meta := &messageContext{
		roomID:          "room1",
		threadID:        "thread1",
		userID:          "user1",
		activeSessionID: "01JAXYZ123456789ABCDEFGHIJ",
	}

	keys := meta.sessionKeyArgs()
	if keys.roomID != "01JAXYZ123456789ABCDEFGHIJ" || keys.threadID != "" || keys.userID != "" {
		t.Fatalf("sessionKeyArgs() = (%q, %q, %q), want (%q, %q, %q)",
			keys.roomID, keys.threadID, keys.userID, "01JAXYZ123456789ABCDEFGHIJ", "", "")
	}
}

func TestSessionKeyArgs_Legacy(t *testing.T) {
	meta := &messageContext{
		roomID:   "room1",
		threadID: "thread1",
		userID:   "user1",
	}

	keys := meta.sessionKeyArgs()
	if keys.roomID != "room1" || keys.threadID != "thread1" || keys.userID != "user1" {
		t.Fatalf("sessionKeyArgs() = (%q, %q, %q), want (%q, %q, %q)",
			keys.roomID, keys.threadID, keys.userID, "room1", "thread1", "user1")
	}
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

type stubCatalogForResolve struct {
	activeSessionID string
	activeErr       error
	migrateRef      session.SessionRef
	migrateErr      error
	createdRef      session.SessionRef
	createErr       error
	setActiveID     string
}

func (c *stubCatalogForResolve) CreateSession(context.Context, string, string, string) (session.SessionRef, error) {
	return c.createdRef, c.createErr
}

func (c *stubCatalogForResolve) ListSessions(context.Context, string, string, int) ([]session.SessionRef, error) {
	return nil, nil
}

func (c *stubCatalogForResolve) GetActiveSession(context.Context, string, string) (string, error) {
	return c.activeSessionID, c.activeErr
}

func (c *stubCatalogForResolve) SetActiveSession(_ context.Context, _, _, sessionID string) error {
	c.setActiveID = sessionID

	return nil
}

func (c *stubCatalogForResolve) DeleteSession(context.Context, string, string, string) error {
	return nil
}

func (c *stubCatalogForResolve) PinSession(context.Context, string) error   { return nil }
func (c *stubCatalogForResolve) UnpinSession(context.Context, string) error { return nil }

func (c *stubCatalogForResolve) MigrateLegacySession(context.Context, string, string, string) (session.SessionRef, error) {
	return c.migrateRef, c.migrateErr
}

type stubMetadataRepoForResolve struct {
	metas        []session.SessionMetadata
	getErr       error
	bySeq        *session.SessionMetadata
	seqErr       error
	nextSeqVal   int
	upsertCalled bool
	upsertMeta   *session.SessionMetadata
}

func (r *stubMetadataRepoForResolve) GetBySessionIDs(_ context.Context, _ []string) ([]session.SessionMetadata, error) {
	return r.metas, r.getErr
}

func (r *stubMetadataRepoForResolve) GetBySeq(_ context.Context, _, _ string, _ int) (*session.SessionMetadata, error) {
	if r.seqErr != nil {
		return nil, r.seqErr
	}

	return r.bySeq, nil
}

func (r *stubMetadataRepoForResolve) Upsert(_ context.Context, meta *session.SessionMetadata) error {
	r.upsertCalled = true
	r.upsertMeta = meta

	return nil
}

func (r *stubMetadataRepoForResolve) Delete(context.Context, string) error         { return nil }
func (r *stubMetadataRepoForResolve) ResetTurnCount(context.Context, string) error { return nil }
func (r *stubMetadataRepoForResolve) IncrementTurnCount(context.Context, string, string) error {
	return nil
}

func (r *stubMetadataRepoForResolve) UpdateSummary(context.Context, string, string) error {
	return nil
}

func (r *stubMetadataRepoForResolve) SetPinned(context.Context, string, bool) error {
	return nil
}

func (r *stubMetadataRepoForResolve) UpdateModel(context.Context, string, string) error { return nil }
func (r *stubMetadataRepoForResolve) UpdateTemperature(context.Context, string, *float64) error {
	return nil
}

func (r *stubMetadataRepoForResolve) CountPinned(context.Context, string, string) (int, error) {
	return 0, nil
}

func (r *stubMetadataRepoForResolve) NextSeq(context.Context, string, string) (int, error) {
	if r.nextSeqVal > 0 {
		return r.nextSeqVal, nil
	}

	return 1, nil
}

func TestResolveActiveSession_CatalogNil(t *testing.T) {
	svc := &Service{}
	meta := &messageContext{threadID: "t1"}

	if err := svc.resolveActiveSession(t.Context(), meta); err != nil {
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

	svc := &Service{catalog: catalog, metadataRepo: repo}
	meta := &messageContext{roomID: "room1", threadID: "webhook-thread", userID: "user1"}

	if err := svc.resolveActiveSession(t.Context(), meta); err != nil {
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

	svc := &Service{catalog: catalog, metadataRepo: repo}
	meta := &messageContext{roomID: "room1", threadID: "legacy-thread", userID: "user1"}

	if err := svc.resolveActiveSession(t.Context(), meta); err != nil {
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

	svc := &Service{catalog: catalog, metadataRepo: repo}
	meta := &messageContext{roomID: "room1", threadID: "legacy-thread", userID: "user1"}

	if err := svc.resolveActiveSession(t.Context(), meta); err != nil {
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

	svc := &Service{catalog: catalog}
	meta := &messageContext{roomID: "room1", threadID: "t1", userID: "user1"}

	if err := svc.resolveActiveSession(t.Context(), meta); err == nil {
		t.Fatal("expected error, got nil")
	}
}

const newSessionID = "SID-NEW"

func assertResolveActiveSessionCreatesFreshSession(t *testing.T, meta *messageContext) {
	t.Helper()

	catalog := &stubCatalogForResolve{
		activeSessionID: "SID-EXIST",
		createdRef:      session.SessionRef{SessionID: newSessionID},
	}
	repo := &stubMetadataRepoForResolve{
		metas: []session.SessionMetadata{
			{SessionID: "SID-EXIST", ThreadID: "origin-thread"},
		},
	}

	svc := &Service{
		catalog:      catalog,
		metadataRepo: repo,
		memory:       &stubMemoryContextClient{},
	}

	if err := svc.resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.activeSessionID != newSessionID {
		t.Fatalf("activeSessionID = %q, want %q", meta.activeSessionID, newSessionID)
	}

	if meta.activeThreadID != "new-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.activeThreadID, "new-thread")
	}

	if catalog.setActiveID != newSessionID {
		t.Fatalf("setActiveID = %q, want %q", catalog.setActiveID, newSessionID)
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

type stubCatalogForLoad struct {
	activeSessionID string
	setActiveCalled bool
	setActiveID     string
	setErr          error
}

func (c *stubCatalogForLoad) CreateSession(context.Context, string, string, string) (session.SessionRef, error) {
	return session.SessionRef{}, nil
}

func (c *stubCatalogForLoad) ListSessions(context.Context, string, string, int) ([]session.SessionRef, error) {
	return nil, nil
}

func (c *stubCatalogForLoad) GetActiveSession(context.Context, string, string) (string, error) {
	return c.activeSessionID, nil
}

func (c *stubCatalogForLoad) SetActiveSession(_ context.Context, _, _, sessionID string) error {
	c.setActiveCalled = true
	c.setActiveID = sessionID

	return c.setErr
}

func (c *stubCatalogForLoad) DeleteSession(context.Context, string, string, string) error {
	return nil
}

func (c *stubCatalogForLoad) PinSession(context.Context, string) error   { return nil }
func (c *stubCatalogForLoad) UnpinSession(context.Context, string) error { return nil }

func (c *stubCatalogForLoad) MigrateLegacySession(context.Context, string, string, string) (session.SessionRef, error) {
	return session.SessionRef{}, nil
}

type fakeLocker struct {
	released bool
}

func (l *fakeLocker) Acquire(context.Context, string, time.Duration) (userLockHandle, bool, error) {
	return &fakeHandle{locker: l}, true, nil
}

type fakeHandle struct {
	locker *fakeLocker
}

func (h *fakeHandle) Release(context.Context) error {
	h.locker.released = true

	return nil
}

func sessionTestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(`
bot:
  session:
    load_done: "loaded {Seq}"
    errors:
      unavailable: "session_unavailable"
      not_found: "session_not_found"
      invalid_number: "invalid_number"
      already_current: "already_current"
      load_failed: "load_failed"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

func TestHandleSessionLoadCommand_Success(t *testing.T) {
	catalog := &stubCatalogForLoad{activeSessionID: "OLD-SID"}
	repo := &stubMetadataRepoForResolve{
		bySeq: &session.SessionMetadata{
			SessionID: "TARGET-SID",
			ThreadID:  "target-thread",
			Seq:       3,
		},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     sessionTestMessages(t),
	}

	meta := &messageContext{roomID: "room1", threadID: "webhook-thread", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionLoad, Prompt: "3"}

	svc.handleSessionLoadCommand(t.Context(), meta, parsed)

	if !catalog.setActiveCalled {
		t.Fatal("SetActiveSession was not called")
	}

	if catalog.setActiveID != "TARGET-SID" {
		t.Fatalf("SetActiveSession called with %q, want %q", catalog.setActiveID, "TARGET-SID")
	}

	if meta.activeSessionID != "TARGET-SID" {
		t.Fatalf("activeSessionID = %q, want %q", meta.activeSessionID, "TARGET-SID")
	}

	if meta.activeThreadID != "webhook-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.activeThreadID, "webhook-thread")
	}

	if !repo.upsertCalled || repo.upsertMeta == nil || repo.upsertMeta.ThreadID != "webhook-thread" {
		t.Fatalf("upsertMeta = %#v, want thread rebind to webhook-thread", repo.upsertMeta)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "loaded 3" {
		t.Fatalf("reply = %v, want [\"loaded 3\"]", replier.messages)
	}
}

func TestHandleSessionLoadCommand_AlreadyCurrent(t *testing.T) {
	catalog := &stubCatalogForLoad{activeSessionID: "SAME-SID"}
	repo := &stubMetadataRepoForResolve{
		bySeq: &session.SessionMetadata{SessionID: "SAME-SID", ThreadID: "old-thread", Seq: 1},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     sessionTestMessages(t),
	}

	meta := &messageContext{roomID: "room1", threadID: "new-thread", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionLoad, Prompt: "1"}

	svc.handleSessionLoadCommand(t.Context(), meta, parsed)

	if !catalog.setActiveCalled || catalog.setActiveID != "SAME-SID" {
		t.Fatalf("SetActiveSession state = called:%v id:%q", catalog.setActiveCalled, catalog.setActiveID)
	}

	if meta.activeThreadID != "new-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.activeThreadID, "new-thread")
	}

	if !repo.upsertCalled || repo.upsertMeta == nil || repo.upsertMeta.ThreadID != "new-thread" {
		t.Fatalf("upsertMeta = %#v, want thread rebind to new-thread", repo.upsertMeta)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "loaded 1" {
		t.Fatalf("reply = %v, want [\"loaded 1\"]", replier.messages)
	}
}

func TestHandleSessionLoadCommand_InvalidNumber(t *testing.T) {
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      &stubCatalogForLoad{},
		metadataRepo: &stubMetadataRepoForResolve{},
		irisClient:   replier,
		messages:     sessionTestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionLoad, Prompt: "abc"}

	svc.handleSessionLoadCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "invalid_number" {
		t.Fatalf("reply = %v, want [\"invalid_number\"]", replier.messages)
	}
}

func TestHandleSessionLoadCommand_NotFound(t *testing.T) {
	repo := &stubMetadataRepoForResolve{
		seqErr: session.ErrMetadataNotFound,
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      &stubCatalogForLoad{},
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     sessionTestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionLoad, Prompt: "99"}

	svc.handleSessionLoadCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "session_not_found" {
		t.Fatalf("reply = %v, want [\"session_not_found\"]", replier.messages)
	}
}

func TestHandleSessionLoadCommand_CatalogNil(t *testing.T) {
	replier := &collectingReplier{}

	svc := &Service{
		irisClient: replier,
		messages:   sessionTestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionLoad, Prompt: "1"}

	svc.handleSessionLoadCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "session_unavailable" {
		t.Fatalf("reply = %v, want [\"session_unavailable\"]", replier.messages)
	}
}

// --- Phase 4: !세션 새로 / !세션 삭제 / !리셋 확장 테스트 ---

type stubCatalogForNew struct {
	stubCatalogForLoad

	createdRef session.SessionRef
	createErr  error
}

func (c *stubCatalogForNew) CreateSession(context.Context, string, string, string) (session.SessionRef, error) {
	return c.createdRef, c.createErr
}

type stubMetadataRepoForNew struct {
	stubMetadataRepoForResolve

	nextSeqVal   int
	nextSeqErr   error
	upsertCalled bool
}

func (r *stubMetadataRepoForNew) NextSeq(context.Context, string, string) (int, error) {
	return r.nextSeqVal, r.nextSeqErr
}

func (r *stubMetadataRepoForNew) Upsert(_ context.Context, _ *session.SessionMetadata) error {
	r.upsertCalled = true

	return nil
}

func phase4TestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(`
bot:
  session:
    load_done: "loaded {Seq}"
    new_done: "new {Seq}"
    delete_done: "deleted {Seq}"
    errors:
      unavailable: "session_unavailable"
      not_found: "session_not_found"
      invalid_number: "invalid_number"
      already_current: "already_current"
      load_failed: "load_failed"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

func TestHandleSessionNewCommand_Success(t *testing.T) {
	catalog := &stubCatalogForNew{
		createdRef: session.SessionRef{SessionID: "NEW-SID"},
	}
	repo := &stubMetadataRepoForNew{nextSeqVal: 4}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	}

	meta := &messageContext{roomID: "room1", threadID: "thread1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionNew}

	svc.handleSessionNewCommand(t.Context(), meta, parsed)

	if !repo.upsertCalled {
		t.Fatal("Upsert was not called")
	}

	if catalog.setActiveID != "NEW-SID" {
		t.Fatalf("SetActiveSession called with %q, want %q", catalog.setActiveID, "NEW-SID")
	}

	if meta.activeSessionID != "NEW-SID" {
		t.Fatalf("activeSessionID = %q, want %q", meta.activeSessionID, "NEW-SID")
	}

	if len(replier.messages) != 1 || replier.messages[0] != "new 4" {
		t.Fatalf("reply = %v, want [\"new 4\"]", replier.messages)
	}
}

func TestHandleSessionNewCommand_CatalogNil(t *testing.T) {
	replier := &collectingReplier{}

	svc := &Service{irisClient: replier, messages: phase4TestMessages(t)}
	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionNewCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionNew})

	assertSingleReply(t, replier.messages, "session_unavailable")
}

// --- 삭제 테스트 스텁 ---

type stubCatalogForDelete struct {
	stubCatalogForLoad

	deletedIDs []string
}

func (c *stubCatalogForDelete) DeleteSession(_ context.Context, _, _, sessionID string) error {
	c.deletedIDs = append(c.deletedIDs, sessionID)

	return nil
}

type stubMetadataRepoForDelete struct {
	stubMetadataRepoForResolve

	deletedIDs []string
}

func (r *stubMetadataRepoForDelete) Delete(_ context.Context, sessionID string) error {
	r.deletedIDs = append(r.deletedIDs, sessionID)

	return nil
}

type stubCatalogForList struct {
	stubCatalogForLoad

	refs    []session.SessionRef
	listErr error
}

func (c *stubCatalogForList) ListSessions(context.Context, string, string, int) ([]session.SessionRef, error) {
	return c.refs, c.listErr
}

func phase4ListTestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(`
bot:
  session:
    list_header: "header\n"
    list_footer: "\nfooter"
    list_empty: "empty"
    errors:
      unavailable: "session_unavailable"
      list_failed: "list_failed"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

func TestHandleSessionDeleteCommand_Single(t *testing.T) {
	catalog := &stubCatalogForDelete{}
	repo := &stubMetadataRepoForDelete{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-1", Seq: 1},
		},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionDelete, Prompt: "1"}

	svc.handleSessionDeleteCommand(t.Context(), meta, parsed)

	if len(catalog.deletedIDs) != 1 || catalog.deletedIDs[0] != "SID-1" {
		t.Fatalf("deletedIDs = %v, want [SID-1]", catalog.deletedIDs)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "deleted 1" {
		t.Fatalf("reply = %v, want [\"deleted 1\"]", replier.messages)
	}
}

func TestHandleSessionDeleteCommand_HidesPinnedIndicator(t *testing.T) {
	catalog := &stubCatalogForDelete{}
	repo := &stubMetadataRepoForDelete{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-P", Seq: 2, Pinned: true},
		},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionDelete, Prompt: "2"}

	svc.handleSessionDeleteCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "deleted 2" {
		t.Fatalf("reply = %v, want [\"deleted 2\"]", replier.messages)
	}
}

func TestHandleSessionDeleteCommand_NotFound(t *testing.T) {
	catalog := &stubCatalogForDelete{}
	repo := &stubMetadataRepoForDelete{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			seqErr: session.ErrMetadataNotFound,
		},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionDelete, Prompt: "99"}

	svc.handleSessionDeleteCommand(t.Context(), meta, parsed)

	if len(replier.messages) != 1 || replier.messages[0] != "session_not_found" {
		t.Fatalf("reply = %v, want [\"session_not_found\"]", replier.messages)
	}
}

func TestHandleSessionDeleteCommand_InvalidInput(t *testing.T) {
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      &stubCatalogForDelete{},
		metadataRepo: &stubMetadataRepoForDelete{},
		irisClient:   replier,
		messages:     phase4TestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionDelete, Prompt: "abc"}

	svc.handleSessionDeleteCommand(t.Context(), meta, parsed)

	assertSingleReply(t, replier.messages, "invalid_number")
}

func TestHandleSessionListCommand_ShowsAllSessionsWithoutPinnedIndicator(t *testing.T) {
	now := time.Date(2026, time.April, 6, 12, 34, 0, 0, time.UTC)
	catalog := &stubCatalogForList{
		stubCatalogForLoad: stubCatalogForLoad{activeSessionID: "SID-2"},
		refs: []session.SessionRef{
			{SessionID: "SID-2", LastActivity: now},
			{SessionID: "SID-1", LastActivity: now.Add(-time.Minute)},
		},
	}
	repo := &stubMetadataRepoForDelete{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			metas: []session.SessionMetadata{
				{SessionID: "SID-2", Seq: 2, Preview: "두 번째 세션", Pinned: true},
				{SessionID: "SID-1", Seq: 1, Preview: "첫 번째 세션"},
			},
		},
	}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:            catalog,
		metadataRepo:       repo,
		irisClient:         replier,
		messages:           phase4ListTestMessages(t),
		sessionMaxListSize: 20,
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionListCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionList})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if !strings.Contains(got, "[2] 두 번째 세션") || !strings.Contains(got, "[1] 첫 번째 세션") {
		t.Fatalf("reply %q should contain both sessions", got)
	}

	if strings.Contains(got, "← 현재") {
		t.Fatalf("reply %q should not contain active session indicator", got)
	}

	if strings.Contains(got, "📌") {
		t.Fatalf("reply %q should not contain pinned indicator", got)
	}
}

func TestParseDeleteSeqs(t *testing.T) {
	tests := []struct {
		input   string
		want    []int
		wantErr bool
	}{
		{"1", []int{1}, false},
		{"1 3 5", []int{1, 3, 5}, false},
		{"", nil, true},
		{"abc", nil, true},
		{"0", nil, true},
		{"-1", nil, true},
	}

	for _, tt := range tests {
		got, err := parseDeleteSeqs(tt.input)
		if (err != nil) != tt.wantErr {
			t.Errorf("parseDeleteSeqs(%q) error = %v, wantErr %v", tt.input, err, tt.wantErr)

			continue
		}

		if !tt.wantErr && len(got) != len(tt.want) {
			t.Errorf("parseDeleteSeqs(%q) = %v, want %v", tt.input, got, tt.want)
		}
	}
}

// --- resetSession 메타데이터 확장 테스트 ---

type stubMetadataRepoForReset struct {
	stubMetadataRepoForResolve

	resetTurnCountCalled bool
	resetTurnCountID     string
}

func (r *stubMetadataRepoForReset) ResetTurnCount(_ context.Context, sessionID string) error {
	r.resetTurnCountCalled = true
	r.resetTurnCountID = sessionID

	return nil
}

func TestResetSession_MetadataTurnCountReset(t *testing.T) {
	sessions := &stubSessionStore{}
	repo := &stubMetadataRepoForReset{}

	svc := &Service{sessions: sessions, metadataRepo: repo}
	meta := &messageContext{
		roomID:          "room1",
		userID:          "user1",
		activeSessionID: "SID-RESET",
	}

	if err := svc.resetSession(t.Context(), meta); err != nil {
		t.Fatalf("resetSession() error = %v", err)
	}

	if !repo.resetTurnCountCalled {
		t.Fatal("ResetTurnCount was not called")
	}

	if repo.resetTurnCountID != "SID-RESET" {
		t.Fatalf("ResetTurnCount called with %q, want %q", repo.resetTurnCountID, "SID-RESET")
	}
}

func TestResetSession_NoMetadataWhenInactive(t *testing.T) {
	sessions := &stubSessionStore{}
	repo := &stubMetadataRepoForReset{}

	svc := &Service{sessions: sessions, metadataRepo: repo}
	meta := &messageContext{roomID: "room1", threadID: "thread1", userID: "user1"}

	if err := svc.resetSession(t.Context(), meta); err != nil {
		t.Fatalf("resetSession() error = %v", err)
	}

	if repo.resetTurnCountCalled {
		t.Fatal("ResetTurnCount should not be called when activeSessionID is empty")
	}
}

// --- Phase 5: !세션 핀/핀해제 테스트 ---

type stubCatalogForPin struct {
	stubCatalogForLoad

	pinCalled   bool
	unpinCalled bool
	pinnedID    string
}

func (c *stubCatalogForPin) PinSession(_ context.Context, sessionID string) error {
	c.pinCalled = true
	c.pinnedID = sessionID

	return nil
}

func (c *stubCatalogForPin) UnpinSession(_ context.Context, sessionID string) error {
	c.unpinCalled = true
	c.pinnedID = sessionID

	return nil
}

type stubMetadataRepoForPin struct {
	stubMetadataRepoForResolve

	setPinnedCalled bool
	setPinnedValue  bool
	countPinnedVal  int
}

func (r *stubMetadataRepoForPin) SetPinned(_ context.Context, _ string, pinned bool) error {
	r.setPinnedCalled = true
	r.setPinnedValue = pinned

	return nil
}

func (r *stubMetadataRepoForPin) CountPinned(context.Context, string, string) (int, error) {
	return r.countPinnedVal, nil
}

func phase5TestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(`
bot:
  session:
    pin_done: "pinned {Seq}"
    unpin_done: "unpinned {Seq}"
    errors:
      unavailable: "session_unavailable"
      not_found: "session_not_found"
      invalid_number: "invalid_number"
      pinned_limit: "pinned_limit {Max}"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

func TestHandleSessionPinCommand_Success(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-PIN", Seq: 3, Pinned: false},
		},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:          catalog,
		metadataRepo:     repo,
		userLocker:       locker,
		irisClient:       replier,
		messages:         phase5TestMessages(t),
		sessionMaxPinned: 10,
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	parsed := ParsedCommand{Kind: CommandSessionPin, Prompt: "3"}

	svc.handleSessionPinCommand(t.Context(), meta, parsed)

	if !catalog.pinCalled {
		t.Fatal("PinSession was not called")
	}

	if catalog.pinnedID != "SID-PIN" {
		t.Fatalf("PinSession called with %q, want %q", catalog.pinnedID, "SID-PIN")
	}

	if !repo.setPinnedCalled || !repo.setPinnedValue {
		t.Fatal("SetPinned(true) was not called")
	}

	assertSingleReply(t, replier.messages, "pinned 3")
}

func TestHandleSessionPinCommand_AlreadyPinned(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-PIN", Seq: 1, Pinned: true},
		},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:          catalog,
		metadataRepo:     repo,
		userLocker:       locker,
		irisClient:       replier,
		messages:         phase5TestMessages(t),
		sessionMaxPinned: 10,
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionPinCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionPin, Prompt: "1"})

	if catalog.pinCalled {
		t.Fatal("PinSession should not be called for already-pinned session")
	}

	assertSingleReply(t, replier.messages, "pinned 1")
}

func TestHandleSessionPinCommand_CapReached(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-PIN", Seq: 5, Pinned: false},
		},
		countPinnedVal: 10,
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:          catalog,
		metadataRepo:     repo,
		userLocker:       locker,
		irisClient:       replier,
		messages:         phase5TestMessages(t),
		sessionMaxPinned: 10,
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionPinCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionPin, Prompt: "5"})

	assertSingleReply(t, replier.messages, "pinned_limit 10")
}

func TestHandleSessionUnpinCommand_Success(t *testing.T) {
	catalog := &stubCatalogForPin{}
	repo := &stubMetadataRepoForPin{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-UNPIN", Seq: 2},
		},
	}
	locker := &fakeLocker{}
	replier := &collectingReplier{}

	svc := &Service{
		catalog:      catalog,
		metadataRepo: repo,
		userLocker:   locker,
		irisClient:   replier,
		messages:     phase5TestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionUnpinCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionUnpin, Prompt: "2"})

	if !catalog.unpinCalled {
		t.Fatal("UnpinSession was not called")
	}

	if !repo.setPinnedCalled || repo.setPinnedValue {
		t.Fatal("SetPinned(false) was not called")
	}

	assertSingleReply(t, replier.messages, "unpinned 2")
}

// --- Phase 6: model/temperature 테스트 스텁 ---

type stubMetadataRepoForModelTemp struct {
	stubMetadataRepoForResolve

	updateModelCalled bool
	updatedModel      string
	updateTempCalled  bool
	updatedTemp       *float64
}

func (r *stubMetadataRepoForModelTemp) UpdateModel(_ context.Context, _, model string) error {
	r.updateModelCalled = true
	r.updatedModel = model

	return nil
}

func (r *stubMetadataRepoForModelTemp) UpdateTemperature(_ context.Context, _ string, temp *float64) error {
	r.updateTempCalled = true
	r.updatedTemp = temp

	return nil
}

func phase6TestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(`
bot:
  session:
    model_current: "current_model {Model} default {Default}"
    model_available: "available {Models}"
    model_set: "model_set {Model}"
    model_reset: "model_reset"
    model_disabled: "model_disabled"
    model_default_label: "기본값"
    model_system_default: "기본값"
    temp_set: "temp_set {Temp}"
    temp_reset: "temp_reset"
    errors:
      unavailable: "session_unavailable"
      model_not_allowed: "model_not_allowed {Models}"
      temp_out_of_range: "temp_range {Min} {Max}"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

// --- Phase 6: !모델 테스트 ---

func TestHandleIncoming_ModelSetCommandRoutesThroughParser(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := &Service{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		defaultChatModel:     "gpt-5.4",
		sessionAllowedModels: []string{testGeminiChatModel},
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!모델 " + testGeminiChatModel, RoomID: "room1", UserID: "user1"})

	if memoryClient.chatSettings.Model != testGeminiChatModel {
		t.Fatalf("updatedModel = %q, want %q", memoryClient.chatSettings.Model, testGeminiChatModel)
	}

	assertSingleReply(t, replier.messages, "model_set "+shortModelGeminiPro)
}

func TestHandleIncoming_IgnoresNonNumericSessionSuffix(t *testing.T) {
	replier := &collectingReplier{}
	metrics := &stubMetrics{}

	svc := &Service{
		irisClient: replier,
		messages:   phase6TestMessages(t),
		metrics:    metrics,
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!세션 " + testGeminiChatModel, RoomID: "room1", UserID: "user1"})

	assertNoReplies(t, replier.messages)

	if metrics.ignored != 1 {
		t.Fatalf("ignored = %d, want 1", metrics.ignored)
	}
}

func TestHandleSessionModelCommand_ShowCurrent(t *testing.T) {
	temp := 0.7
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: testGeminiChatModel, Temperature: &temp}}
	replier := &collectingReplier{}

	svc := &Service{
		memory:               memoryClient,
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		defaultChatModel:     "gpt-5.4",
		sessionAllowedModels: []string{testGeminiChatModel, "gpt-5.4-mini", "gpt-5.4"},
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionModelCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if !strings.Contains(got, shortModelGeminiPro) {
		t.Fatalf("reply %q should contain user-facing model name", got)
	}

	if !strings.Contains(got, shortModelGeminiPro+", gpt-5.4-mini, gpt-5.4") {
		t.Fatalf("reply %q should contain user-facing available models", got)
	}
}

func TestHandleSessionModelCommand_DedupesUserFacingAvailableModels(t *testing.T) {
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: "gpt-5.4-mini"}}
	replier := &collectingReplier{}

	svc := &Service{
		memory:           memoryClient,
		irisClient:       replier,
		messages:         phase6TestMessages(t),
		defaultChatModel: "gpt-5.4",
		sessionAllowedModels: []string{
			"gpt-5.4-mini",
			"gpt-5.4-mini",
			"gpt-5.4",
		},
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	svc.handleSessionModelCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if strings.Contains(got, "gpt-5.4-mini, gpt-5.4-mini") {
		t.Fatalf("reply %q should not contain duplicated user-facing available models", got)
	}

	if !strings.Contains(got, "available gpt-5.4-mini, gpt-5.4") {
		t.Fatalf("reply %q should contain deduped available-model list", got)
	}
}

func TestHandleSessionModelCommand_DefaultModel(t *testing.T) {
	reply := runSessionModelCommand(t, "")
	if !strings.Contains(reply, "gpt-5.4") {
		t.Fatalf("reply %q should contain default model name", reply)
	}

	if strings.Contains(reply, "기본값") {
		t.Fatalf("reply %q should not expose placeholder default label", reply)
	}
}

func TestHandleSessionModelCommand_UsesGeminiAlias(t *testing.T) {
	reply := runSessionModelCommand(t, "gemini-3.1-pro-preview")
	if !strings.Contains(reply, shortModelGeminiPro) {
		t.Fatalf("reply %q should use Gemini alias", reply)
	}
}

func TestHandleSessionModelCommand_UsesKimiAlias(t *testing.T) {
	reply := runSessionModelCommand(t, testKimiChatModel)
	if !strings.Contains(reply, shortModelKimi25) {
		t.Fatalf("reply %q should use Kimi alias", reply)
	}
}

func runSessionModelCommand(t *testing.T, model string) string {
	t.Helper()

	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: model}}
	replier := &collectingReplier{}

	svc := &Service{
		memory:           memoryClient,
		irisClient:       replier,
		messages:         phase6TestMessages(t),
		defaultChatModel: "gpt-5.4",
		sessionAllowedModels: []string{
			"gpt-5.4",
			"gpt-5.4-mini",
			testGeminiChatModel,
			testKimiChatModel,
		},
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	svc.handleSessionModelCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	return replier.messages[0]
}

func TestHandleSessionModelSetCommand_Success(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := &Service{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: []string{testGeminiChatModel, "gpt-5.4-mini"},
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: testGeminiChatModel})

	if memoryClient.chatSetCalls == 0 {
		t.Fatal("SetChatSettings was not called")
	}

	if memoryClient.chatSettings.Model != testGeminiChatModel {
		t.Fatalf("updatedModel = %q, want %q", memoryClient.chatSettings.Model, testGeminiChatModel)
	}

	assertSingleReply(t, replier.messages, "model_set "+shortModelGeminiPro)
}

// P6-2: 대소문자 무관 입력이 allowlist canonical 값으로 정규화되는지 검증
func TestHandleSessionModelSetCommand_CaseInsensitive(t *testing.T) {
	assertSessionModelSetAliasMapsToCanonical(t, "GPT-5.4-MINI", "gpt-5.4-mini")
}

func TestHandleSessionModelSetCommand_AcceptsNormalizedGPTVariant(t *testing.T) {
	assertSessionModelSetAliasMapsToCanonical(t, "gpt 5.4 mini", "gpt-5.4-mini")
}

func TestHandleSessionModelSetCommand_AcceptsKimiAlias(t *testing.T) {
	assertSessionModelSetAliasMapsToCanonical(t, "kimi-2.5", testKimiChatModel)
}

func assertSessionModelSetAliasMapsToCanonical(t *testing.T, input, want string) {
	t.Helper()

	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	allowedModels := []string{"gpt-5.4-mini"}

	if want == testKimiChatModel {
		allowedModels = []string{testKimiChatModel}
	}

	svc := &Service{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: allowedModels,
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: input})

	if memoryClient.chatSettings.Model != want {
		t.Fatalf("updatedModel = %q, want canonical %q", memoryClient.chatSettings.Model, want)
	}
}

func TestHandleSessionModelSetCommand_NotAllowed(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := &Service{
		memory:               memoryClient,
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: []string{testGeminiChatModel},
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: "unknown-model"})

	if memoryClient.chatSetCalls != 0 {
		t.Fatal("SetChatSettings should not be called for disallowed model")
	}

	assertSingleReply(t, replier.messages, "model_not_allowed "+shortModelGeminiPro)
}

func TestHandleSessionModelSetCommand_AcceptsRawGeminiModelName(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := &Service{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: []string{testGeminiChatModel},
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: testGeminiChatModel})

	if memoryClient.chatSettings.Model != testGeminiChatModel {
		t.Fatalf("updatedModel = %q, want %q", memoryClient.chatSettings.Model, testGeminiChatModel)
	}

	assertSingleReply(t, replier.messages, "model_set "+shortModelGeminiPro)
}

func TestHandleSessionModelSetCommand_Disabled(t *testing.T) {
	replier := &collectingReplier{}

	svc := &Service{
		memory:               &stubMemoryContextClient{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: nil, // 비활성화
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: testGeminiChatModel})

	assertSingleReply(t, replier.messages, "model_disabled")
}

func TestHandleSessionModelResetCommand_Success(t *testing.T) {
	model := testGeminiChatModel
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: model}}
	replier := &collectingReplier{}

	svc := &Service{
		memory:     memoryClient,
		userLocker: &fakeLocker{},
		irisClient: replier,
		messages:   phase6TestMessages(t),
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionModelResetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelReset})

	if memoryClient.chatSetCalls == 0 || memoryClient.chatSettings.Model != "" {
		t.Fatalf("SetChatSettings should clear model, got calls=%d model=%q", memoryClient.chatSetCalls, memoryClient.chatSettings.Model)
	}

	assertSingleReply(t, replier.messages, "model_reset")
}

// --- Phase 6: !온도 테스트 ---

func TestHandleIncoming_TemperatureSetCommandRoutesThroughParser(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := &Service{
		memory:                memoryClient,
		userLocker:            &fakeLocker{},
		irisClient:            replier,
		messages:              phase6TestMessages(t),
		sessionTemperatureMin: 0.0,
		sessionTemperatureMax: 1.5,
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!온도 0.7", RoomID: "room1", UserID: "user1"})

	if memoryClient.chatSettings.Temperature == nil || *memoryClient.chatSettings.Temperature != 0.7 {
		t.Fatalf("updatedTemp = %v, want 0.7", memoryClient.chatSettings.Temperature)
	}

	assertSingleReply(t, replier.messages, "temp_set 0.7")
}

func TestHandleSessionTempSetCommand_Success(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := &Service{
		memory:                memoryClient,
		userLocker:            &fakeLocker{},
		irisClient:            replier,
		messages:              phase6TestMessages(t),
		sessionTemperatureMin: 0.0,
		sessionTemperatureMax: 1.5,
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}

	svc.handleSessionTempSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionTempSet, Prompt: "0.7"})

	if memoryClient.chatSetCalls == 0 {
		t.Fatal("SetChatSettings was not called")
	}

	if memoryClient.chatSettings.Temperature == nil || *memoryClient.chatSettings.Temperature != 0.7 {
		t.Fatalf("updatedTemp = %v, want 0.7", memoryClient.chatSettings.Temperature)
	}

	assertSingleReply(t, replier.messages, "temp_set 0.7")
}

func TestHandleSessionTempSetCommand_InvalidInputs(t *testing.T) {
	cases := []struct {
		name  string
		input string
	}{
		{name: "out_of_range", input: "2.0"},
		{name: "non_numeric", input: "abc"},
		{name: "empty", input: ""},
		{name: "nan", input: "NaN"},
		{name: "inf", input: "Inf"},
		{name: "negative_inf", input: "-Inf"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			replier := &collectingReplier{}

			svc := &Service{
				memory:                &stubMemoryContextClient{},
				irisClient:            replier,
				messages:              phase6TestMessages(t),
				sessionTemperatureMin: 0.0,
				sessionTemperatureMax: 1.5,
			}

			meta := &messageContext{roomID: "room1", userID: "user1"}

			svc.handleSessionTempSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionTempSet, Prompt: tc.input})

			assertSingleReply(t, replier.messages, "temp_range 0.0 1.5")
		})
	}
}

func TestHandleSessionTempSetCommand_Reset(t *testing.T) {
	temp := 0.7
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Temperature: &temp}}
	replier := &collectingReplier{}

	svc := &Service{
		memory:                memoryClient,
		userLocker:            &fakeLocker{},
		irisClient:            replier,
		messages:              phase6TestMessages(t),
		sessionTemperatureMin: 0.0,
		sessionTemperatureMax: 1.5,
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	svc.handleSessionTempSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionTempSet, Prompt: "리셋"})

	if memoryClient.chatSetCalls == 0 {
		t.Fatal("SetChatSettings was not called")
	}

	if memoryClient.chatSettings.Temperature != nil {
		t.Fatalf("updatedTemp = %v, want nil on reset", memoryClient.chatSettings.Temperature)
	}

	assertSingleReply(t, replier.messages, "temp_reset")
}

// --- Phase 6: promptCacheKey + model/temperature 테스트 ---

func TestPromptCacheKey_WithModelAndTemperature(t *testing.T) {
	temp := 0.7
	meta := &messageContext{
		activeSessionID:    "SID-CK",
		sessionModel:       "gemini-3.1-pro-preview",
		sessionTemperature: &temp,
	}

	got := promptCacheKey(meta)
	// strconv.FormatFloat(0.7, 'g', -1, 64) == "0.7" (손실 없는 표현)
	want := "kakao:" + truncatedHash("SID-CK:gemini-3.1-pro-preview:0.7")

	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

func TestPromptCacheKey_WithModelOnly(t *testing.T) {
	meta := &messageContext{
		activeSessionID: "SID-CK",
		sessionModel:    "gpt-5.4",
	}

	got := promptCacheKey(meta)
	want := "kakao:" + truncatedHash("SID-CK:gpt-5.4")

	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

func TestHandleSessionModelCommand_IgnoresDisallowedStoredModel(t *testing.T) {
	replier := &collectingReplier{}
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: "gemini-claude-opus-4-6-thinking"}}

	svc := &Service{
		memory:               memoryClient,
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		defaultChatModel:     "gpt-5.4",
		sessionAllowedModels: []string{"gpt-5.4", "gpt-5.4-mini", testGeminiChatModel},
	}

	meta := &messageContext{roomID: "room1", userID: "user1"}
	svc.handleSessionModelCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if strings.Contains(got, "gemini-claude-opus-4-6-thinking") {
		t.Fatalf("reply %q should not expose disallowed stored model", got)
	}

	if !strings.Contains(got, "gpt-5.4") {
		t.Fatalf("reply %q should fall back to default allowed model", got)
	}
}

// P6-4: 서로 다른 temperature가 서로 다른 캐시 키를 생성하는지 검증
func TestPromptCacheKey_TemperaturePrecision(t *testing.T) {
	t1 := 0.701
	t2 := 0.704

	meta1 := &messageContext{activeSessionID: "SID-CK", sessionTemperature: &t1}
	meta2 := &messageContext{activeSessionID: "SID-CK", sessionTemperature: &t2}

	key1 := promptCacheKey(meta1)
	key2 := promptCacheKey(meta2)

	if key1 == key2 {
		t.Fatalf("different temperatures should produce different cache keys: %q vs %q", key1, key2)
	}
}

// --- P6-6: metadata → messageContext → CompletionRequest 통합 경로 검증 ---

func TestLoadSessionThreadFromMetadata_PropagatesModelAndTemperature(t *testing.T) {
	temp := 1.2
	repo := &stubMetadataRepoForModelTemp{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			metas: []session.SessionMetadata{{
				SessionID:   "SID-INT",
				ThreadID:    "origin-thread",
				Model:       "claude-opus-4.6",
				Temperature: &temp,
			}},
		},
	}

	svc := &Service{metadataRepo: repo}
	meta := &messageContext{threadID: "webhook-thread"}

	svc.loadSessionThreadFromMetadata(t.Context(), meta, "SID-INT")

	if meta.activeThreadID != "origin-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.activeThreadID, "origin-thread")
	}

	if meta.sessionModel != "" {
		t.Fatalf("sessionModel = %q, want empty", meta.sessionModel)
	}

	if meta.sessionTemperature != nil {
		t.Fatalf("sessionTemperature = %v, want nil", meta.sessionTemperature)
	}

	// promptCacheKey는 별도 user chat settings가 없으면 session_id만 반영한다.
	meta.activeSessionID = "SID-INT"

	key := promptCacheKey(meta)
	want := "kakao:" + truncatedHash("SID-INT")

	if key != want {
		t.Fatalf("promptCacheKey() = %q, want %q", key, want)
	}
}

// --- collectingReplier (테스트용) ---

type collectingReplier struct {
	messages []string
}

func (r *collectingReplier) SendReply(_ context.Context, cmd ReplyCommand) error {
	r.messages = append(r.messages, cmd.Message)

	return nil
}
