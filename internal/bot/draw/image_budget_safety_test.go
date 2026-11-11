package draw

import (
	"errors"
	"testing"
)

func TestCB02ImageSafetyRefusalIsTerminal_563d298b(t *testing.T) {
	primary := &controllableImageCreator{err: ErrImageGenerationRefused}

	creator := NewBudgetedImageCreator(primary, 0, 0)

	_, err := creator.GenerateImage(t.Context(), "prompt", "system")
	if !errors.Is(err, ErrImageGenerationRefused) {
		t.Fatalf("error = %v, want ErrImageGenerationRefused", err)
	}

	if primary.calls != 1 {
		t.Fatalf("primary calls = %d, want 1", primary.calls)
	}
}
