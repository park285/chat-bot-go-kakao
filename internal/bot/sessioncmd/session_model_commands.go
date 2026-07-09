package sessioncmd

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

// handleSessionModelCommand는 !모델 명령을 처리하여 현재 모델과 사용 가능 목록을 표시한다.
func (s Controller) handleSessionModelCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.Deps.Memory == nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), "send_session_model_unavailable_message_failed")

		return
	}

	defaultModel := s.Deps.Messages.Get("bot.session.model_system_default")
	if strings.TrimSpace(s.Deps.DefaultChatModel) != "" {
		defaultModel = userFacingModelName(s.Deps.DefaultChatModel)
	}

	model := defaultModel

	settings, err := s.Deps.Memory.GetChatSettings(ctx, meta.UserID)
	if err != nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), "send_session_model_lookup_error_message_failed")

		return
	}

	if canonical, ok := allowedSessionModel(settings.Model, s.Deps.SessionAllowedModels); ok {
		model = userFacingModelName(canonical)
	}

	msg := s.Deps.Messages.Get("bot.session.model_current",
		messageprovider.P("Model", model),
		messageprovider.P("Default", defaultModel),
	)

	if len(s.Deps.SessionAllowedModels) > 0 {
		msg += "\n" + s.Deps.Messages.Get("bot.session.model_available",
			messageprovider.P("Models", strings.Join(userFacingModelNames(s.Deps.SessionAllowedModels), ", ")),
		)
	}

	s.Deps.Runtime.SendSessionReply(ctx, meta, msg, "send_session_model_current_message_failed")
}

// handleSessionModelSetCommand는 !모델 [모델명] 명령을 처리한다.
func (s Controller) handleSessionModelSetCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.Deps.Memory == nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), "send_session_model_unavailable_message_failed")

		return
	}

	// allowlist가 비어 있으면 모델 선택 비활성화
	if len(s.Deps.SessionAllowedModels) == 0 {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.model_disabled"), "send_session_model_disabled_message_failed")

		return
	}

	modelName := strings.TrimSpace(parsed.Prompt)

	canonical, ok := canonicalModel(modelName, s.Deps.SessionAllowedModels)
	if !ok {
		s.Deps.Runtime.SendSessionReply(ctx, meta,
			s.Deps.Messages.Get("bot.session.errors.model_not_allowed",
				messageprovider.P("Models", strings.Join(userFacingModelNames(s.Deps.SessionAllowedModels), ", ")),
			),
			"send_session_model_not_allowed_message_failed",
		)

		return
	}

	releaseSession, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, meta, UserLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	if !s.updateUserChatSettings(
		ctx,
		meta,
		UserChatSettingsPatch{Model: &canonical},
		"chat_settings_model_update_failed",
		"send_session_model_update_error_message_failed",
	) {
		return
	}

	s.Deps.Runtime.SendSessionReply(ctx, meta,
		s.Deps.Messages.Get("bot.session.model_set", messageprovider.P("Model", userFacingModelName(canonical))),
		"send_session_model_set_message_failed",
	)
}

// handleSessionModelResetCommand는 !모델 리셋 명령을 처리한다.
func (s Controller) handleSessionModelResetCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	s.handleUserChatSettingsReset(ctx, meta,
		UserChatSettingsPatch{ClearModel: true},
		"chat_settings_model_reset_failed",
		"send_session_model_unavailable_message_failed",
		"send_session_model_reset_error_message_failed",
		s.Deps.Messages.Get("bot.session.model_reset"),
		"send_session_model_reset_message_failed",
	)
}

func (s Controller) updateUserChatSettings(
	ctx context.Context,
	meta *messageContext,
	patch UserChatSettingsPatch,
	warnMsg string,
	failureLog string,
) bool {
	if s.Deps.Memory == nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), failureLog)

		return false
	}

	settings, err := s.Deps.Memory.SetChatSettings(ctx, meta.UserID, patch)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn(warnMsg, slog.Any("error", err), slog.String("user_id", meta.UserID))
		}

		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), failureLog)

		return false
	}

	if patch.Model != nil || patch.ClearModel {
		meta.SessionModel = settings.Model
	}

	if patch.Temperature != nil || patch.ClearTemperature {
		meta.SessionTemperature = nil
	}

	return true
}

func (s Controller) handleUserChatSettingsReset(
	ctx context.Context,
	meta *messageContext,
	patch UserChatSettingsPatch,
	warnMsg string,
	unavailableFailureLog string,
	updateFailureLog string,
	successMessage string,
	successFailureLog string,
) {
	if s.Deps.Memory == nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), unavailableFailureLog)

		return
	}

	releaseSession, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, meta, UserLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	if !s.updateUserChatSettings(ctx, meta, patch, warnMsg, updateFailureLog) {
		return
	}

	s.Deps.Runtime.SendSessionReply(ctx, meta, successMessage, successFailureLog)
}

// canonicalModel은 허용 목록에서 대소문자 무시 매치되는 정규 이름을 반환한다.
func canonicalModel(input string, allowedModels []string) (string, bool) {
	normalizedInput := normalizeUserFacingModelName(input)

	for _, allowed := range allowedModels {
		if strings.EqualFold(allowed, input) {
			return allowed, true
		}

		for _, alias := range modelAliasCandidates(allowed) {
			if normalizeUserFacingModelName(alias) == normalizedInput {
				return allowed, true
			}
		}

		if strings.EqualFold(normalizeUserFacingModelName(allowed), normalizedInput) {
			return allowed, true
		}
	}

	return "", false
}

func allowedSessionModel(model string, allowedModels []string) (string, bool) {
	trimmed := strings.TrimSpace(model)
	if trimmed == "" || len(allowedModels) == 0 {
		return "", false
	}

	return canonicalModel(trimmed, allowedModels)
}

func userFacingModelNames(models []string) []string {
	seen := map[string]struct{}{}
	out := make([]string, 0, len(models))

	for _, model := range models {
		display := userFacingModelName(model)

		key := strings.ToLower(strings.TrimSpace(display))
		if key == "" {
			continue
		}

		if _, ok := seen[key]; ok {
			continue
		}

		seen[key] = struct{}{}

		out = append(out, display)
	}

	return out
}

const (
	shortModelGeminiPro = "재미니 3.1 프로"
	shortModelKimi26    = "Kimi 2.6"
	shortModelGrok45    = "그록 4.5"
	normalizedKimiK26   = "kimi-k2-6"
	normalizedKimi26    = "kimi-2-6"
	normalizedGrok45    = "grok-4-5"
)

func userFacingModelName(model string) string {
	trimmed := strings.TrimSpace(model)
	switch normalizeAliasToken(trimmed) {
	case "gemini-3-1-pro-preview":
		return shortModelGeminiPro
	case normalizedKimiK26, normalizedKimi26:
		return shortModelKimi26
	case normalizedGrok45:
		return shortModelGrok45
	}

	return trimmed
}

func normalizeUserFacingModelName(model string) string {
	normalized := normalizeAliasToken(userFacingModelName(model))
	switch normalized {
	case "gpt-5-5", "gpt5-5", "gpt55", "5-5", "55":
		return "gpt-5-5"
	case "gpt-5-4", "gpt5-4", "gpt54", "5-4", "54":
		return "gpt-5-4"
	case "gpt-5-4-mini", "gpt5-4-mini", "gpt54mini", "5-4-mini", "54mini":
		return "gpt-5-4-mini"
	case "gpt-5-6-sol", "gpt5-6-sol", "gpt56sol", "5-6-sol", "56sol", "sol",
		"gpt-5-6", "gpt5-6", "gpt56", "5-6", "56":
		return "gpt-5-6-sol"
	case "gpt-5-6-terra", "gpt5-6-terra", "gpt56terra", "5-6-terra", "56terra", "terra":
		return "gpt-5-6-terra"
	case "gpt-5-6-luna", "gpt5-6-luna", "gpt56luna", "5-6-luna", "56luna", "luna":
		return "gpt-5-6-luna"
	case "그록-4-5", "그록4-5", "그록45", "grok4-5", "grok45", "grok", "그록":
		return normalizedGrok45
	case "재미니-3-1-프로", "재미니3-1프로", "gemini-3-1-pro":
		return "gemini-3-1-pro"
	case normalizedKimiK26, normalizedKimi26, "kimi2-6", "kimi26", "k2-6", "k26", "kimi":
		return normalizedKimi26
	default:
		return normalized
	}
}

func normalizeAliasToken(value string) string {
	replacer := strings.NewReplacer(".", "-", "_", "-", " ", "-", ":", "-")
	normalized := strings.ToLower(strings.TrimSpace(replacer.Replace(value)))

	normalized = strings.Trim(normalized, "-")
	for strings.Contains(normalized, "--") {
		normalized = strings.ReplaceAll(normalized, "--", "-")
	}

	return normalized
}

func modelAliasCandidates(model string) []string {
	candidates := []string{strings.TrimSpace(model), userFacingModelName(model)}

	switch normalizeAliasToken(model) {
	case "gpt-5-5":
		candidates = append(candidates, "gpt5.5", "gpt55", "5.5", "55")
	case "gpt-5-4":
		candidates = append(candidates, "gpt5.4", "gpt54", "5.4", "54")
	case "gpt-5-4-mini":
		candidates = append(candidates, "gpt5.4mini", "gpt54mini", "5.4 mini", "54mini")
	case "gpt-5-6-sol":
		candidates = append(candidates, "gpt5.6-sol", "gpt5.6sol", "5.6 sol", "56sol", "sol", "gpt5.6", "gpt56", "5.6", "56")
	case "gpt-5-6-terra":
		candidates = append(candidates, "gpt5.6-terra", "gpt5.6terra", "5.6 terra", "56terra", "terra")
	case "gpt-5-6-luna":
		candidates = append(candidates, "gpt5.6-luna", "gpt5.6luna", "5.6 luna", "56luna", "luna")
	case normalizedGrok45:
		candidates = append(candidates,
			"grok-4.5",
			"grok 4.5",
			"grok4.5",
			"grok45",
			"grok",
			"그록",
			"그록 4.5",
		)
	case "gemini-3-1-pro-preview":
		candidates = append(candidates,
			"재미니 3.1 프로",
			"재미니3.1프로",
			"gemini 3.1 pro",
			"gemini-3.1-pro",
		)
	case normalizedKimiK26, normalizedKimi26:
		candidates = append(candidates,
			"kimi-2.6",
			"kimi 2.6",
			"kimi2.6",
			"kimi26",
			"k2.6",
			"k26",
			"kimi",
			"Kimi 2.6",
		)
	}

	return candidates
}

func validateUserFacingModelAliases(models []string) error {
	seen := map[string]string{}

	for _, model := range models {
		canonical := strings.TrimSpace(model)
		if canonical == "" {
			continue
		}

		display := normalizeUserFacingModelName(canonical)
		if display == "" {
			continue
		}

		if prev, ok := seen[display]; ok && !strings.EqualFold(prev, canonical) {
			return fmt.Errorf("ambiguous user-facing model alias %q: %q vs %q", display, prev, canonical)
		}

		seen[display] = canonical
	}

	return nil
}
