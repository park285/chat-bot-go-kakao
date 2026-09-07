package session

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
)

var (
	ErrThreadBindingConflict         = errors.New("session thread binding conflicts with an existing owner")
	ErrThreadBindingOwnerUnavailable = errors.New("session thread binding owner is unavailable")
)

const (
	threadBindingConflictSQLState = "PTB01"
	threadBindingOwnerSQLState    = "PTB02"
)

// ResolveThread는 exact metadata, 명시적 session-load, 같은 owner implicit_reply 순으로 조회한다.
// 암시적(implicit) 조회는 root에서 열린 기존 답장 스레드의 연속성을 보존하며 다른 room/user의 문맥을 허용하지 않는다.
func (r *PGMetadataRepo) ResolveThread(
	ctx context.Context,
	roomID, userID, threadID string,
) (ThreadResolution, error) {
	roomID, userID, threadID = strings.TrimSpace(roomID), strings.TrimSpace(userID), strings.TrimSpace(threadID)
	if roomID == "" || userID == "" || threadID == "" {
		return ThreadResolution{}, ErrMetadataNotFound
	}

	resolution, err := scanThreadResolution(r.pool.QueryRow(ctx, queryResolveThread, roomID, userID, threadID))
	if err != nil {
		if errors.Is(err, pgx.ErrNoRows) {
			return ThreadResolution{}, ErrMetadataNotFound
		}

		return ThreadResolution{}, fmt.Errorf("resolve session metadata by thread: %w", err)
	}

	return resolution, nil
}

// BindThread는 동일 owner의 명시적 session-load binding을 멱등 생성하거나 승격한다.
func (r *PGMetadataRepo) BindThread(ctx context.Context, binding ThreadBinding) (bool, error) {
	binding = normalizeThreadBinding(binding)
	if err := validateThreadBinding(binding); err != nil {
		return false, fmt.Errorf("validate session thread binding: %w", err)
	}

	var created bool

	if err := r.pool.QueryRow(ctx, queryBindThread,
		binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID,
	).Scan(&created); err != nil {
		return false, fmt.Errorf("bind session thread: %w", classifyThreadBindingError(err))
	}

	return created, nil
}

// DeleteThreadBinding은 호출자가 방금 만든 정확한 binding만 보상 삭제한다.
func (r *PGMetadataRepo) DeleteThreadBinding(ctx context.Context, binding ThreadBinding) error {
	binding = normalizeThreadBinding(binding)
	if err := validateThreadBinding(binding); err != nil {
		return fmt.Errorf("validate session thread binding deletion: %w", err)
	}

	if _, err := r.pool.Exec(ctx, queryDeleteThreadBinding,
		binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID,
	); err != nil {
		return fmt.Errorf("delete session thread binding: %w", err)
	}

	return nil
}

// IsThreadBindingPermanentError는 retry로 바뀌지 않는 binding 불변식 위반을 판별한다.
func IsThreadBindingPermanentError(err error) bool {
	if errors.Is(err, ErrThreadBindingConflict) ||
		errors.Is(err, ErrThreadBindingOwnerUnavailable) {
		return true
	}

	pgErr, ok := errors.AsType[*pgconn.PgError](err)
	if !ok {
		return false
	}

	switch pgErr.Code {
	case threadBindingConflictSQLState, threadBindingOwnerSQLState:
		return true
	default:
		return false
	}
}

func ThreadBindingSQLState(err error) string {
	if pgErr, ok := errors.AsType[*pgconn.PgError](err); ok {
		return pgErr.Code
	}

	return ""
}

func scanThreadResolution(row pgx.Row) (ThreadResolution, error) {
	var (
		resolution ThreadResolution
		source     string
	)

	if err := row.Scan(
		&resolution.Metadata.SessionID, &resolution.Metadata.RoomID,
		&resolution.Metadata.UserID, &resolution.Metadata.ThreadID,
		&resolution.Metadata.Seq, &resolution.Metadata.Preview,
		&resolution.Metadata.Summary, &resolution.Metadata.TurnCount,
		&resolution.Metadata.Pinned, &resolution.Metadata.CreatedAt,
		&resolution.Metadata.UpdatedAt, &source,
	); err != nil {
		return ThreadResolution{}, fmt.Errorf("scan thread resolution: %w", err)
	}

	resolution.Source = ThreadResolutionSource(source)
	if !resolution.Source.Valid() {
		return ThreadResolution{}, fmt.Errorf("unknown thread resolution source %q", source)
	}

	return resolution, nil
}

func classifyThreadBindingError(err error) error {
	pgErr, ok := errors.AsType[*pgconn.PgError](err)
	if !ok {
		return err
	}

	switch pgErr.Code {
	case threadBindingConflictSQLState:
		return fmt.Errorf("%w: %w", ErrThreadBindingConflict, err)
	case threadBindingOwnerSQLState:
		return fmt.Errorf("%w: %w", ErrThreadBindingOwnerUnavailable, err)
	default:
		return err
	}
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
		return errors.New("session thread binding requires room, user, thread, and session IDs")
	}

	return nil
}
