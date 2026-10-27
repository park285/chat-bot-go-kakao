package sessioncmd

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// ResolveQuestionSession은 session 락 안에서 질문의 inbound thread 또는 root를 복원하고 없으면 생성한다.
// 활성 포인터는 갱신하지만 다른 root의 대화 재사용 근거로 읽지 않는다.
func (s Controller) ResolveQuestionSession(ctx context.Context, meta *types.MessageContext) error {
	if s.Deps.Catalog == nil {
		return nil
	}

	if s.Deps.MetadataRepo == nil {
		return errors.New("resolve question session: session metadata repository is unavailable")
	}

	// DEC-20260906-chatbotgo-thread-session-isolation: 새 root는 분리하되 같은 root 재처리는 저장된 owner로 수렴한다.
	threadID := strings.TrimSpace(meta.ObservedThreadID)
	if threadID == "" {
		threadID = meta.SessionThreadKey()
	}

	if threadID == "" {
		threadID = strings.TrimSpace(meta.ChatLogID)
	}

	if threadID == "" {
		return errors.New("resolve question session: inbound thread and root identity are unavailable")
	}

	if err := s.resolveThreadActiveSession(ctx, meta, threadID, true); err != nil {
		return fmt.Errorf("resolve question conversation scope: %w", err)
	}

	return nil
}

func (s Controller) ResolveActiveSession(ctx context.Context, meta *types.MessageContext) error {
	return s.resolveSession(ctx, meta, true)
}

func (s Controller) resolveSession(ctx context.Context, meta *types.MessageContext, create bool) error {
	if s.Deps.Catalog == nil {
		return nil
	}

	if s.Deps.MetadataRepo == nil {
		return errors.New("resolve active session: session metadata repository is unavailable")
	}

	threadID := meta.SessionThreadKey()
	if threadID == "" {
		if err := s.resolveRootActiveSession(ctx, meta, create); err != nil {
			return fmt.Errorf("resolve root conversation scope: %w", err)
		}
	} else if err := s.resolveThreadActiveSession(ctx, meta, threadID, create); err != nil {
		return fmt.Errorf("resolve thread conversation scope: %w", err)
	}

	return nil
}

func (s Controller) resolveThreadActiveSession(ctx context.Context, meta *types.MessageContext, threadID string, create bool) error {
	resolution, err := s.Deps.MetadataRepo.ResolveThread(ctx, meta.RoomID, meta.UserID, threadID)
	switch {
	case errors.Is(err, session.ErrMetadataNotFound):
		if !create {
			return nil
		}

		_, createErr := s.createAndActivateSessionLocked(ctx, meta, threadID)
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

	if !resolution.Source.Valid() {
		return errors.New("resolve active session: unknown thread resolution source")
	}

	if guardErr := s.checkSessionPublicationAllowed(ctx, metadata.SessionID); guardErr != nil {
		return fmt.Errorf("check thread session publication: %w", guardErr)
	}

	if create {
		if err := s.Deps.Catalog.SetActiveSession(ctx, meta.RoomID, meta.UserID, metadata.SessionID); err != nil {
			return fmt.Errorf("restore active session for conversation scope: %w", err)
		}
	}

	meta.ActiveSessionID = metadata.SessionID
	meta.SessionOriginThreadID = strings.TrimSpace(metadata.ThreadID)

	s.logThreadResolution(string(resolution.Source))

	return nil
}

func (s Controller) logThreadResolution(source string) {
	if s.Deps.Logger == nil {
		return
	}

	s.Deps.Logger.Info("session_thread_resolved", slog.String("source", source))
}

func (s Controller) resolveRootActiveSession(ctx context.Context, meta *types.MessageContext, create bool) error {
	sessionID, err := s.Deps.Catalog.GetActiveSession(ctx, meta.RoomID, meta.UserID)
	if err != nil {
		return fmt.Errorf("resolve root active session: %w", err)
	}

	if sessionID == "" {
		if !create {
			return nil
		}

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
		if !create {
			return nil
		}

		if createErr := s.createRootSession(ctx, meta); createErr != nil {
			return fmt.Errorf("replace stale root session: %w", createErr)
		}

		return nil
	}

	if len(metas) != 1 || metas[0].SessionID != sessionID || metas[0].RoomID != meta.RoomID || metas[0].UserID != meta.UserID {
		return errors.New("resolve root active session: metadata scope mismatch")
	}

	if guardErr := s.checkSessionPublicationAllowed(ctx, sessionID); guardErr != nil {
		return fmt.Errorf("check root session activation: %w", guardErr)
	}

	meta.ActiveSessionID = sessionID
	meta.SessionOriginThreadID = strings.TrimSpace(metas[0].ThreadID)

	return nil
}

func (s Controller) createRootSession(ctx context.Context, meta *types.MessageContext) error {
	if _, err := s.createAndActivateSessionLocked(ctx, meta, meta.SessionThreadKey()); err != nil {
		return fmt.Errorf("create root session: %w", err)
	}

	return nil
}

func (s Controller) HandleResetCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if err := s.ResetTarget(ctx, meta); err != nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.errors.session_reset_failed"), "send_session_reset_failure_message_failed")

		return
	}

	s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.reset.done"), "send_session_reset_message_failed")
}

func (s Controller) resetSession(ctx context.Context, meta *types.MessageContext) error {
	if meta == nil || meta.ActiveSessionID == "" {
		return errors.New("reset requires a resolved managed session")
	}

	keys := meta.SessionKeyArgs()
	if err := s.Deps.Sessions.Reset(ctx, keys.RoomID, keys.ThreadID, keys.UserID); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_reset_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
		}

		return fmt.Errorf("reset session store: %w", err)
	}

	if meta.ActiveSessionID != "" && s.Deps.MetadataRepo != nil {
		if resetErr := s.Deps.MetadataRepo.ResetTurnCount(ctx, meta.ActiveSessionID); resetErr != nil {
			return fmt.Errorf("reset session metadata: %w", resetErr)
		}
	}

	return nil
}
