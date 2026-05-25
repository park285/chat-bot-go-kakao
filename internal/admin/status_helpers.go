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

func BuildStatusResponse(cfg *config.Config, metrics *observability.Metrics, deps DependencyStatus, problems []string) StatusResponse {
	return BuildStatusResponseWithWebhookReceive(cfg, metrics, deps, problems, nil)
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
		TraceConfigured:      strings.TrimSpace(cfg.OTelExporterEndpoint) != "",
		MetricsEnabled:       metrics != nil,
		GuardEnabled:         cfg.GuardEnabled,
		WebhookWorkerCount:   cfg.WebhookWorkerCount,
		WebhookQueueSize:     cfg.WebhookQueueSize,
		WorkerProfileVersion: cfg.WorkerProfileVersion,
		WorkerProfileHash:    cfg.WorkerProfileHash,
		SessionMaxTurns:      cfg.Session.MaxTurns,
		MemoryTopK:           cfg.MemoryTopK,
		MemoryContextLimit:   cfg.MemoryContextLimit,
		HandlerTimeout:       cfg.WebhookHandlerTimeout.String(),
		ShutdownTimeout:      cfg.HTTPShutdownTimeout.String(),
		MemoryIndexTimeout:   cfg.IndexingTimeout.String(),
		IrisRequireHTTP2:     cfg.IrisRequireHTTP2,
		Transport:            cfg.IrisTransport,
		WebhookReceive:       webhookReceive,
	}
}

func formatOptionalRFC3339(ts time.Time) string {
	if ts.IsZero() {
		return ""
	}

	return ts.Format(time.RFC3339)
}
