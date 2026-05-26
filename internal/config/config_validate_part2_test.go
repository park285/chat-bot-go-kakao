package config

import (
	"testing"
	"time"
)

func TestIrisTransportH2CRequiresHTTPBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisTransport = testProtocolH2C
	cfg.IrisBaseURL = "https://iris.example:3000"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_TRANSPORT=h2c requires IRIS_BASE_URL=http://...",
	)
}

func TestIrisTransportHTTP2RequiresHTTPSBaseURL(t *testing.T) {
	t.Parallel()

	for _, transport := range []string{testProtocolHTTP2, "h2"} {
		t.Run(transport, func(t *testing.T) {
			t.Parallel()

			cfg := newValidSplitBotConfig()

			cfg.IrisTransport = transport
			cfg.IrisBaseURL = "http://iris.example:3000"

			assertErrorContainsAll(t, cfg.ValidateBot(),
				"IRIS_TRANSPORT=http2 requires IRIS_BASE_URL=https://...",
			)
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

func TestValidateBotRejectsUnknownImageBackend(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendCLIProxy, "unknown_backend"}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`IMAGE_BACKENDS contains unknown backend "unknown_backend"`,
	)
}

func TestValidateBotRequiresIMA2ServerURLWhenIMA2BackendConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendIMA2, ImageBackendCLIProxy}
	cfg.IMA2ServerURL = ""

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMA2_SERVER_URL is required when IMAGE_BACKENDS includes ima2",
	)
}

func TestValidateBotRejectsInvalidIMA2ServerURLWhenIMA2BackendConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendIMA2, ImageBackendCLIProxy}
	cfg.IMA2ServerURL = "host.docker.internal:33331"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMA2_SERVER_URL must be an absolute http(s) URL when IMAGE_BACKENDS includes ima2",
	)
}

func TestValidateBotRejectsInvalidIMA2ImageSizeWhenIMA2BackendConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendIMA2, ImageBackendCLIProxy}
	cfg.IMA2ServerURL = "http://ima2.example"
	cfg.IMA2ImageSize = "1025x1536"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMA2_IMAGE_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels when IMAGE_BACKENDS includes ima2",
	)
}

func TestValidateBotAllowsIMA2ImageSizeAutoWhenIMA2BackendConfigured(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendIMA2, ImageBackendCLIProxy}
	cfg.IMA2ServerURL = "http://ima2.example"
	cfg.IMA2ImageSize = "auto"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotDoesNotRequireIMA2ServerURLWhenIMA2BackendAbsent(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageBackends = []string{ImageBackendCLIProxy, ImageBackendGeminiAPI}
	cfg.IMA2ServerURL = ""

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotAllowsCaptureProducerWithoutDLQConsumerSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	clearCaptureConsumerSettings(cfg)

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRequiresCaptureProducerSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	invalidateCaptureProducerSettings(cfg)

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"MEMORY_INDEX_TIMEOUT must be > 0",
		"MEMORY_INDEX_WORKERS must be >= 1",
		"MEMORY_INDEX_QUEUE_SIZE must be >= 0",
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

func TestValidateBotRequiresMemoryServiceTransportSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.MemoryServiceDialTimeout = 0
	cfg.MemoryServiceResponseHeaderTimeout = 0
	cfg.MemoryServiceIdleConnTimeout = 0
	cfg.MemoryServiceMaxIdleConns = 0
	cfg.MemoryServiceMaxIdleConnsPerHost = 2

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"MEMORY_SERVICE_DIAL_TIMEOUT must be > 0",
		"MEMORY_SERVICE_RESPONSE_HEADER_TIMEOUT must be > 0",
		"MEMORY_SERVICE_IDLE_CONN_TIMEOUT must be > 0",
		"MEMORY_SERVICE_MAX_IDLE_CONNS must be >= 1",
		"MEMORY_SERVICE_MAX_IDLE_CONNS_PER_HOST must be <= MEMORY_SERVICE_MAX_IDLE_CONNS",
	)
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

func TestValidateMemoryRequiresMemoryServiceToken(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()

	cfg.MemoryServiceToken = ""

	assertErrorContainsAll(t, cfg.ValidateMemory(),
		"MEMORY_SERVICE_TOKEN is required",
	)
}

func TestValidateMemoryRequiresCaptureConsumerSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()

	clearCaptureConsumerSettings(cfg)

	assertErrorContainsAll(t, cfg.ValidateMemory(),
		"MEMORY_CAPTURE_DLQ_STREAM_KEY is required",
		"MEMORY_CAPTURE_CONSUMER_GROUP is required",
		"MEMORY_CAPTURE_CONSUMER_COUNT must be >= 1",
		"MEMORY_CAPTURE_MAX_RETRIES must be >= 1",
		"MEMORY_CAPTURE_CLAIM_IDLE must be > 0",
	)
}
