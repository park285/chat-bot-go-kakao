package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func buildWebhookInboxRuntime(
	ctx context.Context,
	pool *pgxpool.Pool,
	downstream webhookinbox.Dispatcher,
	cfg *config.Config,
	logger *slog.Logger,
	recorder analytics.Recorder,
	metricSources ...mentioninbox.AdmissionMetrics,
) (*webhookinbox.Runtime, error) {
	if pool == nil {
		return nil, errors.New("create durable webhook inbox runtime: postgres pool is nil")
	}

	runtimeConfig := webhookInboxRuntimeConfig(cfg, logger)

	runtimeConfig.Analytics = recorder

	repositoryOptions := []webhookinbox.RepositoryOption{
		webhookinbox.WithOrderingPartitionKeyResolver(bot.WebhookOrderingPartitionKey),
	}

	if cfg != nil && cfg.MentionInboxEnabled {
		var metrics mentioninbox.AdmissionMetrics

		if len(metricSources) > 0 {
			metrics = metricSources[0]
		}

		repositoryOptions = append(repositoryOptions,
			webhookinbox.WithAdmissionRecorder(mentioninbox.NewAdmissionRecorder(mentionInboxPolicy(cfg), metrics)),
		)
	}

	repository, err := webhookinbox.NewRepository(pool, webhookinbox.InboxPolicy{
		Lease: runtimeConfig.ProcessingLease, TerminalRetention: runtimeConfig.TerminalRetention,
	}, quota.InboxDrawReconciler{}, repositoryOptions...)
	if err != nil {
		return nil, fmt.Errorf("create durable webhook inbox repository: %w", err)
	}

	runtime, err := webhookinbox.NewRuntime(ctx, repository, downstream, runtimeConfig)
	if err != nil {
		return nil, fmt.Errorf("create durable webhook inbox runtime: %w", err)
	}

	return runtime, nil
}

func webhookInboxRuntimeConfig(cfg *config.Config, logger *slog.Logger) webhookinbox.RuntimeConfig {
	if cfg == nil {
		return webhookinbox.RuntimeConfig{Logger: logger}
	}

	return webhookinbox.RuntimeConfig{
		WorkerKind:          config.WorkerWebhookInbox,
		Workers:             cfg.InboxWorkers,
		QueueSize:           cfg.InboxQueueSize,
		JobTimeout:          cfg.InboxJobTimeout,
		MaxQueueAge:         cfg.InboxMaxQueueAge,
		CleanupTimeout:      cfg.InboxCleanupTimeout,
		FinalizeConcurrency: cfg.InboxFinalizeConcurrency,
		FinalizeCapacity:    cfg.InboxFinalizeCapacity,
		PollInterval:        cfg.InboxPollInterval,
		ClaimBatchSize:      cfg.InboxClaimBatchSize,
		ProcessingLease:     cfg.InboxProcessingLease,
		RetryBaseDelay:      cfg.InboxRetryBaseDelay,
		MaxAttempts:         cfg.InboxMaxAttempts,
		TerminalRetention:   cfg.InboxTerminalRetention,
		PruneInterval:       cfg.InboxPruneInterval,
		PruneBatchSize:      cfg.InboxPruneBatchSize,
		PruneMaxBatches:     cfg.InboxPruneMaxBatches,
		Logger:              logger,
	}
}
