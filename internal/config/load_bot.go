package config

import (
	"context"
	"errors"
	"fmt"
	"math"
	"os"
	"strconv"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const (
	defaultChatModel          = DefaultChatModel
	irisH3CAFileEnv           = "IRIS_H3_CA_FILE"
	irisHTTPTimeoutSecondsEnv = "IRIS_HTTP_TIMEOUT_SECONDS"
	irisHTTPDialTimeoutEnv    = "IRIS_HTTP_DIAL_TIMEOUT_SECONDS"
	irisHTTPRespHeaderEnv     = "IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS"
)

func applyBotRuntimeEnvConfig(_ context.Context, cfg *Config) error {
	if err := applyBotHTTPTransportEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot http transport env config: %w", err)
	}

	if err := applyBotIrisEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot iris env config: %w", err)
	}

	if err := applyBotImageEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot image env config: %w", err)
	}

	applyBotAIUsageEnvConfig(cfg)
	applyBotChatProviderEnvConfig(cfg)

	if err := applyBotWebSearchEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot web search env config: %w", err)
	}

	if err := applyBotTossInvestEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot Toss Invest env config: %w", err)
	}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot cliproxy env config: %w", err)
	}

	applyBotSessionAndMessageEnvConfig(cfg)

	if err := applyBotMentionInboxEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot mention inbox env config: %w", err)
	}

	if err := applyBotClientTimeoutEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot client timeout env config: %w", err)
	}

	profile, err := loadBotWorkerProfile()
	if err != nil {
		return fmt.Errorf("apply stack worker profile: %w", err)
	}

	applyBotWorkerProfile(cfg, profile)

	return nil
}

func applyBotChatProviderEnvConfig(cfg *Config) {
	cfg.ChatProvider = strings.ToLower(strings.TrimSpace(envutil.String("CHAT_PROVIDER", ChatProviderCLIProxy)))
	cfg.VertexProject = strings.TrimSpace(envutil.String("GOOGLE_CLOUD_PROJECT", ""))
	cfg.VertexLocation = strings.ToLower(strings.TrimSpace(envutil.String("GOOGLE_CLOUD_LOCATION", "")))
}

func applyBotWebSearchEnvConfig(cfg *Config) error {
	cfg.WebSearchMode = strings.ToLower(strings.TrimSpace(envutil.String("WEB_SEARCH_MODE", WebSearchModeNative)))
	cfg.WebSearchAnthropicBaseURL = strings.TrimSpace(envutil.String("WEB_SEARCH_ANTHROPIC_BASE_URL", ""))

	apiKey, err := envutil.StringOrSecretFile("WEB_SEARCH_ANTHROPIC_API_KEY", "")
	if err != nil {
		return fmt.Errorf("load WEB_SEARCH_ANTHROPIC_API_KEY: %w", err)
	}

	cfg.WebSearchAnthropicAPIKey = apiKey
	cfg.WebSearchAnthropicModel = strings.TrimSpace(envutil.String("WEB_SEARCH_ANTHROPIC_MODEL", ""))
	cfg.WebSearchAnthropicMaxUses = envutil.Int("WEB_SEARCH_ANTHROPIC_MAX_USES", 3)
	cfg.WebSearchGroundingTimeout = envutil.Duration("WEB_SEARCH_GROUNDING_TIMEOUT", 30*time.Second)

	return nil
}

func applyBotTossInvestEnvConfig(cfg *Config) error {
	cfg.TossInvestEnabled = envutil.Bool("TOSSINVEST_ENABLED", false)

	clientID, err := envutil.StringOrSecretFile("TOSSINVEST_CLIENT_ID", "")
	if err != nil {
		return fmt.Errorf("load TOSSINVEST_CLIENT_ID: %w", err)
	}

	clientSecret, err := envutil.StringOrSecretFile("TOSSINVEST_CLIENT_SECRET", "")
	if err != nil {
		return fmt.Errorf("load TOSSINVEST_CLIENT_SECRET: %w", err)
	}

	cfg.TossInvestClientID = clientID
	cfg.TossInvestClientSecret = clientSecret

	return nil
}

func applyBotAIUsageEnvConfig(cfg *Config) {
	cfg.AIUsageRetentionDays = envutil.Int("AI_USAGE_RETENTION_DAYS", 30)
	cfg.QuestionStatusLookupTimeout = envutil.Duration("QUESTION_STATUS_LOOKUP_TIMEOUT", 2*time.Second)
	cfg.AIUsageWriteTimeout = envutil.Duration("AI_USAGE_WRITE_TIMEOUT", 2*time.Second)
	cfg.AIUsagePruneTimeout = envutil.Duration("AI_USAGE_PRUNE_TIMEOUT", 5*time.Second)
	cfg.aiUsageConfigLoaded = true
}

func applyBotHTTPTransportEnvConfig(cfg *Config) error {
	httpTransports, err := listOrSecretFile("CHATBOTGO_HTTP_TRANSPORTS", "h3")
	if err != nil {
		return fmt.Errorf("load CHATBOTGO_HTTP_TRANSPORTS: %w", err)
	}

	cfg.HTTPTransports = httpTransports
	cfg.H3Addr = envutil.String("CHATBOTGO_H3_ADDR", ":31001")
	cfg.H3CertFile = envutil.String("CHATBOTGO_H3_CERT_FILE", "")
	cfg.H3KeyFile = envutil.String("CHATBOTGO_H3_KEY_FILE", "")
	cfg.H3ClientCAFile = envutil.String("CHATBOTGO_H3_CLIENT_CA_FILE", "")
	cfg.H3RequireClientCert = envutil.Bool("CHATBOTGO_H3_REQUIRE_CLIENT_CERT", false)
	cfg.H3RequireWebhook = envutil.Bool("CHATBOTGO_H3_REQUIRE_WEBHOOK", false)
	cfg.H3QlogDir = envutil.String("CHATBOTGO_H3_QLOG_DIR", "")

	return nil
}

func applyBotIrisEnvConfig(cfg *Config) error {
	cfg.IrisBaseURL = envutil.String("IRIS_BASE_URL", "")
	cfg.IrisTransport = envutil.String("IRIS_TRANSPORT", "h3")
	cfg.IrisH3CACertFile = envutil.String(irisH3CAFileEnv, "")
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

func applyBotImageEnvConfig(cfg *Config) error {
	if _, present := os.LookupEnv("IMAGE_QUOTA_FAIL_OPEN"); present {
		return errors.New("IMAGE_QUOTA_FAIL_OPEN is not supported")
	}

	exemptRoomIDs, err := listOrSecretFile("IMAGE_QUOTA_EXEMPT_ROOM_IDS", "")
	if err != nil {
		return fmt.Errorf("load IMAGE_QUOTA_EXEMPT_ROOM_IDS: %w", err)
	}

	exemptUserIDs, err := listOrSecretFile("IMAGE_QUOTA_EXEMPT_USER_IDS", "")
	if err != nil {
		return fmt.Errorf("load IMAGE_QUOTA_EXEMPT_USER_IDS: %w", err)
	}

	cfg.ImageQuotaExemptRoomIDs = exemptRoomIDs
	cfg.ImageQuotaExemptUserIDs = exemptUserIDs
	cfg.ImageGenerationEnabled = envutil.Bool("IMAGE_GENERATION_ENABLED", true)
	cfg.ImageGenerationBackend = strings.ToLower(strings.TrimSpace(envutil.String("IMAGE_GENERATION_BACKEND", DefaultImageGenerationBackend)))
	cfg.ImageGenerationModel = envutil.String("IMAGE_GENERATION_MODEL", DefaultImageGenerationModel)
	cfg.ImageAPIGroundingModel = envutil.String("IMAGE_API_GROUNDING_MODEL", DefaultImageAPIGroundingModel)
	cfg.ImageAPIModel = envutil.String("IMAGE_API_MODEL", DefaultImageAPIModel)
	cfg.ImageVisionModel = strings.TrimSpace(envutil.String("IMAGE_VISION_MODEL", ""))
	cfg.ImageEditModel = envutil.String("IMAGE_EDIT_MODEL", DefaultImageEditModel)
	cfg.ImageGenerationSize = envutil.String("IMAGE_GENERATION_SIZE", DefaultImageGenerationSize)
	cfg.ImageGenerationQuality = strings.ToLower(strings.TrimSpace(envutil.String("IMAGE_GENERATION_QUALITY", DefaultImageGenerationQuality)))
	cfg.ImageGenerationModeration = envutil.String("IMAGE_GENERATION_MODERATION", DefaultImageGenerationModeration)
	cfg.ImageGenerationGrounding = strings.ToLower(strings.TrimSpace(envutil.String("IMAGE_GENERATION_GROUNDING", DefaultImageGenerationGrounding)))
	cfg.ImageGroundingTimeout = envutil.Duration("IMAGE_GENERATION_GROUNDING_TIMEOUT", DefaultImageGroundingTimeout)
	cfg.ImageGroundingHeaderTimeout = envutil.Duration("IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT", DefaultImageGroundingHeaderTimeout)
	cfg.ImageQuotaDaily = envutil.Int("IMAGE_QUOTA_DAILY", 0)
	cfg.ImageQuotaDisabled = envutil.Bool("IMAGE_QUOTA_DISABLED", false)

	return nil
}

func applyBotCLIProxyEnvConfig(cfg *Config) error {
	cfg.CLIProxyBaseURL = envutil.String("CLIPROXY_BASE_URL", "")

	cliProxyAPIKey, err := envutil.StringOrSecretFile("CLIPROXY_API_KEY", "")
	if err != nil {
		return fmt.Errorf("load CLIPROXY_API_KEY: %w", err)
	}

	cfg.CLIProxyAPIKey = cliProxyAPIKey

	defaultModel := defaultChatModel

	if cfg.ChatProvider == ChatProviderVertex {
		defaultModel = DefaultVertexChatModel
	}

	cfg.CLIProxyModel = envutil.String("CHAT_MODEL", defaultModel)
	cfg.CLIProxyProvider = envutil.String("CLIPROXY_PROVIDER", "")
	cfg.FallbackChatModel = strings.TrimSpace(envutil.String("FALLBACK_CHAT_MODEL", ""))
	cfg.FallbackChatProvider = strings.TrimSpace(envutil.String("FALLBACK_CHAT_PROVIDER", ""))
	cfg.CLIProxyReasoningEffort = envutil.String("CLIPROXY_REASONING_EFFORT", "")
	cfg.CLIProxyTemperature = 1.0
	cfg.CLIProxyMaxIdleConns = envutil.Int("CLIPROXY_MAX_IDLE_CONNS", 20)
	cfg.CLIProxyMaxIdleConnsPerHost = envutil.Int("CLIPROXY_MAX_IDLE_CONNS_PER_HOST", 20)
	cfg.CLIProxyBreakerEnabled = envutil.Bool("CLIPROXY_BREAKER_ENABLED", true)
	cfg.CLIProxyBreakerInterval = envutil.Duration("CLIPROXY_BREAKER_INTERVAL", time.Minute)
	cfg.CLIProxyBreakerOpenTimeout = envutil.Duration("CLIPROXY_BREAKER_OPEN_TIMEOUT", 30*time.Second)
	cfg.CLIProxyBreakerFailureCount = safeUint32FromEnv("CLIPROXY_BREAKER_FAILURE_COUNT", 5)
	cfg.CLIProxyBreakerHalfOpenMax = safeUint32FromEnv("CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS", 1)

	windows, err := parseModelContextWindows(os.Getenv("CLIPROXY_MODEL_CONTEXT_WINDOWS"))
	if err != nil {
		return fmt.Errorf("load CLIPROXY_MODEL_CONTEXT_WINDOWS: %w", err)
	}

	cfg.CLIProxyModelContextWindows = windows

	fallback, err := parseModelContextWindowFallback(os.Getenv("CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK"))
	if err != nil {
		return fmt.Errorf("load CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK: %w", err)
	}

	cfg.CLIProxyModelContextWindowFallback = fallback

	return nil
}

func parseModelContextWindows(raw string) (map[string]int, error) {
	windows := make(map[string]int)

	for entry := range strings.SplitSeq(strings.TrimSpace(raw), ",") {
		trimmed := strings.TrimSpace(entry)
		if trimmed == "" {
			continue
		}

		key, value, ok := strings.Cut(trimmed, "=")
		if !ok {
			return nil, fmt.Errorf("entry %q: expected model=window", trimmed)
		}

		model := strings.ToLower(strings.TrimSpace(key))
		if model == "" {
			return nil, fmt.Errorf("entry %q: empty model key", trimmed)
		}

		window, err := strconv.Atoi(strings.TrimSpace(value))
		if err != nil {
			return nil, fmt.Errorf("entry %q: %w", trimmed, err)
		}

		if window <= 0 {
			return nil, fmt.Errorf("entry %q: window must be positive", trimmed)
		}

		windows[model] = window
	}

	return windows, nil
}

func parseModelContextWindowFallback(raw string) (int, error) {
	raw = strings.TrimSpace(raw)
	if raw == "" {
		return 0, nil
	}

	window, err := strconv.Atoi(raw)
	if err != nil {
		return 0, fmt.Errorf("invalid window %q: %w", raw, err)
	}

	if window <= 0 {
		return 0, fmt.Errorf("invalid window %q: must be positive", raw)
	}

	return window, nil
}

func applyBotSessionAndMessageEnvConfig(cfg *Config) {
	cfg.Session.TTL = envutil.Duration("SESSION_TTL", 24*time.Hour)
	cfg.Session.MaxTurns = envutil.Int("SESSION_MAX_TURNS", 30)
	cfg.Session.MaxCount = envutil.Int("SESSION_MAX_COUNT", 50)
	cfg.Session.MaxPinned = envutil.Int("SESSION_MAX_PINNED", 10)
	cfg.Session.MaxListSize = envutil.Int("SESSION_MAX_LIST_SIZE", 20)
	cfg.Session.IndexPruneInterval = envutil.Duration("SESSION_INDEX_PRUNE_INTERVAL", time.Hour)

	cfg.MessagesPath = envutil.String("MESSAGES_PATH", "configs/messages.ko.yml")
	cfg.HangangCommentsPath = envutil.String("HANGANG_COMMENTS_PATH", "configs/hangang_comments.ko.yml")
	cfg.HangangAPIURL = envutil.String("HANGANG_API_URL", "https://api.hangang.life/")
	cfg.HangangFallbackURL = strings.TrimSpace(envutil.String("HANGANG_FALLBACK_URL", ""))
	cfg.HangangAPITimeout = envutil.Duration("HANGANG_API_TIMEOUT", 5*time.Second)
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

func applyBotClientTimeoutEnvConfig(cfg *Config) error {
	irisClientTimeout, err := durationSecondsEnv(irisHTTPTimeoutSecondsEnv, 10*time.Second)
	if err != nil {
		return fmt.Errorf("load %s: %w", irisHTTPTimeoutSecondsEnv, err)
	}

	irisDialTimeout, err := durationSecondsEnv(irisHTTPDialTimeoutEnv, 3*time.Second)
	if err != nil {
		return fmt.Errorf("load %s: %w", irisHTTPDialTimeoutEnv, err)
	}

	irisResponseHeaderTimeout, err := durationSecondsEnv(irisHTTPRespHeaderEnv, 10*time.Second)
	if err != nil {
		return fmt.Errorf("load %s: %w", irisHTTPRespHeaderEnv, err)
	}

	cliProxyTimeout, err := envutil.DurationE("CLIPROXY_TIMEOUT", DefaultCLIProxyTimeout)
	if err != nil {
		return fmt.Errorf("load CLIPROXY_TIMEOUT: %w", err)
	}

	if cliProxyTimeout <= 0 {
		return errors.New("load CLIPROXY_TIMEOUT: CLIPROXY_TIMEOUT must be > 0")
	}

	cfg.IrisClientTimeout = irisClientTimeout
	cfg.IrisDialTimeout = irisDialTimeout
	cfg.IrisResponseHeaderTimeout = irisResponseHeaderTimeout
	cfg.IrisIdleConnTimeout = envutil.Duration("IRIS_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.CLIProxyTimeout = cliProxyTimeout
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

	return nil
}

const maxDurationSeconds = math.MaxInt64 / int64(time.Second)

func durationSecondsEnv(key string, fallback time.Duration) (time.Duration, error) {
	if strings.TrimSpace(os.Getenv(key)) == "" {
		return fallback, nil
	}

	seconds, err := envutil.IntE(key, 0)
	if err != nil {
		return 0, fmt.Errorf("parse seconds: %w", err)
	}

	if seconds <= 0 {
		return 0, fmt.Errorf("must be > 0 seconds, got %d", seconds)
	}

	if int64(seconds) > maxDurationSeconds {
		return 0, fmt.Errorf("must be <= %d seconds, got %d", maxDurationSeconds, seconds)
	}

	return time.Duration(seconds) * time.Second, nil
}
