package config

import (
	"context"
	"fmt"
	"log/slog"
	"net/url"
	"os"
	"strings"
	"time"

	"github.com/park285/shared-go/pkg/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const (
	defaultModelKimi            = "kimi-k2.6"
	defaultChatModel            = FixedChatModel
	irisWorkerProfileModeEnv    = "IRIS_WORKER_PROFILE_MODE"
	irisWorkerProfileModeAuto   = "auto"
	irisWorkerProfileModeStrict = "strict"
	irisWorkerProfileModeLegacy = "legacy"
	irisH3CAFileEnv             = "IRIS_H3_CA_FILE"
	legacyIrisH3CACertFileEnv   = "IRIS_H3_CA_CERT_FILE"
	irisHTTPTimeoutSecondsEnv   = "IRIS_HTTP_TIMEOUT_SECONDS"
	legacyIrisClientTimeoutEnv  = "IRIS_CLIENT_TIMEOUT"
	irisHTTPDialTimeoutEnv      = "IRIS_HTTP_DIAL_TIMEOUT_SECONDS"
	legacyIrisDialTimeoutEnv    = "IRIS_DIAL_TIMEOUT"
	irisHTTPRespHeaderEnv       = "IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS"
	legacyIrisRespHeaderEnv     = "IRIS_RESPONSE_HEADER_TIMEOUT"
)

type botRuntimeEnvConfigOptions struct {
	SkipWebhookWorkerProfile bool
}

func applyBotRuntimeEnvConfig(ctx context.Context, cfg *Config) error {
	if err := applyBotRuntimeEnvConfigWithOptions(ctx, cfg, botRuntimeEnvConfigOptions{}); err != nil {
		return fmt.Errorf("apply bot runtime env config with options: %w", err)
	}

	return nil
}

func applyBotRuntimeEnvConfigWithOptions(ctx context.Context, cfg *Config, options botRuntimeEnvConfigOptions) error {
	applyBotHTTPTransportEnvConfig(cfg)

	if err := applyBotIrisEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot iris env config: %w", err)
	}

	applyBotImageEnvConfig(cfg)
	applyBotAIUsageEnvConfig(cfg)
	applyBotWebSearchEnvConfig(cfg)

	if err := applyBotDrawWorkerProfileEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply ChatBotGo job worker profile env config: %w", err)
	}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot cliproxy env config: %w", err)
	}

	applyBotSessionAndMessageEnvConfig(cfg)

	if err := applyBotMentionInboxEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot mention inbox env config: %w", err)
	}

	applyBotClientTimeoutEnvConfig(cfg)

	if !options.SkipWebhookWorkerProfile {
		if err := applyBotWebhookEnvConfig(ctx, cfg); err != nil {
			return fmt.Errorf("apply bot webhook env config: %w", err)
		}
	}

	return nil
}

func applyBotWebSearchEnvConfig(cfg *Config) {
	cfg.WebSearchMode = strings.ToLower(strings.TrimSpace(envutil.String("WEB_SEARCH_MODE", WebSearchModeNative)))
}

func applyBotAIUsageEnvConfig(cfg *Config) {
	cfg.AIUsageRetentionDays = envutil.Int("AI_USAGE_RETENTION_DAYS", 30)
	cfg.QuestionStatusLookupTimeout = envutil.Duration("QUESTION_STATUS_LOOKUP_TIMEOUT", 2*time.Second)
	cfg.AIUsageWriteTimeout = envutil.Duration("AI_USAGE_WRITE_TIMEOUT", 2*time.Second)
	cfg.AIUsagePruneTimeout = envutil.Duration("AI_USAGE_PRUNE_TIMEOUT", 5*time.Second)
	cfg.aiUsageConfigLoaded = true
}

func applyBotHTTPTransportEnvConfig(cfg *Config) {
	cfg.HTTPTransports = envutil.ListWithFallback("CHATBOTGO_HTTP_TRANSPORTS", "h3")
	cfg.H3Addr = envutil.String("CHATBOTGO_H3_ADDR", ":31001")
	cfg.H3CertFile = envutil.String("CHATBOTGO_H3_CERT_FILE", "")
	cfg.H3KeyFile = envutil.String("CHATBOTGO_H3_KEY_FILE", "")
	cfg.H3ClientCAFile = envutil.String("CHATBOTGO_H3_CLIENT_CA_FILE", "")
	cfg.H3RequireClientCert = envutil.Bool("CHATBOTGO_H3_REQUIRE_CLIENT_CERT", false)
	cfg.H3RequireWebhook = envutil.Bool("CHATBOTGO_H3_REQUIRE_WEBHOOK", false)
	cfg.H3QlogDir = envutil.String("CHATBOTGO_H3_QLOG_DIR", "")
}

func applyBotIrisEnvConfig(cfg *Config) error {
	cfg.IrisBaseURL = envutil.String("IRIS_BASE_URL", "")
	cfg.IrisTransport = envutil.String("IRIS_TRANSPORT", "h3")
	cfg.IrisH3CACertFile = stringEnvWithLegacy(irisH3CAFileEnv, legacyIrisH3CACertFileEnv, "")
	cfg.IrisH3ServerName = envutil.String("IRIS_H3_SERVER_NAME", "")
	cfg.IrisMaxIdleConns = envutil.Int("IRIS_MAX_IDLE_CONNS", 10)
	cfg.IrisMaxIdleConnsPerHost = envutil.Int("IRIS_MAX_IDLE_CONNS_PER_HOST", 10)

	webhookToken, err := envutil.StringOrSecretFile("IRIS_WEBHOOK_TOKEN", "")
	if err != nil {
		return fmt.Errorf("load IRIS_WEBHOOK_TOKEN: %w", err)
	}

	cfg.IrisWebhookToken = webhookToken
	cfg.IrisWebhookRequireHMAC = envutil.Bool("IRIS_WEBHOOK_REQUIRE_HMAC", true)

	botToken, err := envutil.StringOrSecretFile("IRIS_BOT_TOKEN", "")
	if err != nil {
		return fmt.Errorf("load IRIS_BOT_TOKEN: %w", err)
	}

	cfg.IrisBotToken = botToken

	return nil
}

func applyBotImageEnvConfig(cfg *Config) {
	cfg.RetiredImageRoutingSet = retiredImageRoutingConfigured()
	cfg.ImageGenerationEnabled = envutil.Bool("IMAGE_GENERATION_ENABLED", true)
	cfg.ImageGenerationModel = envutil.String("IMAGE_GENERATION_MODEL", DefaultImageGenerationModel)
	cfg.ImageEditModel = envutil.String("IMAGE_EDIT_MODEL", DefaultImageEditModel)
	cfg.ImageGenerationSize = envutil.String("IMAGE_GENERATION_SIZE", DefaultImageGenerationSize)
	cfg.ImageGenerationQuality = strings.ToLower(strings.TrimSpace(envutil.String("IMAGE_GENERATION_QUALITY", DefaultImageGenerationQuality)))
	cfg.ImageGenerationModeration = envutil.String("IMAGE_GENERATION_MODERATION", DefaultImageGenerationModeration)
	cfg.ImageGenerationGrounding = strings.ToLower(strings.TrimSpace(envutil.String("IMAGE_GENERATION_GROUNDING", DefaultImageGenerationGrounding)))
	cfg.ImageGroundingTimeout = envutil.Duration("IMAGE_GENERATION_GROUNDING_TIMEOUT", DefaultImageGroundingTimeout)
	cfg.ImageGroundingHeaderTimeout = envutil.Duration("IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT", DefaultImageGroundingHeaderTimeout)
	cfg.ImageQuotaDaily = envutil.Int("IMAGE_QUOTA_DAILY", 0)
	cfg.ImageQuotaFailOpen = envutil.Bool("IMAGE_QUOTA_FAIL_OPEN", false)
	cfg.ImageQuotaDisabled = envutil.Bool("IMAGE_QUOTA_DISABLED", false)
	cfg.ImageQuotaExemptRoomIDs = envutil.List("IMAGE_QUOTA_EXEMPT_ROOM_IDS")
	cfg.ImageQuotaExemptUserIDs = envutil.List("IMAGE_QUOTA_EXEMPT_USER_IDS")
	cfg.DrawWorkers = envutil.Int("DRAW_WORKERS", defaultDrawWorkers)
	cfg.DrawQueueSize = envutil.Int("DRAW_QUEUE_SIZE", defaultDrawQueueSize)
}

func retiredImageRoutingConfigured() bool {
	for _, key := range retiredImageRoutingEnvKeys() {
		if strings.TrimSpace(os.Getenv(key)) != "" {
			return true
		}
	}

	return false
}

func retiredImageRoutingEnvKeys() []string {
	return []string{
		"IMAGE_GENERATION_BACKEND",
		"IMA2_SERVER_URL",
		"IMA2_CLI_PATH",
		"IMA2_IMAGE_SIZE",
		"IMAGE_BACKENDS",
		"GCP_IMAGE_LOCATION",
		"GEMINI_IMAGE_GEN_MODEL",
		"GEMINI_IMAGE_API_KEY",
		"GEMINI_IMAGE_APIKEY",
		"GEMINI_IMAGE_FALLBACK_MODEL",
	}
}

func applyBotCLIProxyEnvConfig(cfg *Config) error {
	cfg.CLIProxyBaseURL = envutil.String("CLIPROXY_BASE_URL", "")

	cliProxyAPIKey, err := envutil.StringOrSecretFile("CLIPROXY_API_KEY", "")
	if err != nil {
		return fmt.Errorf("load CLIPROXY_API_KEY: %w", err)
	}

	cfg.CLIProxyAPIKey = cliProxyAPIKey

	cfg.CLIProxyModel = envutil.String("CHAT_MODEL", defaultChatModel)
	cfg.CLIProxyProvider = envutil.String("CLIPROXY_PROVIDER", "")
	cfg.FallbackChatModel = strings.TrimSpace(envutil.String("FALLBACK_CHAT_MODEL", ""))
	cfg.FallbackChatProvider = strings.TrimSpace(envutil.String("FALLBACK_CHAT_PROVIDER", "google_chat_completions"))
	cfg.CLIProxyReasoningEffort = envutil.String("CLIPROXY_REASONING_EFFORT", "")
	cfg.CLIProxyTemperature = 1.0
	cfg.CLIProxyMaxIdleConns = envutil.Int("CLIPROXY_MAX_IDLE_CONNS", 20)
	cfg.CLIProxyMaxIdleConnsPerHost = envutil.Int("CLIPROXY_MAX_IDLE_CONNS_PER_HOST", 20)
	cfg.CLIProxyBreakerEnabled = envutil.Bool("CLIPROXY_BREAKER_ENABLED", true)
	cfg.CLIProxyBreakerInterval = envutil.Duration("CLIPROXY_BREAKER_INTERVAL", time.Minute)
	cfg.CLIProxyBreakerOpenTimeout = envutil.Duration("CLIPROXY_BREAKER_OPEN_TIMEOUT", 30*time.Second)
	cfg.CLIProxyBreakerFailureCount = safeUint32FromEnv("CLIPROXY_BREAKER_FAILURE_COUNT", 5)
	cfg.CLIProxyBreakerHalfOpenMax = safeUint32FromEnv("CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS", 1)

	return nil
}

func applyBotSessionAndMessageEnvConfig(cfg *Config) {
	cfg.Session.TTL = envutil.Duration("SESSION_TTL", 24*time.Hour)
	cfg.Session.MaxTurns = envutil.Int("SESSION_MAX_TURNS", 30)
	cfg.Session.MaxCount = envutil.Int("SESSION_MAX_COUNT", 50)
	cfg.Session.MaxPinned = envutil.Int("SESSION_MAX_PINNED", 10)
	cfg.Session.MaxListSize = envutil.Int("SESSION_MAX_LIST_SIZE", 20)
	cfg.Session.IndexPruneInterval = envutil.Duration("SESSION_INDEX_PRUNE_INTERVAL", time.Hour)
	cfg.Session.RetiredAllowedModelsConfigured = strings.TrimSpace(os.Getenv("SESSION_ALLOWED_MODELS")) != "" || strings.TrimSpace(os.Getenv("SESSION_ALLOWED_MODELS_FILE")) != ""
	cfg.Session.TemperatureMin = 1.0
	cfg.Session.TemperatureMax = 1.0

	cfg.MessagesPath = envutil.String("MESSAGES_PATH", "configs/messages.ko.yml")
	cfg.HangangCommentsPath = envutil.String("HANGANG_COMMENTS_PATH", "configs/hangang_comments.ko.yml")
	cfg.HangangAPIURL = envutil.String("HANGANG_API_URL", "https://api.hangang.life/")
	cfg.HangangFallbackURL = envutil.String("HANGANG_FALLBACK_URL", "https://api.ivl.is/hangangtemp")
	cfg.HangangAPITimeout = envutil.Duration("HANGANG_API_TIMEOUT", 5*time.Second)
}

func applyKimiCLIProxyFallback(cfg *Config) error {
	kimiAPIKey, err := envutil.FirstStringOrSecretFile([]string{"KIMI_API_KEY", "MOONSHOT_API_KEY"}, "")
	if err != nil {
		return fmt.Errorf("load Kimi API key: %w", err)
	}

	if strings.TrimSpace(kimiAPIKey) == "" {
		return nil
	}

	if strings.TrimSpace(cfg.CLIProxyBaseURL) == "" && strings.TrimSpace(cfg.CLIProxyAPIKey) == "" {
		cfg.CLIProxyBaseURL = envutil.String("KIMI_BASE_URL", envutil.String("MOONSHOT_BASE_URL", "https://api.moonshot.ai"))
	}

	if !isMoonshotBaseURL(cfg.CLIProxyBaseURL) {
		return nil
	}

	if strings.TrimSpace(cfg.CLIProxyAPIKey) == "" {
		cfg.CLIProxyAPIKey = kimiAPIKey
	}

	if strings.TrimSpace(os.Getenv("CLIPROXY_PROVIDER")) == "" {
		cfg.CLIProxyProvider = "moonshot_chat_completions"
	}

	if strings.TrimSpace(os.Getenv("CHAT_MODEL")) == "" {
		cfg.CLIProxyModel = defaultModelKimi
	}

	return nil
}

const moonshotAPIHost = "api.moonshot.ai"

func isMoonshotBaseURL(raw string) bool {
	return isMoonshotHost(baseURLHost(raw))
}

func isMoonshotHost(host string) bool {
	host = strings.ToLower(strings.TrimSpace(host))
	if host == "" {
		return false
	}

	return host == moonshotAPIHost || strings.HasSuffix(host, "."+moonshotAPIHost)
}

func baseURLHost(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	parsed, err := url.Parse(trimmed)
	if err != nil || parsed.Host == "" {
		return ""
	}

	return parsed.Hostname()
}

func redactBaseURL(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	parsed, err := url.Parse(trimmed)
	if err != nil || parsed.Host == "" {
		return "[redacted-url]"
	}

	sanitized := url.URL{Scheme: parsed.Scheme, Host: parsed.Host, Path: parsed.Path}

	return sanitized.String()
}

func safeUint32FromEnv(key string, fallback int) uint32 {
	value := envutil.Int(key, fallback)
	if value < 0 {
		return 0
	}

	if value > int(^uint32(0)) {
		return ^uint32(0)
	}

	return uint32(value)
}

const defaultCLIProxyStreamTimeout = 3 * time.Minute

func applyBotClientTimeoutEnvConfig(cfg *Config) {
	cfg.IrisClientTimeout = durationSecondsEnvWithLegacy(irisHTTPTimeoutSecondsEnv, legacyIrisClientTimeoutEnv, 10*time.Second)
	cfg.IrisDialTimeout = durationSecondsEnvWithLegacy(irisHTTPDialTimeoutEnv, legacyIrisDialTimeoutEnv, 3*time.Second)
	cfg.IrisResponseHeaderTimeout = durationSecondsEnvWithLegacy(irisHTTPRespHeaderEnv, legacyIrisRespHeaderEnv, 10*time.Second)
	cfg.IrisIdleConnTimeout = envutil.Duration("IRIS_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.CLIProxyTimeout = envutil.Duration("CLIPROXY_TIMEOUT", DefaultCLIProxyTimeout)
	cfg.ImageVisionTimeout = envutil.Duration("IMAGE_VISION_TIMEOUT", 90*time.Second)
	cfg.ImageVisionMinBudget = envutil.Duration("IMAGE_VISION_MIN_BUDGET", 30*time.Second)
	cfg.LawKeywordExtractionTimeout = envutil.Duration("LAW_KEYWORD_EXTRACTION_TIMEOUT", cfg.CLIProxyTimeout)
	cfg.CLIProxyDialTimeout = envutil.Duration("CLIPROXY_DIAL_TIMEOUT", 3*time.Second)
	cfg.CLIProxyResponseHeaderTimeout = envutil.Duration(
		"CLIPROXY_RESPONSE_HEADER_TIMEOUT",
		cliproxy.DefaultResponseHeaderTimeout,
	)
	cfg.CLIProxyIdleConnTimeout = envutil.Duration("CLIPROXY_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.CLIProxyStreamTimeout = envutil.Duration("CLIPROXY_STREAM_TIMEOUT", defaultCLIProxyStreamTimeout)
	cfg.StreamNotifyFirstDelay = envutil.Duration("STREAM_NOTIFY_FIRST_DELAY", 10*time.Second)
	cfg.StreamNotifySecondDelay = envutil.Duration("STREAM_NOTIFY_SECOND_DELAY", 40*time.Second)
}

func durationSecondsEnvWithLegacy(newKey, oldKey string, fallback time.Duration) time.Duration {
	if strings.TrimSpace(os.Getenv(newKey)) != "" {
		if seconds := envutil.Int(newKey, int(fallback/time.Second)); seconds > 0 {
			return time.Duration(seconds) * time.Second
		}

		return fallback
	}

	if strings.TrimSpace(os.Getenv(oldKey)) != "" {
		warnDeprecatedEnv(newKey, oldKey)

		if legacy := envutil.Duration(oldKey, fallback); legacy > 0 {
			return legacy
		}

		return fallback
	}

	return fallback
}

func stringEnvWithLegacy(newKey, oldKey, fallback string) string {
	if strings.TrimSpace(os.Getenv(newKey)) != "" {
		return envutil.String(newKey, fallback)
	}

	if strings.TrimSpace(os.Getenv(oldKey)) != "" {
		warnDeprecatedEnv(newKey, oldKey)

		return envutil.String(oldKey, fallback)
	}

	return fallback
}

func warnDeprecatedEnv(newKey, oldKey string) {
	slog.Warn("deprecated environment variable used",
		slog.String("old_var", oldKey),
		slog.String("new_var", newKey),
	)
}
