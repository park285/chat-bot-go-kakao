package mentioninbox

import (
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"strings"

	"github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/irisroute"
)

type normalizedAdmission struct {
	roomID            string
	sourceMessage     string
	sourceThreadID    string
	senderUserID      string
	senderName        string
	replyThreadID     string
	typeName          string
	mentions          []bottypes.IncomingMentionTarget
	eventPayload      jsontext.Value
	sourceThreadScope int
	isMine            bool
	validMessageID    bool
	validThread       bool
	validRoute        bool
}

func normalizeAdmission(message *webhook.Message) normalizedAdmission {
	if message == nil || message.JSON == nil {
		return normalizedAdmission{}
	}

	payload := message.JSON
	input := normalizedAdmission{
		senderUserID: strings.TrimSpace(payload.UserID),
		typeName:     strings.TrimSpace(payload.Type),
		eventPayload: append(jsontext.Value(nil), payload.EventPayload...),
		validRoute:   irisroute.Classify(payload.Route) != irisroute.RoleInvalid,
	}

	if payload.IsMine != nil {
		input.isMine = *payload.IsMine
	}

	if message.Sender != nil {
		input.senderName = sanitizeDisplayName(*message.Sender)
	}

	roomID := strings.TrimSpace(payload.ChatID)
	if roomID == "" {
		roomID = strings.TrimSpace(message.Room)
	}

	input.roomID, _ = CanonicalPositiveID(roomID)
	input.sourceMessage, input.validMessageID = CanonicalPositiveID(payload.ChatLogID)
	input.replyThreadID, input.validThread = replyThreadTarget(payload.ThreadID, payload.ThreadScope, input.sourceMessage, input.validMessageID)
	input.sourceThreadScope, input.sourceThreadID = sourceThreadContext(payload.ThreadID, payload.ThreadScope)
	input.mentions = normalizedWebhookMentions(payload.Mentions)

	return input
}

func sourceThreadContext(observedThreadID *string, observedThreadScope *int) (int, string) {
	if observedThreadScope == nil || *observedThreadScope < 2 {
		return 1, ""
	}

	if observedThreadID == nil {
		return 0, ""
	}

	threadID, ok := CanonicalPositiveID(*observedThreadID)
	if !ok {
		return 0, ""
	}

	return *observedThreadScope, threadID
}

func normalizedWebhookMentions(webhookMentions []webhook.WebhookMention) []bottypes.IncomingMentionTarget {
	targets := make([]bottypes.IncomingMentionTarget, 0, len(webhookMentions))
	for _, target := range webhookMentions {
		targets = append(targets, bottypes.IncomingMentionTarget{
			UserID:   target.UserID,
			Nickname: target.Nickname,
			At:       append([]int(nil), target.At...),
			Len:      target.Len,
		})
	}

	return mentions.NormalizedTargets(targets)
}

func replyThreadTarget(
	observedThreadID *string,
	observedThreadScope *int,
	sourceMessageID string,
	validSourceMessageID bool,
) (string, bool) {
	if observedThreadScope != nil && *observedThreadScope >= 2 {
		if observedThreadID == nil {
			return "", false
		}

		return CanonicalPositiveID(*observedThreadID)
	}

	if !validSourceMessageID {
		return "", false
	}

	return sourceMessageID, true
}

func isSystemProfileEvent(typeName string, eventPayload jsontext.Value) bool {
	if strings.TrimSpace(typeName) == string(iris.EventTypeMemberNicknameUpdated) {
		return true
	}

	if len(eventPayload) == 0 {
		return false
	}

	var payload struct {
		Type string `json:"type"`
	}

	if err := jsonv2.Unmarshal(eventPayload, &payload); err != nil {
		return false
	}

	return strings.TrimSpace(payload.Type) == string(iris.EventTypeMemberNicknameUpdated)
}
