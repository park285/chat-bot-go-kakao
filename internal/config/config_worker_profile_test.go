package config

import (
	"bytes"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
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
					"profileVersion": 1,
					"profileId": "chatbotgo-test",
					"profileHash": "092404374e6b5758fc6b629e8733198df390a7bfd167ef646f07646d124b31ad",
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

func TestApplyBotWebhookEnvConfigRejectsProducerHashMismatch(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	diagnostics := strings.Replace(
		loadTestWorkerProfileDiagnosticsJSON(),
		"092404374e6b5758fc6b629e8733198df390a7bfd167ef646f07646d124b31ad",
		"5f4bb7659f48a6064e959f6985b0996d7f9cb9f9866d1c47bad98a416f6f6994",
		1,
	)
	server := newIrisRuntimeDiagnosticsServer(t, diagnostics)
	cfg := testIrisProfileConfig(server.URL)

	err := applyBotWebhookEnvConfig(t.Context(), cfg)
	if err == nil {
		t.Fatal("applyBotWebhookEnvConfig() error = nil, want producer hash mismatch")
	}

	if !strings.Contains(err.Error(), "profileHash") {
		t.Fatalf("applyBotWebhookEnvConfig() error = %v", err)
	}
}

func TestApplyBotWebhookEnvConfigWarnsThatAutoIsStrictAlias(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeAuto)

	server := newIrisRuntimeDiagnosticsServer(t, loadTestWorkerProfileDiagnosticsJSON())

	var logs bytes.Buffer

	previous := slog.Default()

	slog.SetDefault(slog.New(slog.NewJSONHandler(&logs, nil)))
	t.Cleanup(func() { slog.SetDefault(previous) })

	if err := applyBotWebhookEnvConfig(t.Context(), testIrisProfileConfig(server.URL)); err != nil {
		t.Fatalf("applyBotWebhookEnvConfig() error = %v", err)
	}

	if !strings.Contains(logs.String(), "iris_worker_profile_mode_auto_deprecated") {
		t.Fatalf("logs = %s, want auto strict-alias warning", logs.String())
	}
}

func TestEffectiveWorkerProfileIdentityKeepsPipelineAndJobHashesSeparate(t *testing.T) {
	cfg := &Config{WebhookConfig: WebhookConfig{
		IrisPipelineProfileHash: "iris-hash",
		ChatbotJobProfileHash:   "job-hash",
	}}
	refreshEffectiveWorkerProfileHash(cfg)

	if cfg.IrisPipelineProfileHash != "iris-hash" || cfg.ChatbotJobProfileHash != "job-hash" {
		t.Fatalf("source identities changed: iris=%q job=%q", cfg.IrisPipelineProfileHash, cfg.ChatbotJobProfileHash)
	}

	if len(cfg.EffectiveWorkerProfileHash) != 64 || cfg.EffectiveWorkerProfileHash == cfg.IrisPipelineProfileHash || cfg.EffectiveWorkerProfileHash == cfg.ChatbotJobProfileHash {
		t.Fatalf("effective hash = %q, want distinct sha256 identity", cfg.EffectiveWorkerProfileHash)
	}
}

func testIrisProfileConfig(baseURL string) *Config {
	return &Config{IrisConfig: IrisConfig{
		IrisBaseURL:               baseURL,
		IrisBotToken:              "test-token",
		IrisTransport:             protocolHTTP1,
		IrisClientTimeout:         time.Second,
		IrisDialTimeout:           time.Second,
		IrisResponseHeaderTimeout: time.Second,
		IrisIdleConnTimeout:       time.Second,
		IrisMaxIdleConns:          1,
		IrisMaxIdleConnsPerHost:   1,
	}}
}
