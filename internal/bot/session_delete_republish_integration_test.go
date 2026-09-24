package bot

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

type shortSessionLeaseLocker struct {
	base *userlock.InMemoryLocker
}

func (l shortSessionLeaseLocker) Acquire(ctx context.Context, key string, ttl time.Duration) (userlock.Handle, bool, error) {
	if strings.Contains(key, ":session:") && ttl > 0 {
		ttl = time.Millisecond
	}

	handle, acquired, err := l.base.Acquire(ctx, key, ttl)
	if err != nil {
		return nil, false, fmt.Errorf("acquire short session lease: %w", err)
	}

	return handle, acquired, nil
}

type recordingSessionLeaseLocker struct {
	base *userlock.InMemoryLocker
	ttls map[string]time.Duration
}

func (l *recordingSessionLeaseLocker) Acquire(ctx context.Context, key string, ttl time.Duration) (userlock.Handle, bool, error) {
	l.ttls[key] = ttl

	handle, acquired, err := l.base.Acquire(ctx, key, ttl)
	if err != nil {
		return nil, false, fmt.Errorf("record session lease: %w", err)
	}

	return handle, acquired, nil
}

type commitSessionDeletionBarrier struct {
	repository *usage.Repository
	entered    chan struct{}
	release    chan struct{}
}

type retainDeletedSessionMetadata struct {
	sessionMetadataRepo
}

func (retainDeletedSessionMetadata) Delete(context.Context, string) error {
	return errors.New("injected metadata delete failure")
}

type failCommitSessionDeletion struct {
	*usage.Repository
}

func (failCommitSessionDeletion) CommitSessionDeletion(context.Context, string) error {
	return errors.New("injected deletion commit failure")
}

type panicThreadMetadataRepo struct {
	*stubMetadataRepoForResolve
}

func (panicThreadMetadataRepo) ResolveThread(context.Context, string, string, string) (session.ThreadResolution, error) {
	panic("injected thread metadata panic")
}

func (b *commitSessionDeletionBarrier) PrepareSessionDeletion(ctx context.Context, sessionID string) error {
	if err := b.repository.PrepareSessionDeletion(ctx, sessionID); err != nil {
		return fmt.Errorf("prepare deletion before barrier: %w", err)
	}

	return nil
}

func (b *commitSessionDeletionBarrier) CommitSessionDeletion(ctx context.Context, sessionID string) error {
	close(b.entered)

	select {
	case <-b.release:
	case <-ctx.Done():
		return fmt.Errorf("wait to commit session deletion: %w", ctx.Err())
	}

	if err := b.repository.CommitSessionDeletion(ctx, sessionID); err != nil {
		return fmt.Errorf("commit deletion after barrier: %w", err)
	}

	return nil
}

func (b *commitSessionDeletionBarrier) AbortSessionDeletion(ctx context.Context, sessionID string) error {
	if err := b.repository.AbortSessionDeletion(ctx, sessionID); err != nil {
		return fmt.Errorf("abort deletion after barrier: %w", err)
	}

	return nil
}

func (b *commitSessionDeletionBarrier) CheckSessionReplyAllowed(ctx context.Context, sessionID string) error {
	if err := b.repository.CheckSessionReplyAllowed(ctx, sessionID); err != nil {
		return fmt.Errorf("check deletion state at barrier: %w", err)
	}

	return nil
}

type sessionDeletionFixture struct {
	pool       *pgxpool.Pool
	metadata   *session.PGMetadataRepo
	catalog    *session.ValkeySessionCatalog
	repository *usage.Repository
	service    *Service
	sessionID  string
	roomID     string
	userID     string
	threadID   string
}

func newSessionDeletionFixture(t *testing.T, roomID, userID, threadID string, locker userlock.Locker) *sessionDeletionFixture {
	t.Helper()

	db, tempDSN := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	if migrateErr := dbmigrate.Apply(t.Context(), db); migrateErr != nil {
		t.Fatalf("apply migrations: %v", migrateErr)
	}

	pool, err := pgxpool.New(t.Context(), tempDSN)
	if err != nil {
		t.Fatalf("open runtime pool: %v", err)
	}

	t.Cleanup(pool.Close)

	metadata := session.NewPGMetadataRepo(pool)

	sessionID, err := session.NewSessionID()
	if err != nil {
		t.Fatalf("new session id: %v", err)
	}

	if seedErr := metadata.Upsert(t.Context(), &session.SessionMetadata{
		SessionID: sessionID, RoomID: roomID, UserID: userID, ThreadID: threadID, Seq: 1,
	}); seedErr != nil {
		t.Fatalf("seed session metadata: %v", seedErr)
	}

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true, DisableRetry: true})
	if err != nil {
		t.Fatalf("open local Valkey: %v", err)
	}

	t.Cleanup(client.Close)

	catalog := session.NewValkeySessionCatalog(client, time.Hour)
	if _, createErr := catalog.CreateSession(t.Context(), roomID, userID, threadID, sessionID); createErr != nil {
		t.Fatalf("seed catalog: %v", createErr)
	}

	repository := usage.NewRepository(pool)
	service := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		UserLocker: locker,
		Catalog:    catalog, MetadataRepo: metadata, UsageRepository: repository,
	})
	t.Cleanup(func() {
		if closeErr := service.Close(); closeErr != nil {
			t.Errorf("close service: %v", closeErr)
		}
	})

	return &sessionDeletionFixture{
		pool: pool, metadata: metadata, catalog: catalog, repository: repository, service: service,
		sessionID: sessionID, roomID: roomID, userID: userID, threadID: threadID,
	}
}

func (f *sessionDeletionFixture) assertDeletionState(t *testing.T, want string) {
	t.Helper()

	var state string

	if err := f.pool.QueryRow(t.Context(), `SELECT state FROM session_deletion_tombstones WHERE session_id=$1`, f.sessionID).Scan(&state); err != nil || state != want {
		t.Fatalf("deletion marker = %q, %v; want %s", state, err, want)
	}
}

func (f *sessionDeletionFixture) assertCatalogEmpty(t *testing.T) {
	t.Helper()

	if refs, err := f.catalog.ListSessions(t.Context(), f.roomID, f.userID, 5); err != nil || len(refs) != 0 {
		t.Fatalf("deleted session remained in catalog: %v, %v", refs, err)
	}
}

type deletionCommitRun struct {
	barrier  *commitSessionDeletionBarrier
	done     chan struct{}
	cancel   context.CancelFunc
	released bool
}

func startDeletionAtCommitBarrier(t *testing.T, fixture *sessionDeletionFixture) *deletionCommitRun {
	t.Helper()

	barrier := &commitSessionDeletionBarrier{repository: fixture.repository, entered: make(chan struct{}), release: make(chan struct{})}
	deps := sessionCmdDeps(fixture.service)

	deps.ReplyOutbox = barrier

	deleteCtx, cancelDelete := context.WithTimeout(t.Context(), 10*time.Second)
	run := &deletionCommitRun{barrier: barrier, done: make(chan struct{}), cancel: cancelDelete}

	go func() {
		defer close(run.done)

		(sessioncmd.Controller{Deps: deps}).HandleSessionDeleteCommand(deleteCtx,
			&types.MessageContext{RoomID: fixture.roomID, UserID: fixture.userID},
			parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"})
	}()

	select {
	case <-barrier.entered:
	case <-time.After(5 * time.Second):
		run.finish(t)
		t.Fatal("delete did not reach the post-catalog PG commit barrier")
	}

	return run
}

func (run *deletionCommitRun) finish(t *testing.T) {
	t.Helper()

	if !run.released {
		close(run.barrier.release)

		run.released = true
	}

	select {
	case <-run.done:
	case <-time.After(5 * time.Second):
		t.Error("delete did not complete after releasing commit barrier")
	}

	run.cancel()
}

func TestDeletingSessionCannotBeRepublishedByDrawResolutionIntegration(t *testing.T) {
	const (
		roomID   = "room-delete-draw"
		userID   = "user-delete-draw"
		threadID = "thread-delete-draw"
	)

	fixture := newSessionDeletionFixture(t, roomID, userID, threadID,
		shortSessionLeaseLocker{base: userlock.NewInMemoryLocker()})
	run := startDeletionAtCommitBarrier(t, fixture)

	defer run.finish(t)

	fixture.assertDeletionState(t, "deleting")
	fixture.assertCatalogEmpty(t)

	time.Sleep(10 * time.Millisecond)

	drawMeta := &types.MessageContext{RoomID: roomID, UserID: userID, ThreadID: threadID, ObservedThreadID: threadID}
	if fixture.service.resolveActiveSessionUnderLock(t.Context(), drawMeta) {
		t.Fatal("deleting session was republished through draw resolution")
	}

	if drawMeta.ActiveSessionID != "" {
		t.Fatalf("draw activated deleting session %q", drawMeta.ActiveSessionID)
	}

	fixture.assertCatalogEmpty(t)

	run.finish(t)

	if _, err := fixture.metadata.GetBySeq(t.Context(), roomID, userID, 1); !errors.Is(err, session.ErrMetadataNotFound) {
		t.Fatalf("deleted metadata lookup = %v, want ErrMetadataNotFound", err)
	}
}

func TestDeletionMarkerWithRetainedMetadataCannotBeRepublishedIntegration(t *testing.T) {
	for _, test := range []struct {
		name       string
		wantState  string
		failCommit bool
	}{
		{name: "deleting after commit failure", wantState: "deleting", failCommit: true},
		{name: "deleted after metadata failure", wantState: "deleted"},
	} {
		t.Run(test.name, func(t *testing.T) {
			const (
				roomID   = "room-deleted-retained"
				userID   = "user-deleted-retained"
				threadID = "thread-deleted-retained"
			)

			fixture := newSessionDeletionFixture(t, roomID, userID, threadID, userlock.NewInMemoryLocker())
			deps := sessionCmdDeps(fixture.service)

			if test.failCommit {
				deps.ReplyOutbox = failCommitSessionDeletion{Repository: fixture.repository}
			} else {
				deps.MetadataRepo = retainDeletedSessionMetadata{sessionMetadataRepo: fixture.metadata}
			}

			(sessioncmd.Controller{Deps: deps}).HandleSessionDeleteCommand(t.Context(),
				&types.MessageContext{RoomID: roomID, UserID: userID},
				parse.ParsedCommand{Kind: parse.CommandSessionDelete, Prompt: "1"})

			fixture.assertDeletionState(t, test.wantState)

			if _, err := fixture.metadata.GetBySeq(t.Context(), roomID, userID, 1); err != nil {
				t.Fatalf("metadata should remain after injected delete failure: %v", err)
			}

			fixture.assertCatalogEmpty(t)

			releaseSession, acquired := fixture.service.acquireUserLock(t.Context(),
				&types.MessageContext{RoomID: roomID, UserID: userID}, types.LockScopeSession, time.Second)
			if !acquired {
				t.Fatal("session lock remained held after deletion command returned")
			}

			releaseSession()

			drawMeta := &types.MessageContext{RoomID: roomID, UserID: userID, ThreadID: threadID, ObservedThreadID: threadID}
			if fixture.service.resolveActiveSessionUnderLock(t.Context(), drawMeta) || drawMeta.ActiveSessionID != "" {
				t.Fatalf("deleted session republished after lock release: active=%q", drawMeta.ActiveSessionID)
			}

			fixture.assertCatalogEmpty(t)
		})
	}
}

func TestSessionLockHoldsUntilReleaseWithoutChangingPaidLockTTL(t *testing.T) {
	locker := &recordingSessionLeaseLocker{base: userlock.NewInMemoryLocker(), ttls: make(map[string]time.Duration)}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil,
		Options{UserLocker: locker})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Errorf("close service: %v", err)
		}
	})

	meta := &types.MessageContext{RoomID: "room-lock-lifetime", UserID: "user-lock-lifetime", ThreadID: "thread-lock-lifetime"}
	releaseSession, acquired := svc.acquireUserLock(t.Context(), meta, types.LockScopeSession, time.Second)

	if !acquired {
		t.Fatal("initial session lock was not acquired")
	}

	if got := locker.ttls[userLockKey(meta, types.LockScopeSession)]; got != 0 {
		t.Fatalf("session lock TTL = %v, want release-only TTL 0", got)
	}

	if release, ok := svc.acquireUserLock(t.Context(), meta, types.LockScopeSession, time.Second); ok || release != nil {
		t.Fatalf("overlapping session lock acquired=%v release_nil=%v, want false/true", ok, release == nil)
	}

	releaseSession()

	releaseSessionAfterUnlock, acquired := svc.acquireUserLock(t.Context(), meta, types.LockScopeSession, time.Second)
	if !acquired {
		t.Fatal("session lock remained held after release")
	}

	releaseSessionAfterUnlock()

	for _, test := range []struct {
		scope types.LockScope
		ttl   time.Duration
	}{
		{scope: types.LockScopeAsk, ttl: 30 * time.Second},
		{scope: types.LockScopeDraw, ttl: time.Minute},
	} {
		release, ok := svc.acquireUserLock(t.Context(), meta, test.scope, test.ttl)
		if !ok {
			t.Fatalf("paid %s lock was not acquired", test.scope)
		}

		if got := locker.ttls[userLockKey(meta, test.scope)]; got != test.ttl {
			t.Fatalf("paid %s lock TTL = %v, want %v", test.scope, got, test.ttl)
		}

		release()
	}
}

func TestSessionResolutionPanicReleasesSessionLock(t *testing.T) {
	locker := userlock.NewInMemoryLocker()
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil,
		Options{
			UserLocker:   locker,
			Catalog:      &stubCatalogForResolve{},
			MetadataRepo: panicThreadMetadataRepo{stubMetadataRepoForResolve: &stubMetadataRepoForResolve{}},
		})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Errorf("close service: %v", err)
		}
	})

	meta := &types.MessageContext{RoomID: "room-panic-unwind", UserID: "user-panic-unwind", ThreadID: "thread-panic-unwind"}

	func() {
		defer func() {
			if recovered := recover(); recovered != "injected thread metadata panic" {
				t.Errorf("ResolveThread panic = %v, want injected panic", recovered)
			}
		}()

		_, _ = resolveSessionAndAcquireAsk(t.Context(), svc, meta)
	}()

	release, acquired := svc.acquireUserLock(t.Context(), meta, types.LockScopeSession, time.Second)
	if !acquired {
		t.Fatal("session lock remained held after resolution panic")
	}

	release()
}
