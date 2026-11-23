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
	catalog := &stubCatalogForLoad{activeSessionID: testOldSessionID, setErr: session.ErrThreadBindingConflict}
	repo := &stubMetadataRepoForResolve{
		bySeq: &session.SessionMetadata{SessionID: testTargetSessionID, ThreadID: testOriginThread, Seq: 3},
	}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, irisClient: replier,
		messages: sessionTestMessages(t),
	})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testWebhookThread, UserID: testUserID, ActiveSessionID: testOldSessionID}

	(Controller{Deps: svc.Deps()}).HandleSessionLoadCommand(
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

	(Controller{Deps: svc.Deps()}).HandleSessionLoadCommand(
		t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "3"},
	)

	if meta.ActiveSessionID != testOldSessionID || catalog.setActiveCalled || catalog.binding.SessionID != "" {
		t.Fatalf(
			"ask-lock failure state = active:%q set:%v binding:%#v",
			meta.ActiveSessionID, catalog.setActiveCalled, catalog.binding,
		)
	}
}

func TestHandleSessionNewCommand_ThreadBindingConflictDoesNotPublishCatalogSession(t *testing.T) {
	catalog := &stubCatalogForResolve{}
	repo := &stubMetadataRepoForResolve{nextSeqVal: 5, upsertErr: session.ErrThreadBindingConflict}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		catalog: catalog, metadataRepo: repo, irisClient: replier,
		messages: phase4TestMessages(t),
	})
	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).HandleSessionNewCommand(
		t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionNew},
	)

	if catalog.deletedID != "" || catalog.setActiveID != "" || meta.ActiveSessionID != "" {
		t.Fatalf("conflicting new session published: deleted:%q active:%q meta:%q", catalog.deletedID, catalog.setActiveID, meta.ActiveSessionID)
	}

	assertSingleReply(t, replier.messages, "session_unavailable")
}
