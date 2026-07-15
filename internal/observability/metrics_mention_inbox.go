package observability

import (
	"io"
	"strconv"

	"github.com/park285/shared-go/pkg/obsmetrics"
)

var mentionDigestItemBuckets = []float64{1, 2, 5, 10, 20, 50}

func newMentionInboxRecordMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_mention_inbox_record_total",
		"Mention inbox admission records by bounded result.",
	)
}

func newMentionInboxResolveMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_mention_inbox_resolve_total",
		"Mention inbox terminal item transitions by bounded reason.",
	)
}

func newMentionDigestClaimMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_mention_digest_claim_total",
		"Mention digest claim decisions by bounded result.",
	)
}

func newMentionDigestSendMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_mention_digest_send_total",
		"Mention digest send outcomes by bounded result.",
	)
}

func newMentionDigestItemsMetric() *obsmetrics.Histogram {
	return obsmetrics.NewHistogram(mentionDigestItemBuckets)
}

func (m *Metrics) ObserveMentionInboxRecord(result string, count int) {
	if m == nil || m.mentionInboxRecord == nil || count <= 0 || !validMentionInboxRecordResult(result) {
		return
	}

	m.mentionInboxRecord.Add(obsmetrics.Labels{"result": result}, uint64(count))
}

func (m *Metrics) ObserveMentionInboxResolve(reason string, count int) {
	if m == nil || m.mentionInboxResolve == nil || count <= 0 || !validMentionInboxResolveReason(reason) {
		return
	}

	m.mentionInboxResolve.Add(obsmetrics.Labels{"reason": reason}, uint64(count))
}

func (m *Metrics) ObserveMentionDigestClaim(result string) {
	if m == nil || m.mentionDigestClaim == nil || !validMentionDigestClaimResult(result) {
		return
	}

	m.mentionDigestClaim.Inc(obsmetrics.Labels{"result": result})
}

func (m *Metrics) ObserveMentionDigestSend(result string) {
	if m == nil || m.mentionDigestSend == nil || !validMentionDigestSendResult(result) {
		return
	}

	m.mentionDigestSend.Inc(obsmetrics.Labels{"result": result})
}

func (m *Metrics) ObserveMentionDigestItems(count int) {
	if m == nil || m.mentionDigestItems == nil || count < 1 || count > 50 {
		return
	}

	m.mentionDigestItems.Observe(float64(count))
}

func (m *Metrics) SetMentionDigestPending(count int) {
	if m == nil {
		return
	}
	if count < 0 {
		count = 0
	}

	m.mentionDigestPending.Store(int64(count))
}

func (m *Metrics) writeMentionInboxMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	for _, counter := range []*obsmetrics.CounterVec{
		m.mentionInboxRecord,
		m.mentionInboxResolve,
		m.mentionDigestClaim,
		m.mentionDigestSend,
	} {
		if counter != nil && !counter.WriteExposition(w) {
			return false
		}
	}

	if m.mentionDigestItems != nil && !obsmetrics.WriteHistogram(
		w,
		"chat_bot_mention_digest_items",
		"Number of mention inbox items rendered into a digest.",
		m.mentionDigestItems.Snapshot(),
	) {
		return false
	}

	return obsmetrics.WriteGauge(
		w,
		"chat_bot_mention_digest_pending",
		"Current bounded snapshot of pending mention inbox items.",
		strconv.FormatInt(m.mentionDigestPending.Load(), 10),
	)
}

func validMentionInboxRecordResult(result string) bool {
	switch result {
	case "stored", "duplicate", "skipped":
		return true
	default:
		return false
	}
}

func validMentionInboxResolveReason(reason string) bool {
	switch reason {
	case "recent_return", "expired", "delivered", "permanent_failure":
		return true
	default:
		return false
	}
}

func validMentionDigestClaimResult(result string) bool {
	switch result {
	case "created", "active_exists", "empty":
		return true
	default:
		return false
	}
}

func validMentionDigestSendResult(result string) bool {
	switch result {
	case "success", "retryable", "permanent":
		return true
	default:
		return false
	}
}
