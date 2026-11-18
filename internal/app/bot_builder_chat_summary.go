package app

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

func buildChatSummaryCursorStore(_ context.Context, in *botBuildInput) *chatstats.PostgresCursorStore {
	if in == nil || in.QuotaPool == nil {
		return nil
	}

	return chatstats.NewPostgresCursorStore(in.QuotaPool)
}
