package bot

import (
	"testing"

	"github.com/park285/iris-client-go/webhook"
)

func TestWebhookOrderingPartitionSeparatesDrawFromStandardExecution(t *testing.T) {
	t.Parallel()

	partition := func(userID, text string) string {
		t.Helper()

		return WebhookOrderingPartition(&webhook.Message{
			Msg:  text,
			JSON: &webhook.MessageJSON{UserID: userID},
		})
	}

	chat := partition("user-1", testAskHello)
	draw := partition("user-1", "!그림 고양이")
	control := partition("user-1", "!기억 켜기")
	otherUserChat := partition("user-2", testAskHello)

	if chat == "" || draw == "" || control == "" {
		t.Fatal("ordering partitions must be non-empty for identified users")
	}

	if chat == draw {
		t.Fatalf("same-user standard and draw partitions overlap: standard=%q draw=%q", chat, draw)
	}

	if control != chat {
		t.Fatalf("same-user control partition = %q, want standard partition %q", control, chat)
	}

	if chat == otherUserChat {
		t.Fatalf("different users share chat partition %q", chat)
	}

	if got := partition("user-1", "!질문 다시"); got != chat {
		t.Fatalf("same-user chat partition = %q, want %q", got, chat)
	}
}

func TestWebhookOrderingPartitionFallsBackForMissingIdentity(t *testing.T) {
	t.Parallel()

	if got := WebhookOrderingPartition(&webhook.Message{Msg: testAskHello}); got != "" {
		t.Fatalf("WebhookOrderingPartition() = %q, want fallback partition", got)
	}
}
