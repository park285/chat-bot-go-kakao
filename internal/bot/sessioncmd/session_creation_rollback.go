package sessioncmd

import (
	"context"
	"errors"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s Controller) rollbackNewSessionAfterMetadataFailure(
	ctx context.Context,
	meta *types.MessageContext,
	sessionID string,
	metadataErr error,
) error {
	if s.Deps.Logger != nil {
		s.Deps.Logger.Warn("session_new_metadata_failed", slog.Any("error", metadataErr), slog.String("session_id", sessionID))
	}

	cleanupErr := s.Deps.Catalog.DeleteSession(ctx, meta.RoomID, meta.UserID, sessionID)
	if cleanupErr == nil {
		return metadataErr
	}

	if s.Deps.Logger != nil {
		s.Deps.Logger.Warn("session_new_metadata_rollback_failed", slog.Any("error", cleanupErr), slog.String("session_id", sessionID))
	}

	return errors.Join(metadataErr, cleanupErr)
}
