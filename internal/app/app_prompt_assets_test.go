package app

import (
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func TestRepoSimulationStateUpdatePromptIncludesTurnDataPlaceholders(t *testing.T) {
	store, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	value, err := store.Static("sim.state_update.user")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	for _, token := range []string{"{state}", "{prompt}", "{narrative}"} {
		if !strings.Contains(value, token) {
			t.Fatalf("sim.state_update.user = %q, want token %q", value, token)
		}
	}
}

func TestLoadBotStoresRequiresSimulationKeys(t *testing.T) {
	dir := t.TempDir()
	messagesPath := filepath.Join(dir, "messages.yml")
	promptsPath := filepath.Join(dir, "prompts.yml")

	writeTestFile(t, messagesPath, testMessagesYAML)
	writeTestFile(t, promptsPath, `
chat_summary:
  system: "chat summary system"
  user: "chat summary user {roomId} {threadId} {messageCount} {messages}"
bot:
  system: "system"
  user:
    context: "user context"
    constraints: "user constraints"
    desired_output: "user desired output"
  structured:
    system: "structured system"
    time_context: "structured time {currentTime}"
    user:
      context: "structured user context"
      constraints: "structured user constraints"
      desired_output: "structured user desired output"
  final_output_rules: "final output rules"
  time_context: "time context {currentTime}"
  memory:
    header: "header"
    item: "- [{id}] {title} | {summary}"
    item_with_body: "- [{id}] {title} | {summary} | {body}"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
`)

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath})

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want missing sim key error")
	}

	if !strings.Contains(err.Error(), "sim.system") {
		t.Fatalf("loadBotStores() error = %v, want sim.system", err)
	}
}

func TestLoadBotStores_DoesNotRequireRemovedSimLoadKeys(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	cfg := newMemoryHTTPTransportConfig(paths)

	if _, _, _, err := loadBotStores(cfg); err != nil {
		t.Fatalf("loadBotStores() error = %v", err)
	}
}

func TestRepoChatSummaryPromptUsesAffirmativeInstructions(t *testing.T) {
	t.Parallel()

	store, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	systemPrompt, err := store.Static("chat_summary.system")
	if err != nil {
		t.Fatalf("Static(chat_summary.system) error = %v", err)
	}

	negativeMarkers := []string{"Do not", "don't", "Don't", "never", "Never", "without", "Without", "금지", "하지 마", "하지말"}
	for _, marker := range negativeMarkers {
		if strings.Contains(systemPrompt, marker) {
			t.Fatalf("chat_summary.system contains negative instruction marker %q:\n%s", marker, systemPrompt)
		}
	}

	for _, marker := range []string{"2 to 5 topic sections", "one fitting emoji", "section title", "short Korean paragraph"} {
		if !strings.Contains(systemPrompt, marker) {
			t.Fatalf("chat_summary.system = %q, want fixed summary body marker %q", systemPrompt, marker)
		}
	}
}

func TestLoadBotStoresRejectsStandardTemplatePlaceholderDrift(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	cfg := newMemoryHTTPTransportConfig(paths)

	writeTestFile(t, filepath.Join(paths.userTemplatesDir, "standard.tmpl"), "{examples}\n<task>\n{task}\n</task>\n")

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want template drift error")
	}

	if !strings.Contains(err.Error(), `validate standard user template`) {
		t.Fatalf("loadBotStores() error = %v, want standard template validation error", err)
	}
}

func TestLoadBotStoresRequiresStructuredPromptKeysWhenStructuredOutputsEnabled(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	messagesPath := filepath.Join(dir, "messages.yml")
	promptsPath := filepath.Join(dir, "prompts.yml")

	writeTestFile(t, messagesPath, testMessagesYAML)
	writeTestFile(t, promptsPath, `
chat_summary:
  system: "chat summary system"
  user: "chat summary user {roomId} {threadId} {messageCount} {messages}"
bot:
  system: "system"
  user:
    context: "user context"
    constraints: "user constraints"
    desired_output: "user desired output"
  final_output_rules: "final output rules"
  time_context: "time context {currentTime}"
  memory:
    header: "header"
    item: "- [{id}] {title} | {summary}"
    item_with_body: "- [{id}] {title} | {summary} | {body}"
sim:
  system: "sim system"
  final_output_rules: "sim final output rules"
  time_context: "sim time context {currentTime}"
  state:
    header: "sim state header"
    item: "- {label}: {value}"
  save:
    system: "sim save system"
    user: "sim save user"
  state_update:
    system: "sim state update system"
    user: "sim state update user"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
`)

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath})

	cfg.PromptsStructuredOutputs = true

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want missing structured prompt key error")
	}

	if !strings.Contains(err.Error(), "bot.structured.system") {
		t.Fatalf("loadBotStores() error = %v, want bot.structured.system", err)
	}
}

func TestLoadBotStoresRejectsUnexpectedStandardUserTemplateVariable(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	writeTestFile(t, filepath.Join(paths.userTemplatesDir, "standard.tmpl"), "{examples}\n<task>\n{task}\n</task>\n\n<context>\n{context}\n</context>\n\n<constraints>\n{constraints}\n</constraints>\n\n<desired_output>\n{desired_output}\n</desired_output>\n")

	cfg := newMemoryHTTPTransportConfig(paths)

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want unexpected template variable error")
	}

	if !strings.Contains(err.Error(), `validate standard user template`) || !strings.Contains(err.Error(), "examples") {
		t.Fatalf("loadBotStores() error = %v, want standard template validation error mentioning examples", err)
	}
}
