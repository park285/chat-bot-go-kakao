package bot

import (
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestRenderPromptBlockLines(t *testing.T) {
	t.Parallel()

	composer := newPromptComposer(testPrompts(t), nil, allowGuard{}, nil)

	block := promptcomposer.NewTestPromptMemoryBlock("bot.memory.item", "bot.memory.item_with_body", testPersonalHits(), testPersonalRecords())

	lines, err := composer.RenderPromptBlockLines(&block)
	if err != nil {
		t.Fatalf("renderPromptBlockLines() error = %v", err)
	}

	want := []string{
		"- [m1] score=0.91 importance=0.70 date=2026-03-10 | Title 1 | Summary 1 []",
		"- [m2] score=0.87 importance=0.90 date=2026-03-11 | Title 2 | Summary 2 | Body 2 []",
	}
	if !slices.Equal(lines, want) {
		t.Fatalf("renderPromptBlockLines() = %#v, want %#v", lines, want)
	}
}

func TestPromptComposerWithUserTemplateStoreKeepsLatestUserMessageRaw(t *testing.T) {
	t.Parallel()

	prompts, err := prompt.NewStoreFromYAML(`
bot:
  system: "system"
  final_output_rules: "rules"
  time_context: "time {currentTime}"
  user:
    examples: "<examples>example block</examples>"
    context: "context block"
    constraints: "constraints block"
    desired_output: "desired output block"
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	dir := t.TempDir()

	templatePath := filepath.Join(dir, "standard.tmpl")
	if writeErr := os.WriteFile(templatePath, []byte("<task>\n{task}\n</task>\n<context>\n{context}\n</context>\n"), 0o600); writeErr != nil {
		t.Fatalf("WriteFile() error = %v", writeErr)
	}

	userTemplates, err := prompt.NewUserTemplateStore(dir)
	if err != nil {
		t.Fatalf("NewUserTemplateStore() error = %v", err)
	}

	composer := newPromptComposer(prompts, userTemplates, allowGuard{}, nil)

	messages, err := composer.Compose(session.Session{}, nil, nil, "이게 뭐야?")
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	last := messages[len(messages)-1]
	if last.Role != messageRoleUser || last.Content != "이게 뭐야?" {
		t.Fatalf("last message = %#v, want raw user question", last)
	}

	joined := strings.Join(messageContents(messages), "\n")

	for _, marker := range []string{"<task>", "</task>", "<context>", "</context>", "<constraints>", "<desired_output>"} {
		if strings.Contains(joined, marker) {
			t.Fatalf("messages contain template marker %q: %#v", marker, messages)
		}
	}

	if !containsSystemPromptMessage(messages, "context block") ||
		!containsSystemPromptMessage(messages, "constraints block") ||
		!containsSystemPromptMessage(messages, "desired output block") {
		t.Fatalf("messages = %#v, want answer guidance as system context", messages)
	}
}

func messageContents(messages []cliproxy.Message) []string {
	contents := make([]string, 0, len(messages))
	for _, message := range messages {
		contents = append(contents, message.Content)
	}

	return contents
}

func containsSystemPromptMessage(messages []cliproxy.Message, content string) bool {
	for _, message := range messages {
		if message.Role == messageRoleSystem && strings.Contains(message.Content, content) {
			return true
		}
	}

	return false
}
