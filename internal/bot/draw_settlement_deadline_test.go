package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync/atomic"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type rejectingUnclaimedDrawQueue struct{}

func (rejectingUnclaimedDrawQueue) TrySubmitResult(workerpool.JobSpec) workerpool.ManagedSubmitResult {
	return workerpool.ManagedSubmitResult{Accepted: false, FinalizerClaimed: false}
}

func (rejectingUnclaimedDrawQueue) CloseContext(context.Context) error { return nil }

type exhaustedDrawOperations struct {
	quota.DrawOperations

	pool    *pgxpool.Pool
	cancel  context.CancelFunc
	held    chan *pgxpool.Conn
	settled chan error
}

func (r *exhaustedDrawOperations) ReserveDraw(ctx context.Context, meta *types.MessageContext, exempt bool, lease time.Duration) (quota.DrawOperation, error) {
	op, err := r.DrawOperations.ReserveDraw(ctx, meta, exempt, lease)
	if err != nil {
		return op, fmt.Errorf("reserve before pool exhaustion: %w", err)
	}

	conn, err := r.pool.Acquire(ctx)
	if err != nil {
		return op, fmt.Errorf("hold quota pool connection: %w", err)
	}

	r.cancel()

	r.held <- conn

	return op, nil
}

func (r *exhaustedDrawOperations) FinishDraw(ctx context.Context, op quota.DrawOperation, state quota.DrawState) error {
	err := r.DrawOperations.FinishDraw(ctx, op, state)
	r.settled <- err

	if err != nil {
		return fmt.Errorf("settle exhausted-pool draw: %w", err)
	}

	return nil
}

type uncalledDrawCreator struct{ calls atomic.Int32 }

func (c *uncalledDrawCreator) GenerateImage(context.Context, string, string) (*draw.DrawImageResult, error) {
	c.calls.Add(1)

	return nil, errors.New("provider must not run after admission rejection")
}

func TestRejectedDrawSettlementBoundsPoolAcquireAndReleasesLock(t *testing.T) {
	pool := newDrawSettlementPool(t)

	locker := userlock.NewInMemoryLocker()
	controller, creator := newRejectedDrawController(t, pool, locker)

	ctx, cancel := context.WithCancel(t.Context())

	defer cancel()

	operations := &exhaustedDrawOperations{
		DrawOperations: controller.Deps.Operations, pool: pool, cancel: cancel,
		held: make(chan *pgxpool.Conn, 1), settled: make(chan error, 1),
	}

	controller.Deps.Operations = operations

	meta := &types.MessageContext{RoomID: "deadline-room", UserID: "deadline-user", CanonicalMessageID: "deadline-draw"}
	done := make(chan struct{})

	go func() {
		defer close(done)

		controller.HandleDrawImageCommand(ctx, meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "cat"})
	}()

	var held *pgxpool.Conn

	select {
	case held = <-operations.held:
	case <-time.After(2 * time.Second):
		t.Fatal("reservation did not acquire the test-owned connection")
	}

	defer held.Release()

	select {
	case <-done:
	case <-time.After(workerbudget.QuotaReleaseTimeout + time.Second):
		t.Error("unclaimed finalizer exceeded the established quota cleanup budget while waiting for a pool connection")
		held.Release()

		select {
		case <-done:
		case <-time.After(time.Second):
			t.Fatal("draw failed to join after the held connection was released")
		}

		return
	}

	if settleErr := <-operations.settled; !errors.Is(settleErr, context.DeadlineExceeded) {
		t.Fatalf("settlement error=%v, want bounded pool-acquisition deadline", settleErr)
	}

	if creator.calls.Load() != 0 {
		t.Fatal("rejected draw called its provider")
	}

	assertDrawSettlementLockReleased(t, locker, meta)
}

func newRejectedDrawController(t *testing.T, pool *pgxpool.Pool, locker userlock.Locker) (draw.Controller, *uncalledDrawCreator) {
	t.Helper()

	svc := newPartialServiceForTest(partialServiceForTest{
		irisClient: &stubReplier{}, messages: testMessages(t), metrics: newBotMetrics(nil), userLocker: locker,
	})

	svc.queueFullNotices = newQueueFullNoticeGate(ttlwindow.NewValkeyStore(testutil.NewValkeyClient(t)), slog.New(slog.DiscardHandler))
	svc.guard = allowGuard{}
	svc.prompts = testPrompts(t)
	svc.logger = slog.New(slog.DiscardHandler)

	creator := &uncalledDrawCreator{}

	svc.imageCreator = creator
	svc.imageReplier = quotaDrawImageReplier{}

	quotaRepo := quota.NewPostgresRepo(pool)

	svc.quotaEnforcer = quota.NewEnforcer(quotaRepo, quotaRepo, 5)
	svc.drawPool = rejectingUnclaimedDrawQueue{}

	return newDrawPackageController(svc), creator
}

func newDrawSettlementPool(t *testing.T) *pgxpool.Pool {
	t.Helper()

	db, dsn := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), db, db.Config().ConnConfig.User); err != nil {
		t.Fatal(err)
	}

	cfg, err := pgxpool.ParseConfig(dsn)
	if err != nil {
		t.Fatal(err)
	}

	cfg.MaxConns = 1

	pool, err := pgxpool.NewWithConfig(t.Context(), cfg)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(pool.Close)

	return pool
}

func assertDrawSettlementLockReleased(t *testing.T, locker userlock.Locker, meta *types.MessageContext) {
	t.Helper()

	key, err := resolveUserLockKey(meta, types.LockScopeDraw)
	if err != nil {
		t.Fatal(err)
	}

	handle, ok, err := locker.Acquire(t.Context(), key, time.Second)
	if err != nil || !ok || handle == nil {
		t.Fatalf("draw lock retained after finalizer returned: acquired=%v err=%v", ok, err)
	}

	if releaseErr := handle.Release(t.Context()); releaseErr != nil {
		t.Fatal(releaseErr)
	}
}
