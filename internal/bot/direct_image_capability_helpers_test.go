package bot

import (
	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const directImageMarkerAttachment = `{"media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`

func withDirectImageCapabilityJSON(message *webhook.MessageJSON, messageID string) {
	generation := int64(0)
	rawSourceLogID := int64(101)
	sourceLogID := int64(202)

	message.MessageID = messageID
	message.SourceGenerationID = &generation
	message.RawSourceLogID = &rawSourceLogID
	message.SourceLogID = &sourceLogID
	message.Type = webhook.MessageTypePhoto
	message.Attachment = directImageMarkerAttachment
}

func withDirectImageCapability(message *types.IncomingMessage, messageID string) *types.IncomingMessage {
	generation := int64(0)
	rawSourceLogID := int64(101)
	sourceLogID := int64(202)

	message.MessageID = messageID
	message.SourceGenerationID = &generation
	message.RawSourceLogID = &rawSourceLogID
	message.SourceLogID = &sourceLogID
	message.Type = webhook.MessageTypePhoto
	message.Attachment = directImageMarkerAttachment

	return message
}
