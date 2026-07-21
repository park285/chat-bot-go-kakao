package config

import (
	"strings"
	"testing"
	"time"
)

func TestCommandAskTimeoutBudgetUsesProviderPlusCleanup(t *testing.T) {
	t.Parallel()

	budget, err := calculateCommandAskTimeoutBudget(600*time.Second, 15*time.Second)
	if err != nil {
		t.Fatalf("calculateCommandAskTimeoutBudget() error = %v", err)
	}

	if budget.Minimum != 615*time.Second {
		t.Fatalf("minimum = %v, want 615s", budget.Minimum)
	}

	if budget.Saturated {
		t.Fatal("ordinary timeout budget unexpectedly saturated")
	}

	if got := minimumCommandAskJobTimeout(600*time.Second, 15*time.Second); got != 615*time.Second {
		t.Fatalf("minimumCommandAskJobTimeout() = %v, want 615s", got)
	}
}

func TestValidateCommandAskTimeoutBoundary(t *testing.T) {
	t.Parallel()

	err := validateCommandAskTimeout(614999*time.Millisecond, 600*time.Second, 15*time.Second)
	if err == nil {
		t.Fatal("validateCommandAskTimeout(614999ms) error = nil")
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

	if err := validateCommandAskTimeout(615000*time.Millisecond, 600*time.Second, 15*time.Second); err != nil {
		t.Fatalf("validateCommandAskTimeout(615000ms) error = %v", err)
	}
}

func TestCommandAskTimeoutBudgetRejectsInvalidInputs(t *testing.T) {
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
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			if _, err := calculateCommandAskTimeoutBudget(test.stream, test.cleanup); err == nil {
				t.Fatal("calculateCommandAskTimeoutBudget() error = nil")
			}

			if got := minimumCommandAskJobTimeout(test.stream, test.cleanup); got != 0 {
				t.Fatalf("minimumCommandAskJobTimeout() = %v, want 0", got)
			}
		})
	}

	if _, err := durationFromMillisecondsChecked("command.ask_timeout_ms", 0); err == nil {
		t.Fatal("durationFromMillisecondsChecked(0) error = nil")
	}

	if _, err := durationFromMillisecondsChecked("command.ask_timeout_ms", -1); err == nil {
		t.Fatal("durationFromMillisecondsChecked(-1) error = nil")
	}
}

func TestCommandAskTimeoutBudgetSaturatesOnOverflow(t *testing.T) {
	t.Parallel()

	budget, err := calculateCommandAskTimeoutBudget(maxCommandTimeoutDuration-time.Nanosecond, 2*time.Nanosecond)
	if err != nil {
		t.Fatalf("calculateCommandAskTimeoutBudget() error = %v", err)
	}

	if budget.Minimum != maxCommandTimeoutDuration || !budget.Saturated {
		t.Fatalf("overflow budget = %#v, want saturated max duration", budget)
	}

	if got := minimumCommandAskJobTimeout(maxCommandTimeoutDuration-time.Nanosecond, 2*time.Nanosecond); got != maxCommandTimeoutDuration {
		t.Fatalf("minimumCommandAskJobTimeout() = %v, want max duration", got)
	}
}

func TestDurationMillisecondsCeilPreservesTimeoutFloor(t *testing.T) {
	t.Parallel()

	if got := durationMillisecondsCeil(time.Second + time.Nanosecond); got != 1001 {
		t.Fatalf("durationMillisecondsCeil() = %d, want 1001", got)
	}

	if got := durationMillisecondsCeil(0); got != 0 {
		t.Fatalf("durationMillisecondsCeil(0) = %d, want 0", got)
	}
}
