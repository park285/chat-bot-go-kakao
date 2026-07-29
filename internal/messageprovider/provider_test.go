package messageprovider

import (
	"os"
	"path/filepath"
	"reflect"
	"strings"
	"testing"
)

func TestProviderGet(t *testing.T) {
	t.Parallel()

	provider, err := NewFromYAML(`
bot:
  usage: "Use {command} here"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	got := provider.Get("bot.usage", P("command", "!ask"))
	if got != "Use !ask here" {
		t.Fatalf("Get() = %q", got)
	}
}

func TestProviderRequire(t *testing.T) {
	t.Parallel()

	provider, err := NewFromYAML("bot:\n  usage: \"ok\"\n")
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	if err := provider.Require("bot.usage"); err != nil {
		t.Fatalf("Require() error = %v", err)
	}

	if err := provider.Require("bot.missing"); err == nil {
		t.Fatal("Require() expected error for missing key")
	}
}

func TestProviderChildKeys(t *testing.T) {
	t.Parallel()

	provider, err := NewFromYAML(`
persona:
  sosuke:
    anchor: "sosuke"
  miku:
    anchor: "miku"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	keys, ok := provider.ChildKeys("persona")
	if !ok {
		t.Fatal("ChildKeys(\"persona\") ok = false, want true")
	}

	want := []string{"miku", "sosuke"}
	if !reflect.DeepEqual(keys, want) {
		t.Fatalf("ChildKeys(\"persona\") = %v, want %v", keys, want)
	}

	if keys, ok := provider.ChildKeys("persona.sosuke.anchor"); ok || keys != nil {
		t.Fatalf("ChildKeys() on scalar = (%v, %t), want (nil, false)", keys, ok)
	}
}

func TestProviderPathAndLookup(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()

	path := filepath.Join(dir, "messages.yml")
	if err := os.WriteFile(path, []byte("bot:\n  usage: \"ok\"\n"), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	provider, err := NewFromPath(path)
	if err != nil {
		t.Fatalf("NewFromPath() error = %v", err)
	}

	if got, ok := provider.LookupString("bot.usage"); !ok || got != "ok" {
		t.Fatalf("LookupString() = (%q, %v), want (%q, true)", got, ok, "ok")
	}

	if got := provider.Get("bot.missing"); got != "bot.missing" {
		t.Fatalf("Get() missing = %q, want key passthrough", got)
	}
}

func TestProviderEmptyAndNormalize(t *testing.T) {
	t.Parallel()

	provider, err := NewFromYAML("")
	if err != nil {
		t.Fatalf("NewFromYAML(empty) error = %v", err)
	}

	if err := provider.Require(); err != nil {
		t.Fatalf("Require() empty keys error = %v", err)
	}

	var nilProvider *Provider

	if _, ok := nilProvider.LookupString("bot.usage"); ok {
		t.Fatal("LookupString() nil provider ok = true, want false")
	}

	normalized := normalizeYAMLValue(map[any]any{
		"outer": map[any]any{
			"inner": []any{"a", 2},
		},
	})

	got, ok := normalized.(map[string]any)
	if !ok {
		t.Fatalf("normalizeYAMLValue() type = %T, want map[string]any", normalized)
	}

	want := map[string]any{
		"outer": map[string]any{
			"inner": []any{"a", 2},
		},
	}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeYAMLValue() = %#v, want %#v", got, want)
	}
}

func TestNewFromPathWrapsYAMLError(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()

	path := filepath.Join(dir, "broken.yml")
	if err := os.WriteFile(path, []byte("bot: ["), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	_, err := NewFromPath(path)
	if err == nil || !strings.Contains(err.Error(), "load message templates from path") {
		t.Fatalf("NewFromPath() error = %v, want wrapped context", err)
	}
}
