package cliproxy

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net"
	"net/http"
	"strings"
	"time"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/option"
	"github.com/openai/openai-go/v3/responses"
	"github.com/openai/openai-go/v3/shared"
	"github.com/sony/gobreaker/v2"
)

type Message struct {
	Role    string `json:"role"`
	Content string `json:"content"`
}

type CompletionRequest struct {
	Messages []Message
	CacheKey string
}

type Client struct {
	openai          *openai.Client
	defaultModel    string
	reasoningEffort shared.ReasoningEffort
	temperature     float64
	breaker         *gobreaker.CircuitBreaker[string]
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

func NewClient(baseURL, apiKey, defaultModel, reasoningEffort string, temperature float64, opt ClientOptions) *Client {
	opt = withDefaultClientOptions(opt)

	client := openai.NewClient(
		option.WithBaseURL(normalizeBaseURL(baseURL)),
		option.WithAPIKey(strings.TrimSpace(apiKey)),
		option.WithHTTPClient(newHTTPClient(opt)),
	)
	return &Client{
		openai:          &client,
		defaultModel:    strings.TrimSpace(defaultModel),
		reasoningEffort: shared.ReasoningEffort(strings.TrimSpace(reasoningEffort)),
		temperature:     temperature,
		breaker:         newResponseBreaker("cliproxy.responses", opt),
		logger:          opt.Logger,
	}
}

func withDefaultClientOptions(opt ClientOptions) ClientOptions {
	opt.Timeout = defaultPositiveDuration(opt.Timeout, 45*time.Second)
	opt.DialTimeout = defaultPositiveDuration(opt.DialTimeout, 3*time.Second)
	opt.ResponseHeaderTimeout = defaultPositiveDuration(opt.ResponseHeaderTimeout, 5*time.Second)
	opt.IdleConnTimeout = defaultPositiveDuration(opt.IdleConnTimeout, 90*time.Second)
	opt.MaxIdleConns = defaultPositiveInt(opt.MaxIdleConns, 20)
	opt.MaxIdleConnsPerHost = defaultPositiveInt(opt.MaxIdleConnsPerHost, 20)
	opt.BreakerInterval = defaultPositiveDuration(opt.BreakerInterval, time.Minute)
	opt.BreakerOpenTimeout = defaultPositiveDuration(opt.BreakerOpenTimeout, 30*time.Second)
	opt.BreakerFailureCount = defaultPositiveUint32(opt.BreakerFailureCount, 5)
	opt.BreakerHalfOpenMax = defaultPositiveUint32(opt.BreakerHalfOpenMax, 1)
	return opt
}

func defaultPositiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}
	return fallback
}

func defaultPositiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}
	return fallback
}

func defaultPositiveUint32(value, fallback uint32) uint32 {
	if value > 0 {
		return value
	}
	return fallback
}

func newHTTPClient(opt ClientOptions) *http.Client {
	return &http.Client{
		Timeout:   opt.Timeout,
		Transport: newTransport(opt),
	}
}

func newResponseBreaker(name string, opt ClientOptions) *gobreaker.CircuitBreaker[string] {
	if !opt.BreakerEnabled {
		return nil
	}
	return gobreaker.NewCircuitBreaker[string](gobreaker.Settings{
		Name:        name,
		Interval:    opt.BreakerInterval,
		Timeout:     opt.BreakerOpenTimeout,
		MaxRequests: opt.BreakerHalfOpenMax,
		ReadyToTrip: func(counts gobreaker.Counts) bool { return counts.ConsecutiveFailures >= opt.BreakerFailureCount },
		OnStateChange: func(name string, from gobreaker.State, to gobreaker.State) {
			if opt.Logger != nil {
				opt.Logger.Warn("cliproxy breaker state changed",
					slog.String("breaker", name),
					slog.String("from", from.String()),
					slog.String("to", to.String()),
				)
			}
		},
		IsExcluded: func(err error) bool {
			return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
		},
	})
}

func newTransport(opt ClientOptions) *http.Transport {
	return &http.Transport{
		MaxIdleConns:          opt.MaxIdleConns,
		MaxIdleConnsPerHost:   opt.MaxIdleConnsPerHost,
		IdleConnTimeout:       opt.IdleConnTimeout,
		ResponseHeaderTimeout: opt.ResponseHeaderTimeout,
		DialContext: (&net.Dialer{
			Timeout:   opt.DialTimeout,
			KeepAlive: 30 * time.Second,
		}).DialContext,
		TLSHandshakeTimeout: 5 * time.Second,
	}
}

func (c *Client) Complete(ctx context.Context, req CompletionRequest) (string, error) {
	params := responses.ResponseNewParams{
		Model:       c.defaultModel,
		Input:       responses.ResponseNewParamsInputUnion{OfInputItemList: convertMessages(req.Messages)},
		Temperature: openai.Float(c.temperature),
		ToolChoice:  responses.ResponseNewParamsToolChoiceUnion{OfToolChoiceMode: openai.Opt(responses.ToolChoiceOptionsAuto)},
		Tools: []responses.ToolUnionParam{{
			OfWebSearch: &responses.WebSearchToolParam{
				Type: responses.WebSearchToolTypeWebSearch,
			},
		}},
	}
	if c.reasoningEffort != "" {
		params.Reasoning = shared.ReasoningParam{Effort: c.reasoningEffort}
	}
	if cacheKey := strings.TrimSpace(req.CacheKey); cacheKey != "" {
		params.PromptCacheKey = openai.String(cacheKey)
	}

	if c.breaker == nil {
		response, err := c.openai.Responses.New(ctx, params)
		if err != nil {
			return "", fmt.Errorf("create completion response: %w", err)
		}
		return strings.TrimSpace(response.OutputText()), nil
	}
	output, err := c.breaker.Execute(func() (string, error) {
		response, err := c.openai.Responses.New(ctx, params)
		if err != nil {
			return "", fmt.Errorf("create completion response: %w", err)
		}
		return strings.TrimSpace(response.OutputText()), nil
	})
	if err != nil {
		return "", fmt.Errorf("execute completion breaker: %w", err)
	}
	return output, nil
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
