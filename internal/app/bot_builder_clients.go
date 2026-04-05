package app

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
)

//nolint:funlen,maintidx // 경계 클라이언트 배선은 초기화 경로의 명시성을 우선한다.
func buildBoundaryClients(in *botBuildInput) (boundaryClients, error) {
	guard, err := security.NewGuard(security.Config{
		Enabled:      in.Cfg.GuardEnabled,
		Threshold:    in.Cfg.GuardThreshold,
		RulepacksDir: in.Cfg.GuardRulepacksDir,
		CacheMaxSize: in.Cfg.GuardCacheSize,
		CacheTTL:     in.Cfg.GuardCacheTTL,
		OnReview: func(security.Evaluation) {
			if in.Metrics != nil {
				in.Metrics.ObserveGuardReview()
			}
		},
	}, in.Logger)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("create guard: %w", err)
	}

	cliProxyClient := cliproxy.NewClient(
		in.Cfg.CLIProxyBaseURL,
		in.Cfg.CLIProxyAPIKey,
		in.Cfg.CLIProxyModel,
		in.Cfg.CLIProxyReasoningEffort,
		in.Cfg.CLIProxyTemperature,
		&cliproxy.ClientOptions{
			Logger:                in.Logger,
			Timeout:               in.Cfg.CLIProxyTimeout,
			DialTimeout:           in.Cfg.CLIProxyDialTimeout,
			ResponseHeaderTimeout: in.Cfg.CLIProxyResponseHeaderTimeout,
			IdleConnTimeout:       in.Cfg.CLIProxyIdleConnTimeout,
			MaxIdleConns:          in.Cfg.CLIProxyMaxIdleConns,
			MaxIdleConnsPerHost:   in.Cfg.CLIProxyMaxIdleConnsPerHost,
			BreakerEnabled:        in.Cfg.CLIProxyBreakerEnabled,
			BreakerInterval:       in.Cfg.CLIProxyBreakerInterval,
			BreakerOpenTimeout:    in.Cfg.CLIProxyBreakerOpenTimeout,
			BreakerFailureCount:   in.Cfg.CLIProxyBreakerFailureCount,
			BreakerHalfOpenMax:    in.Cfg.CLIProxyBreakerHalfOpenMax,
		},
	)

	baseURL := strings.TrimSpace(in.Cfg.IrisBaseURL)
	botToken := strings.TrimSpace(in.Cfg.IrisBotToken)

	irisClient, err := iris.NewClient(
		iris.WithBaseURL(baseURL),
		iris.WithBotToken(botToken),
		iris.WithLogger(in.Logger),
		iris.WithTransport(in.Cfg.IrisTransport),
		iris.WithTimeout(in.Cfg.IrisClientTimeout),
		iris.WithDialTimeout(in.Cfg.IrisDialTimeout),
		iris.WithResponseHeaderTimeout(in.Cfg.IrisResponseHeaderTimeout),
		iris.WithIdleConnTimeout(in.Cfg.IrisIdleConnTimeout),
		iris.WithMaxIdleConns(in.Cfg.IrisMaxIdleConns),
		iris.WithMaxIdleConnsPerHost(in.Cfg.IrisMaxIdleConnsPerHost),
		iris.WithHMACSecret(botToken),
		iris.WithReplyRetry(3),
	)
	if err != nil {
		return boundaryClients{}, fmt.Errorf("create iris client: %w", err)
	}

	memoryClient := memoryhttp.NewClient(in.Cfg.MemoryServiceBaseURL, in.Cfg.MemoryServiceToken, memoryhttp.ClientOptions{
		Timeout:               in.Cfg.MemoryServiceTimeout,
		DialTimeout:           in.Cfg.MemoryServiceDialTimeout,
		ResponseHeaderTimeout: in.Cfg.MemoryServiceResponseHeaderTimeout,
		IdleConnTimeout:       in.Cfg.MemoryServiceIdleConnTimeout,
		MaxIdleConns:          in.Cfg.MemoryServiceMaxIdleConns,
		MaxIdleConnsPerHost:   in.Cfg.MemoryServiceMaxIdleConnsPerHost,
		Logger:                in.Logger,
	})

	contextClient := interface {
		LoadContext(ctx context.Context, roomID, threadID, userID, query string) (bot.MemoryContext, error)
		ResetMemory(ctx context.Context, roomID, userID string) error
		IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
		SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
	}(&botMemoryContextClient{client: memoryClient})
	publisher := interface {
		Publish(context.Context, *bot.MemoryCaptureRequest) error
	}(&capturePublisherAdapter{publisher: memoryqueue.NewPublisher(in.ValkeyClient, in.Cfg.MemoryCaptureStreamKey)})

	if !in.Cfg.LongTermMemoryEnabled {
		memoryClient = memoryhttp.NewClient("", "", memoryhttp.ClientOptions{Logger: in.Logger})
		contextClient = disabledBotMemoryContextClient{}
		publisher = disabledCapturePublisher{}
	}

	return boundaryClients{
		Guard:           guard,
		CLIProxyClient:  cliProxyClient,
		IrisClient:      irisClient,
		MemoryClient:    memoryClient,
		Publisher:       publisher,
		ContextClient:   contextClient,
		HangangReporter: buildHangangReporter(in),
	}, nil
}

func buildHangangReporter(in *botBuildInput) *hangang.Reporter {
	commentPicker, err := hangang.NewCommentPickerFromPath(in.Cfg.HangangCommentsPath)
	if err != nil {
		in.Logger.Warn("hangang_comments_load_failed_feature_disabled", slog.Any("error", err))
		return nil
	}

	hangangClient := hangang.NewClient(
		"https://api.hangang.life/",
		"https://api.ivl.is/hangangtemp",
		&hangang.ClientOptions{Timeout: in.Cfg.HangangAPITimeout},
	)

	return hangang.NewReporter(hangangClient, commentPicker)
}
