package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/sqlite/sqlitestore"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var errRepositoryUnavailable = errors.New("webhook inbox repository unavailable")

func (item Item) claim() sqlitestore.InboxClaim {
	return sqlitestore.InboxClaim{ID: item.ID, MessageID: item.MessageID, ClaimToken: item.ClaimToken, Attempts: item.Attempts}
}

func (r *Repository) available() bool {
	return r != nil && r.db != nil && r.store != nil
}

func (r *Repository) inTransaction(ctx context.Context, run func(*statedb.Tx, *sqlitestore.Store) error) error {
	if !r.available() {
		return errRepositoryUnavailable
	}

	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		return run(tx, r.store.WithTx(tx.Tx))
	})
	if err == nil {
		return nil
	}

	if errors.Is(err, sqlitestore.ErrClaimLost) {
		return fmt.Errorf("webhook inbox transition: %w: %w", ErrClaimLost, err)
	}

	return fmt.Errorf("webhook inbox transition: %w", err)
}

const claimReleaseTimeout = 5 * time.Second

func (r *Repository) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	if !r.available() {
		return ClaimResult{}, errRepositoryUnavailable
	}

	if limit < 1 {
		return ClaimResult{}, nil
	}

	claims, claimErr := r.store.ClaimBatch(ctx, limit)

	token := ""

	if batchErr, ok := errors.AsType[*sqlitestore.ClaimBatchError](claimErr); ok {
		token = batchErr.Token
		claimErr = fmt.Errorf("claim webhook inbox: %w", claimErr)
	} else if claimErr != nil {
		return ClaimResult{}, fmt.Errorf("claim webhook inbox: %w", claimErr)
	}

	if token == "" && len(claims) > 0 {
		token = claims[0].ClaimToken
	}

	result, stepErr := r.decodeClaims(ctx, claims)
	if claimErr == nil && stepErr == nil {
		return result, nil
	}

	return result, errors.Join(claimErr, stepErr, r.releaseUnreturnedClaims(ctx, token, result.Items))
}

func (r *Repository) decodeClaims(ctx context.Context, claims []sqlitestore.InboxClaim) (ClaimResult, error) {
	ids := make([]int64, 0, len(claims))
	for i := range claims {
		ids = append(ids, claims[i].ID)
	}

	if err := r.requireClaimMetadata(ctx, ids); err != nil {
		return ClaimResult{}, err
	}

	result := ClaimResult{Items: make([]Item, 0, len(claims))}
	for i := range claims {
		claim := &claims[i]

		item := Item{
			ID: claim.ID, MessageID: claim.MessageID, Attempts: claim.Attempts,
			CreatedAt: claim.CreatedAt, ClaimToken: claim.ClaimToken,
			EligibleAt: claim.EligibleAt,
		}

		message, decodeErr := webhook.DecodeMessage(claim.Payload)
		if decodeErr != nil {
			if err := r.markDead(ctx, item, decodeFailureDetail); err != nil {
				return result, err
			}

			result.DecodeFailedRowIDs = append(result.DecodeFailedRowIDs, item.ID)

			continue
		}

		item.Message = *message
		result.Items = append(result.Items, item)
	}

	return result, nil
}

func (r *Repository) releaseUnreturnedClaims(ctx context.Context, token string, kept []Item) error {
	if token == "" {
		return nil
	}

	var keep []int64

	if len(kept) > 0 {
		keep = make([]int64, 0, len(kept))
		for i := range kept {
			keep = append(keep, kept[i].ID)
		}
	}

	releaseCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), claimReleaseTimeout)
	defer cancel()

	if _, err := r.store.ReleaseClaimToken(releaseCtx, token, keep); err != nil {
		return fmt.Errorf("release unreturned webhook inbox claims: %w", err)
	}

	return nil
}

func (r *Repository) requireClaimMetadata(ctx context.Context, ids []int64) error {
	if len(ids) == 0 {
		return nil
	}

	encoded, err := statedb.JSONList(ids)
	if err != nil {
		return fmt.Errorf("read inbox claim metadata: %w", err)
	}

	var found int

	if err := r.db.Reader().QueryRowContext(ctx, countClaimMetadataSQL, encoded).Scan(&found); err != nil {
		return fmt.Errorf("read inbox claim metadata: %w", err)
	}

	if found != len(ids) {
		return errors.New("webhook inbox metadata missing for claim")
	}

	return nil
}

func (r *Repository) RecoverExpiredClaims(ctx context.Context, now time.Time, maxAttempts, limit int) (RecoveryResult, error) {
	if !r.available() {
		return RecoveryResult{}, errRepositoryUnavailable
	}

	if limit < 1 {
		return RecoveryResult{}, nil
	}

	scope := r.store.Options().Scope

	return r.reconcileInbox(ctx, false, maxAttempts, selectExpiredInboxSQL, func(txNow int64) []any {
		return []any{scope, min(now.UnixMilli(), txNow), limit}
	})
}

func (r *Repository) MarkStaleBefore(ctx context.Context, before time.Time, limit int) (RecoveryResult, error) {
	if !r.available() {
		return RecoveryResult{}, errRepositoryUnavailable
	}

	if limit < 1 {
		return RecoveryResult{}, nil
	}

	scope := r.store.Options().Scope

	return r.reconcileInbox(ctx, true, 0, selectStaleInboxSQL, func(int64) []any {
		return []any{scope, before.UnixMilli(), limit}
	})
}

func (r *Repository) PruneTerminalBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if !r.available() {
		return 0, errRepositoryUnavailable
	}

	if limit < 1 {
		return 0, nil
	}

	n, err := r.store.PruneInboxBefore(ctx, before, limit)
	if err != nil {
		return 0, fmt.Errorf("prune webhook inbox: %w", err)
	}

	return n, nil
}
