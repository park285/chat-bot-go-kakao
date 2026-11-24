package sessioncmd

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubCatalogForResolve struct {
	activeSessionID string
	activeErr       error
	createErr       error
	setActiveID     string
	setActiveErr    error
	deletedID       string
}

func (c *stubCatalogForResolve) CreateSession(_ context.Context, _, _, sessionID string) (session.SessionRef, error) {
	if c.createErr == nil {
		c.setActiveID = sessionID
	}

	return session.SessionRef{SessionID: sessionID}, c.createErr
}

func (c *stubCatalogForResolve) ListSessions(context.Context, string, string, int) ([]session.SessionRef, error) {
	return nil, nil
}

func (c *stubCatalogForResolve) GetActiveSession(context.Context, string, string) (string, error) {
	return c.activeSessionID, c.activeErr
}

func (c *stubCatalogForResolve) SetActiveSession(_ context.Context, _, _, sessionID string) error {
	c.setActiveID = sessionID

	return c.setActiveErr
}

func (c *stubCatalogForResolve) LoadSession(ctx context.Context, binding session.ThreadBinding) error {
	return c.SetActiveSession(ctx, binding.RoomID, binding.UserID, binding.SessionID)
}

func (c *stubCatalogForResolve) DeleteSession(_ context.Context, _, _, sessionID string) error {
	c.deletedID = sessionID

	return nil
}

func (c *stubCatalogForResolve) PinSession(context.Context, string) error { return nil }

func (c *stubCatalogForResolve) UnpinSession(context.Context, string) error { return nil }

func assertResolveActiveSessionCreatesFreshSession(t *testing.T, meta *types.MessageContext) {
	t.Helper()

	catalog := &stubCatalogForResolve{
		activeSessionID: testSessionIDExist,
	}
	repo := &stubMetadataRepoForResolve{}

	svc := newPartialServiceForTest(partialServiceForTest{
		catalog:      catalog,
		metadataRepo: repo,
	})

	if err := (Controller{Deps: svc.Deps()}).ResolveActiveSession(t.Context(), meta); err != nil {
		t.Fatalf("err = %v", err)
	}

	if repo.upsertMeta == nil || !session.ValidateSessionID(meta.ActiveSessionID) || meta.ActiveSessionID != repo.upsertMeta.SessionID {
		t.Fatalf("activeSessionID = %q, metadata=%#v", meta.ActiveSessionID, repo.upsertMeta)
	}

	if meta.SessionOriginThreadID != testNewThread {
		t.Fatalf("activeThreadID = %q, want %q", meta.SessionOriginThreadID, testNewThread)
	}

	if catalog.setActiveID != meta.ActiveSessionID {
		t.Fatalf("setActiveID = %q, want %q", catalog.setActiveID, meta.ActiveSessionID)
	}
}

type stubCatalogForLoad struct {
	activeSessionID string
	binding         session.ThreadBinding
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

func (c *stubCatalogForLoad) LoadSession(ctx context.Context, binding session.ThreadBinding) error {
	if c.setErr != nil {
		return c.setErr
	}

	c.binding = binding

	return c.SetActiveSession(ctx, binding.RoomID, binding.UserID, binding.SessionID)
}

func (c *stubCatalogForLoad) DeleteSession(context.Context, string, string, string) error {
	return nil
}

func (c *stubCatalogForLoad) PinSession(context.Context, string) error { return nil }

func (c *stubCatalogForLoad) UnpinSession(context.Context, string) error { return nil }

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
      delete_retry_required: "delete_retry_required"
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

	createErr  error
	refs       []session.SessionRef
	listErr    error
	listLimit  int
	createHits int
}

func (c *stubCatalogForNew) CreateSession(_ context.Context, _, _, sessionID string) (session.SessionRef, error) {
	c.createHits++
	if c.createErr == nil {
		c.setActiveID = sessionID
	}

	return session.SessionRef{SessionID: sessionID}, c.createErr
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
	upsertHook   func(*session.SessionMetadata) error
	nextHits     int
}

func (r *stubMetadataRepoForNew) NextSeq(context.Context, string, string) (int, error) {
	r.nextHits++

	return r.nextSeqVal, r.nextSeqErr
}

func (r *stubMetadataRepoForNew) Upsert(_ context.Context, meta *session.SessionMetadata) error {
	r.upsertCalled = true
	r.upsertMeta = meta

	if r.upsertHook != nil {
		return r.upsertHook(meta)
	}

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
      delete_retry_required: "delete_retry_required"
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
