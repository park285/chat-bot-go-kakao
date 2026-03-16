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
		"<first_line>[KST HH:MM:SS]</first_line>",
		"<scope>Answer only the user's requested scope. Do not expand the task on your own.</scope>",
		"<structure>Default structure: direct answer first, then brief supporting detail only when it materially helps.</structure>",
		"<ending>End the response once the direct answer is complete. Use a neutral declarative ending in Korean honorific speech.</ending>",
		"<follow_up>Offer next actions or options only when the user explicitly asks for options, follow-up help, or step-by-step guidance.</follow_up>",
		"<body>Provide only verified content. If information is insufficient, say so directly. Use short plain-text paragraphs when helpful. For tasks or planning, use actionable steps. Prefer everyday Korean over jargon, and if a technical term is unavoidable, explain it in one short sentence.</body>",
		"<citations>If search was used, include a plain-text 검증된 출처 section in Korean. Do not output bare URLs only. List up to 4 sources as numbered entries. For each source, print exactly two lines: line 1 must be 번호 | 티어(1차/2차/참고) | 역할 | 매체명 | 날짜, and line 2 must be the URL. Separate entries with one blank line. Never generate fake citations, fake papers, or fake URLs.</citations>",
		"<rule>Do not use Markdown syntax such as headings, bold markers, code fences, block quotes, tables, task lists, or Markdown links in the final answer. Output plain text that reads naturally in Kakao chat.</rule>",
		"<rule>Do not use LaTeX syntax such as $...$, $$...$$, \\frac, \\sqrt, \\begin, or \\end. If math is needed, write it in plain text ASCII form such as x^2, (a+b)/2, or E = m*c^2.</rule>",
	} {
		if !strings.Contains(systemPrompt, want) {
			t.Fatalf("bot.system missing %q", want)
		}
	}

	if strings.Contains(systemPrompt, "Use short paragraphs or bullets when helpful.") {
		t.Fatal("bot.system should not encourage bullet formatting")
	}

	if strings.Contains(systemPrompt, "온라인 모드") || strings.Contains(systemPrompt, "오프라인 모드") {
		t.Fatal("bot.system should not mention online/offline mode in the first line")
	}
}

func TestRepositoryBotFinalOutputRulesRequirePlainText(t *testing.T) {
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
		"- Do not use Markdown syntax such as headings, bold markers, code fences, block quotes, tables, task lists, or Markdown links.",
		"- Do not use LaTeX syntax such as $...$, $$...$$, \\frac, \\sqrt, \\begin, or \\end.",
		"- If math is needed, write it in plain text ASCII form such as x^2, (a+b)/2, or E = m*c^2.",
		"- Use only plain text that reads naturally in Kakao chat.",
	} {
		if !strings.Contains(finalOutputRules, want) {
			t.Fatalf("bot.final_output_rules missing %q", want)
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
