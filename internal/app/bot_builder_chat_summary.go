package app

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

// buildChatSummaryCursorStore는 요약 cursor를 PostgreSQL에 둔다. PostgreSQL quota pool이 없으면 nil을 돌려주고
// bot.NewService의 필수 저장소 검증이 기동을 거절한다.
func buildChatSummaryCursorStore(_ context.Context, in *botBuildInput) *chatstats.PostgresCursorStore {
	if in == nil || in.QuotaPool == nil {
		return nil
	}

	return chatstats.NewPostgresCursorStore(in.QuotaPool)
}
