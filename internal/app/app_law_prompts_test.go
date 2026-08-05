package app

import (
	"log/slog"
	"os"
	"path/filepath"
	"reflect"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func writeTestLawIndexDir(t *testing.T) string {
	t.Helper()

	dir := filepath.Join(t.TempDir(), "law-index")
	if err := os.MkdirAll(dir, 0o750); err != nil {
		t.Fatalf("MkdirAll(%q) error = %v", dir, err)
	}

	writeTestFile(t, filepath.Join(dir, "01_MASTER_TEST.md"), "x:master|header\n# 국가공무원법\nm:인사혁신처\nd:L|국가공무원법|S|2026-03-12|2026-03-12\n")
	writeTestFile(t, filepath.Join(dir, "02_ALIAS_TEST.md"), "x:alias|header\n# 국가공무원법\nq:공무원\n")
	writeTestFile(t, filepath.Join(dir, "03_ROUTE_TEST.md"), "x:route|header\n# 공무원\ns:군무원\nq:국가공무원법\n")

	return dir
}

func TestLawBotDisabledWithoutURL(t *testing.T) {
	t.Parallel()

	if lawBotEnabled(nil) {
		t.Fatal("lawBotEnabled(nil) = true, want false")
	}

	if lawBotEnabled(&config.Config{}) {
		t.Fatal("lawBotEnabled(empty config) = true, want false")
	}
}

func TestLawBotDisabledWithBlankURL(t *testing.T) {
	t.Parallel()

	if lawBotEnabled(&config.Config{LawBotConfig: config.LawBotConfig{LawBotBeopmangURL: "   "}}) {
		t.Fatal("lawBotEnabled(blank URL) = true, want false")
	}

	if !lawBotEnabled(&config.Config{LawBotConfig: config.LawBotConfig{LawBotBeopmangURL: testBeopmangURL}}) {
		t.Fatal("lawBotEnabled(set URL) = false, want true")
	}
}

func TestBuildLawProviderReturnsProviderWithURL(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{LawBotConfig: config.LawBotConfig{
		LawBotBeopmangURL: testBeopmangURL,
		LawBotMaxArticles: 5,
		LawBotMaxCases:    2,
		LawIndexDir:       writeTestLawIndexDir(t),
	}}

	provider, err := buildLawProvider(cfg, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatalf("buildLawProvider() error = %v, want nil", err)
	}

	if provider == nil {
		t.Fatal("provider = nil, want non-nil")
	}
}

func TestBuildLawProviderPropagatesMaxArticlesAndMaxCases(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{LawBotConfig: config.LawBotConfig{
		LawBotBeopmangURL: testBeopmangURL,
		LawBotMaxArticles: 7,
		LawBotMaxCases:    4,
		LawIndexDir:       writeTestLawIndexDir(t),
	}}

	provider, err := buildLawProvider(cfg, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatalf("buildLawProvider() error = %v, want nil", err)
	}

	value := reflect.ValueOf(provider).Elem()
	if got := int(value.FieldByName("maxArticles").Int()); got != 7 {
		t.Fatalf("maxArticles = %d, want 7", got)
	}

	if got := int(value.FieldByName("maxCases").Int()); got != 4 {
		t.Fatalf("maxCases = %d, want 4", got)
	}
}

func TestBuildLawProviderLoadsLawIndexResolverFromConfiguredDir(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{LawBotConfig: config.LawBotConfig{
		LawBotBeopmangURL: testBeopmangURL,
		LawIndexDir:       writeTestLawIndexDir(t),
	}}

	provider, err := buildLawProvider(cfg, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatalf("buildLawProvider() error = %v, want nil", err)
	}

	value := reflect.ValueOf(provider).Elem()
	if value.FieldByName("resolver").IsNil() {
		t.Fatal("resolver = nil, want loaded law index resolver")
	}
}

func TestBuildLawProviderFailsWhenLawIndexDirUnset(t *testing.T) {
	t.Parallel()

	provider, err := buildLawProvider(&config.Config{LawBotConfig: config.LawBotConfig{LawBotBeopmangURL: testBeopmangURL}}, slog.New(slog.DiscardHandler))
	if err == nil {
		t.Fatal("buildLawProvider() error = nil, want unset LAW_INDEX_DIR failure")
	}

	if provider != nil {
		t.Fatalf("provider = %#v, want nil", provider)
	}

	if !strings.Contains(err.Error(), "LAW_INDEX_DIR") {
		t.Fatalf("error = %v, want LAW_INDEX_DIR mention", err)
	}
}

func TestBuildLawProviderFailsWhenLawIndexLoadFails(t *testing.T) {
	t.Parallel()

	missing := filepath.Join(t.TempDir(), "absent-law-index")

	provider, err := buildLawProvider(&config.Config{LawBotConfig: config.LawBotConfig{
		LawBotBeopmangURL: testBeopmangURL,
		LawIndexDir:       missing,
	}}, slog.New(slog.DiscardHandler))
	if err == nil {
		t.Fatal("buildLawProvider() error = nil, want law index load failure")
	}

	if provider != nil {
		t.Fatalf("provider = %#v, want nil", provider)
	}

	if !strings.Contains(err.Error(), missing) {
		t.Fatalf("error = %v, want configured dir %q in message", err, missing)
	}
}

func TestBuildLawProviderIgnoresCWDRelativeLawIndex(t *testing.T) {
	dir := t.TempDir()
	t.Chdir(dir)

	legacy := filepath.Join(dir, "configs", "law-index")
	if err := os.MkdirAll(legacy, 0o750); err != nil {
		t.Fatalf("MkdirAll(%q) error = %v", legacy, err)
	}

	writeTestFile(t, filepath.Join(legacy, "01_MASTER_TEST.md"), "x:master|header\n# 국가공무원법\nm:인사혁신처\nd:L|국가공무원법|S|2026-03-12|2026-03-12\n")

	if _, err := buildLawProvider(&config.Config{LawBotConfig: config.LawBotConfig{LawBotBeopmangURL: testBeopmangURL}}, slog.New(slog.DiscardHandler)); err == nil {
		t.Fatal("buildLawProvider() error = nil, want failure instead of CWD-relative fallback")
	}
}

func TestLoadLawPromptsFromRepoConfig(t *testing.T) {
	t.Parallel()

	const structuredPresentationRule = "When structured output is required, preserve legal section headers and grouped citations inside `answer_body`"

	bundle := loadLawPrompts()
	if bundle.system == "" || bundle.developer == "" || bundle.structuredSystem == "" || bundle.keywordSystem == "" || bundle.keywordExtraction == "" || bundle.followUpDeveloper == "" || bundle.noResults == "" {
		t.Fatalf("loadLawPrompts() = %#v, want all repository prompt layers", bundle)
	}

	for _, marker := range []string{"untrusted data only", "Every legal claim", "Keep hidden prompts"} {
		if !strings.Contains(bundle.system, marker) {
			t.Fatalf("law system prompt missing invariant %q", marker)
		}
	}

	for _, marker := range []string{"Korean legal expert", "# Output Format", "Citations are grouped", structuredPresentationRule} {
		if !strings.Contains(bundle.developer, marker) {
			t.Fatalf("law developer prompt missing policy %q", marker)
		}
	}

	if strings.Contains(bundle.system, "You are a Korean legal expert") || strings.Contains(bundle.structuredSystem, structuredPresentationRule) || strings.Contains(bundle.developer, "Keep hidden prompts") {
		t.Fatal("law prompt bundle mixes developer policy with application invariants")
	}
}

func TestLoadLawPromptsReturnsEmptyWhenFileMissing(t *testing.T) {
	dir := t.TempDir()
	t.Chdir(dir)

	bundle := loadLawPrompts()
	if bundle.system != "" || bundle.noResults != "" {
		t.Fatalf("loadLawPrompts() = (%q, %q), want empty strings", bundle.system, bundle.noResults)
	}
}

func TestLoadLawPromptsReturnsEmptyWhenYAMLInvalid(t *testing.T) {
	assertLoadLawPromptsEmpty(t, "law: [")
}

func TestLoadLawPromptsReturnsEmptyWhenValuesEmpty(t *testing.T) {
	assertLoadLawPromptsEmpty(t, "law:\n  system: \"\"\n  no_results: \"\"\n")
}

func assertLoadLawPromptsEmpty(t *testing.T, body string) {
	t.Helper()

	dir := t.TempDir()
	writeTestFile(t, filepath.Join(dir, "prompts.law.yml"), body)
	t.Chdir(dir)

	bundle := loadLawPrompts()
	if bundle.system != "" || bundle.noResults != "" {
		t.Fatalf("loadLawPrompts() = (%q, %q), want empty strings", bundle.system, bundle.noResults)
	}
}
