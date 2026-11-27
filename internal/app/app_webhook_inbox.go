package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func buildWebhookInboxRuntime(
	ctx context.Context,
	db *statedb.DB,
	downstream webhookinbox.Dispatcher,
	cfg *config.Config,
	logger *slog.Logger,
	recorder analytics.Recorder,
	admissionMetrics mentioninbox.AdmissionMetrics,
) (*webhookinbox.Runtime, error) {
	if db == nil {
		return nil, errors.New("create durable webhook inbox runtime: state database is nil")
	}

	if cfg == nil {
		return nil, errors.New("create durable webhook inbox runtime: config is nil")
	}

	runtimeConfig := webhookInboxRuntimeConfig(cfg, logger)

	runtimeConfig.Analytics = recorder

	repositoryOptions := []webhookinbox.RepositoryOption{
		webhookinbox.WithOrderingPartitionKeyResolver(bot.WebhookOrderingPartitionKey),
	}

	if cfg.MentionInboxEnabled {
		admissionRecorder, err := mentioninbox.NewAdmissionRecorder(mentionInboxPolicy(cfg), admissionMetrics)
		if err != nil {
			return nil, fmt.Errorf("create mention inbox admission recorder: %w", err)
		}

		repositoryOptions = append(repositoryOptions, webhookinbox.WithAdmissionRecorder(admissionRecorder))
	}

	repository, err := webhookinbox.NewRepository(db, webhookInboxPolicy(cfg), quota.InboxDrawReconciler{}, repositoryOptions...)
	if err != nil {
		return nil, fmt.Errorf("create durable webhook inbox repository: %w", err)
	}

	runtime, err := webhookinbox.NewRuntime(ctx, repository, downstream, runtimeConfig)
	if err != nil {
		return nil, fmt.Errorf("create durable webhook inbox runtime: %w", err)
	}

	return runtime, nil
}

func webhookInboxPolicy(cfg *config.Config) webhookinbox.InboxPolicy {
	return webhookinbox.InboxPolicy{Lease: cfg.InboxProcessingLease, TerminalRetention: cfg.InboxTerminalRetention}
}

func webhookInboxRuntimeConfig(cfg *config.Config, logger *slog.Logger) webhookinbox.RuntimeConfig {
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
		RetryBaseDelay:      cfg.InboxRetryBaseDelay,
		MaxAttempts:         cfg.InboxMaxAttempts,
		PruneInterval:       cfg.InboxPruneInterval,
		PruneBatchSize:      cfg.InboxPruneBatchSize,
		PruneMaxBatches:     cfg.InboxPruneMaxBatches,
		Logger:              logger,
	}
}
