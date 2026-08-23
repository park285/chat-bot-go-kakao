package app

import (
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"os"
	"path/filepath"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"
	"go.yaml.in/yaml/v3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawindex"
)

func lawBotEnabled(cfg *config.Config) bool {
	return cfg != nil && strings.TrimSpace(cfg.LawBotBeopmangURL) != ""
}

func buildLawProvider(cfg *config.Config, logger *slog.Logger) (*lawbot.Provider, error) {
	resolver, err := loadLawIndexResolver(cfg.LawIndexDir)
	if err != nil {
		return nil, fmt.Errorf("load law index resolver: %w", err)
	}

	beopmangClient := beopmang.NewClient(cfg.LawBotBeopmangURL, newBeopmangHTTPClient())
	provider := lawbot.NewProvider(beopmangClient, cfg.LawBotMaxArticles, cfg.LawBotMaxCases, logger)
	provider.SetResolver(resolver)

	if logger != nil {
		logger.Info("law_index_resolver_enabled", slog.String("dir", strings.TrimSpace(cfg.LawIndexDir)))
	}

	return provider, nil
}

// DefaultTransport의 낮은 host pool 한도와 header stall을 피한다.
func newBeopmangHTTPClient() *http.Client {
	return httputil.NewProfiledClient(httputil.TransportProfile{
		Timeout:               3 * time.Minute,
		DialTimeout:           5 * time.Second,
		TLSHandshakeTimeout:   5 * time.Second,
		ResponseHeaderTimeout: 30 * time.Second,
		IdleConnTimeout:       90 * time.Second,
		MaxIdleConns:          16,
		MaxIdleConnsPerHost:   8,
	})
}

func loadLawIndexResolver(rawDir string) (lawbot.LawNameResolver, error) {
	dir := strings.TrimSpace(rawDir)
	if dir == "" {
		return nil, errors.New("LAW_INDEX_DIR is required when law bot is enabled")
	}

	index, err := lawindex.LoadIndex(dir)
	if err != nil {
		return nil, fmt.Errorf("load law index from %q: %w", dir, err)
	}

	return lawindex.NewResolver(index), nil
}

type lawPromptBundle struct {
	system            string
	developer         string
	structuredSystem  string
	keywordSystem     string
	keywordExtraction string
	followUpDeveloper string
	noResults         string
}

func loadLawPrompts() lawPromptBundle {
	body, err := readLawPromptFile()
	if err != nil {
		slog.Warn("law_prompts_read_failed", slog.Any("error", err))

		return lawPromptBundle{}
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

		return lawPromptBundle{}
	}

	return lawPromptBundle{
		system:            cfg.Law.System,
		developer:         cfg.Law.Developer,
		structuredSystem:  cfg.Law.StructuredSystem,
		keywordSystem:     cfg.Law.KeywordSystem,
		keywordExtraction: cfg.Law.KeywordExtraction,
		followUpDeveloper: cfg.Law.FollowUpDeveloper,
		noResults:         cfg.Law.NoResults,
	}
}

func loadLawPromptsForConfig(cfg *config.Config) (lawPromptBundle, error) {
	bundle := loadLawPrompts()

	if !lawPromptsRequired(cfg) {
		return bundle, nil
	}

	if strings.TrimSpace(bundle.system) == "" {
		return lawPromptBundle{}, errors.New("law system is required when law prompts are enabled")
	}

	if strings.TrimSpace(bundle.developer) == "" {
		return lawPromptBundle{}, errors.New("law developer is required when law prompts are enabled")
	}

	if strings.TrimSpace(bundle.followUpDeveloper) == "" {
		return lawPromptBundle{}, errors.New("law followup_developer is required when law prompts are enabled")
	}

	if strings.TrimSpace(bundle.keywordExtraction) != "" && strings.TrimSpace(bundle.keywordSystem) == "" {
		return lawPromptBundle{}, errors.New("law keyword_system is required when keyword extraction is enabled")
	}

	if strings.TrimSpace(bundle.noResults) == "" {
		return lawPromptBundle{}, errors.New("law no_results is required when law prompts are enabled")
	}

	if cfg != nil && cfg.PromptsStructuredOutputs && strings.TrimSpace(bundle.structuredSystem) == "" {
		return lawPromptBundle{}, errors.New("law structured_system is required when structured outputs are enabled")
	}

	return bundle, nil
}

func lawPromptsRequired(cfg *config.Config) bool {
	if cfg == nil {
		return false
	}

	return strings.TrimSpace(cfg.LawBotBeopmangURL) != ""
}

func readLawPromptFile() ([]byte, error) {
	for _, candidate := range lawPromptCandidates() {
		body, err := os.ReadFile(filepath.Clean(candidate))
		if err == nil {
			return body, nil
		}
	}

	return nil, os.ErrNotExist
}

func lawPromptCandidates() []string {
	return []string{
		"configs/prompts.law.yml",
		filepath.Join("..", "..", "configs", "prompts.law.yml"),
	}
}
