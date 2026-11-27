package quota

import (
	"context"
	"errors"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const (
	drawOperationRoomID = "draw-operation-room"
	drawOperationUserID = "draw-operation-user"
)

func TestDrawOperationsAtomicCanonicalReservation(t *testing.T) {
	db := testDB(t)
	repo := NewStateRepo(db)
	e := NewEnforcer(repo, repo, 5)
	meta := &types.MessageContext{CanonicalMessageID: "canonical-one", RoomID: drawOperationRoomID, UserID: drawOperationUserID, ActiveSessionID: "session"}
	results := make(chan DrawOperation, 8)
	errs := make(chan error, 8)

	var wg sync.WaitGroup

	for range 8 {
		wg.Go(func() {
			op, err := e.ReserveDraw(t.Context(), meta, false, time.Minute)
			results <- op

			errs <- err
		})
	}

	wg.Wait()
	close(results)
	close(errs)

	for err := range errs {
		if err != nil {
			t.Fatal(err)
		}
	}

	created := 0

	var original DrawOperation

	for op := range results {
		if op.New {
			created++

			original = op
		}

		if op.Remaining != 4 {
			t.Fatalf("reservation=%+v", op)
		}
	}

	if created != 1 {
		t.Fatalf("created=%d, want one", created)
	}

	if n, err := repo.GetUsage(t.Context(), drawOperationUserID, types.KSTDate(time.Now())); err != nil || n != 1 {
		t.Fatalf("usage=%d err=%v", n, err)
	}

	assertDrawClaimCompletion(t, e, meta, original)
}

func assertDrawClaimCompletion(t *testing.T, e *Enforcer, meta *types.MessageContext, original DrawOperation) {
	t.Helper()

	wrong := original

	wrong.ClaimToken = "other-claim"

	if err := e.StartDraw(t.Context(), wrong); !errors.Is(err, ErrDrawClaimLost) {
		t.Fatalf("wrong owner start=%v", err)
	}

	if err := e.StartDraw(t.Context(), original); err != nil {
		t.Fatal(err)
	}

	if err := e.StartDraw(t.Context(), original); !errors.Is(err, ErrDrawClaimLost) {
		t.Fatalf("second provider start=%v", err)
	}

	if err := e.FinishDraw(t.Context(), original, DrawHandoffCompleted); err != nil {
		t.Fatal(err)
	}

	replayed, err := e.ReserveDraw(t.Context(), meta, false, time.Minute)
	if err != nil || replayed.New || replayed.State != DrawHandoffCompleted {
		t.Fatalf("replayed=%+v err=%v", replayed, err)
	}

	otherOwner := *meta

	otherOwner.UserID = "other"

	if _, err := e.ReserveDraw(t.Context(), &otherOwner, false, time.Minute); err == nil {
		t.Fatal("canonical identity changed owners")
	}
}

func TestDrawOperationsExpiredClaimNeverRepeatsProvider(t *testing.T) {
	for _, tc := range []struct {
		name    string
		started bool
	}{
		{"before_provider", false},
		{"after_provider", true},
	} {
		t.Run(tc.name, func(t *testing.T) {
			assertExpiredDrawClaim(t, tc.started)
		})
	}
}

func assertExpiredDrawClaim(t *testing.T, started bool) {
	t.Helper()

	db := testDB(t)
	repo := NewStateRepo(db)
	e := NewEnforcer(repo, repo, 5)
	meta := &types.MessageContext{CanonicalMessageID: "crash", RoomID: drawOperationRoomID, UserID: drawOperationUserID}

	op, err := e.ReserveDraw(t.Context(), meta, false, time.Minute)
	if err != nil {
		t.Fatal(err)
	}

	if started {
		if startErr := e.StartDraw(t.Context(), op); startErr != nil {
			t.Fatal(startErr)
		}
	}

	statedbtest.Exec(t, db, "UPDATE draw_operations SET claim_expires_at = ?1 WHERE message_id = ?2", time.Now().Add(-time.Second).UnixMilli(), op.MessageID)

	replayed, err := e.ReserveDraw(t.Context(), meta, false, time.Minute)
	want := DrawReserved

	if started {
		want = DrawUnknown
	}

	if err != nil || replayed.New == started || replayed.State != want {
		t.Fatalf("replayed=%+v err=%v want=%s", replayed, err, want)
	}

	assertDrawOperationUsage(t, repo, 1)
	assertDrawClaimLost(t, e, op)

	if _, err := e.ReserveDraw(t.Context(), meta, false, time.Minute); err != nil {
		t.Fatal(err)
	}

	assertDrawOperationUsage(t, repo, 1)
}

func assertDrawOperationUsage(t *testing.T, repo *StateRepo, want int) {
	t.Helper()

	n, err := repo.GetUsage(t.Context(), drawOperationUserID, types.KSTDate(time.Now()))
	if err != nil || n != want {
		t.Fatalf("usage=%d err=%v want=%d", n, err, want)
	}
}

func assertDrawClaimLost(t *testing.T, e *Enforcer, op DrawOperation) {
	t.Helper()

	if err := e.StartDraw(t.Context(), op); !errors.Is(err, ErrDrawClaimLost) {
		t.Fatalf("late start=%v", err)
	}

	if err := e.FinishDraw(t.Context(), op, DrawHandoffCompleted); !errors.Is(err, ErrDrawClaimLost) {
		t.Fatalf("late finish=%v", err)
	}
}

func TestDrawOperationsMissingIdentityAndDeniedQuotaAreAtomic(t *testing.T) {
	db := testDB(t)
	repo := NewStateRepo(db)
	e := NewEnforcer(repo, repo, 1)

	reserveTestUsage(t, db, drawOperationUserID, types.KSTDate(time.Now()), 1)

	meta := &types.MessageContext{RoomID: drawOperationRoomID, UserID: drawOperationUserID}
	if _, err := e.ReserveDraw(t.Context(), meta, false, time.Minute); err == nil {
		t.Fatal("missing canonical identity accepted")
	}

	meta.CanonicalMessageID = "denied"
	if _, err := e.ReserveDraw(t.Context(), meta, false, time.Minute); !errors.Is(err, ErrExceeded) {
		t.Fatalf("quota error=%v", err)
	}

	var count int

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT count(message_id) FROM draw_operations").Scan(&count); err != nil || count != 0 {
		t.Fatalf("partial operation count=%d err=%v", count, err)
	}

	op, err := e.ReserveDraw(t.Context(), meta, true, time.Minute)
	if err != nil || !op.New || op.Remaining != -1 {
		t.Fatalf("exempt reservation=%+v err=%v", op, err)
	}
}

func TestDrawSettlementKeepsShorterCallerDeadline(t *testing.T) {
	db := testDB(t)
	repo := NewStateRepo(db)
	enforcer := NewEnforcer(repo, repo, 5)

	op, err := enforcer.ReserveDraw(t.Context(), &types.MessageContext{
		CanonicalMessageID: "short-settlement", RoomID: drawOperationRoomID, UserID: drawOperationUserID,
	}, false, time.Minute)
	if err != nil {
		t.Fatal(err)
	}

	holding := make(chan struct{})
	release := make(chan struct{})
	held := make(chan error, 1)

	go func() {
		held <- statedb.Write(context.WithoutCancel(t.Context()), db, func(*statedb.Tx) error {
			close(holding)
			<-release

			return nil
		})
	}()

	<-holding

	defer func() {
		close(release)

		if heldErr := <-held; heldErr != nil {
			t.Errorf("held writer: %v", heldErr)
		}
	}()

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	started := time.Now()

	err = enforcer.FinishDraw(ctx, op, DrawReleased)

	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("settlement error=%v, want caller deadline", err)
	}

	if elapsed := time.Since(started); elapsed > time.Second {
		t.Fatalf("short caller deadline was extended: elapsed=%s", elapsed)
	}
}
