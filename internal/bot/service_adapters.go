package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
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
