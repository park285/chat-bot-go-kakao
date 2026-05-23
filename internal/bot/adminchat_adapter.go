package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type (
	AdminOptions            = adminchat.Options
	AdminMemoryListResult   = adminchat.MemoryListResult
	AdminMemoryItem         = adminchat.MemoryItem
	AdminMemoryMigrationResult = adminchat.MemoryMigrationResult
	AdminDLQItem            = adminchat.DLQItem
)

type adminAuditLogger = adminchat.AuditLogger

type adminMemoryManager = adminchat.MemoryManager

func adminchatMetaFromMessageContext(meta *messageContext) *adminchat.MessageMeta {
	if meta == nil {
		return &adminchat.MessageMeta{}
	}

	return &adminchat.MessageMeta{
		RoomID: meta.roomID,
		UserID: meta.userID,
	}
}

func newAdminchatController(s *Service) adminchat.Controller {
	if s == nil {
		s = &Service{}
	}
	if s.serviceCoreDeps == nil {
		s.serviceCoreDeps = &serviceCoreDeps{}
	}
	if s.serviceFeatureDeps == nil {
		s.serviceFeatureDeps = &serviceFeatureDeps{}
	}

	return adminchat.NewController(adminchat.Dependencies{
		Chat:     s.admin,
		Sessions: s.sessions,
		Messages: s.messages,
		Logger:   s.logger,
		SendReplyWithPolicy: func(ctx context.Context, meta *adminchat.MessageMeta, message string, policy adminchat.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, messageContextFromAdminchatMeta(meta), message, replyPolicy{failureLog: policy.FailureLog})
		},
	})
}

func messageContextFromAdminchatMeta(meta *adminchat.MessageMeta) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	return &messageContext{
		roomID: meta.RoomID,
		userID: meta.UserID,
	}
}

func (s adminController) handleAdminCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	newAdminchatController(s.Service).HandleAdminCommand(ctx, adminchatMetaFromMessageContext(meta), parsed.Admin)
}
