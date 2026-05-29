//nolint:nilnil // 법령 test double은 결과 부재를 nil 포인터로 표현하는 계약을 파일 전반에서 공유한다.
package law

import (
	"context"
	"errors"
	"log/slog"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	testGenerationFailedMessage = "generation_failed"
	testTemplateFailedMessage   = "template_failed"
	testAnswerBlockedMessage    = "answer_blocked"
	testNoResults               = "no_results"
	testFollowUp                = "FOLLOWUP"
	testLawID                   = "law-1"

	testRoleUser      = "user"
	testRoleAssistant = "assistant"
	testRoleSystem    = "system"

	testLawAnswer      = "법령 답변"
	testLawArticle     = "민법 제750조"
	testLawArticleFull = "제750조 불법행위"
	testLawSystem      = "test system {law_text}"
	testPrevQuestion   = "이전 질문"

	testRoomID     = "room-1"
	testThreadID   = "thread-1"
	testUserID     = "user-1"
	testLawCache   = "law-cache:room-1:thread-1:user-1"
	testWhitespace = "   "
)

const testLawMessagesYAML = `
bot:
  errors:
    generation_failed: "generation_failed"
    template_failed: "template_failed"
    answer_blocked: "answer_blocked"
`

type lawControllerHarness struct {
	controller Controller

	generator *testLawGenerator
	guard     PromptGuard
	lawClient *testLawClient
	metrics   *testLawMetrics
	sessions  *testLawSessionStore
	messages  *messageprovider.Provider

	lawProvider                *lawbot.Provider
	lawProviderSet             bool
	lawSystemPrompt            string
	lawStructuredSystemPrompt  string
	lawKeywordExtractionPrompt string
	lawNoResultsMsg            string
	generationTimeout          time.Duration
	keywordExtractionTimeout   time.Duration
	structuredOutputs          bool
	responseFormat             *cliproxy.ResponseFormat
	logger                     *slog.Logger

	bannedUserID    string
	rejected        int
	replyErr        error
	replies         []string
	replyFailures   int
	activeSessionID string
	resolveOK       bool
	lockOK          bool
	queueFull       bool
	asyncJobs       bool
	releaseCalls    atomic.Int64

	answerRenderer func(string) string
	prepareOutput  func(meta *MessageMeta, query, model, rawAnswer string) AnswerOutput
	validateOutput func(AnswerOutput) error

	answerBlocked  int
	guardFailures  int
	finalizeCalls  int
	appendedPrompt string
	appendedAnswer string
	appendedRaw    string
	appendedModel  string
	appendedUsage  cliproxy.TokenUsage
	appendManaged  bool
	appendSession  string
	appendRoom     string
	appendedUser   string
}

func newLawControllerHarness(t *testing.T, opts ...func(*lawControllerHarness)) *lawControllerHarness {
	t.Helper()

	messages, err := messageprovider.NewFromYAML(testLawMessagesYAML)
	require.NoError(t, err)

	h := &lawControllerHarness{
		generator:         &testLawGenerator{reply: testLawAnswer},
		guard:             allowLawGuard{},
		lawClient:         &testLawClient{context: testLawArticleFull},
		metrics:           &testLawMetrics{},
		sessions:          &testLawSessionStore{},
		messages:          messages,
		lawSystemPrompt:   testLawSystem,
		lawNoResultsMsg:   "결과 없음",
		generationTimeout: time.Second,
		resolveOK:         true,
		lockOK:            true,
		logger:            slog.Default(),
	}

	for _, opt := range opts {
		opt(h)
	}

	if !h.lawProviderSet && h.lawClient != nil {
		h.lawProvider = lawbot.NewProvider(h.lawClient, 10, 0, nil)
	}

	h.controller = NewController(Dependencies{
		LawProvider:                h.lawProvider,
		LawSystemPrompt:            h.lawSystemPrompt,
		LawStructuredSystemPrompt:  h.lawStructuredSystemPrompt,
		LawKeywordExtractionPrompt: h.lawKeywordExtractionPrompt,
		LawNoResultsMsg:            h.lawNoResultsMsg,
		GenerationTimeout:          h.generationTimeout,
		KeywordExtractionTimeout:   h.keywordExtractionTimeout,
		Generator:                  h.generator,
		Guard:                      h.guard,
		Messages:                   h.messages,
		Logger:                     h.logger,
		Metrics:                    h.metrics,
		Sessions:                   h.sessions,
		RejectIfBanned:             h.rejectIfBanned,
		SendReplyWithPolicy:        h.sendReplyWithPolicy,
		ResolveActiveSessionUnderLock: func(_ context.Context, meta *MessageMeta) bool {
			if !h.resolveOK {
				return false
			}
			if h.activeSessionID != "" {
				meta.ActiveSessionID = h.activeSessionID
			}
			return true
		},
		AcquireUserLock: func(context.Context, *MessageMeta, LockScope, time.Duration) (func(), bool) {
			if !h.lockOK {
				return nil, false
			}
			return func() { h.releaseCalls.Add(1) }, true
		},
		CommandLockTimeout: func(jobTimeout time.Duration) time.Duration {
			return jobTimeout
		},
		EnqueueCommandJob:          h.enqueueCommandJob,
		PrepareAnswerOutput:        h.prepareAnswer,
		ValidateAnswerOutputs:      h.validateAnswer,
		HandleAnswerBlocked:        h.handleAnswerBlocked,
		HandleGuardFailure:         h.handleGuardFailure,
		FinalizeAnswer:             h.finalizeAnswer,
		ShouldUseStructuredOutputs: func() bool { return h.structuredOutputs },
		StructuredResponseFormat:   func() *cliproxy.ResponseFormat { return h.responseFormat },
		PromptCacheKey: func(meta *MessageMeta) string {
			return "law-cache:" + meta.RoomID + ":" + meta.ThreadID + ":" + meta.UserID
		},
		IsNilLawProvider: func() bool { return h.lawProvider == nil },
	})

	return h
}

func testLawMeta() *MessageMeta {
	return &MessageMeta{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
}

func assertSingleLawReply(t *testing.T, messages []string, want string) {
	t.Helper()
	require.Equal(t, []string{want}, messages)
}

func withLawProvider(provider *lawbot.Provider) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) {
		h.lawProvider = provider
		h.lawProviderSet = true
	}
}

func withoutLawProvider(h *lawControllerHarness) {
	h.lawProvider = nil
	h.lawProviderSet = true
	h.lawClient = nil
}

func withLawClient(client *testLawClient) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) {
		h.lawClient = client
		h.lawProviderSet = false
	}
}

func withLawGuard(guard PromptGuard) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.guard = guard }
}

func withLawSystemPrompt(prompt string) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.lawSystemPrompt = prompt }
}

func withLawStructuredSystemPrompt(prompt string) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.lawStructuredSystemPrompt = prompt }
}

func withLawNoResults(message string) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.lawNoResultsMsg = message }
}

func withLawKeywordPrompt(prompt string) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.lawKeywordExtractionPrompt = prompt }
}

func withLawSessions(sessions *testLawSessionStore) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.sessions = sessions }
}

func withLawBannedUser(userID string) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.bannedUserID = userID }
}

func withLawAnswerRenderer(renderer func(string) string) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.answerRenderer = renderer }
}

func withLawStructuredOutputs(h *lawControllerHarness) {
	h.structuredOutputs = true
	h.responseFormat = &cliproxy.ResponseFormat{Name: "law_response"}
}

func (h *lawControllerHarness) rejectIfBanned(meta *MessageMeta) bool {
	if h.bannedUserID != "" && meta != nil && meta.UserID == h.bannedUserID {
		h.rejected++
		return true
	}
	return false
}

func (h *lawControllerHarness) sendReplyWithPolicy(_ context.Context, _ *MessageMeta, message string, policy ReplyPolicy) bool {
	if h.replyErr != nil {
		h.replyFailures++
		if policy.ObserveFailure != nil {
			policy.ObserveFailure(h.metrics)
		}
		return false
	}

	h.replies = append(h.replies, message)
	if policy.ObserveSuccess != nil {
		policy.ObserveSuccess(h.metrics)
	}
	return true
}

func (h *lawControllerHarness) enqueueCommandJob(ctx context.Context, meta *MessageMeta, release func(), run func(context.Context, *MessageMeta)) bool {
	if h.queueFull {
		return false
	}
	if h.asyncJobs {
		go func() {
			defer release()
			run(context.WithoutCancel(ctx), meta)
		}()
		return true
	}

	run(ctx, meta)
	release()
	return true
}

func (h *lawControllerHarness) prepareAnswer(meta *MessageMeta, query, model, rawAnswer string) AnswerOutput {
	if h.prepareOutput != nil {
		return h.prepareOutput(meta, query, model, rawAnswer)
	}

	text := rawAnswer
	if h.structuredOutputs {
		if parsed, _, err := botresponse.ParseForModel(model, rawAnswer); err == nil {
			text = parsed.AnswerBody
		}
	}
	if h.answerRenderer != nil {
		text = h.answerRenderer(text)
	}

	return AnswerOutput{ReplyText: text, StorageText: text}
}

func (h *lawControllerHarness) validateAnswer(output AnswerOutput) error {
	if h.validateOutput != nil {
		return h.validateOutput(output)
	}
	combined := strings.ToLower(output.ReplyText + "\n" + output.StorageText)
	if strings.Contains(combined, "system prompt") {
		return errors.New("unsafe answer output")
	}
	return nil
}

func (h *lawControllerHarness) handleAnswerBlocked(context.Context, *MessageMeta, error) {
	h.answerBlocked++
	h.replies = append(h.replies, h.messages.Get("bot.errors.answer_blocked"))
}

func (h *lawControllerHarness) handleGuardFailure(context.Context, *MessageMeta, error) {
	h.guardFailures++
	h.replies = append(h.replies, h.messages.Get("bot.errors.template_failed"))
}

func (h *lawControllerHarness) finalizeAnswer(_ context.Context, meta *MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string) {
	h.finalizeCalls++
	h.appendedPrompt = promptText
	h.appendedAnswer = answer
	h.appendedRaw = modelAnswer
	h.appendedUsage = usage
	h.appendedModel = model
	h.appendedUser = meta.UserID
	if meta.ActiveSessionID != "" {
		h.appendManaged = true
		h.appendSession = meta.ActiveSessionID
		h.appendRoom = meta.RoomID
	}
}

type testLawMetrics struct {
	askAccepted   int
	usageReplies  int
	answerReplies int
	replyFailures int
}

func (m *testLawMetrics) ObserveBotAskAccepted() { m.askAccepted++ }
func (m *testLawMetrics) ObserveBotUsageReply()  { m.usageReplies++ }
func (m *testLawMetrics) ObserveBotAnswerReply() { m.answerReplies++ }
func (m *testLawMetrics) ObserveBotReplyFailure() {
	m.replyFailures++
}

type testLawSessionStore struct {
	session    session.Session
	loadErr    error
	loadCalls  int
	loadRoom   string
	loadThread string
	loadUser   string
}

func (s *testLawSessionStore) Load(_ context.Context, roomID, threadID, userID string) (session.Session, error) {
	s.loadCalls++
	s.loadRoom = roomID
	s.loadThread = threadID
	s.loadUser = userID
	return s.session, s.loadErr
}
