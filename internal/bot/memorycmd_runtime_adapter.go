package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memorycmd"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type serviceMemoryCmdRuntime struct{ *Service }

func (r serviceMemoryCmdRuntime) SendReplyWithPolicy(ctx context.Context, meta *memorycmd.MessageMeta, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, messageContextFromMemoryCmdMeta(meta), message, replyPolicy{failureLog: failureLog})
}

type serviceMemoryCmdMessages struct {
	provider *messageprovider.Provider
}

func (m serviceMemoryCmdMessages) Get(key string) string {
	return m.provider.Get(key)
}

func (s *Service) memoryCmdDepsVal() memorycmd.Deps {
	s = ensureServiceNilGuards(s)

	return memorycmd.Deps{
		Runtime:               serviceMemoryCmdRuntime{s},
		Memory:                s.memory,
		Messages:              serviceMemoryCmdMessages{provider: s.messages},
		Logger:                s.logger,
		LongTermMemoryEnabled: s.longTermMemoryEnabled,
	}
}

func memoryCmdMetaFrom(meta *messageContext) *memorycmd.MessageMeta {
	if meta == nil {
		return &memorycmd.MessageMeta{}
	}

	return &memorycmd.MessageMeta{
		RoomID:      meta.RoomID,
		ThreadID:    meta.ThreadID,
		UserID:      meta.UserID,
		ThreadScope: meta.ThreadScope,
		ChatLogID:   meta.ChatLogID,
	}
}

func messageContextFromMemoryCmdMeta(meta *memorycmd.MessageMeta) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	return &messageContext{
		RoomID:      meta.RoomID,
		ThreadID:    meta.ThreadID,
		UserID:      meta.UserID,
		ThreadScope: meta.ThreadScope,
		ChatLogID:   meta.ChatLogID,
	}
}

var _ memorycmd.Runtime = serviceMemoryCmdRuntime{}
