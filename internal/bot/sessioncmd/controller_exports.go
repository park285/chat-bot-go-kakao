package sessioncmd

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const SessionLockTimeout = sessionLockTimeout

func UserFacingModelNames(models []string) []string {
	return userFacingModelNames(models)
}

func ValidateUserFacingModelAliases(models []string) error {
	if err := validateUserFacingModelAliases(models); err != nil {
		return fmt.Errorf("validate user facing model aliases: %w", err)
	}

	return nil
}

func (s Controller) ResolveActiveSession(ctx context.Context, meta *messageContext) error {
	if err := s.resolveActiveSession(ctx, meta); err != nil {
		return fmt.Errorf("resolve active session: %w", err)
	}

	return nil
}

func (s Controller) HandleResetCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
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

func (s Controller) HandleResetMemoryCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if !s.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	releaseAsk := s.Deps.Runtime.AcquireAskLockForMutation(ctx, meta)
	if releaseAsk == nil {
		return
	}

	defer releaseAsk()

	s.handleResetMemory(ctx, meta)
}

func (s Controller) HandleSessionListCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionListCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionLoadCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionLoadCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionNewCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionNewCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionDeleteCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionDeleteCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionPinCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionPinCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionUnpinCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionUnpinCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionModelCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionModelCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionModelSetCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionModelSetCommand(ctx, meta, parsed)
}

func (s Controller) HandleSessionModelResetCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionModelResetCommand(ctx, meta, parsed)
}
