package config

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/url"
	"os"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/park285/shared-go/pkg/envutil"
	"github.com/park285/shared-go/pkg/workerconfig"
)

const (
	defaultModelKimi            = "kimi-k2.6"
	defaultModelMini            = "gpt-5.4-mini"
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

func applyBotRuntimeEnvConfig(ctx context.Context, cfg *Config) error {
	applyBotHTTPTransportEnvConfig(cfg)

	if err := applyBotIrisEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot iris env config: %w", err)
	}

	applyBotImageEnvConfig(cfg)

	if err := applyBotDrawWorkerProfileEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot draw worker profile env config: %w", err)
	}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		return fmt.Errorf("apply bot cliproxy env config: %w", err)
	}

	applyBotSessionAndMessageEnvConfig(cfg)
	applyBotClientTimeoutEnvConfig(cfg)

	if err := applyBotWebhookEnvConfig(ctx, cfg); err != nil {
		return fmt.Errorf("apply bot webhook env config: %w", err)
	}

	return nil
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

	botToken, err := envutil.StringOrSecretFile("IRIS_BOT_TOKEN", "")
	if err != nil {
		return fmt.Errorf("load IRIS_BOT_TOKEN: %w", err)
	}

	cfg.IrisBotToken = botToken

	return nil
}

func applyBotImageEnvConfig(cfg *Config) {
	cfg.ImageBackends = envutil.ListWithFallback("IMAGE_BACKENDS", DefaultImageBackends)
	cfg.IMA2ServerURL = envutil.String("IMA2_SERVER_URL", "")
	cfg.IMA2ImageSize = envutil.String("IMA2_IMAGE_SIZE", DefaultIMA2ImageSize)
	cfg.ImageQuotaDaily = envutil.Int("IMAGE_QUOTA_DAILY", 0)
	cfg.ImageQuotaFailOpen = envutil.Bool("IMAGE_QUOTA_FAIL_OPEN", false)
	cfg.ImageQuotaDisabled = envutil.Bool("IMAGE_QUOTA_DISABLED", false)
	cfg.ImageQuotaExemptRoomIDs = envutil.List("IMAGE_QUOTA_EXEMPT_ROOM_IDS")
	cfg.ImageQuotaExemptUserIDs = envutil.List("IMAGE_QUOTA_EXEMPT_USER_IDS")
	cfg.DrawWorkers = envutil.Int("DRAW_WORKERS", defaultDrawWorkers)
	cfg.DrawQueueSize = envutil.Int("DRAW_QUEUE_SIZE", defaultDrawQueueSize)
}

func applyBotDrawWorkerProfileEnvConfig(cfg *Config) error {
	profile, err := loadDrawWorkerProfileFromEnv(cfg.DrawWorkers, cfg.DrawQueueSize)
	if err != nil {
		return fmt.Errorf("load draw worker profile: %w", err)
	}

	cfg.DrawWorkers = profile.DrawPool.Workers
	cfg.DrawQueueSize = profile.DrawPool.QueueSize
	cfg.DrawWorkerProfile = profile

	return nil
}

func applyBotCLIProxyEnvConfig(cfg *Config) error {
	cfg.CLIProxyBaseURL = envutil.String("CLIPROXY_BASE_URL", "")

	cliProxyAPIKey, err := envutil.StringOrSecretFile("CLIPROXY_API_KEY", "")
	if err != nil {
		return fmt.Errorf("load CLIPROXY_API_KEY: %w", err)
	}

	cfg.CLIProxyAPIKey = cliProxyAPIKey

	cfg.CLIProxyModel = envutil.String("CHAT_MODEL", defaultModelMini)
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

	if err := applyKimiCLIProxyFallback(cfg); err != nil {
		return fmt.Errorf("apply kimi cliproxy fallback: %w", err)
	}

	return nil
}

func applyBotSessionAndMessageEnvConfig(cfg *Config) {
	cfg.Session.TTL = envutil.Duration("SESSION_TTL", 24*time.Hour)
	cfg.Session.MaxTurns = envutil.Int("SESSION_MAX_TURNS", 30)
	cfg.Session.MaxCount = envutil.Int("SESSION_MAX_COUNT", 50)
	cfg.Session.MaxPinned = envutil.Int("SESSION_MAX_PINNED", 10)
	cfg.Session.MaxListSize = envutil.Int("SESSION_MAX_LIST_SIZE", 20)
	cfg.Session.IndexPruneInterval = envutil.Duration("SESSION_INDEX_PRUNE_INTERVAL", time.Hour)
	cfg.Session.AllowedModels = envutil.ListWithFallback("SESSION_ALLOWED_MODELS", defaultSessionAllowedModels(cfg.CLIProxyModel))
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

func defaultSessionAllowedModels(defaultModel string) string {
	models := make([]string, 0, 2)

	models = append(models, defaultModelMini)

	trimmedDefault := strings.TrimSpace(defaultModel)
	if trimmedDefault == "" {
		return strings.Join(models, ",")
	}

	for _, model := range models {
		if strings.EqualFold(model, trimmedDefault) {
			return strings.Join(models, ",")
		}
	}

	models = append(models, trimmedDefault)

	return strings.Join(models, ",")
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

func applyBotWebhookEnvConfig(ctx context.Context, cfg *Config) error {
	mode := resolveIrisWorkerProfileMode()
	if mode == irisWorkerProfileModeLegacy {
		applyIrisBotWebhookWorkerProfile(cfg, workerconfig.LegacyIrisBotWebhookWorkerProfile())

		return nil
	}

	profile, err := fetchIrisBotWebhookWorkerProfile(ctx, cfg)
	if err != nil {
		if !errors.Is(err, workerconfig.ErrWorkerProfileDisabled) {
			if mode == irisWorkerProfileModeStrict {
				return fmt.Errorf("fetch Iris bot webhook worker profile: %w", err)
			}

			slog.Warn("iris worker profile fetch failed; falling back to legacy worker profile",
				slog.String("mode", mode),
				slog.String("iris_base_url", redactBaseURL(cfg.IrisBaseURL)),
				slog.Any("error", err),
			)
		}

		profile = workerconfig.LegacyIrisBotWebhookWorkerProfile()
	}

	applyIrisBotWebhookWorkerProfile(cfg, profile)

	return nil
}

func resolveIrisWorkerProfileMode() string {
	switch strings.ToLower(strings.TrimSpace(os.Getenv(irisWorkerProfileModeEnv))) {
	case irisWorkerProfileModeStrict:
		return irisWorkerProfileModeStrict
	case irisWorkerProfileModeLegacy, "off", "disabled":
		return irisWorkerProfileModeLegacy
	default:
		return irisWorkerProfileModeAuto
	}
}

func fetchIrisBotWebhookWorkerProfile(ctx context.Context, cfg *Config) (workerconfig.IrisBotWebhookWorkerProfile, error) {
	if strings.TrimSpace(cfg.IrisBaseURL) == "" || strings.TrimSpace(cfg.IrisBotToken) == "" {
		return workerconfig.LegacyIrisBotWebhookWorkerProfile(), workerconfig.ErrWorkerProfileDisabled
	}

	irisClient, err := iris.NewClient(
		iris.WithBaseURL(cfg.IrisBaseURL),
		iris.WithBotToken(cfg.IrisBotToken),
		iris.WithTransport(cfg.IrisTransport),
		iris.WithTimeout(cfg.IrisClientTimeout),
		iris.WithDialTimeout(cfg.IrisDialTimeout),
		iris.WithResponseHeaderTimeout(cfg.IrisResponseHeaderTimeout),
		iris.WithIdleConnTimeout(cfg.IrisIdleConnTimeout),
		iris.WithMaxIdleConns(cfg.IrisMaxIdleConns),
		iris.WithMaxIdleConnsPerHost(cfg.IrisMaxIdleConnsPerHost),
		iris.WithH3CACertFile(cfg.IrisH3CACertFile),
		iris.WithH3ServerName(cfg.IrisH3ServerName),
	)
	if err != nil {
		return workerconfig.IrisBotWebhookWorkerProfile{}, fmt.Errorf("create Iris diagnostics client: %w", err)
	}

	defer func() {
		_ = irisClient.Close()
	}()

	ctx, cancel := context.WithTimeout(ctx, cfg.IrisClientTimeout)
	defer cancel()

	diagnostics, err := irisClient.GetRuntimeDiagnostics(ctx)
	if err != nil {
		return workerconfig.IrisBotWebhookWorkerProfile{}, fmt.Errorf("get Iris runtime diagnostics: %w", err)
	}

	profile, err := workerconfig.DecodeIrisBotWebhookWorkerProfileFromRuntimeDiagnostics(bytes.NewReader(diagnostics))
	if err != nil {
		return workerconfig.IrisBotWebhookWorkerProfile{}, fmt.Errorf("decode Iris bot webhook worker profile: %w", err)
	}

	return profile, nil
}

func applyIrisBotWebhookWorkerProfile(cfg *Config, profile workerconfig.IrisBotWebhookWorkerProfile) {
	cfg.WebhookWorkerCount = profile.Receive.Workers
	cfg.WebhookQueueSize = profile.Receive.QueueSize
	cfg.WebhookEnqueueTimeout = profile.Receive.EnqueueTimeout
	cfg.WebhookHandlerTimeout = profile.Receive.HandlerTimeout
	cfg.WorkerProfileVersion = profile.Version
	cfg.WorkerProfileHash = profile.ProfileHash()
	cfg.WebhookDedupTTL = profile.Receive.DedupTTL
	cfg.WebhookDedupTimeout = profile.Receive.DedupTimeout
	cfg.WebhookMaxBodyBytes = profile.Receive.MaxBodyBytes
	cfg.CommandWorkers = profile.BotPool.Workers
	cfg.CommandQueueSize = profile.BotPool.QueueSize
}

func applyBotClientTimeoutEnvConfig(cfg *Config) {
	cfg.IrisClientTimeout = durationSecondsEnvWithLegacy(irisHTTPTimeoutSecondsEnv, legacyIrisClientTimeoutEnv, 10*time.Second)
	cfg.IrisDialTimeout = durationSecondsEnvWithLegacy(irisHTTPDialTimeoutEnv, legacyIrisDialTimeoutEnv, 3*time.Second)
	cfg.IrisResponseHeaderTimeout = durationSecondsEnvWithLegacy(irisHTTPRespHeaderEnv, legacyIrisRespHeaderEnv, 10*time.Second)
	cfg.IrisIdleConnTimeout = envutil.Duration("IRIS_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.CLIProxyTimeout = envutil.Duration("CLIPROXY_TIMEOUT", time.Minute)
	cfg.ImageVisionTimeout = envutil.Duration("IMAGE_VISION_TIMEOUT", 90*time.Second)
	cfg.ImageVisionMinBudget = envutil.Duration("IMAGE_VISION_MIN_BUDGET", 30*time.Second)
	cfg.LawKeywordExtractionTimeout = envutil.Duration("LAW_KEYWORD_EXTRACTION_TIMEOUT", cfg.CLIProxyTimeout)
	cfg.CLIProxyDialTimeout = envutil.Duration("CLIPROXY_DIAL_TIMEOUT", 3*time.Second)
	cfg.CLIProxyResponseHeaderTimeout = envutil.Duration("CLIPROXY_RESPONSE_HEADER_TIMEOUT", 5*time.Second)
	cfg.CLIProxyIdleConnTimeout = envutil.Duration("CLIPROXY_IDLE_CONN_TIMEOUT", 90*time.Second)
	cfg.CLIProxyStreamTimeout = envutil.Duration("CLIPROXY_STREAM_TIMEOUT", 3*time.Minute)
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
		warnDeprecatedIrisEnv(newKey, oldKey)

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
		warnDeprecatedIrisEnv(newKey, oldKey)

		return envutil.String(oldKey, fallback)
	}

	return fallback
}

func warnDeprecatedIrisEnv(newKey, oldKey string) {
	slog.Warn("deprecated Iris environment variable used",
		slog.String("old_var", oldKey),
		slog.String("new_var", newKey),
	)
}
