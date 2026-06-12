package observability

import (
	"fmt"
	"io"
	"strconv"
)

func (m *Metrics) writeHistograms(w io.Writer) bool {
	histograms := []struct {
		name string
		help string
		hist *histogram
	}{
		{"chat_bot_webhook_handler_duration_seconds", "Webhook message handler execution duration in seconds.", m.handlerDuration},
		{"chat_bot_webhook_enqueue_wait_seconds", "Time a webhook request waited before being enqueued, in seconds.", m.enqueueWait},
		{"chat_bot_webhook_dedup_latency_seconds", "Deduplication check latency in seconds.", m.dedupLatency},
		{"chat_bot_agentmemory_upsert_batch_size", "Number of records submitted per agent memory UpsertBatch call.", m.agentMemoryUpsertBatchSize},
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

func (m *Metrics) writeChatStatsCursorEntries(w io.Writer) bool {
	return writeScalar(w, "chat_bot_chatstats_cursor_entries", "Current number of entries held in the in-memory chat-summary cursor store.", "gauge", strconv.FormatInt(m.chatStatsCursorEntries.Load(), 10))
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
