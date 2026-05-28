package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/convert"
)

type serviceConvertRuntime struct{ *Service }

func (r serviceConvertRuntime) RejectIfBanned(meta *convert.MessageMeta) bool {
	return r.rejectIfBanned(messageContextFromConvertMeta(meta))
}

func (r serviceConvertRuntime) SendMarkdownReplyWithPolicy(
	ctx context.Context,
	meta *convert.MessageMeta,
	markdown, failureLog string,
) bool {
	return r.sendMarkdownReplyWithPolicy(ctx, messageContextFromConvertMeta(meta), markdown, replyPolicy{failureLog: failureLog})
}

func (r serviceConvertRuntime) SendConvertUsageReply(ctx context.Context, meta *convert.MessageMeta, markdown string) bool {
	return r.sendMarkdownReplyWithPolicy(ctx, messageContextFromConvertMeta(meta), markdown, replyPolicy{
		failureLog: "send convert usage message failed",
		observeSuccess: func(m botMetrics) {
			m.ObserveBotUsageReply()
		},
	})
}

func (s *Service) convertDepsVal() convert.Deps {
	s = ensureServiceNilGuards(s)

	return convert.Deps{
		Runtime:  serviceConvertRuntime{s},
		Messages: s.messages,
	}
}

func convertMetaFrom(meta *messageContext) *convert.MessageMeta {
	if meta == nil {
		return &convert.MessageMeta{}
	}

	return &convert.MessageMeta{
		RoomID:      meta.RoomID,
		ThreadID:    meta.ThreadID,
		ThreadScope: meta.ThreadScope,
		ChatLogID:   meta.ChatLogID,
		UserID:      meta.UserID,
	}
}

func messageContextFromConvertMeta(meta *convert.MessageMeta) *messageContext {
	if meta == nil {
		return nil
	}

	return &messageContext{
		RoomID:      meta.RoomID,
		ThreadID:    meta.ThreadID,
		ThreadScope: meta.ThreadScope,
		ChatLogID:   meta.ChatLogID,
		UserID:      meta.UserID,
	}
}

var _ convert.Runtime = serviceConvertRuntime{}
