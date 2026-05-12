package bot

import (
	"errors"
	"testing"
	"time"
)

func testChainedEditUnsupportedDoesNotGenerateFallback(t *testing.T) {
	t.Helper()

	primary := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, nil, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImageEdit(t.Context(), &DrawImageEditRequest{
		Prompt:    "edit",
		BaseImage: DrawImageBlob{Data: []byte("base"), MIMEType: "image/png"},
	})
	if !errors.Is(err, ErrImageEditUnsupported) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrImageEditUnsupported", err)
	}

	if primary.calls != 0 {
		t.Errorf("primary.calls = %d, want 0", primary.calls)
	}
}

func TestDrawControllerGenerateDrawImage_EditRequestRequiresEditor(t *testing.T) {
	t.Parallel()

	creator := &controllableImageCreator{result: newTestResult()}
	svc := &Service{serviceFeatureDeps: &serviceFeatureDeps{imageCreator: creator}}

	_, err := (drawController{svc}).generateDrawImage(t.Context(), drawGenerationRequest{
		edit: &DrawImageEditRequest{
			Prompt:    "edit",
			BaseImage: DrawImageBlob{Data: []byte("base"), MIMEType: "image/png"},
		},
	})
	if !errors.Is(err, ErrImageEditUnsupported) {
		t.Fatalf("generateDrawImage() error = %v, want ErrImageEditUnsupported", err)
	}

	if creator.calls != 0 {
		t.Fatalf("creator.calls = %d, want 0", creator.calls)
	}
}
