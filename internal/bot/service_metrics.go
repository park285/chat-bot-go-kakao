package bot

import (
	"time"

	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

//nolint:interfacebloat // Bot metrics는 no-op 구현과 함께 하나의 명시적 계약으로 의도적으로 유지한다.
type botMetrics interface {
	botanswer.Metrics
	sessionThreadBindingMetrics
	artifactReplyMetrics
	escalationFailOpenMetrics
	irisWebhookRouteMetrics
	kakaoFeedEventMetrics
	question.PruneSaturationObserver
	ObserveBotIgnored()
	ObserveBotUsageReply()
	ObserveQuestionHelpCardsThrottled()
	ObserveGuardBlock()
	ObserveLLMGenerationFailure(reason llmmetrics.FailureReason)
	ObserveBotReplyFailure()
	ObserveBotAnswerReply()
	ObserveBotAlreadyProcessing()
	ObserveDrawAccepted()
	ObserveDrawQueueFull()
	ObserveCommandQueueFull()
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

func (noopBotMetrics) ObserveWebSearchGrounding(string) {}

func (noopBotMetrics) ObserveQuestionFirstProgress(answermetrics.FirstProgressObservation) {}

func (noopBotMetrics) ObserveAnswerPostGeneration(time.Duration) {}

func (noopBotMetrics) ObserveAnswerDeliveryPhase(answermetrics.DeliveryPhase, time.Duration) {}

func (noopBotMetrics) ObserveSessionThreadBindingFailure(string) {}

func (noopBotMetrics) ObserveBotArtifactReply(string, string) {}

func (noopBotMetrics) ObserveGuardEscalationFailOpen(string) {}

func (noopBotMetrics) ObserveIrisWebhookRouteRejected() {}

func (noopBotMetrics) ObserveKakaoFeedEvent() {}

func (noopBotMetrics) ObserveKakaoFeedEventDegraded(string) {}

func (noopBotMetrics) ObserveQuestionUsagePruneSaturation() {}
