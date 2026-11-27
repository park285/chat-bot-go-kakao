package app

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

func buildChatSummaryCursorStore(_ context.Context, in *botBuildInput) *chatstats.StateCursorStore {
	if in == nil || in.StateDB == nil {
		return nil
	}

	return chatstats.NewStateCursorStore(in.StateDB)
}
