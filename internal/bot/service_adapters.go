package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/convert"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memorycmd"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type (
	AdminOptions          = adminchat.Options
	AdminMemoryListResult = adminchat.MemoryListResult
	AdminMemoryItem       = adminchat.MemoryItem
)

func adminchatDepsVal(s *Service) adminchat.Dependencies {
	s = ensureServiceNilGuards(s)

	return adminchat.Dependencies{
		Chat:     s.admin,
		Sessions: s.sessions,
		Messages: s.messages,
		Logger:   s.logger,
		SendReplyWithPolicy: func(ctx context.Context, meta *adminchat.MessageMeta, message string, policy adminchat.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: policy.FailureLog})
		},
	}
}

type serviceConvertRuntime struct{ *Service }

func (r serviceConvertRuntime) RejectIfBanned(meta *convert.MessageMeta) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceConvertRuntime) SendMarkdownReplyWithPolicy(
	ctx context.Context,
	meta *convert.MessageMeta,
	markdown, failureLog string,
) bool {
	return r.sendMarkdownReplyWithPolicy(ctx, meta, markdown, replyPolicy{failureLog: failureLog})
}

func (r serviceConvertRuntime) SendConvertUsageReply(ctx context.Context, meta *convert.MessageMeta, markdown string) bool {
	return r.sendMarkdownReplyWithPolicy(ctx, meta, markdown, replyPolicy{
		failureLog: "send_convert_usage_message_failed",
		observeSuccess: func(m botMetrics) {
			m.ObserveBotUsageReply()
		},
	})
}

func convertDepsVal(s *Service) convert.Deps {
	s = ensureServiceNilGuards(s)

	return convert.Deps{
		Runtime:  serviceConvertRuntime{s},
		Messages: s.messages,
	}
}

var _ convert.Runtime = serviceConvertRuntime{}

type serviceHangangRuntime struct{ *Service }

func (r serviceHangangRuntime) SendReplyWithPolicy(ctx context.Context, meta *hangang.MessageMeta, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

func (r serviceHangangRuntime) SendLoggedFailureReply(
	ctx context.Context,
	meta *hangang.MessageMeta,
	logKey, detail, messageKey, failureLog string,
) {
	r.sendLoggedFailureReply(ctx, meta, logKey, detail, messageKey, failureLog)
}

func hangangDepsVal(s *Service) hangang.Deps {
	s = ensureServiceNilGuards(s)

	return hangang.Deps{
		Runtime:  serviceHangangRuntime{s},
		Reporter: s.hangang,
	}
}

var _ hangang.Runtime = serviceHangangRuntime{}

type serviceMemoryCmdRuntime struct{ *Service }

func (r serviceMemoryCmdRuntime) SendReplyWithPolicy(ctx context.Context, meta *memorycmd.MessageMeta, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

type serviceMemoryCmdMessages struct {
	provider *messageprovider.Provider
}

func (m serviceMemoryCmdMessages) Get(key string) string {
	return m.provider.Get(key)
}

func memoryCmdDepsVal(s *Service) memorycmd.Deps {
	s = ensureServiceNilGuards(s)

	return memorycmd.Deps{
		Runtime:               serviceMemoryCmdRuntime{s},
		Memory:                s.memory,
		Messages:              serviceMemoryCmdMessages{provider: s.messages},
		Logger:                s.logger,
		LongTermMemoryEnabled: s.longTermMemoryEnabled,
	}
}

var _ memorycmd.Runtime = serviceMemoryCmdRuntime{}

type serviceMemberIdentityRuntime struct{ *Service }

func (r serviceMemberIdentityRuntime) SendReplyWithPolicy(ctx context.Context, meta *memberidentity.MessageMeta, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

func memberIdentityDepsVal(s *Service) memberidentity.Deps {
	s = ensureServiceNilGuards(s)

	return memberidentity.Deps{
		Runtime:            serviceMemberIdentityRuntime{s},
		Messages:           s.messages,
		Logger:             s.logger,
		NicknameEvents:     s.nicknameEvents,
		DesignatedNames:    s.designatedUserNames,
		NicknameProjection: nicknameProjectionInvalidator(s),
		BannedUserIDs:      s.bannedUserIDs,
	}
}

func nicknameProjectionInvalidator(s *Service) memberidentity.NicknameProjectionInvalidator {
	if s.nicknameProjection == nil {
		return nil
	}

	return s.nicknameProjection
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

var _ memberidentity.Runtime = serviceMemberIdentityRuntime{}
