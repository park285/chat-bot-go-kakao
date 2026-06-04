package sessioncmd

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s Controller) resolveActiveSession(ctx context.Context, meta *messageContext) error {
	if s.Deps.Catalog == nil {
		return nil
	}

	sessionID, err := s.resolveOrMigrateSession(ctx, meta)
	if err != nil {
		return fmt.Errorf("resolve active session: %w", err)
	}

	meta.ActiveSessionID = sessionID
	s.ensureResolvedSessionMetadata(ctx, meta, sessionID)
	s.loadSessionThreadFromMetadata(ctx, meta, sessionID)
	s.loadUserChatSettings(ctx, meta)

	if shouldStartNewSessionForIncomingThread(meta) {
		_, nextSessionID, createErr := s.createAndActivateSessionLocked(ctx, meta)
		if createErr != nil {
			return fmt.Errorf("create session for incoming thread: %w", createErr)
		}

		meta.ActiveSessionID = nextSessionID
		s.loadUserChatSettings(ctx, meta)
	}

	return nil
}

func shouldStartNewSessionForIncomingThread(meta *messageContext) bool {
	if meta == nil {
		return false
	}

	if meta.ThreadScope <= 0 && strings.TrimSpace(meta.ObservedThreadID) == "" {
		return false
	}

	currentThreadID := meta.SessionThreadKey()
	activeThreadID := strings.TrimSpace(meta.ActiveThreadID)

	if currentThreadID == "" || activeThreadID == "" {
		return false
	}

	return currentThreadID != activeThreadID
}

func (s Controller) resolveOrMigrateSession(ctx context.Context, meta *messageContext) (string, error) {
	sessionID, err := s.Deps.Catalog.GetActiveSession(ctx, meta.RoomID, meta.UserID)
	if err != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("get_active_session_failed", slog.Any("error", err))
	}

	if sessionID != "" {
		return sessionID, nil
	}

	ref, migrateErr := s.Deps.Catalog.MigrateLegacySession(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
	if migrateErr != nil {
		return "", fmt.Errorf("migrate legacy session: %w", migrateErr)
	}

	return ref.SessionID, nil
}

func (s Controller) ensureResolvedSessionMetadata(ctx context.Context, meta *messageContext, sessionID string) {
	if s.Deps.MetadataRepo == nil || meta == nil || strings.TrimSpace(sessionID) == "" {
		return
	}

	metas, metaErr := s.Deps.MetadataRepo.GetBySessionIDs(ctx, []string{sessionID})
	if metaErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_metadata_lookup_failed", slog.Any("error", metaErr), slog.String("session_id", sessionID))
		}

		return
	}

	if len(metas) > 0 {
		return
	}

	seq, seqErr := s.Deps.MetadataRepo.NextSeq(ctx, meta.RoomID, meta.UserID)
	if seqErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_metadata_backfill_seq_failed",
				slog.Any("error", seqErr),
				slog.String("room", meta.RoomID),
				slog.String("user_id", meta.UserID),
				slog.String("session_id", sessionID),
			)
		}

		return
	}

	upsertSessionMetadataBestEffort(ctx, s.Deps.Logger, s.Deps.MetadataRepo, &session.SessionMetadata{
		SessionID: sessionID,
		RoomID:    meta.RoomID,
		UserID:    meta.UserID,
		ThreadID:  meta.SessionThreadKey(),
		Seq:       seq,
	})
}

func (s Controller) loadSessionThreadFromMetadata(ctx context.Context, meta *messageContext, sessionID string) {
	if s.Deps.MetadataRepo != nil {
		metas, metaErr := s.Deps.MetadataRepo.GetBySessionIDs(ctx, []string{sessionID})
		if metaErr == nil && len(metas) > 0 {
			if metas[0].ThreadID != "" {
				meta.ActiveThreadID = metas[0].ThreadID
			}
		}
	}

	if meta.ActiveThreadID == "" {
		meta.ActiveThreadID = meta.SessionThreadKey()
	}
}

func (s Controller) loadUserChatSettings(ctx context.Context, meta *messageContext) {
	if s.Deps.Memory == nil || meta == nil {
		return
	}

	settings, err := s.Deps.Memory.GetChatSettings(ctx, meta.UserID)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("chat_settings_load_failed", slog.Any("error", err), slog.String("user_id", meta.UserID))
		}

		return
	}

	if canonical, ok := allowedSessionModel(settings.Model, s.Deps.SessionAllowedModels); ok {
		meta.SessionModel = canonical
	} else if strings.TrimSpace(settings.Model) != "" && len(s.Deps.SessionAllowedModels) > 0 && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("chat_settings_model_ignored",
			slog.String("user_id", meta.UserID),
			slog.String("model", settings.Model))
	}
}

func (s Controller) handleReset(ctx context.Context, meta *messageContext) {
	if err := s.resetSession(ctx, meta); err != nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.errors.session_reset_failed"), "send_session_reset_failure_message_failed")

		return
	}

	s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.reset.done"), "send_session_reset_message_failed")
}

func (s Controller) handleResetMemory(ctx context.Context, meta *messageContext) {
	if err := s.resetSession(ctx, meta); err != nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.errors.session_reset_failed"), "send_session_reset_failure_message_failed")

		return
	}

	if !s.Deps.LongTermMemoryEnabled {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.reset.done"), "send_session_reset_message_failed")

		return
	}

	if err := s.Deps.Memory.ResetMemory(ctx, meta.RoomID, meta.UserID); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("memory_reset_failed",
				slog.Any("error", err),
				slog.String("room", meta.RoomID),
				slog.String("user_id", meta.UserID),
			)
		}

		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.errors.memory_reset_failed"), "send_memory_reset_failure_message_failed")

		return
	}

	s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.reset.memory_done"), "send_memory_reset_message_failed")
}

func (s Controller) resetSession(ctx context.Context, meta *messageContext) error {
	keys := meta.SessionKeyArgs()
	if err := s.Deps.Sessions.Reset(ctx, keys.RoomID, keys.ThreadID, keys.UserID); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_reset_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
		}

		return fmt.Errorf("reset session store: %w", err)
	}

	if meta.ActiveSessionID != "" && s.Deps.MetadataRepo != nil {
		if resetErr := s.Deps.MetadataRepo.ResetTurnCount(ctx, meta.ActiveSessionID); resetErr != nil && s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_metadata_reset_failed", slog.Any("error", resetErr), slog.String("session_id", meta.ActiveSessionID))
		}
	}

	return nil
}
