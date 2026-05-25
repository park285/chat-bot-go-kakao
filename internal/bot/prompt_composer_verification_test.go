package bot

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestPromptComposerValidationCauseReturnsWrappedGuardError(t *testing.T) {
	t.Parallel()

	composer := newPromptComposer(testPrompts(t), nil, pairGuard{first: testBetaModel, second: testHello}, nil)

	_, err := composer.Compose(
		session.Session{},
		[]MemoryHit{{ID: "m1", Score: 0.8}},
		[]MemoryRecord{{ID: "m1", Title: "Title", Summary: testBetaModel}},
		testHello,
	)
	if err == nil {
		t.Fatal("Compose() error = nil, want wrapped validation error")
	}

	if composer.ValidationCause(err) == nil {
		t.Fatalf("validationCause(%v) = nil, want wrapped cause", err)
	}
}

func TestPromptComposerValidationCauseIgnoresNonValidationError(t *testing.T) {
	t.Parallel()

	composer := newPromptComposer(testPrompts(t), nil, allowGuard{}, nil)

	if cause := composer.ValidationCause(errors.New("boom")); cause != nil {
		t.Fatalf("validationCause(non-validation) = %v, want nil", cause)
	}
}

func TestPromptComposerBuildMessagesReturnsTemplateError(t *testing.T) {
	t.Parallel()

	badPrompts, err := prompt.NewStoreFromYAML(`
bot:
  memory:
    header: "memory header"
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	composer := newPromptComposer(badPrompts, nil, allowGuard{}, nil)

	_, err = composer.Compose(session.Session{}, nil, nil, testHello)
	if err == nil {
		t.Fatal("Compose() error = nil, want template error")
	}
}
