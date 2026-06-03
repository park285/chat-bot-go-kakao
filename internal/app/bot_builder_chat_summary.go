package app

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
)

func buildChatSummaryCursorStore(ctx context.Context, in *botBuildInput) *bot.PostgresChatSummaryCursorStore {
	if in == nil || in.QuotaDB == nil {
		return nil
	}

	if in.Cfg.DatabaseBootstrapEnabled {
		if err := bot.MigrateChatSummaryCursorSchema(ctx, in.QuotaDB); err != nil {
			if in.Logger != nil {
				in.Logger.Warn("chat_summary_cursor_schema_migration_failed", slog.Any("error", err))
			}

			return nil
		}
	}

	return bot.NewPostgresChatSummaryCursorStore(in.QuotaDB)
}
