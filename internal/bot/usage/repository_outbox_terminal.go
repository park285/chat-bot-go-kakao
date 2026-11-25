package usage

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//nolint:wsl_v5,nlreturn // 입력 검증 뒤 terminal 전이 결과를 확인한다.
func (r *Repository) ClearReply(ctx context.Context, canonicalMessageID string) error {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" || r == nil || r.db == nil {
		return errors.New("canonical identity and repository are required")
	}
	result, err := pgxdb.Exec(ctx, r.db, clearReplySQL, canonicalMessageID)
	if err != nil {
		return fmt.Errorf("finalize delivered question reply: %w", err)
	}
	if result.RowsAffected() != 1 {
		return errors.New("finalize question reply: delivered reply is missing")
	}
	return nil
}

func (r *Repository) PrepareSessionDeletion(ctx context.Context, sessionID string) error {
	updated, err := r.mutateSessionDeletion(ctx, sessionID, prepareSessionDeletionSQL, "prepare session deletion")
	if err != nil {
		return fmt.Errorf("prepare session deletion: %w", err)
	}

	if updated != 1 {
		return errors.New("prepare session deletion: tombstone was not persisted")
	}

	return nil
}

//nolint:wsl_v5 // session별 advisory lock과 삭제 commit을 같은 transaction에 둔다.
func (r *Repository) CommitSessionDeletion(ctx context.Context, sessionID string) (err error) {
	sessionID = strings.TrimSpace(sessionID)
	if sessionID == "" {
		return errors.New("session id is required")
	}
	if r == nil || r.db == nil {
		return errors.New("usage repository unavailable")
	}

	tx, err := r.db.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin commit session deletion: %w", err)
	}
	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	if _, err = pgxdb.Exec(ctx, tx, lockSessionSQL, sessionID); err != nil {
		return fmt.Errorf("lock commit session deletion: %w", err)
	}

	var committed int

	if err = pgxdb.QueryRow(ctx, tx, commitSessionDeletionSQL, sessionID).Scan(&committed); err != nil {
		return fmt.Errorf("commit session replies: %w", err)
	}
	if committed != 1 {
		return errors.New("commit session deletion: deletion tombstone is missing")
	}
	if err = tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit session deletion transaction: %w", err)
	}

	return nil
}

func (r *Repository) AbortSessionDeletion(ctx context.Context, sessionID string) error {
	_, err := r.mutateSessionDeletion(ctx, sessionID, abortSessionDeletionSQL, "abort session deletion")
	if err != nil {
		return fmt.Errorf("abort session deletion: %w", err)
	}

	return nil
}

//nolint:wsl_v5 // session별 advisory lock과 mutation commit을 같은 transaction에 둔다.
func (r *Repository) mutateSessionDeletion(ctx context.Context, sessionID string, query pgxdb.Statement, operation string) (_ int64, err error) {
	sessionID = strings.TrimSpace(sessionID)
	if sessionID == "" {
		return 0, errors.New("session id is required")
	}
	if r == nil || r.db == nil {
		return 0, errors.New("usage repository unavailable")
	}
	tx, err := r.db.Begin(ctx)
	if err != nil {
		return 0, fmt.Errorf("begin %s: %w", operation, err)
	}
	defer pgxdb.RollbackDeferred(ctx, tx, &err)
	if _, err = pgxdb.Exec(ctx, tx, lockSessionSQL, sessionID); err != nil {
		return 0, fmt.Errorf("lock %s: %w", operation, err)
	}
	result, err := pgxdb.Exec(ctx, tx, query, sessionID)
	if err != nil {
		return 0, fmt.Errorf("%s: %w", operation, err)
	}
	if err = tx.Commit(ctx); err != nil {
		return 0, fmt.Errorf("commit %s: %w", operation, err)
	}

	return result.RowsAffected(), nil
}
