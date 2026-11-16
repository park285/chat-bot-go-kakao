package app

import (
	"fmt"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

// MENTION_INBOX_ENABLED와 무관하게 실행한다.
func (a *App) newMentionInboxPruneLoop(pool *pgxpool.Pool) (mentioninbox.PruneLoop, error) {
	loop, err := mentioninbox.NewPruneLoop(
		mentioninbox.NewPostgresRepository(pool, a.metrics),
		a.cfg.MentionInboxRetention,
		a.cfg.MentionInboxPruneInterval,
		a.cfg.MentionInboxPruneBatchSize,
		a.logger,
	)
	if err != nil {
		return mentioninbox.PruneLoop{}, fmt.Errorf("create mention inbox prune loop: %w", err)
	}

	return loop, nil
}
