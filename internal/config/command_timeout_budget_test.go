package config

import (
	"strings"
	"testing"
	"time"
)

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

			cfg.AIStreamTimeout = 10 * time.Minute
			cfg.CommandImageJobTimeout = 135 * time.Second
			cfg.ImageVisionTimeout = 90 * time.Second
			cfg.CommandAskJobTimeout = test.ask
			cfg.CommandCleanupTimeout = test.cleanup

			problems := cfg.validateCommandTimeoutBudget()
			if len(problems) != 1 || !strings.Contains(problems[0], test.want) {
				t.Fatalf("validateCommandTimeoutBudget() = %q, want one problem containing %q", problems, test.want)
			}
		})
	}
}
