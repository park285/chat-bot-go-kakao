package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"os"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"
)

var (
	ErrWriterGuardHeld = errors.New("valkey writer guard already held")
	ErrWriterGuardLost = errors.New("valkey writer guard lost")
)

const (
	defaultWriterGuardKey = "chatbot:writer-guard"
	defaultWriterGuardTTL = 30 * time.Second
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

	resp := client.Do(ctx, client.B().Set().Key(key).Value(token).Nx().Px(ttl).Build())
	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return nil, ErrWriterGuardHeld
		}

		return nil, fmt.Errorf("acquire valkey writer guard: %w", err)
	}

	loopCtx, cancel := context.WithCancel(detachedContext(ctx))
	guard := &ValkeyWriterGuard{
		client: client,
		key:    key,
		token:  token,
		ttl:    ttl,
		stop:   make(chan struct{}),
		done:   make(chan struct{}),
		lost:   make(chan struct{}),
		cancel: cancel,
	}

	go RecoverLogged(nil, "valkey_writer_guard_renew", func() {
		guard.renewLoop(loopCtx)
	})

	return guard, nil
}

func (g *ValkeyWriterGuard) Renew(ctx context.Context) error {
	if g == nil || g.client == nil {
		return nil
	}

	err := g.renew(ctx)
	if err != nil {
		g.recordLoss(err)

		return fmt.Errorf("renew valkey writer guard: %w", err)
	}

	return nil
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

func (g *ValkeyWriterGuard) Close() error {
	if err := g.CloseContext(context.Background()); err != nil {
		return fmt.Errorf("close valkey writer guard: %w", err)
	}

	return nil
}

func (g *ValkeyWriterGuard) CloseContext(ctx context.Context) error {
	if g == nil || g.client == nil {
		return nil
	}

	if ctx == nil {
		ctx = context.Background()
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

	err := g.casOwnedKey(ctx, func(builder valkey.Builder) valkey.Completed {
		return builder.Del().Key(g.key).Build()
	})
	if errors.Is(err, ErrWriterGuardLost) {
		return nil
	}

	if err != nil {
		return fmt.Errorf("delete writer guard: %w", err)
	}

	return nil
}

func (g *ValkeyWriterGuard) renewLoop(loopCtx context.Context) {
	defer close(g.done)

	defer func() {
		if r := recover(); r != nil {
			g.recordLoss(fmt.Errorf("%w: renew loop panic: %v", ErrWriterGuardLost, r))

			panic(r)
		}
	}()

	interval := g.ttl / 3
	if interval <= 0 {
		interval = time.Second
	}

	ticker := time.NewTicker(interval)
	defer ticker.Stop()

	if loopCtx == nil {
		loopCtx = context.Background()
	}

	for {
		select {
		case <-ticker.C:
			renewCtx, cancel := context.WithTimeout(loopCtx, interval)
			err := g.renew(renewCtx)

			cancel()

			if err != nil {
				if errors.Is(err, context.Canceled) && loopCtx.Err() != nil {
					return
				}

				g.recordLoss(err)

				return
			}
		case <-g.stop:
			return
		}
	}
}

func (g *ValkeyWriterGuard) renew(ctx context.Context) error {
	if ctx == nil {
		ctx = context.Background()
	}

	if err := g.casOwnedKey(ctx, func(builder valkey.Builder) valkey.Completed {
		return builder.Pexpire().Key(g.key).Milliseconds(g.ttl.Milliseconds()).Build()
	}); err != nil {
		return fmt.Errorf("renew writer guard ttl: %w", err)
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

func (g *ValkeyWriterGuard) casOwnedKey(ctx context.Context, build func(valkey.Builder) valkey.Completed) error {
	if err := g.client.Dedicated(func(dedicated valkey.DedicatedClient) error {
		builder := dedicated.B()
		if err := dedicated.Do(ctx, builder.Watch().Key(g.key).Build()).Error(); err != nil {
			return fmt.Errorf("watch writer guard: %w", err)
		}

		value, err := dedicated.Do(ctx, builder.Get().Key(g.key).Build()).ToString()
		if err != nil {
			_ = dedicated.Do(ctx, builder.Unwatch().Build()).Error()

			if valkey.IsValkeyNil(err) {
				return ErrWriterGuardLost
			}

			return fmt.Errorf("read writer guard: %w", err)
		}

		if value != g.token {
			_ = dedicated.Do(ctx, builder.Unwatch().Build()).Error()
			return ErrWriterGuardLost
		}

		results := dedicated.DoMulti(ctx,
			builder.Multi().Build(),
			build(builder),
			builder.Exec().Build(),
		)
		if len(results) != 3 {
			return fmt.Errorf("writer guard transaction result count = %d, want 3", len(results))
		}

		for index, result := range results {
			if err := result.Error(); err != nil && !valkey.IsValkeyNil(err) {
				return fmt.Errorf("writer guard transaction response %d: %w", index, err)
			}
		}

		if _, err := results[2].ToArray(); err != nil {
			if valkey.IsValkeyNil(err) {
				return ErrWriterGuardLost
			}

			return fmt.Errorf("writer guard transaction exec: %w", err)
		}

		return nil
	}); err != nil {
		return fmt.Errorf("run writer guard transaction: %w", err)
	}

	return nil
}

func defaultWriterGuardToken() string {
	hostname, _ := os.Hostname()
	if hostname == "" {
		hostname = "unknown-host"
	}

	return fmt.Sprintf("%s:%d:%d", hostname, os.Getpid(), time.Now().UTC().UnixNano())
}

func detachedContext(ctx context.Context) context.Context {
	if ctx == nil {
		return context.Background()
	}

	return context.WithoutCancel(ctx)
}
