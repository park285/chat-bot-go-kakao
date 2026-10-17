// Package vertexai는 ChatBotGo의 Google Gen AI SDK 대화 제공자(Vertex AI·Gemini API 백엔드)를 구현한다.
package vertexai

import (
	"context"
	"errors"
	"fmt"
	"iter"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	apiVersion = "v1"
	// Gemini API 키가 SDK env(GOOGLE_GEMINI_BASE_URL)로 다른 호스트에 전송되지 않도록 공식 endpoint를 고정한다.
	geminiAPIBaseURL = "https://generativelanguage.googleapis.com/"
	providerVertex   = "vertex"
	// Gemini API 직접 호출의 분석 공급자 이름은 같은 API를 쓰는 CLIProxy 경로와 같은 gemini_api다.
	// Iris Console gateway는 허용 목록에 없는 이름이 섞인 집계 응답 전체를 거부한다.
	providerGemini = "gemini_api"
)

type modelService interface {
	GenerateContent(context.Context, string, []*genai.Content, *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error)
	GenerateContentStream(context.Context, string, []*genai.Content, *genai.GenerateContentConfig) iter.Seq2[*genai.GenerateContentResponse, error]
	CountTokens(context.Context, string, []*genai.Content, *genai.CountTokensConfig) (*genai.CountTokensResponse, error)
}

type Config struct {
	Recorder      analytics.Recorder
	Project       string
	Location      string
	Model         string
	Temperature   float64
	ThinkingLevel string // Empty defaults to LOW; low, medium, and high are case-insensitive.
}

// GeminiAPIConfig는 API 키로 Gemini API(generativelanguage.googleapis.com)를 직접 호출하는 설정이다.
type GeminiAPIConfig struct {
	Recorder      analytics.Recorder
	APIKey        string
	Model         string
	Temperature   float64
	ThinkingLevel string
}

type Client struct {
	recorder      analytics.Recorder
	provider      string
	region        string
	models        modelService
	model         string
	temperature   float64
	thinkingLevel genai.ThinkingLevel
	// Gemini API countTokens는 systemInstruction·tools·generationConfig를 받지 않는다.
	countContentsOnly bool
	// Gemini API는 최종 답에 grounding 근거가 붙지 않으면 groundingMetadata를 통째로 생략해 검색 실행이 보이지 않는다.
	// server-side tool 호출을 응답 part로 받아 검색 실행을 관측한다. Vertex는 이 옵션을 지원하지 않는다.
	observeSearchToolCalls bool
}

var _ interface {
	Complete(context.Context, *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
	CompleteStream(context.Context, *cliproxy.CompletionRequest, cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error)
	CountInputTokens(context.Context, *cliproxy.CompletionRequest) (int, error)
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

	sdkClient, err := genai.NewClient(ctx, &genai.ClientConfig{
		Backend:  genai.BackendVertexAI,
		Project:  project,
		Location: location,
		HTTPOptions: genai.HTTPOptions{
			APIVersion: apiVersion,
		},
	})
	if err != nil {
		return nil, fmt.Errorf("create vertex ai client with ADC: %w", err)
	}

	client := newClient(sdkClient.Models, model, cfg.Temperature)

	client.recorder = cfg.Recorder
	client.region = location
	client.thinkingLevel = thinkingLevel

	return client, nil
}

func newClient(models modelService, model string, temperature float64) *Client {
	return &Client{
		provider:      providerVertex,
		models:        models,
		model:         strings.TrimSpace(model),
		temperature:   temperature,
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

func (*Client) SupportsStructuredOutputs() bool {
	return true
}

// SupportsVideoInput reports support for full native YouTube video input.
func (*Client) SupportsVideoInput() bool {
	return true
}

// NewGeminiAPIClient는 Vertex AI와 같은 요청·응답 경로를 쓰되 ADC 대신 API 키로 Gemini API를 호출한다.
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
		Backend: genai.BackendGeminiAPI,
		APIKey:  apiKey,
		HTTPOptions: genai.HTTPOptions{
			BaseURL:    geminiAPIBaseURL,
			APIVersion: apiVersion,
		},
	})
	if err != nil {
		return nil, fmt.Errorf("create gemini api client: %w", err)
	}

	client := newClient(sdkClient.Models, model, cfg.Temperature)

	client.provider = providerGemini
	client.recorder = cfg.Recorder
	client.thinkingLevel = thinkingLevel
	client.countContentsOnly = true
	client.observeSearchToolCalls = true

	return client, nil
}
