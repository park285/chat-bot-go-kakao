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

func TestValidateBotRejectsInvalidCLIProxyProvider(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.CLIProxyProvider = "unsupported"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"CLIPROXY_PROVIDER must be empty, auto, openai_responses, google_chat_completions, or moonshot_chat_completions",
	)
}

func TestValidateBotRequiresImageGenerationModelWhenEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationModel = ""
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_MODEL is required when image generation is enabled",
	)
}

func TestValidateBotRequiresImageEditModelWhenEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageEditModel = ""
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_EDIT_MODEL is required when image generation is enabled",
	)
}

func TestValidateBotRejectsRetiredImageRoutingVariables(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.RetiredImageRoutingSet = true

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_BACKENDS, IMA2_SERVER_URL, GCP_IMAGE_LOCATION, and GEMINI_IMAGE_* routing variables are retired",
	)
}

func TestValidateBotRejectsInvalidImageGenerationSize(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = "1025x1536"
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels",
	)
}

func TestValidateBotRequiresImageGenerationSizeWhenEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = ""
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_SIZE must be auto or WxH with 16px-aligned sides",
	)
}

func TestValidateBotRejectsInvalidImageGenerationModeration(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationModeration = "strict"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_MODERATION must be low or auto",
	)
}

func TestValidateBotAllowsImageGenerationSizeAuto(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DatabaseURL = testPostgresURL
	cfg.ImageQuotaDaily = 50
	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageEditModel = DefaultImageEditModel
	cfg.ImageGenerationSize = imageGenerationValueAuto
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotSkipsImageSettingsWhenGenerationDisabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DatabaseURL = testPostgresURL
	cfg.ImageGenerationEnabled = false
	cfg.ImageGenerationModel = ""
	cfg.ImageGenerationSize = "invalid"
	cfg.ImageGenerationModeration = "invalid"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRequiresCaptureProducerSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.LongTermMemoryEnabled = true
	applyValidDatabaseRuntimeConfig(cfg)
	applyValidMemoryConfig(cfg)

	invalidateCaptureProducerSettings(cfg)

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"MEMORY_INDEX_TIMEOUT must be > 0",
		"MEMORY_INDEX_WORKERS must be >= 1",
		"MEMORY_INDEX_QUEUE_SIZE must be >= 1",
		"MEMORY_INDEX_RATE_LIMIT must be >= 0",
		"MEMORY_INDEX_RATE_BURST must be >= 1",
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

func TestValidateBotRequiresAgentMemoryRuntimeSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.LongTermMemoryEnabled = true
	cfg.DatabaseURL = ""
	cfg.GCPProject = ""
	cfg.GeminiIndexModel = ""
	cfg.MemoryTopK = 0
	cfg.MemoryContextLimit = 0

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"DATABASE_URL is required",
		"GCP_PROJECT or GEMINI_APIKEY is required",
		"MEMORY_INDEX_MODEL is required",
		"MEMORY_TOP_K must be >= 1",
		"MEMORY_CONTEXT_LIMIT must be >= 1",
	)
}

func TestValidateBotAcceptsAgentMemoryWithAPIKeyOnly(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.LongTermMemoryEnabled = true
	cfg.DatabaseURL = testPostgresURL
	cfg.GCPProject = ""
	cfg.GeminiAPIKey = testGeminiAPIKey
	cfg.GeminiIndexModel = testModelGeminiFlashLite

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v, want nil", err)
	}
}

func TestValidateMemoryAllowsSplitRuntimeWithoutIrisOrCLIProxy(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()
	if err := cfg.ValidateMemory(); err != nil {
		t.Fatalf("ValidateMemory() error = %v", err)
	}
}

func TestValidateMemoryIgnoresStructuredOutputAssetsWhenFeatureEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()

	cfg.PromptsStructuredOutputs = true
	cfg.ResponseSchemaDir = ""
	cfg.UILabelsPath = ""
	cfg.ResponseRendererPath = ""
	cfg.UserTemplatesDir = ""

	if err := cfg.ValidateMemory(); err != nil {
		t.Fatalf("ValidateMemory() error = %v", err)
	}
}
