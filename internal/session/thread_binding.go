package session

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var (
	ErrThreadBindingConflict         = errors.New("session thread binding conflicts with an existing owner")
	ErrThreadBindingOwnerUnavailable = errors.New("session thread binding owner is unavailable")
	errThreadBindingIncomplete       = errors.New("session thread binding requires room, user, thread, and session IDs")
)

const (
	threadBindingConflictSQLState = "PTB01"
	threadBindingOwnerSQLState    = "PTB02"
	threadBindingsPerOwner        = 200
)

func (r *StateMetadataRepo) ResolveThread(
	ctx context.Context,
	roomID, userID, threadID string,
) (ThreadResolution, error) {
	roomID, userID, threadID = strings.TrimSpace(roomID), strings.TrimSpace(userID), strings.TrimSpace(threadID)
	if roomID == "" || userID == "" || threadID == "" {
		return ThreadResolution{}, ErrMetadataNotFound
	}

	resolution, err := scanThreadResolution(r.db.Reader().QueryRowContext(ctx, resolveThreadSQL, roomID, userID, threadID, time.Now().UnixMilli()))
	if err != nil {
		if errors.Is(err, sql.ErrNoRows) {
			return ThreadResolution{}, ErrMetadataNotFound
		}

		return ThreadResolution{}, fmt.Errorf("resolve session metadata by thread: %w", err)
	}

	return resolution, nil
}

func (r *StateMetadataRepo) BindThread(ctx context.Context, binding ThreadBinding) (bool, error) {
	binding = normalizeThreadBinding(binding)
	if err := validateThreadBinding(binding); err != nil {
		return false, fmt.Errorf("validate session thread binding: %w", err)
	}

	var created bool

	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		changed, err := bindExplicitThread(ctx, tx, binding)

		created = changed

		return err
	})
	if err != nil {
		return false, fmt.Errorf("bind session thread: %w", err)
	}

	return created, nil
}

func BindReplyThread(ctx context.Context, tx *statedb.Tx, binding ThreadBinding) error {
	binding = normalizeThreadBinding(binding)
	if err := validateThreadBinding(binding); err != nil {
		return err
	}

	_, err := bindThread(ctx, tx, binding)

	return err
}

func bindExplicitThread(ctx context.Context, tx *statedb.Tx, binding ThreadBinding) (bool, error) {
	replaced, err := execRows(ctx, tx, deleteImplicitThreadBindingSQL, binding.RoomID, binding.UserID, binding.ThreadID)
	if err != nil {
		return false, fmt.Errorf("replace implicit session thread binding: %w", err)
	}

	created, err := bindThread(ctx, tx, binding)
	if err != nil {
		return false, err
	}

	promoted, err := execRows(ctx, tx, promoteThreadBindingSQL, binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID)
	if err != nil {
		return false, fmt.Errorf("promote session thread binding: %w", err)
	}

	return created || replaced > 0 || promoted > 0, nil
}

func bindThread(ctx context.Context, tx *statedb.Tx, binding ThreadBinding) (bool, error) {
	var (
		owner               bool
		exactSession, bound sql.NullString
	)

	if err := tx.QueryRowContext(ctx, bindThreadStateSQL,
		binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID,
	).Scan(&owner, &exactSession, &bound); err != nil {
		return false, fmt.Errorf("read session thread binding state: %w", err)
	}

	if !owner {
		return false, ErrThreadBindingOwnerUnavailable
	}

	for _, existing := range [...]sql.NullString{exactSession, bound} {
		if !existing.Valid {
			continue
		}

		if existing.String != binding.SessionID {
			return false, ErrThreadBindingConflict
		}

		return false, nil
	}

	if _, err := tx.ExecContext(ctx, evictThreadBindingsSQL, binding.RoomID, binding.UserID, threadBindingsPerOwner-1); err != nil {
		return false, fmt.Errorf("evict session thread bindings: %w", err)
	}

	if _, err := tx.ExecContext(ctx, insertThreadBindingSQL,
		binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID, tx.NowMS(),
	); err != nil {
		return false, fmt.Errorf("insert session thread binding: %w", err)
	}

	return true, nil
}

func execRows(ctx context.Context, tx *statedb.Tx, query string, args ...any) (int64, error) {
	result, err := tx.ExecContext(ctx, query, args...)
	if err != nil {
		return 0, fmt.Errorf("exec session statement: %w", err)
	}

	affected, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("count session statement rows: %w", err)
	}

	return affected, nil
}

func IsThreadBindingPermanentError(err error) bool {
	return errors.Is(err, ErrThreadBindingConflict) || errors.Is(err, ErrThreadBindingOwnerUnavailable)
}

func ThreadBindingSQLState(err error) string {
	switch {
	case errors.Is(err, ErrThreadBindingConflict):
		return threadBindingConflictSQLState
	case errors.Is(err, ErrThreadBindingOwnerUnavailable):
		return threadBindingOwnerSQLState
	default:
		return ""
	}
}

func scanThreadResolution(row *sql.Row) (ThreadResolution, error) {
	var (
		resolution ThreadResolution
		source     string
	)

	if err := scanMetadataInto(row, &resolution.Metadata, &source); err != nil {
		return ThreadResolution{}, fmt.Errorf("scan thread resolution: %w", err)
	}

	resolution.Source = ThreadResolutionSource(source)
	if !resolution.Source.Valid() {
		return ThreadResolution{}, fmt.Errorf("unknown thread resolution source %q", source)
	}

	return resolution, nil
}

func classifyThreadBindingError(err error) error {
	if statedb.IsTriggerRejection(err, threadBindingConflictSQLState) {
		return fmt.Errorf("%w: %w", ErrThreadBindingConflict, err)
	}

	return err
}

func normalizeThreadBinding(binding ThreadBinding) ThreadBinding {
	binding.RoomID = strings.TrimSpace(binding.RoomID)
	binding.UserID = strings.TrimSpace(binding.UserID)
	binding.ThreadID = strings.TrimSpace(binding.ThreadID)
	binding.SessionID = strings.TrimSpace(binding.SessionID)

	return binding
}

func validateThreadBinding(binding ThreadBinding) error {
	if binding.RoomID == "" || binding.UserID == "" || binding.ThreadID == "" || binding.SessionID == "" {
		return errThreadBindingIncomplete
	}

	return nil
}
