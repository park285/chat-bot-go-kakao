package app

import (
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

func (a *App) newMentionInboxPruneLoop() (mentioninbox.PruneLoop, error) {
	loop, err := mentioninbox.NewPruneLoop(
		mentioninbox.NewStateRepository(a.stateDB, a.metrics),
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
