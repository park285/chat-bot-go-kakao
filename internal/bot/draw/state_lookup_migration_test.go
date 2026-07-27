package draw

import (
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestValkeyDrawStateStoreGetSelectsNewestValidTaggedOrLegacyCandidate(t *testing.T) {
	mini := miniredis.RunT(t)
	store, client := newTransactionTestStore(t, mini, time.Hour)
	now := time.Date(2026, time.July, 14, 12, 0, 0, 0, time.UTC)

	store.now = func() time.Time { return now }

	meta := openChatObservedThreadMeta()

	tagged, err := prepareDrawStateRecord(
		&ImageState{Prompt: "tagged", Image: transactionTestImageState().Image},
		meta,
		now.Add(-2*time.Minute),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare tagged record: %v", err)
	}

	legacy, err := prepareDrawStateRecord(
		&ImageState{Prompt: "legacy-newer", Image: transactionTestImageState().Image},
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

	if seedErr := client.Do(t.Context(), client.B().Set().Key(tagged.keys[0]).Value(string(tagged.raw)).Px(time.Hour).Build()).Error(); seedErr != nil {
		t.Fatalf("seed tagged state: %v", seedErr)
	}

	if seedErr := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(legacy.raw)).Px(time.Hour).Build()).Error(); seedErr != nil {
		t.Fatalf("seed legacy state: %v", seedErr)
	}

	got, found, err := store.Get(t.Context(), meta)
	if err != nil {
		t.Fatalf("Get(): %v", err)
	}

	if !found || got == nil || got.Prompt != "legacy-newer" {
		t.Fatalf("Get() = (%#v, %t), want newer legacy state", got, found)
	}
}

func TestDrawStateBackendsExpiredTaggedCandidateFallsBackToValidLegacy(t *testing.T) {
	now := time.Date(2026, time.July, 14, 12, 0, 0, 0, time.UTC)
	meta := openChatObservedThreadMeta()

	expired, err := prepareDrawStateRecord(
		&ImageState{Prompt: "expired-tagged", Image: transactionTestImageState().Image},
		meta,
		now.Add(-2*time.Hour),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare expired tagged record: %v", err)
	}

	legacy, err := prepareDrawStateRecord(
		&ImageState{Prompt: "valid-legacy", Image: transactionTestImageState().Image},
		meta,
		now.Add(-time.Minute),
		time.Hour,
		defaultDrawStateLimits(),
	)
	if err != nil {
		t.Fatalf("prepare valid legacy record: %v", err)
	}

	legacyKeys, err := drawStateScopes(meta)
	if err != nil {
		t.Fatalf("resolve legacy keys: %v", err)
	}

	t.Run("Valkey", func(t *testing.T) {
		mini := miniredis.RunT(t)
		store, client := newTransactionTestStore(t, mini, time.Hour)

		store.now = func() time.Time { return now }

		if err := client.Do(t.Context(), client.B().Set().Key(expired.keys[0]).Value(string(expired.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed expired tagged state: %v", err)
		}

		if err := client.Do(t.Context(), client.B().Set().Key(legacyKeys[0]).Value(string(legacy.raw)).Px(time.Hour).Build()).Error(); err != nil {
			t.Fatalf("seed valid legacy state: %v", err)
		}

		assertDrawStateLookupPrompt(t, store, meta, "valid-legacy")
	})

	t.Run("memory", func(t *testing.T) {
		store := newInMemoryDrawStateStore()

		store.limits.maxTTL = time.Hour
		store.now = func() time.Time { return now }
		store.items[expired.keys[0]] = &expired.record
		store.items[legacyKeys[0]] = &legacy.record

		assertDrawStateLookupPrompt(t, store, meta, "valid-legacy")

		if _, ok := store.items[expired.keys[0]]; ok {
			t.Error("Get() retained expired tagged state")
		}

		if _, ok := store.items[legacyKeys[0]]; !ok {
			t.Error("Get() removed valid legacy state")
		}
	})
}

func assertDrawStateLookupPrompt(t *testing.T, store StateRepository, meta *types.MessageContext, wantPrompt string) {
	t.Helper()

	got, found, err := store.Get(t.Context(), meta)
	if err != nil {
		t.Fatalf("Get(): %v", err)
	}

	if !found || got == nil || got.Prompt != wantPrompt {
		t.Fatalf("Get() = (%#v, %t), want prompt %q", got, found, wantPrompt)
	}
}
