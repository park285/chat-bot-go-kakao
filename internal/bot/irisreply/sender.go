package irisreply

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type Client interface {
	SendMessage(ctx context.Context, room, message string, opts ...iris.SendOption) error
	SendMessageAccepted(ctx context.Context, room, message string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
	SendImage(ctx context.Context, room string, imageData []byte, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
	SendMarkdown(ctx context.Context, room, markdown string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
	GetReplyStatus(ctx context.Context, requestID string) (*iris.ReplyStatusSnapshot, error)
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

var _ draw.ReplySender = (*Sender)(nil)

func NewSender(c Client) *Sender {
	return &Sender{
		client:       c,
		retry:        defaultRetryPolicy(),
		pollInterval: image.DefaultImageReplyPollInterval,
		pollTimeout:  image.DefaultImageReplyPollTimeout,
	}
}

func (a *Sender) SendReply(ctx context.Context, command bottypes.ReplyCommand) error {
	opts := buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)
	if command.Mention != nil {
		opts = append(opts, iris.WithMention(iris.ReplyMention{
			UserID:   command.Mention.UserID,
			Nickname: strings.TrimSpace(command.Mention.Nickname),
		}))
	}

	if err := a.sendReplyCommand(ctx, command.RoomID, command.Message, opts, "message"); err != nil {
		return fmt.Errorf("send iris reply command: %w", err)
	}

	return nil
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

func (a *Sender) SendMarkdownReply(ctx context.Context, command bottypes.MarkdownReplyCommand) error {
	opts := buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)
	if err := a.sendReplyCommand(ctx, command.RoomID, command.Markdown, opts, "markdown"); err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	return nil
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

	if replyKind == "markdown" {
		send = a.client.SendMarkdown
	}

	err := a.sendConfirmedTextReply(ctx, room, message, replyKind, opts, send)
	if err != nil {
		return fmt.Errorf("send reply command: %w", err)
	}

	return nil
}

func (a *Sender) sendConfirmedTextReply(
	ctx context.Context,
	room string,
	message string,
	replyKind string,
	opts []iris.SendOption,
	send func(context.Context, string, string, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error),
) error {
	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		accepted, err := send(attemptCtx, room, message, opts...)
		if err != nil {
			return fmt.Errorf("send iris %s attempt: %w", replyKind, err)
		}

		if err := a.confirmAcceptedDelivery(attemptCtx, accepted, replyKind); err != nil {
			return fmt.Errorf("confirm iris %s attempt: %w", replyKind, err)
		}

		return nil
	}); err != nil {
		return fmt.Errorf("send confirmed iris %s reply: %w", replyKind, err)
	}

	return nil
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

func defaultRetryPolicy() retryPolicy {
	return retryPolicy{
		maxAttempts: 7,
		baseDelay:   200 * time.Millisecond,
		maxDelay:    5 * time.Second,
		sleep:       waitRetryDelay,
	}
}

func (a *Sender) withTransientReplyRetry(ctx context.Context, send func(context.Context) error) error {
	policy := a.retry.normalized()

	var err error

	for attempt := 1; attempt <= policy.maxAttempts; attempt++ {
		err = send(ctx)
		if err == nil {
			return nil
		}

		if !errors.Is(err, iris.ErrRetryable) || attempt == policy.maxAttempts {
			return fmt.Errorf("send iris reply attempt %d: %w", attempt, err)
		}

		if !policy.sleep(ctx, policy.delayForError(attempt, err)) {
			if ctxErr := ctx.Err(); ctxErr != nil {
				return fmt.Errorf("wait iris reply retry delay: %w", ctxErr)
			}

			return fmt.Errorf("wait iris reply retry delay after attempt %d: %w", attempt, err)
		}
	}

	return fmt.Errorf("send iris reply: %w", err)
}

func (p retryPolicy) normalized() retryPolicy {
	if p.maxAttempts < 1 {
		p.maxAttempts = 1
	}

	if p.maxDelay < p.baseDelay {
		p.maxDelay = p.baseDelay
	}

	if p.sleep == nil {
		p.sleep = waitRetryDelay
	}

	return p
}

func (p retryPolicy) delayFor(attempt int) time.Duration {
	delay := p.baseDelay

	for i := 1; i < attempt; i++ {
		delay *= 2
		if delay >= p.maxDelay {
			return p.maxDelay
		}
	}

	return delay
}

func (p retryPolicy) delayForError(attempt int, err error) time.Duration {
	delay := p.delayFor(attempt)

	var httpErr *iris.HTTPError

	if errors.As(err, &httpErr) && httpErr != nil && httpErr.RetryAfter > delay {
		delay = httpErr.RetryAfter
	}

	if delay > p.maxDelay {
		return p.maxDelay
	}

	return delay
}

func waitRetryDelay(ctx context.Context, delay time.Duration) bool {
	if delay <= 0 {
		return true
	}

	// crosscutting:allow canonical transient reply backoff for this repo (retryPolicy); no shared retry package to converge on
	timer := time.NewTimer(delay)
	defer timer.Stop()

	select {
	case <-ctx.Done():
		return false
	case <-timer.C:
		return true
	}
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
