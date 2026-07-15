package observability

import (
	"net/http"
	"strconv"
	"sync"
	"sync/atomic"
	"time"

	"github.com/park285/shared-go/pkg/obsmetrics"
)

// WebhookDiagnostics는 공통 obsmetrics 타입의 별칭입니다(기존 호출처 호환 유지).
type WebhookDiagnostics = obsmetrics.WebhookDiagnostics

// Metrics는 chatbotgo의 Prometheus 평문 메트릭 노출 단위다. 공통 obsmetrics.WebhookMetrics(prefix=chat_bot)에
// webhook 계층을 위임하고, 도메인 메트릭(bot_*, guard_*, command_*, chatstats_*, agentmemory_*)은 로컬에 둔다.
type Metrics struct {
	*obsmetrics.WebhookMetrics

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
	botMemoryCaptureEnqueueFailures  atomic.Uint64
	botMemoryCaptureStaleDrops       atomic.Uint64
	workerProfileDrift               atomic.Uint64
	workerProfileMatch               atomic.Int64
	irisProfileObservedAt            atomic.Int64
	botAlreadyProcessing             atomic.Uint64
	botSessionAppendFailures         atomic.Uint64
	drawAccepted                     atomic.Uint64
	drawQueueFull                    atomic.Uint64
	commandQueueFull                 atomic.Uint64
	agentMemoryPruned                atomic.Uint64
	agentMemoryPruneFailures         atomic.Uint64
	sessionGhostPruned               atomic.Uint64
	sessionGhostPrunePartialFailures atomic.Uint64

	llmInputTokens       atomic.Uint64
	llmCachedInputTokens atomic.Uint64

	chatStatsCursorEvictions atomic.Uint64
	chatStatsCursorEntries   atomic.Int64
	mentionDigestPending     atomic.Int64

	agentMemoryUpsertBatchSize *obsmetrics.Histogram
	llmGenerationDuration      *obsmetrics.Histogram
	guardEvaluations           *obsmetrics.CounterVec
	webSearchResearchDuration  *obsmetrics.Histogram
	webSearchResearchTerminal  *obsmetrics.CounterVec
	webSearchResearchCalls     atomic.Uint64
	webSearchAcceptedSources   atomic.Uint64
	webSearchRejectedSources   atomic.Uint64
	mentionInboxRecord         *obsmetrics.CounterVec
	mentionInboxResolve        *obsmetrics.CounterVec
	mentionDigestClaim         *obsmetrics.CounterVec
	mentionDigestSend          *obsmetrics.CounterVec
	mentionDigestItems         *obsmetrics.Histogram
	workerDiagnosticsMu        sync.RWMutex
	workerDiagnosticsSource    func() map[string]WorkerPoolDiagnostics
}

var agentMemoryUpsertBatchSizeBuckets = []float64{1, 2, 4, 8, 16, 32, 64}

var llmGenerationDurationBuckets = []float64{0.25, 0.5, 1, 2, 3, 5, 10, 20, 30, 60, 120}

func NewMetrics() *Metrics {
	return &Metrics{
		WebhookMetrics:             obsmetrics.NewWebhookMetrics("chat_bot"),
		agentMemoryUpsertBatchSize: obsmetrics.NewHistogram(agentMemoryUpsertBatchSizeBuckets),
		llmGenerationDuration:      obsmetrics.NewHistogram(llmGenerationDurationBuckets),
		guardEvaluations:           newGuardEvaluationMetric(),
		webSearchResearchDuration:  newWebSearchDurationMetric(),
		webSearchResearchTerminal:  newWebSearchTerminalMetric(),
		mentionInboxRecord:         newMentionInboxRecordMetric(),
		mentionInboxResolve:        newMentionInboxResolveMetric(),
		mentionDigestClaim:         newMentionDigestClaimMetric(),
		mentionDigestSend:          newMentionDigestSendMetric(),
		mentionDigestItems:         newMentionDigestItemsMetric(),
	}
}

func (m *Metrics) ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens int) {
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
}

// SetWebhookDiagnosticsSource는 기존 호출처 호환을 위해 공통 SetDiagnosticsSource를 감쌉니다.
func (m *Metrics) SetWebhookDiagnosticsSource(source func() WebhookDiagnostics) {
	if m == nil {
		return
	}

	m.SetDiagnosticsSource(source)
}

func (m *Metrics) ObserveAgentMemoryUpsertBatchSize(size int) {
	if m != nil && m.agentMemoryUpsertBatchSize != nil {
		m.agentMemoryUpsertBatchSize.Observe(float64(size))
	}
}

func (m *Metrics) ObserveAgentMemoryPruned(count int) {
	if m != nil && count > 0 {
		m.agentMemoryPruned.Add(uint64(count))
	}
}

func (m *Metrics) ObserveAgentMemoryPruneFailure() {
	if m != nil {
		m.agentMemoryPruneFailures.Add(1)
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

func (m *Metrics) ObserveBotMemoryCaptureEnqueueFailure() {
	if m != nil {
		m.botMemoryCaptureEnqueueFailures.Add(1)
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

		if !m.writeGuardMetrics(w) || !m.writeWebSearchMetrics(w) || !m.writeMentionInboxMetrics(w) {
			return
		}

		if m.agentMemoryUpsertBatchSize != nil {
			if !obsmetrics.WriteHistogram(w, "chat_bot_agentmemory_upsert_batch_size", "Number of records submitted per agent memory UpsertBatch call.", m.agentMemoryUpsertBatchSize.Snapshot()) {
				return
			}
		}

		if m.llmGenerationDuration != nil {
			if !obsmetrics.WriteHistogram(w, "chat_bot_llm_generation_duration_seconds", "Latency of the LLM answer generation call on the !질문 path.", m.llmGenerationDuration.Snapshot()) {
				return
			}
		}

		if !obsmetrics.WriteGauge(w, "chat_bot_chatstats_cursor_entries", "Current number of entries held in the in-memory chat-summary cursor store.", strconv.FormatInt(m.chatStatsCursorEntries.Load(), 10)) {
			return
		}

		if !obsmetrics.WriteGauge(w, "chat_bot_worker_profile_match", "Whether the latest Iris profile hash matches the immutable startup snapshot.", strconv.FormatInt(m.workerProfileMatch.Load(), 10)) {
			return
		}

		if !obsmetrics.WriteGauge(w, "iris_profile_observed_at", "Unix timestamp of the latest successfully decoded Iris worker profile observation.", strconv.FormatInt(m.irisProfileObservedAt.Load(), 10)) {
			return
		}

		if !m.writeWorkerDiagnostics(w) {
			return
		}

		obsmetrics.WriteRuntimeMetrics(w)
	})
}
