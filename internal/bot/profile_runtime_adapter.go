package bot

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

type serviceProfileRuntime struct{ *Service }

func (r serviceProfileRuntime) SendReplyWithPolicy(ctx context.Context, meta *messageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

func (r serviceProfileRuntime) RejectIfBanned(meta *messageContext) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceProfileRuntime) DownloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error) {
	result, err := r.downloadImageFn(ctx, imageURL)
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
	return incomingMentionTargetsWithPromptNames(prompt, targets)
}

func (r serviceProfileRuntime) ImageReplyCommand(meta *messageContext, imageData []byte) ImageReplyCommand {
	return imageReplyCommand(meta, imageData)
}

func (s *Service) profileDepsVal() profile.Deps {
	s = ensureServiceNilGuards(s)

	return profile.Deps{
		Runtime:         serviceProfileRuntime{s},
		ProfileLookup:   s.profileLookup,
		NicknameHistory: s.nicknameHistoryStore,
		Messages:        s.messages,
		Logger:          s.logger,
	}
}

var _ profile.Runtime = serviceProfileRuntime{}
