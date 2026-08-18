package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"
)

func benchIrisMessage() *webhook.Message {
	sender := "테스트유저"
	threadID := "thread-1"
	threadScope := 2

	return &webhook.Message{
		Msg:    "오늘 회의록 정리해서 공유드립니다. 확인 부탁드려요.",
		Room:   "room-name",
		Sender: &sender,
		JSON: &webhook.MessageJSON{
			UserID:      "123456789",
			ChatID:      "987654321",
			Type:        "1",
			ChatLogID:   "10101010",
			RoomType:    "OM",
			RoomLinkID:  "55555",
			ThreadID:    &threadID,
			ThreadScope: &threadScope,
			Mentions: []webhook.WebhookMention{
				{UserID: "111", Nickname: "유저A", At: []int{3}, Len: 3},
				{UserID: "222", Nickname: "유저B", At: []int{10}, Len: 3},
			},
		},
	}
}

func TestIncomingMessageFromIrisAllocationBudget(t *testing.T) {
	msg := benchIrisMessage()

	allocs := testing.AllocsPerRun(100, func() {
		incoming := incomingMessageFromIris(msg)
		if incoming.UserID != "123456789" {
			t.Fatalf("incomingMessageFromIris UserID = %q, want 123456789", incoming.UserID)
		}
	})
	if allocs > 3 {
		t.Errorf("incomingMessageFromIris allocs/op = %.1f, want <= 3", allocs)
	}
}

func BenchmarkIncomingMessageFromIris(b *testing.B) {
	msg := benchIrisMessage()

	b.ReportAllocs()

	for b.Loop() {
		incoming := incomingMessageFromIris(msg)
		if incoming.UserID != "123456789" || len(incoming.Mentions) != 2 {
			b.Fatalf("incomingMessageFromIris = %+v, want converted message", incoming)
		}
	}
}
