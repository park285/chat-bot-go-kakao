package prompt

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestStoreRender(t *testing.T) {
	t.Parallel()

	store, err := NewStoreFromYAML(`
bot:
  system: "static"
  item: "Hello {name}"
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	got, err := store.Render("bot.item", map[string]string{"name": "Alice"})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	if got != "Hello Alice" {
		t.Fatalf("Render() = %q", got)
	}
}

func TestRequireStatic(t *testing.T) {
	t.Parallel()

	store, err := NewStoreFromYAML("bot:\n  system: \"safe static\"\n")
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	if err := store.RequireStatic("bot.system"); err != nil {
		t.Fatalf("RequireStatic() error = %v", err)
	}
}

func TestFormatTemplate(t *testing.T) {
	t.Parallel()

	got, err := FormatTemplate("Hello {{name}} {user}", map[string]string{"user": "Alice"})
	if err != nil {
		t.Fatalf("FormatTemplate() error = %v", err)
	}

	if got != "Hello {name} Alice" {
		t.Fatalf("FormatTemplate() = %q, want %q", got, "Hello {name} Alice")
	}

	if _, err := FormatTemplate("{missing}", map[string]string{}); err == nil {
		t.Fatal("FormatTemplate() missing key error = nil")
	}

	if _, err := FormatTemplate("{name", map[string]string{"name": "Alice"}); err == nil {
		t.Fatal("FormatTemplate() missing closing brace error = nil")
	}

	if _, err := FormatTemplate("name}", map[string]string{}); err == nil {
		t.Fatal("FormatTemplate() unexpected closing brace error = nil")
	}
}

func TestValidateSystemStatic(t *testing.T) {
	t.Parallel()

	if err := ValidateSystemStatic("bot.system", "plain text {{ok}}"); err != nil {
		t.Fatalf("ValidateSystemStatic() error = %v", err)
	}

	if err := ValidateSystemStatic("bot.system", "contains {name}"); err == nil || !strings.Contains(err.Error(), "must not contain template variables") {
		t.Fatalf("ValidateSystemStatic() error = %v, want template variable error", err)
	}

	if err := ValidateSystemStatic("bot.system", "broken }"); err == nil || !strings.Contains(err.Error(), "invalid system prompt template syntax") {
		t.Fatalf("ValidateSystemStatic() error = %v, want syntax error", err)
	}
}

func TestStorePathAndRequire(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()

	path := filepath.Join(dir, "prompts.yml")
	if err := os.WriteFile(path, []byte("bot:\n  system: \"safe static\"\n  usage: \"Hello {name}\"\n"), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	value, err := store.Static("bot.usage")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	if value != "Hello {name}" {
		t.Fatalf("Static() = %q, want %q", value, "Hello {name}")
	}

	if err := store.Require("bot.usage"); err != nil {
		t.Fatalf("Require() error = %v", err)
	}

	if err := store.Require("bot.missing"); err == nil {
		t.Fatal("Require() missing key error = nil")
	}
}

func TestStoreStaticNil(t *testing.T) {
	t.Parallel()

	var store *Store
	if _, err := store.Static("bot.system"); err == nil {
		t.Fatal("Static() nil store error = nil")
	}
}

func TestStoreErrorContexts(t *testing.T) {
	t.Parallel()

	store, err := NewStoreFromYAML("bot:\n  system: \"unsafe {name}\"\n  usage: \"Hello {name}\"\n")
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	if _, err := store.Render("bot.missing", map[string]string{"name": "Alice"}); err == nil || !strings.Contains(err.Error(), `load prompt template "bot.missing"`) {
		t.Fatalf("Render() missing key error = %v", err)
	}

	if _, err := store.Render("bot.usage", map[string]string{}); err == nil || !strings.Contains(err.Error(), `render prompt template "bot.usage"`) {
		t.Fatalf("Render() format error = %v", err)
	}

	if err := store.RequireStatic("bot.system"); err == nil || !strings.Contains(err.Error(), `validate static prompt "bot.system"`) {
		t.Fatalf("RequireStatic() error = %v", err)
	}

	if err := store.Require("bot.missing"); err == nil || !strings.Contains(err.Error(), `require prompt "bot.missing"`) {
		t.Fatalf("Require() error = %v", err)
	}
}

func TestRepositoryBotSystemPromptIncludesPositiveResponseContract(t *testing.T) {
	t.Parallel()

	path := filepath.Join("..", "..", "configs", "prompts.ko.yml")

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	systemPrompt, err := store.Static("bot.system")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	for _, want := range []string{
		"You are 카푸봇",
		"First line: [KST HH:MM:SS]",
		"Stay within the user's requested scope. End once the direct answer is complete.",
		"direct answer first, then brief supporting detail only when it materially helps",
		"End once the direct answer is complete.",
		"ALWAYS write math in plain ASCII notation.",
		"For section labels in KakaoTalk, use short label lines or bold text.",
		"If you use bold, keep the bold span short and self-contained.",
		"If a Korean particle or suffix would immediately follow bold text, insert a space or rewrite the sentence so the bold span ends cleanly.",
		"Search first, answer second.",
		"Only state facts, URLs, numbers, or dates that appear in search results or are verifiably established knowledge.",
	} {
		if !strings.Contains(systemPrompt, want) {
			t.Fatalf("bot.system missing %q", want)
		}
	}

	for _, banned := range []string{
		"KakaoTalk renders raw text only",
		"ALWAYS write every response in plain text.",
		"Markdown and LaTeX break visually.",
		"Avoid Markdown heading syntax",
		"prefer ## headings",
		"### headings",
	} {
		if strings.Contains(systemPrompt, banned) {
			t.Fatalf("bot.system should not contain %q", banned)
		}
	}

	if strings.Contains(systemPrompt, "Use short paragraphs or bullets when helpful.") {
		t.Fatal("bot.system should not encourage bullet formatting")
	}

	if strings.Contains(systemPrompt, "온라인 모드") || strings.Contains(systemPrompt, "오프라인 모드") {
		t.Fatal("bot.system should not mention online/offline mode in the first line")
	}
}

func TestRepositoryBotFinalOutputRulesDropPlainTextAndMarkdownBan(t *testing.T) {
	t.Parallel()

	path := filepath.Join("..", "..", "configs", "prompts.ko.yml")

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	finalOutputRules, err := store.Static("bot.final_output_rules")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	for _, want := range []string{
		"- Write the final answer in Korean using consistent polite honorific speech (-습니다 / -세요 style) only.",
		"- MUST write all math in plain ASCII (e.g. x^2, sqrt(2), (a+b)/c). Do not use LaTeX (\\frac, \\sqrt, $$...$$).",
		"- Keep code, commands, package names, API paths, and quoted source text in their original form.",
	} {
		if !strings.Contains(finalOutputRules, want) {
			t.Fatalf("bot.final_output_rules missing %q", want)
		}
	}

	for _, banned := range []string{
		"plain text only",
		"Markdown (**, ##, ```) are strictly forbidden",
	} {
		if strings.Contains(finalOutputRules, banned) {
			t.Fatalf("bot.final_output_rules should not contain %q", banned)
		}
	}
}

func TestRepositorySimSystemPromptRequiresKakaoHeadingSyntax(t *testing.T) {
	t.Parallel()

	path := filepath.Join("..", "..", "configs", "prompts.ko.yml")

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	systemPrompt, err := store.Static("sim.system")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	for _, want := range []string{
		"You are running a Korean-language world simulation.",
		"For section labels in KakaoTalk, use short label lines or bold text.",
		"If you use bold, keep the bold span short and self-contained.",
		"If a Korean particle or suffix would immediately follow bold text, insert a space or rewrite the sentence so the bold span ends cleanly.",
		"Stay within the simulated world.",
	} {
		if !strings.Contains(systemPrompt, want) {
			t.Fatalf("sim.system missing %q", want)
		}
	}

	for _, banned := range []string{
		"Avoid Markdown heading syntax",
		"prefer ## headings",
		"### headings",
		"##현재 상태",
	} {
		if strings.Contains(systemPrompt, banned) {
			t.Fatalf("sim.system should not contain %q", banned)
		}
	}
}

func TestRepositoryBotTimeContextPromptExists(t *testing.T) {
	t.Parallel()

	path := filepath.Join("..", "..", "configs", "prompts.ko.yml")

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	rendered, err := store.Render("bot.time_context", map[string]string{"currentTime": "18:11:18"})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	for _, want := range []string{
		"The authoritative current server time in KST is 18:11:18.",
		"If you include a first-line timestamp, use exactly [KST 18:11:18].",
	} {
		if !strings.Contains(rendered, want) {
			t.Fatalf("bot.time_context missing %q", want)
		}
	}
}
