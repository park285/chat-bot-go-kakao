package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/irisdurable/pgstore"
)

func (r *Repository) core(db pgstore.Querier) (*pgstore.Store, error) {
	if r == nil || r.pool == nil {
		return nil, errors.New("webhook inbox repository unavailable")
	}

	store, err := pgstore.New(db, r.coreOptions)
	if err != nil {
		return nil, fmt.Errorf("configure webhook inbox core: %w", err)
	}

	return store, nil
}

func (item Item) claim() pgstore.InboxClaim {
	return pgstore.InboxClaim{ID: item.ID, MessageID: item.MessageID, ClaimToken: item.ClaimToken, Attempts: item.Attempts}
}

func (r *Repository) inTransaction(ctx context.Context, run func(pgx.Tx, *pgstore.Store) error) (err error) {
	if r == nil || r.pool == nil {
		return errors.New("webhook inbox repository unavailable")
	}

	tx, err := r.pool.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin webhook inbox transition: %w", err)
	}
	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	core, err := r.core(tx)
	if err != nil {
		return err
	}

	if err := run(tx, core); err != nil {
		if errors.Is(err, pgstore.ErrClaimLost) {
			return fmt.Errorf("webhook inbox transition: %w: %w", ErrClaimLost, err)
		}

		return fmt.Errorf("webhook inbox transition: %w", err)
	}

	if err := tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit webhook inbox transition: %w", err)
	}

	return nil
}

// claimReleaseTimeout은 runtime에 넘기지 못한 claim을 반납하는 상한이다. 호출 context가 취소된 뒤에도
// 반납해야 같은 ordering key가 lease 만료까지 막히지 않으므로 별도 기한을 둔다.
const claimReleaseTimeout = 5 * time.Second

// Claim은 준비된 inbox 행을 claim하고 Iris 원본 본문을 Message로 복원한다. ClaimBatch 문 뒤의 오류나 후속 단계
// 실패에서도 Items로 돌려주는 항목은 processing으로 남기고, 나머지 claim만 같은 token으로 반납한다.
func (r *Repository) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	if r == nil || r.pool == nil {
		return ClaimResult{}, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return ClaimResult{}, nil
	}

	core, err := r.core(r.pool)
	if err != nil {
		return ClaimResult{}, err
	}

	claims, claimErr := core.ClaimBatch(ctx, limit)

	token := ""

	if batchErr, ok := errors.AsType[*pgstore.ClaimBatchError](claimErr); ok {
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

	return result, errors.Join(claimErr, stepErr, r.releaseUnreturnedClaims(ctx, core, token, result.Items))
}

func (r *Repository) decodeClaims(ctx context.Context, claims []pgstore.InboxClaim) (ClaimResult, error) {
	ids := make([]int64, 0, len(claims))
	for i := range claims {
		ids = append(ids, claims[i].ID)
	}

	parents, err := r.traceparents(ctx, ids)
	if err != nil {
		return ClaimResult{}, err
	}

	result := ClaimResult{Items: make([]Item, 0, len(claims))}
	for i := range claims {
		claim := &claims[i]

		item := Item{
			ID: claim.ID, MessageID: claim.MessageID, Attempts: claim.Attempts,
			CreatedAt: claim.CreatedAt, ClaimToken: claim.ClaimToken, Traceparent: parents[claim.ID],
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

// releaseUnreturnedClaims는 이번 claim token이 소유한 행 가운데 runtime에 넘길 항목을 제외하고 반납한다.
// 넘길 항목을 keep에서 빠뜨리면 다른 poll이 같은 메시지를 다시 처리해 답장이 두 번 나가므로 Items 전체를 넘긴다.
func (r *Repository) releaseUnreturnedClaims(ctx context.Context, core *pgstore.Store, token string, kept []Item) error {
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

	if _, err := core.ReleaseClaimToken(releaseCtx, token, keep); err != nil {
		return fmt.Errorf("release unreturned webhook inbox claims: %w", err)
	}

	return nil
}

func (r *Repository) traceparents(ctx context.Context, ids []int64) (map[int64]string, error) {
	parents := make(map[int64]string, len(ids))
	if len(ids) == 0 {
		return parents, nil
	}

	rows, err := r.pool.Query(ctx, queryReadTraceparents, ids)
	if err != nil {
		return nil, fmt.Errorf("read inbox trace metadata: %w", err)
	}
	defer rows.Close()

	for rows.Next() {
		var (
			id     int64
			parent string
		)

		if err := rows.Scan(&id, &parent); err != nil {
			return nil, fmt.Errorf("scan inbox trace metadata: %w", err)
		}

		parents[id] = parent
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate inbox trace metadata: %w", err)
	}

	if len(parents) != len(ids) {
		return nil, errors.New("webhook inbox metadata missing for claim")
	}

	return parents, nil
}

func (r *Repository) RecoverExpiredClaims(ctx context.Context, before time.Time, maxAttempts, limit int) (RecoveryResult, error) {
	if r == nil || r.pool == nil {
		return RecoveryResult{}, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return RecoveryResult{}, nil
	}

	return r.reconcileInbox(ctx, false, maxAttempts, queryLockExpiredInbox,
		r.coreOptions.Scope, before.Add(r.coreOptions.Lease), limit)
}

func (r *Repository) MarkStaleBefore(ctx context.Context, before time.Time, limit int) (RecoveryResult, error) {
	if r == nil || r.pool == nil {
		return RecoveryResult{}, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return RecoveryResult{}, nil
	}

	return r.reconcileInbox(ctx, true, 0, queryLockStaleInbox, r.coreOptions.Scope, before, limit)
}

func (r *Repository) PruneTerminalBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if r == nil || r.pool == nil {
		return 0, errors.New("webhook inbox repository unavailable")
	}

	if limit < 1 {
		return 0, nil
	}

	core, err := r.core(r.pool)
	if err != nil {
		return 0, err
	}

	n, err := core.PruneInboxBefore(ctx, before, limit)
	if err != nil {
		return 0, fmt.Errorf("prune webhook inbox: %w", err)
	}

	return n, nil
}
