package app

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/park285/shared-go/sqlite/sqlitestore"
	"github.com/park285/shared-go/v2/pkg/runtime/lifecycle"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

const stateExpiryBatch = 512

type stateExpiryDomain struct {
	name  string
	prune func(context.Context, *statedb.Tx, int) (int64, error)
}

func (a *App) pruneExpiredState(ctx context.Context) {
	domains := []stateExpiryDomain{
		{name: "nonce", prune: a.pruneExpiredNonce},
		{name: "catalog", prune: session.PruneExpired},
		{name: "context", prune: memoryv2.PruneExpired},
		{name: "draw", prune: draw.PruneExpired},
		{name: "observed", prune: observed.PruneExpired},
		{name: "abuse", prune: abuse.PruneExpired},
		{name: "audit", prune: a.adminAudit.PruneExpired},
	}

	a.pruneStateDomains(ctx, domains)

	err := lifecycle.RunTickerLoop(ctx, time.Minute, func(tickCtx context.Context) error {
		a.pruneStateDomains(tickCtx, domains)

		return nil
	})
	if err != nil && ctx.Err() == nil {
		a.logger.Warn("state_expiry_stopped", slog.Any("error", err))
	}
}

func (a *App) pruneStateDomains(ctx context.Context, domains []stateExpiryDomain) {
	for _, domain := range domains {
		if ctx.Err() != nil {
			return
		}

		if err := a.pruneStateDomain(ctx, domain); err != nil && ctx.Err() == nil {
			a.logger.Warn("state_expiry_failed", slog.String("domain", domain.name))
		}
	}
}

func (a *App) pruneStateDomain(ctx context.Context, domain stateExpiryDomain) error {
	bounded, cancel := context.WithTimeout(ctx, 3*time.Second)
	defer cancel()

	err := statedb.Write(bounded, a.stateDB, func(tx *statedb.Tx) error {
		_, err := domain.prune(bounded, tx, stateExpiryBatch)

		return err
	})
	if err != nil {
		return fmt.Errorf("prune %s state: %w", domain.name, err)
	}

	return nil
}

func (a *App) pruneExpiredNonce(ctx context.Context, tx *statedb.Tx, limit int) (int64, error) {
	store, err := sqlitestore.New(a.stateDB, sqlitestore.Options{Scope: webhookinbox.Scope})
	if err != nil {
		return 0, fmt.Errorf("open nonce storage for expiry: %w", err)
	}

	count, err := store.WithTx(tx.Tx).PruneNonce(ctx, limit)
	if err != nil {
		return 0, fmt.Errorf("prune expired webhook nonces: %w", err)
	}

	return count, nil
}
