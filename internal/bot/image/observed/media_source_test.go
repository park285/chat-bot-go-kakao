package observed

import (
	"encoding/json"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestObservedStoreWritesCapabilitySourceAndReadsLegacyImageURL(t *testing.T) {
	store := NewInMemoryStore()
	now := time.Date(2026, time.August, 13, 0, 0, 0, 0, time.UTC)

	store.SetNow(func() time.Time { return now })

	meta := &types.MessageContext{RoomID: captureTestRoomID, ChatLogID: testImageChatLogID}

	ref := media.MediaRef{
		Version:            media.MediaRefVersion,
		MessageID:          "outer-message",
		SourceGenerationID: 0,
		RawSourceLogID:     11,
		SourceLogID:        12,
		ChatID:             "13",
		ChatLogID:          "14",
		Type:               media.MessageTypeImage,
		MediaIndex:         0,
		MediaCount:         1,
	}

	source, err := media.NewCapabilitySource(ref)
	if err != nil {
		t.Fatalf("NewCapabilitySource() error = %v", err)
	}

	if storeErr := store.StoreSources(t.Context(), meta, []media.ImageSource{source}); storeErr != nil {
		t.Fatalf("StoreSources() error = %v", storeErr)
	}

	assertCapabilitySourceRecord(t, store, meta)
	assertLegacyURLRecord(t, store, now)
	assertAmbiguousSourceRecordRejected(t, store, source, now)
}

func assertCapabilitySourceRecord(t *testing.T, store *InMemoryStore, meta *types.MessageContext) {
	t.Helper()

	key, err := StoreKey(meta)
	if err != nil {
		t.Fatalf("StoreKey() error = %v", err)
	}

	record := store.items[key]
	if record == nil || record.ImageURL != "" || len(record.Sources) != 1 || record.Sources[0].MediaRef == nil {
		t.Fatalf("stored record = %#v, want capability-only source", record)
	}

	raw, err := json.Marshal(record)
	if err != nil {
		t.Fatalf("Marshal(record) error = %v", err)
	}

	if strings.Contains(string(raw), `"imageUrl"`) {
		t.Fatalf("new record contains legacy imageUrl: %s", raw)
	}
}

func assertLegacyURLRecord(t *testing.T, store *InMemoryStore, now time.Time) {
	t.Helper()

	meta := &types.MessageContext{RoomID: captureTestRoomID, ChatLogID: "legacy-image", ObservedThreadID: "legacy-image"}

	key, err := StoreKey(meta)
	if err != nil {
		t.Fatalf("legacy StoreKey() error = %v", err)
	}

	store.items[key] = &Record{ImageURL: "https://example.test/legacy.jpg", Meta: SnapshotMessage(meta), StoredAt: now}

	got, ok, err := store.GetSources(t.Context(), meta)
	if err != nil {
		t.Fatalf("GetSources(legacy) error = %v", err)
	}

	if !ok || len(got) != 1 || got[0].URL != "https://example.test/legacy.jpg" || got[0].MediaRef != nil {
		t.Fatalf("GetSources(legacy) = (%#v, %t), want URL source", got, ok)
	}
}

func assertAmbiguousSourceRecordRejected(t *testing.T, store *InMemoryStore, source media.ImageSource, now time.Time) {
	t.Helper()

	meta := &types.MessageContext{RoomID: captureTestRoomID, ChatLogID: "ambiguous", ObservedThreadID: "ambiguous"}

	key, err := StoreKey(meta)
	if err != nil {
		t.Fatalf("ambiguous StoreKey() error = %v", err)
	}

	store.items[key] = &Record{
		Sources:  []media.ImageSource{source},
		ImageURL: "https://example.test/legacy.jpg",
		Meta:     SnapshotMessage(meta),
		StoredAt: now,
	}
	if _, ok, err := store.GetSources(t.Context(), meta); err == nil || ok {
		t.Fatalf("GetSources(ambiguous) = (ok=%t, err=%v), want rejection", ok, err)
	}
}
