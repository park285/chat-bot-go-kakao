package draw

import (
	"context"
	"testing"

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

func TestDrawEditIntentIgnoresPromptKeywordsWithoutImageEvidence(t *testing.T) {
	t.Parallel()

	controller := Controller{Deps: Deps{Runtime: &drawTestRuntime{}}}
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

			request, err := controller.buildDrawGenerationRequestForTest(t.Context(), meta, prompt, "system")
			if err != nil {
				t.Fatalf("buildDrawGenerationRequestForTest() error = %v", err)
			}

			if request.Edit() != nil {
				t.Fatalf("keyword-only request edit = %#v, want fresh generation", request.Edit())
			}
		})
	}
}

func TestDrawStateWithoutImageBytesIsNotEditEvidence(t *testing.T) {
	t.Parallel()

	controller := Controller{Deps: Deps{
		Runtime: &drawTestRuntime{},
		DrawStates: fixedDrawStateRepository{
			state: &ImageState{Prompt: stateTestOldPrompt, Image: DrawImageBlob{MIMEType: testImageMimePng}, EditCount: 2},
			ok:    true,
		},
	}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}

	request, err := controller.buildDrawGenerationRequestForTest(t.Context(), meta, "이 이미지를 변경해줘", "system")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequestForTest() error = %v", err)
	}

	if request.Edit() != nil {
		t.Fatalf("metadata-only draw state edit = %#v, want fresh generation", request.Edit())
	}
}

func TestOversizedDrawStateIsRejectedBeforeEditRequestCopy(t *testing.T) {
	controller := Controller{Deps: Deps{
		Runtime: &drawTestRuntime{},
		DrawStates: fixedDrawStateRepository{
			state: &ImageState{
				Prompt: stateTestOldPrompt,
				Image: DrawImageBlob{
					Data:     make([]byte, drawStateMaxImageBytes+1),
					MIMEType: testImageMimePng,
				},
				EditCount: 2,
			},
			ok: true,
		},
	}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}

	request, err := controller.buildDrawGenerationRequestForTest(t.Context(), meta, "밝게 바꿔줘", "system")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequestForTest() error = %v", err)
	}

	if request.Edit() != nil {
		t.Fatalf("oversized state edit = %#v, want fresh generation", request.Edit())
	}
}

func TestThreadDrawStateWithImageBytesIsEditEvidence(t *testing.T) {
	t.Parallel()

	controller := Controller{Deps: Deps{
		Runtime: &drawTestRuntime{},
		DrawStates: fixedDrawStateRepository{
			state: &ImageState{
				Prompt:    stateTestOldPrompt,
				Image:     DrawImageBlob{Data: []byte("image-bytes"), MIMEType: testImageMimePng},
				EditCount: 2,
			},
			ok: true,
		},
	}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}

	request, err := controller.buildDrawGenerationRequestForTest(t.Context(), meta, "밝게 바꿔줘", "system")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequestForTest() error = %v", err)
	}

	if request.Edit() == nil {
		t.Fatal("thread draw state with image bytes produced a fresh generation, want edit")
	}
}
