package draw

import (
	"errors"
	"log/slog"
	"testing"
)

func TestGenerateDrawImageDirectPaths(t *testing.T) {
	creator := &controllableImageCreator{result: newTestResult()}
	ctrl := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), ImageCreator: creator}}
	got, err := ctrl.generateDrawImage(t.Context(), drawGenerationRequest{prompt: "p", systemInstruction: "s"})

	if err != nil || got == nil || creator.calls != 1 {
		t.Fatalf("generateDrawImage() = (%#v, %v), calls %d; want image", got, err, creator.calls)
	}

	editor := &controllableImageEditor{editResult: newTestResult()}

	ctrl = Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), ImageCreator: editor}}
	got, err = ctrl.generateDrawImage(t.Context(), drawGenerationRequest{edit: &DrawImageEditRequest{Prompt: testActionEdit}})

	if err != nil || got == nil || editor.editCalls != 1 {
		t.Fatalf("generateDrawImage(edit) = (%#v, %v), edit calls %d; want edit image", got, err, editor.editCalls)
	}

	ctrl = Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), ImageCreator: creator}}
	if _, err := ctrl.generateDrawImage(t.Context(), drawGenerationRequest{edit: &DrawImageEditRequest{Prompt: testActionEdit}}); !errors.Is(err, ErrImageEditUnsupported) {
		t.Fatalf("generateDrawImage(unsupported edit) = %v, want ErrImageEditUnsupported", err)
	}

	imageErr := errors.New("creator down")

	ctrl = Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), ImageCreator: &controllableImageCreator{err: imageErr}}}

	if _, err := ctrl.generateDrawImage(t.Context(), drawGenerationRequest{prompt: "p"}); !errors.Is(err, imageErr) {
		t.Fatalf("generateDrawImage(error) = %v, want wrapped creator error", err)
	}
}
