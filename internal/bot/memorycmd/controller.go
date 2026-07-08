package memorycmd

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type MessageMeta = bottypes.MessageContext

type Runtime interface {
	SendReplyWithPolicy(ctx context.Context, meta *MessageMeta, message, failureLog string) bool
}

type MemoryPreferences interface {
	IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
	SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
}

type MessageProvider interface {
	Get(key string) string
}

type Deps struct {
	Runtime               Runtime
	Memory                MemoryPreferences
	Messages              MessageProvider
	Logger                *slog.Logger
	LongTermMemoryEnabled bool
}

type Controller struct {
	Deps Deps
}

func (c Controller) HandleMemoryOffCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	c.handleMemoryToggle(ctx, meta, false)
}

func (c Controller) HandleMemoryOnCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	c.handleMemoryToggle(ctx, meta, true)
}

func (c Controller) handleMemoryToggle(ctx context.Context, meta *MessageMeta, enable bool) {
	if !c.Deps.LongTermMemoryEnabled {
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.memory.feature_disabled"), "send_memory_feature_disabled_message_failed")

		return
	}

	current, err := c.Deps.Memory.IsMemoryEnabled(ctx, meta.UserID)
	if err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn("memory_preference_check_failed", slog.Any("error", err), slog.String("user_id", meta.UserID))
		}

		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.memory.toggle_failed"), "send_memory_toggle_failure_message_failed")

		return
	}

	if current == enable {
		var msg string

		if enable {
			msg = c.Deps.Messages.Get("bot.memory.already_enabled")
		} else {
			msg = c.Deps.Messages.Get("bot.memory.already_disabled")
		}

		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, msg, "send_memory_already_toggled_message_failed")

		return
	}

	if setErr := c.Deps.Memory.SetMemoryEnabled(ctx, meta.UserID, enable); setErr != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn("memory_preference_set_failed", slog.Any("error", setErr), slog.String("user_id", meta.UserID))
		}

		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.memory.toggle_failed"), "send_memory_toggle_failure_message_failed")

		return
	}

	var msg string

	if enable {
		msg = c.Deps.Messages.Get("bot.memory.enabled")
	} else {
		msg = c.Deps.Messages.Get("bot.memory.disabled")
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, msg, "send_memory_toggle_message_failed")
}
