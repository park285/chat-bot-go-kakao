package testutil

import (
	jsonv2 "encoding/json/v2"
	"testing"

	"github.com/park285/iris-client-go/v5/webhook"
)

// IrisWebhookBody는 테스트 Message를 Iris가 보내는 원본 webhook 본문으로 되돌린다. Inbox는 이 본문을
// 저장하고 webhook.DecodeMessage로 복원하므로, admission을 직접 부르는 테스트가 같은 저장 형식을 쓰게 한다.
func IrisWebhookBody(tb testing.TB, message *webhook.Message) []byte {
	tb.Helper()

	if message == nil {
		tb.Fatal("IrisWebhookBody: message is nil")
	}

	request := webhook.WebhookRequest{Text: message.Msg, Room: message.Room}
	if message.Sender != nil {
		request.Sender = *message.Sender
	}

	if meta := message.JSON; meta != nil {
		request.UserID = meta.UserID
		request.Type = meta.Type
		request.Route = meta.Route
		request.MessageID = meta.MessageID
		request.ChatLogID = meta.ChatLogID
		request.RoomType = meta.RoomType
		request.RoomLinkID = meta.RoomLinkID
		request.SourceCreatedAtMS = meta.SourceCreatedAtMS
		request.RawSourceLogID = meta.RawSourceLogID
		request.SourceGenerationID = meta.SourceGenerationID
		request.SourceAccountID = meta.SourceAccountID
		request.ThreadScope = meta.ThreadScope
		request.IsMine = meta.IsMine
		request.Origin = meta.Origin
		request.Attachment = meta.Attachment
		request.Mentions = meta.Mentions
		request.EventPayload = meta.EventPayload

		if meta.SourceLogID != nil {
			request.SourceLogID = *meta.SourceLogID
		}

		if meta.ThreadID != nil {
			request.ThreadID = *meta.ThreadID
		}
	}

	body, err := jsonv2.Marshal(request)
	if err != nil {
		tb.Fatalf("IrisWebhookBody: marshal request: %v", err)
	}

	return body
}
