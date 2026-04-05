package cliproxy

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net"
	"net/http"
	"strings"
	"sync"
	"time"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/option"
	"github.com/openai/openai-go/v3/responses"
	"github.com/openai/openai-go/v3/shared"

	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
)

type FirstTokenFunc func()

type Message struct {
	Role    string `json:"role"`
	Content string `json:"content"`
}

type ResponseFormat struct {
	Name   string
	Schema map[string]any
	Strict bool
}

type CompletionRequest struct {
	Messages        []Message
	CacheKey        string
	AllowWebSearch  bool
	ReasoningEffort string
	Model           string
	Temperature     *float64
	ResponseFormat  *ResponseFormat
}

type TokenUsage struct {
	InputTokens     int
	OutputTokens    int
	TotalTokens     int
	CachedInput     int
	ReasoningOutput int
}

type CompletionResult struct {
	Text  string
	Usage TokenUsage
	Model string
}

type ImageCompletionRequest struct {
	Messages  []Message
	ImageData []byte
	MIMEType  string
}

type Client struct {
	openai          *openai.Client
	streamOpenai    *openai.Client // 스트리밍 전용 클라이언트
	defaultModel    string
	reasoningEffort shared.ReasoningEffort
	temperature     float64
	breaker         *responseBreaker
	logger          *slog.Logger
}

type ClientOptions struct {
	Logger                *slog.Logger
	Timeout               time.Duration
	DialTimeout           time.Duration
	ResponseHeaderTimeout time.Duration
	IdleConnTimeout       time.Duration
	MaxIdleConns          int
	MaxIdleConnsPerHost   int
	BreakerEnabled        bool
	BreakerInterval       time.Duration
	BreakerOpenTimeout    time.Duration
	BreakerFailureCount   uint32
	BreakerHalfOpenMax    uint32
}

func NewClient(baseURL, apiKey, defaultModel, reasoningEffort string, temperature float64, opt *ClientOptions) *Client {
	normalizedOpt := withDefaultClientOptions(opt)
	normalizedOptPtr := &normalizedOpt
	transport := newTransport(normalizedOptPtr)

	commonOpts := []option.RequestOption{
		option.WithBaseURL(normalizeBaseURL(baseURL)),
		option.WithAPIKey(strings.TrimSpace(apiKey)),
	}

	// non-streaming 클라이언트: http.Client.Timeout 적용
	client := openai.NewClient(append(commonOpts, option.WithHTTPClient(&http.Client{
		Timeout:   normalizedOpt.Timeout,
		Transport: transport,
	}))...)

	// 스트리밍 전용 클라이언트: http.Client.Timeout 비활성 (context deadline만 사용)
	streamClient := openai.NewClient(append(commonOpts, option.WithHTTPClient(&http.Client{
		Timeout:   0,
		Transport: transport,
	}))...)

	return &Client{
		openai:          &client,
		streamOpenai:    &streamClient,
		defaultModel:    strings.TrimSpace(defaultModel),
		reasoningEffort: shared.ReasoningEffort(strings.TrimSpace(reasoningEffort)),
		temperature:     temperature,
		breaker:         newResponseBreaker("cliproxy.responses", normalizedOptPtr),
		logger:          normalizedOpt.Logger,
	}
}

func withDefaultClientOptions(opt *ClientOptions) ClientOptions {
	normalizedOpt := ClientOptions{}

	if opt != nil {
		normalizedOpt = *opt
	}

	normalizedOpt.Timeout = defaults.PositiveDuration(normalizedOpt.Timeout, time.Minute)
	normalizedOpt.DialTimeout = defaults.PositiveDuration(normalizedOpt.DialTimeout, 3*time.Second)
	normalizedOpt.ResponseHeaderTimeout = defaults.PositiveDuration(normalizedOpt.ResponseHeaderTimeout, 5*time.Second)
	normalizedOpt.IdleConnTimeout = defaults.PositiveDuration(normalizedOpt.IdleConnTimeout, 90*time.Second)
	normalizedOpt.MaxIdleConns = defaults.PositiveInt(normalizedOpt.MaxIdleConns, 20)
	normalizedOpt.MaxIdleConnsPerHost = defaults.PositiveInt(normalizedOpt.MaxIdleConnsPerHost, 20)
	normalizedOpt.BreakerInterval = defaults.PositiveDuration(normalizedOpt.BreakerInterval, time.Minute)
	normalizedOpt.BreakerOpenTimeout = defaults.PositiveDuration(normalizedOpt.BreakerOpenTimeout, 30*time.Second)
	normalizedOpt.BreakerFailureCount = defaultPositiveUint32(normalizedOpt.BreakerFailureCount, 5)
	normalizedOpt.BreakerHalfOpenMax = defaultPositiveUint32(normalizedOpt.BreakerHalfOpenMax, 1)

	return normalizedOpt
}

func defaultPositiveUint32(value, fallback uint32) uint32 {
	if value > 0 {
		return value
	}

	return fallback
}

var errResponseBreakerOpen = errors.New("cliproxy response breaker open")

type responseBreakerState string

const (
	responseBreakerStateClosed   responseBreakerState = "closed"
	responseBreakerStateOpen     responseBreakerState = "open"
	responseBreakerStateHalfOpen responseBreakerState = "half_open"
)

type responseBreaker struct {
	mu                  sync.Mutex
	name                string
	logger              *slog.Logger
	interval            time.Duration
	openTimeout         time.Duration
	failureThreshold    uint32
	halfOpenMaxRequests uint32
	state               responseBreakerState
	consecutiveFailures uint32
	halfOpenRequests    uint32
	openedAt            time.Time
	lastResetAt         time.Time
}

func newResponseBreaker(name string, opt *ClientOptions) *responseBreaker {
	normalizedOpt := withDefaultClientOptions(opt)

	if !normalizedOpt.BreakerEnabled {
		return nil
	}

	return &responseBreaker{
		name:                name,
		logger:              normalizedOpt.Logger,
		interval:            normalizedOpt.BreakerInterval,
		openTimeout:         normalizedOpt.BreakerOpenTimeout,
		failureThreshold:    normalizedOpt.BreakerFailureCount,
		halfOpenMaxRequests: normalizedOpt.BreakerHalfOpenMax,
		state:               responseBreakerStateClosed,
		lastResetAt:         time.Now().UTC(),
	}
}

func newTransport(opt *ClientOptions) *http.Transport {
	normalizedOpt := withDefaultClientOptions(opt)

	return &http.Transport{
		MaxIdleConns:          normalizedOpt.MaxIdleConns,
		MaxIdleConnsPerHost:   normalizedOpt.MaxIdleConnsPerHost,
		IdleConnTimeout:       normalizedOpt.IdleConnTimeout,
		ResponseHeaderTimeout: normalizedOpt.ResponseHeaderTimeout,
		DialContext: (&net.Dialer{
			Timeout:   normalizedOpt.DialTimeout,
			KeepAlive: 30 * time.Second,
		}).DialContext,
		TLSHandshakeTimeout: 5 * time.Second,
	}
}

func (c *Client) Complete(ctx context.Context, req *CompletionRequest) (CompletionResult, error) {
	resolvedModel := c.resolvedModel(req)
	params := c.buildResponseParams(req)

	if c.breaker == nil {
		response, err := c.openai.Responses.New(ctx, params)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create completion response: %w", err)
		}

		return completionResultFromResponse(response, resolvedModel), nil
	}

	output, err := executeWithBreaker(c.breaker, func() (CompletionResult, error) {
		response, err := c.openai.Responses.New(ctx, params)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("create completion response: %w", err)
		}

		return completionResultFromResponse(response, resolvedModel), nil
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute completion breaker: %w", err)
	}

	return output, nil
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

func (c *Client) buildResponseParams(req *CompletionRequest) responses.ResponseNewParams {
	model := c.defaultModel

	if override := strings.TrimSpace(req.Model); override != "" {
		model = override
	}

	temperature := c.temperature

	if req.Temperature != nil {
		temperature = *req.Temperature
	}

	params := responses.ResponseNewParams{
		Model:       model,
		Input:       responses.ResponseNewParamsInputUnion{OfInputItemList: convertMessages(req.Messages)},
		Temperature: openai.Float(temperature),
	}

	if req.AllowWebSearch {
		params.ToolChoice = responses.ResponseNewParamsToolChoiceUnion{OfToolChoiceMode: openai.Opt(responses.ToolChoiceOptionsAuto)}
		params.Tools = []responses.ToolUnionParam{{
			OfWebSearch: &responses.WebSearchToolParam{
				Type: responses.WebSearchToolTypeWebSearch,
			},
		}}
	}

	if req.ResponseFormat != nil {
		params.Text = responses.ResponseTextConfigParam{
			Format: responses.ResponseFormatTextConfigUnionParam{
				OfJSONSchema: &responses.ResponseFormatTextJSONSchemaConfigParam{
					Name:   strings.TrimSpace(req.ResponseFormat.Name),
					Schema: req.ResponseFormat.Schema,
					Strict: openai.Bool(req.ResponseFormat.Strict),
				},
			},
		}
	}

	// 요청별 오버라이드가 있으면 클라이언트 기본값 대신 사용한다.
	effort := c.reasoningEffort

	if override := shared.ReasoningEffort(strings.TrimSpace(req.ReasoningEffort)); override != "" {
		effort = override
	}

	if effort != "" {
		params.Reasoning = shared.ReasoningParam{Effort: effort}
	}

	if cacheKey := strings.TrimSpace(req.CacheKey); cacheKey != "" {
		params.PromptCacheKey = openai.String(cacheKey)
	}

	return params
}

func (c *Client) CompleteStream(ctx context.Context, req *CompletionRequest, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	resolvedModel := c.resolvedModel(req)
	params := c.buildResponseParams(req)

	if c.breaker == nil {
		output, err := c.runStream(ctx, &params, resolvedModel, onFirstToken)
		if err != nil {
			return CompletionResult{}, fmt.Errorf("streaming completion: %w", err)
		}

		return output, nil
	}

	output, err := executeWithBreaker(c.breaker, func() (CompletionResult, error) {
		return c.runStream(ctx, &params, resolvedModel, onFirstToken)
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("execute streaming breaker: %w", err)
	}

	return output, nil
}

func (c *Client) runStream(ctx context.Context, params *responses.ResponseNewParams, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	stream := c.streamOpenai.Responses.NewStreaming(ctx, *params)

	defer func() { _ = stream.Close() }() //nolint:errcheck // 스트림 종료 에러는 무시해도 안전하다.

	var buf strings.Builder

	var usage TokenUsage

	model := strings.TrimSpace(requestedModel)

	notified := false

	for stream.Next() {
		event := stream.Current()

		switch event.Type {
		case "response.completed":
			completed := event.AsResponseCompleted()

			usage = tokenUsageFromResponse(&completed.Response.Usage)
			if completedModel := strings.TrimSpace(completed.Response.Model); completedModel != "" {
				model = completedModel
			}
		case "response.output_text.delta":
			if !notified && onFirstToken != nil {
				onFirstToken()

				notified = true
			}

			buf.WriteString(event.Delta)
		default:
			continue
		}
	}

	if err := stream.Err(); err != nil {
		return CompletionResult{}, fmt.Errorf("streaming completion: %w", err)
	}

	return CompletionResult{
		Text:  strings.TrimSpace(buf.String()),
		Usage: usage,
		Model: model,
	}, nil
}

func executeWithBreaker[T any](b *responseBreaker, fn func() (T, error)) (T, error) {
	var zero T

	if b == nil {
		output, err := fn()
		if err != nil {
			return zero, fmt.Errorf("response breaker execute: %w", err)
		}

		return output, nil
	}

	if err := b.beforeExecute(); err != nil {
		return zero, fmt.Errorf("response breaker before execute: %w", err)
	}

	output, err := fn()
	b.afterExecute(err)

	if err != nil {
		return zero, fmt.Errorf("response breaker execute: %w", err)
	}

	return output, nil
}

func completionResultFromResponse(response *responses.Response, requestedModel string) CompletionResult {
	if response == nil {
		return CompletionResult{Model: strings.TrimSpace(requestedModel)}
	}

	model := strings.TrimSpace(response.Model)
	if model == "" {
		model = strings.TrimSpace(requestedModel)
	}

	return CompletionResult{
		Text:  strings.TrimSpace(response.OutputText()),
		Usage: tokenUsageFromResponse(&response.Usage),
		Model: model,
	}
}

func tokenUsageFromResponse(usage *responses.ResponseUsage) TokenUsage {
	if usage == nil {
		return TokenUsage{}
	}

	return TokenUsage{
		InputTokens:     int(usage.InputTokens),
		OutputTokens:    int(usage.OutputTokens),
		TotalTokens:     int(usage.TotalTokens),
		CachedInput:     int(usage.InputTokensDetails.CachedTokens),
		ReasoningOutput: int(usage.OutputTokensDetails.ReasoningTokens),
	}
}

func (b *responseBreaker) beforeExecute() error {
	b.mu.Lock()
	defer b.mu.Unlock()

	now := time.Now().UTC()
	b.maybeResetCounts(now)

	if b.state == responseBreakerStateOpen {
		if now.Sub(b.openedAt) < b.openTimeout {
			return errResponseBreakerOpen
		}

		b.transitionState(responseBreakerStateHalfOpen)

		b.halfOpenRequests = 0
	}

	if b.state == responseBreakerStateHalfOpen {
		if b.halfOpenRequests >= b.halfOpenMaxRequests {
			return errResponseBreakerOpen
		}

		b.halfOpenRequests++
	}

	return nil
}

func (b *responseBreaker) afterExecute(err error) {
	if b == nil || breakerExcludesError(err) {
		return
	}

	b.mu.Lock()
	defer b.mu.Unlock()

	if err == nil {
		b.consecutiveFailures = 0
		b.halfOpenRequests = 0

		b.lastResetAt = time.Now().UTC()
		if b.state != responseBreakerStateClosed {
			b.transitionState(responseBreakerStateClosed)
		}

		return
	}

	if b.state == responseBreakerStateHalfOpen {
		b.openedAt = time.Now().UTC()
		b.transitionState(responseBreakerStateOpen)

		return
	}

	b.consecutiveFailures++
	if b.consecutiveFailures >= b.failureThreshold {
		b.openedAt = time.Now().UTC()
		b.transitionState(responseBreakerStateOpen)
	}
}

func (b *responseBreaker) maybeResetCounts(now time.Time) {
	if b.state != responseBreakerStateClosed || b.interval <= 0 {
		return
	}

	if now.Sub(b.lastResetAt) < b.interval {
		return
	}

	b.consecutiveFailures = 0
	b.lastResetAt = now
}

func (b *responseBreaker) transitionState(next responseBreakerState) {
	if b.state == next {
		return
	}

	previous := b.state

	b.state = next

	if b.logger != nil {
		b.logger.Warn("cliproxy_breaker_state_changed",
			slog.String("breaker", b.name),
			slog.String("from", string(previous)),
			slog.String("to", string(next)),
		)
	}
}

func breakerExcludesError(err error) bool {
	return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
}

func convertMessages(messages []Message) responses.ResponseInputParam {
	result := make(responses.ResponseInputParam, 0, len(messages))
	for _, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		result = append(result, responses.ResponseInputItemParamOfMessage(content, responseRole(message.Role)))
	}

	return result
}

func responseRole(role string) responses.EasyInputMessageRole {
	switch strings.ToLower(strings.TrimSpace(role)) {
	case "assistant":
		return responses.EasyInputMessageRoleAssistant
	case "system":
		return responses.EasyInputMessageRoleSystem
	default:
		return responses.EasyInputMessageRoleUser
	}
}

func normalizeBaseURL(baseURL string) string {
	baseURL = strings.TrimRight(strings.TrimSpace(baseURL), "/")
	if baseURL == "" {
		return ""
	}

	if strings.HasSuffix(baseURL, "/v1") {
		return baseURL
	}

	return baseURL + "/v1"
}
