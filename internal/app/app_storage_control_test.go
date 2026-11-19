package app

import (
	"context"
	"errors"
	"log/slog"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestQuotaControlSettlesWhileOrdinaryTransactionSaturatesPool(t *testing.T) {
	logger := slog.New(slog.DiscardHandler)
	pool := newQuotaControlPool(t, logger)

	repository := usage.NewRepository(pool)
	staged := usage.StagedReply{
		CanonicalMessageID: "message:control", UserID: "user-control", RoomID: "room-control",
		ClientRequestID: "request-control", ReplyText: "answer", StorageText: "answer", TotalTokens: 7,
	}

	if _, stageErr := repository.StageReply(t.Context(), staged); stageErr != nil {
		t.Fatal(stageErr)
	}

	state := question.State{Usage: repository, WriteTimeout: time.Second}
	meta := &types.MessageContext{CanonicalMessageID: staged.CanonicalMessageID, UserID: staged.UserID, RoomID: staged.RoomID}
	quotaRepo := quota.NewPostgresRepo(pool)
	enforcer := quota.NewEnforcer(quotaRepo, quotaRepo, 10)

	op, err := enforcer.ReserveDraw(t.Context(), meta, false, time.Minute)
	if err != nil {
		t.Fatal(err)
	}

	if startErr := enforcer.StartDraw(t.Context(), op); startErr != nil {
		t.Fatal(startErr)
	}

	tx, err := pool.Begin(t.Context())
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		if rollbackErr := pgxdb.Rollback(t.Context(), tx); rollbackErr != nil {
			t.Error(rollbackErr)
		}
	})

	cancel, ordinaryDone := queueBlockedOrdinaryQuery(t, pool)
	defer cancel()

	if !state.MarkReplyDelivered(t.Context(), logger, meta) || !state.ClearReply(t.Context(), logger, meta) {
		t.Fatal("reply settlement could not use reserved capacity")
	}

	if finishErr := enforcer.FinishDraw(t.Context(), op, quota.DrawUnknown); finishErr != nil {
		t.Fatalf("draw outcome_unknown settlement: %v", finishErr)
	}

	select {
	case queryErr := <-ordinaryDone:
		t.Fatalf("ordinary acquisition completed before release/cancellation: %v", queryErr)
	default:
	}

	cancel()

	if queryErr := <-ordinaryDone; !errors.Is(queryErr, context.Canceled) {
		t.Fatalf("queued ordinary acquisition = %v, want cancellation", queryErr)
	}

	if rollbackErr := pgxdb.Rollback(t.Context(), tx); rollbackErr != nil {
		t.Fatal(rollbackErr)
	}

	assertQuotaControlSettlement(t, pool, repository, staged, op)
}

func queueBlockedOrdinaryQuery(t *testing.T, pool *pgxpool.Pool) (context.CancelFunc, <-chan error) {
	t.Helper()

	queuedCtx, cancel := context.WithTimeout(t.Context(), 2*time.Second)
	t.Cleanup(cancel)

	ordinaryDone := make(chan error, 1)

	go func() {
		_, queryErr := pool.Exec(queuedCtx, "SELECT 1")
		ordinaryDone <- queryErr
	}()

	select {
	case queryErr := <-ordinaryDone:
		t.Fatalf("ordinary acquisition escaped held transaction: %v", queryErr)
	case <-time.After(20 * time.Millisecond):
	}

	return cancel, ordinaryDone
}

func assertQuotaControlSettlement(t *testing.T, pool *pgxpool.Pool, repository *usage.Repository, staged usage.StagedReply, op quota.DrawOperation) {
	t.Helper()

	reply, found, err := repository.LoadReply(t.Context(), staged.CanonicalMessageID)
	if err != nil || !found || !reply.Finalized {
		t.Fatalf("settled reply = %+v, found=%v, error=%v", reply, found, err)
	}

	daily, err := repository.Get(t.Context(), staged.UserID)
	if err != nil || daily.Tokens != 7 {
		t.Fatalf("settled usage = %+v, error=%v", daily, err)
	}

	var drawState string

	if queryErr := pool.QueryRow(t.Context(), "SELECT state FROM draw_operations WHERE message_id=$1", op.MessageID).Scan(&drawState); queryErr != nil || drawState != string(quota.DrawUnknown) {
		t.Fatalf("draw state = %q, error=%v", drawState, queryErr)
	}
}

func newQuotaControlPool(t *testing.T, logger *slog.Logger) *pgxpool.Pool {
	t.Helper()

	db, dsn := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), db, db.Config().ConnConfig.User); err != nil {
		t.Fatal(err)
	}

	cfg := &config.Config{DatabaseQuotaMaxOpenConns: 2, DatabaseConnMaxLifetime: time.Hour, DatabaseConnMaxIdleTime: time.Minute}

	pool, err := openQuotaPool(t.Context(), dsn, cfg, logger)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(pool.Close)

	return pool
}
