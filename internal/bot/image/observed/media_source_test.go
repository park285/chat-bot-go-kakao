package observed

import (
	jsonv2 "encoding/json/v2"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/park285/iris-client-go/v4/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestObservedStoreWritesCapabilitySource(t *testing.T) {
	server := miniredis.RunT(t)
	store := NewValkeyStore(newMiniValkeyClient(t, server), TTL, nil)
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

	assertCapabilitySourceRecord(t, server, meta)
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

func assertCapabilitySourceRecord(t *testing.T, server *miniredis.Miniredis, meta *types.MessageContext) {
	t.Helper()

	key, err := StoreKey(meta)
	if err != nil {
		t.Fatalf("StoreKey() error = %v", err)
	}

	raw, err := server.Get(key)
	if err != nil {
		t.Fatalf("Get(%q) error = %v", key, err)
	}

	var record Record

	if err := jsonv2.Unmarshal([]byte(raw), &record); err != nil {
		t.Fatalf("Unmarshal(record) error = %v", err)
	}

	if len(record.Sources) != 1 || record.Sources[0].MediaRef == nil {
		t.Fatalf("stored record = %#v, want capability-only source", record)
	}

	if strings.Contains(string(raw), `"imageUrl"`) {
		t.Fatalf("new record contains legacy imageUrl: %s", raw)
	}
}
