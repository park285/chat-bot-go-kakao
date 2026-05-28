package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/convert"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memorycmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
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

const (
	memberNicknameUpdatedEventType   = memberidentity.MemberNicknameUpdatedEventType
	memberIdentityEventProfileChange = memberidentity.MemberIdentityEventProfileChange
)

type serviceMemberIdentityRuntime struct{ *Service }

func (r serviceMemberIdentityRuntime) SendReplyWithPolicy(ctx context.Context, meta *memberidentity.MessageMeta, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, messageContextFromMemberIdentityMeta(meta), message, replyPolicy{failureLog: failureLog})
}

func (s *Service) memberIdentityDepsVal() memberidentity.Deps {
	s = ensureServiceNilGuards(s)

	var nicknameUpdateStore profile.NicknameUpdateStore
	if store, ok := s.nicknameHistoryStore.(profile.NicknameUpdateStore); ok {
		nicknameUpdateStore = store
	}

	return memberidentity.Deps{
		Runtime:              serviceMemberIdentityRuntime{s},
		NicknameHistoryStore: s.nicknameHistoryStore,
		NicknameUpdateStore:  nicknameUpdateStore,
		Messages:             s.messages,
		Logger:               s.logger,
		NicknameEvents:       s.nicknameEvents,
	}
}

func memberIdentityMetaFrom(meta *messageContext) *memberidentity.MessageMeta {
	if meta == nil {
		return &memberidentity.MessageMeta{}
	}

	return &memberidentity.MessageMeta{
		RoomID:      meta.RoomID,
		ThreadID:    meta.ThreadID,
		UserID:      meta.UserID,
		SenderName:  meta.SenderName,
		ChatLogID:   meta.ChatLogID,
		ThreadScope: meta.ThreadScope,
	}
}

func messageContextFromMemberIdentityMeta(meta *memberidentity.MessageMeta) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	return &messageContext{
		RoomID:      meta.RoomID,
		ThreadID:    meta.ThreadID,
		UserID:      meta.UserID,
		SenderName:  meta.SenderName,
		ChatLogID:   meta.ChatLogID,
		ThreadScope: meta.ThreadScope,
	}
}

var _ memberidentity.Runtime = serviceMemberIdentityRuntime{}
