package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"os"
	"sync"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

var (
	ErrWriterGuardHeld = errors.New("valkey writer guard already held")
	ErrWriterGuardLost = errors.New("valkey writer guard lost")
)

const (
	defaultWriterGuardKey        = "chatbot:writer-guard"
	defaultWriterGuardTTL        = 30 * time.Second
	writerGuardRenewMaxAttempts  = 3
	writerGuardRenewRetryDivisor = 12
)

type ValkeyWriterGuard struct {
	client valkey.Client
	key    string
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

	renewMu        sync.Mutex
	leaseDeadline  time.Time
	now            func() time.Time
	renewRetryWait func(context.Context, time.Duration) error
	renewOwnedKey  func(context.Context) error
}

func AcquireValkeyWriterGuard(ctx context.Context, client valkey.Client, key, token string, ttl time.Duration) (*ValkeyWriterGuard, error) {
	if client == nil {
		return nil, errors.New("valkey writer guard client unavailable")
	}

	if key == "" {
		key = defaultWriterGuardKey
	}

	if token == "" {
		token = defaultWriterGuardToken()
	}

	if ttl <= 0 {
		ttl = defaultWriterGuardTTL
	}

	acquireStartedAt := time.Now()
	resp := client.Do(ctx, client.B().Set().Key(key).Value(token).Nx().Px(ttl).Build())

	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return nil, ErrWriterGuardHeld
		}

		return nil, fmt.Errorf("acquire valkey writer guard: %w", err)
	}

	loopCtx, cancel := context.WithCancel(context.WithoutCancel(ctx))
	now := time.Now
	guard := &ValkeyWriterGuard{
		client:         client,
		key:            key,
		token:          token,
		ttl:            ttl,
		stop:           make(chan struct{}),
		done:           make(chan struct{}),
		lost:           make(chan struct{}),
		cancel:         cancel,
		leaseDeadline:  acquireStartedAt.Add(ttl),
		now:            now,
		renewRetryWait: waitWriterGuardRenewRetry,
	}

	go panicguard.Run(nil, goroutinelog.Contract, "valkey_writer_guard_renew", func() {
		guard.renewLoop(loopCtx)
	})

	return guard, nil
}

func (g *ValkeyWriterGuard) Err() error {
	if g == nil {
		return nil
	}

	g.errMu.Lock()
	defer g.errMu.Unlock()

	return g.err
}

func (g *ValkeyWriterGuard) Lost() <-chan struct{} {
	if g == nil {
		return nil
	}

	return g.lost
}

func (g *ValkeyWriterGuard) Done() <-chan struct{} {
	if g == nil {
		return nil
	}

	return g.done
}

func (g *ValkeyWriterGuard) CloseContext(ctx context.Context) error {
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

	// DELIFEQ는 값이 token일 때만 지운다. 0(key 없음·다른 owner)은 이미 소유권이 없어 해제할 것이 없다는 뜻이다.
	if err := g.client.Do(ctx, g.client.B().Delifeq().Key(g.key).Value(g.token).Build()).Error(); err != nil {
		return fmt.Errorf("delete writer guard: %w", err)
	}

	return nil
}

func (g *ValkeyWriterGuard) recordLoss(err error) {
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

func defaultWriterGuardToken() string {
	hostname, err := os.Hostname()
	if err != nil || hostname == "" {
		hostname = "unknown-host"
	}

	return fmt.Sprintf("%s:%d:%d", hostname, os.Getpid(), time.Now().UTC().UnixNano())
}
