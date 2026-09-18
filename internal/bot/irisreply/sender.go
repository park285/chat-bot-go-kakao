package irisreply

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"
	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/codes"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type Client interface {
	iris.Sender
}

type Sender struct {
	client       Client
	retry        retryPolicy
	pollInterval time.Duration
	pollTimeout  time.Duration
}

type retryPolicy struct {
	maxAttempts int
	baseDelay   time.Duration
	maxDelay    time.Duration
	sleep       func(context.Context, time.Duration) bool
}

const (
	replyKindMessage  = "message"
	replyKindMarkdown = "markdown"
)

// 이 간격은 text·markdown reply의 전달 확인에만 쓰인다. 실측상 그 확인은 0.5~0.9초에 끝나므로
// (chat_bot_answer_delivery_phase_duration_seconds phase=iris_confirmation) 이미지용 300ms 간격은
// 확인 시점을 최대 그만큼 늦춘다. 전달이 훨씬 오래 걸리는 이미지 확인은 별도 타입인
// image.ConfirmedIrisImageReplySender가 폴링 부하를 아끼려고 300ms를 유지한다.
const defaultTextReplyPollInterval = 100 * time.Millisecond

var (
	_ bottypes.ReplySender             = (*Sender)(nil)
	_ bottypes.OrderedImageReplySender = (*Sender)(nil)
)

func NewSender(c Client) *Sender {
	return &Sender{
		client:       c,
		retry:        defaultRetryPolicy(),
		pollInterval: defaultTextReplyPollInterval,
		pollTimeout:  image.DefaultImageReplyPollTimeout,
	}
}

// SendReplyConfirmed는 text reply의 확인된 delivery outcome을 반환한다.
func (a *Sender) SendReplyConfirmed(ctx context.Context, command bottypes.ReplyCommand) (DeliveryOutcome, error) {
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.send")
	defer span.End()

	outcome, err := a.sendReplyCommandConfirmed(
		ctx,
		command.RoomID,
		command.Message,
		buildReplyCommandSendOptions(command),
		replyKindMessage,
	)
	if err != nil {
		span.SetStatus(codes.Error, "reply send failed")

		return DeliveryUnknown, fmt.Errorf("send confirmed iris reply command: %w", err)
	}

	span.SetAttributes(attribute.String("iris.reply.outcome", outcome.String()))

	return outcome, nil
}

func (a *Sender) SendImageReply(ctx context.Context, command bottypes.ImageReplyCommand) error {
	if a == nil {
		return nil
	}

	client := a.client
	if client == nil {
		return nil
	}

	opts := buildImageSendOptions(command)

	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		_, err := client.SendImage(attemptCtx, command.RoomID, command.ImageData, opts...)
		if err != nil {
			return fmt.Errorf("send iris image attempt: %w", err)
		}

		return nil
	}); err != nil {
		return fmt.Errorf("send iris image reply: %w", err)
	}

	return nil
}

func (a *Sender) SendImageReplies(ctx context.Context, commands []bottypes.ImageReplyCommand) error {
	if a == nil || len(commands) == 0 {
		return nil
	}

	if len(commands) == 1 {
		if err := a.SendImageReply(ctx, commands[0]); err != nil {
			return fmt.Errorf("send single iris image reply: %w", err)
		}

		return nil
	}

	client := a.client
	if client == nil {
		return nil
	}

	first := commands[0]
	images := make([][]byte, len(commands))

	for i, command := range commands {
		images[i] = command.ImageData
	}

	// SendMultipleImages는 per-image content type override를 거부하므로 MIMEType 없이 배치 옵션만 싣는다.
	opts := buildSendOptions(first.ThreadID, first.ThreadScope, draw.BatchClientRequestID(commands))

	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		if _, err := client.SendMultipleImages(attemptCtx, first.RoomID, images, opts...); err != nil {
			return fmt.Errorf("send iris multiple images attempt: %w", err)
		}

		return nil
	}); err != nil {
		return fmt.Errorf("send iris multiple images reply: %w", err)
	}

	return nil
}

// SendMarkdownReplyConfirmed는 markdown reply의 확인된 delivery outcome을 반환한다.
//
//nolint:wsl_v5 // span status and bounded outcome stay adjacent to their matching terminal branch.
func (a *Sender) SendMarkdownReplyConfirmed(
	ctx context.Context,
	command bottypes.MarkdownReplyCommand,
) (DeliveryOutcome, error) {
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.send")
	defer span.End()

	outcome, err := a.sendReplyCommandConfirmed(
		ctx,
		command.RoomID,
		command.Markdown,
		buildMarkdownReplyCommandSendOptions(command),
		replyKindMarkdown,
	)
	if err != nil {
		span.SetStatus(codes.Error, "reply send failed")
		return DeliveryUnknown, fmt.Errorf("send confirmed iris markdown reply: %w", err)
	}
	span.SetAttributes(attribute.String("iris.reply.outcome", outcome.String()))

	return outcome, nil
}

func buildReplyCommandSendOptions(command bottypes.ReplyCommand) image.ReplySendOptions {
	return image.NewReplySendOptions(command.ClientRequestID, appendMentionSendOption(
		buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID),
		command.Mention,
	))
}

func buildMarkdownReplyCommandSendOptions(command bottypes.MarkdownReplyCommand) image.ReplySendOptions {
	return image.NewReplySendOptions(command.ClientRequestID, appendMentionSendOption(
		buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID),
		command.Mention,
	))
}

func appendMentionSendOption(opts []iris.SendOption, mention *bottypes.MentionTarget) []iris.SendOption {
	if mention != nil {
		opts = append(opts, iris.WithMention(iris.ReplyMention{
			UserID:   mention.UserID,
			Nickname: strings.TrimSpace(mention.Nickname),
		}))
	}

	return opts
}

func (a *Sender) sendReplyCommandConfirmed(
	ctx context.Context,
	room string,
	message string,
	opts image.ReplySendOptions,
	replyKind string,
) (DeliveryOutcome, error) {
	if a == nil || a.client == nil {
		return DeliveryUnknown, nil
	}

	send := a.client.SendMessageAccepted

	if replyKind == replyKindMarkdown {
		send = a.client.SendMarkdown
	}

	outcome, err := a.sendConfirmedTextReplyWithOutcome(ctx, room, message, replyKind, opts, send)
	if err != nil {
		return DeliveryUnknown, fmt.Errorf("send reply command with outcome: %w", err)
	}

	return outcome, nil
}

func (a *Sender) sendConfirmedTextReplyWithOutcome(
	ctx context.Context,
	room string,
	message string,
	replyKind string,
	opts image.ReplySendOptions,
	send func(context.Context, string, string, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error),
) (DeliveryOutcome, error) {
	outcome := DeliveryUnknown

	// 이 재시도 클로저는 send와 confirm(confirmAcceptedDelivery)을 함께 감싼다. confirm의 retryable 실패도
	// send를 재실행시켜 재발송이 되지만, opts에 실린 결정적 ClientRequestID로 Iris admission dedup이 중복 발송을 흡수하는 데 의존한다.
	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		accepted, err := image.ObserveIrisReplyAdmission(attemptCtx, func(admissionCtx context.Context) (*iris.ReplyAcceptedResponse, error) {
			return image.SendWithClientRequestIDReissue(
				admissionCtx,
				opts,
				func(sendCtx context.Context, sendOpts []iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
					return send(sendCtx, room, message, sendOpts...)
				},
			)
		})
		if err != nil {
			// 409만으로 기존 payload, 상태, handoff 완료 여부를 증명할 수 없다. Iris가
			// clientRequestId terminal code를 명시한 경우에만 비성공 conflict로 반환한다.
			if image.IsUnrecoverableClientRequestIDConflict(err) {
				outcome = DeliveryConflict
				return nil
			}

			return fmt.Errorf("send iris %s attempt: %w", replyKind, err)
		}

		if accepted == nil {
			return fmt.Errorf("confirm iris %s attempt: missing accepted response", replyKind)
		}

		outcome = mergeDeliveryOutcome(outcome, deliveryOutcomeFromAccepted(accepted))

		if err := a.confirmAcceptedDelivery(attemptCtx, accepted, replyKind); err != nil {
			return fmt.Errorf("confirm iris %s attempt: %w", replyKind, err)
		}

		return nil
	}); err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris %s reply with outcome: %w", replyKind, err)
	}

	return outcome, nil
}

func deliveryOutcomeFromAccepted(accepted *iris.ReplyAcceptedResponse) DeliveryOutcome {
	if accepted != nil && accepted.Duplicate != nil && *accepted.Duplicate {
		return DeliveryDuplicate
	}

	return DeliveryFresh
}

func mergeDeliveryOutcome(current, next DeliveryOutcome) DeliveryOutcome {
	if current == DeliveryFresh || next == DeliveryFresh {
		return DeliveryFresh
	}

	if next != DeliveryUnknown {
		return next
	}

	return current
}

//nolint:wsl_v5 // each terminal admission branch records its matching confirmation immediately.
func (a *Sender) confirmAcceptedDelivery(ctx context.Context, accepted *iris.ReplyAcceptedResponse, replyKind string) error {
	image.NormalizeReplyAcceptedResponse(accepted)

	if accepted == nil {
		image.ObserveImmediateIrisReplyConfirmation(ctx, image.ImmediateReplyConfirmationNotRequired, false)
		return nil
	}

	if !accepted.Success {
		image.ObserveImmediateIrisReplyConfirmation(ctx, image.ImmediateReplyConfirmationFailed, true)
		return fmt.Errorf("send iris %s reply not accepted: delivery=%s request_id=%s", replyKind, accepted.Delivery, accepted.RequestID)
	}

	if !image.ShouldPollReplyStatus(accepted.Delivery) {
		image.ObserveImmediateIrisReplyConfirmation(ctx, image.ImmediateReplyConfirmationDelivered, false)
		return nil
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		image.ObserveImmediateIrisReplyConfirmation(ctx, image.ImmediateReplyConfirmationInvalid, true)
		return fmt.Errorf("confirm iris %s delivery: missing request_id", replyKind)
	}

	if err := image.WaitForIrisReplyDelivery(ctx, a.client, a.pollInterval, a.pollTimeout, requestID, replyKind); err != nil {
		return confirmDeliveryError(replyKind, err)
	}

	return nil
}

// 영구 실패는 재시도 판정과 로그가 Iris 오류를 그대로 보도록 confirm 문맥 없이 반환한다.
func confirmDeliveryError(replyKind string, err error) error {
	if errors.Is(err, iris.ErrPermanent) {
		return err
	}

	return fmt.Errorf("confirm iris %s delivery: %w", replyKind, err)
}
