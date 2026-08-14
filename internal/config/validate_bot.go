package config

import (
	"fmt"
	"net"
	"net/url"
	"strings"
	"time"

	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	protocolH2C   = "h2c"
	protocolHTTP2 = "http2"
	protocolHTTP1 = "http1"
)

func (c *Config) validateBotSpecific() []string {
	problems := make([]string, 0, 24)

	problems = append(problems, c.validateBotHTTPTransports()...)
	problems = append(problems, c.validateBotIris()...)
	problems = append(problems, c.validateBotImageGeneration()...)
	problems = append(problems, c.validateBotImageQuota()...)
	problems = append(problems, c.validateBotAIUsage()...)
	problems = append(problems, c.validateBotCLIProxy()...)
	problems = append(problems, c.validateBotWebSearch()...)
	problems = append(problems, c.validateBotStructuredOutputs()...)
	problems = append(problems, c.validateBotLawIndex()...)
	problems = append(problems, c.validateBotMessagesAndSession()...)
	problems = append(problems, c.validateBotWebhookAndStorage()...)
	problems = append(problems, c.validateBotDiagnostics()...)

	return problems
}

func (c *Config) validateBotWebSearch() []string {
	mode := strings.TrimSpace(c.WebSearchMode)
	if mode == "" {
		mode = WebSearchModeNative
	}

	if mode != WebSearchModeDisabled && mode != WebSearchModeNative {
		return []string{"WEB_SEARCH_MODE must be disabled or native"}
	}

	return nil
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
	case protocolHTTP1, "http", "http/1.1":
		return protocolHTTP1, true
	default:
		return transport, false
	}
}

func (c *Config) validateBotImageGeneration() []string {
	var problems []string

	if !c.ImageGenerationEnabled {
		return problems
	}

	switch strings.TrimSpace(c.ImageGenerationBackend) {
	case ImageGenerationBackendResponses, ImageGenerationBackendImagesAPI:
	default:
		problems = append(problems, "IMAGE_GENERATION_BACKEND must be responses or images_api")
	}

	problems = appendRequiredString(problems, strings.TrimSpace(c.ImageGenerationModel), "IMAGE_GENERATION_MODEL is required when image generation is enabled")
	if c.ImageGenerationBackend == ImageGenerationBackendImagesAPI {
		problems = appendRequiredString(problems, strings.TrimSpace(c.ImageAPIGroundingModel), "IMAGE_API_GROUNDING_MODEL is required when IMAGE_GENERATION_BACKEND=images_api")
		problems = appendRequiredString(problems, strings.TrimSpace(c.ImageAPIModel), "IMAGE_API_MODEL is required when IMAGE_GENERATION_BACKEND=images_api")
	}

	problems = appendRequiredString(problems, strings.TrimSpace(c.ImageEditModel), "IMAGE_EDIT_MODEL is required when image generation is enabled")

	problems = appendImageGenerationSize(problems, c.ImageGenerationSize)
	problems = appendImageGenerationQuality(problems, c.ImageGenerationQuality)
	problems = appendImageGenerationModeration(problems, c.ImageGenerationModeration)
	problems = appendImageGenerationGrounding(problems, c.ImageGenerationGrounding)
	problems = appendPositiveDuration(problems, int64(c.ImageGroundingTimeout), "IMAGE_GENERATION_GROUNDING_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.ImageGroundingHeaderTimeout), "IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT must be > 0")

	if c.ImageGroundingHeaderTimeout > c.ImageGroundingTimeout {
		problems = append(problems, "IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT must be <= IMAGE_GENERATION_GROUNDING_TIMEOUT")
	}

	if c.DrawJobTimeout > 0 && c.ImageGroundingTimeout > c.DrawJobTimeout {
		problems = append(problems, "IMAGE_GENERATION_GROUNDING_TIMEOUT must be <= draw_pool.job_timeout_ms")
	}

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
	case "", protocolHTTP1:
		if transport == protocolHTTP1 && !isLoopbackIrisBaseURL(parsed) {
			return []string{"IRIS_TRANSPORT=http1 is supported only for loopback diagnostics; production Iris egress requires h3"}
		}

		return nil
	case protocolH2C:
		if parsed.Scheme != "http" {
			return []string{"IRIS_TRANSPORT=h2c requires IRIS_BASE_URL=http://..."}
		}

		if isLoopbackIrisBaseURL(parsed) {
			return nil
		}

		return []string{fmt.Sprintf("IRIS_TRANSPORT=%s is supported only for loopback diagnostics; production Iris egress requires h3", transport)}
	case protocolHTTP2:
		if parsed.Scheme != "https" {
			return []string{"IRIS_TRANSPORT=http2 requires IRIS_BASE_URL=https://..."}
		}

		if isLoopbackIrisBaseURL(parsed) {
			return nil
		}

		return []string{fmt.Sprintf("IRIS_TRANSPORT=%s is supported only for loopback diagnostics; production Iris egress requires h3", transport)}
	default:
		return []string{fmt.Sprintf("unsupported IRIS_TRANSPORT: %s", rawTransport)}
	}

	return nil
}

func isLoopbackIrisBaseURL(parsed *url.URL) bool {
	host := parsed.Hostname()
	if strings.EqualFold(host, "localhost") {
		return true
	}

	ip := net.ParseIP(host)

	return ip != nil && ip.IsLoopback()
}

func (c *Config) validateBotCLIProxy() []string {
	var problems []string

	problems = appendRequiredString(problems, c.CLIProxyAPIKey, "CLIPROXY_API_KEY is required")
	problems = appendRequiredString(problems, c.CLIProxyBaseURL, "CLIPROXY_BASE_URL is required")
	problems = appendRequiredString(problems, c.CLIProxyModel, "CHAT_MODEL is required")

	if strings.TrimSpace(c.FallbackChatModel) != "" {
		problems = append(problems, "FALLBACK_CHAT_MODEL is not supported")
	}

	if strings.TrimSpace(c.FallbackChatProvider) != "" {
		problems = append(problems, "FALLBACK_CHAT_PROVIDER is not supported")
	}

	problems = appendCLIProxyProvider(problems, c.CLIProxyProvider)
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

	minimumAskTimeout := minimumCommandAskJobTimeout(c.CLIProxyStreamTimeout, c.CommandCleanupTimeout)
	if c.CommandAskJobTimeout > 0 && minimumAskTimeout > 0 && c.CommandAskJobTimeout < minimumAskTimeout {
		problems = append(problems, "command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms")
	}

	if c.StreamNotifySecondDelay > 0 && c.StreamNotifyFirstDelay > 0 && c.StreamNotifySecondDelay <= c.StreamNotifyFirstDelay {
		problems = append(problems, "STREAM_NOTIFY_SECOND_DELAY must be greater than STREAM_NOTIFY_FIRST_DELAY")
	}

	return problems
}

func (c *Config) validateBotMessagesAndSession() []string {
	var problems []string

	problems = appendRequiredString(problems, c.MessagesPath, "MESSAGES_PATH is required")
	// EXPIRE는 초 단위 절삭이라 1초 미만 TTL은 EXPIRE 0이 되고, Valkey는 그것을 즉시 삭제로
	// 처리한다. 방금 쓴 세션 번들이 같은 트랜잭션 안에서 사라지므로 기동 실패로 막는다.
	problems = appendMinInt(problems, int(c.Session.TTL/time.Second), 1, "SESSION_TTL must be >= 1s")
	problems = appendMinInt(problems, c.Session.MaxTurns, 2, "SESSION_MAX_TURNS must be >= 2")
	problems = appendMinInt(problems, c.Session.MaxCount, 1, "SESSION_MAX_COUNT must be >= 1")
	problems = appendMinInt(problems, c.Session.MaxPinned, 1, "SESSION_MAX_PINNED must be >= 1")
	problems = appendMinInt(problems, c.Session.MaxListSize, 1, "SESSION_MAX_LIST_SIZE must be >= 1")

	if strings.TrimSpace(c.HangangFallbackURL) != "" {
		problems = append(problems, "HANGANG_FALLBACK_URL is not supported")
	}

	return problems
}

func (c *Config) validateBotWebhookAndStorage() []string {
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

	return problems
}

func (c *Config) validateDrawWorkerPool() []string {
	profile := normalizeDrawWorkerProfile(c.DrawWorkerProfile)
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
