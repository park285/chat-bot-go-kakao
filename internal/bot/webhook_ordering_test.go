package bot

import (
	"testing"

	"github.com/park285/iris-client-go/webhook"
)

func TestWebhookOrderingPartitionKeySeparatesDrawFromStandardExecution(t *testing.T) {
	t.Parallel()

	partition := func(userID, text string) string {
		t.Helper()

		return WebhookOrderingPartitionKey(&webhook.Message{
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

	if chat != "user-1\x1fstandard" || draw != "user-1\x1fdraw" {
		t.Fatalf("partition encoding changed: standard=%q draw=%q", chat, draw)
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

func TestWebhookOrderingPartitionKeyFallsBackForMissingIdentity(t *testing.T) {
	t.Parallel()

	if got := WebhookOrderingPartitionKey(&webhook.Message{Msg: testAskHello}); got != "" {
		t.Fatalf("WebhookOrderingPartitionKey() = %q, want fallback partition", got)
	}
}
