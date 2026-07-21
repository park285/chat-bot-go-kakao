package app

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/webhookinbox"
)

//nolint:nilnil // nil runtime은 저장소 없는 단위 테스트 배선에서 durable inbox가 비활성임을 나타낸다.
func buildWebhookInboxRuntime(
	ctx context.Context,
	pool *pgxpool.Pool,
	downstream webhook.MessageHandler,
	cfg *config.Config,
	logger *slog.Logger,
	metricSources ...mentioninbox.AdmissionMetrics,
) (*webhookinbox.Runtime, webhook.MessageHandler, error) {
	// 정상 기동 경로에서는 DATABASE_URL 검증 때문에 pool이 항상 존재한다. nil은
	// 저장소 없는 단위 테스트용 수동 Config 경로와의 호환을 위해서만 유지한다.
	if pool == nil {
		return nil, downstream, nil
	}

	runtimeConfig := webhookInboxRuntimeConfig(cfg, logger)
	repositoryOptions := []webhookinbox.RepositoryOption{
		webhookinbox.WithOrderingPartitionKeyResolver(bot.WebhookOrderingPartitionKey),
	}

	if cfg != nil && cfg.MentionInboxEnabled {
		var metrics mentioninbox.AdmissionMetrics

		if len(metricSources) > 0 {
			metrics = metricSources[0]
		}

		repositoryOptions = append(
			repositoryOptions,
			webhookinbox.WithAdmissionRecorder(mentioninbox.NewAdmissionRecorder(mentionInboxPolicy(cfg), metrics)),
		)
	}

	runtime, err := webhookinbox.NewRuntime(ctx, webhookinbox.NewRepository(pool, repositoryOptions...), downstream, runtimeConfig)
	if err != nil {
		return nil, nil, fmt.Errorf("create durable webhook inbox runtime: %w", err)
	}

	return runtime, runtime, nil
}

func webhookInboxRuntimeConfig(cfg *config.Config, logger *slog.Logger) webhookinbox.RuntimeConfig {
	workers := 16
	queueSize := 128
	jobTimeout := 2 * time.Minute
	maxQueueAge := 10 * time.Minute
	cleanupTimeout := 15 * time.Second

	if cfg != nil {
		workers = positiveIntOr(cfg.InboxWorkers, positiveIntOr(cfg.WebhookWorkerCount, workers))
		queueSize = positiveIntOr(cfg.InboxQueueSize, queueSize)
		jobTimeout = positiveDurationOr(cfg.InboxJobTimeout, positiveDurationOr(cfg.WebhookHandlerTimeout, jobTimeout))
		maxQueueAge = positiveDurationOr(cfg.InboxMaxQueueAge, maxQueueAge)
		cleanupTimeout = positiveDurationOr(cfg.InboxCleanupTimeout, cleanupTimeout)
	}

	processingLease := maxQueueAge + jobTimeout + cleanupTimeout

	if cfg != nil {
		downstreamLifetime := maxDuration(
			cfg.CommandMaxQueueAge+maxDuration(
				cfg.CommandAskJobTimeout,
				cfg.CommandImageJobTimeout,
				cfg.CommandLawJobTimeout,
				cfg.CommandSimJobTimeout,
			)+cfg.CommandCleanupTimeout,
			cfg.DrawMaxQueueAge+cfg.DrawJobTimeout+cfg.DrawCleanupTimeout,
			cfg.ChatSummaryMaxQueueAge+cfg.ChatSummaryJobTimeout+cfg.ChatSummaryCleanupTimeout,
		)

		// Claim은 inbox queue와 synchronous dispatch budget을 먼저 소비한 뒤
		// tracked child를 시작할 수 있으므로 두 수명을 보수적으로 합산한다.
		processingLease = maxQueueAge + jobTimeout + cleanupTimeout + downstreamLifetime
	}

	processingLease += time.Minute

	return webhookinbox.RuntimeConfig{
		Workers:           workers,
		QueueSize:         queueSize,
		JobTimeout:        jobTimeout,
		MaxQueueAge:       maxQueueAge,
		CleanupTimeout:    cleanupTimeout,
		PollInterval:      500 * time.Millisecond,
		ClaimBatchSize:    workers,
		ProcessingLease:   processingLease,
		RetryBaseDelay:    time.Second,
		MaxAttempts:       6,
		TerminalRetention: 7 * 24 * time.Hour,
		PruneInterval:     5 * time.Minute,
		PruneBatchSize:    1000,
		PruneMaxBatches:   10,
		Logger:            logger,
	}
}

func maxDuration(values ...time.Duration) time.Duration {
	var result time.Duration

	for _, value := range values {
		if value > result {
			result = value
		}
	}

	return result
}

func positiveIntOr(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}

func positiveDurationOr(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
}
