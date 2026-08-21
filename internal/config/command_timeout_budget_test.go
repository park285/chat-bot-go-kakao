package config

import (
	"strings"
	"testing"
	"time"
)

func TestCommandAskTimeoutBudgetUsesProviderPlusCleanup(t *testing.T) {
	t.Parallel()

	budget, err := calculateCommandAskTimeoutBudget(600*time.Second, 15*time.Second, 0)
	if err != nil {
		t.Fatalf("calculateCommandAskTimeoutBudget(, 0) error = %v", err)
	}

	if budget.Minimum != 615*time.Second {
		t.Fatalf("minimum = %v, want 615s", budget.Minimum)
	}

	if got := minimumCommandAskJobTimeout(600*time.Second, 15*time.Second, 0); got != 615*time.Second {
		t.Fatalf("minimumCommandAskJobTimeout(, 0) = %v, want 615s", got)
	}
}

func TestValidateCommandAskTimeoutBoundary(t *testing.T) {
	t.Parallel()

	err := validateCommandAskTimeout(614999*time.Millisecond, 600*time.Second, 15*time.Second, 0)
	if err == nil {
		t.Fatal("validateCommandAskTimeout(614999ms, 0) error = nil")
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

	if err := validateCommandAskTimeout(615000*time.Millisecond, 600*time.Second, 15*time.Second, 0); err != nil {
		t.Fatalf("validateCommandAskTimeout(615000ms, 0) error = %v", err)
	}
}

func TestCommandImageTimeoutBudgetUsesCumulativeDownloadsAndVision(t *testing.T) {
	t.Parallel()

	budget, err := calculateCommandImageTimeoutBudget(90 * time.Second)
	if err != nil {
		t.Fatalf("calculateCommandImageTimeoutBudget() error = %v", err)
	}

	if budget.DownloadBudget != 30*time.Second || budget.ExecutionMargin != 15*time.Second || budget.Minimum != 135*time.Second {
		t.Fatalf("budget = %#v, want 30s downloads + 90s vision + 15s margin", budget)
	}

	if got := minimumCommandImageJobTimeout(90 * time.Second); got != 135*time.Second {
		t.Fatalf("minimumCommandImageJobTimeout() = %v, want 135s", got)
	}
}

func TestValidateCommandImageTimeoutBoundary(t *testing.T) {
	t.Parallel()

	err := validateCommandImageTimeout(134999*time.Millisecond, 90*time.Second)
	if err == nil || !strings.Contains(err.Error(), "required=135000") {
		t.Fatalf("validateCommandImageTimeout() error = %v, want required=135000", err)
	}

	if err := validateCommandImageTimeout(135*time.Second, 90*time.Second); err != nil {
		t.Fatalf("validateCommandImageTimeout(135s) error = %v", err)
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

			if _, err := calculateCommandAskTimeoutBudget(test.stream, test.cleanup, 0); err == nil {
				t.Fatal("calculateCommandAskTimeoutBudget(, 0) error = nil")
			}

			if got := minimumCommandAskJobTimeout(test.stream, test.cleanup, 0); got != 0 {
				t.Fatalf("minimumCommandAskJobTimeout(, 0) = %v, want 0", got)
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

func TestCommandAskTimeoutBudgetRejectsOverflow(t *testing.T) {
	t.Parallel()

	const maxDuration = time.Duration(1<<63 - 1)

	if _, err := calculateCommandAskTimeoutBudget(maxDuration-time.Nanosecond, 2*time.Nanosecond, 0); err == nil {
		t.Fatal("calculateCommandAskTimeoutBudget(overflow, 0) error = nil")
	}

	if got := minimumCommandAskJobTimeout(maxDuration-time.Nanosecond, 2*time.Nanosecond, 0); got != 0 {
		t.Fatalf("minimumCommandAskJobTimeout(overflow, 0) = %v, want 0", got)
	}
}

func TestConfigValidationAllowsAbsentCommandWorkerProfile(t *testing.T) {
	t.Parallel()

	cfg := &Config{}

	cfg.CLIProxyStreamTimeout = 10 * time.Minute

	if problems := cfg.validateCommandTimeoutBudget(); len(problems) != 0 {
		t.Fatalf("validateCommandTimeoutBudget() = %q, want absent profile accepted", problems)
	}
}

func TestConfigValidationRejectsPartialCommandWorkerProfile(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name    string
		ask     time.Duration
		cleanup time.Duration
		want    string
	}{
		{name: "missing cleanup", ask: 615 * time.Second, want: "command.cleanup_timeout_ms must be positive"},
		{name: "missing ask", cleanup: 15 * time.Second, want: "command.ask_timeout_ms must be positive"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			cfg := &Config{}

			cfg.CLIProxyStreamTimeout = 10 * time.Minute
			cfg.CommandAskJobTimeout = test.ask
			cfg.CommandCleanupTimeout = test.cleanup

			problems := cfg.validateCommandTimeoutBudget()
			if len(problems) != 1 || !strings.Contains(problems[0], test.want) {
				t.Fatalf("validateCommandTimeoutBudget() = %q, want one problem containing %q", problems, test.want)
			}
		})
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
