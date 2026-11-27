package observed

import (
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestObservedStoreWritesCapabilitySource(t *testing.T) {
	store := NewStateStore(statedbtest.Open(t), TTL)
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
		Type:               webhook.MessageTypePhoto,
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

	got, ok, err := store.GetSources(t.Context(), &types.MessageContext{RoomID: meta.RoomID, ObservedThreadID: meta.ChatLogID})
	if err != nil || !ok || len(got) != 1 || got[0].MediaRef == nil || *got[0].MediaRef != ref || got[0].URL != "" {
		t.Fatal("GetSources did not restore the capability-only source")
	}
}

func TestObservedStoreKeyUsesV2Namespace(t *testing.T) {
	key, err := StoreKey(&types.MessageContext{
		RoomID:    captureTestRoomID,
		ChatLogID: testImageChatLogID,
	})
	if err != nil {
		t.Fatalf("StoreKey() error = %v", err)
	}

	want := "bot:observed:image:v2:{records}:room-1:anchor:image-chat-log-1"
	if key != want {
		t.Fatalf("StoreKey() = %q, want %q", key, want)
	}
}
