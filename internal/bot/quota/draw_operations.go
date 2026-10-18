package quota

import (
	"context"
	"crypto/rand"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

type DrawState string

const (
	DrawReserved         DrawState = "reserved"
	DrawProviderStarted  DrawState = "provider_started"
	DrawHandoffCompleted DrawState = "handoff_completed"
	DrawFailed           DrawState = "failed"
	DrawUnknown          DrawState = "outcome_unknown"
	DrawReleased         DrawState = "released"
)

var ErrDrawClaimLost = errors.New("draw operation claim lost")

type DrawOperation struct {
	MessageID  string
	ClaimToken string
	State      DrawState
	Remaining  int
	New        bool
}

type DrawOperations interface {
	ReserveDraw(context.Context, *types.MessageContext, bool, time.Duration) (DrawOperation, error)
	StartDraw(context.Context, DrawOperation) error
	CheckDraw(context.Context, DrawOperation) error
	FinishDraw(context.Context, DrawOperation, DrawState) error
}

func (e *Enforcer) drawRepo() (*PostgresRepo, error) {
	if e == nil {
		return nil, ErrUnavailable
	}

	r, ok := e.repo.(*PostgresRepo)
	if !ok || r == nil || r.db == nil {
		return nil, ErrUnavailable
	}

	return r, nil
}

func (e *Enforcer) ReserveDraw(ctx context.Context, meta *types.MessageContext, exempt bool, lease time.Duration) (_ DrawOperation, resultErr error) {
	r, err := e.drawRepo()
	if err != nil {
		return DrawOperation{}, err
	}

	if meta == nil || meta.CanonicalMessageID == "" || meta.RoomID == "" || meta.UserID == "" || lease <= 0 {
		return DrawOperation{}, errors.New("draw operation identity and lease are required")
	}

	exempt = exempt || e.limit <= 0

	tx, err := r.db.Begin(ctx)
	if err != nil {
		return DrawOperation{}, fmt.Errorf("begin draw reservation: %w", err)
	}

	defer pgxdb.RollbackDeferred(ctx, tx, &resultErr)

	threadID, scope := meta.OutboundThread()
	op := DrawOperation{MessageID: meta.CanonicalMessageID, ClaimToken: rand.Text(), State: DrawReserved, Remaining: -1}
	date := kstToday(e.now())

	tag, err := tx.Exec(ctx, queryInsertDraw, op.MessageID, meta.RoomID, meta.UserID, meta.ActiveSessionID, threadID, scope, date, !exempt, op.ClaimToken, lease.Milliseconds())
	if err != nil {
		return DrawOperation{}, fmt.Errorf("insert draw operation: %w", err)
	}

	op.New = tag.RowsAffected() == 1
	if !op.New {
		exempt, err = replayDrawReservation(ctx, tx, meta, date, lease, &op)
		if err != nil {
			return DrawOperation{}, err
		}
	}

	if op.New && !exempt {
		if err := e.reserveDrawUsage(ctx, tx, meta.UserID, date, &op); err != nil {
			return DrawOperation{}, err
		}
	}

	if err := tx.Commit(ctx); err != nil {
		return DrawOperation{}, fmt.Errorf("commit draw reservation: %w", err)
	}

	return op, nil
}

func replayDrawReservation(ctx context.Context, tx pgx.Tx, meta *types.MessageContext, date time.Time, lease time.Duration, op *DrawOperation) (bool, error) {
	if err := reconcileDraw(ctx, tx, op.MessageID); err != nil {
		return false, err
	}

	var (
		room, user, sessionID, targetThread string
		targetScope                         int
		charged                             bool
	)

	if err := tx.QueryRow(ctx, queryReadDraw, op.MessageID).Scan(&room, &user, &sessionID, &targetThread, &targetScope, &charged, &op.ClaimToken, &op.State, &op.Remaining); err != nil {
		return false, fmt.Errorf("read draw operation: %w", err)
	}

	if room != meta.RoomID || user != meta.UserID {
		return false, errors.New("draw operation owner mismatch")
	}

	if op.State != DrawReleased {
		return !charged, nil
	}

	threadID, scope := meta.OutboundThread()
	if sessionID != meta.ActiveSessionID || targetThread != threadID || targetScope != scope {
		return false, errors.New("draw operation target changed")
	}

	op.ClaimToken = rand.Text()
	if _, err := tx.Exec(ctx, queryReclaimDraw, op.MessageID, op.ClaimToken, date, lease.Milliseconds()); err != nil {
		return false, fmt.Errorf("reclaim unattempted draw: %w", err)
	}

	op.New, op.State, op.Remaining = true, DrawReserved, -1

	return !charged, nil
}

func (e *Enforcer) reserveDrawUsage(ctx context.Context, tx pgx.Tx, userID string, date time.Time, op *DrawOperation) error {
	var reserved ReserveResult

	if err := tx.QueryRow(ctx, queryReserveUsage, userID, date, e.limit).Scan(&reserved.Allowed, &reserved.Used); err != nil {
		return fmt.Errorf("reserve draw quota: %w", err)
	}

	if !reserved.Allowed {
		return &ExceededError{Used: reserved.Used, Limit: e.limit}
	}

	op.Remaining = e.limit - reserved.Used
	if _, err := tx.Exec(ctx, querySetDrawRemaining, op.MessageID, op.Remaining); err != nil {
		return fmt.Errorf("save draw reservation: %w", err)
	}

	return nil
}

func reconcileDraw(ctx context.Context, tx pgx.Tx, messageID string) error {
	if _, err := tx.Exec(ctx, queryReconcileDraw, messageID); err != nil {
		return fmt.Errorf("reconcile expired draw: %w", err)
	}

	return nil
}

func (e *Enforcer) StartDraw(ctx context.Context, op DrawOperation) error {
	return e.transitionDraw(ctx, op, DrawProviderStarted)
}

func (e *Enforcer) FinishDraw(ctx context.Context, op DrawOperation, state DrawState) error {
	if state != DrawReleased && state != DrawHandoffCompleted && state != DrawFailed && state != DrawUnknown {
		return errors.New("invalid draw final state")
	}

	settleCtx, cancel := context.WithTimeout(ctx, workerbudget.QuotaReleaseTimeout)

	defer cancel()

	return e.transitionDraw(pgxdb.WithControlAcquire(settleCtx), op, state)
}

func (e *Enforcer) transitionDraw(ctx context.Context, op DrawOperation, state DrawState) error {
	r, err := e.drawRepo()
	if err != nil {
		return err
	}

	var applied bool

	if err := r.db.QueryRow(ctx, queryTransitionDraw, op.MessageID, op.ClaimToken, state).Scan(&applied); err != nil {
		return fmt.Errorf("transition draw operation: %w", err)
	}

	if !applied {
		return ErrDrawClaimLost
	}

	return nil
}

func (e *Enforcer) CheckDraw(ctx context.Context, op DrawOperation) error {
	r, err := e.drawRepo()
	if err != nil {
		return err
	}

	var valid bool

	if err := r.db.QueryRow(ctx, queryCheckDraw, op.MessageID, op.ClaimToken).Scan(&valid); err != nil {
		return fmt.Errorf("check draw operation claim: %w", err)
	}

	if !valid {
		return ErrDrawClaimLost
	}

	return nil
}
