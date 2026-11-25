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
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

type Repository struct {
	writer          *workerpool.ManagedPool
	closed          atomic.Bool
	pool            *pgxpool.Pool
	logger          *slog.Logger
	recordingErrors atomic.Uint64
	now             func() time.Time
}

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

	_, err = pgxdb.Exec(ctx, r.pool, recordSQL, observation.ID, string(observation.Provider), observation.Model, observation.Operation,
		observation.StartedAt.UTC(), observation.Duration.Milliseconds(), observation.Outcome, u.Reported,
		u.Input, u.Output, u.CachedInput, u.CacheWrite, u.ReasoningOutput, cost, complete, version, observation.SearchRequests, string(billing))
	if err != nil {
		r.recordingErrors.Add(1)

		if r.logger != nil {
			r.logger.Warn("admin_analytics_record_failed")
		}
	}
}

var openAIPricesJSON = sync.OnceValues(func() (string, error) {
	prices, err := jsonv2.Marshal(openAIPrices)

	return string(prices), err
})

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

	if err := pgxdb.QueryRow(ctx, r.pool, readSQL, from, now, int64(bucket.Seconds()), prices).Scan(&raw); err != nil {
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
