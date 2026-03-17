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
	Messages       []Message
	CacheKey       string
	AllowWebSearch bool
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

func NewClient(baseURL, apiKey, defaultModel, reasoningEffort string, temperature float64, opt any) *Client {
	normalizedOpt := withDefaultClientOptions(opt)

	client := openai.NewClient(
		option.WithBaseURL(normalizeBaseURL(baseURL)),
		option.WithAPIKey(strings.TrimSpace(apiKey)),
		option.WithHTTPClient(newHTTPClient(normalizedOpt)),
	)

	return &Client{
		openai:          &client,
		defaultModel:    strings.TrimSpace(defaultModel),
		reasoningEffort: shared.ReasoningEffort(strings.TrimSpace(reasoningEffort)),
		temperature:     temperature,
		breaker:         newResponseBreaker("cliproxy.responses", normalizedOpt),
		logger:          normalizedOpt.Logger,
	}
}

func withDefaultClientOptions(opt any) ClientOptions {
	normalizedOpt := clientOptionsValue(opt)

	normalizedOpt.Timeout = defaultPositiveDuration(normalizedOpt.Timeout, 45*time.Second)
	normalizedOpt.DialTimeout = defaultPositiveDuration(normalizedOpt.DialTimeout, 3*time.Second)
	normalizedOpt.ResponseHeaderTimeout = defaultPositiveDuration(normalizedOpt.ResponseHeaderTimeout, 5*time.Second)
	normalizedOpt.IdleConnTimeout = defaultPositiveDuration(normalizedOpt.IdleConnTimeout, 90*time.Second)
	normalizedOpt.MaxIdleConns = defaultPositiveInt(normalizedOpt.MaxIdleConns, 20)
	normalizedOpt.MaxIdleConnsPerHost = defaultPositiveInt(normalizedOpt.MaxIdleConnsPerHost, 20)
	normalizedOpt.BreakerInterval = defaultPositiveDuration(normalizedOpt.BreakerInterval, time.Minute)
	normalizedOpt.BreakerOpenTimeout = defaultPositiveDuration(normalizedOpt.BreakerOpenTimeout, 30*time.Second)
	normalizedOpt.BreakerFailureCount = defaultPositiveUint32(normalizedOpt.BreakerFailureCount, 5)
	normalizedOpt.BreakerHalfOpenMax = defaultPositiveUint32(normalizedOpt.BreakerHalfOpenMax, 1)

	return normalizedOpt
}

func clientOptionsValue(opt any) ClientOptions {
	switch value := opt.(type) {
	case nil:
		return ClientOptions{}
	case ClientOptions:
		return value
	case *ClientOptions:
		if value == nil {
			return ClientOptions{}
		}

		return *value
	default:
		return ClientOptions{}
	}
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

func newHTTPClient(opt any) *http.Client {
	normalizedOpt := withDefaultClientOptions(opt)

	return &http.Client{
		Timeout:   normalizedOpt.Timeout,
		Transport: newTransport(normalizedOpt),
	}
}

func newResponseBreaker(name string, opt any) *gobreaker.CircuitBreaker[string] {
	normalizedOpt := withDefaultClientOptions(opt)

	if !normalizedOpt.BreakerEnabled {
		return nil
	}

	return gobreaker.NewCircuitBreaker[string](gobreaker.Settings{
		Name:        name,
		Interval:    normalizedOpt.BreakerInterval,
		Timeout:     normalizedOpt.BreakerOpenTimeout,
		MaxRequests: normalizedOpt.BreakerHalfOpenMax,
		ReadyToTrip: func(counts gobreaker.Counts) bool {
			return counts.ConsecutiveFailures >= normalizedOpt.BreakerFailureCount
		},
		OnStateChange: func(name string, from, to gobreaker.State) {
			if normalizedOpt.Logger != nil {
				normalizedOpt.Logger.Warn("cliproxy_breaker_state_changed",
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

func newTransport(opt any) *http.Transport {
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

func (c *Client) Complete(ctx context.Context, req CompletionRequest) (string, error) {
	params := responses.ResponseNewParams{
		Model:       c.defaultModel,
		Input:       responses.ResponseNewParamsInputUnion{OfInputItemList: convertMessages(req.Messages)},
		Temperature: openai.Float(c.temperature),
	}
	if req.AllowWebSearch {
		params.ToolChoice = responses.ResponseNewParamsToolChoiceUnion{OfToolChoiceMode: openai.Opt(responses.ToolChoiceOptionsAuto)}
		params.Tools = []responses.ToolUnionParam{{
			OfWebSearch: &responses.WebSearchToolParam{
				Type: responses.WebSearchToolTypeWebSearch,
			},
		}}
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
