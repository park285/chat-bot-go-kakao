package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"
)

func (repository *PostgresRepository) RecordDeliveryStart(
	ctx context.Context,
	claimID string,
	startedAt time.Time,
) (bool, error) {
	if repository == nil || repository.pool == nil {
		return false, errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	if claimID == "" {
		return false, ErrClaimNotFound
	}

	commandTag, err := repository.pool.Exec(ctx, queryRecordDeliveryStart, claimID, startedAt.UTC())
	if err != nil {
		return false, fmt.Errorf("record mention digest delivery start: %w", err)
	}

	return commandTag.RowsAffected() == 1, nil
}
