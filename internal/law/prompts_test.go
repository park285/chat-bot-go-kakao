package law

import (
	"bytes"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestLoadPromptsForConfigUsesConfiguredPromptDirectory(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	promptsPath := filepath.Join(dir, "prompts.yml")
	writePromptFile(t, filepath.Join(dir, "prompts.law.yml"), completeLawPrompts())

	bundle, err := LoadPromptsForConfig(&config.Config{
		PromptsPath:              promptsPath,
		LawBotBeopmangURL:        "https://law.example",
		PromptsStructuredOutputs: true,
	})
	if err != nil {
		t.Fatalf("LoadPromptsForConfig() error = %v", err)
	}

	if bundle.System != "system" || bundle.Developer != "developer" || bundle.NoResults != "no results" {
		t.Fatalf("LoadPromptsForConfig() = %#v, want configured prompt bundle", bundle)
	}
}

func TestLoadPromptsForConfigDoesNotSearchWorkingDirectory(t *testing.T) {
	dir := t.TempDir()
	writePromptFile(t, filepath.Join(dir, "configs", "prompts.law.yml"), completeLawPrompts())
	t.Chdir(dir)

	bundle, err := LoadPromptsForConfig(&config.Config{PromptsPath: filepath.Join(t.TempDir(), "prompts.yml")})
	if err != nil {
		t.Fatalf("LoadPromptsForConfig() error = %v", err)
	}

	if bundle != (PromptBundle{}) {
		t.Fatalf("LoadPromptsForConfig() = %#v, want no CWD-relative fallback", bundle)
	}
}

func TestLoadPromptsForConfigValidatesRequiredFields(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	writePromptFile(t, filepath.Join(dir, "prompts.law.yml"), "law:\n  system: system\n")

	_, err := LoadPromptsForConfig(&config.Config{
		PromptsPath:       filepath.Join(dir, "prompts.yml"),
		LawBotBeopmangURL: "https://law.example",
	})
	if err == nil || !strings.Contains(err.Error(), "developer") {
		t.Fatalf("LoadPromptsForConfig() error = %v, want missing developer", err)
	}
}

func TestLoadPromptsReadAndParseFailuresLogWarnings(t *testing.T) {
	t.Run("read", func(t *testing.T) {
		buf := capturePromptLogger(t)
		bundle := loadPrompts(filepath.Join(t.TempDir(), "missing.yml"))

		if bundle != (PromptBundle{}) {
			t.Fatalf("loadPrompts() = %#v, want empty bundle", bundle)
		}

		requirePromptLogEvent(t, buf, "law_prompts_read_failed")
	})

	t.Run("parse", func(t *testing.T) {
		buf := capturePromptLogger(t)
		path := filepath.Join(t.TempDir(), "prompts.law.yml")
		writePromptFile(t, path, "law: [")

		bundle := loadPrompts(path)
		if bundle != (PromptBundle{}) {
			t.Fatalf("loadPrompts() = %#v, want empty bundle", bundle)
		}

		requirePromptLogEvent(t, buf, "law_prompts_parse_failed")
	})
}

func writePromptFile(t *testing.T, path, body string) {
	t.Helper()

	if err := os.MkdirAll(filepath.Dir(path), 0o750); err != nil {
		t.Fatalf("MkdirAll(%q) error = %v", filepath.Dir(path), err)
	}

	if err := os.WriteFile(path, []byte(body), 0o600); err != nil {
		t.Fatalf("WriteFile(%q) error = %v", path, err)
	}
}

func completeLawPrompts() string {
	return `law:
  system: system
  developer: developer
  structured_system: structured
  keyword_system: keyword system
  keyword_extraction: keyword extraction
  followup_developer: followup
  no_results: no results
`
}

func capturePromptLogger(t *testing.T) *bytes.Buffer {
	t.Helper()

	var buf bytes.Buffer

	previous := slog.Default()

	slog.SetDefault(slog.New(slog.NewJSONHandler(&buf, nil)))
	t.Cleanup(func() { slog.SetDefault(previous) })

	return &buf
}

func requirePromptLogEvent(t *testing.T, buf *bytes.Buffer, event string) {
	t.Helper()

	for _, entry := range testutil.DecodeJSONLogLines(t, buf.String()) {
		if entry["msg"] == event && entry["level"] == "WARN" && entry["error"] != nil {
			return
		}
	}

	t.Fatalf("event %q not logged; log=%q", event, buf.String())
}
