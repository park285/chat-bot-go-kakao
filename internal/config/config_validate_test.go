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

	cfg.ChatModel = "gpt-5.6-sol"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRejectsAskJobTimeoutWithoutStreamCleanupHeadroom(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.AIStreamTimeout = 10 * time.Minute
	cfg.CommandAskJobTimeout = 10 * time.Minute
	cfg.CommandCleanupTimeout = 15 * time.Second

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"command.ask_timeout_ms must be >= AI_STREAM_TIMEOUT + command.cleanup_timeout_ms",
	)
}

func TestValidateBotAcceptsAskJobTimeoutWithStreamCleanupHeadroom(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.AIStreamTimeout = 10 * time.Minute
	cfg.CommandAskJobTimeout = 10*time.Minute + 15*time.Second
	cfg.CommandCleanupTimeout = 15 * time.Second

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestConfigH3EnabledRequiresCertAndKey(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.H3Addr = ":31001"
	cfg.H3CertFile = ""
	cfg.H3KeyFile = ""

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"CHATBOTGO_H3_CERT_FILE is required",
		"CHATBOTGO_H3_KEY_FILE is required",
	)
}

func TestValidateRejectsTextLogFormat(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.LogFormat = "text"

	assertErrorContainsAll(t, cfg.ValidateBot(), "LOG_FORMAT must be json")
}

func TestValidate(t *testing.T) {
	t.Parallel()

	valid := newValidConfig()
	if err := valid.ValidateBot(); err != nil {
		t.Fatalf("Validate() error = %v", err)
	}

	invalid := invalidConfigForValidation(valid)

	assertErrorContainsAll(t, invalid.ValidateBot(),
		"LOG_FORMAT must be json",
		"LOG_DIR must not be empty",
		"LOG_FILE must not be empty",
		"LOG_MAX_SIZE_MB must be >= 1",
		"LOG_MAX_BACKUPS must be >= 1",
		"LOG_MAX_AGE_DAYS must be >= 1",
		"RESPONSE_SCHEMA_DIR is required",
		"UI_LABELS_PATH is required",
		"RESPONSE_RENDERER_PATH is required",
		"READY_CACHE_TTL must be > 0",
		"READY_TIMEOUT must be > 0",
		"ADMIN_TOKEN is required when ADMIN_ENABLED is true",
		"ADMIN_USER_IDS is required when ADMIN_ENABLED is true",
		"ADMIN_USER_ROLES: 1 entry with a role outside viewer, operator, admin",
		"ADMIN_RATE_LIMIT must be >= 1",
		"ADMIN_RATE_WINDOW must be > 0",
		"ADMIN_AUDIT_MAX_ENTRIES must be >= 1",
		"ADMIN_AUDIT_RETENTION must be > 0",
		"AI_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled",
		"AI_IDLE_CONN_TIMEOUT must be > 0",
	)
}

func TestValidateRejectsShortAdminTokenWhenAdminEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.AdminToken = strings.Repeat("a", minAdminTokenBytes-1)

	assertErrorContainsAll(t, cfg.ValidateBot(), "ADMIN_TOKEN must contain at least 32 bytes when ADMIN_ENABLED is true")
}

func TestValidateRejectsNonPositiveAITimeout(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.AITimeout = 0

	assertErrorContainsAll(t, cfg.ValidateBot(), "AI_TIMEOUT must be > 0")
}

func TestValidateRejectsNonPositiveHangangAPITimeout(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.HangangAPITimeout = 0

	assertErrorContainsAll(t, cfg.ValidateBot(), "HANGANG_API_TIMEOUT must be > 0")
}

func TestValidateRejectsMissingStructuredOutputAssetPaths(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.ResponseSchemaDir = filepath.Join(t.TempDir(), "missing-schemas")
	cfg.UILabelsPath = filepath.Join(t.TempDir(), "missing-ui-labels.yml")
	cfg.ResponseRendererPath = filepath.Join(t.TempDir(), "missing-response-renderer.yml")

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"RESPONSE_SCHEMA_DIR must point to an existing directory",
		"UI_LABELS_PATH must point to an existing file",
		"RESPONSE_RENDERER_PATH must point to an existing file",
	)
}

func TestValidateRejectsWhitespaceOnlyStructuredOutputAssetPaths(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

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

	if err := cfg.ValidateBot(); err == nil || !strings.Contains(err.Error(), "validate bot config:") {
		t.Fatalf("ValidateBot() error = %v, want wrapped validation context", err)
	}
}

func TestValidateBotRequiresDatabaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DatabaseURL = ""

	err := cfg.ValidateBot()
	if err == nil {
		t.Fatal("ValidateBot() error = nil, want DATABASE_URL error")
	}

	assertErrorContainsAll(t, err, "DATABASE_URL is required")

	if count := strings.Count(err.Error()+";", "DATABASE_URL is required;"); count != 1 {
		t.Fatalf("DATABASE_URL problem count = %d, want 1: %v", count, err)
	}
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

func TestValidateBotRequiresIrisBaseURL(t *testing.T) {
	t.Parallel()

	for _, baseURL := range []string{"", " \t "} {
		cfg := newValidSplitBotConfig()

		cfg.DatabaseURL = testPostgresURL
		cfg.IrisBaseURL = baseURL

		assertErrorContainsAll(t, cfg.ValidateBot(), "IRIS_BASE_URL is required")
	}
}

func TestValidateBotRejectsInvalidIrisBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisBaseURL = "://bad"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_BASE_URL must be a valid URL with a host",
	)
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

func TestValidateIrisTransportAcceptsOnlySDKVocabulary(t *testing.T) {
	t.Parallel()

	for _, transport := range []string{"h3", "http1", " H3 "} {
		if problems := validateIrisTransport(transport); len(problems) != 0 {
			t.Fatalf("validateIrisTransport(%q) problems = %#v, want none", transport, problems)
		}
	}

	// 정본 어휘(h3·http1)가 아닌 별칭은 SDK 생성에서 거절되므로 기동 검증에서 먼저 거절해야 한다.
	for _, transport := range []string{"", testUnsupportedIrisTransport, "quic", "http3", "http/3", "http", "http/1.1"} {
		if problems := validateIrisTransport(transport); len(problems) != 1 {
			t.Fatalf("validateIrisTransport(%q) problems = %#v, want one", transport, problems)
		}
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

func TestValidateBotRejectsUnsupportedIrisTransportWithoutBaseURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisTransport = testUnsupportedIrisTransport
	cfg.IrisBaseURL = ""

	assertErrorContainsAll(t, cfg.ValidateBot(), "unsupported IRIS_TRANSPORT: ftp")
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

func TestValidateBotRequiresOnlySelectedDirectAPIKeys(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name        string
		provider    ChatProvider
		draw        bool
		openAIKey   string
		deepSeekKey string
		wantKey     string
	}{
		{name: "native without draw", provider: ChatProviderVertex},
		{name: "native draw requires OpenAI", provider: ChatProviderVertex, draw: true, wantKey: testOpenAIKeySetting},
		{name: "native draw with OpenAI", provider: ChatProviderVertex, draw: true, openAIKey: "openai-test"},
		{name: "OpenAI chat requires its key", provider: ChatProviderOpenAI, wantKey: testOpenAIKeySetting},
		{name: "DeepSeek chat requires its key", provider: ChatProviderDeepSeek, wantKey: "DEEPSEEK_API_KEY"},
		{name: "DeepSeek without draw", provider: ChatProviderDeepSeek, deepSeekKey: "deepseek-test"},
		{name: "DeepSeek draw needs separate OpenAI key", provider: ChatProviderDeepSeek, draw: true, deepSeekKey: "deepseek-test", wantKey: testOpenAIKeySetting},
		{name: "DeepSeek draw with both keys", provider: ChatProviderDeepSeek, draw: true, deepSeekKey: "deepseek-test", openAIKey: "openai-test"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			cfg := newValidSplitBotConfig()

			cfg.ChatProvider = test.provider
			cfg.VertexProject = "test-project"
			cfg.VertexLocation = "global"
			cfg.DrawEnabled = test.draw
			cfg.OpenAIAPIKey = test.openAIKey
			cfg.DeepSeekAPIKey = test.deepSeekKey
			cfg.WebSearchMode = WebSearchModeDisabled

			err := cfg.ValidateBot()

			if test.wantKey != "" {
				assertErrorContainsAll(t, err, test.wantKey)

				return
			}

			if err != nil {
				t.Fatalf("valid direct provider selection rejected: %v", err)
			}
		})
	}
}

func TestValidateRejectsZeroReadyTimeout(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.ReadyTimeout = 0

	assertErrorContainsAll(t, cfg.ValidateBot(), "READY_TIMEOUT must be > 0")
}

func TestValidateRejectsZeroReadyCacheTTL(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	// TTL이 0이면 ready 캐시와 warmer가 만들어지지 않아 /ready가 계속 503이다.
	cfg.ReadyCacheTTL = 0

	assertErrorContainsAll(t, cfg.ValidateBot(), "READY_CACHE_TTL must be > 0")
}
