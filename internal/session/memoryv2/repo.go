package memoryv2

import (
	"context"
	"errors"
	"log/slog"
	"time"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

var errRepositoryUnavailable = errors.New("session memory v2 repository unavailable")

type Repository interface {
	LoadOrMigrate(ctx context.Context, sid string) (memtypes.Snapshot, error)
	AppendExchange(ctx context.Context, params AppendParams) (memtypes.RecentMeta, error)
	RemoveAppliedExchange(ctx context.Context, sid, idempotencyKey string) error
	CommitCompaction(ctx context.Context, params CommitParams) (memtypes.Snapshot, error)
	DeleteSessionBundle(ctx context.Context, sid string) error
}

type AppendParams struct {
	SID            string
	RoomID         string
	UserID         string
	IdempotencyKey string
	UserTurn       memtypes.Turn
	AssistTurn     memtypes.Turn
	Usage          memtypes.RequestUsage
	TTLSeconds     int
	Model          string
	ManagedSession bool
}

type CommitParams struct {
	SID                   string
	NewStateJSON          string
	StateHash             string
	NextSummaryVersion    int64
	NextSegmentSeq        int64
	BatchTurns            int
	BatchExchanges        int
	CompactedReplayTokens int
	ExpectedFirstRawJSON  string
	ExpectedLastRawJSON   string
	FromTurnID            int64
	ToTurnID              int64
	FromExchangeID        int64
	ToExchangeID          int64
	PatchJSON             string
	SegmentSummary        string
	CheckpointStateJSON   string
	TTLSeconds            int
	SegmentsMaxLen        int
}

type ValkeyRepository struct {
	client                 valkey.Client
	estimator              TokenEstimator
	now                    func() time.Time
	recentEmergencyCeiling int
	logger                 *slog.Logger
	catalogRefreshInterval time.Duration
	catalogRefreshLast     catalogRefreshThrottle
	sessionLocks           *SessionLocker
}

func (r *ValkeyRepository) SetLogger(logger *slog.Logger) {
	if r == nil {
		return
	}

	r.logger = logger
}

func NewValkeyRepository(client valkey.Client, estimator TokenEstimator, recentEmergencyCeiling int) *ValkeyRepository {
	if estimator == nil {
		estimator = RoughEstimator{}
	}

	if recentEmergencyCeiling <= 0 {
		recentEmergencyCeiling = DefaultRecentEmergencyCeiling
	}

	return &ValkeyRepository{
		client:                 client,
		estimator:              estimator,
		now:                    func() time.Time { return time.Now().UTC() },
		recentEmergencyCeiling: recentEmergencyCeiling,
		catalogRefreshInterval: defaultCatalogRefreshInterval,
		sessionLocks:           DefaultSessionLocker(),
	}
}

func (r *ValkeyRepository) clientOrError() (valkey.Client, error) {
	if r == nil || r.client == nil {
		return nil, errRepositoryUnavailable
	}

	if r.estimator == nil {
		r.estimator = RoughEstimator{}
	}

	if r.now == nil {
		r.now = func() time.Time { return time.Now().UTC() }
	}

	if r.recentEmergencyCeiling <= 0 {
		r.recentEmergencyCeiling = DefaultRecentEmergencyCeiling
	}

	if r.sessionLocks == nil {
		r.sessionLocks = DefaultSessionLocker()
	}

	return r.client, nil
}
