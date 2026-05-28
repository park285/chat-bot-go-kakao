package app

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/hangang"
	memoryhttp "github.com/kapu/chat-bot-go-kakao/internal/memory/http"
	"github.com/kapu/chat-bot-go-kakao/internal/memory/queue"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
)

//nolint:maintidx // 경계 클라이언트 배선은 초기화 경로의 명시성을 우선한다.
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
			Timeout:               cliProxyRequestTimeout(in.Cfg.CLIProxyTimeout, in.Cfg.ImageVisionTimeout),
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
			Provider:              in.Cfg.CLIProxyProvider,
		},
	)

	baseURL := strings.TrimSpace(in.Cfg.IrisBaseURL)
	botToken := strings.TrimSpace(in.Cfg.IrisBotToken)

	irisClient, err := iris.NewClient(
		iris.WithBaseURL(baseURL),
		iris.WithBotToken(botToken),
		iris.WithLogger(in.Logger),
		iris.WithTransport(in.Cfg.IrisTransport),
		iris.WithH3CACertFile(in.Cfg.IrisH3CACertFile),
		iris.WithH3ServerName(in.Cfg.IrisH3ServerName),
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

	contextClient := botMemoryContextContract(&botMemoryContextClient{client: memoryClient})
	publisher := interface {
		Publish(context.Context, *memcapture.CaptureRequest) error
	}(&capturePublisherAdapter{publisher: queue.NewPublisher(in.ValkeyClient, in.Cfg.MemoryCaptureStreamKey)})

	if !in.Cfg.LongTermMemoryEnabled {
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

func cliProxyRequestTimeout(textTimeout, imageTimeout time.Duration) time.Duration {
	if imageTimeout > textTimeout {
		return imageTimeout
	}

	return textTimeout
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
