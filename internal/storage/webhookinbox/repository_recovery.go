package webhookinbox

import (
	"context"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgtype"
	"github.com/park285/shared-go/postgres/pgstore"
	"github.com/park285/shared-go/postgres/pgxdb"
)

type RecoveryReconciler interface {
	ReconcileInboxDraws(ctx context.Context, tx pgx.Tx, messageIDs []string) (states map[string]string, blocked []string, err error)
}

type lockedInbox struct {
	id        int64
	messageID string
}

func (r *Repository) reconcileInbox(ctx context.Context, stale bool, maxAttempts int, query pgxdb.Statement, args ...any) (RecoveryResult, error) {
	var result RecoveryResult

	err := r.inTransaction(ctx, func(tx pgx.Tx, core *pgstore.Store) error {
		rows, err := pgxdb.Query(ctx, tx, query, args...)
		if err != nil {
			return fmt.Errorf("lock inbox reconciliation candidates: %w", err)
		}

		locked, err := pgx.CollectRows(rows, func(row pgx.CollectableRow) (lockedInbox, error) {
			var item lockedInbox

			return item, row.Scan(&item.id, &item.messageID)
		})
		if err != nil {
			return fmt.Errorf("read inbox reconciliation candidates: %w", err)
		}

		if len(locked) == 0 {
			return nil
		}

		ids := make([]int64, 0, len(locked))
		messageIDs := make([]string, 0, len(locked))

		for _, item := range locked {
			ids = append(ids, item.id)
			messageIDs = append(messageIDs, item.messageID)
		}

		states, blocked, err := r.reconciler.ReconcileInboxDraws(ctx, tx, messageIDs)
		if err != nil {
			return fmt.Errorf("reconcile inbox draw evidence: %w", err)
		}

		decisions, err := r.classifyLockedInbox(ctx, tx, ids, stale, maxAttempts, states, blocked)
		if err != nil {
			return err
		}

		if applyErr := core.ApplyInboxRecovery(ctx, decisions); applyErr != nil {
			return fmt.Errorf("apply inbox recovery decisions: %w", applyErr)
		}

		result, err = updateRecoveryMetadata(ctx, tx, decisions)
		if err != nil {
			return err
		}

		return nil
	})
	if err != nil {
		return RecoveryResult{}, err
	}

	return result, nil
}

func (r *Repository) classifyLockedInbox(
	ctx context.Context,
	tx pgx.Tx,
	ids []int64,
	stale bool,
	maxAttempts int,
	states map[string]string,
	blocked []string,
) ([]pgstore.InboxRecoveryDecision, error) {
	drawIDs := make([]string, 0, len(states))
	drawStates := make([]string, 0, len(states))

	for messageID, state := range states {
		drawIDs = append(drawIDs, messageID)
		drawStates = append(drawStates, state)
	}

	if blocked == nil {
		blocked = []string{}
	}

	rows, err := pgxdb.Query(ctx, tx, classifyLockedInboxSQL, r.coreOptions.Scope, ids, stale, maxAttempts, drawIDs, drawStates, blocked)
	if err != nil {
		return nil, fmt.Errorf("classify locked inbox: %w", err)
	}

	decisions, err := pgx.CollectRows(rows, func(row pgx.CollectableRow) (pgstore.InboxRecoveryDecision, error) {
		var (
			decision pgstore.InboxRecoveryDecision
			lease    pgtype.Timestamptz
		)

		scanErr := row.Scan(&decision.ID, &decision.MessageID, &decision.ClaimToken, &decision.Attempts,
			&lease, &decision.Status, &decision.Reason)

		decision.LeaseUntil = lease.Time

		return decision, scanErr
	})
	if err != nil {
		return nil, fmt.Errorf("read inbox recovery decisions: %w", err)
	}

	return decisions, nil
}

func updateRecoveryMetadata(ctx context.Context, tx pgx.Tx, decisions []pgstore.InboxRecoveryDecision) (RecoveryResult, error) {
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
