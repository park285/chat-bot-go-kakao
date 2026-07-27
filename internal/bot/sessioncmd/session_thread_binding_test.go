package sessioncmd

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type failSecondSessionLocker struct {
	calls int
}

func (locker *failSecondSessionLocker) Acquire(context.Context, string, time.Duration) (userLockHandle, bool, error) {
	locker.calls++
	if locker.calls == 2 {
		return nil, false, errors.New("ask lock unavailable")
	}

	return &fakeHandle{locker: &fakeLocker{}}, true, nil
}

func TestHandleSessionLoadCommand_BindingConflictFailsBeforePointerChange(t *testing.T) {
	catalog := &stubCatalogForLoad{activeSessionID: testOldSessionID}
	repo := &stubMetadataRepoForResolve{
		bySeq:   &session.SessionMetadata{SessionID: testTargetSessionID, ThreadID: testOriginThread, Seq: 3},
		bindErr: session.ErrThreadBindingConflict,
	}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, irisClient: replier,
		messages: sessionTestMessages(t),
	})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testWebhookThread, UserID: testUserID, ActiveSessionID: testOldSessionID}

	(Controller{Deps: svc.Deps()}).handleSessionLoadCommand(
		t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "3"},
	)

	if catalog.setActiveCalled || meta.ActiveSessionID != testOldSessionID {
		t.Fatalf("active pointer changed after conflict: called=%v meta=%q", catalog.setActiveCalled, meta.ActiveSessionID)
	}

	assertSingleReply(t, replier.messages, "load_failed")
}

func TestHandleSessionLoadCommand_AskLockFailureRestoresRequestSession(t *testing.T) {
	catalog := &stubCatalogForLoad{activeSessionID: testOldSessionID}
	repo := &stubMetadataRepoForResolve{
		bySeq: &session.SessionMetadata{SessionID: testTargetSessionID, ThreadID: testOriginThread, Seq: 3},
	}
	locker := &failSecondSessionLocker{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, userLocker: locker,
	})
	meta := &types.MessageContext{
		RoomID: testRoomID, UserID: testUserID, ActiveSessionID: testOldSessionID,
	}

	(Controller{Deps: svc.Deps()}).handleSessionLoadCommand(
		t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "3"},
	)

	if meta.ActiveSessionID != testOldSessionID || catalog.setActiveCalled || repo.bound.SessionID != "" {
		t.Fatalf(
			"ask-lock failure state = active:%q set:%v binding:%#v",
			meta.ActiveSessionID, catalog.setActiveCalled, repo.bound,
		)
	}
}

func TestHandleSessionLoadCommand_PointerFailureCompensatesNewBinding(t *testing.T) {
	catalog := &stubCatalogForLoad{activeSessionID: testOldSessionID, setErr: errors.New("valkey unavailable")}
	repo := &stubMetadataRepoForResolve{
		bySeq:       &session.SessionMetadata{SessionID: testTargetSessionID, ThreadID: testOriginThread, Seq: 3},
		bindCreated: true,
	}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, irisClient: replier,
		messages: sessionTestMessages(t),
	})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testWebhookThread, UserID: testUserID, ActiveSessionID: testOldSessionID}

	(Controller{Deps: svc.Deps()}).handleSessionLoadCommand(
		t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "3"},
	)

	if repo.deleted != repo.bound {
		t.Fatalf("compensated binding = %#v, want %#v", repo.deleted, repo.bound)
	}

	if meta.ActiveSessionID != testOldSessionID {
		t.Fatalf("ActiveSessionID = %q, want prior pointer after failure", meta.ActiveSessionID)
	}

	assertSingleReply(t, replier.messages, "load_failed")
}

func TestHandleSessionLoadCommand_CompensationSurvivesCanceledParentContext(t *testing.T) {
	catalog := &stubCatalogForLoad{activeSessionID: testOldSessionID, setErr: errors.New("valkey unavailable")}
	repo := &stubMetadataRepoForResolve{
		bySeq:        &session.SessionMetadata{SessionID: testTargetSessionID, ThreadID: testOriginThread, Seq: 3},
		bindCreated:  true,
		deleteCtxErr: errors.New("sentinel: delete not called"),
	}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, irisClient: replier,
		messages: sessionTestMessages(t),
	})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testWebhookThread, UserID: testUserID, ActiveSessionID: testOldSessionID}

	canceledCtx, cancel := context.WithCancel(t.Context())
	cancel()

	(Controller{Deps: svc.Deps()}).handleSessionLoadCommand(
		canceledCtx, meta, parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "3"},
	)

	if repo.deleted != repo.bound {
		t.Fatalf("compensated binding = %#v, want %#v", repo.deleted, repo.bound)
	}

	if repo.deleteCtxErr != nil {
		t.Fatalf("compensating delete saw dead context: %v", repo.deleteCtxErr)
	}
}

func TestHandleSessionNewCommand_ThreadBindingConflictRollsBackCatalogSession(t *testing.T) {
	catalog := &stubCatalogForResolve{createdRef: session.SessionRef{SessionID: "NEW-CONFLICT-SID"}}
	repo := &stubMetadataRepoForResolve{nextSeqVal: 5, upsertErr: session.ErrThreadBindingConflict}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, irisClient: replier,
		messages: phase4TestMessages(t),
	})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).handleSessionNewCommand(
		t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionNew},
	)

	if catalog.deletedID != "NEW-CONFLICT-SID" || meta.ActiveSessionID != "" {
		t.Fatalf("conflicting new session rollback = deleted:%q active:%q", catalog.deletedID, meta.ActiveSessionID)
	}

	assertSingleReply(t, replier.messages, "session_unavailable")
}
