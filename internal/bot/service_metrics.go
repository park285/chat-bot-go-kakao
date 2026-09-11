package bot

import (
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

//nolint:interfacebloat // Bot metrics는 no-op 구현과 함께 하나의 명시적 계약으로 의도적으로 유지한다.
type botMetrics interface {
	ObserveBotAskAccepted()
	ObserveBotIgnored()
	ObserveBotUsageReply()
	ObserveQuestionHelpCardsThrottled()
	ObserveBotSafetyBlocked()
	ObserveGuardBlock()
	ObserveBotTemplateFailure()
	ObserveBotGenerationFailure()
	ObserveLLMGenerationFailure(reason llmmetrics.FailureReason)
	ObserveInputTokenPreflight(outcome llmmetrics.InputTokenPreflightOutcome, reason llmmetrics.InputTokenPreflightReason)
	ObserveBotReplyFailure()
	ObserveBotAnswerReply()
	ObserveBotSessionAppendFailure()
	ObserveBotAlreadyProcessing()
	ObserveDrawAccepted()
	ObserveDrawQueueFull()
	ObserveCommandQueueFull()
	ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens, cacheWriteTokens int)
	ObserveWebSearchCalls(calls int)
	ObservePromiseCorrection(observation answermetrics.PromiseCorrectionObservation)
}

type noopBotMetrics struct{}

func newBotMetrics(metrics botMetrics) botMetrics {
	if metrics == nil {
		return noopBotMetrics{}
	}

	return metrics
}

func (noopBotMetrics) ObserveBotAskAccepted() {}

func (noopBotMetrics) ObserveBotIgnored() {}

func (noopBotMetrics) ObserveBotUsageReply() {}

func (noopBotMetrics) ObserveQuestionHelpCardsThrottled() {}

func (noopBotMetrics) ObserveBotSafetyBlocked() {}

func (noopBotMetrics) ObserveGuardBlock() {}

func (noopBotMetrics) ObserveBotTemplateFailure() {}

func (noopBotMetrics) ObserveBotGenerationFailure() {}

func (noopBotMetrics) ObserveLLMGenerationFailure(llmmetrics.FailureReason) {}

func (noopBotMetrics) ObserveInputTokenPreflight(llmmetrics.InputTokenPreflightOutcome, llmmetrics.InputTokenPreflightReason) {
}

func (noopBotMetrics) ObserveBotReplyFailure() {}

func (noopBotMetrics) ObserveBotAnswerReply() {}

func (noopBotMetrics) ObserveBotSessionAppendFailure() {}

func (noopBotMetrics) ObserveBotAlreadyProcessing() {}

func (noopBotMetrics) ObserveDrawAccepted() {}

func (noopBotMetrics) ObserveDrawQueueFull() {}

func (noopBotMetrics) ObserveCommandQueueFull() {}

func (noopBotMetrics) ObserveLLMGeneration(time.Duration, int, int, int) {}

func (noopBotMetrics) ObserveWebSearchCalls(int) {}

func (noopBotMetrics) ObservePromiseCorrection(answermetrics.PromiseCorrectionObservation) {}
