package session

import (
	"fmt"
	"testing"
)

func nilReceiverCall(err error) error {
	if err != nil {
		return fmt.Errorf("nil receiver call returned: %w", err)
	}

	return nil
}

func TestPGMetadataRepo_NilReceiverPanics(t *testing.T) {
	t.Parallel()

	var repo *PGMetadataRepo

	ctx := t.Context()

	// nil receiver 호출 시 pool 역참조로 panic이 발생해야 한다.
	calls := []struct {
		name string
		fn   func() error
	}{
		{"Upsert", func() error { return nilReceiverCall(repo.Upsert(ctx, &SessionMetadata{})) }},
		{"GetBySessionIDs", func() error { _, err := repo.GetBySessionIDs(ctx, []string{"x"}); return nilReceiverCall(err) }},
		{"ResolveThread", func() error { _, err := repo.ResolveThread(ctx, "r", "u", "t"); return nilReceiverCall(err) }},
		{"BindThread", func() error {
			_, err := repo.BindThread(ctx, ThreadBinding{RoomID: "r", UserID: "u", ThreadID: "t", SessionID: "s"})

			return nilReceiverCall(err)
		}},
		{"DeleteThreadBinding", func() error {
			return nilReceiverCall(repo.DeleteThreadBinding(ctx, ThreadBinding{RoomID: "r", UserID: "u", ThreadID: "t", SessionID: "s"}))
		}},
		{"GetBySeq", func() error { _, err := repo.GetBySeq(ctx, "r", "u", 1); return nilReceiverCall(err) }},
		{"Delete", func() error { return nilReceiverCall(repo.Delete(ctx, "x")) }},
		{"SetPinned", func() error { return nilReceiverCall(repo.SetPinned(ctx, "x", true)) }},
		{"NextSeq", func() error { _, err := repo.NextSeq(ctx, "r", "u"); return nilReceiverCall(err) }},
		{"IncrementTurnCountOnce", func() error {
			_, err := repo.IncrementTurnCountOnce(ctx, "x", "message:x", "p")
			return nilReceiverCall(err)
		}},
		{"UpdateSummary", func() error { return nilReceiverCall(repo.UpdateSummary(ctx, "x", "s")) }},
		{"ResetTurnCount", func() error { return nilReceiverCall(repo.ResetTurnCount(ctx, "x")) }},
		{"CountPinned", func() error { _, err := repo.CountPinned(ctx, "r", "u"); return nilReceiverCall(err) }},
	}

	for _, tc := range calls {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			defer func() {
				if r := recover(); r == nil {
					t.Fatal("expected panic on nil receiver, got none")
				}
			}()

			if err := tc.fn(); err != nil {
				t.Fatalf("expected panic on nil receiver, got error: %v", err)
			}
		})
	}
}
