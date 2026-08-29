package app

import (
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

var requiredBotMessageKeys = []string{
	"bot.usage",
	"bot.status.dashboard",
	"bot.thread.enabled",
	"bot.thread.disabled",
	"bot.thread.toggle_failed",
	"bot.persona.status",
	"bot.persona.changed",
	"bot.persona.unknown",
	"bot.persona.change_failed",
	"bot.admin.usage",
	"bot.reset.done",
	"bot.sim.reset.done",
	"bot.sim.terminal.done",
	"bot.sim.save.empty",
	"bot.sim.save.done",
	"bot.sim.save.recommended",
	"bot.sim.errors.state_update_failed",
	"bot.hangang.error",
	"bot.stock.usage",
	"bot.stock.disabled",
	"bot.stock.invalid_query",
	"bot.stock.not_found",
	"bot.stock.ambiguous",
	"bot.stock.insufficient_data",
	"bot.stock.ip_forbidden",
	"bot.stock.rate_limited",
	"bot.stock.unavailable",
	"bot.chat_summary.progress",
	"bot.chat_summary.empty",
	"bot.errors.generation_failed",
	"bot.errors.queue_full",
	"bot.errors.safety_blocked",
	"bot.errors.template_failed",
	"bot.errors.session_reset_failed",
	"bot.errors.answer_blocked",
	"bot.errors.already_processing",
	"bot.image.usage",
	"bot.image.waiting",
	"bot.image.download_failed",
	"bot.image.vision_unavailable",
	"bot.draw.usage",
	"bot.draw.accepted",
	"bot.draw.edit_accepted",
	"bot.draw.queue_full",
	"bot.draw.unavailable",
	"bot.draw.failed",
	"bot.draw.no_image",
	"bot.draw.image_send_failed",
	"bot.draw.quota_unavailable",
	"bot.draw.quota_exceeded",
	"bot.draw.quota_remaining",
	"bot.admin.errors.disabled",
	"bot.admin.errors.room_only",
	"bot.admin.errors.forbidden",
	"bot.admin.errors.invalid",
	"bot.admin.errors.rate_limited",
	"bot.admin.errors.unavailable",
	"bot.notify.progress",
	"bot.notify.progress_extended",
	"bot.convert.usage",
	// 세션 관리
	"bot.session.list_empty",
	"bot.session.list_header",
	"bot.session.list_footer",
	"bot.session.load_done",
	"bot.session.new_done",
	"bot.session.delete_done",
	"bot.session.pin_done",
	"bot.session.unpin_done",
	"bot.session.compressing",
	"bot.session.errors.unavailable",
	"bot.session.errors.not_found",
	"bot.session.errors.invalid_number",
	"bot.session.errors.already_current",
	"bot.session.errors.list_failed",
	"bot.session.errors.load_failed",
	"bot.session.errors.pinned_limit",
	"bot.session.errors.delete_retry_required",
	"bot.session.errors.deleted_active",
}

var requiredDynamicBotPromptKeys = []string{
	"bot.time_context",
	"chat_summary.user",
	"sim.time_context",
	"sim.state.header",
	"sim.state.item",
	"sim.save.user",
	"sim.state_update.user",
}

func loadBotStores(cfg *config.Config) (*messageprovider.Provider, *prompt.Store, *prompt.UserTemplateStore, error) {
	msgProvider, err := messageprovider.NewFromPath(cfg.MessagesPath)
	if err != nil {
		return nil, nil, nil, fmt.Errorf("load messages: %w", err)
	}

	if requireErr := msgProvider.Require(requiredBotMessageKeys...); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require bot messages: %w", requireErr)
	}

	promptStore, err := prompt.NewStoreFromPath(cfg.PromptsPath)
	if err != nil {
		return nil, nil, nil, fmt.Errorf("load prompts: %w", err)
	}

	if requireErr := promptStore.RequireStatic(
		"bot.system", "bot.developer", "bot.structured.developer", "bot.final_output_rules",
		"chat_summary.system", "chat_summary.developer",
		"sim.system", "sim.developer", "sim.final_output_rules",
		"sim.save.system", "sim.save.developer",
		"sim.state_update.system", "sim.state_update.developer",
	); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require static bot prompts: %w", requireErr)
	}

	if structuredErr := requireStructuredBotPrompts(cfg, promptStore); structuredErr != nil {
		return nil, nil, nil, fmt.Errorf("require structured bot prompts: %w", structuredErr)
	}

	if requireErr := promptStore.Require(requiredDynamicBotPromptKeys...); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require dynamic bot prompts: %w", requireErr)
	}

	if requireErr := requireAnswerGuidancePrompts(promptStore); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require answer guidance prompts: %w", requireErr)
	}

	if requireErr := requireImageGenerationPrompts(promptStore); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require image generation prompts: %w", requireErr)
	}

	userTemplates, err := loadValidatedUserTemplates(cfg)
	if err != nil {
		return nil, nil, nil, fmt.Errorf("load validated user templates: %w", err)
	}

	return msgProvider, promptStore, userTemplates, nil
}

func loadPersonaRegistry(cfg *config.Config, promptStore *prompt.Store) (*persona.Registry, error) {
	personaStore, err := prompt.NewStoreFromPath(cfg.PersonasPath)
	if err != nil {
		return nil, fmt.Errorf("load personas: %w", err)
	}

	developer, err := promptStore.Static("bot.developer")
	if err != nil {
		return nil, fmt.Errorf("read bot developer prompt: %w", err)
	}

	structuredDeveloper, err := promptStore.Static("bot.structured.developer")
	if err != nil {
		return nil, fmt.Errorf("read bot structured developer prompt: %w", err)
	}

	registry, err := persona.NewRegistry(personaStore, developer, structuredDeveloper)
	if err != nil {
		return nil, fmt.Errorf("build persona registry: %w", err)
	}

	return registry, nil
}

func loadSkillRegistry(cfg *config.Config) (*skill.Registry, error) {
	if cfg == nil || strings.TrimSpace(cfg.SkillsDir) == "" {
		registry, err := skill.NewRegistry(nil)
		if err != nil {
			return nil, fmt.Errorf("build empty skill registry: %w", err)
		}

		return registry, nil
	}

	registry, err := skill.LoadDir(cfg.SkillsDir)
	if err != nil {
		return nil, fmt.Errorf("load skill directory: %w", err)
	}

	return registry, nil
}

func requireImageGenerationPrompts(promptStore *prompt.Store) error {
	if err := promptStore.RequireStatic("image_generation.system"); err != nil {
		return fmt.Errorf("require image generation system prompt: %w", err)
	}

	if err := promptStore.RequireVariables("image_generation.edit_refresh_user", "previous", "latest"); err != nil {
		return fmt.Errorf("require image refresh prompt: %w", err)
	}

	return nil
}

func requireAnswerGuidancePrompts(promptStore *prompt.Store) error {
	if err := promptStore.Require(
		"bot.developer_guidance.context",
		"bot.developer_guidance.constraints",
		"bot.developer_guidance.desired_output",
		"bot.structured.developer_guidance.context",
		"bot.structured.developer_guidance.constraints",
		"bot.structured.developer_guidance.desired_output",
	); err != nil {
		return fmt.Errorf("require answer guidance prompts: %w", err)
	}

	return nil
}

func loadValidatedUserTemplates(cfg *config.Config) (*prompt.UserTemplateStore, error) {
	userTemplates, err := prompt.NewUserTemplateStore(cfg.UserTemplatesDir)
	if err != nil {
		return nil, fmt.Errorf("load user templates: %w", err)
	}

	if _, err := userTemplates.Load("standard"); err != nil {
		return nil, fmt.Errorf("load standard user template: %w", err)
	}

	if _, err := userTemplates.Load("long_context"); err != nil {
		return nil, fmt.Errorf("load long-context user template: %w", err)
	}

	if err := userTemplates.RequireVariables("standard", "task"); err != nil {
		return nil, fmt.Errorf("validate standard user template: %w", err)
	}

	if err := userTemplates.RequireVariables("long_context", "documents", "task"); err != nil {
		return nil, fmt.Errorf("validate long-context user template: %w", err)
	}

	return userTemplates, nil
}

func requireStructuredBotPrompts(cfg *config.Config, promptStore *prompt.Store) error {
	if cfg == nil || !cfg.PromptsStructuredOutputs {
		return nil
	}

	if requireErr := promptStore.RequireStatic("bot.structured.system", "sim.structured.system"); requireErr != nil {
		return fmt.Errorf("require structured bot prompts: %w", requireErr)
	}

	if requireErr := promptStore.Require("bot.structured.time_context", "sim.structured.time_context"); requireErr != nil {
		return fmt.Errorf("require structured bot prompts: %w", requireErr)
	}

	return nil
}
