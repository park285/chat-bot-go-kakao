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

// resolveChatSummaryCursorStore는 Postgres 백엔드가 가용하면 그것을, 불가하면(degraded 기동)
// metrics가 배선된 in-memory 폴백을 반환한다. 폴백은 size cap·eviction을 가져 외부 입력에
// 비례한 무한 성장을 막는다.
func resolveChatSummaryCursorStore(ctx context.Context, in *botBuildInput) bot.ChatSummaryCursorStore {
	if pg := buildChatSummaryCursorStore(ctx, in); pg != nil {
		return pg
	}

	var metrics bot.ChatSummaryCursorStoreMetrics

	if in != nil && in.Metrics != nil {
		metrics = in.Metrics
	}

	return bot.NewInMemoryChatSummaryCursorStoreWithMetrics(metrics)
}
