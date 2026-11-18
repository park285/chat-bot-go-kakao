package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	maxMaintenanceBatchSize = 1000
	maxMaintenanceBatches   = 10
)

type admissionStore interface {
	AdmitResult(context.Context, *webhook.Message, []byte) (workercontract.AdmissionResult, error)
}

type processingStore interface {
	Claim(context.Context, int) (ClaimResult, error)
	MarkSucceeded(context.Context, Item) (Transition, error)
	MarkRetry(context.Context, Item, string, time.Time, int) (Transition, error)
	MarkStaleClaim(context.Context, Item) (Transition, error)
	MarkUnattempted(context.Context, Item, time.Time) (Transition, error)
}

type maintenanceStore interface {
	Policy() InboxPolicy
	RecoverExpiredClaims(context.Context, time.Time, int, int) (RecoveryResult, error)
	MarkStaleBefore(context.Context, time.Time, int) (RecoveryResult, error)
	PruneTerminalBefore(context.Context, time.Time, int) (int64, error)
}

type snapshotStore interface {
	ReadActiveBacklogSnapshot(context.Context) (ActiveBacklogSnapshot, error)
	ReadTerminalBacklogSnapshot(context.Context) (TerminalBacklogSnapshot, error)
	ReadReadySnapshot(context.Context) (ReadySnapshot, error)
}

type Store interface {
	admissionStore
	processingStore
	maintenanceStore
	snapshotStore
}

type Dispatcher interface {
	HandleMessage(ctx context.Context, msg *webhook.Message)
}

type BacklogSnapshot struct {
	Dead           int
	UnresolvedDead int
	OldestRetryAge time.Duration
	OldestDeadAge  time.Duration
}

type ActiveBacklogSnapshot struct {
	OldestRetryAge time.Duration
}

type TerminalBacklogSnapshot struct {
	Dead           int
	UnresolvedDead int
	OldestDeadAge  time.Duration
}

type ReadySnapshot struct {
	Depth     int
	OldestAge time.Duration
}

type RuntimeConfig struct {
	Analytics           analytics.Recorder
	WorkerKind          string
	Workers             int
	QueueSize           int
	JobTimeout          time.Duration
	MaxQueueAge         time.Duration
	CleanupTimeout      time.Duration
	FinalizeConcurrency int
	FinalizeCapacity    int
	PollInterval        time.Duration
	ClaimBatchSize      int
	RetryBaseDelay      time.Duration
	MaxAttempts         int
	PruneInterval       time.Duration
	PruneBatchSize      int
	PruneMaxBatches     int
	Logger              *slog.Logger
}

func validateRuntimeConfig(config RuntimeConfig, policy InboxPolicy) error {
	problems := make([]error, 0, 13)

	problems = append(problems, validateExecutionConfig(config, policy)...)
	problems = append(problems, validateRetryConfig(config)...)
	problems = append(problems, validateMaintenanceConfig(config, policy)...)

	if len(problems) > 0 {
		return fmt.Errorf("invalid webhook inbox runtime config: %w", errors.Join(problems...))
	}

	return nil
}

func validateExecutionConfig(config RuntimeConfig, policy InboxPolicy) []error {
	problems := make([]error, 0, 9)

	if config.Workers < 1 {
		problems = append(problems, errors.New("workers must be >= 1"))
	}

	if config.QueueSize < 1 {
		problems = append(problems, errors.New("queue size must be >= 1"))
	}

	if config.JobTimeout <= 0 {
		problems = append(problems, errors.New("job timeout must be > 0"))
	}

	if config.MaxQueueAge <= 0 {
		problems = append(problems, errors.New("max queue age must be > 0"))
	}

	if config.CleanupTimeout <= 0 {
		problems = append(problems, errors.New("cleanup timeout must be > 0"))
	}

	if config.FinalizeConcurrency < 1 {
		problems = append(problems, errors.New("finalize concurrency must be >= 1"))
	}

	if config.FinalizeCapacity < config.FinalizeConcurrency {
		problems = append(problems, errors.New("finalize capacity must be >= finalize concurrency"))
	}

	if config.PollInterval <= 0 {
		problems = append(problems, errors.New("poll interval must be > 0"))
	}

	if config.ClaimBatchSize < 1 {
		problems = append(problems, errors.New("claim batch size must be >= 1"))
	}

	if policy.Lease <= config.MaxQueueAge+config.JobTimeout+config.CleanupTimeout {
		problems = append(problems, errors.New("processing lease must exceed max queue age plus job timeout and cleanup timeout"))
	}

	return problems
}

func validateRetryConfig(config RuntimeConfig) []error {
	problems := make([]error, 0, 2)

	if config.RetryBaseDelay <= 0 {
		problems = append(problems, errors.New("retry base delay must be > 0"))
	}

	if config.MaxAttempts < 1 {
		problems = append(problems, errors.New("max attempts must be >= 1"))
	}

	return problems
}

func validateMaintenanceConfig(config RuntimeConfig, policy InboxPolicy) []error {
	problems := make([]error, 0, 4)

	if policy.TerminalRetention <= 0 {
		problems = append(problems, errors.New("terminal retention must be > 0"))
	}

	if config.PruneInterval <= 0 {
		problems = append(problems, errors.New("prune interval must be > 0"))
	}

	if config.PruneBatchSize < 1 || config.PruneBatchSize > maxMaintenanceBatchSize {
		problems = append(problems, errors.New("maintenance batch size must be between 1 and 1000"))
	}

	if config.PruneMaxBatches < 1 || config.PruneMaxBatches > maxMaintenanceBatches {
		problems = append(problems, errors.New("maintenance max batches must be between 1 and 10"))
	}

	return problems
}
