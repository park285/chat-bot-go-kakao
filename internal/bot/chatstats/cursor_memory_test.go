package chatstats

import (
	"strconv"
	"sync"
	"testing"
)

type fakeCursorMetrics struct {
	mu        sync.Mutex
	evictions int
	entries   int64
}

func (f *fakeCursorMetrics) ObserveChatStatsCursorEviction() {
	f.mu.Lock()
	defer f.mu.Unlock()

	f.evictions++
}

func (f *fakeCursorMetrics) SetChatStatsCursorEntries(n int) {
	f.mu.Lock()
	defer f.mu.Unlock()

	f.entries = int64(n)
}

func (f *fakeCursorMetrics) snapshot() (int, int64) {
	f.mu.Lock()
	defer f.mu.Unlock()

	return f.evictions, f.entries
}

func scope(i int) Scope {
	return Scope{RoomID: "room", UserID: "user" + strconv.Itoa(i)}
}

func TestInMemoryCursorStoreEvictsAtCap(t *testing.T) {
	t.Parallel()

	metrics := &fakeCursorMetrics{}
	store := NewInMemoryCursorStoreWithMetrics(defaultCursorStoreCap, metrics)
	ctx := t.Context()

	for i := range defaultCursorStoreCap {
		if err := store.Store(ctx, scope(i), int64(i+1)); err != nil {
			t.Fatalf("store scope %d: %v", i, err)
		}
	}

	if evictions, entries := metrics.snapshot(); evictions != 0 || entries != int64(defaultCursorStoreCap) {
		t.Fatalf("before overflow: evictions=%d entries=%d, want 0/%d", evictions, entries, defaultCursorStoreCap)
	}

	newScope := scope(defaultCursorStoreCap)
	if err := store.Store(ctx, newScope, 999); err != nil {
		t.Fatalf("store overflow scope: %v", err)
	}

	if got := store.Len(); got != defaultCursorStoreCap {
		t.Fatalf("len after overflow = %d, want %d", got, defaultCursorStoreCap)
	}

	value, ok, err := store.Load(ctx, newScope)
	if err != nil {
		t.Fatalf("load new scope: %v", err)
	}

	if !ok || value != 999 {
		t.Fatalf("new scope value=%d ok=%v, want 999/true", value, ok)
	}

	if _, ok, err := store.Load(ctx, scope(0)); err != nil {
		t.Fatalf("Load() error = %v", err)
	} else if ok {
		t.Fatal("oldest scope should have been evicted but is still present")
	}

	if evictions, entries := metrics.snapshot(); evictions != 1 || entries != int64(defaultCursorStoreCap) {
		t.Fatalf("after overflow: evictions=%d entries=%d, want 1/%d", evictions, entries, defaultCursorStoreCap)
	}
}

func TestInMemoryCursorStoreUpdateDoesNotEvict(t *testing.T) {
	t.Parallel()

	metrics := &fakeCursorMetrics{}
	store := NewInMemoryCursorStoreWithMetrics(4, metrics)
	ctx := t.Context()

	for i := range 4 {
		if err := store.Store(ctx, scope(i), int64(i+1)); err != nil {
			t.Fatalf("store scope %d: %v", i, err)
		}
	}

	if err := store.Store(ctx, scope(0), 1000); err != nil {
		t.Fatalf("update existing scope: %v", err)
	}

	if got := store.Len(); got != 4 {
		t.Fatalf("len after in-place update = %d, want 4", got)
	}

	if evictions, _ := metrics.snapshot(); evictions != 0 {
		t.Fatalf("in-place update evictions = %d, want 0", evictions)
	}

	value, ok, err := store.Load(ctx, scope(0))
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if !ok || value != 1000 {
		t.Fatalf("updated scope value=%d ok=%v, want 1000/true", value, ok)
	}
}

func TestInMemoryCursorStoreGetSetSemanticsUnchanged(t *testing.T) {
	t.Parallel()

	store := NewInMemoryCursorStore()
	ctx := t.Context()

	if _, ok, err := store.Load(ctx, Scope{RoomID: "r", UserID: "u"}); err != nil || ok {
		t.Fatalf("empty load ok=%v err=%v, want false/nil", ok, err)
	}

	if err := store.Store(ctx, Scope{RoomID: "  r  ", UserID: "u"}, 42); err != nil {
		t.Fatalf("store with whitespace: %v", err)
	}

	value, ok, err := store.Load(ctx, Scope{RoomID: "r", UserID: "u"})
	if err != nil || !ok || value != 42 {
		t.Fatalf("normalized load value=%d ok=%v err=%v, want 42/true/nil", value, ok, err)
	}

	if err := store.Store(ctx, Scope{RoomID: "", UserID: "u"}, 5); err != nil {
		t.Fatalf("store missing room: %v", err)
	}

	if err := store.Store(ctx, Scope{RoomID: "r2", UserID: "u2"}, 0); err != nil {
		t.Fatalf("store non-positive cursor: %v", err)
	}

	if _, ok, err := store.Load(ctx, Scope{RoomID: "r2", UserID: "u2"}); err != nil {
		t.Fatalf("Load() error = %v", err)
	} else if ok {
		t.Fatal("non-positive cursor should not be stored")
	}
}

func TestInMemoryCursorStoreRebaseAllowsVerifiedRegression(t *testing.T) {
	t.Parallel()

	store := NewInMemoryCursorStore()
	ctx := t.Context()
	testScope := Scope{RoomID: "rebase-room", UserID: "rebase-user"}

	if err := store.Store(ctx, testScope, 100); err != nil {
		t.Fatalf("store initial cursor: %v", err)
	}

	if err := store.Store(ctx, testScope, 90); err != nil {
		t.Fatalf("store stale cursor: %v", err)
	}

	if err := store.Rebase(ctx, testScope, 90); err != nil {
		t.Fatalf("rebase cursor: %v", err)
	}

	got, ok, err := store.Load(ctx, testScope)
	if err != nil || !ok || got != 90 {
		t.Fatalf("load rebased cursor got=%d ok=%v err=%v, want 90/true/nil", got, ok, err)
	}
}

func TestInMemoryCursorStoreNilMetricsSafe(t *testing.T) {
	t.Parallel()

	store := NewInMemoryCursorStoreWithMetrics(2, nil)
	ctx := t.Context()

	for i := range 5 {
		if err := store.Store(ctx, scope(i), int64(i+1)); err != nil {
			t.Fatalf("store scope %d with nil metrics: %v", i, err)
		}
	}

	if got := store.Len(); got != 2 {
		t.Fatalf("len with nil metrics = %d, want 2", got)
	}
}
