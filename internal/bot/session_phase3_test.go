package bot

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	testGeminiChatModel = "gemini-3.1-pro-preview"
	testKimiChatModel   = "kimi-k2.6"
)

// --- messageContext 헬퍼 테스트 ---

func assertSessionKeyArgs(t *testing.T, meta *messageContext, want sessionStoreKeys) {
	t.Helper()

	keys := meta.sessionKeyArgs()
	if keys != want {
		t.Fatalf("sessionKeyArgs() = (%q, %q, %q), want (%q, %q, %q)",
			keys.roomID, keys.threadID, keys.userID, want.roomID, want.threadID, want.userID)
	}
}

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

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		memory:       &stubMemoryContextClient{},
	})

	if err := (sessionController{svc}).resolveActiveSession(t.Context(), meta); err != nil {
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
    errors:
      unavailable: "session_unavailable"
      model_not_allowed: "model_not_allowed {Models}"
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

func runSessionModelCommand(t *testing.T, model string) string {
	t.Helper()

	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: model}}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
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
	})

	meta := &messageContext{roomID: "room1", userID: "user1"}
	(sessionController{svc}).handleSessionModelCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	return replier.messages[0]
}

func assertSessionModelSetAliasMapsToCanonical(t *testing.T, input, want string) {
	t.Helper()

	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	var allowedModels []string

	switch want {
	case "gpt-5.4-mini":
		allowedModels = []string{"gpt-5.4-mini"}
	case testKimiChatModel:
		allowedModels = []string{testKimiChatModel}
	default:
		allowedModels = []string{want}
	}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: allowedModels,
	})

	meta := &messageContext{roomID: "room1", userID: "user1"}

	(sessionController{svc}).handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: input})

	if memoryClient.chatSettings.Model != want {
		t.Fatalf("updatedModel = %q, want canonical %q", memoryClient.chatSettings.Model, want)
	}
}

type collectingReplier struct {
	messages []string
}

func (r *collectingReplier) SendReply(_ context.Context, cmd ReplyCommand) error {
	r.messages = append(r.messages, cmd.Message)

	return nil
}
