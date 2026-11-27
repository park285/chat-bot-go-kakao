package usage

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

//nolint:wsl_v5,nlreturn // 입력 검증 뒤 terminal 전이 결과를 확인한다.
func (r *Repository) ClearReply(ctx context.Context, canonicalMessageID string) error {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" || r == nil || r.db == nil {
		return errors.New("canonical identity and repository are required")
	}
	cleared, err := r.writeCount(ctx, clearReplySQL, canonicalMessageID)
	if err != nil {
		return fmt.Errorf("finalize delivered question reply: %w", err)
	}
	if cleared != 1 {
		return errors.New("finalize question reply: delivered reply is missing")
	}
	return nil
}

func (r *Repository) PrepareSessionDeletion(ctx context.Context, sessionID string) error {
	updated, err := r.mutateSessionDeletion(ctx, sessionID, prepareSessionDeletionSQL)
	if err != nil {
		return fmt.Errorf("prepare session deletion: %w", err)
	}

	if updated != 1 {
		return errors.New("prepare session deletion: tombstone was not persisted")
	}

	return nil
}

func (r *Repository) CommitSessionDeletion(ctx context.Context, sessionID string) error {
	sessionID = strings.TrimSpace(sessionID)
	if sessionID == "" {
		return errors.New("session id is required")
	}

	if r == nil || r.db == nil {
		return errors.New("usage repository unavailable")
	}

	if err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error { return commitSessionDeletion(ctx, tx, sessionID) }); err != nil {
		return fmt.Errorf("commit session deletion transaction: %w", err)
	}

	return nil
}

func commitSessionDeletion(ctx context.Context, tx *statedb.Tx, sessionID string) error {
	committed, err := execCount(ctx, tx, commitSessionDeletionSQL, sessionID, tx.NowMS())
	if err != nil {
		return fmt.Errorf("commit session deletion tombstone: %w", err)
	}

	if committed != 1 {
		return errors.New("commit session deletion: deletion tombstone is missing")
	}

	if _, err := execCount(ctx, tx, cancelSessionRepliesSQL, sessionID, tx.NowMS()); err != nil {
		return fmt.Errorf("commit session replies: %w", err)
	}

	return nil
}

func (r *Repository) AbortSessionDeletion(ctx context.Context, sessionID string) error {
	sessionID, err := r.deletionTarget(sessionID)
	if err != nil {
		return fmt.Errorf("abort session deletion: %w", err)
	}

	err = statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		_, abortErr := execCount(ctx, tx, abortSessionDeletionSQL, sessionID)

		return abortErr
	})
	if err != nil {
		return fmt.Errorf("abort session deletion: %w", err)
	}

	return nil
}

func (r *Repository) mutateSessionDeletion(ctx context.Context, sessionID, query string) (int64, error) {
	sessionID, err := r.deletionTarget(sessionID)
	if err != nil {
		return 0, err
	}

	return r.writeCount(ctx, query, sessionID)
}

func (r *Repository) deletionTarget(sessionID string) (string, error) {
	sessionID = strings.TrimSpace(sessionID)
	if sessionID == "" {
		return "", errors.New("session id is required")
	}

	if r == nil || r.db == nil {
		return "", errors.New("usage repository unavailable")
	}

	return sessionID, nil
}
