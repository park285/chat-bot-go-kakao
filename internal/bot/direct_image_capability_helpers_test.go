package bot

import (
	"github.com/park285/iris-client-go/v3/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// directImageMarkerAttachment는 Iris webhook이 직접 이미지(type 2)에 싣는 canonical media marker다.
// Iris는 직접 이미지 attachment에 url을 싣지 않으므로(webhook/payload/attachment/direct.rs) 관찰 저장과
// 이미지 질문 테스트는 이 marker를 쓴다. 결합에는 ChatID·ChatLogID가 양의 10진수여야 한다.
const directImageMarkerAttachment = `{"media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`

func withDirectImageCapabilityJSON(message *webhook.MessageJSON, messageID string) {
	generation := int64(0)
	rawSourceLogID := int64(101)
	sourceLogID := int64(202)

	message.MessageID = messageID
	message.SourceGenerationID = &generation
	message.RawSourceLogID = &rawSourceLogID
	message.SourceLogID = &sourceLogID
	message.Type = image.ImageMessageType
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
	message.Type = image.ImageMessageType
	message.Attachment = directImageMarkerAttachment

	return message
}
