package app

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
)

func buildNicknameHistoryStore(ctx context.Context, in *botBuildInput) bot.NicknameHistoryStore {
	if in == nil || in.QuotaDB == nil {
		return nil
	}

	if err := bot.MigrateNicknameHistorySchema(ctx, in.QuotaDB); err != nil {
		if in.Logger != nil {
			in.Logger.Warn("nickname_history_schema_migration_failed", slog.Any("error", err))
		}

		return nil
	}

	return bot.NewPostgresNicknameHistoryStore(in.QuotaDB)
}
