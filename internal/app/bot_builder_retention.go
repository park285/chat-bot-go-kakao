package app

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func buildUsageRetention(in *botBuildInput) *question.PruneRotation {
	if in == nil || in.StateDB == nil {
		return nil
	}

	return newUsageRetention(in.StateDB)
}

func newUsageRetention(db *statedb.DB) *question.PruneRotation {
	return question.NewPruneRotation(
		bindPruneState(db, quota.ExpireDueDrawClaims),
		bindPruneState(db, quota.PruneTerminalDrawOperations),
		bindPruneState(db, usage.PruneRepliesBefore),
		bindPruneState(db, session.PruneTurnApplicationsBefore),
		bindPruneState(db, usage.PruneSessionDeletionsBefore),
		bindPruneState(db, usage.PruneLedgerBefore),
		bindPruneState(db, quota.PruneUsageBefore),
	)
}

func bindPruneState(db *statedb.DB, prune func(context.Context, *statedb.DB, time.Time, int) (int64, error)) question.PruneTarget {
	return func(ctx context.Context, before time.Time, limit int) (int64, error) {
		return prune(ctx, db, before, limit)
	}
}
