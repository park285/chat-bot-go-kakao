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
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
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

	if err := applyBotAIUsageEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot AI usage env config: %w", err)
	}

	if err := applyBotChatProviderEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot chat provider env config: %w", err)
	}

	if err := applyBotWebSearchEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot web search env config: %w", err)
	}

	if err := applyBotTossInvestEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot Toss Invest env config: %w", err)
	}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot cliproxy env config: %w", err)
	}

	if err := applyBotSessionAndMessageEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot session and message env config: %w", err)
	}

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

func applyBotChatProviderEnvConfig(cfg *Config) error {
	cfg.ChatProvider = strings.ToLower(strings.TrimSpace(envutil.String("CHAT_PROVIDER", ChatProviderCLIProxy)))
	cfg.VertexProject = strings.TrimSpace(envutil.String("GOOGLE_CLOUD_PROJECT", ""))
	cfg.VertexLocation = strings.ToLower(strings.TrimSpace(envutil.String("GOOGLE_CLOUD_LOCATION", "")))
	cfg.VertexThinkingLevel = strings.ToLower(strings.TrimSpace(envutil.String("VERTEX_THINKING_LEVEL", "low")))
	cfg.AnthropicEffort = strings.ToLower(strings.TrimSpace(envutil.String("ANTHROPIC_EFFORT", "")))
	cfg.AnthropicWorkspaceID = strings.TrimSpace(envutil.String("ANTHROPIC_WORKSPACE_ID", ""))

	apiKey, err := envutil.StringOrSecretFile("ANTHROPIC_API_KEY", "")
	if err != nil {
		return fmt.Errorf("load ANTHROPIC_API_KEY: %w", err)
	}

	cfg.AnthropicAPIKey = apiKey

	cfg.GeminiThinkingLevel = strings.ToLower(strings.TrimSpace(envutil.String("GEMINI_THINKING_LEVEL", "low")))

	geminiAPIKey, err := envutil.StringOrSecretFile("GEMINI_API_KEY", "")
	if err != nil {
		return fmt.Errorf("load GEMINI_API_KEY: %w", err)
	}

	cfg.GeminiAPIKey = geminiAPIKey

	return nil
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

	return errors.Join(
		loadEnvInto(envutil.IntE, "WEB_SEARCH_ANTHROPIC_MAX_USES", 3, &cfg.WebSearchAnthropicMaxUses),
		loadEnvInto(envutil.DurationE, "WEB_SEARCH_GROUNDING_TIMEOUT", 30*time.Second, &cfg.WebSearchGroundingTimeout),
	)
}

func applyBotTossInvestEnvConfig(cfg *Config) error {
	if err := loadEnvInto(envutil.BoolE, "TOSSINVEST_ENABLED", false, &cfg.TossInvestEnabled); err != nil {
		return err
	}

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

func applyBotAIUsageEnvConfig(cfg *Config) error {
	if err := errors.Join(
		loadEnvInto(envutil.IntE, "AI_USAGE_RETENTION_DAYS", 30, &cfg.AIUsageRetentionDays),
		loadEnvInto(envutil.DurationE, "QUESTION_STATUS_LOOKUP_TIMEOUT", 2*time.Second, &cfg.QuestionStatusLookupTimeout),
		loadEnvInto(envutil.DurationE, "AI_USAGE_WRITE_TIMEOUT", 2*time.Second, &cfg.AIUsageWriteTimeout),
		loadEnvInto(envutil.DurationE, "AI_USAGE_PRUNE_TIMEOUT", 5*time.Second, &cfg.AIUsagePruneTimeout),
	); err != nil {
		return err
	}

	cfg.aiUsageConfigLoaded = true

	return nil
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
	cfg.H3QlogDir = envutil.String("CHATBOTGO_H3_QLOG_DIR", "")

	return loadEnvInto(envutil.BoolE, "CHATBOTGO_H3_REQUIRE_WEBHOOK", false, &cfg.H3RequireWebhook)
}

func applyBotIrisEnvConfig(cfg *Config) error {
	cfg.IrisBaseURL = envutil.String("IRIS_BASE_URL", "")
	cfg.IrisTransport = envutil.String("IRIS_TRANSPORT", "h3")
	cfg.IrisH3CACertFile = envutil.String(irisH3CAFileEnv, "")
	cfg.IrisH3ServerName = envutil.String("IRIS_H3_SERVER_NAME", "")

	if err := errors.Join(
		loadEnvInto(envutil.IntE, "IRIS_MAX_IDLE_CONNS", 10, &cfg.IrisMaxIdleConns),
		loadEnvInto(envutil.IntE, "IRIS_MAX_IDLE_CONNS_PER_HOST", 10, &cfg.IrisMaxIdleConnsPerHost),
	); err != nil {
		return err
	}

	webhookToken, err := envutil.StringOrSecretFile("IRIS_WEBHOOK_TOKEN", "")
	if err != nil {
		return fmt.Errorf("load IRIS_WEBHOOK_TOKEN: %w", err)
	}

	cfg.IrisWebhookToken = webhookToken

	botToken, err := envutil.StringOrSecretFile("IRIS_BOT_TOKEN", "")
	if err != nil {
		return fmt.Errorf("load IRIS_BOT_TOKEN: %w", err)
	}

	cfg.IrisBotToken = botToken

	return nil
}

func applyBotImageEnvConfig(cfg *Config) error {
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
	cfg.ImageGenerationModel = envutil.String("IMAGE_GENERATION_MODEL", DefaultImageGenerationModel)
	cfg.ImageVisionModel = strings.TrimSpace(envutil.String("IMAGE_VISION_MODEL", ""))
	cfg.ImageEditModel = envutil.String("IMAGE_EDIT_MODEL", DefaultImageEditModel)
	cfg.ImageGenerationSize = envutil.String("IMAGE_GENERATION_SIZE", DefaultImageGenerationSize)
	cfg.ImageGenerationQuality = strings.ToLower(strings.TrimSpace(envutil.String("IMAGE_GENERATION_QUALITY", DefaultImageGenerationQuality)))
	cfg.ImageGenerationModeration = envutil.String("IMAGE_GENERATION_MODERATION", DefaultImageGenerationModeration)
	cfg.ImageGenerationGrounding = strings.ToLower(strings.TrimSpace(envutil.String("IMAGE_GENERATION_GROUNDING", DefaultImageGenerationGrounding)))

	return errors.Join(
		loadEnvInto(envutil.BoolE, "IMAGE_GENERATION_ENABLED", true, &cfg.ImageGenerationEnabled),
		loadEnvInto(envutil.DurationE, "IMAGE_GENERATION_GROUNDING_TIMEOUT", DefaultImageGroundingTimeout, &cfg.ImageGroundingTimeout),
		loadEnvInto(
			envutil.DurationE,
			"IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT",
			DefaultImageGroundingHeaderTimeout,
			&cfg.ImageGroundingHeaderTimeout,
		),
		loadEnvInto(envutil.IntE, "IMAGE_QUOTA_DAILY", 0, &cfg.ImageQuotaDaily),
		loadEnvInto(envutil.BoolE, "IMAGE_QUOTA_DISABLED", false, &cfg.ImageQuotaDisabled),
	)
}

func applyBotCLIProxyEnvConfig(cfg *Config) error {
	cfg.CLIProxyBaseURL = envutil.String("CLIPROXY_BASE_URL", "")

	if err := errors.Join(
		loadEnvInto(envutil.IntE, "CLIPROXY_MAX_IDLE_CONNS", 20, &cfg.CLIProxyMaxIdleConns),
		loadEnvInto(envutil.IntE, "CLIPROXY_MAX_IDLE_CONNS_PER_HOST", 20, &cfg.CLIProxyMaxIdleConnsPerHost),
		loadEnvInto(envutil.BoolE, "CLIPROXY_BREAKER_ENABLED", true, &cfg.CLIProxyBreakerEnabled),
		loadEnvInto(envutil.DurationE, "CLIPROXY_BREAKER_INTERVAL", time.Minute, &cfg.CLIProxyBreakerInterval),
		loadEnvInto(envutil.DurationE, "CLIPROXY_BREAKER_OPEN_TIMEOUT", 30*time.Second, &cfg.CLIProxyBreakerOpenTimeout),
		loadEnvInto(uint32Env, "CLIPROXY_BREAKER_FAILURE_COUNT", 5, &cfg.CLIProxyBreakerFailureCount),
		loadEnvInto(uint32Env, "CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS", 1, &cfg.CLIProxyBreakerHalfOpenMax),
	); err != nil {
		return err
	}

	cliProxyAPIKey, err := envutil.StringOrSecretFile("CLIPROXY_API_KEY", "")
	if err != nil {
		return fmt.Errorf("load CLIPROXY_API_KEY: %w", err)
	}

	cfg.CLIProxyAPIKey = cliProxyAPIKey

	defaultModel := defaultChatModel

	switch cfg.ChatProvider {
	case ChatProviderVertex:
		defaultModel = DefaultVertexChatModel
	case ChatProviderAnthropic, ChatProviderGemini:
		// Claude·Gemini API는 기본 모델을 두지 않고 CHAT_MODEL을 필수로 검증한다.
		defaultModel = ""
	}

	cfg.CLIProxyModel = envutil.String("CHAT_MODEL", defaultModel)
	cfg.CLIProxyProvider = envutil.String("CLIPROXY_PROVIDER", "")
	cfg.CLIProxyReasoningEffort = envutil.String("CLIPROXY_REASONING_EFFORT", "")
	cfg.CLIProxyTemperature = 1.0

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

		// gpt-5.6 계열 window는 memoryv2가 고정한다. override를 받아 두고 조회에서 무시하지 않고 기동을 거절한다.
		if memoryv2.IsGPT56Family(model) {
			return nil, fmt.Errorf("entry %q: gpt-5.6 context window is fixed and cannot be overridden", trimmed)
		}

		if memoryv2.IsClaudeFamily(model) {
			return nil, fmt.Errorf("entry %q: claude context window is fixed and cannot be overridden", trimmed)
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

func applyBotSessionAndMessageEnvConfig(cfg *Config) error {
	cfg.MessagesPath = envutil.String("MESSAGES_PATH", "configs/messages.ko.yml")
	cfg.HangangCommentsPath = envutil.String("HANGANG_COMMENTS_PATH", "configs/hangang_comments.ko.yml")
	cfg.HangangAPIURL = envutil.String("HANGANG_API_URL", "https://api.hangang.life/")

	return errors.Join(
		loadEnvInto(envutil.DurationE, "SESSION_TTL", 24*time.Hour, &cfg.Session.TTL),
		loadEnvInto(envutil.IntE, "SESSION_MAX_COUNT", 50, &cfg.Session.MaxCount),
		loadEnvInto(envutil.IntE, "SESSION_MAX_PINNED", 10, &cfg.Session.MaxPinned),
		loadEnvInto(envutil.IntE, "SESSION_MAX_LIST_SIZE", 20, &cfg.Session.MaxListSize),
		loadEnvInto(envutil.DurationE, "SESSION_INDEX_PRUNE_INTERVAL", time.Hour, &cfg.Session.IndexPruneInterval),
		loadEnvInto(envutil.DurationE, "HANGANG_API_TIMEOUT", 5*time.Second, &cfg.HangangAPITimeout),
	)
}

// uint32Env는 breaker 계수를 strict하게 읽는다. 음수나 uint32 범위를 넘는 값은 0이나
// 최댓값으로 조용히 자르지 않고 설정 오류로 돌려준다.
func uint32Env(key string, def uint32) (uint32, error) {
	value, err := envutil.Int64E(key, int64(def))
	if err != nil {
		return 0, fmt.Errorf("parse uint32: %w", err)
	}

	if value < 0 || value > math.MaxUint32 {
		return 0, fmt.Errorf("must be between 0 and %d", uint64(math.MaxUint32))
	}

	return uint32(value), nil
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
	cfg.CLIProxyTimeout = cliProxyTimeout

	return errors.Join(
		loadEnvInto(envutil.DurationE, "IRIS_IDLE_CONN_TIMEOUT", 90*time.Second, &cfg.IrisIdleConnTimeout),
		loadEnvInto(envutil.DurationE, "IMAGE_VISION_TIMEOUT", 90*time.Second, &cfg.ImageVisionTimeout),
		loadEnvInto(envutil.DurationE, "IMAGE_VISION_MIN_BUDGET", 30*time.Second, &cfg.ImageVisionMinBudget),
		loadEnvInto(envutil.DurationE, "CLIPROXY_DIAL_TIMEOUT", 3*time.Second, &cfg.CLIProxyDialTimeout),
		loadEnvInto(
			envutil.DurationE,
			"CLIPROXY_RESPONSE_HEADER_TIMEOUT",
			cliproxy.DefaultResponseHeaderTimeout,
			&cfg.CLIProxyResponseHeaderTimeout,
		),
		loadEnvInto(envutil.DurationE, "CLIPROXY_IDLE_CONN_TIMEOUT", 90*time.Second, &cfg.CLIProxyIdleConnTimeout),
		loadEnvInto(envutil.DurationE, "CLIPROXY_STREAM_TIMEOUT", defaultCLIProxyStreamTimeout, &cfg.CLIProxyStreamTimeout),
		loadEnvInto(envutil.DurationE, "STREAM_NOTIFY_FIRST_DELAY", 10*time.Second, &cfg.StreamNotifyFirstDelay),
		loadEnvInto(envutil.DurationE, "STREAM_NOTIFY_SECOND_DELAY", 40*time.Second, &cfg.StreamNotifySecondDelay),
	)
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
