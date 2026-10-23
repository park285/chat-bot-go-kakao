package openaicompat

const responseToolTypeWebSearch = "web_search"

const fixedCompletionTemperature = 1.0

const (
	messageRoleSystem    = "system"
	messageRoleDeveloper = "developer"
	messageRoleUser      = "user"
	messageRoleAssistant = "assistant"

	payloadFieldType              = "type"
	payloadFieldRole              = "role"
	payloadFieldContent           = "content"
	payloadFieldText              = "text"
	payloadFieldModel             = "model"
	payloadFieldInput             = "input"
	payloadFieldSize              = "size"
	payloadFieldQuality           = "quality"
	payloadFieldOutput            = "output_format"
	payloadFieldStream            = "stream"
	payloadFieldTools             = "tools"
	payloadFieldToolChoice        = "tool_choice"
	payloadFieldParallelToolCalls = "parallel_tool_calls"
	payloadFieldMaxToolCalls      = "max_tool_calls"
	payloadTypeMessage            = "message"
	payloadTypeInputText          = "input_text"
	toolChoiceAuto                = "auto"
	toolChoiceRequired            = "required"
	responseStatusCompleted       = "completed"

	defaultSize         = "1024x1024"
	defaultAction       = "generate"
	defaultOutputFormat = "png"

	imageGenerationQualityHigh   = "high"
	imageGenerationModerationLow = "low"
	reasoningEffortLow           = "low"
)

type provider string

const (
	providerOpenAIResponses         provider = "openai_responses"
	providerDeepSeekChatCompletions provider = "deepseek_chat_completions"
)
