package law

import (
	"errors"
	"log/slog"
	"os"
	"path/filepath"
	"strings"

	"go.yaml.in/yaml/v3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type PromptBundle struct {
	System            string
	Developer         string
	StructuredSystem  string
	KeywordSystem     string
	KeywordExtraction string
	FollowUpDeveloper string
	NoResults         string
}

func LoadPromptsForConfig(cfg *config.Config) (PromptBundle, error) {
	path := promptPath(cfg)
	bundle := loadPrompts(path)

	if !promptsRequired(cfg) {
		return bundle, nil
	}

	if strings.TrimSpace(bundle.System) == "" {
		return PromptBundle{}, errors.New("law system is required when law prompts are enabled")
	}

	if strings.TrimSpace(bundle.Developer) == "" {
		return PromptBundle{}, errors.New("law developer is required when law prompts are enabled")
	}

	if strings.TrimSpace(bundle.FollowUpDeveloper) == "" {
		return PromptBundle{}, errors.New("law followup_developer is required when law prompts are enabled")
	}

	if strings.TrimSpace(bundle.KeywordExtraction) != "" && strings.TrimSpace(bundle.KeywordSystem) == "" {
		return PromptBundle{}, errors.New("law keyword_system is required when keyword extraction is enabled")
	}

	if strings.TrimSpace(bundle.NoResults) == "" {
		return PromptBundle{}, errors.New("law no_results is required when law prompts are enabled")
	}

	if cfg.PromptsStructuredOutputs && strings.TrimSpace(bundle.StructuredSystem) == "" {
		return PromptBundle{}, errors.New("law structured_system is required when structured outputs are enabled")
	}

	return bundle, nil
}

func promptPath(cfg *config.Config) string {
	if cfg == nil || strings.TrimSpace(cfg.PromptsPath) == "" {
		return ""
	}

	return filepath.Join(filepath.Dir(filepath.Clean(cfg.PromptsPath)), "prompts.law.yml")
}

func promptsRequired(cfg *config.Config) bool {
	return cfg != nil && strings.TrimSpace(cfg.LawBotBeopmangURL) != ""
}

func loadPrompts(path string) PromptBundle {
	body, err := os.ReadFile(filepath.Clean(path))
	if err != nil {
		slog.Warn("law_prompts_read_failed", slog.Any("error", err))

		return PromptBundle{}
	}

	var cfg struct {
		Law struct {
			System            string `yaml:"system"`
			Developer         string `yaml:"developer"`
			StructuredSystem  string `yaml:"structured_system"`
			KeywordSystem     string `yaml:"keyword_system"`
			KeywordExtraction string `yaml:"keyword_extraction"`
			FollowUpDeveloper string `yaml:"followup_developer"`
			NoResults         string `yaml:"no_results"`
		} `yaml:"law"`
	}

	if unmarshalErr := yaml.Unmarshal(body, &cfg); unmarshalErr != nil {
		slog.Warn("law_prompts_parse_failed", slog.Any("error", unmarshalErr))

		return PromptBundle{}
	}

	return PromptBundle{
		System:            cfg.Law.System,
		Developer:         cfg.Law.Developer,
		StructuredSystem:  cfg.Law.StructuredSystem,
		KeywordSystem:     cfg.Law.KeywordSystem,
		KeywordExtraction: cfg.Law.KeywordExtraction,
		FollowUpDeveloper: cfg.Law.FollowUpDeveloper,
		NoResults:         cfg.Law.NoResults,
	}
}
