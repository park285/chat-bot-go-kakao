package webhookinbox

import (
	"testing"
	"time"
)

func TestRuntimeConfigRejectsUnsafeMaintenanceSettings(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		mutate func(*RuntimeConfig)
	}{
		{name: "terminal retention", mutate: func(config *RuntimeConfig) { config.TerminalRetention = -time.Second }},
		{name: "prune interval", mutate: func(config *RuntimeConfig) { config.PruneInterval = -time.Second }},
		{name: "prune batch size zero", mutate: func(config *RuntimeConfig) { config.PruneBatchSize = 0 }},
		{name: "prune batch size", mutate: func(config *RuntimeConfig) { config.PruneBatchSize = -1 }},
		{name: "prune batch size above cap", mutate: func(config *RuntimeConfig) { config.PruneBatchSize = maxMaintenanceBatchSize + 1 }},
		{name: "prune max batches zero", mutate: func(config *RuntimeConfig) { config.PruneMaxBatches = 0 }},
		{name: "prune max batches", mutate: func(config *RuntimeConfig) { config.PruneMaxBatches = -1 }},
		{name: "prune max batches above cap", mutate: func(config *RuntimeConfig) { config.PruneMaxBatches = maxMaintenanceBatches + 1 }},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			config := testRuntimeConfig()
			test.mutate(&config)

			if err := validateRuntimeConfig(config); err == nil {
				t.Fatal("unsafe maintenance setting must be rejected")
			}
		})
	}
}
