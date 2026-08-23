package app

import (
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

const testMetricsAuthToken = "0123456789abcdef0123456789abcdef"

func TestNewMetricsListenerServesOnlyMetrics(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{}

	cfg.MetricsListenAddr = testLocalhostAddr
	cfg.MetricsAuthToken = testMetricsAuthToken
	cfg.HTTPReadHeaderTimeout = 5 * time.Second
	cfg.HTTPReadTimeout = 10 * time.Second
	cfg.HTTPWriteTimeout = 10 * time.Second
	cfg.HTTPIdleTimeout = 30 * time.Second

	server := newMetricsListener(cfg, observability.NewMetrics())

	if server.Addr != testLocalhostAddr {
		t.Fatalf("Addr = %q, want %q", server.Addr, testLocalhostAddr)
	}

	metricsReq := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	metricsRec := httptest.NewRecorder()
	server.Handler.ServeHTTP(metricsRec, metricsReq)

	if metricsRec.Code != http.StatusUnauthorized {
		t.Fatalf("unauthenticated /metrics status = %d, want %d", metricsRec.Code, http.StatusUnauthorized)
	}

	metricsReq = httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	metricsReq.Header.Set("Authorization", "Bearer wrong-token")

	metricsRec = httptest.NewRecorder()
	server.Handler.ServeHTTP(metricsRec, metricsReq)

	if metricsRec.Code != http.StatusUnauthorized {
		t.Fatalf("wrong-token /metrics status = %d, want %d", metricsRec.Code, http.StatusUnauthorized)
	}

	metricsReq = httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	metricsReq.Header.Set("Authorization", "Bearer "+cfg.MetricsAuthToken)

	metricsRec = httptest.NewRecorder()
	server.Handler.ServeHTTP(metricsRec, metricsReq)

	if metricsRec.Code != http.StatusOK {
		t.Fatalf("authenticated /metrics status = %d, want %d", metricsRec.Code, http.StatusOK)
	}

	if body := metricsRec.Body.String(); !strings.Contains(body, "go_goroutines") {
		t.Fatalf("/metrics body missing go_goroutines:\n%.300s", body)
	}

	otherReq := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/webhook/iris", http.NoBody)
	otherRec := httptest.NewRecorder()
	server.Handler.ServeHTTP(otherRec, otherReq)

	if otherRec.Code != http.StatusNotFound {
		t.Fatalf("/webhook/iris status = %d, want %d", otherRec.Code, http.StatusNotFound)
	}
}

func TestAuthenticatedMetricsHandlerFailsClosedWithoutToken(t *testing.T) {
	t.Parallel()

	for _, authorization := range []string{"", "Bearer ", "Bearer x", "Bearer " + strings.Repeat("a", 32)} {
		req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)

		if authorization != "" {
			req.Header.Set("Authorization", authorization)
		}

		rec := httptest.NewRecorder()
		authenticatedMetricsHandler(observability.NewMetrics().Handler(), "").ServeHTTP(rec, req)

		if rec.Code != http.StatusUnauthorized {
			t.Fatalf("Authorization=%q against an unconfigured token: status = %d, want %d; an empty token must never authenticate", authorization, rec.Code, http.StatusUnauthorized)
		}
	}
}

func TestMetricsListenerWorkerDiagnosticsAreAuthenticatedAndFailWithoutStaleQueueValues(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{}
	applyTestWorkerProfile(cfg)

	cfg.MetricsAuthToken = testMetricsAuthToken

	registry := testStackWorkerRegistry(t, cfg, "webhook_inbox")
	metrics := observability.NewMetrics()
	metrics.SetStackWorkerRegistry(registry)

	server := newMetricsListener(cfg, metrics, registry)

	unauthenticated := httptest.NewRecorder()
	server.Handler.ServeHTTP(unauthenticated, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/diagnostics/workers", http.NoBody))

	if unauthenticated.Code != http.StatusUnauthorized {
		t.Fatalf("unauthenticated diagnostics status = %d, want %d", unauthenticated.Code, http.StatusUnauthorized)
	}

	diagnosticsRequest := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/diagnostics/workers", http.NoBody)
	diagnosticsRequest.Header.Set("Authorization", "Bearer "+cfg.MetricsAuthToken)

	diagnostics := httptest.NewRecorder()
	server.Handler.ServeHTTP(diagnostics, diagnosticsRequest)

	if diagnostics.Code != http.StatusServiceUnavailable {
		t.Fatalf("diagnostics status = %d, want %d", diagnostics.Code, http.StatusServiceUnavailable)
	}

	var envelope workercontract.DiagnosticsEnvelope

	if err := jsonv2.Unmarshal(diagnostics.Body.Bytes(), &envelope); err != nil {
		t.Fatalf("decode diagnostics: %v", err)
	}

	if envelope.Complete || len(envelope.Workers) != 5 {
		t.Fatalf("diagnostics complete/workers = %v/%d, want false/5", envelope.Complete, len(envelope.Workers))
	}

	failedQueue := envelope.Workers["webhook_inbox"].Queue
	if failedQueue.Depth != nil || failedQueue.OldestQueuedAgeMS != nil || failedQueue.SnapshotStatus != workercontract.QueueSnapshotUnavailable {
		t.Fatalf("failed queue diagnostics = %#v", failedQueue)
	}

	metricsRequest := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	metricsRequest.Header.Set("Authorization", "Bearer "+cfg.MetricsAuthToken)

	metricsResponse := httptest.NewRecorder()
	server.Handler.ServeHTTP(metricsResponse, metricsRequest)

	for line := range strings.SplitSeq(metricsResponse.Body.String(), "\n") {
		if strings.HasPrefix(line, "iris_stack_worker_queue_depth{") && strings.Contains(line, `worker="webhook_inbox"`) {
			t.Fatalf("failed snapshot emitted stale queue depth: %s", line)
		}
	}

	assertNoRetiredWorkerMetrics(t, metricsResponse.Body.String())
}

func assertNoRetiredWorkerMetrics(t *testing.T, body string) {
	t.Helper()

	retiredPrefixes := []string{
		"chat_bot_worker_queue_depth",
		"chat_bot_worker_in_flight",
		"chat_bot_worker_oldest_queue_age_seconds",
		"chat_bot_worker_outcomes_total",
		"chat_bot_worker_finalizer_",
	}

	for line := range strings.SplitSeq(body, "\n") {
		for _, prefix := range retiredPrefixes {
			if strings.HasPrefix(line, prefix) {
				t.Fatalf("retired worker metric emitted: %s", line)
			}
		}
	}
}

func testStackWorkerRegistry(t *testing.T, cfg *config.Config, unavailableWorker string) *workercontract.Registry {
	t.Helper()

	checker := workercontract.NewProfileFileChecker(cfg.WorkerProfile.Loaded, time.Now())
	registry := workercontract.NewRegistry(cfg.WorkerProfile.Loaded, checker)

	for workerID, profile := range cfg.WorkerProfile.Loaded.Profile.Workers {
		registration := workercontract.Registration{
			WorkerID:                workerID,
			Runtime:                 workercontract.RuntimeGo,
			QueueBackend:            workercontract.QueueMemory,
			QueueScope:              workercontract.QueueScopeProcess,
			SettingsValidated:       true,
			PerJobDeadlineValidated: profile.Executor.AttemptTimeout.Mode == workercontract.DurationModePerJob,
			ExecutorSnapshot:        func() workercontract.ExecutorSnapshot { return workercontract.ExecutorSnapshot{} },
			QueueSnapshot: func() workercontract.QueueSnapshot {
				if workerID == unavailableWorker {
					code := workercontract.QueueSnapshotFailed
					return workercontract.QueueSnapshot{Status: workercontract.QueueSnapshotUnavailable, ErrorCode: &code}
				}

				return workercontract.CurrentQueueSnapshot(0, 0, time.Now())
			},
		}

		if workerID == "webhook_inbox" {
			registration.QueueBackend = workercontract.QueuePostgres
			registration.QueueScope = workercontract.QueueScopeShared
		}

		if err := registry.Register(registration); err != nil {
			t.Fatalf("register %s: %v", workerID, err)
		}
	}

	if err := registry.Seal(); err != nil {
		t.Fatalf("seal registry: %v", err)
	}

	return registry
}

func TestMetricsListenerEnabled(t *testing.T) {
	t.Parallel()

	enabledCfg := &config.Config{}

	enabledCfg.MetricsListenAddr = testLocalhostAddr
	enabledCfg.MetricsEnabled = true

	disabledByFlag := &config.Config{}

	disabledByFlag.MetricsListenAddr = testLocalhostAddr

	noAddr := &config.Config{}

	noAddr.MetricsEnabled = true

	type listenerCase struct {
		name string
		app  *App
		want bool
	}

	cases := make([]listenerCase, 0, 5)

	cases = append(cases,
		listenerCase{"enabled", &App{cfg: enabledCfg, metrics: observability.NewMetrics()}, true},
		listenerCase{"no metrics", &App{cfg: enabledCfg}, false},
		listenerCase{"nil config", &App{metrics: observability.NewMetrics()}, false},
		listenerCase{"metrics disabled", &App{cfg: disabledByFlag, metrics: observability.NewMetrics()}, false},
		listenerCase{"no addr", &App{cfg: noAddr, metrics: observability.NewMetrics()}, false},
	)

	for _, tc := range cases {
		if got := tc.app.metricsListenerEnabled(); got != tc.want {
			t.Fatalf("%s: metricsListenerEnabled() = %v, want %v", tc.name, got, tc.want)
		}
	}
}
