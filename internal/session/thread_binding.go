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
	ErrThreadBindingCapacity         = errors.New("session thread binding capacity exceeded")
)

const (
	threadBindingConflictSQLState = "PTB01"
	threadBindingOwnerSQLState    = "PTB02"
	threadBindingCapacitySQLState = "PTB03"
)

// ResolveThread는 exact metadata를 우선하고 durable binding을 차선으로 조회한다.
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

// BindThread는 동일 owner의 thread binding을 멱등 생성하고 새 행 생성 여부를 반환한다.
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
		errors.Is(err, ErrThreadBindingOwnerUnavailable) ||
		errors.Is(err, ErrThreadBindingCapacity) {
		return true
	}

	var pgErr *pgconn.PgError

	if !errors.As(err, &pgErr) {
		return false
	}

	switch pgErr.Code {
	case threadBindingConflictSQLState, threadBindingOwnerSQLState, threadBindingCapacitySQLState:
		return true
	default:
		return false
	}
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
		&resolution.Metadata.Pinned, &resolution.Metadata.Model,
		&resolution.Metadata.Temperature, &resolution.Metadata.CreatedAt,
		&resolution.Metadata.UpdatedAt, &source,
	); err != nil {
		return ThreadResolution{}, fmt.Errorf("scan thread resolution: %w", err)
	}

	resolution.Source = ThreadResolutionSource(source)

	return resolution, nil
}

func classifyThreadBindingError(err error) error {
	var pgErr *pgconn.PgError

	if !errors.As(err, &pgErr) {
		return err
	}

	switch pgErr.Code {
	case threadBindingConflictSQLState:
		return fmt.Errorf("%w: %w", ErrThreadBindingConflict, err)
	case threadBindingOwnerSQLState:
		return fmt.Errorf("%w: %w", ErrThreadBindingOwnerUnavailable, err)
	case threadBindingCapacitySQLState:
		return fmt.Errorf("%w: %w", ErrThreadBindingCapacity, err)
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
