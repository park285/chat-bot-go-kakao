package config

import (
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func (c *Config) validateBotSpecific() []string {
	problems := make([]string, 0, 24)

	problems = append(problems, c.validateBotH3Server()...)
	problems = append(problems, c.validateBotIris()...)
	problems = append(problems, c.validateBotImageGeneration()...)
	problems = append(problems, c.validateBotImageQuota()...)
	problems = append(problems, c.validateBotAIUsage()...)
	problems = append(problems, c.validateBotChatProvider()...)
	problems = append(problems, c.validateBotChatModelFamily()...)
	problems = append(problems, c.validateBotAI()...)
	problems = append(problems, c.validateBotWebSearch()...)
	problems = append(problems, c.validateBotTossInvest()...)
	problems = append(problems, c.validateBotStructuredOutputs()...)
	problems = append(problems, c.validateBotMessagesAndSession()...)
	problems = append(problems, c.validateBotWebhookAndStorage()...)
	problems = append(problems, c.validateBotDiagnostics()...)

	return problems
}

func (c *Config) validateBotTossInvest() []string {
	if !c.TossInvestEnabled {
		return nil
	}

	var problems []string

	problems = appendRequiredString(problems, c.TossInvestClientID, "TOSSINVEST_CLIENT_ID or TOSSINVEST_CLIENT_ID_FILE is required when TOSSINVEST_ENABLED=true")
	problems = appendRequiredString(problems, c.TossInvestClientSecret, "TOSSINVEST_CLIENT_SECRET or TOSSINVEST_CLIENT_SECRET_FILE is required when TOSSINVEST_ENABLED=true")

	return problems
}

func (c *Config) validateBotChatProvider() []string {
	switch c.ChatProvider {
	case ChatProviderOpenAI:
		return nil
	case ChatProviderDeepSeek:
		return appendRequiredString(nil, c.DeepSeekAPIKey, "DEEPSEEK_API_KEY or DEEPSEEK_API_KEY_FILE is required when CHAT_PROVIDER=deepseek")
	case ChatProviderVertex:
		var problems []string

		problems = appendRequiredString(problems, c.VertexProject, "GOOGLE_CLOUD_PROJECT is required when CHAT_PROVIDER=vertex")
		problems = appendRequiredString(problems, c.VertexLocation, "GOOGLE_CLOUD_LOCATION is required when CHAT_PROVIDER=vertex")

		if location := strings.ToLower(strings.TrimSpace(c.VertexLocation)); location != "" && location != "global" {
			problems = append(problems, "GOOGLE_CLOUD_LOCATION must be global when CHAT_PROVIDER=vertex")
		}

		switch strings.ToLower(strings.TrimSpace(c.VertexThinkingLevel)) {
		case "", "low", "medium", "high":
		default:
			problems = append(problems, "VERTEX_THINKING_LEVEL must be low, medium, or high")
		}

		return problems
	case ChatProviderAnthropic:
		var problems []string

		problems = appendRequiredString(problems, c.AnthropicAPIKey, "ANTHROPIC_API_KEY or ANTHROPIC_API_KEY_FILE is required when CHAT_PROVIDER=anthropic")
		problems = appendRequiredString(problems, c.ChatModel, "CHAT_MODEL is required when CHAT_PROVIDER=anthropic")

		switch strings.ToLower(strings.TrimSpace(c.AnthropicEffort)) {
		case "", "low", "medium", "high", "xhigh", "max":
		default:
			problems = append(problems, "ANTHROPIC_EFFORT must be low, medium, high, xhigh, or max")
		}

		return problems
	case ChatProviderGemini:
		var problems []string

		problems = appendRequiredString(problems, c.GeminiAPIKey, "GEMINI_API_KEY or GEMINI_API_KEY_FILE is required when CHAT_PROVIDER=gemini")
		problems = appendRequiredString(problems, c.ChatModel, "CHAT_MODEL is required when CHAT_PROVIDER=gemini")

		switch strings.ToLower(strings.TrimSpace(c.GeminiThinkingLevel)) {
		case "", "low", "medium", "high":
		default:
			problems = append(problems, "GEMINI_THINKING_LEVEL must be low, medium, or high")
		}

		return problems
	default:
		return []string{"CHAT_PROVIDER must be openai, deepseek, vertex, anthropic, or gemini"}
	}
}

// Anthropic 직접 API는 claude-* 모델만, OpenAI·DeepSeek 직접 API는 claude-* 외 모델만 받는다.
// 호환 endpoint로 보내는 WEB_SEARCH_ANTHROPIC_MODEL과 항상 OpenAI로 가는 draw 모델은 대상이 아니다.
func (c *Config) validateBotChatModelFamily() []string {
	var wantClaude bool

	switch c.ChatProvider {
	case ChatProviderOpenAI, ChatProviderDeepSeek:
		wantClaude = false
	case ChatProviderAnthropic:
		wantClaude = true
	case ChatProviderVertex, ChatProviderGemini:
		return nil
	default:
		return nil
	}

	var problems []string

	for _, setting := range []struct{ key, model string }{
		{key: "CHAT_MODEL", model: c.ChatModel},
		{key: "IMAGE_VISION_MODEL", model: c.ImageVisionModel},
	} {
		if setting.model == "" || ai.IsClaudeFamily(setting.model) == wantClaude {
			continue
		}

		if wantClaude {
			problems = append(problems, fmt.Sprintf("%s must be a claude-* model when CHAT_PROVIDER=%s", setting.key, c.ChatProvider))
		} else {
			problems = append(problems, fmt.Sprintf("%s must not be a claude-* model when CHAT_PROVIDER=%s", setting.key, c.ChatProvider))
		}
	}

	return problems
}

func (c *Config) validateBotWebSearch() []string {
	switch c.WebSearchMode {
	case WebSearchModeDisabled:
		return nil
	case WebSearchModeNative:
		if c.ChatProvider.RejectsNativeWebSearch() {
			return []string{"CHAT_PROVIDER=deepseek requires WEB_SEARCH_MODE=disabled or anthropic_messages"}
		}

		return nil
	case WebSearchModeAnthropicMessages:
		return c.validateBotWebSearchAnthropic()
	default:
		return []string{"WEB_SEARCH_MODE must be disabled, native, or anthropic_messages"}
	}
}

func (c *Config) validateBotWebSearchAnthropic() []string {
	var problems []string

	problems = appendRequiredString(problems, c.WebSearchAnthropicBaseURL, "WEB_SEARCH_ANTHROPIC_BASE_URL is required when WEB_SEARCH_MODE=anthropic_messages")
	problems = appendOptionalURL(problems, c.WebSearchAnthropicBaseURL, "WEB_SEARCH_ANTHROPIC_BASE_URL must be a valid http(s) URL")
	problems = appendRequiredString(problems, c.WebSearchAnthropicAPIKey, "WEB_SEARCH_ANTHROPIC_API_KEY or WEB_SEARCH_ANTHROPIC_API_KEY_FILE is required when WEB_SEARCH_MODE=anthropic_messages")
	problems = appendRequiredString(problems, c.WebSearchAnthropicModel, "WEB_SEARCH_ANTHROPIC_MODEL is required when WEB_SEARCH_MODE=anthropic_messages")
	problems = appendMinInt(problems, c.WebSearchAnthropicMaxUses, 1, "WEB_SEARCH_ANTHROPIC_MAX_USES must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.WebSearchGroundingTimeout), "WEB_SEARCH_GROUNDING_TIMEOUT must be > 0 when WEB_SEARCH_MODE=anthropic_messages")

	return problems
}

func (c *Config) webSearchGroundingBudget() time.Duration {
	if c.WebSearchMode.UsesSeparateGrounding() {
		return c.WebSearchGroundingTimeout
	}

	return 0
}

func (c *Config) validateBotH3Server() []string {
	var problems []string

	problems = appendRequiredString(problems, strings.TrimSpace(c.H3Addr), "CHATBOTGO_H3_ADDR is required")
	problems = appendRequiredString(problems, strings.TrimSpace(c.H3CertFile), "CHATBOTGO_H3_CERT_FILE is required")
	problems = appendRequiredString(problems, strings.TrimSpace(c.H3KeyFile), "CHATBOTGO_H3_KEY_FILE is required")

	return problems
}

func (c *Config) validateBotImageGeneration() []string {
	if !c.DrawEnabled {
		return nil
	}

	var problems []string

	problems = appendRequiredString(problems, strings.TrimSpace(c.ImageGenerationModel), "IMAGE_GENERATION_MODEL is required when image generation is enabled")

	problems = appendRequiredString(problems, strings.TrimSpace(c.ImageEditModel), "IMAGE_EDIT_MODEL is required when image generation is enabled")

	problems = appendImageGenerationSize(problems, c.ImageGenerationSize)
	problems = appendImageGenerationQuality(problems, c.ImageGenerationQuality)
	problems = appendImageGenerationModeration(problems, c.ImageGenerationModeration)
	problems = appendPositiveDuration(problems, int64(c.ImageGroundingTimeout), "IMAGE_GENERATION_GROUNDING_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.ImageGroundingHeaderTimeout), "IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT must be > 0")

	if c.ImageGroundingHeaderTimeout > c.ImageGroundingTimeout {
		problems = append(problems, "IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT must be <= IMAGE_GENERATION_GROUNDING_TIMEOUT")
	}

	if c.DrawJobTimeout > 0 && c.ImageGroundingTimeout > c.DrawJobTimeout {
		problems = append(problems, "IMAGE_GENERATION_GROUNDING_TIMEOUT must be <= draw.executor.attempt_timeout")
	}

	return problems
}

func (c *Config) validateBotStructuredOutputs() []string {
	var problems []string

	problems = appendRequiredString(problems, strings.TrimSpace(c.ResponseSchemaDir), "RESPONSE_SCHEMA_DIR is required")
	problems = appendRequiredString(problems, strings.TrimSpace(c.UILabelsPath), "UI_LABELS_PATH is required")
	problems = appendRequiredString(problems, strings.TrimSpace(c.ResponseRendererPath), "RESPONSE_RENDERER_PATH is required")
	problems = appendExistingDirIfSet(problems, c.ResponseSchemaDir, "RESPONSE_SCHEMA_DIR must point to an existing directory")
	problems = appendExistingFileIfSet(problems, c.UILabelsPath, "UI_LABELS_PATH must point to an existing file")
	problems = appendExistingFileIfSet(problems, c.ResponseRendererPath, "RESPONSE_RENDERER_PATH must point to an existing file")

	return problems
}

func (c *Config) validateBotMessagesAndSession() []string {
	var problems []string

	problems = appendRequiredString(problems, c.MessagesPath, "MESSAGES_PATH is required")
	// EXPIRE는 초 단위 절삭이라 1초 미만 TTL은 EXPIRE 0이 되고, Valkey는 그것을 즉시 삭제로
	// 처리한다. 방금 쓴 세션 번들이 같은 트랜잭션 안에서 사라지므로 기동 실패로 막는다.
	problems = appendMinInt(problems, int(c.Session.TTL/time.Second), 1, "SESSION_TTL must be >= 1s")
	problems = appendPositiveDuration(problems, int64(c.Session.AppendTimeout), "SESSION_APPEND_TIMEOUT must be > 0")
	problems = appendMinInt(problems, c.Session.MaxCount, 1, "SESSION_MAX_COUNT must be >= 1")
	problems = appendMinInt(problems, c.Session.MaxPinned, 1, "SESSION_MAX_PINNED must be >= 1")
	problems = appendMinInt(problems, c.Session.MaxListSize, 1, "SESSION_MAX_LIST_SIZE must be >= 1")
	problems = appendPositiveDuration(problems, int64(c.HangangAPITimeout), "HANGANG_API_TIMEOUT must be > 0")

	return problems
}

func (c *Config) validateBotWebhookAndStorage() []string {
	var problems []string

	problems = appendMinInt(problems, c.DrawWorkers, 1, "draw configured_workers must be >= 1")
	problems = appendMinInt(problems, c.DrawQueueSize, 1, "draw queue capacity must be >= 1")

	return problems
}
