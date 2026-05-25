package draw

import (
	"errors"
	"testing"
	"time"
)

func TestChainedEditUnsupportedDoesNotGenerateFallback(t *testing.T) {
	primary := &controllableImageCreator{result: newTestResult()}
	chain := NewChainedImageCreator(primary, nil, time.Second, 100*time.Millisecond, noopLogger())

	_, err := chain.GenerateImageEdit(t.Context(), &DrawImageEditRequest{
		Prompt:    testActionEdit,
		BaseImage: DrawImageBlob{Data: []byte("base"), MIMEType: testImageMimePng},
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
	ctrl := NewController(Dependencies{ImageCreator: creator})

	_, err := ctrl.GenerateDrawImage(t.Context(), NewGenerationRequestForEdit(&DrawImageEditRequest{
		Prompt:    testActionEdit,
		BaseImage: DrawImageBlob{Data: []byte("base"), MIMEType: testImageMimePng},
	}))
	if !errors.Is(err, ErrImageEditUnsupported) {
		t.Fatalf("generateDrawImage() error = %v, want ErrImageEditUnsupported", err)
	}

	if creator.calls != 0 {
		t.Fatalf("creator.calls = %d, want 0", creator.calls)
	}
}
