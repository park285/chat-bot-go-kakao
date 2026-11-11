package sessioncmd

import (
	"context"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const threadBindingCompensateTimeout = 10 * time.Second

// bindLoadedSessionThread는 현재 명령/스레드에만 load alias를 연결하며 이후 일반 root 질문에는 선택을 전파하지 않는다.
func (s Controller) bindLoadedSessionThread(
	ctx context.Context,
	meta *types.MessageContext,
	md *session.SessionMetadata,
) (session.ThreadBinding, bool, bool) {
	binding := session.ThreadBinding{
		RoomID:    meta.RoomID,
		UserID:    meta.UserID,
		ThreadID:  strings.TrimSpace(meta.ThreadID),
		SessionID: md.SessionID,
	}
	if binding.ThreadID == "" {
		return binding, false, true
	}

	created, err := s.Deps.MetadataRepo.BindThread(ctx, binding)
	if err == nil {
		return binding, created, true
	}

	if s.Deps.Logger != nil {
		s.Deps.Logger.Warn("session_load_thread_bind_failed",
			slog.Any("error", err),
			slog.String("sqlstate", session.ThreadBindingSQLState(err)),
			slog.String("session_id", md.SessionID),
		)
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.load_failed"), types.ReplyPolicy{FailureLog: "send_session_load_failed_message_failed"})

	return binding, false, false
}

func (s Controller) compensateLoadedSessionBinding(ctx context.Context, binding session.ThreadBinding) {
	deleteCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), threadBindingCompensateTimeout)
	defer cancel()

	if err := s.Deps.MetadataRepo.DeleteThreadBinding(deleteCtx, binding); err != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("session_load_thread_binding_rollback_failed",
			slog.Any("error", err),
			slog.String("sqlstate", session.ThreadBindingSQLState(err)),
			slog.String("session_id", binding.SessionID),
		)
	}
}
