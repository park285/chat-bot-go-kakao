package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

// handleSessionModelCommand는 !모델 명령을 처리하여 현재 모델과 사용 가능 목록을 표시한다.
func (s sessionController) handleSessionModelCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.memory == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model unavailable message failed"})

		return
	}

	defaultModel := s.messages.Get("bot.session.model_system_default")
	if strings.TrimSpace(s.defaultChatModel) != "" {
		defaultModel = userFacingModelName(s.defaultChatModel)
	}

	model := defaultModel

	settings, err := s.memory.GetChatSettings(ctx, meta.userID)
	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model lookup error message failed"})

		return
	}

	if canonical, ok := s.allowedSessionModel(settings.Model); ok {
		model = userFacingModelName(canonical)
	}

	msg := s.messages.Get("bot.session.model_current",
		messageprovider.P("Model", model),
		messageprovider.P("Default", defaultModel),
	)

	if len(s.sessionAllowedModels) > 0 {
		msg += "\n" + s.messages.Get("bot.session.model_available",
			messageprovider.P("Models", strings.Join(userFacingModelNames(s.sessionAllowedModels), ", ")),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: "send session model current message failed"})
}

// handleSessionModelSetCommand는 !모델 [모델명] 명령을 처리한다.
func (s sessionController) handleSessionModelSetCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.memory == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model unavailable message failed"})

		return
	}

	// allowlist가 비어 있으면 모델 선택 비활성화
	if len(s.sessionAllowedModels) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.model_disabled"), replyPolicy{failureLog: "send session model disabled message failed"})

		return
	}

	modelName := strings.TrimSpace(parsed.Prompt)

	canonical, ok := s.canonicalModel(modelName)
	if !ok {
		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.session.errors.model_not_allowed",
				messageprovider.P("Models", strings.Join(userFacingModelNames(s.sessionAllowedModels), ", ")),
			),
			replyPolicy{failureLog: "send session model not allowed message failed"},
		)

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	if !s.updateUserChatSettings(
		ctx,
		meta,
		UserChatSettingsPatch{Model: &canonical},
		"chat_settings_model_update_failed",
		"send session model update error message failed",
	) {
		return
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.model_set", messageprovider.P("Model", userFacingModelName(canonical))),
		replyPolicy{failureLog: "send session model set message failed"},
	)
}

// handleSessionModelResetCommand는 !모델 리셋 명령을 처리한다.
func (s sessionController) handleSessionModelResetCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	s.handleUserChatSettingsReset(ctx, meta,
		UserChatSettingsPatch{ClearModel: true},
		"chat_settings_model_reset_failed",
		"send session model unavailable message failed",
		"send session model reset error message failed",
		s.messages.Get("bot.session.model_reset"),
		"send session model reset message failed",
	)
}

func (s sessionController) updateUserChatSettings(
	ctx context.Context,
	meta *messageContext,
	patch UserChatSettingsPatch,
	warnMsg string,
	failureLog string,
) bool {
	if s.memory == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: failureLog})

		return false
	}

	settings, err := s.memory.SetChatSettings(ctx, meta.userID, patch)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn(warnMsg, slog.Any("error", err), slog.String("user_id", meta.userID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: failureLog})

		return false
	}

	if patch.Model != nil || patch.ClearModel {
		meta.sessionModel = settings.Model
	}

	if patch.Temperature != nil || patch.ClearTemperature {
		meta.sessionTemperature = nil
	}

	return true
}

func (s sessionController) handleUserChatSettingsReset(
	ctx context.Context,
	meta *messageContext,
	patch UserChatSettingsPatch,
	warnMsg string,
	unavailableFailureLog string,
	updateFailureLog string,
	successMessage string,
	successFailureLog string,
) {
	if s.memory == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: unavailableFailureLog})

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	if !s.updateUserChatSettings(ctx, meta, patch, warnMsg, updateFailureLog) {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, successMessage, replyPolicy{failureLog: successFailureLog})
}

// canonicalModel은 허용 목록에서 대소문자 무시 매치되는 정규 이름을 반환한다.
func (s sessionController) canonicalModel(input string) (string, bool) {
	normalizedInput := normalizeUserFacingModelName(input)

	for _, allowed := range s.sessionAllowedModels {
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

func (s sessionController) allowedSessionModel(model string) (string, bool) {
	trimmed := strings.TrimSpace(model)
	if trimmed == "" || len(s.sessionAllowedModels) == 0 {
		return "", false
	}

	return s.canonicalModel(trimmed)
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
	normalizedKimiK26   = "kimi-k2-6"
	normalizedKimi26    = "kimi-2-6"
)

func userFacingModelName(model string) string {
	trimmed := strings.TrimSpace(model)
	switch normalizeAliasToken(trimmed) {
	case "gemini-3-1-pro-preview":
		return shortModelGeminiPro
	case normalizedKimiK26, normalizedKimi26:
		return shortModelKimi26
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
