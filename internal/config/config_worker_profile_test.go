package config

import (
	"net/http"
	"net/http/httptest"
	"testing"
)

func newIrisRuntimeDiagnosticsServer(t *testing.T, body string) *httptest.Server {
	t.Helper()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/diagnostics/runtime" {
			http.NotFound(w, r)

			return
		}

		w.Header().Set("Content-Type", "application/json")

		_, _ = w.Write([]byte(body))
	}))

	t.Cleanup(server.Close)

	return server
}

func loadTestWorkerProfileDiagnosticsJSON() string {
	return `{
		"state": "running",
		"workers": {
			"webhook": {
				"webhookPipeline": {
					"profileEnabled": true,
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
							"lane_idle_timeout_ms": 750
						},
						"receive": {
							"workers": 18,
							"queue_size": 512,
							"enqueue_timeout_ms": 75,
							"handler_timeout_ms": 35000,
							"max_body_bytes": 131072,
							"dedup_ttl_ms": 60000,
							"dedup_timeout_ms": 200
						},
						"bot_pool": {
							"workers": 12,
							"queue_size": 150
						},
						"validation": {
							"min_queue_per_endpoint_multiplier": 4,
							"require_receive_capacity_for_endpoint_burst": true
						}
					}
				}
			}
		}
	}`
}
