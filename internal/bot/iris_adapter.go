package bot

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"syscall"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/park285/iris-client-go/iris/webhook"
)

type irisReplyClient interface {
	SendMessage(ctx context.Context, room, message string, opts ...iris.SendOption) error
	SendImage(ctx context.Context, room string, imageData []byte, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
	SendMarkdown(ctx context.Context, room, markdown string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
}

type irisReplySender struct {
	client irisReplyClient
	retry  irisReplyRetryPolicy
}

type irisReplyRetryPolicy struct {
	maxAttempts int
	baseDelay   time.Duration
	maxDelay    time.Duration
	sleep       func(context.Context, time.Duration) bool
}

type irisMessageHandlerAdapter struct {
	service *Service
}

//nolint:revive // 생성자는 구체 sender에 추가 메서드를 노출해야 한다.
func NewIrisReplySender(c irisReplyClient) *irisReplySender {
	return &irisReplySender{client: c, retry: defaultIrisReplyRetryPolicy()}
}

func NewIrisMessageHandler(service *Service) webhook.MessageHandler {
	return &irisMessageHandlerAdapter{service: service}
}

func (a *irisReplySender) SendReply(ctx context.Context, command ReplyCommand) error {
	if a == nil || a.client == nil {
		return nil
	}

	opts := buildIrisSendOptions(command.ThreadID, command.ThreadScope)

	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		if err := a.client.SendMessage(attemptCtx, command.RoomID, command.Message, opts...); err != nil {
			return fmt.Errorf("send iris message attempt: %w", err)
		}

		return nil
	}); err != nil {
		return fmt.Errorf("send iris reply command: %w", err)
	}

	return nil
}

// SendImageReply는 Iris를 통해 이미지를 발송한다.
func (a *irisReplySender) SendImageReply(ctx context.Context, command ImageReplyCommand) error {
	if a == nil {
		return nil
	}

	client := a.client
	if client == nil {
		return nil
	}

	opts := buildIrisSendOptions(command.ThreadID, command.ThreadScope)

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

func (a *irisReplySender) SendMarkdownReply(ctx context.Context, command MarkdownReplyCommand) error {
	if a == nil || a.client == nil {
		return nil
	}

	opts := buildIrisSendOptions(command.ThreadID, command.ThreadScope)

	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		_, err := a.client.SendMarkdown(attemptCtx, command.RoomID, command.Markdown, opts...)
		if err != nil {
			return fmt.Errorf("send iris markdown attempt: %w", err)
		}

		return nil
	}); err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	return nil
}

func defaultIrisReplyRetryPolicy() irisReplyRetryPolicy {
	return irisReplyRetryPolicy{
		maxAttempts: 7,
		baseDelay:   200 * time.Millisecond,
		maxDelay:    5 * time.Second,
		sleep:       waitIrisReplyRetryDelay,
	}
}

func (a *irisReplySender) withTransientReplyRetry(ctx context.Context, send func(context.Context) error) error {
	policy := a.retry.normalized()

	var err error

	for attempt := 1; attempt <= policy.maxAttempts; attempt++ {
		err = send(ctx)
		if err == nil {
			return nil
		}

		if !isTransientIrisReplyTransportError(err) || attempt == policy.maxAttempts {
			return fmt.Errorf("send iris reply attempt %d: %w", attempt, err)
		}

		if !policy.sleep(ctx, policy.delayFor(attempt)) {
			if ctxErr := ctx.Err(); ctxErr != nil {
				return fmt.Errorf("wait iris reply retry delay: %w", ctxErr)
			}

			return fmt.Errorf("wait iris reply retry delay after attempt %d: %w", attempt, err)
		}
	}

	return fmt.Errorf("send iris reply: %w", err)
}

func (p irisReplyRetryPolicy) normalized() irisReplyRetryPolicy {
	if p.maxAttempts < 1 {
		p.maxAttempts = 1
	}

	if p.maxDelay < p.baseDelay {
		p.maxDelay = p.baseDelay
	}

	if p.sleep == nil {
		p.sleep = waitIrisReplyRetryDelay
	}

	return p
}

func (p irisReplyRetryPolicy) delayFor(attempt int) time.Duration {
	delay := p.baseDelay

	for i := 1; i < attempt; i++ {
		delay *= 2
		if delay >= p.maxDelay {
			return p.maxDelay
		}
	}

	return delay
}

func waitIrisReplyRetryDelay(ctx context.Context, delay time.Duration) bool {
	if delay <= 0 {
		return true
	}

	timer := time.NewTimer(delay)
	defer timer.Stop()

	select {
	case <-ctx.Done():
		return false
	case <-timer.C:
		return true
	}
}

func isTransientIrisReplyTransportError(err error) bool {
	return errors.Is(err, syscall.ECONNREFUSED)
}

func buildIrisSendOptions(threadID string, threadScope int) []iris.SendOption {
	var opts []iris.SendOption

	if trimmedThreadID := strings.TrimSpace(threadID); trimmedThreadID != "" {
		opts = append(opts, iris.WithThreadID(trimmedThreadID))
	}

	if threadScope > 0 {
		opts = append(opts, iris.WithThreadScope(threadScope))
	}

	return opts
}

func (a *irisMessageHandlerAdapter) HandleMessage(ctx context.Context, msg *webhook.Message) {
	if a == nil || a.service == nil || msg == nil {
		return
	}

	incoming := incomingMessageFromIris(msg)
	a.service.HandleIncoming(ctx, &incoming)
}

func incomingMessageFromIris(msg *webhook.Message) IncomingMessage {
	incoming := IncomingMessage{}

	if msg == nil {
		return incoming
	}

	incoming.Text = msg.Msg
	incoming.RoomID = msg.Room

	if msg.JSON == nil {
		return incoming
	}

	if chatID := strings.TrimSpace(msg.JSON.ChatID); chatID != "" {
		incoming.RoomID = chatID
	}

	incoming.UserID = strings.TrimSpace(msg.JSON.UserID)
	incoming.ChatLogID = strings.TrimSpace(msg.JSON.ChatLogID)
	incoming.RoomType = strings.TrimSpace(msg.JSON.RoomType)
	incoming.RoomLinkID = strings.TrimSpace(msg.JSON.RoomLinkID)

	if msg.JSON.ThreadID != nil {
		incoming.ThreadID = strings.TrimSpace(*msg.JSON.ThreadID)
	}

	if msg.JSON.ThreadScope != nil && *msg.JSON.ThreadScope > 0 {
		incoming.ThreadScope = *msg.JSON.ThreadScope
	}

	incoming.Type = strings.TrimSpace(msg.JSON.Type)
	incoming.Attachment = msg.JSON.Attachment

	if payloadText := memberIdentityEventPayloadText(msg.JSON); payloadText != "" {
		incoming.Text = payloadText
	}

	return incoming
}

func memberIdentityEventPayloadText(msg *webhook.MessageJSON) string {
	if msg == nil {
		return ""
	}

	switch strings.TrimSpace(msg.Type) {
	case memberIdentityEventNicknameChange, memberIdentityEventProfileChange:
		return strings.TrimSpace(string(msg.EventPayload))
	default:
		return ""
	}
}
