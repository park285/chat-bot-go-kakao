package bot

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type serviceProfileRuntime struct{ *Service }

func (r serviceProfileRuntime) SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: failureLog})
}

func (r serviceProfileRuntime) RejectIfBanned(meta *types.MessageContext) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceProfileRuntime) DownloadImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
	result, err := image.DownloadMedia(ctx, imageURL, profile.MediaContentType)
	if err != nil {
		return nil, fmt.Errorf("download profile image: %w", err)
	}

	return result, nil
}

func (r serviceProfileRuntime) SendImageReply(ctx context.Context, cmd draw.ImageReplyCommand) error {
	if r.Service == nil || reflectutil.IsNil(r.imageReplier) {
		return errors.New("profile image replier unavailable")
	}

	if err := r.imageReplier.SendImageReply(ctx, cmd); err != nil {
		return fmt.Errorf("send profile image reply: %w", err)
	}

	return nil
}

func (r serviceProfileRuntime) ReplyContext(ctx context.Context) context.Context {
	return replyContext(ctx)
}

func (r serviceProfileRuntime) MentionTargetsWithPromptNames(prompt string, targets []types.IncomingMentionTarget) []types.IncomingMentionTarget {
	return mentions.TargetsWithPromptNames(prompt, targets)
}

func (r serviceProfileRuntime) ImageReplyCommand(meta *types.MessageContext, imageData []byte, mimeType string) draw.ImageReplyCommand {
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

func (r serviceSessionRuntime) SendSessionReply(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: failureLog})
}

func (r serviceSessionRuntime) AcquireSessionUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, scope, ttl)
}

func (r serviceSessionRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	return r.resolveActiveSessionUnderLock(ctx, meta)
}

func (r serviceSessionRuntime) AcquireAskLockForMutation(ctx context.Context, meta *types.MessageContext) func() {
	return r.acquireAskLockForMutation(ctx, meta)
}

func sessionCmdDeps(s *Service) sessioncmd.Deps {
	deps := sessioncmd.Deps{
		Catalog:            s.catalog,
		MetadataRepo:       s.metadataRepo,
		Sessions:           s.sessions,
		Logger:             s.logger,
		Messages:           s.messages,
		SessionMaxCount:    s.sessionMaxCount,
		SessionMaxListSize: s.sessionMaxListSize,
		SessionMaxPinned:   s.sessionMaxPinned,
		Runtime:            serviceSessionRuntime{s},
	}

	if coordinator, ok := s.questionStatus.usage.(sessioncmd.SessionReplyDeletionCoordinator); ok {
		deps.ReplyOutbox = coordinator
	}

	return deps
}
