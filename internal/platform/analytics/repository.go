package analytics

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"sync/atomic"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

// Repository는 기존 봇 PostgreSQL pool을 빌리며 연결 수명은 호출자가 소유합니다.
type Repository struct {
	writer          *workerpool.ManagedPool
	closed          atomic.Bool
	pool            *pgxpool.Pool
	logger          *slog.Logger
	recordingErrors atomic.Uint64
	now             func() time.Time
}

// NewRepository는 외부 I/O 없이 recorder와 조회 경계를 준비합니다.
func NewRepository(pool *pgxpool.Pool, logger *slog.Logger) *Repository {
	return &Repository{pool: pool, logger: logger, now: time.Now}
}

func (r *Repository) persist(ctx context.Context, observation Observation) {
	cost, complete, version := Estimate(observation)
	u := observation.Usage

	billing, err := jsonv2.Marshal(observation.Billing)
	if err != nil {
		r.recordingErrors.Add(1)

		return
	}

	_, err = r.pool.Exec(ctx, recordSQL, observation.ID, string(observation.Provider), observation.Model, observation.Operation,
		observation.StartedAt.UTC(), observation.Duration.Milliseconds(), observation.Outcome, u.Reported,
		u.Input, u.Output, u.CachedInput, u.CacheWrite, u.ReasoningOutput, cost, complete, version, observation.SearchRequests, string(billing))
	if err != nil {
		r.recordingErrors.Add(1)

		if r.logger != nil {
			r.logger.Warn("admin_analytics_record_failed")
		}
	}
}

// openAIPricesJSON은 바뀌지 않는 단가표를 첫 조회 때 한 번만 직렬화합니다.
var openAIPricesJSON = sync.OnceValues(func() (string, error) {
	prices, err := jsonv2.Marshal(openAIPrices)

	return string(prices), err
})

// Read는 고정 기간의 수치만 반환하고 DB 장애·계약 위반을 빈 성공으로 바꾸지 않습니다.
func (r *Repository) Read(ctx context.Context, window string) (Snapshot, error) {
	if r == nil || r.pool == nil {
		return Snapshot{}, errors.New("analytics repository unavailable")
	}

	now := r.now().UTC()

	from, bucket, err := Window(window, now)
	if err != nil {
		return Snapshot{}, err
	}

	ctx, cancel := context.WithTimeout(ctx, 5*time.Second)

	defer cancel()

	var raw []byte

	prices, err := openAIPricesJSON()
	if err != nil {
		return Snapshot{}, fmt.Errorf("encode analytics prices: %w", err)
	}

	if err := r.pool.QueryRow(ctx, readSQL, from, now, int64(bucket.Seconds()), prices).Scan(&raw); err != nil {
		return Snapshot{}, fmt.Errorf("read admin analytics: %w", err)
	}

	var snapshot Snapshot

	if err := jsonv2.Unmarshal(raw, &snapshot, jsonv2.RejectUnknownMembers(true)); err != nil {
		return Snapshot{}, fmt.Errorf("decode admin analytics: %w", err)
	}

	if len(snapshot.Groups) > 64 || len(snapshot.Series) > 289 || len(snapshot.RequestSeries) > 289 {
		return Snapshot{}, errors.New("analytics exceeds display limits")
	}

	snapshot.Status = "ok"
	snapshot.Window = window
	snapshot.From = from.UnixMilli()
	snapshot.To = now.UnixMilli()
	snapshot.GeneratedAt = now.UnixMilli()
	snapshot.BucketSeconds = int64(bucket.Seconds())
	snapshot.Coverage = "recorded_calls"
	snapshot.RecordingErrors = r.recordingErrors.Load()

	return snapshot, nil
}
