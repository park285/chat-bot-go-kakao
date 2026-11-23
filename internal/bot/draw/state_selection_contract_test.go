package draw

import (
	"context"
	"errors"
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type fixedDrawStateRepository struct {
	state *ImageState
	ok    bool
}

func (r fixedDrawStateRepository) Store(context.Context, *ImageState, *types.MessageContext) error {
	return nil
}

func (r fixedDrawStateRepository) Get(context.Context, *types.MessageContext) (*ImageState, bool, error) {
	return r.state, r.ok, nil
}

func TestDrawStateReadFailureStopsGeneration(t *testing.T) {
	t.Parallel()

	controller := Controller{Deps: Deps{Runtime: &drawTestRuntime{}, DrawStates: &PostgresDrawStateStore{}}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}
	request, err := controller.buildDrawGenerationRequest(t.Context(), meta, "edit", "system")

	if !errors.Is(err, errDrawStateDatabase) || request.prompt != "" || request.edit != nil {
		t.Fatal("failed authoritative lookup produced a generation request")
	}
}

func TestDrawEditIntentIgnoresPromptKeywordsWithoutImageEvidence(t *testing.T) {
	t.Parallel()

	controller := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), Runtime: &drawTestRuntime{}, DrawStates: fixedDrawStateRepository{}}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	for _, prompt := range []string{
		"확장자를 jpg로 변경하여 제공",
		"시대가 변경된 미래 도시를 그려줘",
		"머리색이 바뀌는 캐릭터를 그려줘",
		"배경의 간판을 삭제한 도시를 새로 그려줘",
		"remove the clouds and create a new landscape",
	} {
		t.Run(prompt, func(t *testing.T) {
			t.Parallel()

			request, err := controller.buildDrawGenerationRequest(t.Context(), meta, prompt, "system")
			if err != nil {
				t.Fatalf("buildDrawGenerationRequest() error = %v", err)
			}

			if request.edit != nil {
				t.Fatalf("keyword-only request edit = %#v, want fresh generation", request.edit)
			}
		})
	}
}

func TestDrawStateWithoutImageBytesIsNotEditEvidence(t *testing.T) {
	t.Parallel()

	controller := Controller{Deps: Deps{
		Logger:  slog.New(slog.DiscardHandler),
		Runtime: &drawTestRuntime{},
		DrawStates: fixedDrawStateRepository{
			state: &ImageState{Prompt: stateTestOldPrompt, Image: types.ImageDownloadResult{MIMEType: testImageMimePng}, EditCount: 2},
			ok:    true,
		},
	}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}

	request, err := controller.buildDrawGenerationRequest(t.Context(), meta, "이 이미지를 변경해줘", "system")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequest() error = %v", err)
	}

	if request.edit != nil {
		t.Fatalf("metadata-only draw state edit = %#v, want fresh generation", request.edit)
	}
}

func TestOversizedDrawStateIsRejectedBeforeEditRequestCopy(t *testing.T) {
	controller := Controller{Deps: Deps{
		Logger:  slog.New(slog.DiscardHandler),
		Runtime: &drawTestRuntime{},
		DrawStates: fixedDrawStateRepository{
			state: &ImageState{
				Prompt: stateTestOldPrompt,
				Image: types.ImageDownloadResult{
					Data:     make([]byte, media.MaxImageBytes+1),
					MIMEType: testImageMimePng,
				},
				EditCount: 2,
			},
			ok: true,
		},
	}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}

	request, err := controller.buildDrawGenerationRequest(t.Context(), meta, "밝게 바꿔줘", "system")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequest() error = %v", err)
	}

	if request.edit != nil {
		t.Fatalf("oversized state edit = %#v, want fresh generation", request.edit)
	}
}

func TestThreadDrawStateWithImageBytesIsEditEvidence(t *testing.T) {
	t.Parallel()

	controller := Controller{Deps: Deps{
		Logger:  slog.New(slog.DiscardHandler),
		Runtime: &drawTestRuntime{},
		DrawStates: fixedDrawStateRepository{
			state: &ImageState{
				Prompt:    stateTestOldPrompt,
				Image:     types.ImageDownloadResult{Data: []byte("image-bytes"), MIMEType: testImageMimePng},
				EditCount: 2,
			},
			ok: true,
		},
	}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}

	request, err := controller.buildDrawGenerationRequest(t.Context(), meta, "밝게 바꿔줘", "system")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequest() error = %v", err)
	}

	if request.edit == nil {
		t.Fatal("thread draw state with image bytes produced a fresh generation, want edit")
	}
}
