package app

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

func buildIrisWebhookHandler(ctx context.Context, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client, cfg *config.Config, handler iris.MessageHandler, taskPool iris.TaskPool) (*iris.WebhookHandler, error) {
	webhookOptions := []iris.HandlerOption{
		iris.WithWebhookToken(strings.TrimSpace(cfg.IrisWebhookToken)),
		iris.WithWebhookLogger(logger),
		iris.WithContext(ctx),
		iris.WithMetrics(metrics),
		iris.WithTaskPool(taskPool),
		iris.WithWorkerCount(cfg.WebhookWorkerCount),
		iris.WithQueueSize(cfg.WebhookQueueSize),
		iris.WithEnqueueTimeout(cfg.WebhookEnqueueTimeout),
		iris.WithHandlerTimeout(cfg.WebhookHandlerTimeout),
		iris.WithRequireHTTP2(cfg.IrisRequireHTTP2),
		iris.WithDedupTTL(cfg.WebhookDedupTTL),
		iris.WithDedupTimeout(cfg.WebhookDedupTimeout),
		iris.WithDedupMode(iris.WebhookDedupModeAfterDecode),
		iris.WithMaxBodyBytes(cfg.WebhookMaxBodyBytes),
	}

	if valkeyClient != nil {
		webhookOptions = append(webhookOptions, iris.WithValkeyDedup(valkeyClient))
	}

	wh, err := iris.NewWebhookHandler(handler, webhookOptions...)
	if err != nil {
		return nil, fmt.Errorf("new iris webhook handler: %w", err)
	}

	return wh, nil
}

func bindWebhookDiagnostics(metrics *observability.Metrics, wh *iris.WebhookHandler) {
	if metrics == nil || wh == nil {
		return
	}

	metrics.SetWebhookDiagnosticsSource(func() observability.WebhookDiagnostics {
		d := wh.Diagnostics()

		return observability.WebhookDiagnostics{
			WorkersConfigured: d.WorkersConfigured,
			QueueSize:         d.QueueSize,
			Pending:           d.Pending,
			InFlight:          d.InFlight,
			EnqueueRejected:   d.EnqueueRejected,
			QueueFullCount:    d.QueueFullCount,
			HandlerTimeouts:   d.HandlerTimeouts,
		}
	})
}
