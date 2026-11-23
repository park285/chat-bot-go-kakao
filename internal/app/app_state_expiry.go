package app

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/shared-go/postgres/pgstore"
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/v2/pkg/runtime/lifecycle"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type stateExpiryDomain struct {
	name  string
	prune func(context.Context, pgx.Tx, int) (int64, error)
}

func (a *App) pruneExpiredState(ctx context.Context) {
	domains := []stateExpiryDomain{
		{"nonce", pruneExpiredNonce},
		{"catalog", session.PruneExpired},
		{"context", memoryv2.PruneExpired},
		{"draw", draw.PruneExpired},
		{"observed", observed.PruneExpired},
		{"abuse", abuse.PruneExpired},
		{"audit", a.adminAudit.PruneExpired},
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

		if err := a.pruneStateDomain(ctx, domain.prune); err != nil && ctx.Err() == nil {
			a.logger.Warn("state_expiry_failed", slog.String("domain", domain.name))
		}
	}
}

func (a *App) pruneStateDomain(ctx context.Context, prune func(context.Context, pgx.Tx, int) (int64, error)) (err error) {
	bounded, cancel := context.WithTimeout(ctx, 3*time.Second)
	defer cancel()

	tx, err := a.metadataPool.Begin(bounded)
	if err != nil {
		return fmt.Errorf("begin state expiry: %w", err)
	}

	defer pgxdb.RollbackDeferred(bounded, tx, &err)

	if _, err = prune(bounded, tx, 512); err != nil {
		return err
	}

	if err = tx.Commit(bounded); err != nil {
		return fmt.Errorf("commit state expiry: %w", err)
	}

	return nil
}

func pruneExpiredNonce(ctx context.Context, tx pgx.Tx, limit int) (int64, error) {
	store, err := pgstore.New(tx, pgstore.Options{Scope: webhookinbox.Scope})
	if err != nil {
		return 0, fmt.Errorf("open nonce storage for expiry: %w", err)
	}

	count, err := store.PruneNonce(ctx, limit)
	if err != nil {
		return 0, fmt.Errorf("prune expired webhook nonces: %w", err)
	}

	return count, nil
}
