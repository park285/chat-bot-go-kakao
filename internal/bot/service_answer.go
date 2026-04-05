package bot

import (
	"context"
	"fmt"
	"log/slog"
)

func (s *Service) resolveActiveSession(ctx context.Context, meta *messageContext) error {
	if s.catalog == nil {
		return nil
	}

	sessionID, err := s.resolveOrMigrateSession(ctx, meta)
	if err != nil {
		return fmt.Errorf("resolve active session: %w", err)
	}

	meta.activeSessionID = sessionID
	s.loadSessionThreadFromMetadata(ctx, meta, sessionID)

	return nil
}

func (s *Service) resolveOrMigrateSession(ctx context.Context, meta *messageContext) (string, error) {
	sessionID, err := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID)
	if err != nil && s.logger != nil {
		s.logger.Warn("get_active_session_failed", slog.Any("error", err))
	}

	if sessionID != "" {
		return sessionID, nil
	}

	ref, migrateErr := s.catalog.MigrateLegacySession(ctx, meta.roomID, meta.threadID, meta.userID)
	if migrateErr != nil {
		return "", fmt.Errorf("migrate legacy session: %w", migrateErr)
	}

	return ref.SessionID, nil
}

func (s *Service) loadSessionThreadFromMetadata(ctx context.Context, meta *messageContext, sessionID string) {
	if s.metadataRepo != nil {
		metas, metaErr := s.metadataRepo.GetBySessionIDs(ctx, []string{sessionID})
		if metaErr == nil && len(metas) > 0 {
			if metas[0].ThreadID != "" {
				meta.activeThreadID = metas[0].ThreadID
			}

			meta.sessionModel = metas[0].Model
			meta.sessionTemperature = metas[0].Temperature
		}
	}

	if meta.activeThreadID == "" {
		meta.activeThreadID = meta.threadID
	}
}

func (s *Service) handleReset(ctx context.Context, meta *messageContext) {
	if err := s.resetSession(ctx, meta); err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send session reset failure message failed"})
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.reset.done"), replyPolicy{failureLog: "send session reset message failed"})
}

func (s *Service) handleResetMemory(ctx context.Context, meta *messageContext) {
	if err := s.resetSession(ctx, meta); err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send session reset failure message failed"})
		return
	}

	if !s.longTermMemoryEnabled {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.reset.done"), replyPolicy{failureLog: "send session reset message failed"})
		return
	}

	if err := s.memory.ResetMemory(ctx, meta.roomID, meta.userID); err != nil {
		if s.logger != nil {
			s.logger.Warn("memory_reset_failed",
				slog.Any("error", err),
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
			)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.memory_reset_failed"), replyPolicy{failureLog: "send memory reset failure message failed"})

		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.reset.memory_done"), replyPolicy{failureLog: "send memory reset message failed"})
}

func (s *Service) resetSession(ctx context.Context, meta *messageContext) error {
	keys := meta.sessionKeyArgs()
	if err := s.sessions.Reset(ctx, keys.roomID, keys.threadID, keys.userID); err != nil {
		if s.logger != nil {
			s.logger.Warn("session_reset_failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}

		return fmt.Errorf("reset session store: %w", err)
	}

	if meta.activeSessionID != "" && s.metadataRepo != nil {
		if resetErr := s.metadataRepo.ResetTurnCount(ctx, meta.activeSessionID); resetErr != nil && s.logger != nil {
			s.logger.Warn("session_metadata_reset_failed", slog.Any("error", resetErr), slog.String("session_id", meta.activeSessionID))
		}
	}

	return nil
}
