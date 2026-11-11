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
	RecoverExpiredClaims(context.Context, time.Time, int, int) (RecoveryResult, error)
	MarkStaleBefore(context.Context, time.Time, int) (RecoveryResult, error)
	PruneTerminalBefore(context.Context, time.Time, int) (int64, error)
}

type snapshotStore interface {
	ReadActiveBacklogSnapshot(context.Context) (ActiveBacklogSnapshot, error)
	ReadTerminalBacklogSnapshot(context.Context) (TerminalBacklogSnapshot, error)
	ReadReadySnapshot(context.Context) (ReadySnapshot, error)
}

// Store는 durable webhook admission과 inbox 상태 전이의 영속 경계다.
type Store interface {
	admissionStore
	processingStore
	maintenanceStore
	snapshotStore
}

// Dispatcher는 claim한 inbox 메시지를 업무 처리기로 넘기는 inbox 소유 계약이다. 처리 결과는
// 반환값이 아니라 ctx에 실린 processing tracker(ReportProcessingFailure 등)로 보고한다.
type Dispatcher interface {
	HandleMessage(ctx context.Context, msg *webhook.Message)
}

// BacklogSnapshot은 아직 managed pool로 전달되지 않은 durable backlog 상태다.
// Dead 계열 필드는 backlog에 포함되지 않는 영구 유실 잔량이므로 Pending/OldestAge에 합산하지 않는다.
type BacklogSnapshot struct {
	Pending    int
	Processing int
	Dead       int
	// UnresolvedDead는 보존된 Dead 중 운영상 종결 메타데이터가 없는 행 수다.
	UnresolvedDead int
	OldestAge      time.Duration
	OldestRetryAge time.Duration
	OldestDeadAge  time.Duration
}

// ActiveBacklogSnapshot은 짧은 주기로 갱신하는 pending/processing backlog 조회 결과다.
type ActiveBacklogSnapshot struct {
	Pending        int
	Processing     int
	OldestAge      time.Duration
	OldestRetryAge time.Duration
}

// TerminalBacklogSnapshot은 긴 주기로 갱신하는 dead(manual_review) 잔량 조회 결과다.
// 5초 주기 active 조회와 쿼리를 분리해 종단 행 집계가 짧은 주기에 섞이지 않게 한다.
type TerminalBacklogSnapshot struct {
	Dead           int
	UnresolvedDead int
	OldestDeadAge  time.Duration
}

type ReadySnapshot struct {
	Depth     int
	OldestAge time.Duration
}

// RuntimeConfig는 durable inbox consumer의 immutable startup policy다.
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
	ProcessingLease     time.Duration
	RetryBaseDelay      time.Duration
	MaxAttempts         int
	TerminalRetention   time.Duration
	PruneInterval       time.Duration
	PruneBatchSize      int
	PruneMaxBatches     int
	Logger              *slog.Logger
}

func validateRuntimeConfig(config RuntimeConfig) error {
	problems := make([]error, 0, 13)

	problems = append(problems, validateExecutionConfig(config)...)
	problems = append(problems, validateRetryConfig(config)...)
	problems = append(problems, validateMaintenanceConfig(config)...)

	if len(problems) > 0 {
		return fmt.Errorf("invalid webhook inbox runtime config: %w", errors.Join(problems...))
	}

	return nil
}

func validateExecutionConfig(config RuntimeConfig) []error {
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

	if config.ProcessingLease <= config.MaxQueueAge+config.JobTimeout+config.CleanupTimeout {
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

func validateMaintenanceConfig(config RuntimeConfig) []error {
	problems := make([]error, 0, 4)

	if config.TerminalRetention <= 0 {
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
