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
	transitions := make(map[string]uint64, len(diagnostics.Transitions))
	for kind, count := range diagnostics.Transitions {
		transitions[string(kind)] = count
	}

	reasons := make(map[string]uint64, len(diagnostics.DeadReasons))
	for reason, count := range diagnostics.DeadReasons {
		reasons[string(reason)] = count
	}

	return observability.InboxDiagnostics{
		Transitions:            transitions,
		DeadReasons:            reasons,
		DeadRows:               diagnostics.DeadRows,
		UnresolvedDeadRows:     diagnostics.UnresolvedDeadRows,
		OldestRetryAge:         diagnostics.OldestRetryAge,
		OldestDeadAge:          diagnostics.OldestDeadAge,
		LocalBufferedDepth:     diagnostics.LocalBufferedDepth,
		OldestLocalBufferedAge: diagnostics.OldestLocalBufferedAge,
	}
}
