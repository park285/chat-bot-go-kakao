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

	answercontracts "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const testLawMessagesYAML = `
bot:
  errors:
    generation_failed: "generation_failed"
    queue_full: "queue_full"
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
	lawDeveloperPrompt         string
	lawStructuredSystemPrompt  string
	lawKeywordSystemPrompt     string
	lawKeywordExtractionPrompt string
	lawFollowUpDeveloperPrompt string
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
	prepareOutput  func(meta *types.MessageContext, query, model, rawAnswer string) answercontracts.AnswerOutput
	validateOutput func(answercontracts.AnswerOutput) error

	answerBlocked  int
	guardFailures  int
	finalizeCalls  int
	appendedPrompt string
	appendedAnswer string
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
		generator:                  &testLawGenerator{reply: testLawAnswer},
		guard:                      allowLawGuard{},
		lawClient:                  &testLawClient{context: testLawArticleFull},
		metrics:                    &testLawMetrics{},
		sessions:                   &testLawSessionStore{},
		messages:                   messages,
		lawSystemPrompt:            testLawSystem,
		lawDeveloperPrompt:         "law developer",
		lawKeywordSystemPrompt:     "law keyword invariant",
		lawFollowUpDeveloperPrompt: "law followup developer",
		lawNoResultsMsg:            "결과 없음",
		generationTimeout:          time.Second,
		resolveOK:                  true,
		lockOK:                     true,
		logger:                     slog.Default(),
	}

	for _, opt := range opts {
		opt(h)
	}

	if !h.lawProviderSet && h.lawClient != nil {
		h.lawProvider = lawbot.NewProvider(h.lawClient, 10, 0, nil)
	}

	h.controller = Controller{Deps: Deps{
		Runtime:                    lawRuntimeStub{h},
		LawProvider:                h.lawProvider,
		LawSystemPrompt:            h.lawSystemPrompt,
		LawDeveloperPrompt:         h.lawDeveloperPrompt,
		LawStructuredSystemPrompt:  h.lawStructuredSystemPrompt,
		LawKeywordSystemPrompt:     h.lawKeywordSystemPrompt,
		LawKeywordExtractionPrompt: h.lawKeywordExtractionPrompt,
		LawFollowUpDeveloperPrompt: h.lawFollowUpDeveloperPrompt,
		LawNoResultsMsg:            h.lawNoResultsMsg,
		GenerationTimeout:          h.generationTimeout,
		KeywordExtractionTimeout:   h.keywordExtractionTimeout,
		Generator:                  h.generator,
		Guard:                      h.guard,
		Messages:                   h.messages,
		Logger:                     h.logger,
		Metrics:                    h.metrics,
		Sessions:                   h.sessions,
		ChatModel:                  defaultLawCompletionModel,
	}}

	return h
}

func testLawMeta() *types.MessageContext {
	return &types.MessageContext{RoomID: testRoomID, ThreadID: testThreadID, UserID: testUserID}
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

func withLawDeveloperPrompt(prompt string) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.lawDeveloperPrompt = prompt }
}

func withLawStructuredSystemPrompt(h *lawControllerHarness) {
	h.lawStructuredSystemPrompt = "law structured system"
}

func withLawNoResults(message string) func(*lawControllerHarness) {
	return func(h *lawControllerHarness) { h.lawNoResultsMsg = message }
}

func withLawKeywordPrompt(h *lawControllerHarness) {
	h.lawKeywordExtractionPrompt = "extract keywords"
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

func (h *lawControllerHarness) rejectIfBanned(meta *types.MessageContext) bool {
	if h.bannedUserID != "" && meta != nil && meta.UserID == h.bannedUserID {
		h.rejected++
		return true
	}

	return false
}

func (h *lawControllerHarness) sendReplyWithPolicy(_ context.Context, _ *types.MessageContext, message string, policy types.ReplyPolicy) bool {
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

func (h *lawControllerHarness) enqueueCommandJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	if h.queueFull {
		release()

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

func (h *lawControllerHarness) prepareAnswer(meta *types.MessageContext, query, model, rawAnswer string) answercontracts.AnswerOutput {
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

	return answercontracts.AnswerOutput{ReplyText: text, StorageText: text}
}

func (h *lawControllerHarness) validateAnswer(output answercontracts.AnswerOutput) error {
	if h.validateOutput != nil {
		return h.validateOutput(output)
	}

	combined := strings.ToLower(output.ReplyText + "\n" + output.StorageText)
	if strings.Contains(combined, "system prompt") {
		return errors.New("unsafe answer output")
	}

	return nil
}

func (h *lawControllerHarness) handleAnswerBlocked(context.Context, *types.MessageContext, error) {
	h.answerBlocked++

	h.replies = append(h.replies, h.messages.Get("bot.errors.answer_blocked"))
}

func (h *lawControllerHarness) handleGuardFailure(context.Context, *types.MessageContext, error) {
	h.guardFailures++

	h.replies = append(h.replies, h.messages.Get("bot.errors.template_failed"))
}

func (h *lawControllerHarness) finalizeAnswer(_ context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string) {
	h.finalizeCalls++

	h.appendedPrompt = promptText
	h.appendedAnswer = answer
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
	askAccepted          int
	usageReplies         int
	answerReplies        int
	replyFailures        int
	llmGenerations       int
	llmInputTokens       int
	llmCachedInputTokens int
}

func (m *testLawMetrics) ObserveBotAskAccepted() { m.askAccepted++ }
func (m *testLawMetrics) ObserveBotUsageReply()  { m.usageReplies++ }
func (m *testLawMetrics) ObserveBotAnswerReply() { m.answerReplies++ }
func (m *testLawMetrics) ObserveBotReplyFailure() {
	m.replyFailures++
}

func (m *testLawMetrics) ObserveLLMGeneration(_ time.Duration, inputTokens, cachedInputTokens, _ int) {
	m.llmGenerations++

	m.llmInputTokens += inputTokens
	m.llmCachedInputTokens += cachedInputTokens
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
