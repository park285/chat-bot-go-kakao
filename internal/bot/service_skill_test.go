package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"
)

type stubSkillPromptCatalog struct {
	prompt string
	calls  int
}

func (catalog *stubSkillPromptCatalog) DeveloperPrompt() string {
	catalog.calls++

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
		Options{SkillPrompts: &stubSkillPromptCatalog{prompt: installedSkills}},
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

	if got := snapshotSkillDeveloperPrompt(nil); got != "" {
		t.Fatalf("snapshotSkillDeveloperPrompt(nil) = %q, want empty", got)
	}

	if got := skillDeveloperPrompt(nil); got != "" {
		t.Fatalf("skillDeveloperPrompt(nil) = %q, want empty", got)
	}

	if got := skillDeveloperPrompt(&Service{}); got != "" {
		t.Fatalf("skillDeveloperPrompt(empty service) = %q, want empty", got)
	}
}

func TestSkillDeveloperPromptSnapshotsCatalogAtServiceInitialization(t *testing.T) {
	t.Parallel()

	catalog := &stubSkillPromptCatalog{prompt: "  initial skill prompt  "}
	service := &Service{serviceFeatureDeps: newServiceFeatureDeps(&Options{SkillPrompts: catalog})}

	if catalog.calls != 1 {
		t.Fatalf("DeveloperPrompt() calls after initialization = %d, want 1", catalog.calls)
	}

	catalog.prompt = "changed skill prompt"

	for range 2 {
		if got := skillDeveloperPrompt(service); got != "initial skill prompt" {
			t.Fatalf("skillDeveloperPrompt() = %q, want initialization snapshot", got)
		}
	}

	if catalog.calls != 1 {
		t.Fatalf("DeveloperPrompt() calls after repeated reads = %d, want 1", catalog.calls)
	}
}
