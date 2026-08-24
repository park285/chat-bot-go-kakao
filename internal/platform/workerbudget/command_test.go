package workerbudget

import (
	"strings"
	"testing"
	"time"
)

var askTimeoutBudgetSink AskTimeoutBudget

var imageTimeoutBudgetSink ImageTimeoutBudget

func TestCalculateAskTimeoutBudget(t *testing.T) {
	t.Parallel()

	budget, err := CalculateAskTimeoutBudget(600*time.Second, 15*time.Second, 0)
	if err != nil {
		t.Fatalf("CalculateAskTimeoutBudget(, 0) error = %v", err)
	}

	if budget.StreamTimeout != 600*time.Second || budget.CleanupTimeout != 15*time.Second || budget.Minimum != 615*time.Second {
		t.Fatalf("budget = %#v, want 600s + 15s = 615s", budget)
	}
}

func TestValidateAskTimeoutBoundary(t *testing.T) {
	t.Parallel()

	err := ValidateAskTimeout(614999*time.Millisecond, 600*time.Second, 15*time.Second, 0)
	if err == nil {
		t.Fatal("ValidateAskTimeout(614999ms, 0) error = nil")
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

	if err := ValidateAskTimeout(615*time.Second, 600*time.Second, 15*time.Second, 0); err != nil {
		t.Fatalf("ValidateAskTimeout(615s, 0) error = %v", err)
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

			if _, err := CalculateAskTimeoutBudget(test.stream, test.cleanup, 0); err == nil {
				t.Fatal("CalculateAskTimeoutBudget(, 0) error = nil")
			}
		})
	}
}

func TestCalculateImageTimeoutBudget(t *testing.T) {
	t.Parallel()

	budget, err := CalculateImageTimeoutBudget(10, 15*time.Second, 90*time.Second)
	if err != nil {
		t.Fatalf("CalculateImageTimeoutBudget() error = %v", err)
	}

	if budget.DownloadBudget != 30*time.Second || budget.VisionTimeout != 90*time.Second || budget.ExecutionMargin != 15*time.Second || budget.Minimum != 135*time.Second {
		t.Fatalf("budget = %#v, want 30s + 90s + 15s = 135s", budget)
	}
}

func TestValidateImageTimeoutBoundary(t *testing.T) {
	t.Parallel()

	err := ValidateImageTimeout(134999*time.Millisecond, 10, 15*time.Second, 90*time.Second)
	if err == nil {
		t.Fatal("ValidateImageTimeout(134999ms) error = nil")
	}

	for _, fragment := range []string{
		"command.image_timeout_ms must be >= cumulative_image_download_budget + IMAGE_VISION_TIMEOUT + execution_margin",
		"actual=134999",
		"required=135000",
		"cumulative_image_download_budget=30000",
		"IMAGE_VISION_TIMEOUT=90000",
		"execution_margin=15000",
	} {
		if !strings.Contains(err.Error(), fragment) {
			t.Fatalf("validation error %q does not contain %q", err, fragment)
		}
	}

	if err := ValidateImageTimeout(135*time.Second, 10, 15*time.Second, 90*time.Second); err != nil {
		t.Fatalf("ValidateImageTimeout(135s) error = %v", err)
	}
}

func TestCalculateImageTimeoutBudgetRejectsInvalidAndOverflowInputs(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name     string
		count    int
		download time.Duration
		vision   time.Duration
	}{
		{name: "zero count", download: time.Second, vision: time.Second},
		{name: "over max count", count: MaxReferencedImageCount + 1, download: time.Second, vision: time.Second},
		{name: "zero download", count: 1, vision: time.Second},
		{name: "zero vision", count: 1, download: time.Second},
		{name: "download multiplication overflow", count: 2, download: maxDuration, vision: time.Second},
		{name: "sum overflow", count: 1, download: time.Second, vision: maxDuration},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			if _, err := CalculateImageTimeoutBudget(test.count, test.download, test.vision); err == nil {
				t.Fatal("CalculateImageTimeoutBudget() error = nil")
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
		budget, err := CalculateAskTimeoutBudget(600*time.Second, 15*time.Second, 0)
		if err != nil {
			panic(err)
		}

		askTimeoutBudgetSink = budget
	})
	if allocations != 0 {
		t.Fatalf("CalculateAskTimeoutBudget(, 0) allocations = %.2f, want 0", allocations)
	}
}

func TestCalculateImageTimeoutBudgetAllocationBudget(t *testing.T) {
	allocations := testing.AllocsPerRun(1000, func() {
		budget, err := CalculateImageTimeoutBudget(10, 15*time.Second, 90*time.Second)
		if err != nil {
			panic(err)
		}

		imageTimeoutBudgetSink = budget
	})
	if allocations != 0 {
		t.Fatalf("CalculateImageTimeoutBudget() allocations = %.2f, want 0", allocations)
	}
}

func BenchmarkCalculateAskTimeoutBudget(b *testing.B) {
	b.ReportAllocs()

	for b.Loop() {
		budget, err := CalculateAskTimeoutBudget(600*time.Second, 15*time.Second, 0)
		if err != nil {
			b.Fatalf("CalculateAskTimeoutBudget() error = %v", err)
		}

		askTimeoutBudgetSink = budget
	}
}

func TestAskTimeoutBudgetIncludesGroundingTimeout(t *testing.T) {
	t.Parallel()

	budget, err := CalculateAskTimeoutBudget(600*time.Second, 15*time.Second, 30*time.Second)
	if err != nil {
		t.Fatalf("CalculateAskTimeoutBudget() error = %v", err)
	}

	if budget.GroundingTimeout != 30*time.Second || budget.Minimum != 645*time.Second {
		t.Fatalf("budget = %+v, want grounding 30s and minimum 645s", budget)
	}

	if err := ValidateAskTimeout(644*time.Second, 600*time.Second, 15*time.Second, 30*time.Second); err == nil {
		t.Fatal("ValidateAskTimeout(644s) error = nil, want grounding budget violation")
	}

	if err := ValidateAskTimeout(645*time.Second, 600*time.Second, 15*time.Second, 30*time.Second); err != nil {
		t.Fatalf("ValidateAskTimeout(645s) error = %v", err)
	}

	if _, err := CalculateAskTimeoutBudget(600*time.Second, 15*time.Second, -time.Second); err == nil {
		t.Fatal("CalculateAskTimeoutBudget(negative grounding) error = nil")
	}
}
