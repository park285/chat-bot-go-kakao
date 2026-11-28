package quota

import (
	"context"
	"crypto/rand"
	"database/sql"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/sqlite/sqlitedb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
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

func (e *Enforcer) drawRepo() (*StateRepo, error) {
	if e == nil || e.draws == nil || e.draws.db == nil {
		return nil, ErrUnavailable
	}

	return e.draws, nil
}

func (e *Enforcer) ReserveDraw(ctx context.Context, meta *types.MessageContext, exempt bool, lease time.Duration) (DrawOperation, error) {
	r, err := e.drawRepo()
	if err != nil {
		return DrawOperation{}, err
	}

	if meta == nil || meta.CanonicalMessageID == "" || meta.RoomID == "" || meta.UserID == "" || lease <= 0 {
		return DrawOperation{}, errors.New("draw operation identity and lease are required")
	}

	exempt = exempt || e.limit <= 0

	threadID, scope := meta.OutboundThread()
	date := quotaDate(types.KSTDate(e.now()))

	var op DrawOperation

	err = statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		op = DrawOperation{MessageID: meta.CanonicalMessageID, ClaimToken: rand.Text(), State: DrawReserved, Remaining: -1}

		result, insertErr := tx.ExecContext(ctx, insertDrawSQL, op.MessageID, meta.RoomID, meta.UserID, meta.ActiveSessionID, threadID, scope, date, !exempt, op.ClaimToken, tx.NowMS()+lease.Milliseconds(), tx.NowMS())
		if insertErr != nil {
			return fmt.Errorf("insert draw operation: %w", insertErr)
		}

		inserted, countErr := result.RowsAffected()
		if countErr != nil {
			return fmt.Errorf("count draw operation insert: %w", countErr)
		}

		uncharged := exempt

		op.New = inserted == 1

		if !op.New {
			if uncharged, insertErr = replayDrawReservation(ctx, tx, meta, date, lease, &op); insertErr != nil {
				return insertErr
			}
		}

		if op.New && !uncharged {
			return e.reserveDrawUsage(ctx, tx, meta.UserID, date, &op)
		}

		return nil
	})
	if err != nil {
		return DrawOperation{}, fmt.Errorf("reserve draw operation: %w", err)
	}

	return op, nil
}

func replayDrawReservation(ctx context.Context, tx *statedb.Tx, meta *types.MessageContext, date string, lease time.Duration, op *DrawOperation) (bool, error) {
	if _, err := ExpireDraws(ctx, tx, []string{op.MessageID}); err != nil {
		return false, fmt.Errorf("reconcile expired draw: %w", err)
	}

	var (
		room, user, sessionID, targetThread string
		targetScope                         int
		charged                             bool
	)

	if err := tx.QueryRowContext(ctx, readDrawSQL, op.MessageID).Scan(&room, &user, &sessionID, &targetThread, &targetScope, &charged, &op.ClaimToken, &op.State, &op.Remaining); err != nil {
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
	if _, err := tx.ExecContext(ctx, reclaimDrawSQL, op.MessageID, op.ClaimToken, date, lease.Milliseconds(), tx.NowMS()); err != nil {
		return false, fmt.Errorf("reclaim unattempted draw: %w", err)
	}

	op.New, op.State, op.Remaining = true, DrawReserved, -1

	return !charged, nil
}

func (e *Enforcer) reserveDrawUsage(ctx context.Context, tx *statedb.Tx, userID, date string, op *DrawOperation) error {
	reserved, err := reserveUsage(ctx, tx, userID, date, e.limit)
	if err != nil {
		return err
	}

	if !reserved.Allowed {
		return &ExceededError{Used: reserved.Used, Limit: e.limit}
	}

	op.Remaining = e.limit - reserved.Used
	if _, err := tx.ExecContext(ctx, setDrawRemainingSQL, op.MessageID, op.Remaining); err != nil {
		return fmt.Errorf("save draw reservation: %w", err)
	}

	return nil
}

func reserveUsage(ctx context.Context, tx *statedb.Tx, userID, date string, limit int) (ReserveResult, error) {
	var used int

	err := tx.QueryRowContext(ctx, reserveUsageSQL, userID, date, limit).Scan(&used)
	if err == nil {
		return ReserveResult{Allowed: true, Used: used}, nil
	}

	if !errors.Is(err, sql.ErrNoRows) {
		return ReserveResult{}, fmt.Errorf("reserve draw quota: %w", err)
	}

	err = tx.QueryRowContext(ctx, getUsageSQL, userID, date).Scan(&used)
	if errors.Is(err, sql.ErrNoRows) {
		return ReserveResult{}, nil
	}

	if err != nil {
		return ReserveResult{}, fmt.Errorf("read draw quota: %w", err)
	}

	return ReserveResult{Used: used}, nil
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

	return e.transitionDraw(sqlitedb.WithWritePriority(settleCtx), op, state)
}

func (e *Enforcer) transitionDraw(ctx context.Context, op DrawOperation, state DrawState) error {
	r, err := e.drawRepo()
	if err != nil {
		return err
	}

	var applied bool

	err = statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		var (
			userID, date string
			charged      bool
			changed      DrawState
		)

		scanErr := tx.QueryRowContext(ctx, transitionDrawSQL, op.MessageID, op.ClaimToken, state, tx.NowMS()).Scan(&userID, &date, &charged, &changed)
		if errors.Is(scanErr, sql.ErrNoRows) {
			return nil
		}

		if scanErr != nil {
			return fmt.Errorf("update draw operation: %w", scanErr)
		}

		applied = true

		if changed == DrawReleased && charged {
			return refundUsage(ctx, tx, userID, date, 1)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("transition draw operation: %w", err)
	}

	if !applied {
		return ErrDrawClaimLost
	}

	return nil
}

func refundUsage(ctx context.Context, tx *statedb.Tx, userID, date string, amount int) error {
	if _, err := tx.ExecContext(ctx, refundUsageSQL, userID, date, amount); err != nil {
		return fmt.Errorf("refund draw quota: %w", err)
	}

	return nil
}

func (e *Enforcer) CheckDraw(ctx context.Context, op DrawOperation) error {
	r, err := e.drawRepo()
	if err != nil {
		return err
	}

	var valid bool

	if err := r.db.Reader().QueryRowContext(ctx, checkDrawSQL, op.MessageID, op.ClaimToken, time.Now().UnixMilli()).Scan(&valid); err != nil {
		return fmt.Errorf("check draw operation claim: %w", err)
	}

	if !valid {
		return ErrDrawClaimLost
	}

	return nil
}
