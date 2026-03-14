package iris

import (
	"context"
	"fmt"
	"strings"
)

const (
	PathWebhook = "/webhook/iris"
	PathReply   = "/reply"
	PathHealth  = "/health"
	PathReady   = "/ready"
)

const (
	HeaderIrisToken     = "X-Iris-Token"
	HeaderIrisMessageID = "X-Iris-Message-Id"
	HeaderBotToken      = "X-Bot-Token" //nolint:gosec // HTTP header name, not a credential
)

type ReplyRequest struct {
	Type     string  `json:"type"`
	Room     string  `json:"room"`
	Data     string  `json:"data"`
	ThreadID *string `json:"threadId,omitempty"`
}

type WebhookRequest struct {
	Text     string `json:"text" validate:"required,max=16000"`
	Room     string `json:"room" validate:"required,max=256"`
	Sender   string `json:"sender" validate:"max=256"`
	UserID   string `json:"userId" validate:"required,max=256"`
	ThreadID string `json:"threadId" validate:"max=256"`
}

type Message struct {
	Msg    string       `json:"msg"`
	Room   string       `json:"room"`
	Sender *string      `json:"sender,omitempty"`
	JSON   *MessageJSON `json:"json,omitempty"`
}

type MessageJSON struct {
	UserID   string  `json:"user_id,omitempty"`
	Message  string  `json:"message,omitempty"`
	ChatID   string  `json:"chat_id,omitempty"`
	Type     string  `json:"type,omitempty"`
	ThreadID *string `json:"thread_id,omitempty"`
}

type MessageHandler interface {
	HandleMessage(ctx context.Context, msg *Message)
}

type SendOption func(*sendOptions)

type sendOptions struct {
	ThreadID *string
}

func WithThreadID(id string) SendOption {
	return func(o *sendOptions) {
		o.ThreadID = &id
	}
}

func applySendOptions(opts []SendOption) sendOptions {
	var result sendOptions
	for _, opt := range opts {
		opt(&result)
	}
	return result
}

func DedupKey(messageID string) string {
	id := strings.TrimSpace(messageID)
	if id == "" {
		return ""
	}
	return fmt.Sprintf("iris:msg:{%s}", id)
}

func ResolveToken(token string) string {
	return strings.TrimSpace(token)
}
