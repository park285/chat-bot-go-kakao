package observability

import (
	"io"
	"strconv"
	"sync/atomic"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
)

var mentionDigestItemBuckets = []float64{1, 2, 5, 10, 20, 50}

type mentionInboxMetrics struct {
	record      *obsmetrics.CounterVec
	resolve     *obsmetrics.CounterVec
	claim       *obsmetrics.CounterVec
	send        *obsmetrics.CounterVec
	policyBlock *obsmetrics.CounterVec
	items       *obsmetrics.Histogram
	pending     atomic.Int64
}

func newMentionInboxMetrics() *mentionInboxMetrics {
	return &mentionInboxMetrics{
		record:      newMentionInboxRecordMetric(),
		resolve:     newMentionInboxResolveMetric(),
		claim:       newMentionDigestClaimMetric(),
		send:        newMentionDigestSendMetric(),
		policyBlock: newMentionInboxPolicyBlockMetric(),
		items:       newMentionDigestItemsMetric(),
	}
}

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

func newMentionInboxPolicyBlockMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_mention_inbox_policy_block_total",
		"Mention inbox access-policy blocks by bounded phase and scope.",
	)
}

func newMentionDigestItemsMetric() *obsmetrics.Histogram {
	return obsmetrics.NewHistogram(mentionDigestItemBuckets)
}

func (m *mentionInboxMetrics) ObserveMentionInboxRecord(result string, count int) {
	if m == nil || m.record == nil || count <= 0 || !validMentionInboxRecordResult(result) {
		return
	}

	m.record.Add(obsmetrics.Labels{"result": result}, uint64(count))
}

func (m *mentionInboxMetrics) ObserveMentionInboxResolve(reason string, count int) {
	if m == nil || m.resolve == nil || count <= 0 || !validMentionInboxResolveReason(reason) {
		return
	}

	m.resolve.Add(obsmetrics.Labels{"reason": reason}, uint64(count))
}

func (m *mentionInboxMetrics) ObserveMentionDigestClaim(result string) {
	if m == nil || m.claim == nil || !validMentionDigestClaimResult(result) {
		return
	}

	m.claim.Inc(obsmetrics.Labels{"result": result})
}

func (m *mentionInboxMetrics) ObserveMentionDigestSend(result string) {
	if m == nil || m.send == nil || !validMentionDigestSendResult(result) {
		return
	}

	m.send.Inc(obsmetrics.Labels{"result": result})
}

func (m *mentionInboxMetrics) ObserveMentionDigestItems(count int) {
	if m == nil || m.items == nil || count < 1 || count > 50 {
		return
	}

	m.items.Observe(float64(count))
}

func (m *mentionInboxMetrics) ObserveMentionInboxPolicyBlock(phase, scope string, count int) {
	if m == nil || m.policyBlock == nil || count <= 0 || !validMentionInboxPolicyBlock(phase, scope) {
		return
	}

	m.policyBlock.Add(obsmetrics.Labels{"phase": phase, "scope": scope}, uint64(count))
}

func (m *mentionInboxMetrics) SetMentionDigestPending(count int) {
	if m == nil {
		return
	}

	if count < 0 {
		count = 0
	}

	m.pending.Store(int64(count))
}

func (m *mentionInboxMetrics) writeMentionInboxMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	for _, counter := range []*obsmetrics.CounterVec{
		m.record,
		m.resolve,
		m.claim,
		m.send,
		m.policyBlock,
	} {
		if counter != nil && !counter.WriteExposition(w) {
			return false
		}
	}

	if m.items != nil && !obsmetrics.WriteHistogram(
		w,
		"chat_bot_mention_digest_items",
		"Number of mention inbox items rendered into a digest.",
		m.items.Snapshot(),
	) {
		return false
	}

	return obsmetrics.WriteGauge(
		w,
		"chat_bot_mention_digest_pending",
		"Current bounded snapshot of pending mention inbox items.",
		strconv.FormatInt(m.pending.Load(), 10),
	)
}

func validMentionInboxPolicyBlock(phase, scope string) bool {
	phaseValid := phase == "admission" || phase == "delivery"
	scopeValid := scope == "global" || scope == "room" || scope == "user"

	return phaseValid && scopeValid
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
