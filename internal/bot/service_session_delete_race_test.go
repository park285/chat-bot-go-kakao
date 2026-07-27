package bot

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type askAcquireBarrierLocker struct {
	base         *userlock.InMemoryLocker
	askAttempted chan struct{}
	allowAsk     chan struct{}
	once         sync.Once
}

func (l *askAcquireBarrierLocker) Acquire(ctx context.Context, key string, ttl time.Duration) (userlock.Handle, bool, error) {
	if strings.Contains(key, ":ask:") {
		l.once.Do(func() { close(l.askAttempted) })

		select {
		case <-l.allowAsk:
		case <-ctx.Done():
			return nil, false, fmt.Errorf("wait to acquire ask lock: %w", ctx.Err())
		}
	}

	handle, ok, err := l.base.Acquire(ctx, key, ttl)
	if err != nil {
		return nil, false, fmt.Errorf("acquire barrier lock: %w", err)
	}

	return handle, ok, nil
}

type deletionGapCatalog struct {
	stubCatalogForResolve

	deleteCalls int
}

func (c *deletionGapCatalog) DeleteSession(context.Context, string, string, string) error {
	c.deleteCalls++

	return nil
}

//nolint:wsl_v5 // lock barrier와 경쟁 command의 순서를 인접하게 유지한다.
func TestHandleAskKeepsSessionLockUntilAskLockIsAcquired(t *testing.T) {
	const sessionID = "SID-OLD-ACTIVE"

	locker := &askAcquireBarrierLocker{
		base: userlock.NewInMemoryLocker(), askAttempted: make(chan struct{}), allowAsk: make(chan struct{}),
	}
	catalog := &deletionGapCatalog{stubCatalogForResolve: stubCatalogForResolve{activeSessionID: sessionID}}
	metadata := &stubMetadataRepoForResolve{
		metas: []session.SessionMetadata{{
			SessionID: sessionID,
			RoomID:    captureTestRoomID,
			UserID:    captureTestUserID,
			ThreadID:  "thread-old",
		}},
		bySeq: &session.SessionMetadata{SessionID: sessionID, Seq: 1},
	}
	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: "old session answer"}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{
		UserLocker:               locker,
		SessionManagementOptions: SessionManagementOptions{Catalog: catalog, MetadataRepo: metadata},
	})
	t.Cleanup(func() { require.NoError(t, svc.Close()) })

	askMeta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, CanonicalMessageID: "message:delete-race"}
	askDone := make(chan struct{})

	go func() {
		defer close(askDone)
		svc.handleAskCommand(t.Context(), askMeta, parse.ParsedCommand{Kind: parse.CommandAsk, Prompt: "old session question"})
	}()

	select {
	case <-locker.askAttempted:
	case <-time.After(time.Second):
		t.Fatal("ask lock acquisition was not reached")
	}

	(sessioncmd.Controller{Deps: sessionCmdDeps(svc)}).HandleSessionDeleteCommand(t.Context(),
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"},
	)
	if catalog.deleteCalls != 0 {
		t.Fatalf("Catalog.DeleteSession() calls = %d, want delete blocked by overlapping session lock", catalog.deleteCalls)
	}

	close(locker.allowAsk)

	select {
	case <-askDone:
	case <-time.After(2 * time.Second):
		t.Fatal("ask did not finish after ask lock acquisition resumed")
	}

	if generator.calls != 1 || !sessions.appendManaged || sessions.appendSession != sessionID {
		t.Fatalf("ask completion generator=%d managed=%v session=%q, want old session completed once", generator.calls, sessions.appendManaged, sessions.appendSession)
	}
}

//nolint:wsl_v5 // failure injection과 lock 재획득을 순서대로 검증한다.
func TestResolveSessionAndAcquireAskReleasesSessionLockOnResolveFailure(t *testing.T) {
	locker := userlock.NewInMemoryLocker()
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		UserLocker: locker,
		SessionManagementOptions: SessionManagementOptions{
			Catalog: &stubCatalogForResolve{activeErr: errors.New("catalog unavailable"), createErr: errors.New("create unavailable")}, MetadataRepo: &stubMetadataRepoForResolve{},
		},
	})

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	if release, ok := resolveSessionAndAcquireAsk(t.Context(), svc, meta); ok || release != nil {
		t.Fatalf("resolveSessionAndAcquireAsk() release_nil=%v acquired=%v, want true/false", release == nil, ok)
	}

	releaseSession, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeSession, time.Second)
	if !ok {
		t.Fatal("session lock remained held after resolve failure")
	}
	releaseSession()
}

//nolint:wsl_v5 // pre-acquired ask lock과 session lock 해제를 순서대로 검증한다.
func TestResolveSessionAndAcquireAskReleasesSessionLockOnAskLockFailure(t *testing.T) {
	const sessionID = "SID-ASK-LOCKED"

	locker := userlock.NewInMemoryLocker()
	catalog := &stubCatalogForResolve{activeSessionID: sessionID}
	metadata := &stubMetadataRepoForResolve{metas: []session.SessionMetadata{{
		SessionID: sessionID,
		RoomID:    captureTestRoomID,
		UserID:    captureTestUserID,
		ThreadID:  "thread-ask-locked",
	}}}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		UserLocker: locker, SessionManagementOptions: SessionManagementOptions{Catalog: catalog, MetadataRepo: metadata},
	})

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ActiveSessionID: sessionID}
	heldAsk, ok, err := locker.Acquire(t.Context(), userLockKey(meta, userLockScopeAsk), time.Minute)
	if err != nil || !ok {
		t.Fatalf("pre-acquire ask lock ok=%v error=%v", ok, err)
	}
	defer func() { _ = heldAsk.Release(t.Context()) }()

	meta.ActiveSessionID = ""
	if release, acquired := resolveSessionAndAcquireAsk(t.Context(), svc, meta); acquired || release != nil {
		t.Fatalf("resolveSessionAndAcquireAsk() release_nil=%v acquired=%v, want true/false", release == nil, acquired)
	}

	releaseSession, acquired := svc.acquireUserLock(t.Context(), meta, userLockScopeSession, time.Second)
	if !acquired {
		t.Fatal("session lock remained held after ask lock failure")
	}
	releaseSession()
}

//nolint:wsl_v5 // queue rejection 뒤 두 lock 재획득을 순서대로 검증한다.
func TestHandleAskQueueFailureReleasesResolvedAskLock(t *testing.T) {
	const sessionID = "SID-QUEUE-REJECTED"

	locker := userlock.NewInMemoryLocker()
	catalog := &stubCatalogForResolve{activeSessionID: sessionID}
	metadata := &stubMetadataRepoForResolve{metas: []session.SessionMetadata{{
		SessionID: sessionID,
		RoomID:    captureTestRoomID,
		UserID:    captureTestUserID,
		ThreadID:  "thread-queue",
	}}}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		UserLocker: locker, SessionManagementOptions: SessionManagementOptions{Catalog: catalog, MetadataRepo: metadata},
	})
	svc.inlineCommandJobs = false
	svc.commandPool = &rejectingTaskQueue{}

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	svc.handleAskCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandAsk, Prompt: "queue rejected"})
	if meta.ActiveSessionID != sessionID {
		t.Fatalf("resolved session = %q, want %q", meta.ActiveSessionID, sessionID)
	}

	releaseAsk, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeAsk, time.Second)
	if !ok {
		t.Fatal("ask lock remained held after queue rejection")
	}
	releaseAsk()

	releaseSession, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeSession, time.Second)
	if !ok {
		t.Fatal("session lock remained held after queue rejection")
	}
	releaseSession()
}
