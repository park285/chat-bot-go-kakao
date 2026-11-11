package observability

import (
	"io"
	"strconv"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
)

// InboxLabelCount는 inbox가 소유한 닫힌 label 집합의 한 series 값이다.
type InboxLabelCount struct {
	Label string
	Count uint64
}

// InboxDiagnostics는 inbox 저장소 전이와 보존 잔량을 도메인 지표로 전달한다.
// Transitions와 DeadReasons는 inbox가 정한 닫힌 label 집합을 그 순서대로 담는다.
type InboxDiagnostics struct {
	Transitions []InboxLabelCount
	DeadReasons []InboxLabelCount
	DeadRows    int
	// UnresolvedDeadRows는 보존된 dead 행 중 운영상 종결되지 않은 행 수다.
	UnresolvedDeadRows     int
	OldestRetryAge         time.Duration
	OldestDeadAge          time.Duration
	LocalBufferedDepth     int
	OldestLocalBufferedAge time.Duration
}

type webhookInboxMetrics struct {
	mu     sync.RWMutex
	source func() (InboxDiagnostics, bool)
}

func newWebhookInboxMetrics() *webhookInboxMetrics {
	return &webhookInboxMetrics{}
}

func (m *webhookInboxMetrics) SetInboxDiagnosticsSource(source func() (InboxDiagnostics, bool)) {
	if m == nil {
		return
	}

	m.mu.Lock()

	m.source = source
	m.mu.Unlock()
}

func (m *webhookInboxMetrics) writeInboxDiagnostics(w io.Writer) bool {
	if m == nil {
		return true
	}

	m.mu.RLock()

	source := m.source
	m.mu.RUnlock()

	if source == nil {
		return true
	}

	diagnostics, ok := source()
	if !ok {
		return true
	}

	if !writeInboxTransitionCounters(w, diagnostics) {
		return false
	}

	return writeInboxBacklogGauges(w, diagnostics)
}

func writeInboxTransitionCounters(w io.Writer, diagnostics InboxDiagnostics) bool {
	transitions := make([]obsmetrics.CounterSeries, 0, len(diagnostics.Transitions))
	for _, transition := range diagnostics.Transitions {
		transitions = append(transitions, obsmetrics.CounterSeries{
			Labels: obsmetrics.Labels{"transition": transition.Label},
			Value:  transition.Count,
		})
	}

	if !obsmetrics.WriteCounterSeries(
		w,
		"chat_bot_worker_inbox_transitions_total",
		"Durable webhook inbox storage transitions by bounded kind.",
		transitions,
	) {
		return false
	}

	deadReasons := make([]obsmetrics.CounterSeries, 0, len(diagnostics.DeadReasons))
	for _, reason := range diagnostics.DeadReasons {
		deadReasons = append(deadReasons, obsmetrics.CounterSeries{
			Labels: obsmetrics.Labels{"reason": reason.Label},
			Value:  reason.Count,
		})
	}

	return obsmetrics.WriteCounterSeries(
		w,
		"chat_bot_worker_inbox_dead_total",
		"Durable webhook inbox dead-letter transitions by bounded reason.",
		deadReasons,
	)
}

func writeInboxBacklogGauges(w io.Writer, diagnostics InboxDiagnostics) bool {
	return obsmetrics.WriteGauge(
		w,
		"chat_bot_worker_inbox_local_buffer_depth",
		"Locally claimed webhook inbox items waiting for handler start, excluding running attempts. Not additive with the independently sampled shared eligible depth.",
		strconv.Itoa(diagnostics.LocalBufferedDepth),
	) && obsmetrics.WriteGauge(
		w,
		"chat_bot_worker_inbox_local_buffer_oldest_age_seconds",
		"Seconds since claim eligibility of the oldest locally buffered webhook inbox item, excluding running attempts.",
		strconv.FormatFloat(diagnostics.OldestLocalBufferedAge.Seconds(), 'g', -1, 64),
	) && obsmetrics.WriteGauge(
		w,
		"chat_bot_worker_inbox_dead_rows",
		"Current durable webhook inbox rows retained in the dead state.",
		strconv.Itoa(diagnostics.DeadRows),
	) && obsmetrics.WriteGauge(
		w,
		"chat_bot_worker_inbox_unresolved_dead_rows",
		"Current durable webhook inbox dead rows without an operational resolution.",
		strconv.Itoa(diagnostics.UnresolvedDeadRows),
	) && obsmetrics.WriteGauge(
		w,
		"chat_bot_worker_inbox_oldest_retry_age_seconds",
		"Seconds since admission (created_at) of the oldest durable webhook inbox row waiting in retry.",
		strconv.FormatFloat(diagnostics.OldestRetryAge.Seconds(), 'g', -1, 64),
	) && obsmetrics.WriteGauge(
		w,
		"chat_bot_worker_inbox_oldest_dead_age_seconds",
		"Seconds since the terminal transition (completed_at) of the oldest retained durable webhook inbox dead row.",
		strconv.FormatFloat(diagnostics.OldestDeadAge.Seconds(), 'g', -1, 64),
	)
}
