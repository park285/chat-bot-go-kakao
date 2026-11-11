package admin

import (
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func BuildStatusResponse(cfg *config.Config, metrics *observability.Metrics, deps runtimekit.DependencyStatus, problems []string) StatusResponse {
	return StatusResponse{
		Status:       runtimekit.ReadyStatusText(problems),
		Dependencies: deps,
		Runtime:      BuildRuntimeSummary(cfg, metrics),
	}
}

func BuildRuntimeSummary(cfg *config.Config, metrics *observability.Metrics) RuntimeSummary {
	if cfg == nil {
		return RuntimeSummary{MetricsEnabled: metrics != nil}
	}

	return RuntimeSummary{
		MetricsEnabled:        cfg.MetricsEnabled,
		GuardEnabled:          cfg.GuardEnabled,
		StackWorkerProfile:    buildStackWorkerProfileSummary(cfg),
		HandlerTimeout:        cfg.InboxJobTimeout.String(),
		ShutdownTimeout:       cfg.HTTPShutdownTimeout.String(),
		WorkerShutdownTimeout: cfg.WorkerShutdownTimeout.String(),
		Transport:             cfg.IrisTransport,
		DrawPool:              buildDrawPoolSummary(cfg),
		DrawCounters:          buildDrawCountersSummary(metrics),
	}
}

func buildStackWorkerProfileSummary(cfg *config.Config) *StackWorkerProfileSummary {
	if cfg == nil || cfg.WorkerProfile == nil {
		return nil
	}

	return &StackWorkerProfileSummary{
		ContractVersion: cfg.WorkerProfile.Loaded.Profile.ContractVersion,
		ProfileID:       cfg.WorkerProfile.Loaded.Profile.ProfileID,
		ProfileHash:     cfg.WorkerProfile.Loaded.Hash,
	}
}

func buildDrawPoolSummary(cfg *config.Config) *DrawPoolSummary {
	if cfg == nil || (cfg.DrawWorkers == 0 && cfg.DrawQueueSize == 0) {
		return nil
	}

	return &DrawPoolSummary{
		WorkersConfigured: cfg.DrawWorkers,
		QueueSize:         cfg.DrawQueueSize,
	}
}

func buildDrawCountersSummary(metrics *observability.Metrics) *DrawCountersSummary {
	counters := metrics.DrawCounters()

	return &DrawCountersSummary{
		AcceptedCount:  counters.AcceptedCount,
		QueueFullCount: counters.QueueFullCount,
	}
}

func formatOptionalRFC3339(ts time.Time) string {
	if ts.IsZero() {
		return ""
	}

	return ts.Format(time.RFC3339)
}
