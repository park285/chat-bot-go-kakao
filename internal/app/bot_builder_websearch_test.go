package app

import (
	"path/filepath"
	"testing"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func TestBuildWebSearchResearcherDisabledDoesNotRequireProviderOrAssets(t *testing.T) {
	t.Parallel()

	researcher, err := buildWebSearchResearcher(&botBuildInput{Cfg: &config.Config{}}, nil, nil)
	if err != nil || researcher.researcher != nil {
		t.Fatalf("buildWebSearchResearcher() = (%#v, %v), want nil/nil", researcher, err)
	}
}

func TestBuildWebSearchResearcherIsolatedRequiresResponsesProviderAndAssets(t *testing.T) {
	t.Parallel()

	promptsPath := filepath.Join("..", "..", "configs", "prompts.ko.yml")
	schemaDir := filepath.Join("..", "..", "configs", "schemas")

	prompts, err := prompt.NewStoreFromPath(promptsPath)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	guard, err := promptguard.NewGuard(promptguard.Config{Enabled: true, UseEmbeddedDefaults: true}, nil)
	if err != nil {
		t.Fatalf("NewGuard() error = %v", err)
	}

	in := &botBuildInput{Cfg: &config.Config{
		WebSearchConfig: config.WebSearchConfig{WebSearchMode: config.WebSearchModeSelectiveIsolated},
		AssetPathsConfig: config.AssetPathsConfig{
			PromptsPath: promptsPath, ResponseSchemaDir: schemaDir,
		},
	}, PromptStore: prompts}

	unsupported := cliproxy.NewClient("http://127.0.0.1:1", "key", "model", "", 1, &cliproxy.ClientOptions{Provider: "google_chat_completions"})
	if _, unsupportedErr := buildWebSearchResearcher(in, unsupported, guard); unsupportedErr == nil {
		t.Fatal("buildWebSearchResearcher(chat-completions) error = nil")
	}

	supported := cliproxy.NewClient("http://127.0.0.1:1", "key", "model", "", 1, &cliproxy.ClientOptions{Provider: "openai_responses"})
	researcher, err := buildWebSearchResearcher(in, supported, guard)

	if err != nil || researcher.researcher == nil {
		t.Fatalf("buildWebSearchResearcher(responses) = (%#v, %v)", researcher, err)
	}
}

func TestWebSearchResearchSchemaHasStrictFixedLimits(t *testing.T) {
	t.Parallel()

	store, err := prompt.NewSchemaStoreFromDir(filepath.Join("..", "..", "configs", "schemas"))
	if err != nil {
		t.Fatalf("NewSchemaStoreFromDir() error = %v", err)
	}

	schema, err := store.Load("web_search_research")
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if schema["additionalProperties"] != false {
		t.Fatalf("additionalProperties = %#v, want false", schema["additionalProperties"])
	}

	properties, ok := schema["properties"].(map[string]any)
	if !ok {
		t.Fatalf("properties = %#v", schema["properties"])
	}

	queries, ok := properties["queries"].(map[string]any)
	if !ok || queries["maxItems"] != float64(3) {
		t.Fatalf("queries = %#v", properties["queries"])
	}

	sources, ok := properties["sources"].(map[string]any)
	if !ok || sources["maxItems"] != float64(8) {
		t.Fatalf("sources = %#v", properties["sources"])
	}
}
