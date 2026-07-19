package bot

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
)

type serviceProfileRuntime struct{ *Service }

func (r serviceProfileRuntime) SendReplyWithPolicy(ctx context.Context, meta *messageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

func (r serviceProfileRuntime) RejectIfBanned(meta *messageContext) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceProfileRuntime) DownloadImage(ctx context.Context, imageURL string) (*profile.ImageDownloadResult, error) {
	result, err := profile.DownloadMedia(ctx, imageURL)
	if err != nil {
		return nil, fmt.Errorf("download profile image: %w", err)
	}

	return result, nil
}

func (r serviceProfileRuntime) SendImageReply(ctx context.Context, cmd ImageReplyCommand) error {
	if err := r.imageReplier.SendImageReply(ctx, cmd); err != nil {
		return fmt.Errorf("send profile image reply: %w", err)
	}

	return nil
}

func (r serviceProfileRuntime) ReplyContext(ctx context.Context) context.Context {
	return replyContext(ctx)
}

func (r serviceProfileRuntime) MentionTargetsWithPromptNames(prompt string, targets []IncomingMentionTarget) []IncomingMentionTarget {
	return mentions.TargetsWithPromptNames(prompt, targets)
}

func (r serviceProfileRuntime) ImageReplyCommand(meta *messageContext, imageData []byte, mimeType string) ImageReplyCommand {
	return imageReplyCommandWithMIME(meta, imageData, mimeType)
}

func profileDepsVal(s *Service) profile.Deps {
	return profile.Deps{
		Runtime:                      serviceProfileRuntime{s},
		ProfileLookup:                s.profileLookup,
		DesignatedNames:              s.designatedUserNames,
		DesignatedIndex:              s.designatedNameIndex,
		NicknameHistoryDisplayLimits: s.nicknameHistoryDisplayLimits,
		Messages:                     s.messages,
		Logger:                       s.logger,
	}
}

var _ profile.Runtime = serviceProfileRuntime{}

type serviceSessionRuntime struct{ *Service }

func (r serviceSessionRuntime) SendSessionReply(ctx context.Context, meta *messageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

func (r serviceSessionRuntime) AcquireSessionUserLock(ctx context.Context, meta *messageContext, scope sessioncmd.UserLockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
}

func (r serviceSessionRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *messageContext) bool {
	return r.resolveActiveSessionUnderLock(ctx, meta)
}

func (r serviceSessionRuntime) AcquireAskLockForMutation(ctx context.Context, meta *messageContext) func() {
	return r.acquireAskLockForMutation(ctx, meta)
}

func sessionCmdDeps(s *Service) sessioncmd.Deps {
	deps := sessioncmd.Deps{
		Catalog:               s.catalog,
		MetadataRepo:          s.metadataRepo,
		Sessions:              s.sessions,
		Memory:                s.memory,
		Logger:                s.logger,
		Messages:              s.messages,
		SessionMaxCount:       s.sessionMaxCount,
		SessionMaxListSize:    s.sessionMaxListSize,
		SessionMaxPinned:      s.sessionMaxPinned,
		DefaultChatModel:      s.defaultChatModel,
		SessionTemperatureMin: s.sessionTemperatureMin,
		SessionTemperatureMax: s.sessionTemperatureMax,
		LongTermMemoryEnabled: s.longTermMemoryEnabled,
		Runtime:               serviceSessionRuntime{s},
	}

	if coordinator, ok := s.questionStatus.usage.(sessioncmd.SessionReplyDeletionCoordinator); ok {
		deps.ReplyOutbox = coordinator
	}

	return deps
}
