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

// resolveChatSummaryCursorStore는 Postgres 백엔드가 가용하면 그것을, 불가하면(degraded 기동)
// metrics가 배선된 in-memory 폴백을 반환한다. 폴백은 size cap·eviction을 가져 외부 입력에
// 비례한 무한 성장을 막는다.
func resolveChatSummaryCursorStore(ctx context.Context, in *botBuildInput) chatstats.CursorStore {
	if pg := buildChatSummaryCursorStore(ctx, in); pg != nil {
		return pg
	}

	var metrics chatstats.CursorStoreMetrics

	if in != nil && in.Metrics != nil {
		metrics = in.Metrics
	}

	return chatstats.NewInMemoryCursorStoreWithMetrics(0, metrics)
}
