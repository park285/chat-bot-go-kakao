package app

import (
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/park285/shared-go/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

func TestRoutesReadyRuntimeIncludesStackWorkerIdentity(t *testing.T) {
	t.Parallel()

	cache := newReadyStatusCache(time.Second)
	cache.Store(time.Now().UTC(), admin.DependencyStatus{Valkey: true, Iris: true}, nil)

	metrics := observability.NewMetrics()
	metrics.ObserveDrawAccepted()
	metrics.ObserveDrawQueueFull()

	app := &App{
		cfg: &config.Config{
			AdminConfig: config.AdminConfig{
				AdminEnabled:    true,
				AdminToken:      "ready-secret",
				AdminUserIDs:    []string{testViewerUserID},
				AdminUserRoles:  map[string]string{testViewerUserID: "viewer"},
				AdminRateLimit:  100,
				AdminRateWindow: time.Minute,
			},
			ImageConfig: config.ImageConfig{DrawWorkers: 4, DrawQueueSize: 32},
			WorkerProfile: &config.BotWorkerProfile{Loaded: workercontract.LoadedProfile{
				Profile: workercontract.Profile{ContractVersion: 1, ProfileID: "chatbotgo-test"},
				Hash:    "abc123",
			}},
		},
		webhook:    newTestWebhook(t.Context()),
		metrics:    metrics,
		readyCache: cache,
	}
	handler := app.routes()

	rec := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready/runtime", http.NoBody)
	req.Header.Set(admin.HeaderAdminToken, "ready-secret")
	req.Header.Set(admin.HeaderAdminUserID, testViewerUserID)
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("ready runtime status = %d, body = %s", rec.Code, rec.Body.String())
	}

	body := decodeReadyRuntimeBody(t, rec.Body.Bytes())
	if body.Status != readyStatusText {
		t.Fatalf("status = %q, want ready", body.Status)
	}

	if body.Runtime.StackWorkerProfile.ProfileID != "chatbotgo-test" || body.Runtime.StackWorkerProfile.ProfileHash != "abc123" {
		t.Fatalf("stackWorkerProfile = %#v", body.Runtime.StackWorkerProfile)
	}

	if body.Runtime.DrawPool.WorkersConfigured != 4 || body.Runtime.DrawPool.QueueSize != 32 {
		t.Fatalf("drawPool = %#v, want workers=4 queue=32", body.Runtime.DrawPool)
	}

	if body.Runtime.DrawCounters.AcceptedCount != 1 || body.Runtime.DrawCounters.QueueFullCount != 1 {
		t.Fatalf("drawCounters = %#v, want accepted=1 queueFull=1", body.Runtime.DrawCounters)
	}
}

func TestRoutesReadyRuntimeIncludesZeroDrawCountersWithoutMetricsBackend(t *testing.T) {
	t.Parallel()

	cache := newReadyStatusCache(time.Second)
	cache.Store(time.Now().UTC(), admin.DependencyStatus{Valkey: true, Iris: true}, nil)

	app := &App{
		cfg: &config.Config{
			AdminConfig: config.AdminConfig{
				AdminEnabled:    true,
				AdminToken:      "ready-secret",
				AdminUserIDs:    []string{testViewerUserID},
				AdminUserRoles:  map[string]string{testViewerUserID: "viewer"},
				AdminRateLimit:  100,
				AdminRateWindow: time.Minute,
			},
			ImageConfig: config.ImageConfig{
				DrawWorkers:   4,
				DrawQueueSize: 32,
			},
		},
		webhook:    newTestWebhook(t.Context()),
		readyCache: cache,
	}

	rec := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready/runtime", http.NoBody)
	req.Header.Set(admin.HeaderAdminToken, "ready-secret")
	req.Header.Set(admin.HeaderAdminUserID, testViewerUserID)
	app.routes().ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("ready runtime status = %d, body = %s", rec.Code, rec.Body.String())
	}

	body := decodeReadyRuntimeBody(t, rec.Body.Bytes())
	if body.Runtime.DrawCounters.AcceptedCount != 0 || body.Runtime.DrawCounters.QueueFullCount != 0 {
		t.Fatalf("drawCounters = %#v, want zero counters", body.Runtime.DrawCounters)
	}
}

type readyRuntimeBody struct {
	Status  string `json:"status"`
	Runtime struct {
		StackWorkerProfile struct {
			ContractVersion int    `json:"contractVersion"`
			ProfileID       string `json:"profileId"`
			ProfileHash     string `json:"profileHash"`
		} `json:"stackWorkerProfile"`
		DrawPool struct {
			WorkersConfigured int `json:"workersConfigured"`
			QueueSize         int `json:"queueSize"`
		} `json:"drawPool"`
		DrawCounters struct {
			AcceptedCount  uint64 `json:"acceptedCount"`
			QueueFullCount uint64 `json:"queueFullCount"`
		} `json:"drawCounters"`
	} `json:"runtime"`
}

func decodeReadyRuntimeBody(t *testing.T, data []byte) readyRuntimeBody {
	t.Helper()

	var body readyRuntimeBody

	if err := json.Unmarshal(data, &body); err != nil {
		t.Fatalf("json.Unmarshal(ready runtime) error = %v", err)
	}

	return body
}
