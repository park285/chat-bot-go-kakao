package image

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

type failingObservedImageRepository struct {
	storeErr error
	getErr   error
}

func (repository failingObservedImageRepository) StoreSources(context.Context, *types.MessageContext, []media.ImageSource) error {
	return repository.storeErr
}

func (repository failingObservedImageRepository) GetSources(context.Context, *types.MessageContext) ([]media.ImageSource, bool, error) {
	return nil, false, repository.getErr
}

func TestRememberObservedSourcesRedactsIdentifiersOnStoreFailure(t *testing.T) {
	const imageURL = "https://dn.kakaocdn.net/privacy-sentinel.jpg"

	h := newImageControllerHarness(t)
	controller := h.controller()

	controller.Deps.ObservedImages = failingObservedImageRepository{
		storeErr: errors.New("observed image store unavailable"),
	}

	meta := &types.MessageContext{
		RoomID:           "privacy-room-sentinel",
		ThreadID:         "privacy-thread-sentinel",
		ChatLogID:        "privacy-message-sentinel",
		UserID:           "privacy-user-sentinel",
		ObservedThreadID: "privacy-thread-sentinel",
	}

	source, err := media.NewURLSource(imageURL)
	if err != nil {
		t.Fatalf("NewURLSource() error = %v", err)
	}

	if err := controller.RememberObservedSources(t.Context(), meta, []media.ImageSource{source}); err == nil {
		t.Fatal("RememberObservedSources() error = nil, want store failure")
	}

	assertObservedImageFailureLogRedacted(t, h.logs.String(), "observed_image_store_failed", meta, imageURL)
}

func TestObservedImageSourcesRedactsIdentifiersOnLookupFailure(t *testing.T) {
	h := newImageControllerHarness(t)
	controller := h.controller()

	controller.Deps.ObservedImages = failingObservedImageRepository{
		getErr: errors.New("observed image lookup unavailable"),
	}

	meta := &types.MessageContext{
		RoomID:           "lookup-room-sentinel",
		ThreadID:         "lookup-thread-sentinel",
		ChatLogID:        "lookup-message-sentinel",
		UserID:           "lookup-user-sentinel",
		ObservedThreadID: "lookup-thread-sentinel",
	}

	sources, found := controller.observedImageSources(t.Context(), meta)
	if found || len(sources) != 0 {
		t.Fatalf("observedImageSources() = (%#v, %t), want empty/false on lookup failure", sources, found)
	}

	assertObservedImageFailureLogRedacted(t, h.logs.String(), "observed_image_lookup_failed", meta)
}

func assertObservedImageFailureLogRedacted(
	t *testing.T,
	logs string,
	event string,
	meta *types.MessageContext,
	additionalRaw ...string,
) {
	t.Helper()

	eventMarker := fmt.Sprintf(`"msg":%q`, event)
	if !strings.Contains(logs, eventMarker) {
		t.Fatalf("failure log %q missing: %s", event, logs)
	}

	rawValues := append([]string{meta.RoomID, meta.ThreadID, meta.ChatLogID, meta.UserID}, additionalRaw...)
	for _, raw := range rawValues {
		if strings.Contains(logs, raw) {
			t.Fatalf("failure log %q contains raw private value %q: %s", event, raw, logs)
		}
	}

	for key, value := range map[string]string{
		"room_ref":        meta.RoomID,
		"thread_id_ref":   meta.ThreadID,
		"chat_log_id_ref": meta.ChatLogID,
		"user_id_ref":     meta.UserID,
	} {
		want := fmt.Sprintf("%q:%q", key, privacylog.Ref(value))
		if !strings.Contains(logs, want) {
			t.Fatalf("failure log %q missing redacted attr %s: %s", event, want, logs)
		}
	}
}
