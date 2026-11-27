package webhookinbox

import (
	"context"
	"database/sql"
	"fmt"
	"time"

	"github.com/park285/shared-go/sqlite/sqlitestore"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type RecoveryReconciler interface {
	ReconcileInboxDraws(ctx context.Context, tx *statedb.Tx, messageIDs []string) (states map[string]string, blocked []string, err error)
}

type candidateArgs func(txNowMS int64) []any

func (r *Repository) reconcileInbox(ctx context.Context, stale bool, maxAttempts int, query string, args candidateArgs) (RecoveryResult, error) {
	var result RecoveryResult

	err := r.inTransaction(ctx, func(tx *statedb.Tx, core *sqlitestore.Store) error {
		ids, messageIDs, err := selectCandidates(ctx, tx, query, args(tx.NowMS()))
		if err != nil {
			return err
		}

		if len(ids) == 0 {
			return nil
		}

		states, blocked, err := r.reconciler.ReconcileInboxDraws(ctx, tx, messageIDs)
		if err != nil {
			return fmt.Errorf("reconcile inbox draw evidence: %w", err)
		}

		decisions, err := r.classifyInbox(ctx, tx, ids, stale, maxAttempts, states, blocked)
		if err != nil {
			return err
		}

		if applyErr := core.ApplyInboxRecovery(ctx, decisions); applyErr != nil {
			return fmt.Errorf("apply inbox recovery decisions: %w", applyErr)
		}

		result, err = updateRecoveryMetadata(ctx, tx, decisions)

		return err
	})
	if err != nil {
		return RecoveryResult{}, err
	}

	return result, nil
}

func selectCandidates(ctx context.Context, tx *statedb.Tx, query string, args []any) ([]int64, []string, error) {
	rows, err := tx.QueryContext(ctx, query, args...)
	if err != nil {
		return nil, nil, fmt.Errorf("select inbox reconciliation candidates: %w", err)
	}
	defer rows.Close()

	var (
		ids        []int64
		messageIDs []string
	)

	for rows.Next() {
		var (
			id        int64
			messageID string
		)

		if err := rows.Scan(&id, &messageID); err != nil {
			return nil, nil, fmt.Errorf("read inbox reconciliation candidate: %w", err)
		}

		ids = append(ids, id)
		messageIDs = append(messageIDs, messageID)
	}

	if err := rows.Err(); err != nil {
		return nil, nil, fmt.Errorf("read inbox reconciliation candidates: %w", err)
	}

	return ids, messageIDs, nil
}

func (r *Repository) classifyInbox(
	ctx context.Context,
	tx *statedb.Tx,
	ids []int64,
	stale bool,
	maxAttempts int,
	states map[string]string,
	blocked []string,
) ([]sqlitestore.InboxRecoveryDecision, error) {
	if states == nil {
		states = map[string]string{}
	}

	if blocked == nil {
		blocked = []string{}
	}

	encodedIDs, err := statedb.JSONList(ids)
	if err != nil {
		return nil, fmt.Errorf("classify inbox: %w", err)
	}

	encodedStates, err := statedb.JSONValue(states)
	if err != nil {
		return nil, fmt.Errorf("classify inbox: %w", err)
	}

	encodedBlocked, err := statedb.JSONList(blocked)
	if err != nil {
		return nil, fmt.Errorf("classify inbox: %w", err)
	}

	rows, err := tx.QueryContext(ctx, classifyInboxSQL, r.store.Options().Scope, encodedIDs, stale, maxAttempts, encodedStates, encodedBlocked)
	if err != nil {
		return nil, fmt.Errorf("classify inbox: %w", err)
	}
	defer rows.Close()

	var decisions []sqlitestore.InboxRecoveryDecision

	for rows.Next() {
		var (
			decision sqlitestore.InboxRecoveryDecision
			lease    sql.NullInt64
		)

		if err := rows.Scan(&decision.ID, &decision.MessageID, &decision.ClaimToken, &decision.Attempts,
			&lease, &decision.Status, &decision.Reason); err != nil {
			return nil, fmt.Errorf("read inbox recovery decision: %w", err)
		}

		if lease.Valid {
			decision.LeaseUntil = time.UnixMilli(lease.Int64).UTC()
		}

		decisions = append(decisions, decision)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("read inbox recovery decisions: %w", err)
	}

	return decisions, nil
}

func updateRecoveryMetadata(ctx context.Context, tx *statedb.Tx, decisions []sqlitestore.InboxRecoveryDecision) (RecoveryResult, error) {
	groups := [...]struct {
		ids    []int64
		detail string
		retry  bool
	}{
		{detail: "processing lease expired", retry: true},
		{detail: "processing lease expired; max attempts exhausted"},
		{detail: "outcome_unknown"},
		{detail: ""},
		{detail: "inbox age exceeded"},
	}

	for i := range decisions {
		decision := &decisions[i]

		var index int

		switch {
		case decision.Status == "pending":
			index = 0
		case decision.Reason == "outcome_unknown":
			index = 2
		case decision.Status == "manual_review":
			index = 1
		case decision.Reason == "inbox age exceeded":
			index = 4
		default:
			index = 3
		}

		groups[index].ids = append(groups[index].ids, decision.ID)
	}

	for _, group := range groups {
		if err := updateInboxMetadata(ctx, tx, group.ids, &group.detail, group.retry); err != nil {
			return RecoveryResult{}, fmt.Errorf("reconcile inbox metadata: %w", err)
		}
	}

	return RecoveryResult{
		Retried:   int64(len(groups[0].ids)),
		Dead:      int64(len(groups[1].ids) + len(groups[2].ids)),
		Unknown:   int64(len(groups[2].ids)),
		Completed: int64(len(groups[3].ids)),
		Stale:     int64(len(groups[4].ids)),
	}, nil
}
