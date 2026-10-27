package sessioncmd

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// ErrSessionTargetBusy는 관리 대상의 잠금을 이미 다른 작업이 점유해 세션을 바꾸지 않고 거절했음을 뜻한다.
var ErrSessionTargetBusy = errors.New("session target busy")

func (s Controller) sessionTarget(meta *types.MessageContext) (types.MessageContext, error) {
	if meta == nil || strings.TrimSpace(meta.RoomID) == "" {
		return types.MessageContext{}, errors.New("session target room is required")
	}

	target := *meta

	target.RoomID = strings.TrimSpace(target.RoomID)
	target.UserID = strings.TrimSpace(target.UserID)
	target.ActiveSessionID = ""
	target.SessionOriginThreadID = ""

	if target.UserID == "" {
		return types.MessageContext{}, errors.New("session target user is required")
	}

	if s.Deps.Catalog == nil || s.Deps.MetadataRepo == nil || s.Deps.Runtime == nil {
		return types.MessageContext{}, errors.New("managed session target is unavailable")
	}

	return target, nil
}

// SnapshotTarget은 잠금 없이 owner 포인터를 해석해 활성 세션 ID를 채운 대상을 돌려준다. 조회는 포인터를 바꾸지
// 않으므로 순간 snapshot이면 충분하고, 대상 사용자의 질문 잠금과 경쟁하지 않는다. 활성 세션이 없으면 빈 ID다.
func (s Controller) SnapshotTarget(ctx context.Context, meta *types.MessageContext) (types.MessageContext, error) {
	target, err := s.sessionTarget(meta)
	if err != nil {
		return types.MessageContext{}, err
	}

	if err := s.resolveSession(ctx, &target, false); err != nil {
		return types.MessageContext{}, err
	}

	return target, nil
}

// withSessionTarget는 owner 선택과 세션 변경을 같은 잠금 안에서 수행한다. 새 세션을 만들거나 활성 포인터를 전환하지 않는다.
func (s Controller) withSessionTarget(ctx context.Context, meta *types.MessageContext, operation func(context.Context, *types.MessageContext) error) error {
	target, err := s.sessionTarget(meta)
	if err != nil {
		return err
	}

	releaseOwner, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, &target, types.LockScopeSession, SessionLockTimeout)
	if !ok {
		return fmt.Errorf("session target owner: %w", ErrSessionTargetBusy)
	}

	defer releaseOwner()

	if err := s.resolveSession(ctx, &target, false); err != nil {
		return err
	}

	if target.ActiveSessionID == "" {
		return nil
	}

	// 질문 append가 끝나기 전에 reset하거나 owner 포인터 변경과 섞이지 않는다.
	releaseAsk := s.Deps.Runtime.AcquireAskLockForMutation(ctx, &target)
	if releaseAsk == nil {
		return fmt.Errorf("session target ask: %w", ErrSessionTargetBusy)
	}

	defer releaseAsk()

	return operation(ctx, &target)
}

func (s Controller) ResetTarget(ctx context.Context, meta *types.MessageContext) error {
	return s.withSessionTarget(ctx, meta, func(ctx context.Context, target *types.MessageContext) error {
		// draw/image는 작업 종료 시 세션을 append할 수 있어 reset과 함께 배제한다.
		releaseDraw, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, target, types.LockScopeDraw, SessionLockTimeout)
		if !ok {
			return fmt.Errorf("session target draw: %w", ErrSessionTargetBusy)
		}

		defer releaseDraw()

		releaseImage, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, target, types.LockScopeImage, SessionLockTimeout)
		if !ok {
			return fmt.Errorf("session target image: %w", ErrSessionTargetBusy)
		}

		defer releaseImage()

		return s.resetSession(ctx, target)
	})
}
