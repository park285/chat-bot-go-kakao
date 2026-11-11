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

// newUsageRetention은 질문 사용량 보존 정리의 대상 목록을 조립한다. 목록 순서가 회전의 기준 순서이며 lease가 지난
// draw의 만료 전이가 terminal draw 정리보다 앞선다. 세션 소유 테이블도 metadata pool이 아닌 같은 QuotaPool로 정리한다.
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
