package sessioncmd

import (
	"context"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const fixedChatModel = "gpt-5.6-luna"

// handleSessionModelCommand reports the immutable primary model. It deliberately
// does not read or write persisted user chat settings.
func (s Controller) handleSessionModelCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.model_fixed"), "send_session_model_fixed_message_failed")
}

// Compatibility wrappers keep older command-routing callers harmless while the
// parser collapses every historical shape to CommandSessionModel.
func (s Controller) handleSessionModelSetCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionModelCommand(ctx, meta, parsed)
}

func (s Controller) handleSessionModelResetCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.handleSessionModelCommand(ctx, meta, parsed)
}

func canonicalModel(input string, allowedModels []string) (string, bool) {
	trimmed := strings.TrimSpace(input)
	for _, allowed := range allowedModels {
		if strings.EqualFold(strings.TrimSpace(allowed), trimmed) {
			return strings.TrimSpace(allowed), true
		}
	}
	return "", false
}

func allowedSessionModel(model string, allowedModels []string) (string, bool) {
	return canonicalModel(model, allowedModels)
}

func userFacingModelNames(models []string) []string {
	seen := make(map[string]struct{}, len(models))
	out := make([]string, 0, len(models))
	for _, model := range models {
		name := userFacingModelName(model)
		key := strings.ToLower(name)
		if name == "" {
			continue
		}
		if _, ok := seen[key]; ok {
			continue
		}
		seen[key] = struct{}{}
		out = append(out, name)
	}
	return out
}

func userFacingModelName(model string) string {
	return strings.TrimSpace(model)
}

func validateUserFacingModelAliases([]string) error { return nil }

var _ = fixedChatModel
