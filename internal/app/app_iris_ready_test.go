package app

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"
)

type scriptedIrisPinger struct {
	results []error
	calls   int
}

func (p *scriptedIrisPinger) Ping(context.Context) error {
	err := p.results[p.calls]
	p.calls++

	return err
}

// readiness warmer는 Iris 중단 동안 몇 초마다 같은 실패를 관찰하므로, 실패로 바뀔 때와 회복될 때만 남겨야 한다.
func TestIrisReadyProbeLogsOnlyStateTransitions(t *testing.T) {
	t.Parallel()

	down := errors.New("iris down")
	pinger := &scriptedIrisPinger{results: []error{down, down, down, nil, nil, down}}

	var logs bytes.Buffer

	logger := slog.New(slog.NewTextHandler(&logs, nil))
	state := &irisReadyState{}
	probe := irisReadyProbe(pinger, logger, state)

	want := []bool{false, false, false, true, true, false}
	for index, wantReady := range want {
		if got := probe(t.Context()); got != wantReady {
			t.Fatalf("probe %d ready = %v, want %v", index, got, wantReady)
		}
	}

	output := logs.String()
	if got := strings.Count(output, "iris_ready_probe_failed"); got != 2 {
		t.Fatalf("failure logs = %d, want 2 (one per outage):\n%s", got, output)
	}

	if got := strings.Count(output, "iris_ready_probe_recovered"); got != 1 {
		t.Fatalf("recovery logs = %d, want 1:\n%s", got, output)
	}

	if !strings.Contains(output, "failed_probes=3") {
		t.Fatalf("recovery log should count the suppressed failures:\n%s", output)
	}
}

// 관리 채팅의 수동 상태 조회는 상태를 공유하지 않으므로 매 실패를 그대로 남긴다.
func TestIrisReadyProbeWithoutStateLogsEveryFailure(t *testing.T) {
	t.Parallel()

	down := errors.New("iris down")
	pinger := &scriptedIrisPinger{results: []error{down, down}}

	var logs bytes.Buffer

	probe := irisReadyProbe(pinger, slog.New(slog.NewTextHandler(&logs, nil)), nil)
	probe(t.Context())
	probe(t.Context())

	if got := strings.Count(logs.String(), "iris_ready_probe_failed"); got != 2 {
		t.Fatalf("failure logs = %d, want 2:\n%s", got, logs.String())
	}
}
