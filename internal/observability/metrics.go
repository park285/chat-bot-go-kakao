package observability

import (
	"fmt"
	"net/http"
	"strconv"
	"strings"
	"sync/atomic"
	"time"
)

type Metrics struct {
	webhookRequests        atomic.Uint64
	webhookUnauthorized    atomic.Uint64
	webhookBadRequest      atomic.Uint64
	webhookDuplicates      atomic.Uint64
	webhookEnqueueFailures atomic.Uint64
	webhookAccepted        atomic.Uint64

	botAskAccepted                  atomic.Uint64
	botIgnored                      atomic.Uint64
	botUsageReplies                 atomic.Uint64
	guardReviews                    atomic.Uint64
	botSafetyBlocked                atomic.Uint64
	botTemplateFailures             atomic.Uint64
	botGenerationFailed             atomic.Uint64
	botReplyFailed                  atomic.Uint64
	botAnswerReplies                atomic.Uint64
	botMemoryCaptureEnqueueFailures atomic.Uint64
	botAlreadyProcessing            atomic.Uint64
	drawAccepted                    atomic.Uint64
	drawQueueFull                   atomic.Uint64

	memoryCaptureSuccess atomic.Uint64
	memoryCaptureFailure atomic.Uint64
	memoryCaptureDLQ     atomic.Uint64
	memoryExtractSuccess atomic.Uint64
	memoryExtractFailure atomic.Uint64
	memoryEmbedSuccess   atomic.Uint64
	memoryEmbedFailure   atomic.Uint64
	memorySearchSuccess  atomic.Uint64
	memorySearchFailure  atomic.Uint64
}

func NewMetrics() *Metrics {
	return &Metrics{}
}

// iris-client-go webhook.Metrics 인터페이스 충족용 (latency/depth 관측은 미구현).
func (m *Metrics) ObserveDecodeLatency(_ time.Duration)   {}
func (m *Metrics) ObserveDedupLatency(_ time.Duration)    {}
func (m *Metrics) ObserveEnqueueWait(_ time.Duration)     {}
func (m *Metrics) ObserveQueueDepth(_ int)                {}
func (m *Metrics) ObserveHandlerDuration(_ time.Duration) {}

func (m *Metrics) ObserveRequest() {
	if m != nil {
		m.webhookRequests.Add(1)
	}
}

func (m *Metrics) ObserveUnauthorized() {
	if m != nil {
		m.webhookUnauthorized.Add(1)
	}
}

func (m *Metrics) ObserveBadRequest() {
	if m != nil {
		m.webhookBadRequest.Add(1)
	}
}

func (m *Metrics) ObserveDuplicate() {
	if m != nil {
		m.webhookDuplicates.Add(1)
	}
}

func (m *Metrics) ObserveEnqueueFailure() {
	if m != nil {
		m.webhookEnqueueFailures.Add(1)
	}
}

func (m *Metrics) ObserveAccepted() {
	if m != nil {
		m.webhookAccepted.Add(1)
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

func (m *Metrics) ObserveMemoryCaptureSuccess() {
	if m != nil {
		m.memoryCaptureSuccess.Add(1)
	}
}

func (m *Metrics) ObserveMemoryCaptureFailure() {
	if m != nil {
		m.memoryCaptureFailure.Add(1)
	}
}

func (m *Metrics) ObserveMemoryCaptureDLQ() {
	if m != nil {
		m.memoryCaptureDLQ.Add(1)
	}
}

func (m *Metrics) ObserveMemoryExtractSuccess() {
	if m != nil {
		m.memoryExtractSuccess.Add(1)
	}
}

func (m *Metrics) ObserveMemoryExtractFailure() {
	if m != nil {
		m.memoryExtractFailure.Add(1)
	}
}

func (m *Metrics) ObserveMemoryEmbedSuccess() {
	if m != nil {
		m.memoryEmbedSuccess.Add(1)
	}
}

func (m *Metrics) ObserveMemoryEmbedFailure() {
	if m != nil {
		m.memoryEmbedFailure.Add(1)
	}
}

func (m *Metrics) ObserveMemorySearchSuccess() {
	if m != nil {
		m.memorySearchSuccess.Add(1)
	}
}

func (m *Metrics) ObserveMemorySearchFailure() {
	if m != nil {
		m.memorySearchFailure.Add(1)
	}
}

func (m *Metrics) Handler() http.Handler {
	return http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "text/plain; version=0.0.4; charset=utf-8")
		w.WriteHeader(http.StatusOK)

		lines := []metricLine{
			{name: "chat_bot_webhook_requests_total", help: "Total number of inbound webhook requests.", value: m.webhookRequests.Load()},
			{name: "chat_bot_webhook_unauthorized_total", help: "Total number of webhook requests rejected due to token mismatch.", value: m.webhookUnauthorized.Load()},
			{name: "chat_bot_webhook_bad_request_total", help: "Total number of webhook requests rejected due to invalid JSON.", value: m.webhookBadRequest.Load()},
			{name: "chat_bot_webhook_duplicates_total", help: "Total number of duplicate webhook requests short-circuited by deduplication.", value: m.webhookDuplicates.Load()},
			{name: "chat_bot_webhook_enqueue_failures_total", help: "Total number of webhook requests that could not be queued.", value: m.webhookEnqueueFailures.Load()},
			{name: "chat_bot_webhook_accepted_total", help: "Total number of webhook requests accepted for asynchronous processing.", value: m.webhookAccepted.Load()},
			{name: "chat_bot_bot_ask_accepted_total", help: "Total number of messages accepted by the !질문 parser.", value: m.botAskAccepted.Load()},
			{name: "chat_bot_bot_ignored_total", help: "Total number of inbound messages ignored because they do not match !질문.", value: m.botIgnored.Load()},
			{name: "chat_bot_bot_usage_replies_total", help: "Total number of usage replies sent for empty !질문 commands.", value: m.botUsageReplies.Load()},
			{name: "chat_bot_guard_reviews_total", help: "Total number of inputs flagged for non-blocking guard review.", value: m.guardReviews.Load()},
			{name: "chat_bot_bot_safety_blocked_total", help: "Total number of prompts blocked by the guard.", value: m.botSafetyBlocked.Load()},
			{name: "chat_bot_bot_template_failures_total", help: "Total number of template rendering or guard failure fallbacks.", value: m.botTemplateFailures.Load()},
			{name: "chat_bot_bot_generation_failures_total", help: "Total number of generation failures returned by CLIProxy.", value: m.botGenerationFailed.Load()},
			{name: "chat_bot_bot_reply_failures_total", help: "Total number of reply delivery failures to Iris.", value: m.botReplyFailed.Load()},
			{name: "chat_bot_bot_answer_replies_total", help: "Total number of successful answer replies sent back to Iris.", value: m.botAnswerReplies.Load()},
			{name: "chat_bot_bot_memory_capture_enqueue_failures_total", help: "Total number of long-term memory capture publish failures.", value: m.botMemoryCaptureEnqueueFailures.Load()},
			{name: "chat_bot_bot_already_processing_total", help: "Total number of ask requests rejected because the user already has an active question.", value: m.botAlreadyProcessing.Load()},
			{name: "chat_bot_memory_capture_success_total", help: "Total number of memory capture operations completed successfully.", value: m.memoryCaptureSuccess.Load()},
			{name: "chat_bot_memory_capture_failure_total", help: "Total number of memory capture operations that failed.", value: m.memoryCaptureFailure.Load()},
			{name: "chat_bot_memory_capture_dlq_total", help: "Total number of memory capture operations sent to the dead-letter queue.", value: m.memoryCaptureDLQ.Load()},
			{name: "chat_bot_memory_extract_success_total", help: "Total number of memory extract operations completed successfully.", value: m.memoryExtractSuccess.Load()},
			{name: "chat_bot_memory_extract_failure_total", help: "Total number of memory extract operations that failed.", value: m.memoryExtractFailure.Load()},
			{name: "chat_bot_memory_embed_success_total", help: "Total number of memory embed operations completed successfully.", value: m.memoryEmbedSuccess.Load()},
			{name: "chat_bot_memory_embed_failure_total", help: "Total number of memory embed operations that failed.", value: m.memoryEmbedFailure.Load()},
			{name: "chat_bot_memory_search_success_total", help: "Total number of memory search operations completed successfully.", value: m.memorySearchSuccess.Load()},
			{name: "chat_bot_memory_search_failure_total", help: "Total number of memory search operations that failed.", value: m.memorySearchFailure.Load()},
		}

		for _, line := range lines {
			if _, err := fmt.Fprintf(w, "# HELP %s %s\n", line.name, sanitizeHelp(line.help)); err != nil {
				return
			}

			if _, err := fmt.Fprintf(w, "# TYPE %s counter\n", line.name); err != nil {
				return
			}

			if _, err := fmt.Fprintf(w, "%s %s\n", line.name, strconv.FormatUint(line.value, 10)); err != nil {
				return
			}
		}
	})
}

type metricLine struct {
	name  string
	help  string
	value uint64
}

func sanitizeHelp(help string) string {
	return strings.ReplaceAll(help, "\n", " ")
}
