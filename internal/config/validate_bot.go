package config

import (
	"fmt"
	"log/slog"
	"net"
	"net/url"
	"strings"

	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	protocolH2C   = "h2c"
	protocolHTTP2 = "http2"
)

func (c *Config) validateBotSpecific() []string {
	problems := make([]string, 0, 24)

	problems = append(problems, c.validateBotHTTPTransports()...)
	problems = append(problems, c.validateBotIris()...)
	problems = append(problems, c.validateBotImageBackends()...)
	problems = append(problems, c.validateBotImageQuota()...)
	problems = append(problems, c.validateBotCLIProxy()...)
	problems = append(problems, c.validateBotStructuredOutputs()...)
	problems = append(problems, c.validateBotMessagesAndSession()...)
	problems = append(problems, c.validateBotWebhookAndAgentMemory()...)
	problems = append(problems, c.validateBotCaptureProducer()...)

	return problems
}

func (c *Config) validateBotHTTPTransports() []string {
	var problems []string

	for _, rawTransport := range c.HTTPTransports {
		if _, ok := normalizeServerHTTPTransport(rawTransport); !ok {
			problems = append(problems, fmt.Sprintf("unsupported CHATBOTGO_HTTP_TRANSPORTS value: %s", rawTransport))
		}
	}

	if !c.HTTPTransportEnabled("h3") {
		problems = append(problems, "CHATBOTGO_HTTP_TRANSPORTS must include h3")

		return problems
	}

	problems = appendRequiredString(problems, strings.TrimSpace(c.H3Addr), "CHATBOTGO_H3_ADDR is required when h3 transport is enabled")
	problems = appendRequiredString(problems, strings.TrimSpace(c.H3CertFile), "CHATBOTGO_H3_CERT_FILE is required when h3 transport is enabled")
	problems = appendRequiredString(problems, strings.TrimSpace(c.H3KeyFile), "CHATBOTGO_H3_KEY_FILE is required when h3 transport is enabled")

	return problems
}

func (c *Config) HTTPTransportEnabled(name string) bool {
	target, ok := normalizeServerHTTPTransport(name)
	if !ok || target == "" {
		return false
	}

	if len(c.HTTPTransports) == 0 {
		return target == "h3"
	}

	for _, transport := range c.HTTPTransports {
		candidate, ok := normalizeServerHTTPTransport(transport)
		if ok && candidate == target {
			return true
		}
	}

	return false
}

func normalizeServerHTTPTransport(raw string) (string, bool) {
	switch transport := strings.TrimSpace(strings.ToLower(raw)); transport {
	case "":
		return "", true
	case "h3", "http3", "http/3", "quic":
		return "h3", true
	default:
		return transport, false
	}
}

func normalizeHTTPTransport(raw string) (string, bool) {
	switch transport := strings.TrimSpace(strings.ToLower(raw)); transport {
	case "":
		return "", true
	case "h3", "http3", "http/3", "quic":
		return "h3", true
	case protocolH2C:
		return protocolH2C, true
	case "h2", protocolHTTP2:
		return protocolHTTP2, true
	case "http1", "http", "http/1.1":
		return "http1", true
	default:
		return transport, false
	}
}

func (c *Config) validateBotImageBackends() []string {
	var problems []string

	problems = appendImageBackendProblems(problems, c.ImageBackends, c.IMA2ServerURL, c.IMA2ImageSize)

	return problems
}

func (c *Config) validateBotStructuredOutputs() []string {
	var problems []string

	if !c.PromptsStructuredOutputs {
		return problems
	}

	problems = appendRequiredString(problems, strings.TrimSpace(c.ResponseSchemaDir), "RESPONSE_SCHEMA_DIR is required")
	problems = appendRequiredString(problems, strings.TrimSpace(c.UILabelsPath), "UI_LABELS_PATH is required")
	problems = appendRequiredString(problems, strings.TrimSpace(c.ResponseRendererPath), "RESPONSE_RENDERER_PATH is required")
	problems = appendExistingDirIfSet(problems, c.ResponseSchemaDir, "RESPONSE_SCHEMA_DIR must point to an existing directory")
	problems = appendExistingFileIfSet(problems, c.UILabelsPath, "UI_LABELS_PATH must point to an existing file")
	problems = appendExistingFileIfSet(problems, c.ResponseRendererPath, "RESPONSE_RENDERER_PATH must point to an existing file")
	problems = appendStructuredOutputSchemaProblems(problems, c.ResponseSchemaDir)
	problems = appendStructuredOutputLabelCatalogProblems(problems, c.UILabelsPath)
	problems = appendStructuredOutputRendererProblems(problems, c.ResponseRendererPath)

	return problems
}

func appendStructuredOutputSchemaProblems(problems []string, rawDir string) []string {
	if !hasExistingDir(rawDir) {
		return problems
	}

	schemaStore, err := prompt.NewSchemaStoreFromDir(rawDir)
	if err != nil {
		return append(problems, fmt.Sprintf("RESPONSE_SCHEMA_DIR must load schema store: %v", err))
	}

	for _, name := range []string{"bot", "law", "sim"} {
		if _, err := schemaStore.Load(name); err != nil {
			problems = append(problems, fmt.Sprintf("RESPONSE_SCHEMA_DIR must load %s schema: %v", name, err))
		}
	}

	return problems
}

func appendStructuredOutputLabelCatalogProblems(problems []string, rawPath string) []string {
	if !hasExistingRegularFile(rawPath) {
		return problems
	}

	if _, err := botresponse.LoadLabelCatalogFromPath(rawPath); err != nil {
		return append(problems, fmt.Sprintf("UI_LABELS_PATH must load label catalog: %v", err))
	}

	return problems
}

func appendStructuredOutputRendererProblems(problems []string, rawPath string) []string {
	if !hasExistingRegularFile(rawPath) {
		return problems
	}

	if _, err := botresponse.NewRendererFromPath(rawPath, &botresponse.LabelCatalog{}); err != nil {
		return append(problems, fmt.Sprintf("RESPONSE_RENDERER_PATH must load renderer config: %v", err))
	}

	return problems
}

func (c *Config) validateBotImageQuota() []string {
	var problems []string

	if c.ImageQuotaDaily > 0 && strings.TrimSpace(c.DatabaseURL) == "" {
		problems = append(problems, "DATABASE_URL is required when IMAGE_QUOTA_DAILY > 0")
	}

	return problems
}

func (c *Config) validateBotIris() []string {
	var problems []string

	problems = appendRequiredString(problems, c.IrisWebhookToken, "IRIS_WEBHOOK_TOKEN is required")
	problems = appendRequiredString(problems, c.IrisBotToken, "IRIS_BOT_TOKEN is required")
	problems = appendOptionalURL(problems, c.IrisBaseURL, "IRIS_BASE_URL must be a valid URL when set")
	problems = append(problems, validateIrisTransport(c.IrisTransport, c.IrisBaseURL)...)

	problems = appendMinInt(problems, c.IrisMaxIdleConns, 1, "IRIS_MAX_IDLE_CONNS must be >= 1")

	problems = appendMinInt(problems, c.IrisMaxIdleConnsPerHost, 1, "IRIS_MAX_IDLE_CONNS_PER_HOST must be >= 1")
	if c.IrisMaxIdleConnsPerHost > c.IrisMaxIdleConns {
		problems = append(problems, "IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS")
	}

	problems = appendPositiveDuration(problems, int64(c.IrisIdleConnTimeout), "IRIS_IDLE_CONN_TIMEOUT must be > 0")

	return problems
}

func validateIrisTransport(rawTransport, rawBaseURL string) []string {
	transport, ok := normalizeHTTPTransport(rawTransport)
	baseURL := strings.TrimSpace(rawBaseURL)

	if baseURL == "" {
		return nil
	}

	parsed, err := url.Parse(baseURL)
	if err != nil {
		return nil
	}

	if !ok {
		return []string{fmt.Sprintf("unsupported IRIS_TRANSPORT: %s", rawTransport)}
	}

	switch transport {
	case "h3":
		if parsed.Scheme != "https" {
			return []string{"IRIS_TRANSPORT=h3 requires IRIS_BASE_URL=https://..."}
		}
	case protocolH2C:
		if parsed.Scheme != "http" {
			return []string{"IRIS_TRANSPORT=h2c requires IRIS_BASE_URL=http://..."}
		}
	case protocolHTTP2:
		if parsed.Scheme != "https" {
			return []string{"IRIS_TRANSPORT=http2 requires IRIS_BASE_URL=https://..."}
		}
	case "", "http1":
		return nil
	default:
		return []string{fmt.Sprintf("unsupported IRIS_TRANSPORT: %s", rawTransport)}
	}

	return nil
}

func (c *Config) validateBotCLIProxy() []string {
	var problems []string

	problems = appendRequiredString(problems, c.CLIProxyAPIKey, "CLIPROXY_API_KEY is required")
	problems = appendRequiredString(problems, c.CLIProxyBaseURL, "CLIPROXY_BASE_URL is required")
	problems = appendRequiredString(problems, c.CLIProxyModel, "CHAT_MODEL is required")
	problems = appendCLIProxyProvider(problems, c.CLIProxyProvider)
	problems = appendChatProvider(problems, c.FallbackChatProvider, "FALLBACK_CHAT_PROVIDER")
	problems = appendMinInt(problems, c.CLIProxyMaxIdleConns, 1, "CLIPROXY_MAX_IDLE_CONNS must be >= 1")

	problems = appendMinInt(problems, c.CLIProxyMaxIdleConnsPerHost, 1, "CLIPROXY_MAX_IDLE_CONNS_PER_HOST must be >= 1")
	if c.CLIProxyMaxIdleConnsPerHost > c.CLIProxyMaxIdleConns {
		problems = append(problems, "CLIPROXY_MAX_IDLE_CONNS_PER_HOST must be <= CLIPROXY_MAX_IDLE_CONNS")
	}

	if c.CLIProxyBreakerEnabled {
		problems = appendPositiveDuration(problems, int64(c.CLIProxyBreakerInterval), "CLIPROXY_BREAKER_INTERVAL must be > 0 when breaker is enabled")

		problems = appendPositiveDuration(problems, int64(c.CLIProxyBreakerOpenTimeout), "CLIPROXY_BREAKER_OPEN_TIMEOUT must be > 0 when breaker is enabled")
		if c.CLIProxyBreakerFailureCount < 1 {
			problems = append(problems, "CLIPROXY_BREAKER_FAILURE_COUNT must be >= 1 when breaker is enabled")
		}

		if c.CLIProxyBreakerHalfOpenMax < 1 {
			problems = append(problems, "CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled")
		}
	}

	problems = appendPositiveDuration(problems, int64(c.LawKeywordExtractionTimeout), "LAW_KEYWORD_EXTRACTION_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.ImageVisionTimeout), "IMAGE_VISION_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.ImageVisionMinBudget), "IMAGE_VISION_MIN_BUDGET must be > 0")
	problems = appendPositiveDuration(problems, int64(c.CLIProxyDialTimeout), "CLIPROXY_DIAL_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.CLIProxyResponseHeaderTimeout), "CLIPROXY_RESPONSE_HEADER_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.CLIProxyIdleConnTimeout), "CLIPROXY_IDLE_CONN_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.CLIProxyStreamTimeout), "CLIPROXY_STREAM_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.StreamNotifyFirstDelay), "STREAM_NOTIFY_FIRST_DELAY must be > 0")
	problems = appendPositiveDuration(problems, int64(c.StreamNotifySecondDelay), "STREAM_NOTIFY_SECOND_DELAY must be > 0")

	if c.StreamNotifySecondDelay > 0 && c.StreamNotifyFirstDelay > 0 && c.StreamNotifySecondDelay <= c.StreamNotifyFirstDelay {
		problems = append(problems, "STREAM_NOTIFY_SECOND_DELAY must be greater than STREAM_NOTIFY_FIRST_DELAY")
	}

	return problems
}

func (c *Config) validateBotMessagesAndSession() []string {
	var problems []string

	problems = appendRequiredString(problems, c.MessagesPath, "MESSAGES_PATH is required")
	problems = appendMinInt(problems, c.Session.MaxTurns, 2, "SESSION_MAX_TURNS must be >= 2")
	problems = appendMinInt(problems, c.Session.MaxCount, 1, "SESSION_MAX_COUNT must be >= 1")
	problems = appendMinInt(problems, c.Session.MaxPinned, 1, "SESSION_MAX_PINNED must be >= 1")
	problems = appendMinInt(problems, c.Session.MaxListSize, 1, "SESSION_MAX_LIST_SIZE must be >= 1")

	problems = appendSessionModelAliasProblems(problems, c.Session.AllowedModels)

	return problems
}

func (c *Config) validateBotWebhookAndAgentMemory() []string {
	var problems []string

	problems = appendMinInt(problems, c.WebhookWorkerCount, 1, "receive.workers must be >= 1")
	problems = appendMinInt(problems, c.WebhookQueueSize, 1, "receive.queue_size must be >= 1")
	problems = appendMinInt(problems, c.DrawWorkers, 1, "DRAW_WORKERS must be >= 1")
	problems = appendMinInt(problems, c.DrawQueueSize, 1, "DRAW_QUEUE_SIZE must be >= 1")
	problems = append(problems, c.validateDrawWorkerPool()...)

	problems = appendPositiveDuration(problems, int64(c.WebhookEnqueueTimeout), "receive.enqueue_timeout_ms must be > 0")
	problems = appendPositiveDuration(problems, int64(c.WebhookHandlerTimeout), "receive.handler_timeout_ms must be > 0")
	problems = appendPositiveDuration(problems, int64(c.WebhookDedupTTL), "receive.dedup_ttl_ms must be > 0")

	problems = appendPositiveDuration(problems, int64(c.WebhookDedupTimeout), "receive.dedup_timeout_ms must be > 0")
	if c.WebhookMaxBodyBytes < 1 {
		problems = append(problems, "receive.max_body_bytes must be >= 1")
	}

	problems = appendRequiredString(problems, c.DatabaseURL, "DATABASE_URL is required")

	if !c.LongTermMemoryEnabled {
		return problems
	}

	if strings.TrimSpace(c.GCPProject) == "" && strings.TrimSpace(c.GeminiAPIKey) == "" {
		problems = append(problems, "GCP_PROJECT or GEMINI_APIKEY is required")
	}

	problems = appendRequiredString(problems, c.GeminiIndexModel, "MEMORY_INDEX_MODEL is required")
	problems = appendMinInt(problems, c.MemoryTopK, 1, "MEMORY_TOP_K must be >= 1")
	problems = appendMinInt(problems, c.MemoryContextLimit, 1, "MEMORY_CONTEXT_LIMIT must be >= 1")

	if c.MemoryContextLimit > c.MemoryTopK {
		problems = append(problems, "MEMORY_CONTEXT_LIMIT must be <= MEMORY_TOP_K")
	}

	return problems
}

func (c *Config) validateDrawWorkerPool() []string {
	profile := c.DrawWorkerProfile
	if profile.Version == 0 {
		profile.Version = defaultDrawWorkerProfileVersion
	}

	if profile.Validation.MinQueuePerWorker == 0 {
		profile.Validation.MinQueuePerWorker = defaultDrawQueueMinPerWorker
	}

	profile.DrawPool.Workers = c.DrawWorkers
	profile.DrawPool.QueueSize = c.DrawQueueSize

	return validateDrawWorkerProfile(profile, false)
}

func (c *Config) warnSharedListenerHardening(logger *slog.Logger) {
	if logger == nil {
		logger = slog.Default()
	}

	if !shouldWarnSharedListenerNoClientCert(c.AdminEnabled, c.H3Addr, c.H3RequireClientCert) {
		return
	}

	logger.Warn("admin API exposed on shared non-loopback H3 listener without client-certificate verification",
		slog.String("h3_addr", strings.TrimSpace(c.H3Addr)),
		slog.Bool("require_client_cert", c.H3RequireClientCert),
		slog.String("remediation", "set CHATBOTGO_H3_REQUIRE_CLIENT_CERT=true or bind H3 to loopback"),
	)
}

func shouldWarnSharedListenerNoClientCert(adminEnabled bool, h3Addr string, requireClientCert bool) bool {
	if !adminEnabled || requireClientCert {
		return false
	}

	return !isLoopbackBindAddr(h3Addr)
}

func isLoopbackBindAddr(addr string) bool {
	trimmed := strings.TrimSpace(addr)
	if trimmed == "" {
		return false
	}

	host, _, err := net.SplitHostPort(trimmed)
	if err != nil {
		host = trimmed
	}

	host = strings.TrimSpace(host)
	if host == "" {
		return false
	}

	if strings.EqualFold(host, "localhost") {
		return true
	}

	if ip := net.ParseIP(host); ip != nil {
		return ip.IsLoopback()
	}

	return false
}

func (c *Config) validateBotCaptureProducer() []string {
	var problems []string

	if !c.LongTermMemoryEnabled {
		return problems
	}

	problems = appendPositiveDuration(problems, int64(c.IndexingTimeout), "MEMORY_INDEX_TIMEOUT must be > 0")

	problems = appendMinInt(problems, c.MemoryIndexWorkers, 1, "MEMORY_INDEX_WORKERS must be >= 1")
	problems = appendMinInt(problems, c.MemoryIndexQueueSize, 1, "MEMORY_INDEX_QUEUE_SIZE must be >= 1")
	problems = appendMinInt(problems, c.DatabaseQuotaMaxOpenConns, 1, "DATABASE_QUOTA_MAX_OPEN_CONNS must be >= 1")

	if c.MemoryIndexRateLimit < 0 {
		problems = append(problems, "MEMORY_INDEX_RATE_LIMIT must be >= 0")
	}

	problems = appendMinInt(problems, c.MemoryIndexRateBurst, 1, "MEMORY_INDEX_RATE_BURST must be >= 1")

	return problems
}
