package webhookinbox

import (
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
)

const partitionTestThread = "thread-root"

func TestRepositoryClaimAllowsDifferentExecutionPartitions(t *testing.T) {
	for _, test := range []struct {
		name       string
		firstUser  string
		firstLane  string
		secondUser string
		secondLane string
	}{
		{name: "different users same lane", firstUser: "user-a", firstLane: "standard", secondUser: "user-b", secondLane: "standard"},
		{name: "same user different lanes", firstUser: "user-a", firstLane: "standard", secondUser: "user-a", secondLane: "draw"},
	} {
		t.Run(test.name, func(t *testing.T) {
			repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
			admitPartitionMessage(t, repo, "first", test.firstUser, test.firstLane)
			admitPartitionMessage(t, repo, "second", test.secondUser, test.secondLane)

			items, err := repo.Claim(t.Context(), 2)
			if err != nil {
				t.Fatalf("Claim() error = %v", err)
			}

			if len(items) != 2 {
				t.Fatalf("Claim() items = %d, want both independent partitions", len(items))
			}
		})
	}
}

func TestRepositoryClaimSerializesSameExecutionPartition(t *testing.T) {
	for _, lane := range []string{"standard", "draw"} {
		lane := lane
		t.Run(lane, func(t *testing.T) {
			repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
			admitPartitionMessage(t, repo, "first", "user-a", lane)
			admitPartitionMessage(t, repo, "second", "user-a", lane)

			first, err := repo.Claim(t.Context(), 2)
			if err != nil {
				t.Fatalf("first Claim() error = %v", err)
			}

			if len(first) != 1 || first[0].MessageID != "message:first" {
				t.Fatalf("first Claim() = %#v, want only first same-partition row", first)
			}

			blocked, err := repo.Claim(t.Context(), 2)
			if err != nil {
				t.Fatalf("blocked Claim() error = %v", err)
			}

			if len(blocked) != 0 {
				t.Fatalf("blocked Claim() = %#v, want no later same-partition row", blocked)
			}

			if err := repo.MarkSucceeded(t.Context(), first[0]); err != nil {
				t.Fatalf("MarkSucceeded(first) error = %v", err)
			}

			second, err := repo.Claim(t.Context(), 2)
			if err != nil {
				t.Fatalf("second Claim() error = %v", err)
			}

			if len(second) != 1 || second[0].MessageID != "message:second" {
				t.Fatalf("second Claim() = %#v, want second same-partition row", second)
			}
		})
	}
}

func TestRepositoryRetryBlocksOnlySameExecutionPartition(t *testing.T) {
	repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "retry-blocker", "user-a", "standard")

	claimed, err := repo.Claim(t.Context(), 1)
	if err != nil || len(claimed) != 1 {
		t.Fatalf("Claim(blocker) items=%d error=%v, want one", len(claimed), err)
	}

	if err := repo.MarkRetry(t.Context(), claimed[0], "retry later", time.Now().Add(time.Hour), 5); err != nil {
		t.Fatalf("MarkRetry(blocker) error = %v", err)
	}

	admitPartitionMessage(t, repo, "same-partition", "user-a", "standard")
	admitPartitionMessage(t, repo, "other-partition", "user-b", "standard")

	items, err := repo.Claim(t.Context(), 3)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items) != 1 || items[0].MessageID != "message:other-partition" {
		t.Fatalf("Claim() = %#v, want only other partition while same-partition retry blocks", items)
	}
}

func TestRepositoryIdentityLessRowsUseLegacyRoomThreadOrdering(t *testing.T) {
	repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "fallback-standard", "", "standard")
	admitPartitionMessage(t, repo, "fallback-draw", "", "draw")

	first, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("first Claim() error = %v", err)
	}

	if len(first) != 1 || first[0].MessageID != "message:fallback-standard" {
		t.Fatalf("first Claim() = %#v, want first identity-less row", first)
	}

	blocked, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("blocked Claim() error = %v", err)
	}

	if len(blocked) != 0 {
		t.Fatalf("blocked Claim() = %#v, want room/thread fallback serialization", blocked)
	}
}

func TestRepositoryLegacyFallbackRowBlocksLaterPartitionedRows(t *testing.T) {
	repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "legacy", "", "standard")
	admitPartitionMessage(t, repo, "identified", "user-a", "standard")

	items, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items) != 1 || items[0].MessageID != "message:legacy" {
		t.Fatalf("Claim() = %#v, want legacy fallback row to block later partitions", items)
	}
}

func TestRepositoryOrderingPartitionDigestCompatibility(t *testing.T) {
	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "digest", "user-1", "standard")

	var stored string
	if err := db.QueryRowContext(t.Context(), `SELECT ordering_partition FROM webhook_inbox WHERE message_id = 'message:digest'`).Scan(&stored); err != nil {
		t.Fatalf("query ordering_partition: %v", err)
	}

	const want = "sha256:efcc49ca05eb43b71b7d73d2c56f9777518690031070aa212b494b7534fdb081"
	if stored != want {
		t.Fatalf("ordering_partition = %q, want compatibility digest %q", stored, want)
	}

	if strings.Contains(stored, "user-1") || strings.Contains(stored, "standard") {
		t.Fatalf("ordering_partition leaked raw partition data: %q", stored)
	}
}

func TestRepositoryConcurrentClaimDoesNotDuplicateRow(t *testing.T) {
	repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "contended", "user-a", "standard")

	start := make(chan struct{})
	type claimResult struct {
		items []Item
		err   error
	}

	results := make(chan claimResult, 2)
	var workers sync.WaitGroup
	workers.Add(2)

	for range 2 {
		go func() {
			defer workers.Done()
			<-start
			items, err := repo.Claim(t.Context(), 1)
			results <- claimResult{items: items, err: err}
		}()
	}

	close(start)
	workers.Wait()
	close(results)

	claimed := 0
	for result := range results {
		if result.err != nil {
			t.Fatalf("concurrent Claim() error = %v", result.err)
		}

		claimed += len(result.items)
		for _, item := range result.items {
			if item.MessageID != "message:contended" {
				t.Fatalf("concurrent Claim() returned unexpected row %q", item.MessageID)
			}
		}
	}

	if claimed != 1 {
		t.Fatalf("concurrent Claim() returned %d rows, want exactly one", claimed)
	}
}

func testExecutionOrderingPartition(message *webhook.Message) string {
	if message == nil || message.JSON == nil {
		return ""
	}

	userID := strings.TrimSpace(message.JSON.UserID)
	if userID == "" {
		return ""
	}

	lane := "standard"
	if strings.HasPrefix(message.Msg, "draw:") {
		lane = "draw"
	}

	return userID + "\x1f" + lane
}

func admitPartitionMessage(t *testing.T, repo *Repository, id, userID, lane string) {
	t.Helper()

	threadID := partitionTestThread
	message := &webhook.Message{
		Msg:  lane + ":" + id,
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{
			MessageID: id,
			ThreadID:  &threadID,
			UserID:    userID,
		},
	}

	if err := repo.Admit(t.Context(), message); err != nil {
		t.Fatalf("Admit(%s) error = %v", id, err)
	}
}
