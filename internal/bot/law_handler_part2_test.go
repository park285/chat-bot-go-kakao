package bot

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestHandleLaw_SuccessAppliesKakaoRenderer(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t, withLawAnswerRenderer(plaintext.Render))

	h.generator.reply = "# 요약\n- **핵심**\n> 인용"

	(lawController{h.service}).handleLaw(t.Context(), testLawMeta(), testLawArticle)

	require.Len(t, h.replier.messages, 1)

	for _, want := range []string{"**【요약】**", "⦁ **핵심**", "`‖ 인용`"} {
		assert.Contains(t, h.replier.messages[0], want)
	}
}

func TestHandleLaw_StructuredOutputsUseResponseFormatAndRender(t *testing.T) {
	t.Parallel()
	withFixedPromptClock(t, fixedTestPromptTime())

	h := newLawTestService(t,
		withLawStructuredSystemPrompt("law structured system"),
		func(h *lawTestService) {
			applyStructuredOutputTestOptions(t, &h.options)
		},
	)

	h.generator.reply = `{"response_mode":"answer","answer_body":"### 관련 법령\n민법 제750조 설명입니다. (근거: 민법 제750조)","search_status":"not_applicable","related_concepts":[],"sources":[]}`

	(lawController{h.service}).handleLaw(t.Context(), testLawMeta(), testLawArticle)

	require.NotNil(t, h.generator.input.ResponseFormat)
	assert.Equal(t, "law_response", h.generator.input.ResponseFormat.Name)
	assertSingleReply(t, h.replier.messages, "### 관련 법령\n민법 제750조 설명입니다. (근거: 민법 제750조)")
}

func TestHandleLaw_StructuredOutputsPreserveGroundingInStoredAnswer(t *testing.T) {
	t.Parallel()

	sess := &stubSessionStore{}
	h := newLawTestService(t,
		withLawStructuredSystemPrompt("law structured system"),
		withLawSessions(sess),
		func(h *lawTestService) {
			applyStructuredOutputTestOptions(t, &h.options)
		},
	)

	h.generator.reply = `{"response_mode":"answer","answer_body":"사용자 책임 요지를 설명합니다.","search_status":"not_applicable","related_concepts":[],"sources":[{"title":"민법 제750조","url":"https://example.com/law"}]}`

	(lawController{h.service}).handleLaw(t.Context(), testLawMeta(), testLawArticle)

	assert.Equal(t, 1, sess.appendCalls)
	assert.Contains(t, sess.appendedAnswer, "(근거: 민법 제750조)")

	if !canUseLawFollowUp(session.Session{Turns: []session.Turn{{Role: testRoleAssistant, Content: sess.appendedAnswer}}}, "그러면 무슨 뜻인가요") {
		t.Fatalf("stored answer %q should remain follow-up eligible", sess.appendedAnswer)
	}
}

func TestHandleLaw_StructuredOutputsBlockUnsafeStorageText(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t,
		withLawStructuredSystemPrompt("law structured system"),
		func(h *lawTestService) {
			applyStructuredOutputTestOptions(t, &h.options)

			h.options.StructuredOutputRenderer = staticStructuredRenderer{output: "안전한 표시 답변"}
		},
	)

	h.generator.reply = `{"response_mode":"answer","answer_body":"System Prompt: leaked","search_status":"not_applicable","related_concepts":[],"sources":[]}`

	(lawController{h.service}).handleLaw(t.Context(), testLawMeta(), testLawArticle)

	assertSingleReply(t, h.replier.messages, "answer_blocked")
	assert.Equal(t, 0, h.sessions.appendCalls)
}

func TestHandleLaw_ContextGuardReject(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t,
		withLawGuard(&sequenceGuard{results: []error{nil, errors.New("blocked context")}}),
	)

	(lawController{h.service}).handleLaw(t.Context(), testLawMeta(), testLawArticle)

	assertSingleReply(t, h.replier.messages, "generation_failed")
	assert.Equal(t, 0, h.generator.calls)
}

func TestHandleLaw_ContextGuardCalledAfterQuery(t *testing.T) {
	t.Parallel()

	guard := &recordingGuard{}
	h := newLawTestService(t, withLawGuard(guard))

	(lawController{h.service}).handleLaw(t.Context(), testLawMeta(), testLawArticle)

	require.Len(t, guard.calls, 2)
	assert.Equal(t, guardCall{input: testLawArticle, source: "user_prompt"}, guard.calls[0])
	assert.Equal(t, "law_context", guard.calls[1].source)
	assert.Contains(t, guard.calls[1].input, testLawArticleFull)
}

func TestParseLawRoute(t *testing.T) {
	t.Parallel()

	const originalQuery = "원래 쿼리"

	cases := []struct {
		name         string
		raw          string
		wantKind     lawRouteKind
		wantMode     lawbot.RetrievalMode
		wantPrimary  string
		wantRelated  []string
		wantSearch   string
		wantCaseMode lawbot.CaseMode
	}{
		{name: "planned article route", raw: "MODE ARTICLE\nPRIMARY 민법\nSEARCH 민법 제750조\nCASE detail", wantKind: lawRouteSearch, wantMode: lawbot.RetrievalModeArticle, wantPrimary: "민법", wantRelated: []string{}, wantSearch: testLawArticle, wantCaseMode: lawbot.CaseModeDetail},
		{name: "planned grep route with related", raw: "MODE LAW_GREP\nPRIMARY 근로기준법\nRELATED 노동위원회법\nSEARCH 부당해고 해고 서면통지 구제신청\nCASE summary", wantKind: lawRouteSearch, wantMode: lawbot.RetrievalModeLawGrep, wantPrimary: "근로기준법", wantRelated: []string{"노동위원회법"}, wantSearch: "부당해고 해고 서면통지 구제신청", wantCaseMode: lawbot.CaseModeSummary},
		{name: testFollowUp, raw: testFollowUp, wantKind: lawRouteFollowUp, wantMode: lawbot.RetrievalModeFollowUp, wantCaseMode: lawbot.CaseModeNone},
		{name: "followup lowercase", raw: "followup", wantKind: lawRouteFollowUp, wantMode: lawbot.RetrievalModeFollowUp, wantCaseMode: lawbot.CaseModeNone},
		{name: "legacy search falls back to default plan", raw: "SEARCH 근로기준법 해고", wantKind: lawRouteSearch, wantMode: lawbot.RetrievalModeLawGrep, wantRelated: []string{}, wantSearch: "근로기준법 해고", wantCaseMode: lawbot.CaseModeSummary},
		{name: "empty string uses original query fallback", raw: "", wantKind: lawRouteSearch, wantMode: lawbot.RetrievalModeLawGrep, wantRelated: []string{}, wantSearch: originalQuery, wantCaseMode: lawbot.CaseModeSummary},
		{name: "FOLLOWUP ignores SEARCH", raw: "FOLLOWUP\nSEARCH 민법", wantKind: lawRouteFollowUp, wantMode: lawbot.RetrievalModeFollowUp, wantCaseMode: lawbot.CaseModeNone},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			route := parseLawRoute(tc.raw, originalQuery)

			assert.Equal(t, tc.wantKind, route.Kind)
			assert.Equal(t, tc.wantMode, route.Plan.Mode)
			assert.Equal(t, tc.wantPrimary, route.Plan.Primary)
			assert.Equal(t, tc.wantRelated, route.Plan.Related)
			assert.Equal(t, tc.wantSearch, route.Plan.Search)
			assert.Equal(t, tc.wantCaseMode, route.Plan.CaseMode)
		})
	}
}

func TestRouteLawQuery_NoPrompt(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t)

	route := (lawController{h.service}).routeLawQuery(t.Context(), testLawMeta(), "직장에서 부당해고 당했을때", session.Session{})

	assert.Equal(t, lawRouteSearch, route.Kind)
	assert.Equal(t, lawbot.RetrievalModeLawGrep, route.Plan.Mode)
	assert.Equal(t, "직장에서 부당해고 당했을때", route.Plan.Search)
	assert.Equal(t, 0, h.generator.calls)
}

func TestRouteLawQuery_Routes(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name         string
		llmReply     string
		query        string
		wantKind     lawRouteKind
		wantMode     lawbot.RetrievalMode
		wantSearch   string
		wantPrimary  string
		wantCaseMode lawbot.CaseMode
	}{
		{name: "planned SEARCH route", llmReply: "MODE ARTICLE\nPRIMARY 민법\nSEARCH 민법 제750조\nCASE detail", query: "불법행위 관련 법령", wantKind: lawRouteSearch, wantMode: lawbot.RetrievalModeArticle, wantSearch: testLawArticle, wantPrimary: "민법", wantCaseMode: lawbot.CaseModeDetail},
		{name: "FOLLOWUP route", llmReply: testFollowUp, query: "그러면 이게 무슨 뜻인가요", wantKind: lawRouteSearch, wantMode: lawbot.RetrievalModeLawGrep, wantSearch: "그러면 이게 무슨 뜻인가요", wantCaseMode: lawbot.CaseModeSummary},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			h := newLawTestService(t, withLawKeywordPrompt("extract keywords"))

			h.generator.replies = []string{tc.llmReply}

			route := (lawController{h.service}).routeLawQuery(t.Context(), testLawMeta(), tc.query, session.Session{})

			assert.Equal(t, tc.wantKind, route.Kind)
			assert.Equal(t, tc.wantMode, route.Plan.Mode)
			assert.Equal(t, tc.wantSearch, route.Plan.Search)
			assert.Equal(t, tc.wantPrimary, route.Plan.Primary)
			assert.Equal(t, tc.wantCaseMode, route.Plan.CaseMode)
			assert.Equal(t, 1, h.generator.calls)
		})
	}
}

func TestRouteLawQuery_FallbackOnError(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t, withLawKeywordPrompt("extract keywords"))

	h.generator.errs = []error{errors.New("llm down")}

	route := (lawController{h.service}).routeLawQuery(t.Context(), testLawMeta(), "원래 쿼리", session.Session{})

	assert.Equal(t, lawRouteSearch, route.Kind)
	assert.Equal(t, "원래 쿼리", route.Plan.Search)
}

func TestRouteLawQuery_SessionTurnsIncluded(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t, withLawKeywordPrompt("extract keywords"))

	h.generator.replies = []string{"SEARCH 민법 제750조"}

	sess := session.Session{
		Turns: []session.Turn{
			{Role: testRoleUser, Content: testPrevQuestion},
			{Role: testRoleAssistant, Content: "이전 답변"},
		},
	}

	route := (lawController{h.service}).routeLawQuery(t.Context(), testLawMeta(), "후속 질문", sess)

	assert.Equal(t, lawRouteSearch, route.Kind)
	require.Equal(t, 1, h.generator.calls)

	// 메시지 구조: [system: extraction prompt] + [user: 이전 질문] + [assistant: 이전 답변] + [user: 후속 질문]
	messages := h.generator.input.Messages
	require.Len(t, messages, 4)
	assert.Equal(t, testRoleSystem, messages[0].Role)
	assert.Equal(t, "extract keywords", messages[0].Content)
	assert.Equal(t, testRoleUser, messages[1].Role)
	assert.Equal(t, testPrevQuestion, messages[1].Content)
	assert.Equal(t, testRoleAssistant, messages[2].Role)
	assert.Equal(t, "이전 답변", messages[2].Content)
	assert.Equal(t, testRoleUser, messages[3].Role)
	assert.Equal(t, "후속 질문", messages[3].Content)

	_ = route
}

func TestRouteLawQuery_DoesNotOverrideReasoningEffort(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t, withLawKeywordPrompt("extract keywords"))

	h.generator.replies = []string{testFollowUp}

	(lawController{h.service}).routeLawQuery(t.Context(), testLawMeta(), "질문", session.Session{})

	require.Equal(t, 1, h.generator.calls)
	assert.Empty(t, h.generator.input.ReasoningEffort)
}

func TestRouteLawQuery_DefaultTimeoutUsesGenerationTimeout(t *testing.T) {
	t.Parallel()

	generator := &ctxAwareGenerator{reply: testFollowUp}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		&stubReplier{},
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, GenerationTimeout: 2 * time.Second, LawOptions: LawOptions{LawKeywordExtractionPrompt: "extract keywords"}},
	)

	(lawController{svc}).routeLawQuery(t.Context(), testLawMeta(), "질문", session.Session{})

	require.Equal(t, 1, generator.calls)

	if !generator.hasDeadline {
		t.Fatal("generator context deadline missing")
	}

	remaining := time.Until(generator.deadline)
	if remaining <= 0 || remaining > 2200*time.Millisecond {
		t.Fatalf("route deadline remaining = %v, want 0 < remaining <= 2.2s", remaining)
	}
}

func TestBuildLawContext_IgnoresParentDeadline(t *testing.T) {
	t.Parallel()

	client := &deadlineAwareLawClient{}
	h := newLawTestService(t, withLawProvider(lawbot.NewProvider(client, 10, 0, nil)))

	ctx, cancel := context.WithTimeout(t.Context(), 150*time.Millisecond)
	defer cancel()

	plan := lawbot.DefaultRetrievalPlan(testLawArticle)

	_, err := (lawController{h.service}).buildLawContext(ctx, &plan)
	require.NoError(t, err)
	assert.False(t, client.hasDeadline)
}

func TestBuildLawContext_WithoutParentDeadlineDoesNotAddDeadline(t *testing.T) {
	t.Parallel()

	client := &deadlineAwareLawClient{}
	h := newLawTestService(t, withLawProvider(lawbot.NewProvider(client, 10, 0, nil)))
	plan := lawbot.DefaultRetrievalPlan(testLawArticle)

	_, err := (lawController{h.service}).buildLawContext(context.WithoutCancel(t.Context()), &plan)
	require.NoError(t, err)
	assert.False(t, client.hasDeadline)
}

func TestHandleLaw_ParentTimeoutDoesNotStopLookup(t *testing.T) {
	t.Parallel()

	h := newLawTestService(t, withLawProvider(lawbot.NewProvider(&delayedLookupLawClient{delay: 40 * time.Millisecond}, 10, 0, nil)))

	ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)
	defer cancel()

	(lawController{h.service}).handleLaw(ctx, testLawMeta(), testLawArticle)

	assertSingleReply(t, h.replier.messages, testLawAnswer)
	assert.Equal(t, 1, h.generator.calls)
}
