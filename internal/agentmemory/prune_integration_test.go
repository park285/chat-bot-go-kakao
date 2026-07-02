package agentmemory

import (
	"testing"
	"time"
)

func TestStorePruneExpiredIntegration(t *testing.T) {
	env := newIntegrationStore(t, "prune")
	ctx := t.Context()
	now := time.Now().UTC()
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-prune"}

	for _, suffix := range []string{"old-1", "old-2", "old-3"} {
		record := Record{
			ID:        env.recordID(suffix),
			ScopeKey:  scope.Key(),
			RoomID:    scope.RoomID,
			UserID:    scope.UserID,
			ThreadID:  scope.ThreadID,
			Title:     "expired " + suffix,
			Body:      "expired body",
			CreatedAt: now.Add(-200 * 24 * time.Hour),
			UpdatedAt: now.Add(-200 * 24 * time.Hour),
		}
		if err := env.store.Upsert(ctx, record); err != nil {
			t.Fatalf("Upsert(%s) error = %v", suffix, err)
		}
	}

	fresh := Record{
		ID:        env.recordID("fresh"),
		ScopeKey:  scope.Key(),
		RoomID:    scope.RoomID,
		UserID:    scope.UserID,
		ThreadID:  scope.ThreadID,
		Title:     "fresh",
		Body:      "fresh body",
		CreatedAt: now.Add(-10 * 24 * time.Hour),
		UpdatedAt: now.Add(-10 * 24 * time.Hour),
	}
	if err := env.store.Upsert(ctx, fresh); err != nil {
		t.Fatalf("Upsert(fresh) error = %v", err)
	}

	cutoff := now.Add(-180 * 24 * time.Hour)

	pruned, err := env.store.PruneExpired(ctx, cutoff, 1)
	if err != nil {
		t.Fatalf("PruneExpired() error = %v", err)
	}

	if pruned < 3 {
		t.Fatalf("PruneExpired() pruned = %d, want >= 3", pruned)
	}

	got, err := env.store.List(ctx, scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 1 || got[0].ID != env.recordID("fresh") {
		t.Fatalf("List() = %#v, want only the fresh record preserved", got)
	}
}

func TestPruneLoopPruneOnceIntegration(t *testing.T) {
	env := newIntegrationStore(t, "pruneloop")
	ctx := t.Context()
	now := time.Now().UTC()
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-loop"}

	stale := Record{
		ID:        env.recordID("stale"),
		ScopeKey:  scope.Key(),
		RoomID:    scope.RoomID,
		UserID:    scope.UserID,
		ThreadID:  scope.ThreadID,
		Title:     "stale",
		Body:      "stale body",
		CreatedAt: now.Add(-365 * 24 * time.Hour),
		UpdatedAt: now.Add(-365 * 24 * time.Hour),
	}
	recent := Record{
		ID:        env.recordID("recent"),
		ScopeKey:  scope.Key(),
		RoomID:    scope.RoomID,
		UserID:    scope.UserID,
		ThreadID:  scope.ThreadID,
		Title:     "recent",
		Body:      "recent body",
		CreatedAt: now,
		UpdatedAt: now,
	}

	for _, record := range []Record{stale, recent} {
		if err := env.store.Upsert(ctx, record); err != nil {
			t.Fatalf("Upsert(%s) error = %v", record.ID, err)
		}
	}

	loop := PruneLoop{Store: env.store, Retention: 180 * 24 * time.Hour, Interval: time.Hour}
	loop.pruneOnce(ctx)

	got, err := env.store.List(ctx, scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 1 || got[0].ID != env.recordID("recent") {
		t.Fatalf("List() = %#v, want only the recent record after pruneOnce", got)
	}
}
