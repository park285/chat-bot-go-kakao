package observability

import (
	"io"
	"strconv"
	"sync"

	"github.com/park285/shared-go/pkg/obsmetrics"
)

type dedupLegacyMetrics struct {
	legacyMu    sync.RWMutex
	legacyReads func() uint64
}

func newDedupLegacyMetrics() *dedupLegacyMetrics {
	return &dedupLegacyMetrics{}
}

func (m *dedupLegacyMetrics) SetDedupLegacyCommittedSource(source func() uint64) {
	if m == nil {
		return
	}

	m.legacyMu.Lock()

	m.legacyReads = source
	m.legacyMu.Unlock()
}

// dedup backend가 없는 구성에서 0을 내보내면 "legacy 값이 모두 소진됐다"는 iris-client-go의
// deprecated dedup 경로 제거 조건을 관측 없이 충족한 것처럼 보이므로, 소스가 없으면 계열
// 자체를 내보내지 않는다.
func (m *dedupLegacyMetrics) writeDedupLegacyCommitted(w io.Writer) bool {
	if m == nil {
		return true
	}

	m.legacyMu.RLock()

	source := m.legacyReads
	m.legacyMu.RUnlock()

	if source == nil {
		return true
	}

	return obsmetrics.WriteGauge(
		w,
		"chat_bot_iris_webhook_dedup_legacy_committed_reads",
		"Instance-local count of legacy set-once dedup values read as committed by the iris-client-go valkeydedup backend; resets to 0 on restart.",
		strconv.FormatUint(source(), 10),
	)
}
