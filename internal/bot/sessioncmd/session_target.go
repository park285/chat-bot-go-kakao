package sessioncmd

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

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

	if s.Deps.MetadataRepo == nil || s.Deps.Runtime == nil {
		return types.MessageContext{}, errors.New("managed session target is unavailable")
	}

	return target, nil
}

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

func (s Controller) withSessionTarget(ctx context.Context, meta *types.MessageContext, operation func(context.Context, *types.MessageContext) error) error {
	target, err := s.sessionTarget(meta)
	if err != nil {
		return err
	}

	releaseOwner, err := s.Deps.Runtime.AcquireTargetLock(ctx, &target, types.LockScopeSession)
	if err != nil {
		return fmt.Errorf("session target owner: %w", err)
	}

	defer releaseOwner()

	err = s.resolveSession(ctx, &target, false)
	if err != nil {
		return err
	}

	if target.ActiveSessionID == "" {
		return nil
	}

	releaseAsk, err := s.Deps.Runtime.AcquireTargetLock(ctx, &target, types.LockScopeAsk)
	if err != nil {
		return fmt.Errorf("session target ask: %w", err)
	}

	defer releaseAsk()

	return operation(ctx, &target)
}

func (s Controller) ResetTarget(ctx context.Context, meta *types.MessageContext) error {
	return s.withSessionTarget(ctx, meta, func(ctx context.Context, target *types.MessageContext) error {
		releaseDraw, err := s.Deps.Runtime.AcquireTargetLock(ctx, target, types.LockScopeDraw)
		if err != nil {
			return fmt.Errorf("session target draw: %w", err)
		}

		defer releaseDraw()

		releaseImage, err := s.Deps.Runtime.AcquireTargetLock(ctx, target, types.LockScopeImage)
		if err != nil {
			return fmt.Errorf("session target image: %w", err)
		}

		defer releaseImage()

		return s.resetSession(ctx, target)
	})
}
