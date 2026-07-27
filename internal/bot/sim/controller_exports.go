package sim

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s Controller) HandleSimHelpCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSimHelpCommand(ctx, meta, parsed)
}

func (s Controller) HandleSimStartCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSimStartCommand(ctx, meta, parsed)
}

func (s Controller) HandleSimActionCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSimActionCommand(ctx, meta, parsed)
}

func (s Controller) HandleSimSaveCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSimSaveCommand(ctx, meta, parsed)
}

func (s Controller) HandleSimResumeCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSimResumeCommand(ctx, meta, parsed)
}

func (s Controller) HandleSimResetCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	s.handleSimResetCommand(ctx, meta, parsed)
}
