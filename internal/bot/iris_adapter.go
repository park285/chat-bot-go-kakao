package bot

import (
	"context"
	"fmt"
	"strings"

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
}

type irisMessageHandlerAdapter struct {
	service *Service
}

//nolint:revive // 생성자는 구체 sender에 추가 메서드를 노출해야 한다.
func NewIrisReplySender(c irisReplyClient) *irisReplySender {
	return &irisReplySender{client: c}
}

func NewIrisMessageHandler(service *Service) webhook.MessageHandler {
	return &irisMessageHandlerAdapter{service: service}
}

func (a *irisReplySender) SendReply(ctx context.Context, command ReplyCommand) error {
	if a == nil || a.client == nil {
		return nil
	}

	if err := a.client.SendMessage(ctx, command.RoomID, command.Message, buildIrisSendOptions(command.ThreadID, command.ThreadScope)...); err != nil {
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
	if _, err := client.SendImage(ctx, command.RoomID, command.ImageData, opts...); err != nil {
		return fmt.Errorf("send iris image reply: %w", err)
	}

	return nil
}

func (a *irisReplySender) SendMarkdownReply(ctx context.Context, command MarkdownReplyCommand) error {
	if a == nil || a.client == nil {
		return nil
	}

	opts := buildIrisSendOptions(command.ThreadID, command.ThreadScope)
	if _, err := a.client.SendMarkdown(ctx, command.RoomID, command.Markdown, opts...); err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	return nil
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
