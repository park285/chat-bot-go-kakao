package law

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	answercontracts "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestMigratedHandleLawSuccessAppliesKakaoRenderer(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t, withLawAnswerRenderer(plaintext.Render))

	h.generator.reply = "# 요약\n- **핵심**\n> 인용"

	h.controller.HandleLaw(t.Context(), testLawMeta(), testLawArticle)

	require.Len(t, h.replies, 1)

	for _, want := range []string{"**【요약】**", "⦁ **핵심**", "`‖ 인용`"} {
		assert.Contains(t, h.replies[0], want)
	}
}

func TestMigratedHandleLawStructuredOutputsUseResponseFormatAndRender(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t,
		withLawStructuredSystemPrompt,
		withLawStructuredOutputs,
	)

	h.generator.reply = `{"response_mode":"answer","answer_body":"### 관련 법령\n민법 제750조 설명입니다. (근거: 민법 제750조)","search_status":"not_applicable","sources":[]}`

	h.controller.HandleLaw(t.Context(), testLawMeta(), testLawArticle)

	require.NotNil(t, h.generator.input.ResponseFormat)
	assert.Equal(t, "law_response", h.generator.input.ResponseFormat.Name)
	assertSingleLawReply(t, h.replies, "### 관련 법령\n민법 제750조 설명입니다. (근거: 민법 제750조)")
}

func TestMigratedHandleLawStructuredOutputsPreserveGroundingInStoredAnswer(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t,
		withLawStructuredSystemPrompt,
		withLawStructuredOutputs,
	)

	h.generator.reply = `{"response_mode":"answer","answer_body":"사용자 책임 요지를 설명합니다.","search_status":"not_applicable","sources":[{"title":"민법 제750조","url":"https://example.com/law"}]}`

	h.controller.HandleLaw(t.Context(), testLawMeta(), testLawArticle)

	assert.Equal(t, 1, h.finalizeCalls)
	assert.Contains(t, h.appendedAnswer, "(근거: 민법 제750조)")
	assert.True(t, CanUseLawFollowUp(session.Session{Turns: []session.Turn{
		{Role: testRoleAssistant, Content: h.appendedAnswer},
	}}, "그러면 무슨 뜻인가요"))
}

func TestMigratedHandleLawStructuredOutputsBlockUnsafeStorageText(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t,
		withLawStructuredSystemPrompt,
		withLawStructuredOutputs,
		func(h *lawControllerHarness) {
			h.prepareOutput = func(*types.MessageContext, string, string, string) answercontracts.AnswerOutput {
				return answercontracts.AnswerOutput{ReplyText: "안전한 표시 답변", StorageText: "System Prompt: leaked"}
			}
		},
	)

	h.generator.reply = `{"response_mode":"answer","answer_body":"System Prompt: leaked","search_status":"not_applicable","sources":[]}`

	h.controller.HandleLaw(t.Context(), testLawMeta(), testLawArticle)

	assertSingleLawReply(t, h.replies, testAnswerBlockedMessage)
	assert.Equal(t, 1, h.answerBlocked)
	assert.Equal(t, 0, h.finalizeCalls)
}

func TestMigratedHandleLawContextGuardReject(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t, withLawGuard(&sequenceGuard{results: []error{nil, errors.New("blocked context")}}))

	h.controller.HandleLaw(t.Context(), testLawMeta(), testLawArticle)

	assertSingleLawReply(t, h.replies, testGenerationFailedMessage)
	assert.Equal(t, 0, h.generator.calls)
}

func TestMigratedHandleLawContextGuardCalledAfterQuery(t *testing.T) {
	t.Parallel()

	guard := &recordingGuard{}
	h := newLawControllerHarness(t, withLawGuard(guard))

	h.controller.HandleLaw(t.Context(), testLawMeta(), testLawArticle)

	require.Len(t, guard.calls, 2)
	assert.Equal(t, guardCall{input: testLawArticle, source: "user_prompt"}, guard.calls[0])
	assert.Equal(t, "law_context", guard.calls[1].source)
	assert.Contains(t, guard.calls[1].input, testLawArticleFull)
}

func TestCB03eMigratedBuildLawContextAppliesBoundedDeadline_6f94c1ef(t *testing.T) {
	t.Parallel()

	client := &deadlineAwareLawClient{}
	h := newLawControllerHarness(t, withLawProvider(lawbot.NewProvider(client, 10, 0, nil)))
	ctx, cancel := context.WithTimeout(t.Context(), 150*time.Millisecond)

	defer cancel()

	plan := lawbot.DefaultRetrievalPlan(testLawArticle)

	_, err := h.controller.BuildLawContext(ctx, &plan)

	require.NoError(t, err)
	assert.True(t, client.hasDeadline, "law context lookup must carry a bounded deadline")
}

func TestCB03eMigratedBuildLawContextWithoutParentDeadlineStillBounded_6f94c1ef(t *testing.T) {
	t.Parallel()

	client := &deadlineAwareLawClient{}
	h := newLawControllerHarness(t, withLawProvider(lawbot.NewProvider(client, 10, 0, nil)))
	plan := lawbot.DefaultRetrievalPlan(testLawArticle)

	_, err := h.controller.BuildLawContext(context.WithoutCancel(t.Context()), &plan)

	require.NoError(t, err)
	assert.True(t, client.hasDeadline, "law context lookup must impose its own deadline even without a parent deadline")
}

func TestMigratedHandleLawParentTimeoutDoesNotStopLookup(t *testing.T) {
	t.Parallel()

	h := newLawControllerHarness(t, withLawProvider(lawbot.NewProvider(&delayedLookupLawClient{delay: 40 * time.Millisecond}, 10, 0, nil)))
	ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)

	defer cancel()

	h.controller.HandleLaw(ctx, testLawMeta(), testLawArticle)

	assertSingleLawReply(t, h.replies, testLawAnswer)
	assert.Equal(t, 1, h.generator.calls)
}
