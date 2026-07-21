package app

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func mentionInboxPolicy(cfg *config.Config) mentioninbox.Policy {
	if cfg == nil {
		return mentioninbox.Policy{}
	}

	return mentioninbox.Policy{
		Enabled:         cfg.MentionInboxEnabled,
		DisabledRoomIDs: append([]string(nil), cfg.MentionInboxDisabledRoomIDs...),
		DisabledUserIDs: append([]string(nil), cfg.MentionInboxDisabledUserIDs...),
		BannedUserIDs:   append([]string(nil), cfg.BannedUserIDs...),
		BannedRoomIDs:   append([]string(nil), cfg.BannedRoomIDs...),
		RecentWindow:    cfg.MentionInboxRecentWindow,
		Retention:       cfg.MentionInboxRetention,
		ClaimLimit:      mentioninbox.MaxClaimItems,
	}
}

func buildMentionInboxRepository(in *botBuildInput) *mentioninbox.PostgresRepository {
	if in == nil || in.Cfg == nil || !in.Cfg.MentionInboxEnabled || in.MetadataPool == nil {
		return nil
	}

	return mentioninbox.NewPostgresRepository(in.MetadataPool, in.Metrics)
}
