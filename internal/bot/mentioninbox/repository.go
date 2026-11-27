package mentioninbox

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type StateRepository struct {
	db      *statedb.DB
	metrics RepositoryMetrics
}

type rowScanner interface {
	Scan(dest ...any) error
}

func NewStateRepository(db *statedb.DB, metrics RepositoryMetrics) *StateRepository {
	return &StateRepository{
		db:      db,
		metrics: normalizeRepositoryMetrics(metrics),
	}
}

func (repository *StateRepository) LoadActiveClaim(
	ctx context.Context,
	roomID,
	targetUserID string,
) (Claim, bool, error) {
	if repository == nil || repository.db == nil {
		return Claim{}, false, nil
	}

	claim, err := scanClaim(repository.db.Reader().QueryRowContext(
		ctx,
		loadActiveClaimSQL,
		strings.TrimSpace(roomID),
		strings.TrimSpace(targetUserID),
	))
	if errors.Is(err, sql.ErrNoRows) {
		return Claim{}, false, nil
	}

	if err != nil {
		return Claim{}, false, fmt.Errorf("load active mention digest claim: %w", err)
	}

	return claim, true, nil
}

func (repository *StateRepository) ListClaimItems(ctx context.Context, claimID string) ([]Item, error) {
	if repository == nil || repository.db == nil {
		return nil, errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	if claimID == "" {
		return nil, ErrClaimNotFound
	}

	rows, err := repository.db.Reader().QueryContext(ctx, loadClaimItemsSQL, claimID)
	if err != nil {
		return nil, fmt.Errorf("load mention digest claim items: %w", err)
	}
	defer rows.Close()

	items := make([]Item, 0, MaxClaimItems)

	for rows.Next() {
		item, scanErr := scanItem(rows)
		if scanErr != nil {
			return nil, fmt.Errorf("scan mention digest claim item: %w", scanErr)
		}

		items = append(items, item)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate mention digest claim items: %w", err)
	}

	return items, nil
}

func (repository *StateRepository) PrepareClaim(
	ctx context.Context,
	claimID,
	markdownBody,
	bodySHA256 string,
	richText bool,
) (Claim, error) {
	if repository == nil || repository.db == nil {
		return Claim{}, errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	markdownBody = strings.TrimSpace(markdownBody)

	if claimID == "" {
		return Claim{}, ErrClaimNotFound
	}

	if markdownBody == "" {
		return Claim{}, errors.New("mention digest markdown body is empty")
	}

	if utf8.RuneCountInString(markdownBody) > MaxMarkdownRunes {
		return Claim{}, fmt.Errorf("mention digest markdown body exceeds %d Unicode code points", MaxMarkdownRunes)
	}

	expectedHash := MarkdownSHA256(markdownBody)

	bodySHA256 = strings.TrimSpace(bodySHA256)

	if bodySHA256 != "" && bodySHA256 != expectedHash {
		return Claim{}, errors.New("mention digest markdown body hash mismatch")
	}

	bodySHA256 = expectedHash

	claim, err := repository.prepareClaimRow(ctx, claimID, markdownBody, bodySHA256, richText)
	if err == nil {
		return claim, nil
	}

	if !errors.Is(err, sql.ErrNoRows) {
		return Claim{}, fmt.Errorf("prepare mention digest claim: %w", err)
	}

	claim, err = repository.loadClaim(ctx, claimID)
	if err != nil {
		return Claim{}, fmt.Errorf("load claim after prepare race: %w", err)
	}

	if claim.State != ClaimStateReady && claim.State != ClaimStateDelivered {
		return Claim{}, ErrClaimNotReady
	}

	if strings.TrimSpace(claim.MarkdownBody) == "" || claim.BodySHA256 != MarkdownSHA256(claim.MarkdownBody) {
		return Claim{}, errors.Join(ErrPermanentValidation, errors.New("stored mention digest body integrity check failed"))
	}

	return claim, nil
}

func (repository *StateRepository) prepareClaimRow(ctx context.Context, claimID, markdownBody, bodySHA256 string, richText bool) (Claim, error) {
	preparedAt := time.Now().UTC()

	var claim Claim

	err := statedb.Write(ctx, repository.db, func(tx *statedb.Tx) error {
		var scanErr error

		claim, scanErr = scanClaim(tx.QueryRowContext(ctx, prepareClaimSQL, claimID, markdownBody, bodySHA256, preparedAt.UnixMilli(), richText))

		return scanErr
	})
	if err != nil {
		return Claim{}, fmt.Errorf("write prepared mention digest claim: %w", err)
	}

	return claim, nil
}

func (repository *StateRepository) loadClaim(ctx context.Context, claimID string) (Claim, error) {
	claim, err := scanClaim(repository.db.Reader().QueryRowContext(ctx, loadClaimSQL, claimID))
	if errors.Is(err, sql.ErrNoRows) {
		return Claim{}, ErrClaimNotFound
	}

	if err != nil {
		return Claim{}, fmt.Errorf("load mention digest claim: %w", err)
	}

	return claim, nil
}

func scanClaim(row rowScanner) (Claim, error) {
	var (
		claim                                      Claim
		returnedAt, createdAt, updatedAt           int64
		firstAttemptAt, lastAttemptAt, completedAt sql.NullInt64
	)

	err := row.Scan(
		&claim.ID,
		&claim.RoomID,
		&claim.TargetUserID,
		&claim.ReturnMessageID,
		&claim.ReplyThreadID,
		&claim.ReplyThreadScope,
		&returnedAt,
		&claim.State,
		&claim.MarkdownBody,
		&claim.BodySHA256,
		&claim.RemainingCount,
		&claim.Attempts,
		&firstAttemptAt,
		&lastAttemptAt,
		&completedAt,
		&createdAt,
		&updatedAt,
		&claim.RichText,
	)
	if err != nil {
		return Claim{}, fmt.Errorf("scan claim: %w", err)
	}

	claim.ReturnedAt = msTime(returnedAt)
	claim.CreatedAt = msTime(createdAt)
	claim.UpdatedAt = msTime(updatedAt)
	claim.FirstAttemptAt = nullMSTime(firstAttemptAt)
	claim.LastAttemptAt = nullMSTime(lastAttemptAt)
	claim.CompletedAt = nullMSTime(completedAt)

	return claim, nil
}

func scanItem(row rowScanner) (Item, error) {
	var (
		item                              Item
		mentionedAt, createdAt, updatedAt int64
		consumedAt                        sql.NullInt64
	)

	err := row.Scan(
		&item.ID,
		&item.RoomID,
		&item.TargetUserID,
		&item.SourceMessageID,
		&item.SourceThreadScope,
		&item.SourceThreadID,
		&item.SenderUserID,
		&item.SenderNameSnapshot,
		&mentionedAt,
		&item.State,
		&item.ClaimID,
		&item.ResolutionReason,
		&consumedAt,
		&createdAt,
		&updatedAt,
	)
	if err != nil {
		return Item{}, fmt.Errorf("scan item: %w", err)
	}

	item.MentionedAt = msTime(mentionedAt)
	item.CreatedAt = msTime(createdAt)
	item.UpdatedAt = msTime(updatedAt)
	item.ConsumedAt = nullMSTime(consumedAt)

	return item, nil
}

func msTime(ms int64) time.Time {
	return time.UnixMilli(ms).UTC()
}

func nullMSTime(ms sql.NullInt64) *time.Time {
	if !ms.Valid {
		return nil
	}

	value := msTime(ms.Int64)

	return &value
}
