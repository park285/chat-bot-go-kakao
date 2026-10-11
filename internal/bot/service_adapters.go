package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func adminchatDepsVal(s *Service) adminchat.Dependencies {
	return adminchat.Dependencies{
		Chat:     s.admin,
		Sessions: s.SessionTargets(),
		Messages: s.messages,
		Logger:   s.logger,
		SendReplyWithPolicy: func(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, meta, message, policy)
		},
	}
}

func memberIdentityDepsVal(s *Service) memberidentity.Deps {
	return memberidentity.Deps{
		Runtime:            serviceRuntime{s},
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

func memberIdentityMetaFrom(meta *types.MessageContext) *types.MessageContext {
	if meta == nil {
		return &types.MessageContext{}
	}

	// nickname 변경 알림도 reply이므로 canonical message ID를 보존해야 clientRequestId를 만든다.
	return &types.MessageContext{
		RoomID:             meta.RoomID,
		ThreadID:           meta.ThreadID,
		UserID:             meta.UserID,
		SenderName:         meta.SenderName,
		ChatLogID:          meta.ChatLogID,
		ThreadScope:        meta.ThreadScope,
		CanonicalMessageID: meta.CanonicalMessageID,
	}
}

var _ memberidentity.Runtime = serviceRuntime{}
