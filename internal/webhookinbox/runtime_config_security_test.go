package webhookinbox

import (
	"testing"
	"time"
)

func TestRuntimeConfigRejectsNegativeRetentionSettings(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		mutate func(*RuntimeConfig)
	}{
		{name: "terminal retention", mutate: func(config *RuntimeConfig) { config.TerminalRetention = -time.Second }},
		{name: "prune interval", mutate: func(config *RuntimeConfig) { config.PruneInterval = -time.Second }},
		{name: "prune batch size", mutate: func(config *RuntimeConfig) { config.PruneBatchSize = -1 }},
		{name: "prune max batches", mutate: func(config *RuntimeConfig) { config.PruneMaxBatches = -1 }},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			config := testRuntimeConfig()
			test.mutate(&config)

			if err := validateRuntimeConfig(withDefaultRuntimeConfig(config)); err == nil {
				t.Fatal("negative retention setting must be rejected")
			}
		})
	}
}
