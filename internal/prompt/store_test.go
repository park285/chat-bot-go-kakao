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
	if err := os.WriteFile(path, []byte("bot:\n  system: \"safe static\"\n  usage: \"Hello {name}\"\n"), 0o644); err != nil {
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
		"<scope>Answer only the user's requested scope. Do not expand the task on your own.</scope>",
		"<structure>Default structure: direct answer first, then brief supporting detail only when it materially helps.</structure>",
		"<ending>End the response once the direct answer is complete. Use a neutral declarative ending in Korean honorific speech.</ending>",
		"<follow_up>Offer next actions or options only when the user explicitly asks for options, follow-up help, or step-by-step guidance.</follow_up>",
	} {
		if !strings.Contains(systemPrompt, want) {
			t.Fatalf("bot.system missing %q", want)
		}
	}
}
