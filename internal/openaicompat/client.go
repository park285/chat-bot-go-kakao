package openaicompat

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"strings"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/option"
	"github.com/openai/openai-go/v3/shared"
	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func breakerExcludedDomainErrors() []error {
	return []error{
		sharedllm.ErrOpenAIEmptyOutput,
		ai.ErrMalformedModelOutput,
		ai.ErrNoGeneratedImage,
		ai.ErrImageGenerationRefused,
		ai.ErrResponseOutputTooLarge,
	}
}

type Client struct {
	recorder        analytics.Recorder
	openai          *openai.Client
	streamHTTP      *http.Client
	imagesHTTP      *http.Client
	baseURL         string
	apiKey          string
	defaultModel    string
	reasoningEffort shared.ReasoningEffort
	breaker         *responseBreaker
	logger          *slog.Logger
	provider        provider
}

func doHTTP(client *http.Client, req *http.Request) (*http.Response, error) {
	resp, err := client.Do(req)
	if err != nil {
		return nil, fmt.Errorf("execute http request: %w", err)
	}

	if resp == nil {
		return nil, errors.New("http client returned nil response")
	}

	return resp, nil
}

// NewClient는 provider와 Responses 기동 조건을 생성 시 검증한다. 인자 baseURL은 /v1까지 포함한 API root다.
func NewClient(baseURL, apiKey, defaultModel, reasoningEffort string, opt *ClientOptions) (*Client, error) {
	normalizedOpt := withDefaultClientOptions(opt)
	normalizedOptPtr := &normalizedOpt
	resolvedProvider := provider(strings.ToLower(strings.TrimSpace(normalizedOpt.Provider)))

	if resolvedProvider != providerOpenAIResponses && resolvedProvider != providerDeepSeekChatCompletions {
		return nil, fmt.Errorf("unsupported direct API provider %q", resolvedProvider)
	}

	if err := validateResponsesPreset(strings.TrimSpace(apiKey), strings.TrimSpace(defaultModel), resolvedProvider); err != nil {
		return nil, err
	}

	transport := newTransport(normalizedOptPtr)
	normalizedBaseURL := strings.TrimRight(strings.TrimSpace(baseURL), "/")

	// 생성은 모두 스트림으로 받으며, http.Client.Timeout은 본문 수신까지 포함한 요청 전체 상한이다.
	completionHTTP := &http.Client{
		Timeout:   normalizedOpt.Timeout,
		Transport: transport,
	}
	// 재전송은 awaitCompletionRetry 계약만 따른다.
	client := openai.NewClient(
		option.WithBaseURL(normalizedBaseURL),
		option.WithAPIKey(strings.TrimSpace(apiKey)),
		option.WithHTTPClient(completionHTTP),
		option.WithMaxRetries(0),
		option.WithMiddleware(boundProviderErrorBody),
	)

	streamHTTP := &http.Client{
		Timeout:   0,
		Transport: transport,
	}
	imagesHTTP := newImagesHTTPClient(transport, normalizedOpt.Timeout)

	return &Client{
		recorder:        normalizedOpt.Recorder,
		openai:          &client,
		streamHTTP:      streamHTTP,
		imagesHTTP:      imagesHTTP,
		baseURL:         normalizedBaseURL,
		apiKey:          strings.TrimSpace(apiKey),
		defaultModel:    strings.TrimSpace(defaultModel),
		reasoningEffort: shared.ReasoningEffort(strings.TrimSpace(reasoningEffort)),
		breaker:         newResponseBreaker("openaicompat."+string(resolvedProvider), normalizedOptPtr, breakerExcludedDomainErrors()...),
		logger:          normalizedOpt.Logger,
		provider:        resolvedProvider,
	}, nil
}

// ErrRequiredWebSearchNotObserved는 RequireWebSearch 요청이 완료된 web_search 호출 없이 끝났다는 요청 단위 결과다.
// 공급자 호출 자체는 정상 완료됐으므로 breaker와 analytics는 이 경우를 성공으로 집계한다.
var ErrRequiredWebSearchNotObserved = errors.New("openaicompat required web_search was not observed")

func (c *Client) Complete(ctx context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error) {
	result, err := c.complete(ctx, req)
	if err != nil {
		return result, err
	}

	if req != nil && req.RequireWebSearch && result.WebSearchCalls < 1 {
		return result, ErrRequiredWebSearchNotObserved
	}

	return result, nil
}

func (c *Client) complete(ctx context.Context, req *ai.CompletionRequest) (observedResult ai.CompletionResult, observedErr error) {
	finish := c.observeCompletion(ctx, req, "generation")

	defer func() { finish(observedResult, observedErr) }()

	if req != nil && len(req.InputVideoURLs) > 0 {
		return ai.CompletionResult{}, ai.ErrVideoInputUnsupported
	}

	if c == nil {
		return ai.CompletionResult{}, errors.New("openaicompat client is nil")
	}

	if c.usesChatCompletions() {
		output, err := c.completeChatCompletions(ctx, req)
		if err != nil {
			return ai.CompletionResult{}, fmt.Errorf("complete chat completions: %w", err)
		}

		return output, nil
	}

	resolvedModel := c.resolvedModel(req)

	payload, err := c.buildStreamRequestBody(req)
	if err != nil {
		return ai.CompletionResult{}, fmt.Errorf("build streaming request body: %w", err)
	}

	breaker := c.currentBreaker()
	if breaker == nil {
		output, streamErr := c.runStream(ctx, req, payload, resolvedModel)
		if streamErr != nil {
			return output, fmt.Errorf("streaming completion: %w", streamErr)
		}

		return output, nil
	}

	output, err := breaker.execute(ctx, func() (ai.CompletionResult, error) {
		return c.runStream(ctx, req, payload, resolvedModel)
	})
	if err != nil {
		return output, fmt.Errorf("execute streaming breaker: %w", err)
	}

	return output, nil
}

func (c *Client) GenerateImage(ctx context.Context, req *ai.ImageGenerationRequest) (observedResult *ai.ImageGenerationResult, observedErr error) {
	if c == nil {
		return nil, errors.New("openaicompat client is nil")
	}

	finish := c.observeImage(ctx, req, "image_generation")

	defer func() { finish(observedResult, observedErr) }()

	if c.provider != providerOpenAIResponses {
		return nil, errors.New("openaicompat image generation requires responses provider")
	}

	if err := validateImageGenerationRequest(req); err != nil {
		return nil, fmt.Errorf("validate image generation request: %w", err)
	}

	payload, err := c.buildImageGenerationRequestBody(req)
	if err != nil {
		return nil, fmt.Errorf("build image generation request body: %w", err)
	}

	model := c.resolvedImageGenerationModel(req)
	outputFormat := defaultImageGenerationOutputFormat(req.OutputFormat)

	if c.breaker == nil {
		result, streamErr := c.runImageGenerationStream(ctx, payload, model, outputFormat)
		if streamErr != nil {
			return nil, fmt.Errorf("create image generation response: %w", streamErr)
		}

		return result, nil
	}

	result, err := c.breaker.execute(ctx, func() (*ai.ImageGenerationResult, error) {
		result, streamErr := c.runImageGenerationStream(ctx, payload, model, outputFormat)
		if streamErr != nil && imageGenerationBreakerExempt(req, streamErr) {
			streamErr = excludeFromBreakerAccounting(streamErr)
		}

		if streamErr != nil {
			return nil, fmt.Errorf("image generation stream: %w", streamErr)
		}

		return result, nil
	})
	if err != nil {
		return nil, fmt.Errorf("execute image generation breaker: %w", err)
	}

	return result, nil
}

func imageGenerationBreakerExempt(req *ai.ImageGenerationRequest, err error) bool {
	return strings.TrimSpace(req.InputFidelity) != "" && ai.IsProviderStatus(err, http.StatusBadRequest)
}

func (c *Client) resolvedModel(req *ai.CompletionRequest) string {
	if req == nil {
		return strings.TrimSpace(c.defaultModel)
	}

	if override := strings.TrimSpace(req.Model); override != "" {
		return override
	}

	return strings.TrimSpace(c.defaultModel)
}

func (c *Client) currentBreaker() *responseBreaker {
	if c == nil {
		return nil
	}

	return c.breaker
}

func (c *Client) usesChatCompletions() bool {
	if c == nil {
		return false
	}

	return c.provider.usesChatCompletions()
}

func (c *Client) SupportsImageGeneration() bool {
	return c != nil && c.provider == providerOpenAIResponses
}

func (c *Client) SupportsNativeWebSearch() bool {
	return c != nil && c.provider == providerOpenAIResponses
}
