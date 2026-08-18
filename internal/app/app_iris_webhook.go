package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/iris-client-go/v2/valkeydedup"
	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/shared-go/pkg/obsmetrics"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

func buildIrisWebhookHandler(ctx context.Context, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client, cfg *config.Config, handler webhook.MessageHandler, taskPool webhook.TaskPool) (*webhook.Handler, error) {
	webhookOptions, err := irisWebhookOptions(ctx, logger, metrics, valkeyClient, cfg)
	if err != nil {
		return nil, fmt.Errorf("configure Iris webhook: %w", err)
	}

	webhookOptions = append(webhookOptions, webhook.WithMessageDeduplicator(valkeydedup.NewMessageDeduplicator(valkeyClient)))

	if taskPool != nil {
		webhookOptions = append(webhookOptions, webhook.WithTaskPool(taskPool))
	}

	wh, err := iris.NewWebhookHandler(handler, webhookOptions...)
	if err != nil {
		return nil, fmt.Errorf("new iris webhook handler: %w", err)
	}

	return wh, nil
}

func buildIrisDurableWebhookHandler(ctx context.Context, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client, cfg *config.Config, admitter webhook.MessageAdmitter) (*webhook.Handler, error) {
	webhookOptions, err := irisWebhookOptions(ctx, logger, metrics, valkeyClient, cfg)
	if err != nil {
		return nil, fmt.Errorf("configure durable Iris webhook: %w", err)
	}

	wh, err := iris.NewDurableWebhookHandler(newTracingAdmitter(admitter), webhookOptions...)
	if err != nil {
		return nil, fmt.Errorf("new iris durable webhook handler: %w", err)
	}

	return wh, nil
}

func irisWebhookOptions(ctx context.Context, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client, cfg *config.Config) ([]webhook.HandlerOption, error) {
	if valkeyClient == nil {
		return nil, errors.New("valkey client is required for the Iris webhook nonce store")
	}

	webhookOptions := make([]webhook.HandlerOption, 0, 12)

	webhookOptions = append(webhookOptions,
		webhook.WithWebhookToken(strings.TrimSpace(cfg.IrisWebhookToken)),
		webhook.WithWebhookLogger(logger),
		webhook.WithContext(ctx),
		webhook.WithMetrics(metrics),
		webhook.WithWorkerCount(cfg.WebhookWorkerCount),
		webhook.WithQueueSize(cfg.WebhookQueueSize),
		webhook.WithEnqueueTimeout(cfg.WebhookEnqueueTimeout),
		webhook.WithHandlerTimeout(cfg.WebhookHandlerTimeout),
		webhook.WithDedupTTL(cfg.WebhookDedupTTL),
		webhook.WithDedupTimeout(cfg.WebhookDedupTimeout),
		webhook.WithMaxBodyBytes(cfg.WebhookMaxBodyBytes),
		webhook.WithNonceStore(valkeydedup.NewNonceStore(valkeyClient)),
	)

	return webhookOptions, nil
}

func bindWebhookDiagnostics(metrics *observability.Metrics, wh *webhook.Handler) {
	if metrics == nil || wh == nil {
		return
	}

	observability.BindSignatureDiagnostics(metrics, wh)

	metrics.SetDiagnosticsSource(func() obsmetrics.WebhookDiagnostics {
		d := wh.Diagnostics()

		return obsmetrics.WebhookDiagnostics{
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
