package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/park285/iris-client-go/webhook"
)

const (
	defaultTerminalRetention = 7 * 24 * time.Hour
	defaultPruneInterval     = 5 * time.Minute
	defaultPruneBatchSize    = 1000
	defaultPruneMaxBatches   = 10
)

type admissionStore interface {
	Admit(context.Context, *webhook.Message) error
}

type processingStore interface {
	Claim(context.Context, int) (ClaimResult, error)
	MarkSucceeded(context.Context, Item) (Transition, error)
	MarkRetry(context.Context, Item, string, time.Time, int) (Transition, error)
	MarkStaleClaim(context.Context, Item) (Transition, error)
}

type maintenanceStore interface {
	RecoverExpiredClaims(context.Context, time.Time, int) (RecoveryResult, error)
	MarkStaleBefore(context.Context, time.Time) (int64, error)
	PruneTerminalBefore(context.Context, time.Time, int) (int64, error)
	ReadBacklogSnapshot(context.Context) (BacklogSnapshot, error)
}

// Store는 durable webhook admission과 inbox 상태 전이의 영속 경계다.
type Store interface {
	admissionStore
	processingStore
	maintenanceStore
}

// BacklogSnapshot은 아직 managed pool로 전달되지 않은 durable backlog 상태다.
// Dead 계열 필드는 backlog에 포함되지 않는 영구 유실 잔량이므로 Pending/OldestAge에 합산하지 않는다.
type BacklogSnapshot struct {
	Pending           int
	Processing        int
	Dead              int
	OldestAge         time.Duration
	OldestRetryAge    time.Duration
	OldestDeadAge     time.Duration
	terminalRefreshAt time.Time
}

// RuntimeConfig는 durable inbox consumer의 immutable startup policy다.
type RuntimeConfig struct {
	Workers           int
	QueueSize         int
	JobTimeout        time.Duration
	MaxQueueAge       time.Duration
	CleanupTimeout    time.Duration
	PollInterval      time.Duration
	ClaimBatchSize    int
	ProcessingLease   time.Duration
	RetryBaseDelay    time.Duration
	MaxAttempts       int
	TerminalRetention time.Duration
	PruneInterval     time.Duration
	PruneBatchSize    int
	PruneMaxBatches   int
	Logger            *slog.Logger
}

func withDefaultRuntimeConfig(config RuntimeConfig) RuntimeConfig {
	if config.TerminalRetention == 0 {
		config.TerminalRetention = defaultTerminalRetention
	}

	if config.PruneInterval == 0 {
		config.PruneInterval = defaultPruneInterval
	}

	if config.PruneBatchSize == 0 {
		config.PruneBatchSize = defaultPruneBatchSize
	}

	if config.PruneMaxBatches == 0 {
		config.PruneMaxBatches = defaultPruneMaxBatches
	}

	return config
}

func validateRuntimeConfig(config RuntimeConfig) error {
	problems := make([]error, 0, 13)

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

	if config.PollInterval <= 0 {
		problems = append(problems, errors.New("poll interval must be > 0"))
	}

	if config.ClaimBatchSize < 1 {
		problems = append(problems, errors.New("claim batch size must be >= 1"))
	}

	if config.ProcessingLease <= config.MaxQueueAge+config.JobTimeout+config.CleanupTimeout {
		problems = append(problems, errors.New("processing lease must exceed max queue age plus job timeout and cleanup timeout"))
	}

	if config.RetryBaseDelay <= 0 {
		problems = append(problems, errors.New("retry base delay must be > 0"))
	}

	if config.MaxAttempts < 1 {
		problems = append(problems, errors.New("max attempts must be >= 1"))
	}

	if config.TerminalRetention <= 0 {
		problems = append(problems, errors.New("terminal retention must be > 0"))
	}

	if config.PruneInterval <= 0 {
		problems = append(problems, errors.New("prune interval must be > 0"))
	}

	if config.PruneBatchSize < 1 || config.PruneMaxBatches < 1 {
		problems = append(problems, errors.New("prune batch size and max batches must be >= 1"))
	}

	if len(problems) > 0 {
		return fmt.Errorf("invalid webhook inbox runtime config: %w", errors.Join(problems...))
	}

	return nil
}
