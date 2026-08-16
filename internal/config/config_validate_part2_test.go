package config

import (
	"testing"
	"time"
)

func TestIrisTransportH2CRequiresLoopbackDiagnostics(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisTransport = testProtocolH2C
	cfg.IrisBaseURL = "http://iris.example:3000"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_TRANSPORT=h2c is supported only for loopback diagnostics; production Iris egress requires h3",
	)
}

func TestIrisTransportHTTP2RequiresLoopbackDiagnostics(t *testing.T) {
	t.Parallel()

	for _, transport := range []string{testProtocolHTTP2, "h2"} {
		t.Run(transport, func(t *testing.T) {
			t.Parallel()

			cfg := newValidSplitBotConfig()

			cfg.IrisTransport = transport
			cfg.IrisBaseURL = "https://iris.example:3000"

			assertErrorContainsAll(t, cfg.ValidateBot(),
				"IRIS_TRANSPORT=http2 is supported only for loopback diagnostics; production Iris egress requires h3",
			)
		})
	}
}

func TestIrisTransportAllowsLoopbackDiagnosticsCarveout(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		transport string
		baseURL   string
	}{
		{name: "h2c http", transport: testProtocolH2C, baseURL: "http://127.0.0.1:3000"},
		{name: "http2 https", transport: testProtocolHTTP2, baseURL: "https://127.0.0.1:3000"},
		{name: "http1 http", transport: protocolHTTP1, baseURL: "http://127.0.0.1:3000"},
	}
	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if problems := validateIrisTransport(tc.transport, tc.baseURL); len(problems) != 0 {
				t.Fatalf("validateIrisTransport() problems = %#v, want none", problems)
			}
		})
	}
}

func TestIrisTransportRejectsLoopbackDiagnosticsSchemeMismatch(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		transport   string
		baseURL     string
		wantProblem string
	}{
		{
			name:        "h2c https",
			transport:   testProtocolH2C,
			baseURL:     "https://127.0.0.1:3000",
			wantProblem: "IRIS_TRANSPORT=h2c requires IRIS_BASE_URL=http://...",
		},
		{
			name:        "http2 http",
			transport:   testProtocolHTTP2,
			baseURL:     "http://127.0.0.1:3000",
			wantProblem: "IRIS_TRANSPORT=http2 requires IRIS_BASE_URL=https://...",
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			cfg := newValidSplitBotConfig()

			cfg.IrisTransport = tc.transport
			cfg.IrisBaseURL = tc.baseURL

			assertErrorContainsAll(t, cfg.ValidateBot(), tc.wantProblem)
		})
	}
}

func TestIrisTransportRejectsUnsupportedValue(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisTransport = "ftp"
	cfg.IrisBaseURL = "http://iris.example"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"unsupported IRIS_TRANSPORT: ftp",
	)
}

func TestIrisTransportHTTP1RequiresLoopbackDiagnostics(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisTransport = protocolHTTP1
	cfg.IrisBaseURL = "https://iris.example"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_TRANSPORT=http1 is supported only for loopback diagnostics; production Iris egress requires h3",
	)
}

func TestValidateBotRejectsInvalidStreamNotifyOrder(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.StreamNotifySecondDelay = 5 * time.Second
	cfg.StreamNotifyFirstDelay = 10 * time.Second

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"STREAM_NOTIFY_SECOND_DELAY must be greater than STREAM_NOTIFY_FIRST_DELAY",
	)
}

func TestValidateBotRejectsFallbackChatModel(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.FallbackChatModel = "gemini-3.5-flash"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"FALLBACK_CHAT_MODEL is not supported",
	)
}

func TestValidateBotRejectsHangangFallbackURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.HangangFallbackURL = "https://api.ivl.is/hangangtemp"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"HANGANG_FALLBACK_URL is not supported",
	)
}

func TestValidateBotRejectsFallbackChatProvider(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.FallbackChatProvider = "google_chat_completions"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"FALLBACK_CHAT_PROVIDER is not supported",
	)
}

func TestValidateBotRejectsInvalidCLIProxyProvider(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.CLIProxyProvider = "unsupported"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"CLIPROXY_PROVIDER must be empty, auto, openai_responses, google_chat_completions, or moonshot_chat_completions",
	)
}

func TestValidateBotRequiresDrawQueueSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DrawWorkers = 0
	cfg.DrawQueueSize = 0

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"DRAW_WORKERS must be >= 1",
		"DRAW_QUEUE_SIZE must be >= 1",
	)
}

func TestValidateBotRejectsUndersizedDrawQueue(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DrawWorkers = 4
	cfg.DrawQueueSize = 31
	cfg.DrawWorkerProfile.Validation.MinQueuePerWorker = 8

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"draw_pool.queue_size must be >= draw_pool.workers * validation.min_queue_per_worker",
	)
}

func TestValidateBotRejectsActualDrawQueueWhenProfileIsStale(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DrawWorkers = 4
	cfg.DrawQueueSize = 16
	cfg.DrawWorkerProfile.DrawPool.Workers = 4
	cfg.DrawWorkerProfile.DrawPool.QueueSize = 32
	cfg.DrawWorkerProfile.Validation.MinQueuePerWorker = 8

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"draw_pool.queue_size must be >= draw_pool.workers * validation.min_queue_per_worker",
	)
}
