package sessioncmd

import (
	"context"
	"errors"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// WithSessionTarget는 owner 선택과 세션 연산을 같은 잠금 안에서 수행한다.
// 조회와 리셋은 새 세션을 만들거나 활성 포인터를 전환하지 않는다.
func (s Controller) WithSessionTarget(ctx context.Context, meta *types.MessageContext, operation func(context.Context, *types.MessageContext) error) error {
	if meta == nil || strings.TrimSpace(meta.RoomID) == "" {
		return errors.New("session target room is required")
	}

	target := *meta

	target.RoomID = strings.TrimSpace(target.RoomID)
	target.UserID = strings.TrimSpace(target.UserID)
	target.ActiveSessionID = ""
	target.SessionOriginThreadID = ""

	if target.UserID == "" {
		return errors.New("session target user is required")
	}

	if s.Deps.Catalog == nil || s.Deps.MetadataRepo == nil || s.Deps.Runtime == nil {
		return errors.New("managed session target is unavailable")
	}

	releaseOwner, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, &target, types.LockScopeSession, SessionLockTimeout)
	if !ok {
		return errors.New("session target owner is busy")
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
		return errors.New("session target is busy")
	}

	defer releaseAsk()

	return operation(ctx, &target)
}

func (s Controller) ResetTarget(ctx context.Context, meta *types.MessageContext) error {
	return s.WithSessionTarget(ctx, meta, func(ctx context.Context, target *types.MessageContext) error {
		// draw/image는 작업 종료 시 세션을 append할 수 있어 reset과 함께 배제한다.
		releaseDraw, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, target, types.LockScopeDraw, SessionLockTimeout)
		if !ok {
			return errors.New("session draw operation is busy")
		}

		defer releaseDraw()

		releaseImage, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, target, types.LockScopeImage, SessionLockTimeout)
		if !ok {
			return errors.New("session image operation is busy")
		}

		defer releaseImage()

		return s.resetSession(ctx, target)
	})
}
