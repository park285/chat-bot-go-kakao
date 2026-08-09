package bot

import (
	"testing"

	"github.com/park285/iris-client-go/webhook"
)

type stubSkillPromptCatalog struct {
	prompt string
}

func (catalog stubSkillPromptCatalog) DeveloperPrompt() string {
	return catalog.prompt
}

func TestInstalledSkillsAreInjectedIntoQuestionPrompt(t *testing.T) {
	t.Parallel()

	const installedSkills = "Installed skills\n\n## Skill: hololive\nDescription: Hololive lookup\nInstructions:\nUse verified Hololive sources."

	generator := &stubGenerator{reply: testActionAnswer}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		generator,
		&stubReplier{},
		allowGuard{},
		nil,
		Options{SkillPrompts: stubSkillPromptCatalog{prompt: installedSkills}},
	)

	handleIrisMessage(t.Context(), service, &webhook.Message{
		Msg:  testAskHello,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	if generator.calls != 1 {
		t.Fatalf("generator calls = %d, want 1", generator.calls)
	}

	found := 0

	for _, message := range generator.input.Messages {
		if message.Content != installedSkills {
			continue
		}

		found++

		if message.Role != "developer" || !message.CacheBreakpoint {
			t.Fatalf("skill message = %#v, want cached developer instruction", message)
		}
	}

	if found != 1 {
		t.Fatalf("installed skill message count = %d, want 1", found)
	}
}

func TestSkillDeveloperPromptHandlesMissingCatalog(t *testing.T) {
	t.Parallel()

	if got := skillDeveloperPrompt(nil); got != "" {
		t.Fatalf("skillDeveloperPrompt(nil) = %q, want empty", got)
	}

	if got := skillDeveloperPrompt(&Service{}); got != "" {
		t.Fatalf("skillDeveloperPrompt(empty service) = %q, want empty", got)
	}
}
