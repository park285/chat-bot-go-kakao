package sessioncmd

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

	keys := meta.SessionKeyArgs()
	if keys != want {
		t.Fatalf("sessionKeyArgs() = (%q, %q, %q), want (%q, %q, %q)",
			keys.RoomID, keys.ThreadID, keys.UserID, want.RoomID, want.ThreadID, want.UserID)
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

func (c *stubCatalogForResolve) PinSession(context.Context, string) error { return nil }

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

func (r *stubMetadataRepoForResolve) Delete(context.Context, string) error { return nil }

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
		activeSessionID: testSessionIDExist,
		createdRef:      session.SessionRef{SessionID: newSessionID},
	}
	repo := &stubMetadataRepoForResolve{
		metas: []session.SessionMetadata{
			{SessionID: testSessionIDExist, ThreadID: testOriginThread},
		},
	}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
		memory:       &stubMemoryContextClient{},
	})

	if err := (Controller{Deps: svc.Deps()}).resolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if meta.ActiveSessionID != newSessionID {
		t.Fatalf("activeSessionID = %q, want %q", meta.ActiveSessionID, newSessionID)
	}

	if meta.ActiveThreadID != testNewThread {
		t.Fatalf("activeThreadID = %q, want %q", meta.ActiveThreadID, testNewThread)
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

func (c *stubCatalogForLoad) PinSession(context.Context, string) error { return nil }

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
	refs       []session.SessionRef
	listErr    error
	listLimit  int
	createHits int
}

func (c *stubCatalogForNew) CreateSession(context.Context, string, string, string) (session.SessionRef, error) {
	c.createHits++

	return c.createdRef, c.createErr
}

func (c *stubCatalogForNew) ListSessions(_ context.Context, _, _ string, limit int) ([]session.SessionRef, error) {
	c.listLimit = limit

	return c.refs, c.listErr
}

type stubMetadataRepoForNew struct {
	stubMetadataRepoForResolve

	nextSeqVal   int
	nextSeqErr   error
	upsertCalled bool
	nextHits     int
}

func (r *stubMetadataRepoForNew) NextSeq(context.Context, string, string) (int, error) {
	r.nextHits++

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
