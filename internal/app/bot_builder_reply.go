package app

import (
	"context"
	"errors"
	"fmt"

	iris "github.com/park285/iris-client-go/v3/iris"

	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

type retryingImageReplier struct {
	delegate interface {
		types.ReplySender
		types.OrderedImageReplySender
	}
}

var _ types.OrderedImageReplySender = retryingImageReplier{}

type plaintextMarkdownAdapter struct {
	textSender interface {
		SendReplyConfirmed(context.Context, types.ReplyCommand) (irisreply.DeliveryOutcome, error)
	}
}

// SendMarkdownReplyConfirmed는 방 유형과 무관하게 기존 평문 렌더러를 적용하며 전달 정보와 결과를 보존합니다.
// 멘션 답변의 "@nickname" 줄은 Iris 멘션 검증이 원문을 요구하므로 렌더링하지 않습니다.
func (r plaintextMarkdownAdapter) SendMarkdownReplyConfirmed(
	ctx context.Context,
	command types.MarkdownReplyCommand,
) (irisreply.DeliveryOutcome, error) {
	message := plaintext.RenderPlain(command.Markdown)
	if command.Mention != nil {
		message = plaintext.RenderPlainAfterMention(command.Markdown, command.Mention.Nickname)
	}

	outcome, err := r.textSender.SendReplyConfirmed(ctx, types.ReplyCommand{
		RoomID:          command.RoomID,
		Message:         message,
		ClientRequestID: command.ClientRequestID,
		ThreadID:        command.ThreadID,
		ThreadScope:     command.ThreadScope,
		Mention:         command.Mention,
	})
	if err != nil {
		return 0, fmt.Errorf("send plaintext markdown reply: %w", err)
	}

	return outcome, nil
}

func (r retryingImageReplier) SendImageReply(ctx context.Context, command types.ImageReplyCommand) error {
	err := irisreply.RetryTransient(ctx, func(attemptCtx context.Context) error {
		if err := r.delegate.SendImageReply(attemptCtx, command); err != nil {
			return fmt.Errorf("send confirmed image reply attempt: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("send confirmed image reply with transient retry: %w", err)
	}

	return nil
}

func (r retryingImageReplier) SendImageReplies(ctx context.Context, commands []types.ImageReplyCommand) error {
	err := irisreply.RetryTransient(ctx, func(attemptCtx context.Context) error {
		if err := r.delegate.SendImageReplies(attemptCtx, commands); err != nil {
			return fmt.Errorf("send confirmed image replies attempt: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("send confirmed image replies with transient retry: %w", err)
	}

	return nil
}

func buildReplyRuntime(in *botBuildInput, irisClient *iris.APIClient) (replyRuntime, error) {
	if in == nil {
		return replyRuntime{}, errors.New("reply runtime: build input is required")
	}

	if irisClient == nil {
		return replyRuntime{}, errors.New("reply runtime: iris client is required")
	}

	textSender := irisreply.NewSender(irisClient)

	return replyRuntime{
		ReplySender: textSender,
		// 이미지 답장은 항상 Iris 전송 확인을 거친다. IRIS_BASE_URL은 config 검증이 필수로 요구한다.
		ImageReplier: retryingImageReplier{
			delegate: botimage.NewConfirmedIrisImageReplySender(irisClient, in.Logger),
		},
		// Markdown 답변은 방 유형과 무관하게 평문 렌더러를 거쳐 Iris 일반 텍스트로만 보낸다. Iris 네이티브
		// Markdown 전송 분기는 DEC-20260926-chatbotgo-rollout-flags-retirement로 삭제했다.
		MarkdownReplier: plaintextMarkdownAdapter{textSender: textSender},
	}, nil
}
