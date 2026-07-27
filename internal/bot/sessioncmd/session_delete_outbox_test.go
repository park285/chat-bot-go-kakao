package sessioncmd

import (
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestHandleSessionDeletePreparesThenCommitsOutboxAroundCatalogDeletion(t *testing.T) {
	events := make([]string, 0, 4)
	catalog := &orderedDeleteCatalog{events: &events}
	repo := &orderedDeleteMetadataRepo{
		stubMetadataRepoForDelete: stubMetadataRepoForDelete{
			stubMetadataRepoForResolve: stubMetadataRepoForResolve{
				bySeq: &session.SessionMetadata{SessionID: "SID-DELETE", Seq: 1},
			},
		},
		events: &events,
	}
	coordinator := &stubSessionDeletionCoordinator{events: &events}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: coordinator,
		irisClient: replier, messages: phase4TestMessages(t),
	})

	(Controller{Deps: svc.Deps()}).handleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)

	want := []string{"prepare:SID-DELETE", "catalog:SID-DELETE", "commit:SID-DELETE", "metadata:SID-DELETE"}
	if len(events) != len(want) {
		t.Fatalf("delete events = %v, want %v", events, want)
	}

	for i := range want {
		if events[i] != want[i] {
			t.Fatalf("delete events = %v, want %v", events, want)
		}
	}
}

func TestHandleSessionDeleteStopsWhenOutboxPreparationFails(t *testing.T) {
	catalog := &stubCatalogForDelete{}
	repo := &stubMetadataRepoForDelete{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-DELETE", Seq: 1},
		},
	}
	coordinator := &stubSessionDeletionCoordinator{prepareErr: errors.New("prepare unavailable")}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: coordinator,
		irisClient: replier, messages: phase4TestMessages(t),
	})

	(Controller{Deps: svc.Deps()}).handleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)

	if len(catalog.deletedIDs) != 0 || len(repo.deletedIDs) != 0 {
		t.Fatalf("session deletion continued after cancellation failure: catalog=%v metadata=%v", catalog.deletedIDs, repo.deletedIDs)
	}

	assertSingleReply(t, replier.messages, "delete_retry_required")
}

func TestHandleSessionDeleteRetriesIdempotentStoreDeletes(t *testing.T) {
	catalog := &retryDeleteCatalog{errs: []error{errors.New("ambiguous catalog result"), nil}}
	repo := &retryDeleteMetadataRepo{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-RETRY", Seq: 1},
		},
		errs: []error{errors.New("ambiguous metadata result"), nil},
	}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: &stubSessionDeletionCoordinator{},
		irisClient: replier, messages: phase4TestMessages(t),
	})

	(Controller{Deps: svc.Deps()}).handleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)

	if catalog.calls != sessionDeleteAttempts || repo.calls != sessionDeleteAttempts {
		t.Fatalf("delete retries catalog=%d metadata=%d, want %d each", catalog.calls, repo.calls, sessionDeleteAttempts)
	}

	assertSingleReply(t, replier.messages, "deleted 1")
}

func TestHandleSessionDeleteReportsFailureAfterPermanentMetadataDeleteError(t *testing.T) {
	catalog := &retryDeleteCatalog{}
	repo := &retryDeleteMetadataRepo{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-METADATA-FAIL", Seq: 1},
		},
		errs: []error{errors.New("metadata unavailable"), errors.New("metadata still unavailable")},
	}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: &stubSessionDeletionCoordinator{},
		irisClient: replier, messages: phase4TestMessages(t),
	})

	(Controller{Deps: svc.Deps()}).handleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)

	if catalog.calls != 1 || repo.calls != sessionDeleteAttempts {
		t.Fatalf("delete calls catalog=%d metadata=%d, want 1 and %d", catalog.calls, repo.calls, sessionDeleteAttempts)
	}

	assertSingleReply(t, replier.messages, "delete_retry_required")
}

func TestHandleSessionDeleteKeepsMetadataWhenDeletionCommitFails(t *testing.T) {
	catalog := &retryDeleteCatalog{}
	repo := &retryDeleteMetadataRepo{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-MARK-FAIL", Seq: 1},
		},
	}
	coordinator := &stubSessionDeletionCoordinator{commitErr: errors.New("commit unavailable")}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: coordinator,
		irisClient: replier, messages: phase4TestMessages(t),
	})

	(Controller{Deps: svc.Deps()}).handleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)

	if coordinator.prepareCalls != 1 || coordinator.commitCalls != 1 || coordinator.abortCalls != 0 || repo.calls != 0 {
		t.Fatalf("commit failure calls prepare=%d commit=%d abort=%d metadata=%d", coordinator.prepareCalls, coordinator.commitCalls, coordinator.abortCalls, repo.calls)
	}

	assertSingleReply(t, replier.messages, "delete_retry_required")
}

func TestHandleSessionDeleteCompensatesExplicitPermanentCatalogError(t *testing.T) {
	catalog := &retryDeleteCatalog{
		errs: []error{errors.New("catalog unavailable"), errors.New("catalog still unavailable")},
		refs: []session.SessionRef{{SessionID: "SID-CATALOG-FAIL"}},
	}
	repo := &retryDeleteMetadataRepo{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-CATALOG-FAIL", Seq: 1},
		},
	}
	coordinator := &stubSessionDeletionCoordinator{}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: coordinator,
		irisClient: replier, messages: phase4TestMessages(t),
	})

	(Controller{Deps: svc.Deps()}).handleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)

	if catalog.calls != sessionDeleteAttempts || repo.calls != 0 {
		t.Fatalf("delete calls catalog=%d metadata=%d, want %d and 0", catalog.calls, repo.calls, sessionDeleteAttempts)
	}

	if coordinator.prepareCalls != 1 || coordinator.abortCalls != 1 || coordinator.commitCalls != 0 {
		t.Fatalf("deletion coordination prepare=%d abort=%d commit=%d, want 1, 1, 0", coordinator.prepareCalls, coordinator.abortCalls, coordinator.commitCalls)
	}

	assertSingleReply(t, replier.messages, "delete_retry_required")
}

func TestHandleSessionDeleteReportsCompensationFailureWithoutContinuing(t *testing.T) {
	catalog := &retryDeleteCatalog{
		errs: []error{errors.New("catalog unavailable"), errors.New("catalog still unavailable")},
		refs: []session.SessionRef{{SessionID: "SID-RESTORE-FAIL"}},
	}
	repo := &retryDeleteMetadataRepo{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-RESTORE-FAIL", Seq: 1},
		},
	}
	coordinator := &stubSessionDeletionCoordinator{abortErr: errors.New("abort unavailable")}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: coordinator,
		irisClient: replier, messages: phase4TestMessages(t),
	})

	(Controller{Deps: svc.Deps()}).handleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)

	if coordinator.prepareCalls != 1 || coordinator.abortCalls != 1 || coordinator.commitCalls != 0 || repo.calls != 0 {
		t.Fatalf("failed compensation calls prepare=%d abort=%d commit=%d metadata=%d", coordinator.prepareCalls, coordinator.abortCalls, coordinator.commitCalls, repo.calls)
	}

	assertSingleReply(t, replier.messages, "delete_retry_required")
}

func TestHandleSessionDeleteKeepsPendingTombstoneWhenCatalogFailureIsAmbiguous(t *testing.T) {
	catalog := &retryDeleteCatalog{
		errs: []error{errors.New("catalog unavailable"), errors.New("catalog still unavailable")},
	}
	repo := &retryDeleteMetadataRepo{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			bySeq: &session.SessionMetadata{SessionID: "SID-CATALOG-UNKNOWN", Seq: 1},
		},
	}
	coordinator := &stubSessionDeletionCoordinator{}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, replyOutbox: coordinator,
		irisClient: replier, messages: phase4TestMessages(t),
	})

	(Controller{Deps: svc.Deps()}).handleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)

	if coordinator.prepareCalls != 1 || coordinator.abortCalls != 0 || coordinator.commitCalls != 0 || repo.calls != 0 {
		t.Fatalf("ambiguous failure calls prepare=%d abort=%d commit=%d metadata=%d", coordinator.prepareCalls, coordinator.abortCalls, coordinator.commitCalls, repo.calls)
	}

	assertSingleReply(t, replier.messages, "delete_retry_required")
}

type stubSessionDeletionCoordinator struct {
	events       *[]string
	prepareErr   error
	commitErr    error
	abortErr     error
	prepareCalls int
	commitCalls  int
	abortCalls   int
}

func (s *stubSessionDeletionCoordinator) PrepareSessionDeletion(_ context.Context, sessionID string) error {
	s.prepareCalls++
	if s.events != nil {
		*s.events = append(*s.events, "prepare:"+sessionID)
	}

	return s.prepareErr
}

func (s *stubSessionDeletionCoordinator) CommitSessionDeletion(_ context.Context, sessionID string) error {
	s.commitCalls++
	if s.events != nil {
		*s.events = append(*s.events, "commit:"+sessionID)
	}

	return s.commitErr
}

func (s *stubSessionDeletionCoordinator) AbortSessionDeletion(_ context.Context, sessionID string) error {
	s.abortCalls++
	if s.events != nil {
		*s.events = append(*s.events, "abort:"+sessionID)
	}

	return s.abortErr
}

type orderedDeleteCatalog struct {
	stubCatalogForDelete

	events *[]string
}

func (c *orderedDeleteCatalog) DeleteSession(_ context.Context, _, _, sessionID string) error {
	*c.events = append(*c.events, "catalog:"+sessionID)

	return nil
}

type orderedDeleteMetadataRepo struct {
	stubMetadataRepoForDelete

	events *[]string
}

func (r *orderedDeleteMetadataRepo) Delete(_ context.Context, sessionID string) error {
	*r.events = append(*r.events, "metadata:"+sessionID)

	return nil
}

type retryDeleteCatalog struct {
	stubCatalogForDelete

	errs    []error
	refs    []session.SessionRef
	listErr error
	calls   int
}

func (c *retryDeleteCatalog) DeleteSession(context.Context, string, string, string) error {
	c.calls++
	if c.calls <= len(c.errs) {
		return c.errs[c.calls-1]
	}

	return nil
}

func (c *retryDeleteCatalog) ListSessions(context.Context, string, string, int) ([]session.SessionRef, error) {
	return c.refs, c.listErr
}

type retryDeleteMetadataRepo struct {
	stubMetadataRepoForResolve

	errs  []error
	calls int
}

func (r *retryDeleteMetadataRepo) Delete(context.Context, string) error {
	r.calls++
	if r.calls <= len(r.errs) {
		return r.errs[r.calls-1]
	}

	return nil
}
