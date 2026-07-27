package sessioncmd

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s Controller) resolveActiveSession(ctx context.Context, meta *types.MessageContext) error {
	if s.Deps.Catalog == nil {
		return nil
	}

	if s.Deps.MetadataRepo == nil {
		return errors.New("resolve active session: session metadata repository is unavailable")
	}

	threadID := meta.SessionThreadKey()
	if threadID == "" {
		if err := s.resolveRootActiveSession(ctx, meta); err != nil {
			return fmt.Errorf("resolve root conversation scope: %w", err)
		}
	} else if err := s.resolveThreadActiveSession(ctx, meta, threadID); err != nil {
		return fmt.Errorf("resolve thread conversation scope: %w", err)
	}

	s.loadUserChatSettings(ctx, meta)

	return nil
}

func (s Controller) resolveThreadActiveSession(ctx context.Context, meta *types.MessageContext, threadID string) error {
	resolution, err := s.Deps.MetadataRepo.ResolveThread(ctx, meta.RoomID, meta.UserID, threadID)
	switch {
	case errors.Is(err, session.ErrMetadataNotFound):
		_, _, createErr := s.createAndActivateSessionLocked(ctx, meta)
		if createErr != nil {
			return fmt.Errorf("create session for conversation scope: %w", createErr)
		}

		s.logThreadResolution("new_session")

		return nil
	case err != nil:
		return fmt.Errorf("resolve session metadata by thread: %w", err)
	}

	metadata := &resolution.Metadata
	if metadata.RoomID != meta.RoomID || metadata.UserID != meta.UserID {
		return errors.New("resolve active session: metadata scope mismatch")
	}

	if resolution.Source == session.ThreadResolutionExactMetadata && strings.TrimSpace(metadata.ThreadID) != threadID {
		return errors.New("resolve active session: exact metadata thread mismatch")
	}

	if resolution.Source != session.ThreadResolutionExactMetadata && resolution.Source != session.ThreadResolutionDurableBinding {
		return errors.New("resolve active session: unknown thread resolution source")
	}

	if err := s.Deps.Catalog.SetActiveSession(ctx, meta.RoomID, meta.UserID, metadata.SessionID); err != nil {
		return fmt.Errorf("restore active session for conversation scope: %w", err)
	}

	meta.ActiveSessionID = metadata.SessionID
	meta.ActiveThreadID = strings.TrimSpace(metadata.ThreadID)

	s.logThreadResolution(string(resolution.Source))

	return nil
}

func (s Controller) logThreadResolution(source string) {
	if s.Deps.Logger == nil {
		return
	}

	s.Deps.Logger.Info("session_thread_resolved", slog.String("source", source))
}

func (s Controller) resolveRootActiveSession(ctx context.Context, meta *types.MessageContext) error {
	sessionID, err := s.Deps.Catalog.GetActiveSession(ctx, meta.RoomID, meta.UserID)
	if err != nil {
		return fmt.Errorf("resolve root active session: %w", err)
	}

	if sessionID == "" {
		if createErr := s.createRootSession(ctx, meta); createErr != nil {
			return fmt.Errorf("create missing root session: %w", createErr)
		}

		return nil
	}

	metas, err := s.Deps.MetadataRepo.GetBySessionIDs(ctx, []string{sessionID})
	if err != nil {
		return fmt.Errorf("resolve root session metadata: %w", err)
	}

	if len(metas) == 0 {
		if createErr := s.createRootSession(ctx, meta); createErr != nil {
			return fmt.Errorf("replace stale root session: %w", createErr)
		}

		return nil
	}

	if len(metas) != 1 || metas[0].SessionID != sessionID || metas[0].RoomID != meta.RoomID || metas[0].UserID != meta.UserID {
		return errors.New("resolve root active session: metadata scope mismatch")
	}

	meta.ActiveSessionID = sessionID
	meta.ActiveThreadID = strings.TrimSpace(metas[0].ThreadID)

	return nil
}

func (s Controller) createRootSession(ctx context.Context, meta *types.MessageContext) error {
	if _, _, err := s.createAndActivateSessionLocked(ctx, meta); err != nil {
		return fmt.Errorf("create root session: %w", err)
	}

	return nil
}

func (s Controller) loadUserChatSettings(_ context.Context, meta *types.MessageContext) {
	if meta == nil {
		return
	}

	// Persisted model/temperature fields remain schema-compatible but are inert.
	meta.SessionModel = strings.TrimSpace(s.Deps.DefaultChatModel)
	meta.SessionTemperature = nil
}

func (s Controller) handleReset(ctx context.Context, meta *types.MessageContext) {
	if err := s.resetSession(ctx, meta); err != nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.errors.session_reset_failed"), "send_session_reset_failure_message_failed")

		return
	}

	s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.reset.done"), "send_session_reset_message_failed")
}

func (s Controller) resetSession(ctx context.Context, meta *types.MessageContext) error {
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
