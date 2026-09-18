package webhookinbox

import "testing"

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
