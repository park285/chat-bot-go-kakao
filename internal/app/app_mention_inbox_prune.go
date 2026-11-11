package app

import (
	"context"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

// MENTION_INBOX_ENABLED와 무관하게 실행한다.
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
