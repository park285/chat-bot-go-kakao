package bot

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s *Service) SessionTargets() admin.SessionManager {
	if s == nil {
		return nil
	}

	return sessionTargets{service: s}
}

type sessionTargets struct {
	service *Service
}

func (m sessionTargets) Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error) {
	var loaded session.Session

	controller := m.controller()

	err := controller.WithSessionTarget(ctx, &types.MessageContext{RoomID: roomID, ThreadID: threadID, UserID: userID}, func(ctx context.Context, target *types.MessageContext) error {
		var err error

		loaded, err = m.service.sessions.Load(ctx, target.ActiveSessionID, "", "")
		if err != nil {
			return fmt.Errorf("load resolved session: %w", err)
		}

		return nil
	})
	if err != nil {
		return session.Session{}, fmt.Errorf("load session target: %w", err)
	}

	return loaded, nil
}

func (m sessionTargets) Reset(ctx context.Context, roomID, threadID, userID string) error {
	controller := m.controller()
	if err := controller.ResetTarget(ctx, &types.MessageContext{RoomID: roomID, ThreadID: threadID, UserID: userID}); err != nil {
		return fmt.Errorf("reset session target: %w", err)
	}

	return nil
}

func (m sessionTargets) controller() sessioncmd.Controller {
	deps := sessionCmdDeps(m.service)

	deps.Runtime = sessionTargetRuntime{serviceRuntime{m.service}}

	return sessioncmd.Controller{Deps: deps}
}

// HTTP/관리자 대상 잠금 실패는 대상 사용자에게 채팅 메시지를 보내지 않는다.
type sessionTargetRuntime struct {
	serviceRuntime
}

func (r sessionTargetRuntime) AcquireSessionUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, _ time.Duration) (func(), bool) {
	key, err := resolveUserLockKey(meta, scope)
	if err != nil {
		return nil, false
	}

	handle, ok, err := r.userLock.locker.Acquire(ctx, key, 0)
	if err != nil || !ok {
		return nil, false
	}

	return r.userLock.newReleaseFunc(ctx, meta, scope, key, handle), true
}

func (r sessionTargetRuntime) AcquireAskLockForMutation(ctx context.Context, meta *types.MessageContext) func() {
	release, ok := r.AcquireSessionUserLock(ctx, meta, types.LockScopeAsk, 0)
	if !ok {
		return nil
	}

	return release
}
