package bot

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"log/slog"
	"strings"
	"unicode"
	"unicode/utf8"

	"github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/irisroute"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type irisMessageHandlerAdapter struct {
	service *Service
}

type irisWebhookRouteMetrics interface {
	ObserveIrisWebhookRouteRejected()
}

func NewIrisMessageHandler(service *Service) webhook.MessageHandler {
	return &irisMessageHandlerAdapter{service: service}
}

func (a *irisMessageHandlerAdapter) HandleMessage(ctx context.Context, msg *webhook.Message) {
	if a == nil || a.service == nil || msg == nil {
		return
	}

	incoming := incomingMessageFromIris(msg)

	if timing, ok := webhookinbox.ProcessingTimingFromContext(ctx); ok {
		incoming.InboxAdmittedAt = timing.AdmittedAt
		incoming.ProcessingStartedAt = timing.StartedAt
	}

	incoming.CanonicalMessageID = canonicalMessageIDFromIrisContext(ctx)
	if incoming.CanonicalMessageID == "" {
		a.observeMissingIdentity(incoming.RoomID, incoming.Route)
		webhookinbox.ReportProcessingPermanentFailure(ctx)

		return
	}

	role := irisroute.Classify(incoming.Route)
	if role == irisroute.RoleInvalid {
		a.observeRejectedRoute(incoming.Route)

		return
	}

	if delivery := a.service.mentionInboxDelivery; delivery != nil {
		if !delivery.HandleReturn(ctx, &incoming, messageContextFromIncoming(&incoming)) {
			return
		}
	}

	if role == irisroute.RoleObserver {
		// Mention Inbox 처리를 마친 observer는 direct type-2 이미지의 thread anchor만 관찰 저장한다.
		// 이 분기에서 일반 command, LLM, draw, reply pipeline을 열지 않는다.
		observation := observeIncomingAttachedImage(ctx, a.service, &incoming, messageContextFromIncoming(&incoming))
		reportObserverImageObservation(ctx, observation.StoreErr)

		return
	}

	a.service.HandleIncoming(ctx, &incoming)
}

func (a *irisMessageHandlerAdapter) observeMissingIdentity(roomID, route string) {
	core := a.service.serviceCoreDeps
	if core == nil || core.logger == nil {
		return
	}

	core.logger.Warn(
		"iris_message_identity_missing",
		slog.String("room", roomID),
		slog.Bool("route_present", route != ""),
	)
}

func (a *irisMessageHandlerAdapter) observeRejectedRoute(route string) {
	core := a.service.serviceCoreDeps
	if core == nil {
		return
	}

	if core.logger != nil {
		core.logger.Warn(
			"iris_webhook_route_rejected",
			slog.String("reason", "unknown_route"),
			slog.Bool("route_present", route != ""),
		)
	}

	if metrics, ok := core.metrics.(irisWebhookRouteMetrics); ok {
		metrics.ObserveIrisWebhookRouteRejected()
	}
}

func canonicalMessageIDFromIrisContext(ctx context.Context) string {
	return webhookinbox.CanonicalMessageID(ctx)
}

func incomingMessageFromIris(msg *webhook.Message) types.IncomingMessage {
	incoming := types.IncomingMessage{}

	if msg == nil {
		return incoming
	}

	incoming.Text = msg.Msg
	if partition, ok := ResolveWebhookExecutionPartition(msg); ok {
		incoming.ExecutionPartition = partition
	}

	if msg.JSON != nil {
		incoming.Route = strings.TrimSpace(msg.JSON.Route)
	}

	incoming.RoomID = msg.Room

	if msg.Sender != nil {
		incoming.SenderName = trimWebhookDisplayText(*msg.Sender)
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
	incoming.MessageID = strings.TrimSpace(msg.JSON.MessageID)
	incoming.SourceCreatedAtMS = msg.JSON.SourceCreatedAtMS
	incoming.SourceGenerationID = cloneInt64Pointer(msg.JSON.SourceGenerationID)
	incoming.RawSourceLogID = cloneInt64Pointer(msg.JSON.RawSourceLogID)
	incoming.SourceLogID = cloneInt64Pointer(msg.JSON.SourceLogID)
	incoming.Mentions = incomingMentionTargetsFromWebhookMentions(msg.JSON.Mentions)

	if msg.JSON.IsMine != nil {
		incoming.IsMine = *msg.JSON.IsMine
	}

	if payloadType := eventPayloadType(msg.JSON.EventPayload); incoming.Type == "" && payloadType != "" {
		incoming.Type = payloadType
	}

	if payloadText := semanticEventPayloadText(msg.JSON); payloadText != "" {
		incoming.Text = payloadText
	}

	return incoming
}

func cloneInt64Pointer(value *int64) *int64 {
	if value == nil {
		return nil
	}

	cloned := *value

	return &cloned
}

func incomingMentionTargetsFromWebhookMentions(webhookMentions []webhook.WebhookMention) []types.IncomingMentionTarget {
	if len(webhookMentions) == 0 {
		return nil
	}

	targets := make([]types.IncomingMentionTarget, 0, len(webhookMentions))
	for _, mention := range webhookMentions {
		userID := strings.TrimSpace(mention.UserID)
		if userID == "" {
			continue
		}

		targets = append(targets, types.IncomingMentionTarget{
			UserID:   userID,
			Nickname: trimWebhookDisplayText(mention.Nickname),
			At:       append([]int(nil), mention.At...),
			Len:      mention.Len,
		})
	}

	return targets
}

func trimWebhookDisplayText(value string) string {
	if value == "" {
		return ""
	}

	first, _ := utf8.DecodeRuneInString(value)
	last, _ := utf8.DecodeLastRuneInString(value)

	if unicode.IsSpace(first) || unicode.IsSpace(last) {
		return strings.TrimSpace(value)
	}

	return value
}

func semanticEventPayloadText(msg *webhook.MessageJSON) string {
	if msg == nil {
		return ""
	}

	switch strings.TrimSpace(msg.Type) {
	case iris.EventTypeMemberNicknameUpdated:
		return strings.TrimSpace(string(msg.EventPayload))
	default:
		if eventPayloadType(msg.EventPayload) == iris.EventTypeMemberNicknameUpdated {
			return strings.TrimSpace(string(msg.EventPayload))
		}

		return ""
	}
}

func eventPayloadType(raw []byte) string {
	raw = bytes.TrimSpace(raw)
	if len(raw) == 0 {
		return ""
	}

	var payload struct {
		Type string `json:"type"`
	}

	if err := jsonv2.Unmarshal(raw, &payload); err != nil {
		return ""
	}

	return strings.TrimSpace(payload.Type)
}
