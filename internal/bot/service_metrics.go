package bot

import "time"

type botAskAcceptedObserver interface {
	ObserveBotAskAccepted()
}

type botIgnoredObserver interface {
	ObserveBotIgnored()
}

type botUsageReplyObserver interface {
	ObserveBotUsageReply()
}

type botSafetyBlockedObserver interface {
	ObserveBotSafetyBlocked()
}

type guardBlockObserver interface {
	ObserveGuardBlock()
}

type botTemplateFailureObserver interface {
	ObserveBotTemplateFailure()
}

type botGenerationFailureObserver interface {
	ObserveBotGenerationFailure()
}

type botReplyFailureObserver interface {
	ObserveBotReplyFailure()
}

type botAnswerReplyObserver interface {
	ObserveBotAnswerReply()
}

type botMemoryCaptureEnqueueFailureObserver interface {
	ObserveBotMemoryCaptureEnqueueFailure()
}

type botSessionAppendFailureObserver interface {
	ObserveBotSessionAppendFailure()
}

type botAlreadyProcessingObserver interface {
	ObserveBotAlreadyProcessing()
}

type drawAcceptedObserver interface {
	ObserveDrawAccepted()
}

type drawQueueFullObserver interface {
	ObserveDrawQueueFull()
}

type commandQueueFullObserver interface {
	ObserveCommandQueueFull()
}

type llmGenerationObserver interface {
	ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens int)
}

//nolint:interfacebloat // Bot metrics are intentionally kept as one explicit contract with a no-op implementation.
type botMetrics interface {
	botAskAcceptedObserver
	botIgnoredObserver
	botUsageReplyObserver
	botSafetyBlockedObserver
	guardBlockObserver
	botTemplateFailureObserver
	botGenerationFailureObserver
	botReplyFailureObserver
	botAnswerReplyObserver
	botMemoryCaptureEnqueueFailureObserver
	botSessionAppendFailureObserver
	botAlreadyProcessingObserver
	drawAcceptedObserver
	drawQueueFullObserver
	commandQueueFullObserver
	llmGenerationObserver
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

func (noopBotMetrics) ObserveBotSafetyBlocked() {}

func (noopBotMetrics) ObserveGuardBlock() {}

func (noopBotMetrics) ObserveBotTemplateFailure() {}

func (noopBotMetrics) ObserveBotGenerationFailure() {}

func (noopBotMetrics) ObserveBotReplyFailure() {}

func (noopBotMetrics) ObserveBotAnswerReply() {}

func (noopBotMetrics) ObserveBotMemoryCaptureEnqueueFailure() {}

func (noopBotMetrics) ObserveBotSessionAppendFailure() {}

func (noopBotMetrics) ObserveBotAlreadyProcessing() {}

func (noopBotMetrics) ObserveDrawAccepted() {}

func (noopBotMetrics) ObserveDrawQueueFull() {}

func (noopBotMetrics) ObserveCommandQueueFull() {}

func (noopBotMetrics) ObserveLLMGeneration(time.Duration, int, int) {}
