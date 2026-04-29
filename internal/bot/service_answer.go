package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s sessionController) resolveActiveSession(ctx context.Context, meta *messageContext) error {
	if s.catalog == nil {
		return nil
	}

	sessionID, err := s.resolveOrMigrateSession(ctx, meta)
	if err != nil {
		return fmt.Errorf("resolve active session: %w", err)
	}

	meta.activeSessionID = sessionID
	s.ensureResolvedSessionMetadata(ctx, meta, sessionID)
	s.loadSessionThreadFromMetadata(ctx, meta, sessionID)
	s.loadUserChatSettings(ctx, meta)

	if s.shouldStartNewSessionForIncomingThread(meta) {
		_, nextSessionID, createErr := s.createAndActivateSessionLocked(ctx, meta)
		if createErr != nil {
			return fmt.Errorf("create session for incoming thread: %w", createErr)
		}

		meta.activeSessionID = nextSessionID
		s.loadUserChatSettings(ctx, meta)
	}

	return nil
}

func (s sessionController) shouldStartNewSessionForIncomingThread(meta *messageContext) bool {
	if meta == nil {
		return false
	}

	if meta.threadScope <= 0 && strings.TrimSpace(meta.observedThreadID) == "" {
		return false
	}

	currentThreadID := meta.sessionThreadKey()
	activeThreadID := strings.TrimSpace(meta.activeThreadID)

	if currentThreadID == "" || activeThreadID == "" {
		return false
	}

	return currentThreadID != activeThreadID
}

func (s sessionController) resolveOrMigrateSession(ctx context.Context, meta *messageContext) (string, error) {
	sessionID, err := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID)
	if err != nil && s.logger != nil {
		s.logger.Warn("get_active_session_failed", slog.Any("error", err))
	}

	if sessionID != "" {
		return sessionID, nil
	}

	ref, migrateErr := s.catalog.MigrateLegacySession(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
	if migrateErr != nil {
		return "", fmt.Errorf("migrate legacy session: %w", migrateErr)
	}

	return ref.SessionID, nil
}

func (s sessionController) ensureResolvedSessionMetadata(ctx context.Context, meta *messageContext, sessionID string) {
	if s.metadataRepo == nil || meta == nil || strings.TrimSpace(sessionID) == "" {
		return
	}

	metas, metaErr := s.metadataRepo.GetBySessionIDs(ctx, []string{sessionID})
	if metaErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_metadata_lookup_failed", slog.Any("error", metaErr), slog.String("session_id", sessionID))
		}

		return
	}

	if len(metas) > 0 {
		return
	}

	seq, seqErr := s.metadataRepo.NextSeq(ctx, meta.roomID, meta.userID)
	if seqErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_metadata_backfill_seq_failed",
				slog.Any("error", seqErr),
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("session_id", sessionID),
			)
		}

		return
	}

	s.upsertSessionMetadataBestEffort(ctx, &session.SessionMetadata{
		SessionID: sessionID,
		RoomID:    meta.roomID,
		UserID:    meta.userID,
		ThreadID:  meta.sessionThreadKey(),
		Seq:       seq,
	})
}

func (s sessionController) loadSessionThreadFromMetadata(ctx context.Context, meta *messageContext, sessionID string) {
	if s.metadataRepo != nil {
		metas, metaErr := s.metadataRepo.GetBySessionIDs(ctx, []string{sessionID})
		if metaErr == nil && len(metas) > 0 {
			if metas[0].ThreadID != "" {
				meta.activeThreadID = metas[0].ThreadID
			}
		}
	}

	if meta.activeThreadID == "" {
		meta.activeThreadID = meta.sessionThreadKey()
	}
}

func (s sessionController) loadUserChatSettings(ctx context.Context, meta *messageContext) {
	if s.memory == nil || meta == nil {
		return
	}

	settings, err := s.memory.GetChatSettings(ctx, meta.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("chat_settings_load_failed", slog.Any("error", err), slog.String("user_id", meta.userID))
		}

		return
	}

	if canonical, ok := s.allowedSessionModel(settings.Model); ok {
		meta.sessionModel = canonical
	} else if strings.TrimSpace(settings.Model) != "" && len(s.sessionAllowedModels) > 0 && s.logger != nil {
		s.logger.Warn("chat_settings_model_ignored",
			slog.String("user_id", meta.userID),
			slog.String("model", settings.Model))
	}
}

func (s sessionController) handleReset(ctx context.Context, meta *messageContext) {
	if err := s.resetSession(ctx, meta); err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send session reset failure message failed"})
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.reset.done"), replyPolicy{failureLog: "send session reset message failed"})
}

func (s sessionController) handleResetMemory(ctx context.Context, meta *messageContext) {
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

func (s sessionController) resetSession(ctx context.Context, meta *messageContext) error {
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
