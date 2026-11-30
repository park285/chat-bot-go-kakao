package webhookinbox

import (
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const (
	partitionTestThread       = "thread-root"
	partitionTestStandardLane = "standard"
	partitionTestDrawLane     = "draw"
	partitionTestUserA        = "user-a"
	partitionTestUserB        = "user-b"
)

func TestRepositoryClaimAllowsDifferentExecutionPartitions(t *testing.T) {
	for _, test := range []struct {
		name       string
		firstUser  string
		firstLane  string
		secondUser string
		secondLane string
	}{
		{name: "different users same lane", firstUser: partitionTestUserA, firstLane: partitionTestStandardLane, secondUser: partitionTestUserB, secondLane: partitionTestStandardLane},
		{name: "same user different lanes", firstUser: partitionTestUserA, firstLane: partitionTestStandardLane, secondUser: partitionTestUserA, secondLane: partitionTestDrawLane},
	} {
		t.Run(test.name, func(t *testing.T) {
			repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
			admitPartitionMessage(t, repo, "first", test.firstUser, test.firstLane)
			admitPartitionMessage(t, repo, "second", test.secondUser, test.secondLane)

			items, err := repo.Claim(t.Context(), 2)
			if err != nil {
				t.Fatalf("Claim() error = %v", err)
			}

			if len(items.Items) != 2 {
				t.Fatalf("Claim() items = %d, want both independent partitions", len(items.Items))
			}
		})
	}
}

func TestRepositoryClaimSerializesSameExecutionPartition(t *testing.T) {
	for _, lane := range []string{partitionTestStandardLane, partitionTestDrawLane} {
		t.Run(lane, func(t *testing.T) {
			repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
			admitPartitionMessage(t, repo, "first", partitionTestUserA, lane)
			admitPartitionMessage(t, repo, "second", partitionTestUserA, lane)

			first, firstErr := repo.Claim(t.Context(), 2)
			if firstErr != nil {
				t.Fatalf("first Claim() error = %v", firstErr)
			}

			if len(first.Items) != 1 || first.Items[0].MessageID != "message:first" {
				t.Fatalf("first Claim() = %#v, want only first same-partition row", first)
			}

			blocked, blockedErr := repo.Claim(t.Context(), 2)
			if blockedErr != nil {
				t.Fatalf("blocked Claim() error = %v", blockedErr)
			}

			if len(blocked.Items) != 0 {
				t.Fatalf("blocked Claim() = %#v, want no later same-partition row", blocked)
			}

			if _, markErr := repo.MarkSucceeded(t.Context(), first.Items[0]); markErr != nil {
				t.Fatalf("MarkSucceeded(first) error = %v", markErr)
			}

			second, secondErr := repo.Claim(t.Context(), 2)
			if secondErr != nil {
				t.Fatalf("second Claim() error = %v", secondErr)
			}

			if len(second.Items) != 1 || second.Items[0].MessageID != "message:second" {
				t.Fatalf("second Claim() = %#v, want second same-partition row", second)
			}
		})
	}
}

func TestRepositoryRetryBlocksOnlySameExecutionPartition(t *testing.T) {
	t.Parallel()

	repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "retry-blocker", partitionTestUserA, partitionTestStandardLane)

	claimed, claimErr := repo.Claim(t.Context(), 1)
	if claimErr != nil || len(claimed.Items) != 1 {
		t.Fatalf("Claim(blocker) items=%d error=%v, want one", len(claimed.Items), claimErr)
	}

	if _, markErr := repo.MarkRetry(t.Context(), claimed.Items[0], "retry later", time.Now().Add(time.Hour), 5); markErr != nil {
		t.Fatalf("MarkRetry(blocker) error = %v", markErr)
	}

	admitPartitionMessage(t, repo, "same-partition", partitionTestUserA, partitionTestStandardLane)
	admitPartitionMessage(t, repo, "other-partition", partitionTestUserB, partitionTestStandardLane)

	items, itemsErr := repo.Claim(t.Context(), 3)
	if itemsErr != nil {
		t.Fatalf("Claim() error = %v", itemsErr)
	}

	if len(items.Items) != 1 || items.Items[0].MessageID != "message:other-partition" {
		t.Fatalf("Claim() = %#v, want only other partition while same-partition retry blocks", items)
	}
}

func TestRepositoryIdentityLessRowsUseCanonicalRoomThreadOrdering(t *testing.T) {
	t.Parallel()

	repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "fallback-standard", "", partitionTestStandardLane)
	admitPartitionMessage(t, repo, "fallback-draw", "", partitionTestDrawLane)

	first, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("first Claim() error = %v", err)
	}

	if len(first.Items) != 1 || first.Items[0].MessageID != "message:fallback-standard" {
		t.Fatalf("first Claim() = %#v, want first identity-less row", first)
	}

	blocked, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("blocked Claim() error = %v", err)
	}

	if len(blocked.Items) != 0 {
		t.Fatalf("blocked Claim() = %#v, want room/thread fallback serialization", blocked)
	}
}

func TestRepositoryFallbackPartitionDoesNotBlockIdentifiedPartition(t *testing.T) {
	t.Parallel()

	repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "fallback", "", partitionTestStandardLane)
	admitPartitionMessage(t, repo, "identified", partitionTestUserA, partitionTestStandardLane)

	items, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items.Items) != 2 {
		t.Fatalf("Claim() = %#v, want both independent canonical partitions", items)
	}
}

func TestRepositoryOrderingPartitionCanonicalDigest(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "digest", "user-1", partitionTestStandardLane)

	var stored string

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT ordering_key FROM iris_webhook_inbox WHERE message_id = 'message:digest'`).Scan(&stored); err != nil {
		t.Fatalf("query ordering_partition: %v", err)
	}

	want := orderingDigest(testInboxRoom+"\x1f"+partitionTestThread) + ":sha256:efcc49ca05eb43b71b7d73d2c56f9777518690031070aa212b494b7534fdb081"

	if stored != want {
		t.Fatalf("ordering_partition = %q, want canonical digest %q", stored, want)
	}

	if strings.Contains(stored, "user-1") || strings.Contains(stored, partitionTestStandardLane) {
		t.Fatalf("ordering_partition leaked raw partition data: %q", stored)
	}
}

func TestRepositoryConcurrentClaimDoesNotDuplicateRow(t *testing.T) {
	t.Parallel()

	repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "contended", partitionTestUserA, partitionTestStandardLane)

	start := make(chan struct{})

	type claimResult struct {
		items []Item
		err   error
	}

	results := make(chan claimResult, 2)

	var workers sync.WaitGroup

	for range 2 {
		workers.Go(func() {
			<-start

			items, err := repo.Claim(t.Context(), 1)
			results <- claimResult{items: items.Items, err: err}
		})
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

	lane := partitionTestStandardLane

	if strings.HasPrefix(message.Msg, "draw:") {
		lane = partitionTestDrawLane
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

	if err := admitTestMessage(t.Context(), t, repo, message); err != nil {
		t.Fatalf("Admit(%s) error = %v", id, err)
	}
}

func TestLeaseRecoveryIsRequiredToUnblockCrashedPartitionHead(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "first", partitionTestUserA, partitionTestStandardLane)
	admitPartitionMessage(t, repo, "second", partitionTestUserA, partitionTestStandardLane)

	head, headErr := repo.Claim(t.Context(), 2)
	if headErr != nil || len(head.Items) != 1 {
		t.Fatalf("Claim() items=%d error=%v, want only the partition head", len(head.Items), headErr)
	}

	crashedAt := time.Now().Add(-time.Hour)
	staleCutoff := crashedAt.Add(time.Millisecond)
	statedbtest.Exec(t, db, `
		UPDATE iris_webhook_inbox
		SET created_at = ?1,
		    lease_until = ?1
		WHERE id = ?2`, crashedAt.UnixMilli(), head.Items[0].ID)

	if _, sweepErr := repo.MarkStaleBefore(t.Context(), staleCutoff, 1000); sweepErr != nil {
		t.Fatalf("MarkStaleBefore() error = %v", sweepErr)
	}

	blocked, blockedErr := repo.Claim(t.Context(), 2)
	if blockedErr != nil {
		t.Fatalf("blocked Claim() error = %v", blockedErr)
	}

	if len(blocked.Items) != 0 {
		t.Fatalf("blocked Claim() = %#v, want the crashed head to keep blocking; the stale sweep does not see 'processing'", blocked)
	}

	recovery, recoverErr := repo.RecoverExpiredClaims(t.Context(), time.Now(), 3, 1000)
	if recoverErr != nil || recovery.Retried != 1 {
		t.Fatalf("RecoverExpiredClaims() = %+v, %v, want one retried row", recovery, recoverErr)
	}

	if _, sweepErr := repo.MarkStaleBefore(t.Context(), staleCutoff, 1000); sweepErr != nil {
		t.Fatalf("second MarkStaleBefore() error = %v", sweepErr)
	}

	released, releasedErr := repo.Claim(t.Context(), 2)
	if releasedErr != nil {
		t.Fatalf("released Claim() error = %v", releasedErr)
	}

	if len(released.Items) != 1 || released.Items[0].MessageID != "message:second" {
		t.Fatalf("released Claim() = %#v, want the follower once the crashed head is retired", released)
	}
}
