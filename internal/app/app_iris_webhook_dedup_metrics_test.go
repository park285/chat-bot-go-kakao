package app

import (
	"log/slog"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/iris-client-go/valkeydedup"
	"github.com/park285/iris-client-go/webhook"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

const dedupLegacyGaugeName = "chat_bot_iris_webhook_dedup_legacy_committed_reads"

var _ dedupLegacyReadsSource = (*valkeydedup.Deduplicator)(nil)

type stubDedupLegacyReads struct {
	reads atomic.Uint64
}

func (s *stubDedupLegacyReads) LegacyCommittedReads() uint64 {
	return s.reads.Load()
}

func TestBindDedupLegacyMetricsExposesLiveInstanceCounter(t *testing.T) {
	t.Parallel()

	metrics := observability.NewMetrics()
	source := &stubDedupLegacyReads{}

	bindDedupLegacyMetrics(metrics, source)

	if body := scrapeAppMetrics(t, metrics); !hasMetricLine(body, dedupLegacyGaugeName+" 0") {
		t.Fatalf("metrics missing %q at 0\n%s", dedupLegacyGaugeName, body)
	}

	source.reads.Store(5)

	if body := scrapeAppMetrics(t, metrics); !hasMetricLine(body, dedupLegacyGaugeName+" 5") {
		t.Fatalf("metrics missing %q at 5; the binding must hold the deduplicator instance\n%s", dedupLegacyGaugeName, body)
	}
}

func TestBindDedupLegacyMetricsIgnoresMissingDependencies(t *testing.T) {
	t.Parallel()

	bindDedupLegacyMetrics(nil, &stubDedupLegacyReads{})

	metrics := observability.NewMetrics()

	bindDedupLegacyMetrics(metrics, nil)

	if body := scrapeAppMetrics(t, metrics); strings.Contains(body, dedupLegacyGaugeName) {
		t.Fatalf("metrics exposed %q without a deduplicator\n%s", dedupLegacyGaugeName, body)
	}
}

func TestBuildIrisWebhookHandlerBindsDedupLegacyGaugeWithValkey(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	metrics := observability.NewMetrics()

	closeWebhookHandler(t, buildDedupTestWebhookHandler(t, metrics, valkeyEnv.client))

	if body := scrapeAppMetrics(t, metrics); !hasMetricLine(body, dedupLegacyGaugeName+" 0") {
		t.Fatalf("a valkey-backed deduplicator must expose %q\n%s", dedupLegacyGaugeName, body)
	}
}

func TestBuildIrisWebhookHandlerOmitsDedupLegacyGaugeWithoutValkey(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	metrics := observability.NewMetrics()

	closeWebhookHandler(t, buildDedupTestWebhookHandler(t, metrics, nil))

	if body := scrapeAppMetrics(t, metrics); strings.Contains(body, dedupLegacyGaugeName) {
		t.Fatalf("nil valkey client must not bind %q\n%s", dedupLegacyGaugeName, body)
	}
}

func buildDedupTestWebhookHandler(t *testing.T, metrics *observability.Metrics, valkeyClient valkey.Client) *webhook.Handler {
	t.Helper()

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		metrics,
		valkeyClient,
		&config.Config{
			IrisConfig: config.IrisConfig{IrisWebhookToken: testConfiguredWebhookToken},
			WebhookConfig: config.WebhookConfig{
				WebhookWorkerCount:    1,
				WebhookQueueSize:      1,
				WebhookEnqueueTimeout: time.Second,
				WebhookHandlerTimeout: time.Second,
				WebhookDedupTTL:       time.Second,
				WebhookDedupTimeout:   time.Second,
				WebhookMaxBodyBytes:   1 << 20,
			},
		},
		signalMsgHandler{called: make(chan *webhook.Message, 1)},
		&recordingWebhookTaskPool{},
	)
	if err != nil {
		t.Fatalf("buildIrisWebhookHandler() error = %v", err)
	}

	return wh
}

func closeWebhookHandler(t *testing.T, wh *webhook.Handler) {
	t.Helper()

	t.Cleanup(func() {
		if closeErr := wh.Close(); closeErr != nil {
			t.Errorf("wh.Close() error = %v", closeErr)
		}
	})
}
