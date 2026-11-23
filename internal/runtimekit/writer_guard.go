package runtimekit

import (
	"context"
	"crypto/rand"
	"errors"
	"fmt"
	"sync"
	"time"

	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

var (
	ErrWriterGuardHeld     = errors.New("postgres writer guard already held")
	ErrWriterGuardLost     = errors.New("postgres writer guard lost")
	errWriterGuardDatabase = errors.New("writer lease database unavailable")
)

const (
	defaultWriterGuardTTL        = 30 * time.Second
	writerGuardRenewMaxAttempts  = 3
	writerGuardRenewRetryDivisor = 12
)

type leaseExecutor interface {
	Exec(context.Context, string, ...any) (pgconn.CommandTag, error)
}

type WriterGuard struct {
	client leaseExecutor
	token  string
	ttl    time.Duration

	stop     chan struct{}
	done     chan struct{}
	lost     chan struct{}
	once     sync.Once
	lostOnce sync.Once
	cancel   context.CancelFunc
	errMu    sync.Mutex
	err      error

	renewMu       sync.Mutex
	leaseDeadline time.Time
}

func AcquireWriterGuard(ctx context.Context, pool *pgxpool.Pool, ttl time.Duration) (*WriterGuard, error) {
	if pool == nil {
		return nil, errors.New("writer guard database unavailable")
	}

	if ttl == 0 {
		ttl = defaultWriterGuardTTL
	}

	ttl = ttl.Truncate(time.Millisecond)
	if ttl < time.Millisecond {
		return nil, errors.New("writer guard ttl below one millisecond")
	}

	token := rand.Text()
	acquireStartedAt := time.Now()
	acquireCtx, release := context.WithDeadline(pgxdb.WithControlAcquire(ctx), acquireStartedAt.Add(ttl))

	defer release()

	tag, err := pool.Exec(acquireCtx, acquireWriterLeaseSQL, token, ttl.Milliseconds())
	if err != nil {
		return nil, errors.Join(errWriterGuardDatabase, acquireCtx.Err())
	}

	if tag.RowsAffected() != 1 {
		return nil, ErrWriterGuardHeld
	}

	if !time.Now().Before(acquireStartedAt.Add(ttl)) {
		return nil, ErrWriterGuardLost
	}

	loopCtx, cancel := context.WithCancel(context.WithoutCancel(ctx))
	guard := &WriterGuard{
		client:        pool,
		token:         token,
		ttl:           ttl,
		stop:          make(chan struct{}),
		done:          make(chan struct{}),
		lost:          make(chan struct{}),
		cancel:        cancel,
		leaseDeadline: acquireStartedAt.Add(ttl),
	}

	go panicguard.Run(nil, goroutinelog.Contract, "postgres_writer_guard_renew", func() {
		guard.renewLoop(loopCtx, acquireStartedAt.Add(ttl/3))
	})

	return guard, nil
}

func (g *WriterGuard) Err() error {
	if g == nil || g.client == nil {
		return ErrWriterGuardLost
	}

	g.errMu.Lock()
	defer g.errMu.Unlock()

	if g.err == nil && !time.Now().Before(g.leaseDeadline) {
		g.err = ErrWriterGuardLost
		g.lostOnce.Do(func() { close(g.lost) })
	}

	return g.err
}

func (g *WriterGuard) Lost() <-chan struct{} {
	if g == nil {
		return nil
	}

	return g.lost
}

func (g *WriterGuard) Done() <-chan struct{} {
	if g == nil {
		return nil
	}

	return g.done
}

func (g *WriterGuard) CloseContext(ctx context.Context) error {
	if g == nil || g.client == nil {
		return nil
	}

	g.once.Do(func() {
		close(g.stop)

		if g.cancel != nil {
			g.cancel()
		}
	})

	if g.done != nil {
		select {
		case <-g.done:
		case <-ctx.Done():
			return fmt.Errorf("wait writer guard renew loop: %w", ctx.Err())
		}
	}

	releaseCtx, cancel := context.WithTimeout(pgxdb.WithControlAcquire(ctx), g.ttl)
	defer cancel()

	if _, err := g.client.Exec(releaseCtx, releaseWriterLeaseSQL, g.token); err != nil {
		return errors.Join(errWriterGuardDatabase, releaseCtx.Err())
	}

	return nil
}

func (g *WriterGuard) recordLoss(err error) {
	if g == nil || err == nil {
		return
	}

	g.errMu.Lock()

	if g.err == nil {
		g.err = err
	}

	g.errMu.Unlock()

	g.lostOnce.Do(func() {
		close(g.lost)
	})
}
