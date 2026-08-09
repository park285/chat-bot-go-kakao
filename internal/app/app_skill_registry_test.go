package app

import (
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestLoadSkillRegistryLoadsConfiguredAssets(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	skillDir := filepath.Join(dir, "hololive")

	if err := os.MkdirAll(skillDir, 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	raw := "---\nname: hololive\ndescription: Hololive lookup\n---\nUse verified Hololive sources.\n"
	if err := os.WriteFile(filepath.Join(skillDir, skill.FileName), []byte(raw), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	registry, err := loadSkillRegistry(&config.Config{AssetPathsConfig: config.AssetPathsConfig{SkillsDir: dir}})
	if err != nil {
		t.Fatalf("loadSkillRegistry() error = %v", err)
	}

	definitions := registry.Definitions()
	if len(definitions) != 1 || definitions[0].Name != "hololive" {
		t.Fatalf("Definitions() = %#v, want hololive", definitions)
	}

	if !strings.Contains(registry.DeveloperPrompt(), "Use verified Hololive sources.") {
		t.Fatalf("DeveloperPrompt() = %q, want skill instructions", registry.DeveloperPrompt())
	}
}

func TestLoadSkillRegistryBlankPathDisablesSkills(t *testing.T) {
	t.Parallel()

	registry, err := loadSkillRegistry(&config.Config{})
	if err != nil {
		t.Fatalf("loadSkillRegistry() error = %v", err)
	}

	if len(registry.Definitions()) != 0 || registry.DeveloperPrompt() != "" {
		t.Fatalf("blank skill registry = %#v / %q, want empty", registry.Definitions(), registry.DeveloperPrompt())
	}
}

func TestLoadSkillRegistryRejectsInvalidConfiguredAssets(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	skillDir := filepath.Join(dir, "broken")

	if err := os.MkdirAll(skillDir, 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	if err := os.WriteFile(filepath.Join(skillDir, skill.FileName), []byte("missing frontmatter"), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	_, err := loadSkillRegistry(&config.Config{AssetPathsConfig: config.AssetPathsConfig{SkillsDir: dir}})
	if err == nil || !strings.Contains(err.Error(), "frontmatter") {
		t.Fatalf("loadSkillRegistry() error = %v, want invalid asset rejection", err)
	}
}
