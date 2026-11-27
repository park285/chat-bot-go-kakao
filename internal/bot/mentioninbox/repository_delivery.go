package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (repository *StateRepository) RecordDeliveryStart(
	ctx context.Context,
	claimID string,
	startedAt time.Time,
) (bool, error) {
	if repository == nil || repository.db == nil {
		return false, errors.New("mention inbox repository is unavailable")
	}

	claimID = strings.TrimSpace(claimID)
	if claimID == "" {
		return false, ErrClaimNotFound
	}

	var recorded int64

	err := statedb.Write(ctx, repository.db, func(tx *statedb.Tx) error {
		var execErr error

		recorded, execErr = execCount(ctx, tx, recordDeliveryStartSQL, claimID, startedAt.UnixMilli())

		return execErr
	})
	if err != nil {
		return false, fmt.Errorf("record mention digest delivery start: %w", err)
	}

	return recorded == 1, nil
}
