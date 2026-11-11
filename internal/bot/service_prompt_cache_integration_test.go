package bot

import (
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/openaicompattest"
)

const (
	promptCacheSmokeModelEnv = "LLM_PROMPT_CACHE_SMOKE_MODEL"
	promptCacheSmokeRunEnv   = "RUN_LLM_PROMPT_CACHE_SMOKE"
)

func TestPromptCacheIntegrationReusesPrefixAcrossConversations(t *testing.T) {
	if !strings.EqualFold(strings.TrimSpace(envutil.String(promptCacheSmokeRunEnv, "")), "true") {
		t.Skip(promptCacheSmokeRunEnv + " is not true")
	}

	apiKey, err := envutil.StringOrSecretFile("OPENAI_API_KEY")
	require.NoError(t, err)

	baseURL := openaicompat.OpenAIBaseURL
	model := strings.TrimSpace(envutil.String(promptCacheSmokeModelEnv, ""))

	require.NotEmpty(t, baseURL)
	require.NotEmpty(t, apiKey)
	require.True(t, strings.HasPrefix(strings.ToLower(model), "gpt-5.6"), "model = %q, want GPT-5.6", model)

	firstMessages, secondMessages := composePromptCacheSmokeMessages(t)
	responseFormat := &ai.ResponseFormat{
		Name:   structuredBotResponseFormatName,
		Schema: testBotStructuredOutputSchema(t),
		Strict: true,
	}

	firstMeta := &types.MessageContext{
		RoomID:   "cache-smoke-room-a",
		ThreadID: "cache-smoke-thread-a",
		UserID:   "cache-smoke-user-a",
	}
	cacheKey := botanswer.PromptCacheKey(firstMeta)
	require.NotEmpty(t, cacheKey)

	secondMeta := &types.MessageContext{
		RoomID:   "cache-smoke-room-b",
		ThreadID: "cache-smoke-thread-b",
		UserID:   "cache-smoke-user-b",
	}
	require.NotEqual(t, firstMeta.RoomID, secondMeta.RoomID)
	require.Equal(t, cacheKey, botanswer.PromptCacheKey(secondMeta))

	client := openaicompattest.NewClient(t, baseURL, strings.TrimSpace(apiKey), model, "medium", &openaicompat.ClientOptions{
		Provider:              "openai_responses",
		Timeout:               90 * time.Second,
		ResponseHeaderTimeout: 60 * time.Second,
	})

	first := completePromptCacheSmoke(t, client, firstMessages, cacheKey, responseFormat)
	require.Zero(t, first.Usage.CachedInput)
	require.Positive(t, first.Usage.CacheWrite)

	second := completePromptCacheSmoke(t, client, secondMessages, botanswer.PromptCacheKey(secondMeta), responseFormat)

	t.Logf(
		"model=%s cache_key=%s first_input=%d first_cached=%d first_write=%d second_input=%d second_cached=%d second_write=%d",
		model,
		cacheKey,
		first.Usage.InputTokens,
		first.Usage.CachedInput,
		first.Usage.CacheWrite,
		second.Usage.InputTokens,
		second.Usage.CachedInput,
		second.Usage.CacheWrite,
	)
	require.Positive(t, second.Usage.CachedInput)
}

func completePromptCacheSmoke(t *testing.T, client *openaicompat.Client, messages []ai.Message, cacheKey string, responseFormat *ai.ResponseFormat) ai.CompletionResult {
	t.Helper()

	// 운영 생성 경로와 실제 출력 스키마를 함께 검증해 SDK 단독 smoke의 직렬화 사각지대를 막는다.
	result, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages:       messages,
		CacheKey:       cacheKey,
		ResponseFormat: responseFormat,
		AllowWebSearch: true,
		MaxToolCalls:   1,
		DisableRetries: true,
	})
	require.NoError(t, err)
	require.JSONEq(t, structuredAnswerPayload(t, "OK"), result.Text)

	return result
}

func composePromptCacheSmokeMessages(t *testing.T) ([]ai.Message, []ai.Message) {
	t.Helper()

	// 웹 검색 도구가 있는 요청은 짧은 공통 지침도 캐시될 수 있어 run 식별자를 첫 경계 앞에 둔다.
	prompts, err := prompt.NewStoreFromYAML(fmt.Sprintf(`
bot:
  system: "Cache smoke run %d. Follow developer instructions."
  final_output_rules: "Use the response schema. Set answer_body to OK, response_mode to answer, artifact to null, and sources to an empty array."
  structured:
    system: "Return only a JSON object that matches the structured response format required by the API."
    developer: "역할: 기본 테스트 봇이다.\n\n[[developer_shared]]\n\nAnswer accurately."
    time_context: "Current time: {currentTime}"
`, time.Now().UnixNano()))
	require.NoError(t, err)

	developerText, err := prompts.Static("bot.structured.developer")
	require.NoError(t, err)

	defaultParts, err := persona.ParseDeveloperParts(developerText)
	require.NoError(t, err)

	stableSkill := "Installed skills\n\n" + strings.Repeat("Use the stable cache skill instruction. ", 800)
	firstMessages, err := promptcomposer.NewStructuredComposer(prompts, allowGuard{}, nil).
		WithSkillDeveloper(stableSkill).
		Compose(session.Session{}, "Return OK.")
	require.NoError(t, err)

	secondMessages, err := promptcomposer.NewStructuredComposer(prompts, allowGuard{}, nil).
		WithSkillDeveloper(stableSkill).
		WithPersonaDeveloper(persona.DeveloperParts{
			Identity: "역할: 다른 테스트 봇이다.",
			Shared:   defaultParts.Shared,
		}).
		Compose(session.Session{}, "Return OK.")
	require.NoError(t, err)

	return firstMessages, secondMessages
}
