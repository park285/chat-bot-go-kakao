package cliproxy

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
	"github.com/park285/shared-go/v2/pkg/llm/openaipreset"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func breakerExcludedDomainErrors() []error {
	return []error{
		sharedllm.ErrOpenAIEmptyOutput,
		ErrMalformedModelOutput,
		ErrNoGeneratedImage,
		ErrImageGenerationRefused,
		ErrResponseOutputTooLarge,
	}
}

type Client struct {
	recorder           analytics.Recorder
	openai             *openai.Client
	streamOpenai       *openai.Client // 스트리밍 전용 클라이언트
	streamHTTP         *http.Client
	imagesHTTP         *http.Client
	responsesPreset    *openaipreset.Client
	responsesPresetErr error
	baseURL            string
	apiKey             string
	defaultModel       string
	reasoningEffort    shared.ReasoningEffort
	temperature        float64
	breaker            *responseBreaker
	logger             *slog.Logger
	provider           provider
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

func NewClient(baseURL, apiKey, defaultModel, reasoningEffort string, _ float64, opt *ClientOptions) *Client {
	normalizedOpt := withDefaultClientOptions(opt)
	normalizedOptPtr := &normalizedOpt
	transport := newTransport(normalizedOptPtr)
	resolvedProvider := resolveProvider(normalizedOpt.Provider, baseURL)
	normalizedBaseURL := normalizeBaseURLForProvider(resolvedProvider, baseURL)

	commonOpts := []option.RequestOption{
		option.WithBaseURL(normalizedBaseURL),
		option.WithAPIKey(strings.TrimSpace(apiKey)),
	}

	if resolvedProvider == providerGoogleChatCompletions {
		commonOpts = append(commonOpts, option.WithHeader("x-goog-api-client", "chat-bot-go-kakao-openai/1.0"))
	}

	nonStreamHTTP := &http.Client{
		Timeout:   normalizedOpt.Timeout,
		Transport: transport,
	}
	client := openai.NewClient(append(commonOpts, option.WithHTTPClient(nonStreamHTTP))...)

	streamClient := openai.NewClient(append(commonOpts, option.WithHTTPClient(&http.Client{
		Timeout:   0,
		Transport: transport,
	}))...)
	streamHTTP := &http.Client{
		Timeout:   0,
		Transport: transport,
	}
	imagesHTTP := newImagesHTTPClient(transport, normalizedOpt.Timeout)
	responsesPreset, responsesPresetErr := newResponsesPreset(normalizedBaseURL, strings.TrimSpace(apiKey), strings.TrimSpace(defaultModel), nonStreamHTTP, resolvedProvider)

	return &Client{
		recorder:           normalizedOpt.Recorder,
		openai:             &client,
		streamOpenai:       &streamClient,
		streamHTTP:         streamHTTP,
		imagesHTTP:         imagesHTTP,
		responsesPreset:    responsesPreset,
		responsesPresetErr: responsesPresetErr,
		baseURL:            normalizedBaseURL,
		apiKey:             strings.TrimSpace(apiKey),
		defaultModel:       strings.TrimSpace(defaultModel),
		reasoningEffort:    shared.ReasoningEffort(strings.TrimSpace(reasoningEffort)),
		temperature:        fixedCompletionTemperature,
		breaker:            newResponseBreaker("cliproxy."+string(resolvedProvider), normalizedOptPtr, breakerExcludedDomainErrors()...),
		logger:             normalizedOpt.Logger,
		provider:           resolvedProvider,
	}
}

func (c *Client) ResponsesPresetErr() error {
	if c == nil {
		return nil
	}

	return c.responsesPresetErr
}

func (c *Client) Complete(ctx context.Context, req *CompletionRequest) (observedResult CompletionResult, observedErr error) {
	finish := c.observeCompletion(ctx, req, "generation")

	defer func() { finish(observedResult, observedErr) }()

	if c != nil && c.usesChatCompletions() {
		output, err := c.completeChatCompletions(ctx, req)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("complete chat completions: %w", err)
		}

		return output, nil
	}

	if hasCompletionInputImages(req) || (req != nil && (req.DisableRetries || req.RequireWebSearch)) {
		output, err := c.completeOpenAIResponsesDirect(ctx, req)
		if err != nil {
			return output, fmt.Errorf("complete responses directly: %w", err)
		}

		return output, nil
	}

	output, err := c.completeOpenAIResponsesWithPreset(ctx, req)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("complete responses with preset: %w", err)
	}

	return output, nil
}

func (c *Client) GenerateImage(ctx context.Context, req *ImageGenerationRequest) (observedResult *ImageGenerationResult, observedErr error) {
	if c == nil {
		return nil, errors.New("cliproxy client is nil")
	}

	finish := c.observeImage(ctx, req, "image_generation")

	defer func() { finish(observedResult, observedErr) }()

	if c.provider != providerOpenAIResponses {
		return nil, errors.New("cliproxy image generation requires responses provider")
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

	result, err := c.breaker.execute(ctx, func() (*ImageGenerationResult, error) {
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

func imageGenerationBreakerExempt(req *ImageGenerationRequest, err error) bool {
	return strings.TrimSpace(req.InputFidelity) != "" && IsProviderStatus(err, http.StatusBadRequest)
}

func (c *Client) resolvedModel(req *CompletionRequest) string {
	if req == nil {
		return strings.TrimSpace(c.defaultModel)
	}

	if override := strings.TrimSpace(req.Model); override != "" {
		return override
	}

	return strings.TrimSpace(c.defaultModel)
}

func (c *Client) CompleteStream(ctx context.Context, req *CompletionRequest, onFirstToken FirstTokenFunc) (observedResult CompletionResult, observedErr error) {
	finish := c.observeCompletion(ctx, req, "generation_stream")

	defer func() { finish(observedResult, observedErr) }()

	if c != nil && c.usesChatCompletions() {
		output, err := c.completeStreamChatCompletions(ctx, req, onFirstToken)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("complete chat completions stream: %w", err)
		}

		return output, nil
	}

	resolvedModel := c.resolvedModel(req)

	payload, err := c.buildStreamRequestBody(req)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("build streaming request body: %w", err)
	}

	if c.breakerForRequest(req) == nil {
		output, streamErr := c.runStream(ctx, payload, resolvedModel, onFirstToken)
		if streamErr != nil {
			return output, fmt.Errorf("streaming completion: %w", streamErr)
		}

		return output, nil
	}

	output, err := c.breakerForRequest(req).execute(ctx, func() (CompletionResult, error) {
		return c.runStream(ctx, payload, resolvedModel, onFirstToken)
	})
	if err != nil {
		return output, fmt.Errorf("execute streaming breaker: %w", err)
	}

	return output, nil
}

func (c *Client) breakerForRequest(req *CompletionRequest) *responseBreaker {
	if c == nil || (req != nil && req.DisableCircuitBreaker) {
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

func (c *Client) SupportsStructuredOutputs() bool {
	if c == nil {
		return true
	}

	return c.provider.supportsStrictStructuredOutputs() || c.provider.supportsPromptSchemaStructuredOutputs()
}

func (c *Client) SupportsNativeWebSearch() bool {
	return c != nil && c.provider == providerOpenAIResponses
}
