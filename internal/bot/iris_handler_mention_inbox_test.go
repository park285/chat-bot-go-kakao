package bot

import (
	"testing"

	"github.com/park285/iris-client-go/webhook"
)

func TestIncomingMessageFromIrisPreservesMentionInboxMetadata(t *testing.T) {
	isMine := true
	threadID := "300"
	threadScope := 2
	sender := " sender "
	message := &webhook.Message{
		Msg:    "hello",
		Room:   "1",
		Sender: &sender,
		JSON: &webhook.MessageJSON{
			ChatID:      "2",
			ChatLogID:   "200",
			UserID:      mentionInboxTestTargetUserID,
			ThreadID:    &threadID,
			ThreadScope: &threadScope,
			IsMine:      &isMine,
			Mentions: []webhook.WebhookMention{{
				UserID:   "mentioned",
				Nickname: "닉네임",
			}},
		},
	}

	incoming := incomingMessageFromIris(message)
	if !incoming.IsMine {
		t.Fatal("incoming IsMine = false, want true")
	}

	if incoming.RoomID != "2" || incoming.ChatLogID != "200" || incoming.UserID != mentionInboxTestTargetUserID {
		t.Fatalf("incoming identity = room %q message %q user %q", incoming.RoomID, incoming.ChatLogID, incoming.UserID)
	}

	if incoming.ThreadID != "300" || incoming.ThreadScope != 2 {
		t.Fatalf("incoming thread = %q/%d, want 300/2", incoming.ThreadID, incoming.ThreadScope)
	}

	if incoming.SenderName != "sender" || len(incoming.Mentions) != 1 || incoming.Mentions[0].UserID != "mentioned" {
		t.Fatalf("incoming sender/mentions = %q/%#v", incoming.SenderName, incoming.Mentions)
	}
}
