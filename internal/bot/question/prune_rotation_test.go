package question

import (
	"context"
	"testing"
	"time"
)

func TestPruneRotationRotatesTheExecutedOrder(t *testing.T) {
	var executed []int

	targets := make([]PruneTarget, 7)
	for index := range targets {
		targets[index] = func(context.Context, time.Time, int) (int64, error) {
			executed = append(executed, index)

			return 0, nil
		}
	}

	rotation := NewPruneRotation(targets...)
	firstOfPass := make(map[int]struct{}, len(targets))

	for range targets {
		executed = nil

		if _, err := rotation.PruneBefore(t.Context(), time.Now().AddDate(0, 0, -30), MaxPruneBatch); err != nil {
			t.Fatalf("PruneBefore() error = %v", err)
		}

		if len(executed) != len(targets) {
			t.Fatalf("pass executed %d targets, want %d", len(executed), len(targets))
		}

		firstOfPass[executed[0]] = struct{}{}
	}

	if len(firstOfPass) != len(targets) {
		t.Fatalf("only %d of %d targets ever ran first across %d passes; the last one starves under a shared pass budget", len(firstOfPass), len(targets), len(targets))
	}
}

func TestPruneRotationRejectsInvalidInputsBeforeTargets(t *testing.T) {
	ran := false
	rotation := NewPruneRotation(func(context.Context, time.Time, int) (int64, error) {
		ran = true

		return 0, nil
	})

	for _, test := range []struct {
		name   string
		before time.Time
		limit  int
	}{
		{name: "zero boundary", limit: 1},
		{name: "zero limit", before: time.Now(), limit: 0},
		{name: "limit above batch", before: time.Now(), limit: MaxPruneBatch + 1},
	} {
		if _, err := rotation.PruneBefore(t.Context(), test.before, test.limit); err == nil {
			t.Fatalf("%s: PruneBefore() error = nil", test.name)
		}
	}

	if ran {
		t.Fatal("PruneBefore() ran a target after rejecting its input")
	}
}
