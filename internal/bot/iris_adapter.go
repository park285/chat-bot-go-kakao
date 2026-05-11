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

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

type irisReplyClient interface {
	SendMessage(ctx context.Context, room, message string, opts ...iris.SendOption) error
	SendMessageAccepted(ctx context.Context, room, message string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
	SendImage(ctx context.Context, room string, imageData []byte, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
	SendMarkdown(ctx context.Context, room, markdown string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
	GetReplyStatus(ctx context.Context, requestID string) (*iris.ReplyStatusSnapshot, error)
}

type irisReplySender struct {
	client       irisReplyClient
	retry        irisReplyRetryPolicy
	pollInterval time.Duration
	pollTimeout  time.Duration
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
	return &irisReplySender{
		client:       c,
		retry:        defaultIrisReplyRetryPolicy(),
		pollInterval: defaultImageReplyPollInterval,
		pollTimeout:  defaultImageReplyPollTimeout,
	}
}

func NewIrisMessageHandler(service *Service) webhook.MessageHandler {
	return &irisMessageHandlerAdapter{service: service}
}

func (a *irisReplySender) SendReply(ctx context.Context, command ReplyCommand) error {
	opts := buildIrisSendOptions(command.ThreadID, command.ThreadScope)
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
	opts := buildIrisSendOptions(command.ThreadID, command.ThreadScope)
	if err := a.sendReplyCommand(ctx, command.RoomID, command.Markdown, opts, "markdown"); err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	return nil
}

func (a *irisReplySender) sendReplyCommand(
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

func (a *irisReplySender) sendConfirmedTextReply(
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

func (a *irisReplySender) confirmAcceptedDelivery(ctx context.Context, accepted *iris.ReplyAcceptedResponse, replyKind string) error {
	normalizeReplyAcceptedResponse(accepted)

	if accepted == nil {
		return nil
	}

	if !accepted.Success {
		return fmt.Errorf("send iris %s reply not accepted: delivery=%s request_id=%s", replyKind, accepted.Delivery, accepted.RequestID)
	}

	if !shouldPollReplyStatus(accepted.Delivery) {
		return nil
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		return fmt.Errorf("confirm iris %s delivery: missing request_id", replyKind)
	}

	if err := waitForIrisReplyDelivery(ctx, a.client, a.pollInterval, a.pollTimeout, requestID, replyKind); err != nil {
		return fmt.Errorf("confirm iris %s delivery: %w", replyKind, err)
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

	if msg.Sender != nil {
		incoming.SenderName = strings.TrimSpace(*msg.Sender)
	}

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
	incoming.Mentions = incomingMentionTargetsFromWebhookMentions(msg.JSON.Mentions)
	if len(incoming.Mentions) == 0 {
		incoming.Mentions = incomingMentionTargetsFromAttachment(msg.JSON.Attachment)
	}

	if payloadType := eventPayloadType(msg.JSON.EventPayload); incoming.Type == "" && payloadType != "" {
		incoming.Type = payloadType
	}

	if payloadText := semanticEventPayloadText(msg.JSON); payloadText != "" {
		incoming.Text = payloadText
	}

	return incoming
}

func incomingMentionTargetsFromWebhookMentions(mentions []webhook.WebhookMention) []IncomingMentionTarget {
	if len(mentions) == 0 {
		return nil
	}

	targets := make([]IncomingMentionTarget, 0, len(mentions))
	for _, mention := range mentions {
		userID := strings.TrimSpace(mention.UserID)
		if userID == "" {
			continue
		}

		targets = append(targets, IncomingMentionTarget{
			UserID:   userID,
			Nickname: strings.TrimSpace(mention.Nickname),
			At:       append([]int(nil), mention.At...),
			Len:      mention.Len,
		})
	}

	return targets
}

func semanticEventPayloadText(msg *webhook.MessageJSON) string {
	if msg == nil {
		return ""
	}

	switch strings.TrimSpace(msg.Type) {
	case memberNicknameUpdatedEventType, memberIdentityEventProfileChange:
		return strings.TrimSpace(string(msg.EventPayload))
	default:
		if eventPayloadType(msg.EventPayload) == memberNicknameUpdatedEventType {
			return strings.TrimSpace(string(msg.EventPayload))
		}

		return ""
	}
}

func eventPayloadType(raw []byte) string {
	rawText := strings.TrimSpace(string(raw))
	if rawText == "" {
		return ""
	}

	var payload struct {
		Type string `json:"type"`
	}
	if err := jsonx.Unmarshal([]byte(rawText), &payload); err != nil {
		return ""
	}

	return strings.TrimSpace(payload.Type)
}
