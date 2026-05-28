package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
)

type (
	AdminOptions               = adminchat.Options
	AdminMemoryListResult      = adminchat.MemoryListResult
	AdminMemoryItem            = adminchat.MemoryItem
	AdminMemoryMigrationResult = adminchat.MemoryMigrationResult
	AdminDLQItem               = adminchat.DLQItem
)

func adminchatMetaFromMessageContext(meta *messageContext) *adminchat.MessageMeta {
	if meta == nil {
		return &adminchat.MessageMeta{}
	}

	return &adminchat.MessageMeta{
		RoomID: meta.RoomID,
		UserID: meta.UserID,
	}
}

func (s *Service) adminchatDepsVal() adminchat.Dependencies {
	s = ensureServiceNilGuards(s)

	return adminchat.Dependencies{
		Chat:     s.admin,
		Sessions: s.sessions,
		Messages: s.messages,
		Logger:   s.logger,
		SendReplyWithPolicy: func(ctx context.Context, meta *adminchat.MessageMeta, message string, policy adminchat.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, messageContextFromAdminchatMeta(meta), message, replyPolicy{failureLog: policy.FailureLog})
		},
	}
}

func messageContextFromAdminchatMeta(meta *adminchat.MessageMeta) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	return &messageContext{
		RoomID: meta.RoomID,
		UserID: meta.UserID,
	}
}

