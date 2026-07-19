package irisreply

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"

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

var (
	_ draw.ReplySender             = (*Sender)(nil)
	_ draw.OrderedImageReplySender = (*Sender)(nil)
)

func NewSender(c Client) *Sender {
	return &Sender{
		client:       c,
		retry:        defaultRetryPolicy(),
		pollInterval: image.DefaultImageReplyPollInterval,
		pollTimeout:  image.DefaultImageReplyPollTimeout,
	}
}

func (a *Sender) SendReply(ctx context.Context, command bottypes.ReplyCommand) error {
	opts := buildReplyCommandSendOptions(command)
	if err := a.sendReplyCommand(ctx, command.RoomID, command.Message, opts, replyKindMessage); err != nil {
		return fmt.Errorf("send iris reply command: %w", err)
	}

	return nil
}

// SendReplyConfirmed는 text reply의 확인된 delivery outcome을 반환한다.
func (a *Sender) SendReplyConfirmed(ctx context.Context, command bottypes.ReplyCommand) (DeliveryOutcome, error) {
	outcome, err := a.sendReplyCommandConfirmed(
		ctx,
		command.RoomID,
		command.Message,
		buildReplyCommandSendOptions(command),
		replyKindMessage,
	)
	if err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris reply command: %w", err)
	}

	return outcome, nil
}

func (a *Sender) SendImageReply(ctx context.Context, command draw.ImageReplyCommand) error {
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

func (a *Sender) SendImageReplies(ctx context.Context, commands []draw.ImageReplyCommand) error {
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

func (a *Sender) SendMarkdownReply(ctx context.Context, command bottypes.MarkdownReplyCommand) error {
	opts := buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)
	if err := a.sendReplyCommand(ctx, command.RoomID, command.Markdown, opts, replyKindMarkdown); err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	return nil
}

// SendMarkdownReplyConfirmed는 markdown reply의 확인된 delivery outcome을 반환한다.
func (a *Sender) SendMarkdownReplyConfirmed(
	ctx context.Context,
	command bottypes.MarkdownReplyCommand,
) (DeliveryOutcome, error) {
	outcome, err := a.sendReplyCommandConfirmed(
		ctx,
		command.RoomID,
		command.Markdown,
		buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID),
		replyKindMarkdown,
	)
	if err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris markdown reply: %w", err)
	}

	return outcome, nil
}

func buildReplyCommandSendOptions(command bottypes.ReplyCommand) []iris.SendOption {
	opts := buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)
	if command.Mention != nil {
		opts = append(opts, iris.WithMention(iris.ReplyMention{
			UserID:   command.Mention.UserID,
			Nickname: strings.TrimSpace(command.Mention.Nickname),
		}))
	}

	return opts
}

func (a *Sender) sendReplyCommand(
	ctx context.Context,
	room string,
	message string,
	opts []iris.SendOption,
	replyKind string,
) error {
	if a == nil || a.client == nil {
		return nil
	}

	send := a.client.SendMessageAccepted

	if replyKind == replyKindMarkdown {
		send = a.client.SendMarkdown
	}

	err := a.sendConfirmedTextReply(ctx, room, message, replyKind, opts, send)
	if err != nil {
		return fmt.Errorf("send reply command: %w", err)
	}

	return nil
}

func (a *Sender) sendReplyCommandConfirmed(
	ctx context.Context,
	room string,
	message string,
	opts []iris.SendOption,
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

func (a *Sender) sendConfirmedTextReply(
	ctx context.Context,
	room string,
	message string,
	replyKind string,
	opts []iris.SendOption,
	send func(context.Context, string, string, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error),
) error {
	_, err := a.sendConfirmedTextReplyResult(ctx, room, message, replyKind, opts, send, false)
	if err != nil {
		return fmt.Errorf("send confirmed iris %s reply: %w", replyKind, err)
	}

	return nil
}

func (a *Sender) sendConfirmedTextReplyWithOutcome(
	ctx context.Context,
	room string,
	message string,
	replyKind string,
	opts []iris.SendOption,
	send func(context.Context, string, string, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error),
) (DeliveryOutcome, error) {
	outcome, err := a.sendConfirmedTextReplyResult(ctx, room, message, replyKind, opts, send, true)
	if err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris %s reply with outcome: %w", replyKind, err)
	}

	return outcome, nil
}

func (a *Sender) sendConfirmedTextReplyResult(
	ctx context.Context,
	room string,
	message string,
	replyKind string,
	opts []iris.SendOption,
	send func(context.Context, string, string, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error),
	reportOutcome bool,
) (DeliveryOutcome, error) {
	outcome := DeliveryUnknown

	// 이 재시도 클로저는 send와 confirm(confirmAcceptedDelivery)을 함께 감싼다. confirm의 retryable 실패도
	// send를 재실행시켜 재발송이 되지만, opts에 실린 결정적 ClientRequestID로 Iris admission dedup이 중복 발송을 흡수하는 데 의존한다.
	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		accepted, err := send(attemptCtx, room, message, opts...)
		if err != nil {
			// 409만으로 기존 payload, 상태, handoff 완료 여부를 증명할 수 없다.
			// outcome API에서는 retry하지 않고 명시적인 비성공 conflict로 반환한다.
			if reportOutcome && isAlreadyAdmittedConflict(err) {
				outcome = DeliveryConflict
				return nil
			}

			return fmt.Errorf("send iris %s attempt: %w", replyKind, err)
		}

		if reportOutcome && accepted == nil {
			return fmt.Errorf("confirm iris %s attempt: missing accepted response", replyKind)
		}

		if reportOutcome {
			outcome = mergeDeliveryOutcome(outcome, deliveryOutcomeFromAccepted(accepted))
		}

		if err := a.confirmAcceptedDelivery(attemptCtx, accepted, replyKind); err != nil {
			return fmt.Errorf("confirm iris %s attempt: %w", replyKind, err)
		}

		return nil
	}); err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed reply result: %w", err)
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

func isAlreadyAdmittedConflict(err error) bool {
	var httpErr *iris.HTTPError

	return errors.As(err, &httpErr) && httpErr != nil && httpErr.StatusCode == http.StatusConflict
}

func (a *Sender) confirmAcceptedDelivery(ctx context.Context, accepted *iris.ReplyAcceptedResponse, replyKind string) error {
	image.NormalizeReplyAcceptedResponse(accepted)

	if accepted == nil {
		return nil
	}

	if !accepted.Success {
		return fmt.Errorf("send iris %s reply not accepted: delivery=%s request_id=%s", replyKind, accepted.Delivery, accepted.RequestID)
	}

	if !image.ShouldPollReplyStatus(accepted.Delivery) {
		return nil
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		return fmt.Errorf("confirm iris %s delivery: missing request_id", replyKind)
	}

	if err := image.WaitForIrisReplyDelivery(ctx, a.client, a.pollInterval, a.pollTimeout, requestID, replyKind); err != nil {
		if errors.Is(err, iris.ErrPermanent) {
			return err //nolint:wrapcheck // 영구 실패는 재시도 중단을 위해 의도적으로 unwrap 전달
		}

		return fmt.Errorf("confirm iris %s delivery: %w", replyKind, err)
	}

	return nil
}

func buildSendOptions(threadID string, threadScope int, clientRequestID string) []iris.SendOption {
	var opts []iris.SendOption

	if trimmedClientRequestID := strings.TrimSpace(clientRequestID); trimmedClientRequestID != "" {
		opts = append(opts, iris.WithClientRequestID(trimmedClientRequestID))
	}

	if trimmedThreadID := strings.TrimSpace(threadID); trimmedThreadID != "" {
		opts = append(opts, iris.WithThreadID(trimmedThreadID))
	}

	if threadScope > 0 {
		opts = append(opts, iris.WithThreadScope(threadScope))
	}

	return opts
}

func buildImageSendOptions(command draw.ImageReplyCommand) []iris.SendOption {
	opts := buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)
	if mimeType := strings.TrimSpace(command.MIMEType); mimeType != "" {
		opts = append(opts, iris.WithImageContentType(mimeType))
	}

	return opts
}
