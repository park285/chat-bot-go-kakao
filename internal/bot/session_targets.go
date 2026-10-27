package bot

import (
	"context"
	"errors"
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

// Load는 잠금 없이 해석한 활성 세션 snapshot을 읽는다. 관리 조회가 대상 사용자의 질문 잠금을 잡지 않아야
// 조회 중 도착한 질문이 already_processing으로 거절되지 않는다.
func (m sessionTargets) Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error) {
	target, err := m.controller().SnapshotTarget(ctx, &types.MessageContext{RoomID: roomID, ThreadID: threadID, UserID: userID})
	if err != nil {
		return session.Session{}, fmt.Errorf("resolve session target: %w", err)
	}

	if target.ActiveSessionID == "" {
		return session.Session{}, nil
	}

	loaded, err := m.service.sessions.Load(ctx, target.ActiveSessionID, "", "")
	if err != nil {
		return session.Session{}, fmt.Errorf("load resolved session: %w", err)
	}

	return loaded, nil
}

func (m sessionTargets) Reset(ctx context.Context, roomID, threadID, userID string) error {
	controller := m.controller()
	if err := controller.ResetTarget(ctx, &types.MessageContext{RoomID: roomID, ThreadID: threadID, UserID: userID}); err != nil {
		if errors.Is(err, sessioncmd.ErrSessionTargetBusy) {
			return fmt.Errorf("reset session target: %w: %w", admin.ErrSessionTargetBusy, err)
		}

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
