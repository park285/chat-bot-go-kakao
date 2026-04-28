package config

import (
	"errors"
	"fmt"
	"net/url"
	"os"
	"strconv"
	"strings"

	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	ima2MinImagePixels = 655_360
	ima2MaxImagePixels = 8_294_400
	ima2MaxImageSide   = 3_840
	ima2MaxImageRatio  = 3
)

type ima2ImageSize struct {
	width  int
	height int
}

func appendRequiredString(problems []string, value, message string) []string {
	if value == "" {
		return append(problems, message)
	}

	return problems
}

func appendMinInt(problems []string, value, minValue int, message string) []string {
	if value < minValue {
		return append(problems, message)
	}

	return problems
}

func appendPositiveDuration(problems []string, value int64, message string) []string {
	if value <= 0 {
		return append(problems, message)
	}

	return problems
}

func appendFloatRange(problems []string, value, minValue, maxValue float64, message string) []string {
	if value < minValue || value > maxValue {
		return append(problems, message)
	}

	return problems
}

func appendOptionalURL(problems []string, raw, message string) []string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return problems
	}

	if _, err := url.ParseRequestURI(trimmed); err != nil {
		return append(problems, message)
	}

	return problems
}

func appendRequiredHTTPURL(problems []string, raw, requiredMessage, invalidMessage string) []string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return append(problems, requiredMessage)
	}

	parsed, err := url.ParseRequestURI(trimmed)
	if err != nil || parsed.Scheme == "" || parsed.Host == "" {
		return append(problems, invalidMessage)
	}

	switch strings.ToLower(parsed.Scheme) {
	case "http", "https":
		return problems
	default:
		return append(problems, invalidMessage)
	}
}

func appendCLIProxyProvider(problems []string, raw string) []string {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "", "auto", "openai_responses", "google_chat_completions", "moonshot_chat_completions":
		return problems
	default:
		return append(problems, "CLIPROXY_PROVIDER must be empty, auto, openai_responses, google_chat_completions, or moonshot_chat_completions")
	}
}

func appendImageBackendProblems(problems, backends []string, ima2ServerURL, ima2ImageSize string) []string {
	ima2Configured := false

	for _, backend := range backends {
		switch strings.ToLower(strings.TrimSpace(backend)) {
		case ImageBackendIMA2:
			ima2Configured = true
		case ImageBackendCLIProxy, ImageBackendGeminiAPI, ImageBackendGeminiVertex:
		default:
			problems = append(problems, fmt.Sprintf("IMAGE_BACKENDS contains unknown backend %q; allowed values are ima2, cliproxy, gemini_api, gemini_vertex", backend))
		}
	}

	if ima2Configured {
		problems = appendRequiredHTTPURL(
			problems,
			ima2ServerURL,
			"IMA2_SERVER_URL is required when IMAGE_BACKENDS includes ima2",
			"IMA2_SERVER_URL must be an absolute http(s) URL when IMAGE_BACKENDS includes ima2",
		)
		problems = appendIMA2ImageSize(problems, ima2ImageSize)
	}

	return problems
}

func appendIMA2ImageSize(problems []string, raw string) []string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" || isValidIMA2ImageSize(trimmed) {
		return problems
	}

	return append(problems, "IMA2_IMAGE_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels when IMAGE_BACKENDS includes ima2")
}

func isValidIMA2ImageSize(size string) bool {
	if size == "auto" {
		return true
	}

	parsedSize, ok := parseIMA2ImageSize(size)
	if !ok {
		return false
	}

	return hasValidIMA2ImageSides(parsedSize) && hasValidIMA2ImagePixels(parsedSize)
}

func parseIMA2ImageSize(size string) (ima2ImageSize, bool) {
	widthText, heightText, ok := strings.Cut(size, "x")
	if !ok || strings.Contains(heightText, "x") {
		return ima2ImageSize{}, false
	}

	width, err := strconv.Atoi(widthText)
	if err != nil {
		return ima2ImageSize{}, false
	}

	height, err := strconv.Atoi(heightText)
	if err != nil {
		return ima2ImageSize{}, false
	}

	return ima2ImageSize{
		width:  width,
		height: height,
	}, true
}

func hasValidIMA2ImageSides(size ima2ImageSize) bool {
	if size.width <= 0 || size.height <= 0 {
		return false
	}

	if size.width%16 != 0 || size.height%16 != 0 {
		return false
	}

	longSide := size.width
	shortSide := size.height

	if size.height > size.width {
		longSide = size.height
		shortSide = size.width
	}

	return longSide <= ima2MaxImageSide && longSide <= shortSide*ima2MaxImageRatio
}

func hasValidIMA2ImagePixels(size ima2ImageSize) bool {
	pixels := int64(size.width) * int64(size.height)

	return pixels >= ima2MinImagePixels && pixels <= ima2MaxImagePixels
}

func appendExistingFileIfSet(problems []string, raw, message string) []string {
	if !hasExistingRegularFile(raw) {
		if strings.TrimSpace(raw) == "" {
			return problems
		}

		return append(problems, message)
	}

	return problems
}

func appendExistingDirIfSet(problems []string, raw, message string) []string {
	if !hasExistingDir(raw) {
		if strings.TrimSpace(raw) == "" {
			return problems
		}

		return append(problems, message)
	}

	return problems
}

func hasExistingRegularFile(raw string) bool {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return false
	}

	info, err := os.Stat(trimmed)

	return err == nil && info.Mode().IsRegular()
}

func hasExistingDir(raw string) bool {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return false
	}

	info, err := os.Stat(trimmed)

	return err == nil && info.IsDir()
}

func appendSessionModelAliasProblems(problems, models []string) []string {
	seen := make(map[string]string, len(models))

	for _, model := range models {
		canonical := strings.TrimSpace(model)
		if canonical == "" {
			continue
		}

		display := normalizeSessionUserFacingModelAlias(canonical)
		if display == "" {
			continue
		}

		if prev, ok := seen[display]; ok && !strings.EqualFold(prev, canonical) {
			return append(problems, fmt.Sprintf("SESSION_ALLOWED_MODELS has ambiguous user-facing model alias %q: %q vs %q", display, prev, canonical))
		}

		seen[display] = canonical
	}

	return problems
}

func normalizeSessionUserFacingModelAlias(model string) string {
	trimmed := strings.TrimSpace(model)
	replacer := strings.NewReplacer(".", "-", "_", "-", " ", "-", ":", "-")
	normalized := strings.ToLower(strings.TrimSpace(replacer.Replace(trimmed)))

	normalized = strings.Trim(normalized, "-")
	for strings.Contains(normalized, "--") {
		normalized = strings.ReplaceAll(normalized, "--", "-")
	}

	switch normalized {
	case "gpt-5-5", "gpt5-5", "gpt55", "5-5", "55":
		return "gpt-5-5"
	case "gpt-5-4", "gpt5-4", "gpt54", "5-4", "54":
		return "gpt-5-4"
	case "gpt-5-4-mini", "gpt5-4-mini", "gpt54mini", "5-4-mini", "54mini":
		return "gpt-5-4-mini"
	case "kimi-k2-6", "kimi-2-6", "kimi2-6", "kimi26", "k2-6", "k26", "kimi":
		return "kimi-2-6"
	}

	if strings.HasPrefix(normalized, "gemini-3-1-pro") || normalized == "재미니-3-1-프로" {
		return "gemini-3-1-pro"
	}

	return normalized
}

func (c *Config) Validate() error {
	if err := joinValidationProblems(
		c.validateShared(),
		c.validateBotSpecific(),
		c.validateMemorySpecific(),
	); err != nil {
		return fmt.Errorf("validate config: %w", err)
	}

	return nil
}

func (c *Config) ValidateBot() error {
	if err := joinValidationProblems(
		c.validateShared(),
		c.validateBotSpecific(),
	); err != nil {
		return fmt.Errorf("validate bot config: %w", err)
	}

	return nil
}

func (c *Config) ValidateMemory() error {
	if err := joinValidationProblems(
		c.validateShared(),
		c.validateMemorySpecific(),
	); err != nil {
		return fmt.Errorf("validate memory config: %w", err)
	}

	return nil
}

func joinValidationProblems(groups ...[]string) error {
	total := 0

	for _, group := range groups {
		total += len(group)
	}

	if total == 0 {
		return nil
	}

	problems := make([]string, 0, total)

	for _, group := range groups {
		problems = append(problems, group...)
	}

	return errors.New(strings.Join(problems, "; "))
}

func (c *Config) validateShared() []string {
	problems := make([]string, 0, 24)

	problems = append(problems, c.validateSharedBase()...)
	problems = append(problems, c.validateSharedAdmin()...)
	problems = append(problems, c.validateSharedCaptureStream()...)

	return problems
}

func (c *Config) validateSharedBase() []string {
	var problems []string

	problems = appendMinInt(problems, c.ServerPort, 1, "SERVER_PORT must be positive")
	if c.LogFormat != "" && c.LogFormat != "json" && c.LogFormat != "text" {
		problems = append(problems, "LOG_FORMAT must be json or text")
	}

	problems = appendRequiredString(problems, strings.TrimSpace(c.LogDir), "LOG_DIR must not be empty")

	problems = appendRequiredString(problems, strings.TrimSpace(c.LogFile), "LOG_FILE must not be empty")
	if c.OTelExporterEndpoint != "" && c.OTelServiceName == "" {
		problems = append(problems, "OTEL_SERVICE_NAME is required when OTEL_EXPORTER_OTLP_ENDPOINT is set")
	}

	problems = appendFloatRange(problems, c.OTelTraceSampleRatio, 0, 1, "OTEL_TRACE_SAMPLE_RATIO must be between 0 and 1")
	if c.ReadyCacheTTL < 0 {
		problems = append(problems, "READY_CACHE_TTL must be >= 0")
	}

	problems = appendPositiveDuration(problems, int64(c.HTTPReadHeaderTimeout), "HTTP_READ_HEADER_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.HTTPReadTimeout), "HTTP_READ_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.HTTPWriteTimeout), "HTTP_WRITE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.HTTPIdleTimeout), "HTTP_IDLE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.HTTPShutdownTimeout), "HTTP_SHUTDOWN_TIMEOUT must be > 0")

	problems = appendRequiredString(problems, c.ValkeyURL, "VALKEY_URL is required")

	problems = appendRequiredString(problems, c.PromptsPath, "PROMPTS_PATH is required")

	if c.GuardEnabled && c.GuardRulepacksDir == "" {
		problems = append(problems, "GUARD_RULEPACKS_DIR is required when guard is enabled")
	}

	return problems
}

func (c *Config) validateSharedAdmin() []string {
	var problems []string

	problems = appendAdminRequirementProblems(problems, c.AdminEnabled, c.AdminToken, len(c.AdminUserIDs))
	problems = appendAdminRoleProblems(problems, c.AdminUserIDs, c.AdminUserRoles)

	problems = appendMinInt(problems, c.AdminRateLimit, 1, "ADMIN_RATE_LIMIT must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.AdminRateWindow), "ADMIN_RATE_WINDOW must be > 0")
	problems = appendMinInt(problems, c.AdminAuditMaxEntries, 1, "ADMIN_AUDIT_MAX_ENTRIES must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.AdminAuditRetention), "ADMIN_AUDIT_RETENTION must be > 0")

	return problems
}

func appendAdminRequirementProblems(problems []string, enabled bool, token string, userIDCount int) []string {
	if !enabled {
		return problems
	}

	if token == "" {
		problems = append(problems, "ADMIN_TOKEN is required when ADMIN_ENABLED is true")
	}

	if userIDCount == 0 {
		problems = append(problems, "ADMIN_USER_IDS is required when ADMIN_ENABLED is true")
	}

	return problems
}

func appendAdminRoleProblems(problems, userIDs []string, roles map[string]string) []string {
	if len(roles) == 0 {
		return problems
	}

	allowed := make(map[string]struct{}, len(userIDs))
	for _, id := range userIDs {
		allowed[strings.TrimSpace(id)] = struct{}{}
	}

	for userID, role := range roles {
		problems = appendSingleAdminRoleProblem(problems, allowed, userID, role)
	}

	return problems
}

func appendSingleAdminRoleProblem(problems []string, allowed map[string]struct{}, userID, role string) []string {
	if userID == "" {
		return append(problems, "ADMIN_USER_ROLES contains an empty userId")
	}

	if !validAdminRole(role) {
		return append(problems, fmt.Sprintf("ADMIN_USER_ROLES[%s] must be one of viewer, operator, admin", userID))
	}

	if _, ok := allowed[userID]; !ok {
		return append(problems, fmt.Sprintf("ADMIN_USER_ROLES[%s] requires userId to be present in ADMIN_USER_IDS", userID))
	}

	return problems
}

func (c *Config) validateSharedCaptureStream() []string {
	var problems []string

	problems = appendRequiredString(problems, c.MemoryCaptureStreamKey, "MEMORY_CAPTURE_STREAM_KEY is required")

	return problems
}

func (c *Config) validateBotSpecific() []string {
	problems := make([]string, 0, 24)

	problems = append(problems, c.validateBotIris()...)
	problems = append(problems, c.validateBotImageBackends()...)
	problems = append(problems, c.validateBotImageQuota()...)
	problems = append(problems, c.validateBotCLIProxy()...)
	problems = append(problems, c.validateBotStructuredOutputs()...)
	problems = append(problems, c.validateBotMessagesAndSession()...)
	problems = append(problems, c.validateBotWebhookAndMemoryService()...)
	problems = append(problems, c.validateBotCaptureProducer()...)

	return problems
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

	problems = appendMinInt(problems, c.IrisMaxIdleConns, 1, "IRIS_MAX_IDLE_CONNS must be >= 1")

	problems = appendMinInt(problems, c.IrisMaxIdleConnsPerHost, 1, "IRIS_MAX_IDLE_CONNS_PER_HOST must be >= 1")
	if c.IrisMaxIdleConnsPerHost > c.IrisMaxIdleConns {
		problems = append(problems, "IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS")
	}

	problems = appendPositiveDuration(problems, int64(c.IrisIdleConnTimeout), "IRIS_IDLE_CONN_TIMEOUT must be > 0")

	return problems
}

func (c *Config) validateBotCLIProxy() []string {
	var problems []string

	problems = appendRequiredString(problems, c.CLIProxyAPIKey, "CLIPROXY_API_KEY is required")
	problems = appendRequiredString(problems, c.CLIProxyBaseURL, "CLIPROXY_BASE_URL is required")
	problems = appendRequiredString(problems, c.CLIProxyModel, "CHAT_MODEL is required")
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

func (c *Config) validateBotWebhookAndMemoryService() []string {
	var problems []string

	problems = appendMinInt(problems, c.WebhookWorkerCount, 1, "WEBHOOK_WORKER_COUNT must be >= 1")
	problems = appendMinInt(problems, c.WebhookQueueSize, 1, "WEBHOOK_QUEUE_SIZE must be >= 1")
	problems = appendMinInt(problems, c.DrawWorkers, 1, "DRAW_WORKERS must be >= 1")
	problems = appendMinInt(problems, c.DrawQueueSize, 1, "DRAW_QUEUE_SIZE must be >= 1")

	problems = appendPositiveDuration(problems, int64(c.WebhookEnqueueTimeout), "WEBHOOK_ENQUEUE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.WebhookHandlerTimeout), "WEBHOOK_HANDLER_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.WebhookDedupTTL), "WEBHOOK_DEDUP_TTL must be > 0")

	problems = appendPositiveDuration(problems, int64(c.WebhookDedupTimeout), "WEBHOOK_DEDUP_TIMEOUT must be > 0")
	if c.WebhookMaxBodyBytes < 1 {
		problems = append(problems, "WEBHOOK_MAX_BODY_BYTES must be >= 1")
	}

	if !c.LongTermMemoryEnabled {
		return problems
	}

	problems = appendRequiredString(problems, c.MemoryServiceBaseURL, "MEMORY_SERVICE_BASE_URL is required")
	problems = appendRequiredString(problems, c.MemoryServiceToken, "MEMORY_SERVICE_TOKEN is required")
	problems = appendPositiveDuration(problems, int64(c.MemoryServiceTimeout), "MEMORY_SERVICE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.MemoryServiceDialTimeout), "MEMORY_SERVICE_DIAL_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.MemoryServiceResponseHeaderTimeout), "MEMORY_SERVICE_RESPONSE_HEADER_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.MemoryServiceIdleConnTimeout), "MEMORY_SERVICE_IDLE_CONN_TIMEOUT must be > 0")
	problems = appendMinInt(problems, c.MemoryServiceMaxIdleConns, 1, "MEMORY_SERVICE_MAX_IDLE_CONNS must be >= 1")
	problems = appendMinInt(problems, c.MemoryServiceMaxIdleConnsPerHost, 1, "MEMORY_SERVICE_MAX_IDLE_CONNS_PER_HOST must be >= 1")

	if c.MemoryServiceMaxIdleConnsPerHost > c.MemoryServiceMaxIdleConns {
		problems = append(problems, "MEMORY_SERVICE_MAX_IDLE_CONNS_PER_HOST must be <= MEMORY_SERVICE_MAX_IDLE_CONNS")
	}

	return problems
}

func (c *Config) validateBotCaptureProducer() []string {
	var problems []string

	if !c.LongTermMemoryEnabled {
		return problems
	}

	problems = appendPositiveDuration(problems, int64(c.IndexingTimeout), "MEMORY_INDEX_TIMEOUT must be > 0")

	problems = appendMinInt(problems, c.MemoryIndexWorkers, 1, "MEMORY_INDEX_WORKERS must be >= 1")
	if c.MemoryIndexQueueSize < 0 {
		problems = append(problems, "MEMORY_INDEX_QUEUE_SIZE must be >= 0")
	}

	if c.MemoryIndexRateLimit < 0 {
		problems = append(problems, "MEMORY_INDEX_RATE_LIMIT must be >= 0")
	}

	problems = appendMinInt(problems, c.MemoryIndexRateBurst, 1, "MEMORY_INDEX_RATE_BURST must be >= 1")

	return problems
}

func (c *Config) validateMemorySpecific() []string {
	if !c.LongTermMemoryEnabled {
		return nil
	}

	problems := make([]string, 0, 24)

	problems = append(problems, c.validateMemoryServiceBoundary()...)
	problems = append(problems, c.validateMemoryGemini()...)
	problems = append(problems, c.validateMemoryDatabase()...)
	problems = append(problems, c.validateMemorySearch()...)
	problems = append(problems, c.validateMemoryCaptureConsumer()...)

	return problems
}

func (c *Config) validateMemoryServiceBoundary() []string {
	var problems []string

	problems = appendRequiredString(problems, c.MemoryServiceToken, "MEMORY_SERVICE_TOKEN is required")

	return problems
}

func (c *Config) validateMemoryGemini() []string {
	var problems []string

	problems = appendRequiredString(problems, c.GCPProject, "GCP_PROJECT is required")

	problems = appendRequiredString(problems, c.GeminiIndexModel, "MEMORY_INDEX_MODEL is required")
	if !strings.HasPrefix(strings.ToLower(c.GeminiEmbeddingModel), "gemini-embedding-2") {
		problems = append(problems, fmt.Sprintf("MEMORY_EMBED_MODEL must start with gemini-embedding-2, got %q", c.GeminiEmbeddingModel))
	}

	if c.GeminiEmbeddingDim < 128 || c.GeminiEmbeddingDim > 3072 {
		problems = append(problems, "MEMORY_EMBED_DIM must be between 128 and 3072")
	}

	return problems
}

func (c *Config) validateMemoryDatabase() []string {
	var problems []string

	problems = appendRequiredString(problems, c.DatabaseURL, "DATABASE_URL is required")

	problems = appendMinInt(problems, c.DatabaseMaxOpenConns, 1, "DATABASE_MAX_OPEN_CONNS must be >= 1")
	if c.DatabaseMaxIdleConns < 0 {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be >= 0")
	}

	if c.DatabaseMaxIdleConns > c.DatabaseMaxOpenConns {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be <= DATABASE_MAX_OPEN_CONNS")
	}

	problems = appendPositiveDuration(problems, int64(c.DatabaseConnMaxLifetime), "DATABASE_CONN_MAX_LIFETIME must be > 0")
	problems = appendPositiveDuration(problems, int64(c.DatabaseConnMaxIdleTime), "DATABASE_CONN_MAX_IDLE_TIME must be > 0")

	return problems
}

func (c *Config) validateMemorySearch() []string {
	var problems []string

	problems = appendMinInt(problems, c.MemoryTopK, 1, "MEMORY_TOP_K must be >= 1")

	problems = appendMinInt(problems, c.MemoryContextLimit, 1, "MEMORY_CONTEXT_LIMIT must be >= 1")
	if c.MemoryContextLimit > c.MemoryTopK {
		problems = append(problems, "MEMORY_CONTEXT_LIMIT must be <= MEMORY_TOP_K")
	}

	problems = appendFloatRange(problems, c.MemoryMinScore, -1, 1, "MEMORY_MIN_SCORE must be between -1 and 1")
	if c.MemoryScoreSemanticWeight < 0 {
		problems = append(problems, "MEMORY_SCORE_SEMANTIC_WEIGHT must be >= 0")
	}

	if c.MemoryScoreImportanceWeight < 0 {
		problems = append(problems, "MEMORY_SCORE_IMPORTANCE_WEIGHT must be >= 0")
	}

	if c.MemoryScoreFreshnessWeight < 0 {
		problems = append(problems, "MEMORY_SCORE_FRESHNESS_WEIGHT must be >= 0")
	}

	if c.MemoryScoreSemanticWeight+c.MemoryScoreImportanceWeight+c.MemoryScoreFreshnessWeight <= 0 {
		problems = append(problems, "memory score weights must sum to > 0")
	}

	problems = appendPositiveDuration(problems, int64(c.MemoryFreshnessHalfLife), "MEMORY_FRESHNESS_HALF_LIFE must be > 0")
	problems = appendMinInt(problems, c.MemorySearchCandidateMultiplier, 1, "MEMORY_SEARCH_CANDIDATE_MULTIPLIER must be >= 1")

	problems = appendMinInt(problems, c.MemoryHNSWEFSearch, 1, "MEMORY_HNSW_EF_SEARCH must be >= 1")
	if !validHNSWIterativeScanMode(c.MemoryHNSWIterativeScan) {
		problems = append(problems, "MEMORY_HNSW_ITERATIVE_SCAN must be empty, off, strict_order, or relaxed_order")
	}

	return problems
}

func (c *Config) validateMemoryCaptureConsumer() []string {
	var problems []string

	problems = appendRequiredString(problems, c.MemoryCaptureDLQStreamKey, "MEMORY_CAPTURE_DLQ_STREAM_KEY is required")
	problems = appendRequiredString(problems, c.MemoryCaptureConsumerGroup, "MEMORY_CAPTURE_CONSUMER_GROUP is required")
	problems = appendMinInt(problems, c.MemoryCaptureConsumerCount, 1, "MEMORY_CAPTURE_CONSUMER_COUNT must be >= 1")
	problems = appendMinInt(problems, c.MemoryCaptureMaxRetries, 1, "MEMORY_CAPTURE_MAX_RETRIES must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.MemoryCaptureClaimIdle), "MEMORY_CAPTURE_CLAIM_IDLE must be > 0")

	return problems
}
