package observability

import (
	"io"
	"net/http"
	"strconv"
	"sync/atomic"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v3/webhook"
	"github.com/park285/shared-go/v2/pkg/obsmetrics"
	"github.com/park285/shared-go/v2/pkg/workercontract"
)

// Metrics는 chatbotgo의 Prometheus 평문 메트릭 노출 단위다. 공통 obsmetrics.WebhookMetrics(prefix=chat_bot)에
// webhook 계층을 위임하고, 도메인 메트릭(bot_*, guard_*, command_*, chatstats_*)은 로컬에 둔다.
type Metrics struct {
	*obsmetrics.WebhookMetrics
	*mentionInboxMetrics
	*webhookInboxMetrics
	*artifactDeliveryMetrics
	*llmGenerationFailureMetrics
	questionHelpMetrics

	signatureDiagnostics atomic.Value

	botAskAccepted                   atomic.Uint64
	botIgnored                       atomic.Uint64
	botUsageReplies                  atomic.Uint64
	guardReviews                     atomic.Uint64
	guardBlocks                      atomic.Uint64
	botSafetyBlocked                 atomic.Uint64
	botTemplateFailures              atomic.Uint64
	botGenerationFailed              atomic.Uint64
	botReplyFailed                   atomic.Uint64
	botAnswerReplies                 atomic.Uint64
	botAlreadyProcessing             atomic.Uint64
	botSessionAppendFailures         atomic.Uint64
	irisWebhookRouteRejected         atomic.Uint64
	kakaoFeedEvents                  atomic.Uint64
	drawAccepted                     atomic.Uint64
	drawQueueFull                    atomic.Uint64
	commandQueueFull                 atomic.Uint64
	questionUsagePruneSaturations    atomic.Uint64
	sessionGhostPruned               atomic.Uint64
	sessionGhostPrunePartialFailures atomic.Uint64

	llmInputTokens       atomic.Uint64
	llmCachedInputTokens atomic.Uint64
	llmCacheWriteTokens  atomic.Uint64

	chatStatsCursorEvictions atomic.Uint64
	chatStatsCursorEntries   atomic.Int64

	llmGenerationDuration        *obsmetrics.Histogram
	inputTokenPreflight          *obsmetrics.CounterVec
	guardEvaluations             *obsmetrics.CounterVec
	guardEscalationFailOpen      *obsmetrics.CounterVec
	kakaoFeedEventsDegraded      *obsmetrics.CounterVec
	sessionThreadBindingFailures *obsmetrics.CounterVec
	webSearch                    webSearchMetrics
	answer                       answerMetrics
	stackWorkerRegistry          *workercontract.Registry
	databasePools                [2]*pgxpool.Pool
	valkey                       valkeyMetrics
}

func (m *Metrics) SetStackWorkerRegistry(registry *workercontract.Registry) {
	if m != nil {
		m.stackWorkerRegistry = registry
	}
}

type SignatureDiagnosticsSource interface {
	SignatureVersionDiagnostics() webhook.SignatureVersionDiagnostics
}

func BindSignatureDiagnostics(m *Metrics, source SignatureDiagnosticsSource) {
	if m != nil && source != nil {
		m.signatureDiagnostics.Store(source)
	}
}

func signatureVersionDiagnostics(m *Metrics) webhook.SignatureVersionDiagnostics {
	if m == nil {
		return webhook.SignatureVersionDiagnostics{}
	}

	if source, ok := m.signatureDiagnostics.Load().(SignatureDiagnosticsSource); ok {
		return source.SignatureVersionDiagnostics()
	}

	return webhook.SignatureVersionDiagnostics{}
}

type questionHelpMetrics struct {
	cardsThrottled atomic.Uint64
}

// 최상위 유한 bucket은 text 질문 생성 deadline인 CLIPROXY_STREAM_TIMEOUT 운영 기준 600s
// (docs/current/architecture/execution-partitions.md)에 맞춘다. Vertex provider도 이 deadline을 쓰며,
// 600s를 넘는 성공 표본은 grounding 예산을 더하는 anthropic_messages 모드나 설정 확대에서만 생겨 +Inf에 둔다.
var llmGenerationDurationBuckets = []float64{0.25, 0.5, 1, 2, 3, 5, 10, 20, 30, 60, 120, 180, 300, 600}

func NewMetrics() *Metrics {
	webhookMetrics := obsmetrics.NewWebhookMetrics("chat_bot")

	return &Metrics{
		WebhookMetrics:               webhookMetrics,
		llmGenerationDuration:        obsmetrics.NewHistogram(llmGenerationDurationBuckets),
		inputTokenPreflight:          newInputTokenPreflightMetric(),
		llmGenerationFailureMetrics:  newLLMGenerationFailureMetrics(),
		guardEvaluations:             newGuardEvaluationMetric(),
		guardEscalationFailOpen:      newGuardEscalationFailOpenMetric(),
		kakaoFeedEventsDegraded:      newKakaoFeedDegradedMetric(),
		sessionThreadBindingFailures: newSessionThreadBindingFailureMetric(),
		webSearch:                    newWebSearchMetrics(),
		answer:                       newAnswerMetrics(),
		artifactDeliveryMetrics:      newArtifactDeliveryMetrics(),
		mentionInboxMetrics:          newMentionInboxMetrics(),
		webhookInboxMetrics:          newWebhookInboxMetrics(),
	}
}

func (m *Metrics) ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens, cacheWriteTokens int) {
	if m == nil {
		return
	}

	if m.llmGenerationDuration != nil {
		m.llmGenerationDuration.Observe(d.Seconds())
	}

	if inputTokens > 0 {
		m.llmInputTokens.Add(uint64(inputTokens))
	}

	if cachedInputTokens > 0 {
		m.llmCachedInputTokens.Add(uint64(cachedInputTokens))
	}

	if cacheWriteTokens > 0 {
		m.llmCacheWriteTokens.Add(uint64(cacheWriteTokens))
	}
}

func (m *Metrics) ObserveQuestionUsagePruneSaturation() {
	if m != nil {
		m.questionUsagePruneSaturations.Add(1)
	}
}

func (m *Metrics) ObserveSessionGhostPruned(count int) {
	if m != nil && count > 0 {
		m.sessionGhostPruned.Add(uint64(count))
	}
}

func (m *Metrics) ObserveSessionGhostPrunePartialFailures(count int) {
	if m != nil && count > 0 {
		m.sessionGhostPrunePartialFailures.Add(uint64(count))
	}
}

func (m *Metrics) ObserveChatStatsCursorEviction() {
	if m != nil {
		m.chatStatsCursorEvictions.Add(1)
	}
}

func (m *Metrics) SetChatStatsCursorEntries(n int) {
	if m != nil {
		m.chatStatsCursorEntries.Store(int64(n))
	}
}

func (m *Metrics) ObserveBotSessionAppendFailure() {
	if m != nil {
		m.botSessionAppendFailures.Add(1)
	}
}

func (m *Metrics) ObserveIrisWebhookRouteRejected() {
	if m != nil {
		m.irisWebhookRouteRejected.Add(1)
	}
}

func (m *Metrics) ObserveKakaoFeedEvent() {
	if m != nil {
		m.kakaoFeedEvents.Add(1)
	}
}

func (m *Metrics) ObserveBotAskAccepted() {
	if m != nil {
		m.botAskAccepted.Add(1)
	}
}

func (m *Metrics) ObserveBotIgnored() {
	if m != nil {
		m.botIgnored.Add(1)
	}
}

func (m *Metrics) ObserveBotUsageReply() {
	if m != nil {
		m.botUsageReplies.Add(1)
	}
}

func (m *questionHelpMetrics) ObserveQuestionHelpCardsThrottled() {
	if m != nil {
		m.cardsThrottled.Add(1)
	}
}

func (m *Metrics) ObserveGuardReview() {
	if m != nil {
		m.guardReviews.Add(1)
	}
}

func (m *Metrics) ObserveGuardBlock() {
	if m != nil {
		m.guardBlocks.Add(1)
	}
}

func (m *Metrics) ObserveBotSafetyBlocked() {
	if m != nil {
		m.botSafetyBlocked.Add(1)
	}
}

func (m *Metrics) ObserveBotTemplateFailure() {
	if m != nil {
		m.botTemplateFailures.Add(1)
	}
}

func (m *Metrics) ObserveBotGenerationFailure() {
	if m != nil {
		m.botGenerationFailed.Add(1)
	}
}

func (m *Metrics) ObserveBotReplyFailure() {
	if m != nil {
		m.botReplyFailed.Add(1)
	}
}

func (m *Metrics) ObserveBotAnswerReply() {
	if m != nil {
		m.botAnswerReplies.Add(1)
	}
}

func (m *Metrics) ObserveBotAlreadyProcessing() {
	if m != nil {
		m.botAlreadyProcessing.Add(1)
	}
}

func (m *Metrics) ObserveDrawAccepted() {
	if m != nil {
		m.drawAccepted.Add(1)
	}
}

func (m *Metrics) ObserveDrawQueueFull() {
	if m != nil {
		m.drawQueueFull.Add(1)
	}
}

func (m *Metrics) ObserveCommandQueueFull() {
	if m != nil {
		m.commandQueueFull.Add(1)
	}
}

type DrawCounters struct {
	AcceptedCount  uint64 `json:"acceptedCount"`
	QueueFullCount uint64 `json:"queueFullCount"`
}

func (m *Metrics) DrawCounters() DrawCounters {
	if m == nil {
		return DrawCounters{}
	}

	return DrawCounters{
		AcceptedCount:  m.drawAccepted.Load(),
		QueueFullCount: m.drawQueueFull.Load(),
	}
}

func (m *Metrics) Handler() http.Handler {
	return http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "text/plain; version=0.0.4; charset=utf-8")
		w.WriteHeader(http.StatusOK)

		if !m.Expose(w) {
			return
		}

		if !m.writeScalarCounters(w) {
			return
		}

		if !m.writeGuardMetrics(w) ||
			!m.writeWebSearchMetrics(w) ||
			!m.writeAnswerMetrics(w) ||
			!m.writeMentionInboxMetrics(w) ||
			!m.writeKakaoFeedMetrics(w) ||
			!m.writeSessionThreadBindingMetrics(w) {
			return
		}

		if !m.writeLLMMetrics(w) {
			return
		}

		if !obsmetrics.WriteGauge(w, "chat_bot_chatstats_cursor_entries", "Current number of entries held in the in-memory chat-summary cursor store.", strconv.FormatInt(m.chatStatsCursorEntries.Load(), 10)) {
			return
		}

		if !m.writeDatabasePoolMetrics(w) || !m.writeInboxDiagnostics(w) || !m.writeValkeyMetrics(w, time.Now()) {
			return
		}

		if !m.writeStackWorkerMetrics(w) {
			return
		}

		if !obsmetrics.WriteLoggingMetrics(w) {
			return
		}

		obsmetrics.WriteRuntimeMetrics(w)
	})
}

func (m *Metrics) writeStackWorkerMetrics(w io.Writer) bool {
	if m.stackWorkerRegistry == nil {
		return true
	}

	families, err := m.stackWorkerRegistry.Metrics(time.Now())

	return err == nil && workercontract.WritePrometheus(w, families) == nil
}
