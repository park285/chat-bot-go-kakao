package claude

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/anthropics/anthropic-sdk-go/v2"
	"github.com/anthropics/anthropic-sdk-go/v2/option"
	"github.com/anthropics/anthropic-sdk-go/v2/packages/ssestream"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const analyticsProvider = analytics.ProviderAnthropic

type messageService interface {
	NewStreaming(context.Context, anthropic.MessageNewParams, ...option.RequestOption) *ssestream.Stream[anthropic.MessageStreamEventUnion]
	CountTokens(context.Context, anthropic.MessageCountTokensParams, ...option.RequestOption) (*anthropic.MessageTokensCount, error)
}

type Config struct {
	Recorder    analytics.Recorder
	Logger      *slog.Logger
	APIKey      string
	Model       string
	WorkspaceID string
	Effort      string
	BaseURL     string
}

type Client struct {
	recorder analytics.Recorder
	logger   *slog.Logger
	messages messageService
	model    string
	effort   anthropic.OutputConfigEffort
}

var _ interface {
	Complete(context.Context, *ai.CompletionRequest) (ai.CompletionResult, error)
	CountInputTokens(context.Context, *ai.CompletionRequest) (int, error)
} = (*Client)(nil)

func NewClient(cfg Config) (*Client, error) {
	apiKey := strings.TrimSpace(cfg.APIKey)
	model := strings.TrimSpace(cfg.Model)

	if apiKey == "" {
		return nil, errors.New("claude api key is required")
	}

	if model == "" {
		return nil, errors.New("claude model is required")
	}

	effort, err := ParseEffort(cfg.Effort)
	if err != nil {
		return nil, err
	}

	opts := []option.RequestOption{
		option.WithoutEnvironmentDefaults(),
		option.WithAPIKey(apiKey),
		option.WithMaxRetries(0),
	}

	if workspaceID := strings.TrimSpace(cfg.WorkspaceID); workspaceID != "" {
		opts = append(opts, option.WithHeader("anthropic-workspace-id", workspaceID))
	}

	if baseURL := strings.TrimSpace(cfg.BaseURL); baseURL != "" {
		opts = append(opts, option.WithBaseURL(baseURL))
	}

	sdkClient := anthropic.NewClient(opts...)

	return &Client{recorder: cfg.Recorder, logger: cfg.Logger, messages: &sdkClient.Messages, model: model, effort: effort}, nil
}

func ParseEffort(value string) (anthropic.OutputConfigEffort, error) {
	switch effort := anthropic.OutputConfigEffort(strings.ToLower(strings.TrimSpace(value))); effort {
	case "",
		anthropic.OutputConfigEffortLow,
		anthropic.OutputConfigEffortMedium,
		anthropic.OutputConfigEffortHigh,
		anthropic.OutputConfigEffortXhigh,
		anthropic.OutputConfigEffortMax:
		return effort, nil
	default:
		return "", errors.New("claude effort must be low, medium, high, xhigh, or max")
	}
}

func (*Client) SupportsVideoInput() bool {
	return false
}
