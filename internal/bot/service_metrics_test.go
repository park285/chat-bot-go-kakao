package bot

import (
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

type stubMetrics struct {
	noopBotMetrics

	askAccepted                 int
	ignored                     int
	usageReplies                int
	questionHelpCardThrottled   int
	safetyBlocked               int
	guardBlocked                int
	templateFailures            int
	generationFailed            int
	replyFailed                 int
	answerReplies               int
	captureEnqueueFailed        int
	sessionAppendFailed         int
	alreadyProcessing           int
	drawAccepted                int
	drawQueueFull               int
	commandQueueFull            int
	irisWebhookRouteRejected    int
	llmGenerations              int
	llmInputTokens              int
	llmCachedInputTokens        int
	llmGenerationFailureReasons []llmmetrics.FailureReason
}

func (s *stubMetrics) ObserveBotAskAccepted() { s.askAccepted++ }

func (s *stubMetrics) ObserveBotIgnored() { s.ignored++ }

func (s *stubMetrics) ObserveBotUsageReply() { s.usageReplies++ }

func (s *stubMetrics) ObserveQuestionHelpCardsThrottled() { s.questionHelpCardThrottled++ }

func (s *stubMetrics) ObserveBotSafetyBlocked() { s.safetyBlocked++ }

func (s *stubMetrics) ObserveGuardBlock() { s.guardBlocked++ }

func (s *stubMetrics) ObserveBotTemplateFailure() { s.templateFailures++ }

func (s *stubMetrics) ObserveBotGenerationFailure() { s.generationFailed++ }

func (s *stubMetrics) ObserveLLMGenerationFailure(reason llmmetrics.FailureReason) {
	s.llmGenerationFailureReasons = append(s.llmGenerationFailureReasons, reason)
}

func (s *stubMetrics) ObserveInputTokenPreflight(llmmetrics.InputTokenPreflightOutcome, llmmetrics.InputTokenPreflightReason) {
}

func (s *stubMetrics) ObserveBotReplyFailure() { s.replyFailed++ }

func (s *stubMetrics) ObserveBotAnswerReply() { s.answerReplies++ }

func (s *stubMetrics) ObserveBotMemoryCaptureEnqueueFailure() { s.captureEnqueueFailed++ }

func (s *stubMetrics) ObserveBotMemoryCaptureStaleDrop() {}

func (s *stubMetrics) ObserveBotSessionAppendFailure() { s.sessionAppendFailed++ }

func (s *stubMetrics) ObserveBotAlreadyProcessing() { s.alreadyProcessing++ }

func (s *stubMetrics) ObserveDrawAccepted() { s.drawAccepted++ }

func (s *stubMetrics) ObserveDrawQueueFull() { s.drawQueueFull++ }

func (s *stubMetrics) ObserveCommandQueueFull() { s.commandQueueFull++ }

func (s *stubMetrics) ObserveIrisWebhookRouteRejected() { s.irisWebhookRouteRejected++ }

func (s *stubMetrics) ObserveLLMGeneration(_ time.Duration, inputTokens, cachedInputTokens, _ int) {
	s.llmGenerations++

	s.llmInputTokens += inputTokens
	s.llmCachedInputTokens += cachedInputTokens
}

func (s *stubMetrics) ObserveWebSearchCalls(int) {}

func (s *stubMetrics) ObservePromiseCorrection(answermetrics.PromiseCorrectionObservation) {}

var _ botMetrics = (*stubMetrics)(nil)
