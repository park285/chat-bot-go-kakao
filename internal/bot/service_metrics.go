package bot

import (
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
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
	ObserveBotReplyFailure()
	ObserveBotAnswerReply()
	ObserveBotMemoryCaptureEnqueueFailure()
	ObserveBotMemoryCaptureStaleDrop()
	ObserveBotSessionAppendFailure()
	ObserveBotAlreadyProcessing()
	ObserveDrawAccepted()
	ObserveDrawQueueFull()
	ObserveCommandQueueFull()
	ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens int)
	ObserveWebSearchCalls(calls int)
	ObservePromiseCorrection(observation answer.PromiseCorrectionObservation)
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

func (noopBotMetrics) ObserveBotReplyFailure() {}

func (noopBotMetrics) ObserveBotAnswerReply() {}

func (noopBotMetrics) ObserveBotMemoryCaptureEnqueueFailure() {}

func (noopBotMetrics) ObserveBotMemoryCaptureStaleDrop() {}

func (noopBotMetrics) ObserveBotSessionAppendFailure() {}

func (noopBotMetrics) ObserveBotAlreadyProcessing() {}

func (noopBotMetrics) ObserveDrawAccepted() {}

func (noopBotMetrics) ObserveDrawQueueFull() {}

func (noopBotMetrics) ObserveCommandQueueFull() {}

func (noopBotMetrics) ObserveLLMGeneration(time.Duration, int, int) {}

func (noopBotMetrics) ObserveWebSearchCalls(int) {}

func (noopBotMetrics) ObservePromiseCorrection(answer.PromiseCorrectionObservation) {}
