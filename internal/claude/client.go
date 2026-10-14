// Package claude는 ChatBotGo의 Anthropic Claude Messages API 대화 제공자를 구현한다.
package claude

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/anthropics/anthropic-sdk-go"
	"github.com/anthropics/anthropic-sdk-go/option"
	"github.com/anthropics/anthropic-sdk-go/packages/ssestream"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const analyticsProvider = "anthropic"

type messageService interface {
	NewStreaming(context.Context, anthropic.MessageNewParams, ...option.RequestOption) *ssestream.Stream[anthropic.MessageStreamEventUnion]
	CountTokens(context.Context, anthropic.MessageCountTokensParams, ...option.RequestOption) (*anthropic.MessageTokensCount, error)
}

type Config struct {
	Recorder analytics.Recorder
	Logger   *slog.Logger
	APIKey   string
	Model    string
	// WorkspaceID는 workspace에 묶이지 않은 키가 요청마다 보내야 하는 anthropic-workspace-id 값이다.
	// workspace 전용 키는 비워 둔다.
	WorkspaceID string
	// Effort는 비어 있으면 모델 기본값을 쓴다. low, medium, high, xhigh, max만 허용한다.
	Effort string
	// BaseURL은 테스트용 endpoint override이며 비어 있으면 공식 Claude API를 사용한다.
	BaseURL string
}

type Client struct {
	recorder analytics.Recorder
	logger   *slog.Logger
	messages messageService
	model    string
	effort   anthropic.OutputConfigEffort
}

var _ interface {
	Complete(context.Context, *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
	CompleteStream(context.Context, *cliproxy.CompletionRequest, cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error)
	CountInputTokens(context.Context, *cliproxy.CompletionRequest) (int, error)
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

	// SDK 기본값은 ANTHROPIC_* env·로컬 profile·WIF를 암묵적으로 읽으므로 끄고 설정 키만 쓴다.
	// SDK 재시도는 CLIProxy와 같이 끈다. 실패는 호출자에게 그대로 드러낸다.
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

// ParseEffort는 Claude output_config.effort 값을 검증한다. 빈 값은 모델 기본값을 뜻한다.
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

func (*Client) SupportsStructuredOutputs() bool {
	return true
}

// SupportsVideoInput는 false다. Claude Messages API는 YouTube 영상 입력을 받지 않는다.
func (*Client) SupportsVideoInput() bool {
	return false
}
