package webhookinbox

import (
	"fmt"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/webhook"
)

func TestRepositoryClaimAllowsDifferentOrderingPartitionsInParallel(t *testing.T) {
	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(func(message *webhook.Message) string {
		if message == nil || message.JSON == nil {
			return ""
		}

		return message.JSON.UserID
	}))

	for index, userID := range []string{"user-a", "user-b"} {
		id := fmt.Sprintf("partition-%d", index)
		message := &webhook.Message{
			Msg:  id,
			Room: testInboxRoom,
			JSON: &webhook.MessageJSON{MessageID: id, UserID: userID},
		}

		if err := repo.Admit(t.Context(), message); err != nil {
			t.Fatalf("Admit(%s) error = %v", id, err)
		}
	}

	var storedPartition string

	if err := db.QueryRowContext(t.Context(), `
		SELECT ordering_partition
		FROM webhook_inbox
		WHERE message_id = 'message:partition-0'
	`).Scan(&storedPartition); err != nil {
		t.Fatalf("read stored ordering partition: %v", err)
	}

	if !strings.HasPrefix(storedPartition, "sha256:") || strings.Contains(storedPartition, "user-a") {
		t.Fatalf("ordering_partition = %q, want bounded digest without raw user identity", storedPartition)
	}

	items, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items) != 2 {
		t.Fatalf("Claim() items = %d, want both ordering partitions", len(items))
	}
}

func TestRepositoryClaimLegacyPartitionBlocksNewPartitions(t *testing.T) {
	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(func(message *webhook.Message) string {
		if message == nil || message.JSON == nil {
			return ""
		}

		return message.JSON.UserID
	}))

	legacyMessage := &webhook.Message{
		Msg:  "legacy",
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{MessageID: "legacy", UserID: "user-a"},
	}
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload)
		VALUES ($1, $2, $3::jsonb)
	`, "message:legacy", StableOrderingKey(legacyMessage), `{"msg":"legacy"}`); err != nil {
		t.Fatalf("insert legacy admission: %v", err)
	}

	partitionedMessage := &webhook.Message{
		Msg:  "partitioned",
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{MessageID: "partitioned", UserID: "user-b"},
	}
	if err := repo.Admit(t.Context(), partitionedMessage); err != nil {
		t.Fatalf("Admit(partitioned) error = %v", err)
	}

	items, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items) != 1 || items[0].MessageID != "message:legacy" {
		t.Fatalf("Claim() items = %#v, want only legacy admission", items)
	}
}
