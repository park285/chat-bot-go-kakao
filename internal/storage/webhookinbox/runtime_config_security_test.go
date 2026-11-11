package webhookinbox

import (
	"testing"
	"time"
)

func TestRuntimeConfigRejectsUnsafeMaintenanceSettings(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		mutate func(*RuntimeConfig, *InboxPolicy)
	}{
		{name: "terminal retention", mutate: func(_ *RuntimeConfig, policy *InboxPolicy) { policy.TerminalRetention = -time.Second }},
		{name: "prune interval", mutate: func(config *RuntimeConfig, _ *InboxPolicy) { config.PruneInterval = -time.Second }},
		{name: "prune batch size zero", mutate: func(config *RuntimeConfig, _ *InboxPolicy) { config.PruneBatchSize = 0 }},
		{name: "prune batch size", mutate: func(config *RuntimeConfig, _ *InboxPolicy) { config.PruneBatchSize = -1 }},
		{name: "prune batch size above cap", mutate: func(config *RuntimeConfig, _ *InboxPolicy) { config.PruneBatchSize = maxMaintenanceBatchSize + 1 }},
		{name: "prune max batches zero", mutate: func(config *RuntimeConfig, _ *InboxPolicy) { config.PruneMaxBatches = 0 }},
		{name: "prune max batches", mutate: func(config *RuntimeConfig, _ *InboxPolicy) { config.PruneMaxBatches = -1 }},
		{name: "prune max batches above cap", mutate: func(config *RuntimeConfig, _ *InboxPolicy) { config.PruneMaxBatches = maxMaintenanceBatches + 1 }},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			config := testRuntimeConfig()
			policy := newFakeStore().Policy()
			test.mutate(&config, &policy)

			if err := validateRuntimeConfig(config, policy); err == nil {
				t.Fatal("unsafe maintenance setting must be rejected")
			}
		})
	}
}
