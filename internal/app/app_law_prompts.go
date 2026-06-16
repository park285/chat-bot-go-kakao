package app

import (
	"errors"
	"log/slog"
	"net"
	"net/http"
	"os"
	"path/filepath"
	"strings"
	"time"

	"gopkg.in/yaml.v3"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/lawindex"
)

func buildLawProvider(cfg *config.Config, logger *slog.Logger) *lawbot.Provider {
	if cfg == nil || strings.TrimSpace(cfg.LawBotBeopmangURL) == "" {
		return nil
	}

	beopmangClient := beopmang.NewClient(cfg.LawBotBeopmangURL, newBeopmangHTTPClient())
	provider := lawbot.NewProvider(beopmangClient, cfg.LawBotMaxArticles, cfg.LawBotMaxCases, logger)

	if resolver := loadLawIndexResolver(logger); resolver != nil {
		provider.SetResolver(resolver)
		logger.Info("law_index_resolver_enabled")
	} else {
		logger.Warn("law_index_resolver_disabled")
	}

	return provider
}

// DefaultTransport의 낮은 host pool 한도와 header stall을 피한다.
func newBeopmangHTTPClient() *http.Client {
	transport := &http.Transport{
		Proxy:                 http.ProxyFromEnvironment,
		MaxIdleConns:          16,
		MaxIdleConnsPerHost:   8,
		IdleConnTimeout:       90 * time.Second,
		ResponseHeaderTimeout: 30 * time.Second,
		TLSHandshakeTimeout:   5 * time.Second,
		DialContext: (&net.Dialer{
			Timeout:   5 * time.Second,
			KeepAlive: 30 * time.Second,
		}).DialContext,
	}

	return &http.Client{
		Timeout:   3 * time.Minute,
		Transport: transport,
	}
}

func loadLawIndexResolver(logger *slog.Logger) lawbot.LawNameResolver {
	var lastErr error

	for _, path := range []string{"configs/law-index", filepath.Join("..", "..", "configs", "law-index")} {
		index, err := lawindex.LoadIndex(path)
		if err != nil {
			lastErr = err

			continue
		}

		return lawindex.NewResolver(index)
	}

	if logger != nil {
		logger.Warn("law_index_unavailable", slog.Any("error", lastErr))
	}

	return nil
}

type lawPromptBundle struct {
	system            string
	structuredSystem  string
	keywordExtraction string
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
			StructuredSystem  string `yaml:"structured_system"`
			KeywordExtraction string `yaml:"keyword_extraction"`
			NoResults         string `yaml:"no_results"`
		} `yaml:"law"`
	}

	if unmarshalErr := yaml.Unmarshal(body, &cfg); unmarshalErr != nil {
		slog.Warn("law_prompts_parse_failed", slog.Any("error", unmarshalErr))

		return lawPromptBundle{}
	}

	return lawPromptBundle{
		system:            cfg.Law.System,
		structuredSystem:  cfg.Law.StructuredSystem,
		keywordExtraction: cfg.Law.KeywordExtraction,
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
