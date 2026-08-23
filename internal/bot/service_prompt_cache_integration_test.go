package bot

import (
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	promptCacheSmokeModelEnv = "LLM_PROMPT_CACHE_SMOKE_MODEL"
	promptCacheSmokeRunEnv   = "RUN_LLM_PROMPT_CACHE_SMOKE"
)

func TestPromptCacheIntegrationReusesPrefixAcrossConversations(t *testing.T) {
	if !strings.EqualFold(strings.TrimSpace(envutil.String(promptCacheSmokeRunEnv, "")), "true") {
		t.Skip(promptCacheSmokeRunEnv + " is not true")
	}

	apiKey, err := envutil.StringOrSecretFile("CLIPROXY_API_KEY", "")
	require.NoError(t, err)

	baseURL := strings.TrimSpace(envutil.String("CLIPROXY_BASE_URL", ""))
	model := strings.TrimSpace(envutil.String(promptCacheSmokeModelEnv, ""))

	require.NotEmpty(t, baseURL)
	require.NotEmpty(t, apiKey)
	require.True(t, strings.HasPrefix(strings.ToLower(model), "gpt-5.6"), "model = %q, want GPT-5.6", model)

	firstMessages, secondMessages := composePromptCacheSmokeMessages(t)

	firstMeta := &types.MessageContext{
		RoomID:   "cache-smoke-room-a",
		ThreadID: "cache-smoke-thread-a",
		UserID:   "cache-smoke-user-a",
	}
	cacheKey := promptCacheKey(firstMeta)
	require.NotEmpty(t, cacheKey)

	secondMeta := &types.MessageContext{
		RoomID:   "cache-smoke-room-b",
		ThreadID: "cache-smoke-thread-b",
		UserID:   "cache-smoke-user-b",
	}
	require.NotEqual(t, firstMeta.RoomID, secondMeta.RoomID)
	require.Equal(t, cacheKey, promptCacheKey(secondMeta))

	client := cliproxy.NewClient(baseURL, strings.TrimSpace(apiKey), model, "none", 1, &cliproxy.ClientOptions{
		Provider:              "openai_responses",
		Timeout:               90 * time.Second,
		ResponseHeaderTimeout: 60 * time.Second,
	})

	first, err := client.Complete(t.Context(), &cliproxy.CompletionRequest{
		Messages:              firstMessages,
		CacheKey:              promptCacheKey(firstMeta),
		Model:                 model,
		DisableRetries:        true,
		DisableCircuitBreaker: true,
	})
	require.NoError(t, err)
	require.Zero(t, first.Usage.CachedInput)
	require.Positive(t, first.Usage.CacheWrite)

	second, err := client.Complete(t.Context(), &cliproxy.CompletionRequest{
		Messages:              secondMessages,
		CacheKey:              promptCacheKey(secondMeta),
		Model:                 model,
		DisableRetries:        true,
		DisableCircuitBreaker: true,
	})
	require.NoError(t, err)
	require.Positive(t, second.Usage.CachedInput)

	t.Logf(
		"result=PASS model=%s cache_key=%s first_input=%d first_cached=%d first_write=%d second_input=%d second_cached=%d second_write=%d",
		model,
		cacheKey,
		first.Usage.InputTokens,
		first.Usage.CachedInput,
		first.Usage.CacheWrite,
		second.Usage.InputTokens,
		second.Usage.CachedInput,
		second.Usage.CacheWrite,
	)
}

func composePromptCacheSmokeMessages(t *testing.T) ([]cliproxy.Message, []cliproxy.Message) {
	t.Helper()

	prompts, err := prompt.NewStoreFromYAML(`
bot:
  system: "Follow developer instructions."
  developer: "역할: 기본 테스트 봇이다.\n\n[[developer_shared]]\n\nAnswer accurately."
  final_output_rules: "Return exactly OK."
  time_context: "Current time: {currentTime}"
`)
	require.NoError(t, err)

	developerText, err := prompts.Static("bot.developer")
	require.NoError(t, err)

	defaultParts, err := persona.ParseDeveloperParts(developerText)
	require.NoError(t, err)

	stableSkill := fmt.Sprintf("Cache smoke run %d.\n\n", time.Now().UnixNano()) +
		"Installed skills\n\n" + strings.Repeat("Use the stable cache skill instruction. ", 800)
	firstMessages, err := promptcomposer.NewComposer(prompts, nil, allowGuard{}, nil).
		WithSkillDeveloper(stableSkill).
		Compose(session.Session{}, "Return OK.")
	require.NoError(t, err)

	secondMessages, err := promptcomposer.NewComposer(prompts, nil, allowGuard{}, nil).
		WithSkillDeveloper(stableSkill).
		WithPersonaDeveloper(persona.DeveloperParts{
			Identity: "역할: 다른 테스트 봇이다.",
			Shared:   defaultParts.Shared,
		}).
		Compose(session.Session{}, "Return OK.")
	require.NoError(t, err)

	return firstMessages, secondMessages
}
