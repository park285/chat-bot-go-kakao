package draw

import (
	"encoding/json"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
)

func TestValkeyDrawStateStoreGetSkipsMalformedTaggedCandidateForValidLegacy(t *testing.T) {
	mini := miniredis.RunT(t)
	store, client := newTransactionTestStore(t, mini, time.Hour)
	now := time.Date(2026, time.July, 14, 12, 0, 0, 0, time.UTC)

	store.now = func() time.Time { return now }

	meta := openChatObservedThreadMeta()

	taggedKeys, err := drawStateTaggedScopes(meta)
	if err != nil {
		t.Fatalf("resolve tagged keys: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	legacy, err := prepareDrawStateRecord(
		&ImageState{Prompt: "valid-legacy", Image: transactionTestImageState().Image},
		meta,
		now.Add(-time.Minute),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare legacy record: %v", err)
	}

	if err := client.Do(t.Context(), client.B().Set().Key(taggedKeys[0]).Value(`{"prompt":`).Px(time.Hour).Build()).Error(); err != nil {
		t.Fatalf("seed malformed tagged state: %v", err)
	}

	if err := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(legacy.raw)).Px(time.Hour).Build()).Error(); err != nil {
		t.Fatalf("seed valid legacy state: %v", err)
	}

	assertDrawStateLookupPrompt(t, store, meta, "valid-legacy")
}

func TestDrawStateStoresRejectFarFutureCandidateAndUseValidLegacy(t *testing.T) {
	now := time.Date(2026, time.July, 14, 12, 0, 0, 0, time.UTC)
	meta := openChatObservedThreadMeta()

	future, err := prepareDrawStateRecord(
		&ImageState{Prompt: "far-future-tagged", Image: transactionTestImageState().Image},
		meta,
		now.Add(3*time.Minute),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare future record: %v", err)
	}

	legacy, err := prepareDrawStateRecord(
		&ImageState{Prompt: "valid-legacy", Image: transactionTestImageState().Image},
		meta,
		now.Add(-time.Minute),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare legacy record: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	t.Run("Valkey", func(t *testing.T) {
		mini := miniredis.RunT(t)
		store, client := newTransactionTestStore(t, mini, time.Hour)

		store.now = func() time.Time { return now }

		if err := client.Do(t.Context(), client.B().Set().Key(future.keys[0]).Value(string(future.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed future tagged state: %v", err)
		}

		if err := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(legacy.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed valid legacy state: %v", err)
		}

		assertDrawStateLookupPrompt(t, store, meta, "valid-legacy")
	})

	t.Run("memory", func(t *testing.T) {
		store := newInMemoryDrawStateStore()

		store.now = func() time.Time { return now }
		store.items[future.keys[0]] = &future.record
		store.items[legacyKeys[0]] = &legacy.record

		assertDrawStateLookupPrompt(t, store, meta, "valid-legacy")
	})
}

func TestDrawStateStoresGiveBoundedFutureCandidateNoOrderingAdvantage(t *testing.T) {
	now := time.Date(2026, time.July, 14, 12, 0, 0, 0, time.UTC)
	meta := openChatObservedThreadMeta()

	tagged, err := prepareDrawStateRecord(
		&ImageState{Prompt: "current-tagged", Image: transactionTestImageState().Image},
		meta,
		now,
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare tagged record: %v", err)
	}

	legacy, err := prepareDrawStateRecord(
		&ImageState{Prompt: "future-legacy", Image: transactionTestImageState().Image},
		meta,
		now.Add(time.Minute),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare legacy record: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	t.Run("Valkey", func(t *testing.T) {
		mini := miniredis.RunT(t)
		store, client := newTransactionTestStore(t, mini, time.Hour)

		store.now = func() time.Time { return now }

		if err := client.Do(t.Context(), client.B().Set().Key(tagged.keys[0]).Value(string(tagged.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed tagged state: %v", err)
		}

		if err := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(legacy.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed future legacy state: %v", err)
		}

		assertDrawStateLookupPrompt(t, store, meta, "current-tagged")
	})

	t.Run("memory", func(t *testing.T) {
		store := newInMemoryDrawStateStore()

		store.now = func() time.Time { return now }
		store.items[tagged.keys[0]] = &tagged.record
		store.items[legacyKeys[0]] = &legacy.record

		assertDrawStateLookupPrompt(t, store, meta, "current-tagged")
	})
}

func TestDrawStateStoresFailClosedWhenEveryPresentCandidateIsInvalid(t *testing.T) {
	now := time.Date(2026, time.July, 14, 12, 0, 0, 0, time.UTC)
	meta := openChatObservedThreadMeta()

	taggedKeys, err := drawStateTaggedScopes(meta)
	if err != nil {
		t.Fatalf("resolve tagged keys: %v", err)
	}

	t.Run("Valkey", func(t *testing.T) {
		const storedPayload = "PRIVATE_DRAW_STATE_SENTINEL"

		mini := miniredis.RunT(t)
		store, client := newTransactionTestStore(t, mini, time.Hour)

		store.now = func() time.Time { return now }

		if err := client.Do(t.Context(), client.B().Set().Key(taggedKeys[0]).Value(`{"prompt":"`+storedPayload+`",`).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed malformed tagged state: %v", err)
		}

		got, found, err := store.Get(t.Context(), meta)
		if got != nil || found || !errors.Is(err, ErrNoValidDrawStateCandidate) {
			t.Fatalf("Get() = (%#v, %t, %v), want nil, false, ErrNoValidDrawStateCandidate", got, found, err)
		}

		if strings.Contains(err.Error(), storedPayload) {
			t.Fatalf("Get() error = %q, must not expose stored payload", err)
		}
	})

	t.Run("memory", func(t *testing.T) {
		store := newInMemoryDrawStateStore()

		store.now = func() time.Time { return now }
		store.items[taggedKeys[0]] = &drawStateRecord{StoredAt: now.Add(3 * time.Minute)}

		got, found, err := store.Get(t.Context(), meta)
		if got != nil || found || !errors.Is(err, ErrNoValidDrawStateCandidate) {
			t.Fatalf("Get() = (%#v, %t, %v), want nil, false, ErrNoValidDrawStateCandidate", got, found, err)
		}
	})
}

func TestDrawStateStoresPreferTaggedCandidateOnEffectiveTimestampTie(t *testing.T) {
	now := time.Date(2026, time.July, 14, 12, 0, 0, 0, time.UTC)
	meta := openChatObservedThreadMeta()

	tagged, err := prepareDrawStateRecord(
		&ImageState{Prompt: "tagged", Image: transactionTestImageState().Image},
		meta,
		now,
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare tagged record: %v", err)
	}

	legacy, err := prepareDrawStateRecord(
		&ImageState{Prompt: "legacy", Image: transactionTestImageState().Image},
		meta,
		now,
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare legacy record: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	t.Run("Valkey", func(t *testing.T) {
		mini := miniredis.RunT(t)
		store, client := newTransactionTestStore(t, mini, time.Hour)

		store.now = func() time.Time { return now }

		if err := client.Do(t.Context(), client.B().Set().Key(tagged.keys[0]).Value(string(tagged.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed tagged state: %v", err)
		}

		if err := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(legacy.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed legacy state: %v", err)
		}

		assertDrawStateLookupPrompt(t, store, meta, "tagged")
	})

	t.Run("memory", func(t *testing.T) {
		store := newInMemoryDrawStateStore()

		store.now = func() time.Time { return now }
		store.items[tagged.keys[0]] = &tagged.record
		store.items[legacyKeys[0]] = &legacy.record

		assertDrawStateLookupPrompt(t, store, meta, "tagged")
	})
}

func TestDrawStateStoresSkipNewerEmptyImageCandidateForValidLegacy(t *testing.T) {
	now := time.Date(2026, time.July, 14, 12, 0, 0, 0, time.UTC)
	meta := openChatObservedThreadMeta()

	tagged, err := prepareDrawStateRecord(
		&ImageState{Prompt: "empty-tagged", Image: transactionTestImageState().Image},
		meta,
		now,
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare tagged record: %v", err)
	}

	tagged.record.Image.Data = nil

	tagged.raw, err = json.Marshal(tagged.record)
	if err != nil {
		t.Fatalf("encode empty tagged record: %v", err)
	}

	legacy, err := prepareDrawStateRecord(
		&ImageState{Prompt: "valid-legacy", Image: transactionTestImageState().Image},
		meta,
		now.Add(-time.Minute),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare legacy record: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	t.Run("Valkey", func(t *testing.T) {
		mini := miniredis.RunT(t)
		store, client := newTransactionTestStore(t, mini, time.Hour)

		store.now = func() time.Time { return now }

		if err := client.Do(t.Context(), client.B().Set().Key(tagged.keys[0]).Value(string(tagged.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed empty tagged state: %v", err)
		}

		if err := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(legacy.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed valid legacy state: %v", err)
		}

		assertDrawStateLookupPrompt(t, store, meta, "valid-legacy")
	})

	t.Run("memory", func(t *testing.T) {
		store := newInMemoryDrawStateStore()

		store.now = func() time.Time { return now }
		store.items[tagged.keys[0]] = &tagged.record
		store.items[legacyKeys[0]] = &legacy.record

		assertDrawStateLookupPrompt(t, store, meta, "valid-legacy")
	})
}
