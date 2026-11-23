package session

import (
	"context"
	"fmt"
)

func (s *Store) RemoveAppliedExchange(ctx context.Context, sessionID, idempotencyKey string) error {
	if s == nil || !s.hasRepository() {
		return errStoreUnavailable
	}

	sid, err := storeSessionID(sessionID)
	if err != nil {
		return fmt.Errorf("remove managed applied exchange: %w", err)
	}

	if err := s.memoryV2.repo.RemoveAppliedExchange(ctx, sid, idempotencyKey); err != nil {
		return fmt.Errorf("remove managed applied exchange: %w", err)
	}

	return nil
}
