package app

import (
	"bytes"
	"context"
	"slices"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestImageRuntimeRecoversEditAndObservedImagesWithoutValkey(t *testing.T) {
	t.Parallel()

	cfg, client := newOpenAIImageRuntimeTestSetup(t, "http://proxy.example/v1")
	input := &botBuildInput{Cfg: cfg, StateDB: statedbtest.Open(t)}

	first, err := buildImageRuntime(t.Context(), input, newTestOpenAIImageCreator(client))
	if err != nil {
		t.Fatal(err)
	}

	meta := &types.MessageContext{RoomID: "room", UserID: "user", ThreadID: "thread"}

	source, err := media.NewURLSource("https://dn-m.talk.kakao.com/thread-root.jpg")
	if err != nil {
		t.Fatal(err)
	}

	sources := []media.ImageSource{source}
	if err = first.ObservedStore.StoreSources(t.Context(), meta, sources); err != nil {
		t.Fatal(err)
	}

	state := &draw.ImageState{Prompt: "edit", Image: types.ImageDownloadResult{Data: []byte("fixture"), MIMEType: "image/png"}}
	if err = first.DrawStateStore.Store(t.Context(), state, meta); err != nil {
		t.Fatal(err)
	}

	second, err := buildImageRuntime(t.Context(), input, newTestOpenAIImageCreator(client))
	if err != nil {
		t.Fatal(err)
	}

	gotSources, found, err := second.ObservedStore.GetSources(t.Context(), meta)
	if err != nil || !found || !slices.Equal(gotSources, sources) {
		t.Fatalf("observed image after rebuild: found=%t, error=%v", found, err)
	}

	gotState, found, err := second.DrawStateStore.Get(t.Context(), meta)
	if err != nil || !found || gotState == nil || gotState.Prompt != state.Prompt || gotState.Image.MIMEType != state.Image.MIMEType || !bytes.Equal(gotState.Image.Data, state.Image.Data) {
		t.Fatalf("editable image after rebuild: found=%t, error=%v", found, err)
	}

	assertIndependentImageLocks(t, first, second)
}

func assertIndependentImageLocks(t *testing.T, runtimes ...imageRuntime) {
	t.Helper()

	for _, runtime := range runtimes {
		handle, acquired, err := runtime.UserLocker.Acquire(t.Context(), "edit", 0)
		if err != nil || !acquired {
			t.Fatalf("runtime-local lock: acquired=%t, error=%v", acquired, err)
		}

		t.Cleanup(func() {
			if releaseErr := handle.Release(context.WithoutCancel(t.Context())); releaseErr != nil {
				t.Error(releaseErr)
			}
		})
	}
}

func TestImageRuntimeRejectsMissingStateDatabase(t *testing.T) {
	t.Parallel()

	cfg, client := newOpenAIImageRuntimeTestSetup(t, "http://proxy.example/v1")

	if _, err := buildImageRuntime(t.Context(), &botBuildInput{Cfg: cfg}, newTestOpenAIImageCreator(client)); err == nil || !strings.Contains(err.Error(), "requires the state database") {
		t.Fatalf("buildImageRuntime() error = %v, want missing state database rejection", err)
	}
}
