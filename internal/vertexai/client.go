package vertexai

import (
	"context"
	"errors"
	"fmt"
	"iter"
	"net/http"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	vertexAPIVersion             = "v1"
	vertexAgenticVideoAPIVersion = "v1beta1"
	geminiAPIVersion             = "v1beta"
	geminiAPIBaseURL             = "https://generativelanguage.googleapis.com/"
	providerVertex               = analytics.ProviderVertex
	providerGemini               = analytics.ProviderGeminiAPI
	sharedRequestTypeHeader      = "X-Vertex-AI-LLM-Shared-Request-Type"
)

type modelService interface {
	GenerateContentStream(context.Context, string, []*genai.Content, *genai.GenerateContentConfig) iter.Seq2[*genai.GenerateContentResponse, error]
	CountTokens(context.Context, string, []*genai.Content, *genai.CountTokensConfig) (*genai.CountTokensResponse, error)
}

type Config struct {
	Recorder      analytics.Recorder
	Project       string
	Location      string
	Model         string
	ThinkingLevel string
	ServiceTier   string
}

type GeminiAPIConfig struct {
	Recorder      analytics.Recorder
	APIKey        string
	Model         string
	ThinkingLevel string
}

type Client struct {
	recorder               analytics.Recorder
	provider               analytics.Provider
	region                 string
	models                 modelService
	model                  string
	thinkingLevel          genai.ThinkingLevel
	countContentsOnly      bool
	observeSearchToolCalls bool
}

var _ interface {
	Complete(context.Context, *ai.CompletionRequest) (ai.CompletionResult, error)
	CountInputTokens(context.Context, *ai.CompletionRequest) (int, error)
} = (*Client)(nil)

func NewClient(ctx context.Context, cfg Config) (*Client, error) {
	project := strings.TrimSpace(cfg.Project)
	location := strings.TrimSpace(cfg.Location)
	model := strings.TrimSpace(cfg.Model)

	if project == "" {
		return nil, errors.New("vertex ai project is required")
	}

	if location == "" {
		return nil, errors.New("vertex ai location is required")
	}

	if model == "" {
		return nil, errors.New("vertex ai model is required")
	}

	thinkingLevel, err := parseThinkingLevel(cfg.ThinkingLevel)
	if err != nil {
		return nil, err
	}

	httpOptions, err := vertexHTTPOptions("", cfg.ServiceTier)
	if err != nil {
		return nil, err
	}

	sdkClient, err := genai.NewClient(ctx, &genai.ClientConfig{
		Backend:     genai.BackendVertexAI,
		Project:     project,
		Location:    location,
		HTTPOptions: httpOptions,
	})
	if err != nil {
		return nil, fmt.Errorf("create vertex ai client with ADC: %w", err)
	}

	client := newClient(sdkClient.Models, model)

	client.recorder = cfg.Recorder
	client.region = location
	client.thinkingLevel = thinkingLevel

	return client, nil
}

func clientHTTPOptions(baseURL, apiVersion string) genai.HTTPOptions {
	return genai.HTTPOptions{
		BaseURL:      baseURL,
		APIVersion:   apiVersion,
		RetryOptions: &genai.HTTPRetryOptions{Attempts: new(int32(1))},
	}
}

func vertexHTTPOptions(baseURL, serviceTier string) (genai.HTTPOptions, error) {
	options := clientHTTPOptions(baseURL, vertexAPIVersion)

	switch strings.ToLower(strings.TrimSpace(serviceTier)) {
	case "", "standard":
		return options, nil
	case "priority":
		options.Headers = http.Header{sharedRequestTypeHeader: []string{"priority"}}

		return options, nil
	default:
		return genai.HTTPOptions{}, errors.New("vertex ai service tier must be standard or priority")
	}
}

func newClient(models modelService, model string) *Client {
	return &Client{
		provider:      providerVertex,
		models:        models,
		model:         strings.TrimSpace(model),
		thinkingLevel: genai.ThinkingLevelLow,
	}
}

func parseThinkingLevel(value string) (genai.ThinkingLevel, error) {
	switch strings.ToLower(strings.TrimSpace(value)) {
	case "", "low":
		return genai.ThinkingLevelLow, nil
	case "medium":
		return genai.ThinkingLevelMedium, nil
	case "high":
		return genai.ThinkingLevelHigh, nil
	default:
		return "", errors.New("vertex ai thinking level must be low, medium, or high")
	}
}

func (*Client) SupportsVideoInput() bool {
	return true
}

func NewGeminiAPIClient(ctx context.Context, cfg GeminiAPIConfig) (*Client, error) {
	apiKey := strings.TrimSpace(cfg.APIKey)
	model := strings.TrimSpace(cfg.Model)

	if apiKey == "" {
		return nil, errors.New("gemini api key is required")
	}

	if model == "" {
		return nil, errors.New("gemini api model is required")
	}

	thinkingLevel, err := parseThinkingLevel(cfg.ThinkingLevel)
	if err != nil {
		return nil, err
	}

	sdkClient, err := genai.NewClient(ctx, &genai.ClientConfig{
		Backend:     genai.BackendGeminiAPI,
		APIKey:      apiKey,
		HTTPOptions: clientHTTPOptions(geminiAPIBaseURL, geminiAPIVersion),
	})
	if err != nil {
		return nil, fmt.Errorf("create gemini api client: %w", err)
	}

	client := newClient(sdkClient.Models, model)

	client.provider = providerGemini
	client.recorder = cfg.Recorder
	client.thinkingLevel = thinkingLevel
	client.countContentsOnly = true
	client.observeSearchToolCalls = true

	return client, nil
}
