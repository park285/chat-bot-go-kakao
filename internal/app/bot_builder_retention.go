package app

import (
	"context"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func buildUsageRetention(in *botBuildInput) *question.PruneRotation {
	if in == nil || in.QuotaPool == nil {
		return nil
	}

	return newUsageRetention(in.QuotaPool)
}

func newUsageRetention(pool *pgxpool.Pool) *question.PruneRotation {
	return question.NewPruneRotation(
		bindPrunePool(pool, quota.ExpireDueDrawClaims),
		bindPrunePool(pool, quota.PruneTerminalDrawOperations),
		bindPrunePool(pool, usage.PruneRepliesBefore),
		bindPrunePool(pool, session.PruneTurnApplicationsBefore),
		bindPrunePool(pool, usage.PruneSessionDeletionsBefore),
		bindPrunePool(pool, usage.PruneLedgerBefore),
		bindPrunePool(pool, quota.PruneUsageBefore),
	)
}

func bindPrunePool(pool *pgxpool.Pool, prune func(context.Context, *pgxpool.Pool, time.Time, int) (int64, error)) question.PruneTarget {
	return func(ctx context.Context, before time.Time, limit int) (int64, error) {
		return prune(ctx, pool, before, limit)
	}
}
