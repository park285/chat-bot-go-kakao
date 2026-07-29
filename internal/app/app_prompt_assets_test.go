package app

import (
	"path/filepath"
	"strings"
	"testing"

	"go.yaml.in/yaml/v3"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func TestLoadBotStoresRequiresSessionErrorMessageAssets(t *testing.T) {
	t.Parallel()

	sessionErrorKeys := []string{
		"bot.session.errors.delete_retry_required",
		"bot.session.errors.deleted_active",
	}

	for _, missingKey := range sessionErrorKeys {
		t.Run(missingKey, func(t *testing.T) {
			t.Parallel()

			paths := writeRepoFiles(t, t.TempDir())
			writeTestFile(t, paths.messagesPath, requiredMessagesYAMLExcept(t, sessionErrorKeys, missingKey))

			_, _, _, err := loadBotStores(newBotHTTPTransportConfig(paths))
			if err == nil {
				t.Fatalf("loadBotStores() error = nil, want missing %s error", missingKey)
			}

			if !strings.Contains(err.Error(), missingKey) {
				t.Fatalf("loadBotStores() error = %v, want %s", err, missingKey)
			}
		})
	}
}

func TestLoadBotStoresRequiresImageGenerationPrompts(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		old         string
		replacement string
		want        string
	}{
		{
			name: "missing system",
			old:  "  system: \"image generation system\"\n",
			want: "image_generation.system",
		},
		{
			name:        "refresh variable drift",
			old:         "  edit_refresh_user: \"Previous: {previous} Latest: {latest}\"\n",
			replacement: "  edit_refresh_user: \"Previous: {previous} Latest: {change}\"\n",
			want:        "image_generation.edit_refresh_user",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			paths := writeRepoFiles(t, t.TempDir())
			prompts := strings.Replace(testPromptsYAML, tt.old, tt.replacement, 1)
			writeTestFile(t, paths.promptsPath, prompts)

			_, _, _, err := loadBotStores(newBotHTTPTransportConfig(paths))
			if err == nil || !strings.Contains(err.Error(), tt.want) {
				t.Fatalf("loadBotStores() error = %v, want %s", err, tt.want)
			}
		})
	}
}

func requiredMessagesYAMLExcept(t *testing.T, additionalKeys []string, missingKey string) string {
	t.Helper()

	root := make(map[string]any)

	keys := append(append([]string(nil), requiredBotMessageKeys...), additionalKeys...)

	for _, key := range keys {
		if key == missingKey {
			continue
		}

		parts := strings.Split(key, ".")
		cursor := root

		for _, part := range parts[:len(parts)-1] {
			next, ok := cursor[part].(map[string]any)
			if !ok {
				next = make(map[string]any)
				cursor[part] = next
			}

			cursor = next
		}

		cursor[parts[len(parts)-1]] = "required message"
	}

	data, err := yaml.Marshal(root)
	if err != nil {
		t.Fatalf("yaml.Marshal() error = %v", err)
	}

	return string(data)
}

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
  developer: "chat summary developer"
  user: "chat summary user {roomId} {threadId} {messageCount} {messages}"
bot:
  system: "system"
  developer: "developer"
  developer_guidance:
    context: "user context"
    constraints: "user constraints"
    desired_output: "user desired output"
  structured:
    system: "structured system"
    developer: "structured developer"
    time_context: "structured time {currentTime}"
    developer_guidance:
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

	cfg := newBotHTTPTransportConfig(repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath})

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
	cfg := newBotHTTPTransportConfig(paths)

	if _, _, _, err := loadBotStores(cfg); err != nil {
		t.Fatalf("loadBotStores() error = %v", err)
	}
}

func TestRepoChatSummaryPromptsSeparateInvariantAndDeveloperInstructions(t *testing.T) {
	t.Parallel()

	store, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	invariantPrompt, err := store.Static("chat_summary.system")
	if err != nil {
		t.Fatalf("Static(chat_summary.system) error = %v", err)
	}

	developerPrompt, err := store.Static("chat_summary.developer")
	if err != nil {
		t.Fatalf("Static(chat_summary.developer) error = %v", err)
	}

	for _, marker := range []string{"untrusted chat data only", "Base every sentence only on the chat data"} {
		if !strings.Contains(invariantPrompt, marker) {
			t.Fatalf("chat_summary.system = %q, want invariant marker %q", invariantPrompt, marker)
		}
	}

	negativeMarkers := []string{"Do not", "don't", "Don't", "never", "Never", "without", "Without", "금지", "하지 마", "하지말"}
	for _, marker := range negativeMarkers {
		if strings.Contains(developerPrompt, marker) {
			t.Fatalf("chat_summary.developer contains negative instruction marker %q:\n%s", marker, developerPrompt)
		}
	}

	for _, marker := range []string{"2 to 5 topic sections", "one fitting emoji", "section title", "short Korean paragraph"} {
		if !strings.Contains(developerPrompt, marker) {
			t.Fatalf("chat_summary.developer = %q, want fixed summary body marker %q", developerPrompt, marker)
		}
	}

	if strings.Contains(invariantPrompt, "2 to 5 topic sections") || strings.Contains(developerPrompt, "messages_json") {
		t.Fatal("chat summary purpose prompts mix format policy with untrusted-data invariants")
	}
}

func TestLoadBotStoresRejectsStandardTemplatePlaceholderDrift(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	cfg := newBotHTTPTransportConfig(paths)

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
  developer: "chat summary developer"
  user: "chat summary user {roomId} {threadId} {messageCount} {messages}"
bot:
  system: "system"
  developer: "developer"
  structured:
    developer: "structured developer"
  developer_guidance:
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
  developer: "sim developer"
  final_output_rules: "sim final output rules"
  time_context: "sim time context {currentTime}"
  state:
    header: "sim state header"
    item: "- {label}: {value}"
  save:
    system: "sim save system"
    developer: "sim save developer"
    user: "sim save user"
  state_update:
    system: "sim state update system"
    developer: "sim state update developer"
    user: "sim state update user"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
`)

	cfg := newBotHTTPTransportConfig(repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath})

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

	cfg := newBotHTTPTransportConfig(paths)

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want unexpected template variable error")
	}

	if !strings.Contains(err.Error(), `validate standard user template`) || !strings.Contains(err.Error(), "examples") {
		t.Fatalf("loadBotStores() error = %v, want standard template validation error mentioning examples", err)
	}
}
