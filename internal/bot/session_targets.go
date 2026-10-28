package bot

import (
	"context"
	"errors"
	"fmt"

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

// AcquireTargetLock은 점유(정상 경쟁)만 ErrSessionTargetBusy로 돌려준다. 키 해석·backend 오류는 409 점유로 보이면
// 장애가 가려지므로 masked 경고를 남기고 원인을 감싸 5xx로 드러나게 한다.
func (r sessionTargetRuntime) AcquireTargetLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope) (func(), error) {
	key, err := resolveUserLockKey(meta, scope)
	if err != nil {
		logUserLockFailure(r.userLock.logger, meta, scope, "", "admin_session_target_lock_key_unavailable", err)

		return nil, fmt.Errorf("resolve %s lock key: %w", scope, err)
	}

	handle, ok, err := r.userLock.locker.Acquire(ctx, key, 0)
	if err != nil {
		logUserLockFailure(r.userLock.logger, meta, scope, key, "admin_session_target_lock_acquire_failed", err)

		return nil, fmt.Errorf("acquire %s lock: %w", scope, err)
	}

	if !ok {
		return nil, fmt.Errorf("%s lock: %w", scope, sessioncmd.ErrSessionTargetBusy)
	}

	return r.userLock.newReleaseFunc(ctx, meta, scope, key, handle), nil
}
