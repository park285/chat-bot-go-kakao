package bot

import (
	"context"
	"fmt"
	"strings"

	"github.com/park285/iris-client-go/client"
	"github.com/park285/iris-client-go/webhook"
)

type irisReplyClient interface {
	SendMessage(ctx context.Context, room, message string, opts ...client.SendOption) error
}

type irisReplySender struct {
	client irisReplyClient
}

type irisMessageHandlerAdapter struct {
	service *Service
}

func NewIrisReplySender(c irisReplyClient) replier {
	return &irisReplySender{client: c}
}

func NewIrisMessageHandler(service *Service) webhook.MessageHandler {
	return &irisMessageHandlerAdapter{service: service}
}

func (a *irisReplySender) SendReply(ctx context.Context, command ReplyCommand) error {
	if a == nil || a.client == nil {
		return nil
	}

	var opts []client.SendOption

	if threadID := strings.TrimSpace(command.ThreadID); threadID != "" {
		opts = append(opts, client.WithThreadID(threadID))
	}

	if command.ThreadScope > 0 {
		opts = append(opts, client.WithThreadScope(command.ThreadScope))
	}

	if err := a.client.SendMessage(ctx, command.RoomID, command.Message, opts...); err != nil {
		return fmt.Errorf("send iris reply command: %w", err)
	}

	return nil
}

func (a *irisMessageHandlerAdapter) HandleMessage(ctx context.Context, msg *webhook.Message) {
	if a == nil || a.service == nil || msg == nil {
		return
	}

	if msg.JSON != nil && msg.JSON.Type != "" && msg.JSON.Type != "1" {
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

	return incoming
}
