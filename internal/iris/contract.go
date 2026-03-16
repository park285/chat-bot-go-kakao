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
	Type        string  `json:"type"`
	Room        string  `json:"room"`
	Data        string  `json:"data"`
	ThreadID    *string `json:"threadId,omitempty"`
	ThreadScope *int    `json:"threadScope,omitempty"`
}

type WebhookRequest struct {
	Text        string `json:"text" validate:"required,max=16000"`
	Room        string `json:"room" validate:"required,max=256"`
	Sender      string `json:"sender" validate:"max=256"`
	UserID      string `json:"userId" validate:"required,max=256"`
	Route       string `json:"route,omitempty" validate:"max=256"`
	MessageID   string `json:"messageId,omitempty" validate:"max=256"`
	ChatLogID   string `json:"chatLogId,omitempty" validate:"max=256"`
	RoomType    string `json:"roomType,omitempty" validate:"max=256"`
	RoomLinkID  string `json:"roomLinkId,omitempty" validate:"max=256"`
	SourceLogID int64  `json:"sourceLogId,omitempty"`
	ThreadID    string `json:"threadId" validate:"max=256"`
	ThreadScope *int   `json:"threadScope,omitempty"`
}

type Message struct {
	Msg    string       `json:"msg"`
	Room   string       `json:"room"`
	Sender *string      `json:"sender,omitempty"`
	JSON   *MessageJSON `json:"json,omitempty"`
}

type MessageJSON struct {
	UserID      string  `json:"user_id,omitempty"`
	Message     string  `json:"message,omitempty"`
	ChatID      string  `json:"chat_id,omitempty"`
	Type        string  `json:"type,omitempty"`
	Route       string  `json:"route,omitempty"`
	MessageID   string  `json:"message_id,omitempty"`
	ChatLogID   string  `json:"chat_log_id,omitempty"`
	RoomType    string  `json:"room_type,omitempty"`
	RoomLinkID  string  `json:"room_link_id,omitempty"`
	SourceLogID *int64  `json:"source_log_id,omitempty"`
	ThreadID    *string `json:"thread_id,omitempty"`
	ThreadScope *int    `json:"thread_scope,omitempty"`
}

type MessageHandler interface {
	HandleMessage(ctx context.Context, msg *Message)
}

type SendOption func(*sendOptions)

type sendOptions struct {
	ThreadID    *string
	ThreadScope *int
}

func WithThreadID(id string) SendOption {
	return func(o *sendOptions) {
		o.ThreadID = &id
	}
}

func WithThreadScope(scope int) SendOption {
	return func(o *sendOptions) {
		o.ThreadScope = &scope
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
