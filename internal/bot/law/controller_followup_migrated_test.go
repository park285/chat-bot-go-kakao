package law

import (
	"errors"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestMigratedHandleLawFollowUpRouteWithSession(t *testing.T) {
	t.Parallel()

	sess := &testLawSessionStore{session: session.Session{Turns: []session.Turn{
		{Role: testRoleUser, Content: testPrevQuestion},
		{Role: testRoleAssistant, Content: "### 관련 법령\n근로기준법 제27조 설명입니다. (근거: 근로기준법 제27조)"},
	}}}
	h := newLawControllerHarness(t, withLawKeywordPrompt("extract keywords"), withLawSessions(sess))

	h.generator.replies = []string{testFollowUp, "후속 답변입니다"}

	h.controller.HandleLaw(t.Context(), testLawMeta(), "그러면 이 조문은 무슨 뜻인가요")

	assert.Empty(t, h.lawClient.queries)
	assertSingleLawReply(t, h.replies, "후속 답변입니다")
	assert.Equal(t, 1, h.finalizeCalls)
	assert.Equal(t, "그러면 이 조문은 무슨 뜻인가요", h.appendedPrompt)
	assert.Equal(t, "후속 답변입니다", h.appendedAnswer)
	require.Len(t, h.generator.inputs, 2)
	require.Len(t, h.generator.inputs[1].Messages, 6)
	assert.Equal(t, messageRoleSystem, h.generator.inputs[1].Messages[0].Role)
	assert.Equal(t, messageRoleDeveloper, h.generator.inputs[1].Messages[1].Role)
	assert.Equal(t, messageRoleDeveloper, h.generator.inputs[1].Messages[2].Role)
	assert.Equal(t, "law followup developer", h.generator.inputs[1].Messages[2].Content)
}

func TestMigratedHandleLawFollowUpRouteEmptySessionFallsBack(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t, withLawKeywordPrompt("extract keywords"), withLawSessions(&testLawSessionStore{}))

	h.generator.replies = []string{testFollowUp, testLawAnswer}

	h.controller.HandleLaw(t.Context(), testLawMeta(), "민법 제750조 알려줘")

	require.Len(t, h.lawClient.queries, 1)
	assert.Equal(t, "민법 제750조 알려줘", h.lawClient.queries[0])
	assertSingleLawReply(t, h.replies, testLawAnswer)
}

func TestMigratedHandleLawSearchNoResultsFallsBackToFollowUp(t *testing.T) {
	t.Parallel()

	sess := &testLawSessionStore{session: session.Session{Turns: []session.Turn{
		{Role: testRoleUser, Content: "선거트럭 소음 관련 법령"},
		{Role: testRoleAssistant, Content: "### 관련 법령\n공직선거법 제91조 설명입니다. (근거: 공직선거법 제91조)"},
	}}}
	h := newLawControllerHarness(t,
		withLawKeywordPrompt("extract keywords"),
		withLawClient(&testLawClient{}),
		withLawSessions(sess),
	)

	h.generator.replies = []string{"SEARCH 선거 유세", "세션 기반 답변"}

	h.controller.HandleLaw(t.Context(), testLawMeta(), "그러면 이 조문은 무슨 뜻이야?")

	require.Len(t, h.lawClient.queries, 1)
	assert.Equal(t, "선거 유세", h.lawClient.queries[0])
	assertSingleLawReply(t, h.replies, "세션 기반 답변")
	assert.Equal(t, 1, h.finalizeCalls)
	assert.Equal(t, "그러면 이 조문은 무슨 뜻이야?", h.appendedPrompt)
	assert.Equal(t, "세션 기반 답변", h.appendedAnswer)
}

func TestMigratedHandleLawSearchErrorWithSessionDoesNotFallBack(t *testing.T) {
	t.Parallel()

	sess := &testLawSessionStore{session: session.Session{Turns: []session.Turn{
		{Role: testRoleUser, Content: testPrevQuestion},
		{Role: testRoleAssistant, Content: "이전 답변"},
	}}}
	h := newLawControllerHarness(t,
		withLawClient(&testLawClient{err: errors.New("api down")}),
		withLawSessions(sess),
	)

	h.controller.HandleLaw(t.Context(), testLawMeta(), testLawArticle)

	assertSingleLawReply(t, h.replies, testGenerationFailedMessage)
	assert.Equal(t, 0, h.finalizeCalls)
}

func TestMigratedHandleLawSessionAppendedOnSuccess(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t, withLawSessions(&testLawSessionStore{}))

	h.controller.HandleLaw(t.Context(), testLawMeta(), testLawArticle)

	assertSingleLawReply(t, h.replies, testLawAnswer)
	assert.Equal(t, 1, h.finalizeCalls)
	assert.Equal(t, testLawArticle, h.appendedPrompt)
	assert.Equal(t, testLawAnswer, h.appendedAnswer)
	assert.Equal(t, testUserID, h.appendedUser)
}

func TestMigratedHandleLawUsesManagedSessionKeysWhenActiveSessionExists(t *testing.T) {
	t.Parallel()

	sess := &testLawSessionStore{}
	h := newLawControllerHarness(t, withLawSessions(sess), func(h *lawControllerHarness) {
		h.activeSessionID = "SID-LAW-1"
	})

	h.controller.HandleLawCommand(t.Context(), testLawMeta(), parse.ParsedCommand{Prompt: testLawArticle})

	assertSingleLawReply(t, h.replies, testLawAnswer)
	assert.Equal(t, "SID-LAW-1", sess.loadRoom)
	assert.Empty(t, sess.loadThread)
	assert.Empty(t, sess.loadUser)
	assert.True(t, h.appendManaged)
	assert.Equal(t, "SID-LAW-1", h.appendSession)
	assert.Equal(t, testRoomID, h.appendRoom)
	assert.Equal(t, testUserID, h.appendedUser)
}

func TestMigratedHandleLawSearchRouteKeywordsUsedForSearch(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t, withLawKeywordPrompt("extract keywords"))

	h.generator.replies = []string{"SEARCH 민법 제750조", testLawAnswer}

	h.controller.HandleLaw(t.Context(), testLawMeta(), "불법행위 손해배상 관련 법령 찾아줘")

	require.Len(t, h.lawClient.queries, 1)
	assert.Equal(t, testLawArticle, h.lawClient.queries[0])
	require.Equal(t, 2, h.generator.calls)

	lastInput := h.generator.inputs[1]
	assert.Equal(t, "불법행위 손해배상 관련 법령 찾아줘", lastInput.Messages[3].Content)
	assertSingleLawReply(t, h.replies, testLawAnswer)
}

func TestMigratedHandleLawRoutingUsesFixedGPTModelAndTemperature(t *testing.T) {
	t.Parallel()

	temp := 0.6
	meta := testLawMeta()

	meta.SessionModel = "gemini-3.1-pro-preview"
	meta.SessionTemperature = &temp

	h := newLawControllerHarness(t, withLawKeywordPrompt("extract keywords"))

	h.generator.replies = []string{"SEARCH 민법 제750조", testLawAnswer}

	h.controller.HandleLaw(t.Context(), meta, "불법행위 손해배상 관련 법령 찾아줘")

	require.Len(t, h.generator.inputs, 2)
	assert.Equal(t, defaultLawCompletionModel, h.generator.inputs[0].Model)
	assert.Nil(t, h.generator.inputs[0].Temperature)
}

func TestMigratedHandleLawLegacySearchLineUsesSinglePlannedContextBuild(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t, withLawKeywordPrompt("extract keywords"))

	h.generator.replies = []string{"SEARCH 민법 불법행위", "종합 답변"}

	h.controller.HandleLaw(t.Context(), testLawMeta(), "피해를 입었는데")

	require.Len(t, h.lawClient.queries, 1)
	assert.Equal(t, "민법 불법행위", h.lawClient.queries[0])
	assertSingleLawReply(t, h.replies, "종합 답변")
}
