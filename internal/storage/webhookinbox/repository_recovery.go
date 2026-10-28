package webhookinbox

import (
	"context"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgtype"
	"github.com/park285/shared-go/v2/pkg/irisdurable/pgstore"
)

// RecoveryReconciler는 inbox 회수가 참조하는 draw 증거를 소유한다(internal/bot/quota.InboxDrawReconciler).
// Inbox 저장소는 draw 상태 기계·환불 규칙을 모르고, 돌려받은 증거로만 manual_review/completed를 가른다.
type RecoveryReconciler interface {
	// ReconcileInboxDraws는 호출 transaction 안에서 messageIDs의 draw를 잠그고 lease가 지난 draw를 종결한다.
	// states는 이번 회수에 쓸 draw의 만료 전이 전 상태이고, blocked는 다른 transaction이 잡았거나 lease가 살아 있어
	// 이번 회수에서 그 inbox를 건드리지 않을 message_id다. 둘 다에 없는 message_id에는 draw가 없다.
	ReconcileInboxDraws(ctx context.Context, tx pgx.Tx, messageIDs []string) (states map[string]string, blocked []string, err error)
}

type lockedInbox struct {
	id        int64
	messageID string
}

// Inbox 잠금 뒤 reconciler가 draw를 잠그고 만료 전이한 같은 transaction에서 inbox를 종결한다.
// Draw가 잠겨 있거나 lease가 살아 있으면 다음 유지보수까지 원래 상태를 보존한다.
func (r *Repository) reconcileInbox(ctx context.Context, stale bool, maxAttempts int, query string, args ...any) (RecoveryResult, error) {
	var result RecoveryResult

	err := r.inTransaction(ctx, func(tx pgx.Tx, core *pgstore.Store) error {
		rows, err := tx.Query(ctx, query, args...)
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

// classifyLockedInbox는 잠근 inbox 행을 draw 증거와 함께 SQL로 분류해 복구 결정을 돌려준다.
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

	// nil slice는 SQL NULL이 되어 `<> ALL(NULL)`이 모든 후보를 거르므로 빈 배열로 보낸다.
	if blocked == nil {
		blocked = []string{}
	}

	rows, err := tx.Query(ctx, queryClassifyLockedInbox, r.coreOptions.Scope, ids, stale, maxAttempts, drawIDs, drawStates, blocked)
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
	// SQL의 다섯 결과별로 묶어 batch 크기와 무관하게 metadata 쓰기를 제한한다.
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
