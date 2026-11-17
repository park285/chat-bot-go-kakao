package main

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/panicguard"
)

const (
	backendQuery    = "SELECT pg_backend_pid()"
	cachedQuery     = "SELECT pg_backend_pid(), $1::integer"
	preparedClients = 6
)

func rollback(ctx context.Context, tx pgx.Tx, result error) error {
	return mergeFailure(result, "rollback pinned backend", tx.Rollback(ctx))
}

func cachedValue(ctx context.Context, conn *pgx.Conn, value int) (int, error) {
	var pid, got int

	if err := conn.QueryRow(ctx, cachedQuery, value).Scan(&pid, &got); err != nil || got != value {
		return 0, failure("cached statement result", err)
	}

	return pid, nil
}

func preparedSwitch(ctx context.Context, admin *pgx.Conn) (result error) {
	first, err := runtimeConnect(ctx, initial)
	if err != nil {
		return failure("prepared first frontend", err)
	}

	defer func() { result = closeConn(ctx, first, result) }()

	second, err := runtimeConnect(ctx, initial)
	if err != nil {
		return failure("prepared second frontend", err)
	}

	defer func() { result = closeConn(ctx, second, result) }()

	before, err := cachedValue(ctx, first, 11)
	if err != nil {
		return err
	}

	tx, err := second.Begin(ctx)
	if err != nil {
		return failure("pin cached backend", err)
	}

	defer func() { result = rollback(ctx, tx, result) }()

	var holder int

	if err = tx.QueryRow(ctx, backendQuery).Scan(&holder); err != nil {
		return failure("pinned backend identity", err)
	}

	after, err := cachedValue(ctx, first, 22)
	if err != nil {
		return err
	}

	if before == after || holder != before {
		return errors.New("cached query did not prove a backend switch")
	}

	fmt.Println("PASS cache_statement on proven backend switch")

	var terminated bool

	if err = admin.QueryRow(ctx, "SELECT pg_terminate_backend($1, 3000)", after).Scan(&terminated); err != nil || !terminated {
		return failure("terminate cached backend", err)
	}

	before, err = cachedValue(ctx, first, 33)
	if err != nil {
		return err
	}

	if before == after || before == holder {
		return errors.New("backend replacement did not reprepare on a new backend")
	}

	return nil
}

func preparedWorker(ctx context.Context, i int, markReady func(), start <-chan struct{}) (result error) {
	defer markReady()

	conn, err := runtimeConnect(ctx, initial)
	if err != nil {
		return failure("concurrent frontend", err)
	}

	defer func() { result = closeConn(ctx, conn, result) }()

	if _, err = conn.Prepare(ctx, "same_name", fmt.Sprintf("SELECT $1::integer + %d", i)); err != nil {
		return failure("concurrent prepare", err)
	}

	markReady()
	<-start

	for n := range 30 {
		var got int

		if err = conn.QueryRow(ctx, "same_name", n).Scan(&got); err != nil {
			return failure("concurrent named statement", err)
		}

		if got != n+i {
			return errors.New("equal prepared name crossed SQL identities")
		}
	}

	return nil
}

func concurrentPrepared(ctx context.Context) error {
	var wg sync.WaitGroup

	var results [preparedClients + 1]error

	start := make(chan struct{})
	ready := make(chan struct{}, preparedClients)
	logger := slog.New(slog.DiscardHandler)

	for i := range preparedClients {
		wg.Go(func() {
			markReady := sync.OnceFunc(func() { ready <- struct{}{} })

			workerErr := panicguard.RunE(logger, panicguard.LogContract{Message: "fixture_panic", NameKey: "step"}, "prepared", func() error {
				results[i] = preparedWorker(ctx, i, markReady, start)

				return nil
			})

			results[i] = mergeFailure(results[i], "concurrent prepared worker panic", workerErr)
		})
	}

barrier:
	for range preparedClients {
		select {
		case <-ready:
		case <-ctx.Done():
			results[preparedClients] = failure("concurrent prepare barrier", ctx.Err())

			break barrier
		}
	}

	close(start)
	wg.Wait()

	return errors.Join(results[:]...)
}

func prepared(ctx context.Context, admin *pgx.Conn) (result error) {
	if err := preparedSwitch(ctx, admin); err != nil {
		return err
	}

	if err := concurrentPrepared(ctx); err != nil {
		return err
	}

	conn, err := runtimeConnect(ctx, initial)
	if err != nil {
		return failure("frontend reconnect", err)
	}

	defer func() { result = closeConn(ctx, conn, result) }()

	if _, err = cachedValue(ctx, conn, 44); err != nil {
		return err
	}

	fmt.Println("PASS server replacement, concurrent equal names/different SQL, frontend reconnect/reprepare")

	return nil
}

func openPool(ctx context.Context, size int, statement, idle, lock string) (*pgxpool.Pool, error) {
	password, err := readPassword(initial)
	if err != nil {
		return nil, err
	}

	pool, err := pgxdb.OpenPool(ctx, pgxdb.Config{
		Host: poolerHost, Port: 6432, User: runtimeRole, Password: password, Name: runtimeDB,
		SSLMode: verifyFull, SSLRootCert: "/fixture/ca.crt", QueryExecMode: "cache_statement",
	}, pgxdb.Options{
		Logger: slog.New(slog.DiscardHandler),
		Pool: pgxdb.PoolConfig{
			MaxConns: size, ConnMaxLifetime: time.Hour, ConnMaxIdleTime: 15 * time.Minute,
			AcquirePingTimeout: time.Second,
		},
		Ping: pgxdb.PingConfig{PingTimeout: 5 * time.Second},
		RuntimeParams: map[string]string{
			"statement_timeout": statement, "idle_in_transaction_session_timeout": idle,
			"lock_timeout": lock, "application_name": "chatbotgo-native-fixture",
		},
		AcquirePolicy: &pgxdb.AcquirePolicy{ReservedConns: 1, Timeout: 5 * time.Second},
		CancelRequest: &pgxdb.CancelRequestConfig{CancelRequestDelay: 0, DeadlineDelay: time.Second},
	})
	if err != nil {
		return nil, failure("open runtime pool", err)
	}

	return pool, nil
}

func timing(ctx context.Context) error {
	normal, err := openPool(ctx, 2, "10s", "5min", "0")
	if err != nil {
		return failure("actual startup RuntimeParams 10s/5min/0", err)
	}
	defer normal.Close()

	short, err := openPool(ctx, 2, "100ms", "2s", "50ms")
	if err != nil {
		return failure("short startup RuntimeParams", err)
	}
	defer short.Close()

	var sharedPID int

	for range 4 {
		for _, item := range []struct {
			pool                  *pgxpool.Pool
			statement, idle, lock string
		}{
			{short, "100ms", "2s", "50ms"}, {normal, "10s", "5min", "0"},
		} {
			var statement, idle, lock string

			var pid int

			if err = item.pool.QueryRow(ctx, "SELECT current_setting('statement_timeout'), current_setting('idle_in_transaction_session_timeout'), current_setting('lock_timeout'), pg_backend_pid()").Scan(&statement, &idle, &lock, &pid); err != nil {
				return failure("startup parameter SQL", err)
			}

			if statement != item.statement || idle != item.idle || lock != item.lock {
				return fmt.Errorf("startup timeouts leaked: backend_pid=%d statement=%s want=%s idle=%s want=%s lock=%s want=%s",
					pid, statement, item.statement, idle, item.idle, lock, item.lock)
			}

			if sharedPID != 0 && pid != sharedPID {
				return errors.New("timeout isolation did not exercise a shared backend")
			}

			sharedPID = pid
		}
	}

	if recoveryErr := timeoutRecovery(ctx, normal, short); recoveryErr != nil {
		return recoveryErr
	}

	fmt.Println("PASS startup timeout values, server timeout, client cancellation and cross-client isolation")

	return nil
}

func timeoutRecovery(ctx context.Context, normal, short *pgxpool.Pool) error {
	if _, err := short.Exec(ctx, "SELECT pg_sleep(0.3)"); sqlstate(err) != "57014" {
		return failure("server statement timeout", err)
	}

	if _, err := normal.Exec(ctx, "SELECT pg_sleep(0.2)"); err != nil {
		return failure("timeout contamination", err)
	}

	cancelCtx, cancel := context.WithTimeout(ctx, 100*time.Millisecond)

	_, err := normal.Exec(cancelCtx, "SELECT pg_sleep(3)")

	cancel()

	if err == nil {
		return errors.New("cancel did not stop query")
	}

	if _, err = short.Exec(ctx, "SELECT 1"); err != nil {
		return failure("cancel contaminated other client", err)
	}

	if _, err = normal.Exec(ctx, "SELECT pg_sleep(0.2)"); err != nil {
		return failure("cancel recovery", err)
	}

	return nil
}

type pinnedBackends struct {
	held []pgx.Tx
	pids map[int]bool
}

func (p *pinnedBackends) pin(ctx context.Context, tx pgx.Tx) error {
	p.held = append(p.held, tx)

	var pid int

	if err := tx.QueryRow(ctx, backendQuery).Scan(&pid); err != nil {
		return failure("SQL backend pin", err)
	}

	p.pids[pid] = true

	return nil
}

func (p *pinnedBackends) saturate(ctx context.Context, pool *pgxpool.Pool, count int) error {
	for range count {
		tx, err := pool.Begin(ctx)
		if err != nil {
			return failure("ordinary pool saturation", err)
		}

		if pinErr := p.pin(ctx, tx); pinErr != nil {
			return pinErr
		}
	}

	queued, cancel := context.WithTimeout(ctx, 100*time.Millisecond)
	defer cancel()

	_, err := pool.Exec(queued, "SELECT 1")
	if !errors.Is(err, context.DeadlineExceeded) {
		return failure("ordinary query consumed control reserve", err)
	}

	return nil
}

func (p *pinnedBackends) reserve(ctx context.Context, pool *pgxpool.Pool) error {
	controlCtx, cancel := context.WithTimeout(pgxdb.WithControlAcquire(ctx), 2*time.Second)
	defer cancel()

	tx, err := pool.Begin(controlCtx)
	if err != nil {
		return failure("reserved control begin", err)
	}

	p.held = append(p.held, tx)

	var pid, value int

	if err = tx.QueryRow(controlCtx, "SELECT pg_backend_pid(), 42").Scan(&pid, &value); err != nil || value != 42 {
		return failure("reserved control actual SQL within 2s", err)
	}

	p.pids[pid] = true

	return nil
}

func control(ctx context.Context, admin *pgx.Conn) (result error) {
	metadata, err := openPool(ctx, 8, "10s", "5min", "0")
	if err != nil {
		return failure("metadata pool", err)
	}
	defer metadata.Close()

	quota, err := openPool(ctx, 4, "10s", "5min", "0")
	if err != nil {
		return failure("quota pool", err)
	}
	defer quota.Close()

	var roleCheck *pgx.Conn

	pinned := pinnedBackends{held: make([]pgx.Tx, 0, 13), pids: make(map[int]bool, 13)}

	defer func() {
		for _, tx := range pinned.held {
			result = rollback(ctx, tx, result)
		}

		if roleCheck != nil {
			result = closeConn(ctx, roleCheck, result)
		}
	}()

	if saturationErr := pinned.saturate(ctx, metadata, 7); saturationErr != nil {
		return saturationErr
	}

	if saturationErr := pinned.saturate(ctx, quota, 3); saturationErr != nil {
		return saturationErr
	}

	roleCheck, err = runtimeConnect(ctx, initial)
	if err != nil {
		return failure("role-check frontend", err)
	}

	roleTx, err := roleCheck.Begin(ctx)
	if err != nil {
		return failure("role-check backend pin", err)
	}

	if pinErr := pinned.pin(ctx, roleTx); pinErr != nil {
		return pinErr
	}

	for _, pool := range []*pgxpool.Pool{metadata, quota} {
		if reserveErr := pinned.reserve(ctx, pool); reserveErr != nil {
			return reserveErr
		}
	}

	return pinned.checkCapacity(ctx, admin)
}

func (p *pinnedBackends) checkCapacity(ctx context.Context, admin *pgx.Conn) error {
	var backendCount int

	if err := admin.QueryRow(ctx, "SELECT count(*) FROM pg_stat_activity WHERE usename = 'chatbot_runtime' AND datname = 'chatbot'").Scan(&backendCount); err != nil {
		return failure("backend capacity observation", err)
	}

	if len(p.pids) != 13 || backendCount != 13 {
		return errors.New("expected ten ordinary + two control + one role-check backends within cap13")
	}

	fmt.Println("PASS metadata8/quota4 reserve SQL with ordinary10 and role-check1 pinned; backends13")

	return nil
}
