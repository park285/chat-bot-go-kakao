package app

import (
	"context"
	"encoding/json"
	"log/slog"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

const testObservedIrisProfileHash = "f550f3337390f8b559a9e38db767a4f531c7b4253ac6e0236e7902f9b8ec6903"

type workerProfileIrisStub struct {
	raw json.RawMessage
}

func (workerProfileIrisStub) Ping(context.Context) bool { return true }
func (workerProfileIrisStub) Close() error              { return nil }
func (s workerProfileIrisStub) GetRuntimeDiagnostics(context.Context) (json.RawMessage, error) {
	return s.raw, nil
}

func testWorkerProfileDiagnostics() json.RawMessage {
	return json.RawMessage(`{
  "workers": {"webhook": {"webhookPipeline": {
    "profileEnabled": true,
    "profileVersion": 1,
    "profileId": "chatbotgo-test",
    "profileHash": "f550f3337390f8b559a9e38db767a4f531c7b4253ac6e0236e7902f9b8ec6903",
    "workerProfile": {
      "version": 1,
      "profile_id": "chatbotgo-test",
      "delivery": {
        "lane_workers": 32,
        "lane_queue_capacity": 128,
        "max_global_in_flight": 32,
        "max_per_endpoint_in_flight": 8,
        "max_drain_per_tick": 128,
        "max_attempts": 6,
        "request_timeout_ms": 30000,
        "lane_idle_timeout_ms": 750,
        "breaker_failure_threshold": 5,
        "breaker_cooldown_ms": 30000
      },
      "receive": {
        "workers": 18,
        "queue_size": 512,
        "enqueue_timeout_ms": 75,
        "handler_timeout_ms": 35000,
        "max_body_bytes": 131072,
        "dedup_ttl_ms": 960000,
        "dedup_timeout_ms": 200
      },
      "bot_pool": {"workers": 12, "queue_size": 150},
      "validation": {
        "min_queue_per_endpoint_multiplier": 4,
        "require_receive_capacity_for_endpoint_burst": true
      }
    }
  }}}
}`)
}

func TestWorkerProfileDiagnosticsClientAcceptsProductionIrisClient(t *testing.T) {
	t.Parallel()

	client := iris.NewH2CClient("http://127.0.0.1:1", "test-token", iris.WithTransport("http1"))

	t.Cleanup(func() { _ = client.Close() })

	if _, ok := any(client).(workerProfileDiagnosticsClient); !ok {
		t.Fatal("production Iris client does not implement workerProfileDiagnosticsClient")
	}
}

func TestObserveWorkerProfileExportsMatchDriftAndObservedTime(t *testing.T) {
	t.Parallel()

	metrics := observability.NewMetrics()
	app := &App{
		cfg: &config.Config{WebhookConfig: config.WebhookConfig{
			IrisPipelineProfileHash: testObservedIrisProfileHash,
		}},
		metrics:               metrics,
		irisDiagnosticsClient: workerProfileIrisStub{raw: testWorkerProfileDiagnostics()},
		logger:                slog.New(slog.DiscardHandler),
	}
	observedAt := time.Unix(1_800_000_000, 0).UTC()

	if err := app.observeWorkerProfile(t.Context(), observedAt); err != nil {
		t.Fatalf("observeWorkerProfile(match) error = %v", err)
	}

	app.cfg.IrisPipelineProfileHash = "different-startup-hash"
	if err := app.observeWorkerProfile(t.Context(), observedAt); err != nil {
		t.Fatalf("observeWorkerProfile(drift) error = %v", err)
	}

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), "GET", "/metrics", nil))

	body := recorder.Body.String()

	for _, expected := range []string{
		"chat_bot_worker_profile_match 0",
		"chat_bot_worker_profile_drift_total 1",
		"iris_profile_observed_at 1800000000",
	} {
		if !strings.Contains(body, expected) {
			t.Fatalf("metrics body missing %q\n%s", expected, body)
		}
	}
}
