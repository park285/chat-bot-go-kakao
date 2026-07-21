package config

import (
	"path/filepath"
	"slices"
	"strings"
	"testing"
	"time"
)

func TestValidateRejectsRetiredSessionAllowedModels(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.Session.RetiredAllowedModelsConfigured = true

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"SESSION_ALLOWED_MODELS is retired and must be removed from the rendered environment",
	)
}

func TestValidateBotRejectsNonTerraChatModel(t *testing.T) {
	cfg := &Config{}

	cfg.CLIProxyAPIKey = testCLIProxyAPIKey
	cfg.CLIProxyBaseURL = "http://proxy.example/v1"
	cfg.CLIProxyModel = "gpt-5.6-luna"
	cfg.CLIProxyProvider = "openai_responses"

	problems := cfg.validateBotCLIProxy()
	if slices.Contains(problems, "CHAT_MODEL must be gpt-5.6-terra") {
		return
	}

	t.Fatalf("validateBotCLIProxy() problems = %q, want Terra-only rejection", problems)
}

func TestValidateBotRejectsAskJobTimeoutWithoutStreamCleanupHeadroom(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.CLIProxyStreamTimeout = 10 * time.Minute
	cfg.CommandAskJobTimeout = 10 * time.Minute
	cfg.CommandCleanupTimeout = 15 * time.Second

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms",
	)
}

func TestValidateBotAcceptsAskJobTimeoutWithStreamCleanupHeadroom(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.CLIProxyStreamTimeout = 10 * time.Minute
	cfg.CommandAskJobTimeout = 10*time.Minute + 15*time.Second
	cfg.CommandCleanupTimeout = 15 * time.Second

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestConfigH3EnabledRequiresCertAndKey(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.HTTPTransports = []string{testProtocolH2C, "h3"}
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

	cfg.HTTPTransports = []string{testProtocolH2C, "htp3"}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"unsupported CHATBOTGO_HTTP_TRANSPORTS value: htp3",
	)
}

func TestConfigHTTPTransportsRejectClientOnlyTransportValue(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.HTTPTransports = []string{testProtocolHTTP2}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"unsupported CHATBOTGO_HTTP_TRANSPORTS value: http2",
	)
}

func TestConfigRejectsH2CServerTransport(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.HTTPTransports = []string{testProtocolH2C}

	err := cfg.ValidateBot()
	if err == nil || !strings.Contains(err.Error(), "unsupported CHATBOTGO_HTTP_TRANSPORTS value: h2c") {
		t.Fatalf("ValidateBot() error = %v, want unsupported h2c", err)
	}
}

func TestConfigRequiresH3ServerTransport(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.HTTPTransports = []string{""}

	err := cfg.ValidateBot()
	if err == nil || !strings.Contains(err.Error(), "CHATBOTGO_HTTP_TRANSPORTS must include h3") {
		t.Fatalf("ValidateBot() error = %v, want h3 required", err)
	}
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
		"LOG_MAX_SIZE_MB must be >= 1",
		"LOG_MAX_BACKUPS must be >= 1",
		"LOG_MAX_AGE_DAYS must be >= 1",
		"RESPONSE_SCHEMA_DIR is required",
		"UI_LABELS_PATH is required",
		"RESPONSE_RENDERER_PATH is required",
		"MEMORY_CONTEXT_LIMIT must be <= MEMORY_TOP_K",
		"OTEL_TRACE_SAMPLE_RATIO must be between 0 and 1",
		"READY_CACHE_TTL must be >= 0",
		"READY_TIMEOUT must be >= 0",
		"ADMIN_TOKEN is required when ADMIN_ENABLED is true",
		"ADMIN_USER_IDS is required when ADMIN_ENABLED is true",
		"ADMIN_USER_ROLES[admin-2] must be one of viewer, operator, admin",
		"ADMIN_RATE_LIMIT must be >= 1",
		"ADMIN_RATE_WINDOW must be > 0",
		"ADMIN_AUDIT_MAX_ENTRIES must be >= 1",
		"ADMIN_AUDIT_RETENTION must be > 0",
		"IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS",
		"CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled",
		"MEMORY_INDEX_WORKERS must be >= 1",
		"MEMORY_INDEX_QUEUE_SIZE must be >= 1",
		"MEMORY_INDEX_RATE_BURST must be >= 1",
		"receive.max_body_bytes must be >= 1",
		"LAW_KEYWORD_EXTRACTION_TIMEOUT must be > 0",
		"CLIPROXY_IDLE_CONN_TIMEOUT must be > 0",
	)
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

func TestValidateBotRequiresDatabaseURLWhenMemoryDisabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.LongTermMemoryEnabled = false
	cfg.DatabaseURL = ""

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"DATABASE_URL is required",
	)
}

func TestValidateBotAllowsSplitRuntimeWithoutGeminiWhenImageQuotaDisabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DatabaseURL = testPostgresURL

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

	cfg.DatabaseURL = testPostgresURL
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
		"IRIS_BASE_URL must be a valid URL with a host when set",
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
