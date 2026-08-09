package app

import (
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func TestLoadPersonaRegistryBuildsFromRepoAssets(t *testing.T) {
	t.Parallel()

	promptStore, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("NewStoreFromPath(prompts) error = %v", err)
	}

	cfg := &config.Config{AssetPathsConfig: config.AssetPathsConfig{
		PersonasPath: filepath.Join("..", "..", "configs", "personas.yml"),
	}}

	registry, err := loadPersonaRegistry(cfg, promptStore)
	if err != nil {
		t.Fatalf("loadPersonaRegistry() error = %v", err)
	}

	for _, def := range persona.Definitions() {
		developer, ok := registry.Developer(def.ID)
		if !ok || strings.TrimSpace(developer.Identity) == "" || strings.TrimSpace(developer.Shared) == "" {
			t.Fatalf("Developer(%q) = %+v/%t, want non-empty identity and shared parts", def.ID, developer, ok)
		}

		structured, ok := registry.StructuredDeveloper(def.ID)
		if !ok || strings.TrimSpace(structured.Identity) == "" || strings.TrimSpace(structured.Shared) == "" {
			t.Fatalf("StructuredDeveloper(%q) = %+v/%t, want non-empty identity and shared parts", def.ID, structured, ok)
		}
	}

	if developer, ok := registry.Developer(persona.DefaultID); ok || developer != (persona.DeveloperParts{}) {
		t.Fatalf("Developer(default) = %+v/%t, want the base developer prompt to stay in place", developer, ok)
	}
}

func TestRepoMessagesProvideRequiredPersonaKeys(t *testing.T) {
	t.Parallel()

	provider, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
	if err != nil {
		t.Fatalf("NewFromPath(messages) error = %v", err)
	}

	if requireErr := provider.Require(requiredBotMessageKeys...); requireErr != nil {
		t.Fatalf("Require(requiredBotMessageKeys) error = %v", requireErr)
	}

	status := provider.Get("bot.persona.status",
		messageprovider.P("Current", "카푸봇"),
		messageprovider.P("Choices", "카푸봇 / Aizen Sousuke / Hatsune Miku"),
	)

	for _, want := range []string{"카푸봇", "Hatsune Miku", "!질문 페르소나"} {
		if !strings.Contains(status, want) {
			t.Fatalf("bot.persona.status = %q, want %q", status, want)
		}
	}

	changed := provider.Get("bot.persona.changed", messageprovider.P("Current", "Hatsune Miku"))
	if !strings.Contains(changed, "Hatsune Miku") || strings.Contains(changed, "{Current}") {
		t.Fatalf("bot.persona.changed = %q, want the persona display name substituted", changed)
	}

	unknown := provider.Get("bot.persona.unknown", messageprovider.P("Choices", "카푸봇"))
	if strings.Contains(unknown, "{Choices}") {
		t.Fatalf("bot.persona.unknown = %q, want the choice list substituted", unknown)
	}
}

func TestLoadPersonaRegistryFailsClosedOnMissingAssets(t *testing.T) {
	t.Parallel()

	promptStore, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("NewStoreFromPath(prompts) error = %v", err)
	}

	tests := []struct {
		name         string
		personasPath string
		want         string
	}{
		{name: "empty path", personasPath: "", want: "load personas"},
		{name: "missing file", personasPath: filepath.Join(t.TempDir(), "absent.yml"), want: "load personas"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			cfg := &config.Config{AssetPathsConfig: config.AssetPathsConfig{PersonasPath: tc.personasPath}}

			registry, err := loadPersonaRegistry(cfg, promptStore)
			if err == nil {
				t.Fatalf("loadPersonaRegistry() = %v, nil; want a boot failure", registry)
			}

			if !strings.Contains(err.Error(), tc.want) {
				t.Fatalf("loadPersonaRegistry() error = %v, want %q in the chain", err, tc.want)
			}
		})
	}
}

func TestLoadPersonaRegistryRejectsAnchorlessPersonaFile(t *testing.T) {
	t.Parallel()

	promptStore, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("NewStoreFromPath(prompts) error = %v", err)
	}

	personasPath := filepath.Join(t.TempDir(), "personas.yml")
	writeTestFile(t, personasPath, "persona:\n  miku:\n    anchor: \"only miku\"\n")

	cfg := &config.Config{AssetPathsConfig: config.AssetPathsConfig{PersonasPath: personasPath}}

	if _, err := loadPersonaRegistry(cfg, promptStore); err == nil {
		t.Fatal("loadPersonaRegistry() error = nil, want a missing anchor failure")
	}
}
