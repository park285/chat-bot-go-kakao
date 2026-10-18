package app

import (
	"path/filepath"
	"runtime"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func applyTestWorkerProfile(cfg *config.Config) {
	_, sourceFile, _, ok := runtime.Caller(0)
	if !ok {
		panic("resolve app test helper source path")
	}

	loaded, err := workercontract.LoadProfileFile(
		filepath.Join(filepath.Dir(sourceFile), "..", "config", "testdata", "stack-worker-profile.json"),
		workercontract.Identity{Service: "chatbotgo", Role: "bot", WorkerIDs: []string{"command", "compaction", "draw", "summary", "webhook_inbox"}},
	)
	if err != nil {
		panic(err)
	}

	workers := loaded.Profile.Workers

	cfg.WorkerProfile = &config.BotWorkerProfile{Loaded: loaded}
	if err := workercontract.DecodeWorkerSettingsSet(loaded, map[string]any{
		config.WorkerWebhookInbox: &cfg.WorkerProfile.WebhookInbox,
		config.WorkerCommand:      &cfg.WorkerProfile.Command,
		config.WorkerDraw:         &cfg.WorkerProfile.Draw,
		config.WorkerSummary:      &cfg.WorkerProfile.Summary,
		config.WorkerCompaction:   &cfg.WorkerProfile.Compaction,
	}); err != nil {
		panic(err)
	}

	applyTestInboxWorkerProfile(cfg, workers["webhook_inbox"].Executor.ConfiguredWorkers)
	applyTestMemoryWorkerProfile(cfg, workers)

	cfg.InboxProcessingLease = workercontract.Milliseconds(cfg.WorkerProfile.WebhookInbox.ProcessingLeaseMS)

	cfg.WorkerShutdownTimeout = 30 * time.Second
}

func applyTestInboxWorkerProfile(cfg *config.Config, configuredWorkers int) {
	cfg.WebhookEnqueueTimeout = 30 * time.Second
	cfg.WebhookDedupTTL = 16 * time.Minute
	cfg.WebhookDedupTimeout = 200 * time.Millisecond
	cfg.WebhookMaxBodyBytes = 1 << 20
	cfg.InboxWorkers = configuredWorkers
	cfg.InboxQueueSize = 128
	cfg.InboxJobTimeout = 2 * time.Minute
	cfg.InboxMaxQueueAge = 10 * time.Minute
	cfg.InboxCleanupTimeout = 15 * time.Second
	cfg.InboxFinalizeConcurrency = 16
	cfg.InboxFinalizeCapacity = 144
	cfg.InboxPollInterval = 500 * time.Millisecond
	cfg.InboxClaimBatchSize = 16
	cfg.InboxRetryBaseDelay = time.Second
	cfg.InboxMaxAttempts = 6
	cfg.InboxTerminalRetention = 7 * 24 * time.Hour
	cfg.InboxPruneInterval = 5 * time.Minute
	cfg.InboxPruneBatchSize = 1000
	cfg.InboxPruneMaxBatches = 10
}

func applyTestMemoryWorkerProfile(cfg *config.Config, workers map[string]workercontract.WorkerProfile) {
	cfg.CommandWorkers = workers["command"].Executor.ConfiguredWorkers
	cfg.CommandQueueSize = 100
	cfg.CommandAskJobTimeout = 255 * time.Second
	cfg.CommandImageJobTimeout = 135 * time.Second
	cfg.CommandStockJobTimeout = 4 * time.Minute
	cfg.CommandMaxQueueAge = 30 * time.Second
	cfg.CommandCleanupTimeout = 15 * time.Second
	cfg.CommandFinalizeConcurrency = 10
	cfg.CommandFinalizeCapacity = 110
	cfg.DrawEnabled = workers["draw"].Executor.Enabled
	cfg.DrawWorkers = workers["draw"].Executor.ConfiguredWorkers
	cfg.DrawQueueSize = 32
	cfg.DrawJobTimeout = 10 * time.Minute
	cfg.DrawMaxQueueAge = 30 * time.Second
	cfg.DrawCleanupTimeout = 15 * time.Second
	cfg.DrawCleanupReserve = 15 * time.Second
	cfg.DrawFinalizeConcurrency = 2
	cfg.DrawFinalizeCapacity = 34
	cfg.ChatSummaryWorkers = workers["summary"].Executor.ConfiguredWorkers
	cfg.ChatSummaryQueueSize = 64
	cfg.ChatSummaryJobTimeout = 2 * time.Minute
	cfg.ChatSummaryMaxQueueAge = 30 * time.Second
	cfg.ChatSummaryCleanupTimeout = 15 * time.Second
	cfg.ChatSummaryFinalizeConcurrency = 4
	cfg.ChatSummaryFinalizeCapacity = 68
	cfg.CompactionWorkers = workers["compaction"].Executor.ConfiguredWorkers
	cfg.CompactionQueueSize = 64
	cfg.CompactionJobTimeout = 20 * time.Second
	cfg.CompactionMaxQueueAge = 30 * time.Second
	cfg.CompactionCleanupTimeout = 5 * time.Second
	cfg.CompactionFinalizeConcurrency = 2
	cfg.CompactionFinalizeCapacity = 66
}
