package session

import (
	"context"
	"fmt"
)

func (s *Store) RemoveAppliedExchange(ctx context.Context, roomID, threadID, userID, idempotencyKey string) error {
	if err := s.ensureIdempotencyRepository(); err != nil {
		return fmt.Errorf("remove applied exchange: %w", err)
	}

	if err := s.memoryV2.repo.RemoveAppliedExchange(ctx, sessionScopeID(roomID, threadID, userID), idempotencyKey); err != nil {
		return fmt.Errorf("remove applied exchange: %w", err)
	}

	return nil
}

func (s *Store) RemoveManagedAppliedExchange(ctx context.Context, sessionID, idempotencyKey string) error {
	if err := s.ensureIdempotencyRepository(); err != nil {
		return fmt.Errorf("remove managed applied exchange: %w", err)
	}

	if err := s.memoryV2.repo.RemoveAppliedExchange(ctx, sessionScopeID(sessionID, "", ""), idempotencyKey); err != nil {
		return fmt.Errorf("remove managed applied exchange: %w", err)
	}

	return nil
}

func (s *Store) ensureIdempotencyRepository() error {
	if _, err := s.clientOrError(); err != nil {
		return fmt.Errorf("validate session client: %w", err)
	}

	if s.memoryV2 == nil || s.memoryV2.repo == nil {
		return errStoreUnavailable
	}

	return nil
}
