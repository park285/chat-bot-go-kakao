package sessioncmd

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s Controller) ResolveActiveSession(ctx context.Context, meta *types.MessageContext) error {
	if err := s.resolveActiveSession(ctx, meta); err != nil {
		return fmt.Errorf("resolve active session: %w", err)
	}

	return nil
}

func (s Controller) HandleResetCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if !s.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	releaseAsk := s.Deps.Runtime.AcquireAskLockForMutation(ctx, meta)
	if releaseAsk == nil {
		return
	}

	defer releaseAsk()

	s.handleReset(ctx, meta)
}

func (s Controller) HandleSessionListCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSessionListCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionLoadCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSessionLoadCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionNewCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSessionNewCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionDeleteCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSessionDeleteCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionPinCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSessionPinCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionUnpinCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSessionUnpinCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionModelCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSessionModelCommand(ctx, meta, parsed)
}
