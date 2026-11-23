package memoryv2

import (
	"errors"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

var errRepositoryUnavailable = errors.New("session memory v2 repository unavailable")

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

type Repository struct {
	pool                   *pgxpool.Pool
	estimator              TokenEstimator
	now                    func() time.Time
	recentEmergencyCeiling int
}

func NewRepository(pool *pgxpool.Pool, estimator TokenEstimator, recentEmergencyCeiling int) *Repository {
	if estimator == nil {
		estimator = RoughEstimator{}
	}

	if recentEmergencyCeiling <= 0 {
		recentEmergencyCeiling = DefaultRecentEmergencyCeiling
	}

	return &Repository{
		pool:                   pool,
		estimator:              estimator,
		now:                    func() time.Time { return time.Now().UTC() },
		recentEmergencyCeiling: recentEmergencyCeiling,
	}
}
