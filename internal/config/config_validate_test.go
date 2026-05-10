package config

import (
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func TestValidateRejectsAmbiguousSessionModelAliases(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.AllowedModels = []string{
		"gpt-5.4-mini",
		"gpt 5.4 mini",
	}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`SESSION_ALLOWED_MODELS has ambiguous user-facing model alias "gpt-5-4-mini"`,
	)
}

func TestConfigH3EnabledRequiresCertAndKey(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()
	cfg.HTTPTransports = []string{"h2c", "h3"}
	cfg.H3Addr = ":31001"
	cfg.H3CertFile = ""
	cfg.H3KeyFile = ""

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"CHATBOTGO_H3_CERT_FILE is required when h3 transport is enabled",
		"CHATBOTGO_H3_KEY_FILE is required when h3 transport is enabled",
	)
}

func TestConfigH3AliasesRequireCertAndKey(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()
	cfg.HTTPTransports = []string{"http/3", "quic"}
	cfg.H3Addr = ":31001"
	cfg.H3CertFile = ""
	cfg.H3KeyFile = ""

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"CHATBOTGO_H3_CERT_FILE is required when h3 transport is enabled",
		"CHATBOTGO_H3_KEY_FILE is required when h3 transport is enabled",
	)
}

func TestConfigHTTPTransportsRejectUnsupportedValue(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()
	cfg.HTTPTransports = []string{"h2c", "htp3"}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"unsupported CHATBOTGO_HTTP_TRANSPORTS value: htp3",
	)
}

func TestConfigHTTPTransportsRejectClientOnlyTransportValue(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()
	cfg.HTTPTransports = []string{"http2"}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"unsupported CHATBOTGO_HTTP_TRANSPORTS value: http2",
	)
}

func TestConfigH2COnlyDoesNotRequireH3Cert(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()
	cfg.HTTPTransports = []string{"h2c"}
	cfg.H3Addr = ""
	cfg.H3CertFile = ""
	cfg.H3KeyFile = ""

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateRejectsAmbiguousGPT55ConvenienceAliases(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.AllowedModels = []string{
		"gpt-5.5",
		"gpt55",
	}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`SESSION_ALLOWED_MODELS has ambiguous user-facing model alias "gpt-5-5"`,
	)
}

func TestValidateRejectsAmbiguousKimiSessionModelAliases(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.AllowedModels = []string{
		"kimi-k2.6",
		"kimi-2.6",
	}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`SESSION_ALLOWED_MODELS has ambiguous user-facing model alias "kimi-2-6"`,
	)
}

func TestValidateRejectsAmbiguousKimiConvenienceAliases(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.AllowedModels = []string{
		"kimi-k2.6",
		"kimi26",
	}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		`SESSION_ALLOWED_MODELS has ambiguous user-facing model alias "kimi-2-6"`,
	)
}

func TestValidate(t *testing.T) {
	t.Parallel()

	valid := newValidConfig()
	if err := valid.Validate(); err != nil {
		t.Fatalf("Validate() error = %v", err)
	}

	invalid := invalidConfigForValidation(valid)

	assertErrorContainsAll(t, invalid.Validate(),
		"LOG_FORMAT must be json or text",
		"LOG_DIR must not be empty",
		"LOG_FILE must not be empty",
		"RESPONSE_SCHEMA_DIR is required",
		"UI_LABELS_PATH is required",
		"RESPONSE_RENDERER_PATH is required",
		"MEMORY_EMBED_MODEL must start with gemini-embedding-2",
		"MEMORY_CONTEXT_LIMIT must be <= MEMORY_TOP_K",
		"MEMORY_MIN_SCORE must be between -1 and 1",
		"OTEL_TRACE_SAMPLE_RATIO must be between 0 and 1",
		"READY_CACHE_TTL must be >= 0",
		"ADMIN_TOKEN is required when ADMIN_ENABLED is true",
		"ADMIN_USER_IDS is required when ADMIN_ENABLED is true",
		"ADMIN_USER_ROLES[admin-2] must be one of viewer, operator, admin",
		"ADMIN_RATE_LIMIT must be >= 1",
		"ADMIN_RATE_WINDOW must be > 0",
		"ADMIN_AUDIT_MAX_ENTRIES must be >= 1",
		"ADMIN_AUDIT_RETENTION must be > 0",
		"IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS",
		"CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled",
		"MEMORY_SCORE_FRESHNESS_WEIGHT must be >= 0",
		"MEMORY_FRESHNESS_HALF_LIFE must be > 0",
		"MEMORY_SEARCH_CANDIDATE_MULTIPLIER must be >= 1",
		"MEMORY_HNSW_EF_SEARCH must be >= 1",
		"MEMORY_HNSW_ITERATIVE_SCAN must be empty, off, strict_order, or relaxed_order",
		"MEMORY_INDEX_WORKERS must be >= 1",
		"MEMORY_INDEX_QUEUE_SIZE must be >= 0",
		"MEMORY_INDEX_RATE_BURST must be >= 1",
		"WEBHOOK_MAX_BODY_BYTES must be >= 1",
		"LAW_KEYWORD_EXTRACTION_TIMEOUT must be > 0",
		"CLIPROXY_IDLE_CONN_TIMEOUT must be > 0",
		"MEMORY_SERVICE_DIAL_TIMEOUT must be > 0",
		"MEMORY_SERVICE_RESPONSE_HEADER_TIMEOUT must be > 0",
		"MEMORY_SERVICE_IDLE_CONN_TIMEOUT must be > 0",
		"MEMORY_SERVICE_MAX_IDLE_CONNS must be >= 1",
		"MEMORY_SERVICE_MAX_IDLE_CONNS_PER_HOST must be <= MEMORY_SERVICE_MAX_IDLE_CONNS",
	)
}

func TestValidateAcceptsHNSWIterativeScanOff(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.MemoryHNSWIterativeScan = "off"

	if err := cfg.Validate(); err != nil {
		t.Fatalf("Validate() error = %v; want nil for HNSW iterative_scan=off", err)
	}
}

func TestValidateAllowsMissingStructuredOutputAssetsWhenFeatureFlagDisabled(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.PromptsStructuredOutputs = false
	cfg.ResponseSchemaDir = ""
	cfg.UILabelsPath = ""
	cfg.ResponseRendererPath = ""
	cfg.UserTemplatesDir = ""

	if err := cfg.Validate(); err != nil {
		t.Fatalf("Validate() error = %v", err)
	}
}

func TestValidateRejectsMissingStructuredOutputAssetPaths(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.ResponseSchemaDir = filepath.Join(t.TempDir(), "missing-schemas")
	cfg.UILabelsPath = filepath.Join(t.TempDir(), "missing-ui-labels.yml")
	cfg.ResponseRendererPath = filepath.Join(t.TempDir(), "missing-response-renderer.yml")

	assertErrorContainsAll(t, cfg.Validate(),
		"RESPONSE_SCHEMA_DIR must point to an existing directory",
		"UI_LABELS_PATH must point to an existing file",
		"RESPONSE_RENDERER_PATH must point to an existing file",
	)
}

func TestValidateRejectsStructuredOutputSchemaDirWithoutParseableRequiredSchemas(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.ResponseSchemaDir = writeStructuredOutputSchemaFixtureDir(t, map[string]string{
		"bot": `{"type":`,
		"sim": `{"type":"object"}`,
	})

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"RESPONSE_SCHEMA_DIR must load bot schema",
		"RESPONSE_SCHEMA_DIR must load law schema",
	)
}

func TestValidateRejectsStructuredOutputUILabelCatalogThatCannotLoad(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.UILabelsPath = writeStructuredOutputFixtureFile(t, "ui_labels.yml", "ko: [")

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"UI_LABELS_PATH must load label catalog",
	)
}

func TestValidateRejectsStructuredOutputRendererConfigThatCannotLoad(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.ResponseRendererPath = writeStructuredOutputFixtureFile(t, "response_renderer.yml", "search_status: [")

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"RESPONSE_RENDERER_PATH must load renderer config",
	)
}

func TestValidateRejectsWhitespaceOnlyStructuredOutputAssetPaths(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.PromptsStructuredOutputs = true
	cfg.ResponseSchemaDir = "   "
	cfg.UILabelsPath = "   "
	cfg.ResponseRendererPath = "   "

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"RESPONSE_SCHEMA_DIR is required",
		"UI_LABELS_PATH is required",
		"RESPONSE_RENDERER_PATH is required",
	)
}

func TestValidateMethodsWrapValidationProblems(t *testing.T) {
	t.Parallel()

	cfg := &Config{}

	if err := cfg.Validate(); err == nil || !strings.Contains(err.Error(), "validate config:") {
		t.Fatalf("Validate() error = %v, want wrapped validation context", err)
	}

	if err := cfg.ValidateBot(); err == nil || !strings.Contains(err.Error(), "validate bot config:") {
		t.Fatalf("ValidateBot() error = %v, want wrapped validation context", err)
	}

	if err := cfg.ValidateMemory(); err == nil || !strings.Contains(err.Error(), "validate memory config:") {
		t.Fatalf("ValidateMemory() error = %v, want wrapped validation context", err)
	}
}

func TestValidateBotAllowsSplitRuntimeWithoutDatabaseOrGeminiWhenImageQuotaDisabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()
	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRequiresDatabaseWhenImageQuotaEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageQuotaDaily = 5

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"DATABASE_URL is required when IMAGE_QUOTA_DAILY > 0",
	)
}

func TestValidateBotAllowsEmptyIrisBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisBaseURL = ""

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRejectsInvalidIrisBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisBaseURL = "://bad"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_BASE_URL must be a valid URL when set",
	)
}

func TestIrisTransportH3RequiresHTTPSBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()
	cfg.IrisTransport = "h3"
	cfg.IrisBaseURL = "http://iris.example:31001"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_TRANSPORT=h3 requires IRIS_BASE_URL=https://...",
	)
}

func TestIrisTransportH3AliasesRequireHTTPSBaseURL(t *testing.T) {
	t.Parallel()

	for _, transport := range []string{"http3", "http/3", "quic"} {
		t.Run(transport, func(t *testing.T) {
			t.Parallel()

			cfg := newValidSplitBotConfig()
			cfg.IrisTransport = transport
			cfg.IrisBaseURL = "http://iris.example:31001"

			assertErrorContainsAll(t, cfg.ValidateBot(),
				"IRIS_TRANSPORT=h3 requires IRIS_BASE_URL=https://...",
			)
		})
	}
}

func TestIrisTransportH2CRequiresHTTPBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()
	cfg.IrisTransport = "h2c"
	cfg.IrisBaseURL = "https://iris.example:3000"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_TRANSPORT=h2c requires IRIS_BASE_URL=http://...",
	)
}

func TestIrisTransportHTTP2RequiresHTTPSBaseURL(t *testing.T) {
	t.Parallel()

	for _, transport := range []string{"http2", "h2"} {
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
