package app

import (
	"context"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

// startMentionInboxPruneLoop는 MENTION_INBOX_ENABLED와 무관하게 보존 기간이 지난 mention inbox 행을 정리한다.
func (a *App) startMentionInboxPruneLoop(ctx context.Context, pool *pgxpool.Pool) {
	if a == nil || a.cfg == nil || pool == nil {
		return
	}

	loop := mentioninbox.PruneLoop{
		Repository: mentioninbox.NewPostgresRepository(pool, a.metrics),
		Retention:  a.cfg.MentionInboxRetention,
		Interval:   a.cfg.MentionInboxPruneInterval,
		BatchSize:  a.cfg.MentionInboxPruneBatchSize,
		Logger:     a.logger,
	}

	a.mentionPrune = startBackgroundLoop(ctx, a.logger, "mention_inbox_prune_loop", loop.Run)
}
