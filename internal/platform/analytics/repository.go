package analytics

import (
	"context"
	"database/sql"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"sync/atomic"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type Repository struct {
	writer          *workerpool.ManagedPool
	closed          atomic.Bool
	db              *statedb.DB
	logger          *slog.Logger
	recordingErrors atomic.Uint64
	now             func() time.Time
}

func NewRepository(db *statedb.DB, logger *slog.Logger) *Repository {
	return &Repository{db: db, logger: logger, now: time.Now}
}

func (r *Repository) persist(ctx context.Context, observation Observation) {
	cost, complete, version := Estimate(observation)
	u := observation.Usage

	billing, err := jsonv2.Marshal(observation.Billing)
	if err != nil {
		r.recordingErrors.Add(1)

		return
	}

	err = statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		_, execErr := tx.ExecContext(ctx, recordSQL, observation.ID, string(observation.Provider), observation.Model, observation.Operation,
			observation.StartedAt.UnixMilli(), observation.Duration.Milliseconds(), observation.Outcome, u.Reported,
			u.Input, u.Output, u.CachedInput, u.CacheWrite, u.ReasoningOutput, cost, complete, version, observation.SearchRequests, string(billing))
		if execErr != nil {
			return fmt.Errorf("insert observation: %w", execErr)
		}

		return nil
	})
	if err != nil {
		r.recordingErrors.Add(1)

		if r.logger != nil {
			r.logger.Warn("admin_analytics_record_failed")
		}
	}
}

func (r *Repository) Read(ctx context.Context, window string) (Snapshot, error) {
	if r == nil || r.db == nil {
		return Snapshot{}, errors.New("analytics repository unavailable")
	}

	now := r.now().UTC()

	from, bucket, err := Window(window, now)
	if err != nil {
		return Snapshot{}, err
	}

	ctx, cancel := context.WithTimeout(ctx, 5*time.Second)

	defer cancel()

	snapshot, err := r.read(ctx, from, now, bucket, openAIPrices)
	if err != nil {
		return Snapshot{}, err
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

func (r *Repository) read(ctx context.Context, from, to time.Time, bucket time.Duration, prices []tokenPrice) (snapshot Snapshot, err error) {
	tx, err := r.db.Reader().BeginTx(ctx, nil)
	if err != nil {
		return Snapshot{}, fmt.Errorf("read admin analytics: %w", err)
	}

	defer func() {
		if rollbackErr := tx.Rollback(); rollbackErr != nil {
			snapshot, err = Snapshot{}, errors.Join(err, fmt.Errorf("finish admin analytics read: %w", rollbackErr))
		}
	}()

	var since sql.NullInt64

	if err = tx.QueryRowContext(ctx, availableSinceSQL).Scan(&since); err != nil {
		return Snapshot{}, fmt.Errorf("read admin analytics: %w", err)
	}

	aggregation := newAggregation(prices, bucket)

	if err = scanObservations(ctx, tx, from, to, aggregation); err != nil {
		return Snapshot{}, fmt.Errorf("read admin analytics: %w", err)
	}

	snapshot, err = aggregation.snapshot()
	if err != nil {
		return Snapshot{}, fmt.Errorf("aggregate admin analytics: %w", err)
	}

	if since.Valid {
		snapshot.AvailableSince = &since.Int64
	}

	return snapshot, nil
}

func scanObservations(ctx context.Context, tx *sql.Tx, from, to time.Time, aggregation *aggregation) error {
	rows, err := tx.QueryContext(ctx, readSQL, from.UnixMilli(), to.UnixMilli())
	if err != nil {
		return fmt.Errorf("query observations: %w", err)
	}
	defer rows.Close()

	for rows.Next() {
		var row observationRow

		if err := rows.Scan(&row.provider, &row.model, &row.operation, &row.startedAt, &row.durationMS, &row.outcome, &row.reported,
			&row.input, &row.output, &row.cachedInput, &row.cacheWrite, &row.reasoning, &row.cost, &row.complete, &row.priceVersion, &row.search); err != nil {
			return fmt.Errorf("scan observation: %w", err)
		}

		aggregation.add(&row)
	}

	if err := rows.Err(); err != nil {
		return fmt.Errorf("iterate observations: %w", err)
	}

	return nil
}
