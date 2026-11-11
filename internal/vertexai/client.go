// Package vertexai는 ChatBotGo의 Google Gen AI SDK 대화 제공자(Vertex AI·Gemini API 백엔드)를 구현한다.
package vertexai

import (
	"context"
	"errors"
	"fmt"
	"iter"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

// fixedTemperature는 README가 정한 고정 생성 temperature다. 요청별 override 경로는 없다.
const fixedTemperature = 1.0

const (
	vertexAPIVersion = "v1"
	// Vertex Part.mediaProcessing은 v1beta1에만 있어 agentic 영상 요청만 이 버전으로 보낸다.
	vertexAgenticVideoAPIVersion = "v1beta1"
	// Gemini API는 v1에서 암묵적 캐시가 적중하지 않아 v1beta를 쓴다. Vertex는 v1에서도 적중한다.
	// 근거는 docs/current/reviews/2026-10-20-gemini-implicit-cache.md에 있다.
	geminiAPIVersion = "v1beta"
	// Gemini API 키가 SDK env(GOOGLE_GEMINI_BASE_URL)로 다른 호스트에 전송되지 않도록 공식 endpoint를 고정한다.
	geminiAPIBaseURL = "https://generativelanguage.googleapis.com/"
	providerVertex   = analytics.ProviderVertex
	// Gemini API 직접 호출의 분석 공급자 이름은 analytics 닫힌 집합의 gemini_api다.
	providerGemini = analytics.ProviderGeminiAPI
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
	ThinkingLevel string // 빈 값은 LOW이며 low·medium·high는 대소문자를 구분하지 않는다.
}

// GeminiAPIConfig는 API 키로 Gemini API(generativelanguage.googleapis.com)를 직접 호출하는 설정이다.
type GeminiAPIConfig struct {
	Recorder      analytics.Recorder
	APIKey        string
	Model         string
	ThinkingLevel string
}

type Client struct {
	recorder      analytics.Recorder
	provider      analytics.Provider
	region        string
	models        modelService
	model         string
	thinkingLevel genai.ThinkingLevel
	// Gemini API countTokens는 systemInstruction·tools·generationConfig를 받지 않는다.
	countContentsOnly bool
	// Gemini API는 최종 답에 grounding 근거가 붙지 않으면 groundingMetadata를 통째로 생략해 검색 실행이 보이지 않는다.
	// server-side tool 호출을 응답 part로 받아 검색 실행을 관측한다. Vertex는 이 옵션을 지원하지 않는다.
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

	sdkClient, err := genai.NewClient(ctx, &genai.ClientConfig{
		Backend:     genai.BackendVertexAI,
		Project:     project,
		Location:    location,
		HTTPOptions: clientHTTPOptions("", vertexAPIVersion),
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

// clientHTTPOptions는 두 백엔드의 client 단위 SDK 옵션이다. 빈 baseURL은 SDK 기본 endpoint다.
// SDK HTTP 재시도를 시도 1회로 고정해 생성·countTokens 요청을 재전송하지 않는다.
// 고정한 SDK는 RetryOptions가 없어도 한 번만 시도하지만 SDK 기본값이 바뀌어도 유지되도록 명시한다.
func clientHTTPOptions(baseURL, apiVersion string) genai.HTTPOptions {
	return genai.HTTPOptions{
		BaseURL:      baseURL,
		APIVersion:   apiVersion,
		RetryOptions: &genai.HTTPRetryOptions{Attempts: new(int32(1))},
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

// SupportsVideoInput은 네이티브 YouTube 영상 전체 입력의 지원 여부를 반환한다.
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
