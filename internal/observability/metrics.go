package observability

import (
	"fmt"
	"io"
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
	guardBlocks                     atomic.Uint64
	botSafetyBlocked                atomic.Uint64
	botTemplateFailures             atomic.Uint64
	botGenerationFailed             atomic.Uint64
	botReplyFailed                  atomic.Uint64
	botAnswerReplies                atomic.Uint64
	botMemoryCaptureEnqueueFailures atomic.Uint64
	botAlreadyProcessing            atomic.Uint64
	botSessionAppendFailures        atomic.Uint64
	drawAccepted                    atomic.Uint64
	drawQueueFull                   atomic.Uint64
	commandQueueFull                atomic.Uint64

	handlerDuration *histogram
	enqueueWait     *histogram
	dedupLatency    *histogram
	queueDepth      atomic.Int64

	diagnosticsSource atomic.Pointer[func() WebhookDiagnostics]
}

// WebhookDiagnostics는 webhook 핸들러 진단 스냅샷을 /metrics로 노출하기 위한 운영 값입니다.
type WebhookDiagnostics struct {
	WorkersConfigured int
	QueueSize         int
	Pending           int
	InFlight          int
	EnqueueRejected   uint64
	QueueFullCount    uint64
	HandlerTimeouts   uint64
}

// webhookLatencyBuckets는 ms~분 범위를 덮는 초 단위 경계입니다.
var webhookLatencyBuckets = []float64{
	0.005, 0.01, 0.025, 0.05, 0.1, 0.25, 0.5, 1, 2.5, 5, 10, 30, 60, 120,
}

func NewMetrics() *Metrics {
	return &Metrics{
		handlerDuration: newHistogram(webhookLatencyBuckets),
		enqueueWait:     newHistogram(webhookLatencyBuckets),
		dedupLatency:    newHistogram(webhookLatencyBuckets),
	}
}

func (m *Metrics) SetWebhookDiagnosticsSource(source func() WebhookDiagnostics) {
	if m == nil {
		return
	}

	if source == nil {
		m.diagnosticsSource.Store(nil)

		return
	}

	m.diagnosticsSource.Store(&source)
}

func (m *Metrics) ObserveDecodeLatency(_ time.Duration) {}

func (m *Metrics) ObserveDedupLatency(d time.Duration) {
	if m != nil && m.dedupLatency != nil {
		m.dedupLatency.observe(d.Seconds())
	}
}

func (m *Metrics) ObserveEnqueueWait(d time.Duration) {
	if m != nil && m.enqueueWait != nil {
		m.enqueueWait.observe(d.Seconds())
	}
}

func (m *Metrics) ObserveQueueDepth(depth int) {
	if m != nil {
		m.queueDepth.Store(int64(depth))
	}
}

func (m *Metrics) ObserveHandlerDuration(d time.Duration) {
	if m != nil && m.handlerDuration != nil {
		m.handlerDuration.observe(d.Seconds())
	}
}

func (m *Metrics) ObserveBotSessionAppendFailure() {
	if m != nil {
		m.botSessionAppendFailures.Add(1)
	}
}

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
			{name: "chat_bot_guard_blocks_total", help: "Total number of inputs blocked by the injection guard.", value: m.guardBlocks.Load()},
			{name: "chat_bot_bot_safety_blocked_total", help: "Total number of prompts blocked by the guard.", value: m.botSafetyBlocked.Load()},
			{name: "chat_bot_bot_template_failures_total", help: "Total number of template rendering or guard failure fallbacks.", value: m.botTemplateFailures.Load()},
			{name: "chat_bot_bot_generation_failures_total", help: "Total number of generation failures returned by CLIProxy.", value: m.botGenerationFailed.Load()},
			{name: "chat_bot_bot_reply_failures_total", help: "Total number of reply delivery failures to Iris.", value: m.botReplyFailed.Load()},
			{name: "chat_bot_bot_answer_replies_total", help: "Total number of successful answer replies sent back to Iris.", value: m.botAnswerReplies.Load()},
			{name: "chat_bot_bot_memory_capture_enqueue_failures_total", help: "Total number of long-term memory capture publish failures.", value: m.botMemoryCaptureEnqueueFailures.Load()},
			{name: "chat_bot_bot_already_processing_total", help: "Total number of ask requests rejected because the user already has an active question.", value: m.botAlreadyProcessing.Load()},
			{name: "chat_bot_bot_session_append_failures_total", help: "Total number of session-history append failures after a reply was already sent.", value: m.botSessionAppendFailures.Load()},
			{name: "chat_bot_command_queue_full_total", help: "Total number of command jobs dropped because the command pool queue was full.", value: m.commandQueueFull.Load()},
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

		if !m.writeHistograms(w) {
			return
		}

		if !m.writeQueueDepth(w) {
			return
		}

		m.writeDiagnostics(w)
	})
}

func (m *Metrics) writeHistograms(w io.Writer) bool {
	histograms := []struct {
		name string
		help string
		hist *histogram
	}{
		{"chat_bot_webhook_handler_duration_seconds", "Webhook message handler execution duration in seconds.", m.handlerDuration},
		{"chat_bot_webhook_enqueue_wait_seconds", "Time a webhook request waited before being enqueued, in seconds.", m.enqueueWait},
		{"chat_bot_webhook_dedup_latency_seconds", "Deduplication check latency in seconds.", m.dedupLatency},
	}

	for _, h := range histograms {
		if h.hist == nil {
			continue
		}

		if !writeHistogram(w, h.name, h.help, h.hist.snapshot()) {
			return false
		}
	}

	return true
}

func writeHistogram(w io.Writer, name, help string, snap histogramSnapshot) bool {
	if _, err := fmt.Fprintf(w, "# HELP %s %s\n", name, sanitizeHelp(help)); err != nil {
		return false
	}

	if _, err := fmt.Fprintf(w, "# TYPE %s histogram\n", name); err != nil {
		return false
	}

	for i, ub := range snap.upperBounds {
		if _, err := fmt.Fprintf(w, "%s_bucket{le=\"%s\"} %s\n", name, strconv.FormatFloat(ub, 'g', -1, 64), strconv.FormatUint(snap.cumulative[i], 10)); err != nil {
			return false
		}
	}

	if _, err := fmt.Fprintf(w, "%s_bucket{le=\"+Inf\"} %s\n", name, strconv.FormatUint(snap.total, 10)); err != nil {
		return false
	}

	if _, err := fmt.Fprintf(w, "%s_sum %s\n", name, strconv.FormatFloat(snap.sum, 'g', -1, 64)); err != nil {
		return false
	}

	if _, err := fmt.Fprintf(w, "%s_count %s\n", name, strconv.FormatUint(snap.total, 10)); err != nil {
		return false
	}

	return true
}

func (m *Metrics) writeQueueDepth(w io.Writer) bool {
	return writeScalar(w, "chat_bot_webhook_queue_depth", "Current webhook worker queue depth.", "gauge", strconv.FormatInt(m.queueDepth.Load(), 10))
}

func (m *Metrics) writeDiagnostics(w io.Writer) bool {
	source := m.diagnosticsSource.Load()
	if source == nil {
		return true
	}

	diag := (*source)()

	gauges := []struct {
		name  string
		help  string
		value int64
	}{
		{"chat_bot_webhook_workers_configured", "Configured webhook worker count.", int64(diag.WorkersConfigured)},
		{"chat_bot_webhook_queue_size", "Configured webhook queue size.", int64(diag.QueueSize)},
		{"chat_bot_webhook_pending", "Webhook requests queued and not yet started.", int64(diag.Pending)},
		{"chat_bot_webhook_inflight", "Webhook requests currently being handled.", int64(diag.InFlight)},
	}

	for _, g := range gauges {
		if !writeScalar(w, g.name, g.help, "gauge", strconv.FormatInt(g.value, 10)) {
			return false
		}
	}

	counters := []struct {
		name  string
		help  string
		value uint64
	}{
		{"chat_bot_webhook_enqueue_rejected_total", "Total webhook requests rejected at enqueue time.", diag.EnqueueRejected},
		{"chat_bot_webhook_queue_full_total", "Total webhook requests dropped because the queue was full.", diag.QueueFullCount},
		{"chat_bot_webhook_handler_timeouts_total", "Total webhook handler executions that timed out.", diag.HandlerTimeouts},
	}

	for _, c := range counters {
		if !writeScalar(w, c.name, c.help, "counter", strconv.FormatUint(c.value, 10)) {
			return false
		}
	}

	return true
}

func writeScalar(w io.Writer, name, help, metricType, value string) bool {
	if _, err := fmt.Fprintf(w, "# HELP %s %s\n", name, sanitizeHelp(help)); err != nil {
		return false
	}

	if _, err := fmt.Fprintf(w, "# TYPE %s %s\n", name, metricType); err != nil {
		return false
	}

	if _, err := fmt.Fprintf(w, "%s %s\n", name, value); err != nil {
		return false
	}

	return true
}

type metricLine struct {
	name  string
	help  string
	value uint64
}

func sanitizeHelp(help string) string {
	return strings.ReplaceAll(help, "\n", " ")
}
