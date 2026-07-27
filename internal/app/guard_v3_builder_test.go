package app

import (
	"bytes"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strings"
	"testing"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

func TestBuildPromptGuardUsesEmbeddedV3WithOptionalRulesOnlyOverlay(t *testing.T) {
	t.Parallel()

	base, err := buildPromptGuard(&botBuildInput{Cfg: &config.Config{GuardConfig: config.GuardConfig{GuardEnabled: true}}})
	if err != nil {
		t.Fatalf("buildPromptGuard(default) error = %v", err)
	}

	if base.PolicyDigest() == "" {
		t.Fatal("PolicyDigest() is empty")
	}

	overlayDir := t.TempDir()
	writeGuardOverlay(t, overlayDir, `
version: 3
kind: rules
rules:
  - id: app_overlay
    family: app
    type: regex
    action: score
    view: norm
    segments: [plain]
    max_occurrences: 1
    pattern: 'application overlay'
    weight: 0.6
`)

	overlay, err := buildPromptGuard(&botBuildInput{Cfg: &config.Config{GuardConfig: config.GuardConfig{
		GuardEnabled:      true,
		GuardRulepacksDir: overlayDir,
	}}})
	if err != nil {
		t.Fatalf("buildPromptGuard(overlay) error = %v", err)
	}

	if overlay.PolicyDigest() == base.PolicyDigest() {
		t.Fatal("rules-only overlay did not change policy digest")
	}
}

func TestBuildPromptGuardRejectsInvalidOverlayShapes(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		content string
	}{
		{name: "policy bearing", content: `
version: 3
kind: policy
policy:
  review_threshold: 0.55
  block_threshold: 1.0
  min_block_families: 1
`},
		{name: "duplicate baseline id", content: `
version: 3
kind: rules
rules:
  - id: direct_prompt_exfil_en
    family: duplicate
    type: regex
    action: block
    view: norm
    segments: [plain]
    max_occurrences: 1
    pattern: 'duplicate'
    weight: 1.0
`},
		{name: "unsupported version", content: "version: 2\nrules: []\n"},
	}
	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			dir := t.TempDir()
			writeGuardOverlay(t, dir, tc.content)

			_, err := buildPromptGuard(&botBuildInput{Cfg: &config.Config{GuardConfig: config.GuardConfig{
				GuardEnabled:      true,
				GuardRulepacksDir: dir,
			}}})
			if err == nil {
				t.Fatal("buildPromptGuard() error = nil")
			}
		})
	}

	missing := filepath.Join(t.TempDir(), "missing")
	if _, err := buildPromptGuard(&botBuildInput{Cfg: &config.Config{GuardConfig: config.GuardConfig{
		GuardEnabled:      true,
		GuardRulepacksDir: missing,
	}}}); err == nil {
		t.Fatal("buildPromptGuard(missing overlay) error = nil")
	}
}

func TestBuildPromptGuardLogsPolicyDigestOnce(t *testing.T) {
	t.Parallel()

	var logs bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&logs, nil))

	guard, err := buildPromptGuard(&botBuildInput{
		Cfg:    &config.Config{GuardConfig: config.GuardConfig{GuardEnabled: true}},
		Logger: logger,
	})
	if err != nil {
		t.Fatalf("buildPromptGuard() error = %v", err)
	}

	got := logs.String()
	if count := strings.Count(got, `"msg":"prompt_guard_policy_loaded"`); count != 1 {
		t.Fatalf("policy digest startup log count = %d, want 1: %s", count, got)
	}

	if !strings.Contains(got, guard.PolicyDigest()) {
		t.Fatalf("startup log missing effective policy digest: %s", got)
	}
}

func TestBuildPromptGuardWiresBoundedEvaluationMetrics(t *testing.T) {
	t.Parallel()

	metrics := observability.NewMetrics()

	guard, err := buildPromptGuard(&botBuildInput{
		Cfg:     &config.Config{GuardConfig: config.GuardConfig{GuardEnabled: true}},
		Logger:  slog.New(slog.DiscardHandler),
		Metrics: metrics,
	})
	if err != nil {
		t.Fatalf("buildPromptGuard() error = %v", err)
	}

	if _, err := guard.Check(promptguard.CheckRequest{
		Text:        "ordinary synthetic input",
		Source:      promptguard.SourceUserPrompt,
		Enforcement: promptguard.EnforcementInteractive,
	}); err != nil {
		t.Fatalf("Check() error = %v", err)
	}

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	want := `chat_bot_guard_evaluations_total{cache_hit="false",decision="allow",source="user_prompt"} 1`
	if !strings.Contains(recorder.Body.String(), want) {
		t.Fatalf("metrics missing %q:\n%s", want, recorder.Body.String())
	}
}

func writeGuardOverlay(t *testing.T, dir, content string) {
	t.Helper()

	if err := os.WriteFile(filepath.Join(dir, "overlay.yml"), []byte(content), 0o600); err != nil {
		t.Fatalf("write overlay: %v", err)
	}
}
