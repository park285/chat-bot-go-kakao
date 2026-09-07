package webhookinbox

import (
	"testing"
	"time"
)

func TestRepositoryNullPartitionFollowerPreservesPredecessorBarrier(t *testing.T) {
	for _, state := range []string{"processing", "retry", "succeeded"} {
		t.Run(state, func(t *testing.T) {
			repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
			admitPartitionMessage(t, repo, "head", partitionTestUserA, partitionTestStandardLane)
			setPredecessorTestState(t, repo, state)
			admitPartitionMessage(t, repo, "legacy", partitionTestUserB, partitionTestStandardLane)
			admitPartitionMessage(t, repo, "tail", partitionTestUserB, partitionTestDrawLane)

			if _, err := db.Exec(t.Context(), `
                UPDATE webhook_inbox SET ordering_partition = NULL
                WHERE message_id = 'message:legacy'`); err != nil {
				t.Fatalf("set legacy partition: %v", err)
			}

			wantID := ""

			if state == "succeeded" {
				wantID = "message:legacy"
			}

			assertPredecessorTestEligibility(t, repo, wantID)
		})
	}
}

func setPredecessorTestState(t *testing.T, repo *Repository, state string) {
	t.Helper()

	claimed, err := repo.Claim(t.Context(), 1)
	if err != nil || len(claimed.Items) != 1 {
		t.Fatalf("claim predecessor: items=%d error=%v", len(claimed.Items), err)
	}

	switch state {
	case "processing":
		return
	case "retry":
		_, err = repo.MarkRetry(t.Context(), claimed.Items[0], "retry later", time.Now().Add(time.Hour), 5)
	case "succeeded":
		_, err = repo.MarkSucceeded(t.Context(), claimed.Items[0])
	default:
		t.Fatalf("unsupported predecessor state %q", state)
	}

	if err != nil {
		t.Fatalf("set predecessor state %s: %v", state, err)
	}
}

func assertPredecessorTestEligibility(t *testing.T, repo *Repository, wantID string) {
	t.Helper()

	wantDepth := 0

	if wantID != "" {
		wantDepth = 1
	}

	snapshot, err := repo.ReadReadySnapshot(t.Context())
	if err != nil {
		t.Fatalf("ReadReadySnapshot: %v", err)
	}

	if snapshot.Depth != wantDepth {
		t.Fatalf("ready depth = %d, want %d", snapshot.Depth, wantDepth)
	}

	claimed, err := repo.Claim(t.Context(), 3)
	if err != nil {
		t.Fatalf("Claim: %v", err)
	}

	if len(claimed.Items) != wantDepth {
		t.Fatalf("claimed %d rows, want %d", len(claimed.Items), wantDepth)
	}

	if wantID != "" && claimed.Items[0].MessageID != wantID {
		t.Fatalf("claimed message %q, want %q", claimed.Items[0].MessageID, wantID)
	}
}
