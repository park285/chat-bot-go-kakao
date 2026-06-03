package app

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func buildNicknameHistoryStore(ctx context.Context, in *botBuildInput) profile.NicknameHistoryStore {
	if in == nil || in.QuotaDB == nil {
		return nil
	}

	if in.Cfg.DatabaseBootstrapEnabled {
		if err := profile.MigrateNicknameHistorySchema(ctx, in.QuotaDB); err != nil {
			if in.Logger != nil {
				in.Logger.Warn("nickname_history_schema_migration_failed", slog.Any("error", err))
			}

			return nil
		}
	}

	return profile.NewPostgresNicknameHistoryStore(in.QuotaDB)
}
