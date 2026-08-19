package app

import (
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type inboxDiagnosticsSource interface {
	Diagnostics() webhookinbox.Diagnostics
}

func bindInboxDiagnostics(metrics *observability.Metrics, inbox any) {
	if metrics == nil {
		return
	}

	source, ok := inbox.(inboxDiagnosticsSource)
	if !ok {
		return
	}

	metrics.SetInboxDiagnosticsSource(func() (observability.InboxDiagnostics, bool) {
		return convertInboxDiagnostics(source.Diagnostics()), true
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
		Transitions:    transitions,
		DeadReasons:    reasons,
		DeadRows:       diagnostics.DeadRows,
		OldestRetryAge: diagnostics.OldestRetryAge,
		OldestDeadAge:  diagnostics.OldestDeadAge,
	}
}
