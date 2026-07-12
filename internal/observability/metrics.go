package observability

import (
	"net/http"
	"strconv"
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

	agentMemoryUpsertBatchSize *obsmetrics.Histogram
	llmGenerationDuration      *obsmetrics.Histogram
	guardEvaluations           *obsmetrics.CounterVec
	webSearchResearchDuration  *obsmetrics.Histogram
	webSearchResearchTerminal  *obsmetrics.CounterVec
	webSearchResearchCalls     atomic.Uint64
	webSearchAcceptedSources   atomic.Uint64
	webSearchRejectedSources   atomic.Uint64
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

		counters := []struct {
			name  string
			help  string
			value uint64
		}{
			{"chat_bot_bot_ask_accepted_total", "Total number of messages accepted by the !질문 parser.", m.botAskAccepted.Load()},
			{"chat_bot_bot_ignored_total", "Total number of inbound messages ignored because they do not match !질문.", m.botIgnored.Load()},
			{"chat_bot_bot_usage_replies_total", "Total number of usage replies sent for empty !질문 commands.", m.botUsageReplies.Load()},
			{"chat_bot_guard_reviews_total", "Total number of inputs flagged for non-blocking guard review.", m.guardReviews.Load()},
			{"chat_bot_guard_blocks_total", "Total number of inputs blocked by the injection guard.", m.guardBlocks.Load()},
			{"chat_bot_bot_safety_blocked_total", "Total number of prompts blocked by the guard.", m.botSafetyBlocked.Load()},
			{"chat_bot_bot_template_failures_total", "Total number of template rendering or guard failure fallbacks.", m.botTemplateFailures.Load()},
			{"chat_bot_bot_generation_failures_total", "Total number of generation failures returned by CLIProxy.", m.botGenerationFailed.Load()},
			{"chat_bot_bot_reply_failures_total", "Total number of reply delivery failures to Iris.", m.botReplyFailed.Load()},
			{"chat_bot_bot_answer_replies_total", "Total number of successful answer replies sent back to Iris.", m.botAnswerReplies.Load()},
			{"chat_bot_bot_memory_capture_enqueue_failures_total", "Total number of long-term memory capture publish failures.", m.botMemoryCaptureEnqueueFailures.Load()},
			{"chat_bot_bot_already_processing_total", "Total number of ask requests rejected because the user already has an active question.", m.botAlreadyProcessing.Load()},
			{"chat_bot_bot_session_append_failures_total", "Total number of session-history append failures after a reply was already sent.", m.botSessionAppendFailures.Load()},
			{"chat_bot_command_queue_full_total", "Total number of command jobs dropped because the command pool queue was full.", m.commandQueueFull.Load()},
			{"chat_bot_agentmemory_pruned_total", "Total number of expired agent memory rows deleted by the retention prune loop.", m.agentMemoryPruned.Load()},
			{"chat_bot_agentmemory_prune_failures_total", "Total number of agent memory prune cycles that failed.", m.agentMemoryPruneFailures.Load()},
			{"chat_bot_session_ghost_pruned_total", "Total number of ghost session-index entries removed by the prune loop.", m.sessionGhostPruned.Load()},
			{"chat_bot_session_ghost_prune_partial_failures_total", "Total number of session-index keys or scans that failed during ghost prune cycles.", m.sessionGhostPrunePartialFailures.Load()},
			{"chat_bot_chatstats_cursor_evictions_total", "Total number of chat-summary cursor entries evicted from the in-memory store due to capacity.", m.chatStatsCursorEvictions.Load()},
			{"chat_bot_llm_input_tokens_total", "Total input tokens sent to the LLM for answer generation.", m.llmInputTokens.Load()},
			{"chat_bot_llm_cached_input_tokens_total", "Input tokens served from the LLM prompt cache (subset of llm_input_tokens_total).", m.llmCachedInputTokens.Load()},
		}
		for _, c := range counters {
			if !obsmetrics.WriteCounter(w, c.name, c.help, c.value) {
				return
			}
		}

		if !m.writeGuardMetrics(w) || !m.writeWebSearchMetrics(w) {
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

		obsmetrics.WriteRuntimeMetrics(w)
	})
}
