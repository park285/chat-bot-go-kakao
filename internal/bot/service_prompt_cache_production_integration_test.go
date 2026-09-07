package bot

import (
	"context"
	"log/slog"
	"path/filepath"
	"runtime"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	productionPromptCacheQuestion      = "답변 본문에는 OK만 짧게 써 주세요."
	productionPromptCacheFirstContext  = "first session context"
	productionPromptCacheSecondContext = "second session context"
)

type productionPromptCacheAssets struct {
	prompts        *prompt.Store
	userTemplates  *prompt.UserTemplateStore
	guard          *promptguard.Guard
	skillDeveloper string
	firstPersona   persona.DeveloperParts
	secondPersona  persona.DeveloperParts
	botSchema      map[string]any
}

type productionPromptCacheSmokeConfig struct {
	baseURL string
	apiKey  string
	model   string
}

func TestPromptCacheIntegrationReusesProductionPrefix(t *testing.T) {
	if !strings.EqualFold(strings.TrimSpace(envutil.String(promptCacheSmokeRunEnv, "")), "true") {
		t.Skip(promptCacheSmokeRunEnv + " is not true")
	}

	smokeConfig := loadProductionPromptCacheSmokeConfig(t)

	assets := loadProductionPromptCacheAssets(t)
	firstMessages, secondMessages := productionPromptCacheMessages(t, assets)
	assertProductionPromptCacheMessages(t, assets, firstMessages, secondMessages)

	firstMeta := &types.MessageContext{
		RoomID:   "prompt-cache-production-smoke-room-a",
		ThreadID: "prompt-cache-production-smoke-thread-a",
		UserID:   "prompt-cache-production-smoke-user-a",
	}
	secondMeta := &types.MessageContext{
		RoomID:   "prompt-cache-production-smoke-room-b",
		ThreadID: "prompt-cache-production-smoke-thread-b",
		UserID:   "prompt-cache-production-smoke-user-b",
	}

	cacheKey := promptCacheKey(firstMeta)
	if cacheKey == "" || cacheKey != promptCacheKey(secondMeta) {
		t.Fatal("synthetic conversations must use one shared prompt cache key")
	}

	if strings.Contains(cacheKey, firstMeta.RoomID) || strings.Contains(cacheKey, secondMeta.RoomID) ||
		strings.Contains(cacheKey, firstMeta.UserID) || strings.Contains(cacheKey, secondMeta.UserID) {
		t.Fatal("prompt cache key must not contain conversation identifiers")
	}

	client := cliproxy.NewClient(smokeConfig.baseURL, strings.TrimSpace(smokeConfig.apiKey), smokeConfig.model, "medium", 1, &cliproxy.ClientOptions{
		Provider:              "openai_responses",
		Timeout:               90 * time.Second,
		ResponseHeaderTimeout: 90 * time.Second,
		BreakerEnabled:        false,
	})
	responseFormat := &cliproxy.ResponseFormat{
		Name:   structuredBotResponseFormatName,
		Schema: assets.botSchema,
		Strict: true,
	}

	overallContext, cancelOverall := context.WithTimeout(t.Context(), 3*time.Minute)
	defer cancelOverall()

	first, second := runProductionPromptCacheCalls(overallContext, t, client, firstMessages, secondMessages, cacheKey, responseFormat)
	assertProductionPromptCacheOK(t, smokeConfig.model, first)
	assertProductionPromptCacheOK(t, smokeConfig.model, second)
	assertProductionPromptCacheUsage(t, first, second)
}

func loadProductionPromptCacheSmokeConfig(t *testing.T) productionPromptCacheSmokeConfig {
	t.Helper()

	apiKey, err := envutil.StringOrSecretFile("CLIPROXY_API_KEY", "")
	if err != nil {
		t.Fatalf("load CLIProxy API key: %v", err)
	}

	config := productionPromptCacheSmokeConfig{
		baseURL: strings.TrimSpace(envutil.String("CLIPROXY_BASE_URL", "")),
		apiKey:  strings.TrimSpace(apiKey),
		model:   strings.TrimSpace(envutil.String(promptCacheSmokeModelEnv, "")),
	}

	if config.baseURL == "" || config.apiKey == "" || config.model == "" {
		t.Fatal("CLIPROXY_BASE_URL, CLIPROXY_API_KEY (or CLIPROXY_API_KEY_FILE), and LLM_PROMPT_CACHE_SMOKE_MODEL are required")
	}

	if !strings.HasPrefix(strings.ToLower(config.model), "gpt-5.6") {
		t.Fatal("LLM_PROMPT_CACHE_SMOKE_MODEL must select a GPT-5.6 model for explicit prompt caching")
	}

	return config
}

func TestProductionPromptCacheComposerKeepsDynamicContextAfterStablePrefix(t *testing.T) {
	assets := loadProductionPromptCacheAssets(t)
	firstMessages, secondMessages := productionPromptCacheMessages(t, assets)

	assertProductionPromptCacheMessages(t, assets, firstMessages, secondMessages)
}

func loadProductionPromptCacheAssets(t *testing.T) productionPromptCacheAssets {
	t.Helper()

	root := productionPromptCacheRepoRoot(t)
	promptStore := loadProductionPromptStore(t, root)
	firstPersona, secondPersona := loadProductionPersonaParts(t, root, promptStore)

	return productionPromptCacheAssets{
		prompts:        promptStore,
		userTemplates:  loadProductionUserTemplates(t, root),
		guard:          loadProductionPromptGuard(t),
		skillDeveloper: loadProductionSkillDeveloper(t, root),
		firstPersona:   firstPersona,
		secondPersona:  secondPersona,
		botSchema:      loadProductionBotSchema(t, root),
	}
}

func loadProductionPromptStore(t *testing.T, root string) *prompt.Store {
	t.Helper()

	store, err := prompt.NewStoreFromPath(filepath.Join(root, "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("load production prompts: %v", err)
	}

	return store
}

func loadProductionUserTemplates(t *testing.T, root string) *prompt.UserTemplateStore {
	t.Helper()

	store, err := prompt.NewUserTemplateStore(filepath.Join(root, "configs", "user_templates"))
	if err != nil {
		t.Fatalf("load production user templates: %v", err)
	}

	for _, name := range []string{"standard", "long_context"} {
		if _, loadErr := store.Load(name); loadErr != nil {
			t.Fatalf("load production user template: %v", loadErr)
		}
	}

	return store
}

func loadProductionSkillDeveloper(t *testing.T, root string) string {
	t.Helper()

	registry, err := skill.LoadDir(filepath.Join(root, "configs", "skills"))
	if err != nil {
		t.Fatalf("load production skill registry: %v", err)
	}

	return registry.DeveloperPrompt()
}

func loadProductionPersonaParts(t *testing.T, root string, promptStore *prompt.Store) (persona.DeveloperParts, persona.DeveloperParts) {
	t.Helper()

	personaStore, err := prompt.NewStoreFromPath(filepath.Join(root, "configs", "personas.yml"))
	if err != nil {
		t.Fatalf("load production personas: %v", err)
	}

	defaultDeveloper, err := promptStore.Static("bot.developer")
	if err != nil {
		t.Fatalf("load default developer prompt: %v", err)
	}

	structuredDeveloper, err := promptStore.Static("bot.structured.developer")
	if err != nil {
		t.Fatalf("load structured developer prompt: %v", err)
	}

	personaRegistry, err := persona.NewRegistry(personaStore, defaultDeveloper, structuredDeveloper)
	if err != nil {
		t.Fatalf("build production persona registry: %v", err)
	}

	firstPersona, ok := personaRegistry.StructuredDeveloper("sosuke")
	if !ok {
		t.Fatal("production persona registry has no sosuke persona")
	}

	secondPersona, ok := personaRegistry.StructuredDeveloper("miku")
	if !ok {
		t.Fatal("production persona registry has no miku persona")
	}

	if firstPersona == secondPersona {
		t.Fatal("production persona registry returned identical persona snapshots")
	}

	return firstPersona, secondPersona
}

func loadProductionBotSchema(t *testing.T, root string) map[string]any {
	t.Helper()

	store, err := prompt.NewSchemaStoreFromDir(filepath.Join(root, "configs", "schemas"))
	if err != nil {
		t.Fatalf("load production response schema store: %v", err)
	}

	schema, err := store.Load("bot")
	if err != nil {
		t.Fatalf("load production bot response schema: %v", err)
	}

	return schema
}

func loadProductionPromptGuard(t *testing.T) *promptguard.Guard {
	t.Helper()

	guard, err := promptguard.NewGuard(promptguard.Config{
		Enabled:             true,
		UseEmbeddedDefaults: true,
		CacheMaxSize:        1000,
		CacheTTL:            time.Hour,
	}, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatalf("build production prompt guard: %v", err)
	}

	return guard
}

func productionPromptCacheRepoRoot(t *testing.T) string {
	t.Helper()

	_, filename, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("locate production prompt cache integration test")
	}

	return filepath.Clean(filepath.Join(filepath.Dir(filename), "..", ".."))
}

func productionPromptCacheMessages(t *testing.T, assets productionPromptCacheAssets) ([]cliproxy.Message, []cliproxy.Message) {
	t.Helper()

	first, err := newProductionPromptCacheComposer(assets, assets.firstPersona, time.Date(2026, time.September, 7, 12, 1, 0, 0, types.KSTZone)).Compose(
		session.Session{Summary: productionPromptCacheFirstContext},
		productionPromptCacheQuestion,
	)
	if err != nil {
		t.Fatalf("compose first production prompt: %v", err)
	}

	second, err := newProductionPromptCacheComposer(assets, assets.secondPersona, time.Date(2026, time.September, 7, 12, 2, 0, 0, types.KSTZone)).Compose(
		session.Session{Summary: productionPromptCacheSecondContext},
		productionPromptCacheQuestion,
	)
	if err != nil {
		t.Fatalf("compose second production prompt: %v", err)
	}

	return first, second
}

func newProductionPromptCacheComposer(
	assets productionPromptCacheAssets,
	personaDeveloper persona.DeveloperParts,
	currentTime time.Time,
) *promptcomposer.Composer {
	return promptcomposer.NewStructuredComposer(assets.prompts, assets.userTemplates, assets.guard, slog.New(slog.DiscardHandler)).
		WithClock(func() time.Time { return currentTime }).
		WithSkillDeveloper(assets.skillDeveloper).
		WithPersonaDeveloper(personaDeveloper)
}

func assertProductionPromptCacheMessages(t *testing.T, assets productionPromptCacheAssets, first, second []cliproxy.Message) {
	t.Helper()

	assertProductionPromptCachePrefixes(t, assets, first, second)
	assertProductionPromptCacheVariations(t, assets, first, second)
}

func assertProductionPromptCachePrefixes(t *testing.T, assets productionPromptCacheAssets, first, second []cliproxy.Message) {
	t.Helper()

	firstBreakpoint := slices.IndexFunc(first, func(message cliproxy.Message) bool { return message.CacheBreakpoint })
	secondBreakpoint := slices.IndexFunc(second, func(message cliproxy.Message) bool { return message.CacheBreakpoint })

	if firstBreakpoint < 0 || secondBreakpoint < 0 || firstBreakpoint != secondBreakpoint {
		t.Fatal("production prompts must expose the same first cache breakpoint")
	}

	if !slices.Equal(first[:firstBreakpoint+1], second[:secondBreakpoint+1]) {
		t.Fatal("production shared prefix changed between composed conversations")
	}

	firstPersonaIndex := productionPromptCacheMessageIndex(first, assets.firstPersona.Identity)
	secondPersonaIndex := productionPromptCacheMessageIndex(second, assets.secondPersona.Identity)

	if firstPersonaIndex <= firstBreakpoint || secondPersonaIndex <= secondBreakpoint || firstPersonaIndex != secondPersonaIndex {
		t.Fatal("production persona must follow the shared prompt and skill prefix")
	}

	if !slices.Equal(first[:firstPersonaIndex], second[:secondPersonaIndex]) {
		t.Fatal("production prompt and skill prefix changed before the persona boundary")
	}
}

func assertProductionPromptCacheVariations(t *testing.T, assets productionPromptCacheAssets, first, second []cliproxy.Message) {
	t.Helper()

	if strings.TrimSpace(assets.skillDeveloper) != "" {
		if !hasProductionPromptCacheMessage(first, assets.skillDeveloper) || !hasProductionPromptCacheMessage(second, assets.skillDeveloper) {
			t.Fatal("production skill snapshot was not included in both prompts")
		}
	}

	if !hasProductionPromptCacheMessage(first, assets.firstPersona.Identity) || !hasProductionPromptCacheMessage(second, assets.secondPersona.Identity) {
		t.Fatal("production persona identities were not included in their respective prompts")
	}

	firstTime, firstTimeOK := productionPromptCacheMessageContaining(first, "Private KST time context:")
	secondTime, secondTimeOK := productionPromptCacheMessageContaining(second, "Private KST time context:")

	if !firstTimeOK || !secondTimeOK || firstTime == secondTime {
		t.Fatal("production time context must remain after the shared prefix and vary by call")
	}

	if first[len(first)-1].Content != productionPromptCacheQuestion || second[len(second)-1].Content != productionPromptCacheQuestion {
		t.Fatal("production cache smoke prompts must end with the bounded OK question")
	}

	if !hasProductionPromptCacheMessage(first, productionPromptCacheFirstContext) ||
		!hasProductionPromptCacheMessage(second, productionPromptCacheSecondContext) {
		t.Fatal("synthetic user context was not varied between prompts")
	}
}

func hasProductionPromptCacheMessage(messages []cliproxy.Message, content string) bool {
	_, ok := productionPromptCacheMessageContaining(messages, content)

	return ok
}

func productionPromptCacheMessageIndex(messages []cliproxy.Message, content string) int {
	for index, message := range messages {
		if message.Content == content {
			return index
		}
	}

	return -1
}

func productionPromptCacheMessageContaining(messages []cliproxy.Message, marker string) (string, bool) {
	for _, message := range messages {
		if strings.Contains(message.Content, marker) {
			return message.Content, true
		}
	}

	return "", false
}

func runProductionPromptCacheCalls(
	parent context.Context,
	t *testing.T,
	client *cliproxy.Client,
	firstMessages, secondMessages []cliproxy.Message,
	cacheKey string,
	responseFormat *cliproxy.ResponseFormat,
) (cliproxy.CompletionResult, cliproxy.CompletionResult) {
	t.Helper()

	first := completeProductionPromptCacheCall(parent, t, client, firstMessages, cacheKey, responseFormat)
	second := completeProductionPromptCacheCall(parent, t, client, secondMessages, cacheKey, responseFormat)

	return first, second
}

func completeProductionPromptCacheCall(
	parent context.Context,
	t *testing.T,
	client *cliproxy.Client,
	messages []cliproxy.Message,
	cacheKey string,
	responseFormat *cliproxy.ResponseFormat,
) cliproxy.CompletionResult {
	t.Helper()

	requestContext, cancel := context.WithTimeout(parent, 90*time.Second)
	defer cancel()

	result, err := client.CompleteStream(requestContext, &cliproxy.CompletionRequest{
		Messages:              messages,
		CacheKey:              cacheKey,
		AllowWebSearch:        true,
		DisableRetries:        true,
		DisableCircuitBreaker: true,
		ResponseFormat:        responseFormat,
	}, nil)
	if err != nil {
		t.Fatalf("complete production prompt cache request: %v", err)
	}

	return result
}

func assertProductionPromptCacheUsage(t *testing.T, first, second cliproxy.CompletionResult) {
	t.Helper()

	// 실행별 첫 요청 상태는 보장되지 않으므로 cold-start 가정은 두지 않는다.
	t.Logf(
		"prompt_cache_usage first_input_tokens=%d first_cached_input_tokens=%d first_cache_write_tokens=%d second_input_tokens=%d second_cached_input_tokens=%d second_cache_write_tokens=%d",
		first.Usage.InputTokens,
		first.Usage.CachedInput,
		first.Usage.CacheWrite,
		second.Usage.InputTokens,
		second.Usage.CachedInput,
		second.Usage.CacheWrite,
	)

	if second.Usage.CachedInput <= 0 {
		t.Fatal("second production-prefix request did not report cached input tokens")
	}
}

func assertProductionPromptCacheOK(t *testing.T, model string, result cliproxy.CompletionResult) {
	t.Helper()

	parsed, metadata, err := botresponse.ParseForModel(model, result.Text)
	if err != nil {
		t.Fatalf("parse production structured response: %v", err)
	}

	if metadata.UsedFallback {
		t.Fatal("production structured response required JSON fallback parsing")
	}

	if parsed.ResponseMode != botresponse.ModeAnswer || parsed.AnswerBody != "OK" {
		t.Fatal("production structured response did not contain answer_body OK")
	}
}
