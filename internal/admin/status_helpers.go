package admin

import (
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

func ReadyStatusText(problems []string) string {
	if len(problems) > 0 {
		return "degraded"
	}

	return "ready"
}

func BuildStatusResponseWithWebhookReceive(cfg *config.Config, metrics *observability.Metrics, deps DependencyStatus, problems []string, webhookReceive *WebhookReceiveSummary) StatusResponse {
	return StatusResponse{
		Status:       ReadyStatusText(problems),
		Dependencies: deps,
		Runtime:      BuildRuntimeSummaryWithWebhookReceive(cfg, metrics, webhookReceive),
	}
}

func BuildRuntimeSummary(cfg *config.Config, metrics *observability.Metrics) RuntimeSummary {
	return BuildRuntimeSummaryWithWebhookReceive(cfg, metrics, nil)
}

func BuildRuntimeSummaryWithWebhookReceive(cfg *config.Config, metrics *observability.Metrics, webhookReceive *WebhookReceiveSummary) RuntimeSummary {
	if cfg == nil {
		return RuntimeSummary{MetricsEnabled: metrics != nil, WebhookReceive: webhookReceive}
	}

	return RuntimeSummary{
		TraceConfigured:            strings.TrimSpace(cfg.OTelExporterEndpoint) != "",
		MetricsEnabled:             cfg.MetricsEnabled,
		GuardEnabled:               cfg.GuardEnabled,
		WebhookWorkerCount:         cfg.WebhookWorkerCount,
		WebhookQueueSize:           cfg.WebhookQueueSize,
		WorkerProfileVersion:       cfg.WorkerProfileVersion,
		WorkerProfileHash:          cfg.WorkerProfileHash,
		IrisPipelineProfileHash:    cfg.IrisPipelineProfileHash,
		ChatbotJobProfileHash:      cfg.ChatbotJobProfileHash,
		EffectiveWorkerProfileHash: cfg.EffectiveWorkerProfileHash,
		SessionMaxTurns:            cfg.Session.MaxTurns,
		MemoryTopK:                 cfg.MemoryTopK,
		MemoryContextLimit:         cfg.MemoryContextLimit,
		HandlerTimeout:             cfg.WebhookHandlerTimeout.String(),
		ShutdownTimeout:            cfg.HTTPShutdownTimeout.String(),
		WorkerShutdownTimeout:      cfg.WorkerShutdownTimeout.String(),
		MemoryIndexTimeout:         cfg.IndexingTimeout.String(),
		Transport:                  cfg.IrisTransport,
		DrawWorkerProfile:          buildDrawWorkerProfileSummary(cfg),
		DrawPool:                   buildDrawPoolSummary(cfg),
		DrawCounters:               buildDrawCountersSummary(metrics),
		WebhookReceive:             webhookReceive,
	}
}

func buildDrawWorkerProfileSummary(cfg *config.Config) *DrawWorkerProfileSummary {
	if cfg == nil {
		return nil
	}

	profile := cfg.DrawWorkerProfile
	if profile.Version == 0 && profile.ProfileID == "" && profile.Source == "" && profile.Hash == "" && profile.Validation.MinQueuePerWorker == 0 {
		return nil
	}

	return &DrawWorkerProfileSummary{
		Version:           profile.Version,
		ProfileID:         profile.ProfileID,
		Source:            profile.Source,
		Hash:              profile.Hash,
		MinQueuePerWorker: profile.Validation.MinQueuePerWorker,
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
