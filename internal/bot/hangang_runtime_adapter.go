package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/hangang"
)

type serviceHangangRuntime struct{ *Service }

func (r serviceHangangRuntime) SendReplyWithPolicy(ctx context.Context, meta *hangang.MessageMeta, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, messageContextFromHangangMeta(meta), message, replyPolicy{failureLog: failureLog})
}

func (r serviceHangangRuntime) SendLoggedFailureReply(
	ctx context.Context,
	meta *hangang.MessageMeta,
	logKey, detail, messageKey, failureLog string,
) {
	r.sendLoggedFailureReply(ctx, messageContextFromHangangMeta(meta), logKey, detail, messageKey, failureLog)
}

func (s *Service) hangangDepsVal() hangang.Deps {
	s = ensureServiceNilGuards(s)

	return hangang.Deps{
		Runtime:  serviceHangangRuntime{s},
		Reporter: s.hangang,
	}
}

func hangangMetaFrom(meta *messageContext) *hangang.MessageMeta {
	if meta == nil {
		return &hangang.MessageMeta{}
	}

	return &hangang.MessageMeta{
		RoomID:      meta.RoomID,
		ThreadID:    meta.ThreadID,
		UserID:      meta.UserID,
		ThreadScope: meta.ThreadScope,
		ChatLogID:   meta.ChatLogID,
	}
}

func messageContextFromHangangMeta(meta *hangang.MessageMeta) *messageContext {
	if meta == nil {
		return nil
	}

	return &messageContext{
		RoomID:      meta.RoomID,
		ThreadID:    meta.ThreadID,
		UserID:      meta.UserID,
		ThreadScope: meta.ThreadScope,
		ChatLogID:   meta.ChatLogID,
	}
}

var _ hangang.Runtime = serviceHangangRuntime{}
