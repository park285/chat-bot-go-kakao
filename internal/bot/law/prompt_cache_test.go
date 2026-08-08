package law

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func requireNoLawCacheBreakpoint(t *testing.T, messages []cliproxy.Message) {
	t.Helper()

	for index, message := range messages {
		if message.CacheBreakpoint {
			t.Fatalf("messages[%d].CacheBreakpoint = true, want explicit non-cacheable request", index)
		}
	}
}

func TestGenerateLawFollowUpAnswerRemainsNonCacheableBeforeSessionAndQuery(t *testing.T) {
	t.Parallel()

	const query = "그러면 이 조문은 무슨 뜻인가요"

	h := newLawControllerHarness(t,
		withLawSystemPrompt("law invariant"),
		withLawDeveloperPrompt("law developer"),
	)

	_, err := h.controller.generateLawFollowUpAnswer(t.Context(), testLawMeta(), query, session.Session{
		Turns: []session.Turn{{Role: messageRoleUser, Content: "이전 질문"}},
	})
	require.NoError(t, err)

	messages := h.generator.input.Messages
	require.Len(t, messages, 5)
	assert.Equal(t, "law followup developer", messages[2].Content)
	assert.Equal(t, testRoleUser, messages[3].Role)
	assert.Equal(t, "이전 질문", messages[3].Content)
	assert.Equal(t, testRoleUser, messages[4].Role)
	assert.Equal(t, query, messages[4].Content)
	requireNoLawCacheBreakpoint(t, messages)
}

func TestRouteLawQueryRemainsNonCacheableBeforeSessionAndQuery(t *testing.T) {
	t.Parallel()

	const query = "후속 질문"

	h := newLawControllerHarness(t, withLawKeywordPrompt("extract keywords"))

	h.generator.replies = []string{"SEARCH 민법"}

	route := h.controller.RouteLawQuery(t.Context(), testLawMeta(), query, session.Session{
		Turns: []session.Turn{{Role: messageRoleUser, Content: "이전 질문"}},
	})
	assert.Equal(t, RouteSearch, route.Kind)

	messages := h.generator.input.Messages
	require.Len(t, messages, 4)
	assert.Equal(t, "extract keywords", messages[1].Content)
	assert.Equal(t, testRoleUser, messages[2].Role)
	assert.Equal(t, "이전 질문", messages[2].Content)
	assert.Equal(t, testRoleUser, messages[3].Role)
	assert.Equal(t, query, messages[3].Content)
	requireNoLawCacheBreakpoint(t, messages)
}
