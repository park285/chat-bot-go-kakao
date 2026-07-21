package workerbudget

import (
	"strings"
	"testing"
	"time"
)

var askTimeoutBudgetSink AskTimeoutBudget

func TestCalculateAskTimeoutBudget(t *testing.T) {
	t.Parallel()

	budget, err := CalculateAskTimeoutBudget(600*time.Second, 15*time.Second)
	if err != nil {
		t.Fatalf("CalculateAskTimeoutBudget() error = %v", err)
	}

	if budget.StreamTimeout != 600*time.Second || budget.CleanupTimeout != 15*time.Second || budget.Minimum != 615*time.Second {
		t.Fatalf("budget = %#v, want 600s + 15s = 615s", budget)
	}
}

func TestValidateAskTimeoutBoundary(t *testing.T) {
	t.Parallel()

	err := ValidateAskTimeout(614999*time.Millisecond, 600*time.Second, 15*time.Second)
	if err == nil {
		t.Fatal("ValidateAskTimeout(614999ms) error = nil")
	}

	for _, fragment := range []string{
		"command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms",
		"actual=614999",
		"required=615000",
		"CLIPROXY_STREAM_TIMEOUT=600000",
		"command.cleanup_timeout_ms=15000",
	} {
		if !strings.Contains(err.Error(), fragment) {
			t.Fatalf("validation error %q does not contain %q", err, fragment)
		}
	}

	if err := ValidateAskTimeout(615*time.Second, 600*time.Second, 15*time.Second); err != nil {
		t.Fatalf("ValidateAskTimeout(615s) error = %v", err)
	}
}

func TestCalculateAskTimeoutBudgetRejectsInvalidAndOverflowInputs(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name    string
		stream  time.Duration
		cleanup time.Duration
	}{
		{name: "zero stream", cleanup: time.Second},
		{name: "negative stream", stream: -time.Second, cleanup: time.Second},
		{name: "zero cleanup", stream: time.Second},
		{name: "negative cleanup", stream: time.Second, cleanup: -time.Second},
		{name: "overflow", stream: maxDuration - time.Nanosecond, cleanup: 2 * time.Nanosecond},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			if _, err := CalculateAskTimeoutBudget(test.stream, test.cleanup); err == nil {
				t.Fatal("CalculateAskTimeoutBudget() error = nil")
			}
		})
	}
}

func TestDurationMillisecondConversions(t *testing.T) {
	t.Parallel()

	duration, err := DurationFromMilliseconds("timeout", 615000)
	if err != nil || duration != 615*time.Second {
		t.Fatalf("DurationFromMilliseconds() = %v, %v, want 615s, nil", duration, err)
	}

	milliseconds, err := MillisecondsCeil("timeout", time.Second+time.Nanosecond)
	if err != nil || milliseconds != 1001 {
		t.Fatalf("MillisecondsCeil() = %d, %v, want 1001, nil", milliseconds, err)
	}

	for _, value := range []int{0, -1} {
		if _, err := DurationFromMilliseconds("timeout", value); err == nil {
			t.Fatalf("DurationFromMilliseconds(%d) error = nil", value)
		}
	}

	if _, err := MillisecondsCeil("timeout", 0); err == nil {
		t.Fatal("MillisecondsCeil(0) error = nil")
	}
}

func TestCalculateAskTimeoutBudgetAllocationBudget(t *testing.T) {
	allocations := testing.AllocsPerRun(1000, func() {
		budget, err := CalculateAskTimeoutBudget(600*time.Second, 15*time.Second)
		if err != nil {
			panic(err)
		}

		askTimeoutBudgetSink = budget
	})
	if allocations != 0 {
		t.Fatalf("CalculateAskTimeoutBudget() allocations = %.2f, want 0", allocations)
	}
}

func BenchmarkCalculateAskTimeoutBudget(b *testing.B) {
	b.ReportAllocs()

	for b.Loop() {
		budget, _ := CalculateAskTimeoutBudget(600*time.Second, 15*time.Second)

		askTimeoutBudgetSink = budget
	}
}
