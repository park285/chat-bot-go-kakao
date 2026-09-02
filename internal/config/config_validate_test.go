package config

import (
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func TestValidateBotAcceptsConfiguredChatModel(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.CLIProxyModel = "gpt-5.6-sol"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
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

	cfg.HTTPTransports = []string{"h3"}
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

	cfg.HTTPTransports = []string{"htp3"}

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"unsupported CHATBOTGO_HTTP_TRANSPORTS value: htp3",
	)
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

func TestValidateRejectsTextLogFormat(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.LogFormat = "text"

	assertErrorContainsAll(t, cfg.Validate(), "LOG_FORMAT must be json")
}

func TestValidate(t *testing.T) {
	t.Parallel()

	valid := newValidConfig()
	if err := valid.Validate(); err != nil {
		t.Fatalf("Validate() error = %v", err)
	}

	invalid := invalidConfigForValidation(valid)

	assertErrorContainsAll(t, invalid.Validate(),
		"LOG_FORMAT must be json",
		"LOG_DIR must not be empty",
		"LOG_FILE must not be empty",
		"LOG_MAX_SIZE_MB must be >= 1",
		"LOG_MAX_BACKUPS must be >= 1",
		"LOG_MAX_AGE_DAYS must be >= 1",
		"RESPONSE_SCHEMA_DIR is required",
		"UI_LABELS_PATH is required",
		"RESPONSE_RENDERER_PATH is required",
		"OTEL_TRACE_SAMPLE_RATIO must be between 0 and 1",
		"READY_CACHE_TTL must be >= 0",
		"READY_TIMEOUT must be >= 0",
		"ADMIN_TOKEN is required when ADMIN_ENABLED is true",
		"ADMIN_USER_IDS is required when ADMIN_ENABLED is true",
		"ADMIN_USER_ROLES: 1 entry with a role outside viewer, operator, admin",
		"ADMIN_RATE_LIMIT must be >= 1",
		"ADMIN_RATE_WINDOW must be > 0",
		"ADMIN_AUDIT_MAX_ENTRIES must be >= 1",
		"ADMIN_AUDIT_RETENTION must be > 0",
		"IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS",
		"CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled",
		"receive.max_body_bytes must be >= 1",
		"LAW_KEYWORD_EXTRACTION_TIMEOUT must be > 0",
		"CLIPROXY_IDLE_CONN_TIMEOUT must be > 0",
	)
}

func TestValidateRejectsShortAdminTokenWhenAdminEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.AdminToken = strings.Repeat("a", minAdminTokenBytes-1)

	assertErrorContainsAll(t, cfg.Validate(), "ADMIN_TOKEN must contain at least 32 bytes when ADMIN_ENABLED is true")
}

func TestValidateRejectsNonPositiveCLIProxyTimeout(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.CLIProxyTimeout = 0

	assertErrorContainsAll(t, cfg.ValidateBot(), "CLIPROXY_TIMEOUT must be > 0")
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
}

func TestValidateBotRequiresDatabaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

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
	cfg.DatabaseURL = ""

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

// EXPIRE는 초 단위 절삭이라 1초 미만 TTL은 EXPIRE 0이 되고, Valkey는 그것을 즉시 삭제로
// 처리한다. 실패 모드가 기동 에러가 아니라 세션 데이터 파괴이므로 기동에서 막아야 한다.
func TestValidateBotRejectsSubSecondSessionTTL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.Session.TTL = 900 * time.Millisecond

	assertErrorContainsAll(t, cfg.ValidateBot(), "SESSION_TTL must be >= 1s")

	cfg.Session.TTL = time.Second

	if err := cfg.ValidateBot(); err != nil && strings.Contains(err.Error(), "SESSION_TTL") {
		t.Fatalf("ValidateBot() error = %v, want a 1s TTL accepted", err)
	}
}

const testUnsupportedIrisTransport = "ftp"

func TestIrisTransportAllowsLoopbackDiagnosticsCarveout(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		transport string
		baseURL   string
	}{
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

func TestIrisTransportRejectsUnsupportedValue(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisTransport = testUnsupportedIrisTransport
	cfg.IrisBaseURL = "http://iris.example"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"unsupported IRIS_TRANSPORT: ftp",
	)
}

func TestIrisTransportUnsupportedValueIsReportedIndependentOfBaseURL(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		transport string
		baseURL   string
		want      []string
	}{
		{name: "unsupported with empty base url", transport: testUnsupportedIrisTransport, baseURL: "", want: []string{"unsupported IRIS_TRANSPORT: ftp"}},
		{name: "unsupported with unparsable base url", transport: testUnsupportedIrisTransport, baseURL: "http://[::1", want: []string{"unsupported IRIS_TRANSPORT: ftp"}},
		{name: "supported with empty base url", transport: "h3", baseURL: ""},
		{name: "empty transport with empty base url", transport: "", baseURL: ""},
		{name: "supported with unparsable base url defers to url check", transport: "h3", baseURL: "http://[::1"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := validateIrisTransport(tc.transport, tc.baseURL)
			if len(tc.want) == 0 {
				if len(got) != 0 {
					t.Fatalf("validateIrisTransport() problems = %#v, want none", got)
				}

				return
			}

			if len(got) != len(tc.want) || got[0] != tc.want[0] {
				t.Fatalf("validateIrisTransport() problems = %#v, want %#v", got, tc.want)
			}
		})
	}
}

func TestValidateBotRejectsUnsupportedIrisTransportWithoutBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisTransport = testUnsupportedIrisTransport
	cfg.IrisBaseURL = ""

	assertErrorContainsAll(t, cfg.ValidateBot(), "unsupported IRIS_TRANSPORT: ftp")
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
		"CLIPROXY_PROVIDER must be empty, auto, openai_responses, google_chat_completions, moonshot_chat_completions, or deepseek_chat_completions",
	)
}

func TestValidateBotRequiresDrawQueueSettings(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DrawWorkers = 0
	cfg.DrawQueueSize = 0

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"draw configured_workers must be >= 1",
		"draw queue capacity must be >= 1",
	)
}

func TestValidateBotAcceptsDeepSeekCLIProxyProvider(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.CLIProxyProvider = "deepseek_chat_completions"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v, want deepseek_chat_completions accepted", err)
	}
}
