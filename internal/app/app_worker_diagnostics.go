package app

import (
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func bindInboxDiagnostics(metrics *observability.Metrics, diagnostics func() webhookinbox.Diagnostics) {
	if metrics == nil || diagnostics == nil {
		return
	}

	metrics.SetInboxDiagnosticsSource(func() (observability.InboxDiagnostics, bool) {
		return convertInboxDiagnostics(diagnostics()), true
	})
}

func convertInboxDiagnostics(diagnostics webhookinbox.Diagnostics) observability.InboxDiagnostics {
	return observability.InboxDiagnostics{
		Transitions:            inboxLabelCounts(diagnostics.TransitionCounts()),
		DeadReasons:            inboxLabelCounts(diagnostics.DeadReasonCounts()),
		DeadRows:               diagnostics.DeadRows,
		UnresolvedDeadRows:     diagnostics.UnresolvedDeadRows,
		OldestRetryAge:         diagnostics.OldestRetryAge,
		OldestDeadAge:          diagnostics.OldestDeadAge,
		LocalBufferedDepth:     diagnostics.LocalBufferedDepth,
		OldestLocalBufferedAge: diagnostics.OldestLocalBufferedAge,
	}
}

func inboxLabelCounts(counts []webhookinbox.LabelCount) []observability.InboxLabelCount {
	converted := make([]observability.InboxLabelCount, len(counts))
	for index, count := range counts {
		converted[index] = observability.InboxLabelCount(count)
	}

	return converted
}
