package bot

import (
	"context"
	"errors"
	"fmt"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (r serviceRuntime) DownloadProfileMedia(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
	result, err := image.DownloadMedia(ctx, imageURL, profile.MediaContentType)
	if err != nil {
		return nil, fmt.Errorf("download profile image: %w", err)
	}

	return result, nil
}

func (r serviceRuntime) SendImageReply(ctx context.Context, cmd types.ImageReplyCommand) error {
	if r.Service == nil || reflectutil.IsNil(r.imageReplier) {
		return errors.New("profile image replier unavailable")
	}

	if err := r.imageReplier.SendImageReply(ctx, cmd); err != nil {
		return fmt.Errorf("send profile image reply: %w", err)
	}

	return nil
}

func (r serviceRuntime) ReplyContext(ctx context.Context) context.Context {
	return replyContext(ctx)
}

func (r serviceRuntime) MentionTargetsWithPromptNames(prompt string, targets []types.IncomingMentionTarget) []types.IncomingMentionTarget {
	return mentions.TargetsWithPromptNames(prompt, targets)
}

func (r serviceRuntime) ImageReplyCommand(meta *types.MessageContext, imageData []byte, mimeType string) types.ImageReplyCommand {
	return imageReplyCommandWithMIME(meta, imageData, mimeType)
}

func profileDepsVal(s *Service) profile.Deps {
	return profile.Deps{
		Runtime:                      serviceRuntime{s},
		ProfileLookup:                s.profileLookup,
		DesignatedNames:              s.designatedUserNames,
		DesignatedIndex:              s.designatedNameIndex,
		NicknameHistoryDisplayLimits: s.nicknameHistoryDisplayLimits,
		Messages:                     s.messages,
		Logger:                       s.logger,
	}
}

var _ profile.Runtime = serviceRuntime{}

type serviceProfileDeps struct {
	profileLookup      profile.LookupClient
	observedRoomStore  profile.ObservedRoomStore
	nicknameProjection profile.NicknameProjectionStore
}

func newServiceProfileDeps(opts *Options) serviceProfileDeps {
	return serviceProfileDeps{
		profileLookup:      opts.ProfileLookup,
		observedRoomStore:  opts.ObservedRoomStore,
		nicknameProjection: opts.NicknameProjection,
	}
}
