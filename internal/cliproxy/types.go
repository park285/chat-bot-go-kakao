package cliproxy

import (
	"errors"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const responseToolTypeWebSearch = "web_search"

type FirstTokenFunc func()

const fixedCompletionTemperature = 1.0

const (
	messageRoleSystem    = "system"
	messageRoleDeveloper = "developer"
	messageRoleUser      = "user"
	messageRoleAssistant = "assistant"

	MessageRoleSystem    = messageRoleSystem
	MessageRoleDeveloper = messageRoleDeveloper
	MessageRoleUser      = messageRoleUser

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

type Message struct {
	Role    string `json:"role"`
	Content string `json:"content"`

	CacheBreakpoint bool `json:"-"`
}

type ResponseFormat struct {
	Name   string
	Schema map[string]any
	Strict bool
}

type CompletionRequest struct {
	Messages    []Message
	InputImages []ImageGenerationInputImage
	// InputVideoURLs are explicit current-turn media, not links recovered from history.
	InputVideoURLs        []string
	CacheKey              string
	AllowWebSearch        bool
	RequireWebSearch      bool
	MaxToolCalls          int
	DisableRetries        bool
	DisableCircuitBreaker bool
	ReasoningEffort       string
	Model                 string
	Temperature           *float64
	ResponseFormat        *ResponseFormat
}

type TokenUsage struct {
	InputTokens     int
	OutputTokens    int
	TotalTokens     int
	CachedInput     int
	CacheWrite      int
	ReasoningOutput int
}

type CompletionResult struct {
	Text                  string
	Usage                 TokenUsage
	UsageReported         bool
	Billing               analytics.Billing
	AdditionalCostUnknown bool
	Model                 string
	WebSearchCalls        int
	Citations             CitationMetadata
	// InputVideoURLs contain only successfully processed native video inputs.
	InputVideoURLs []string
	// WebSearchGroundingFailed means retrieval failed or produced no usable evidence,
	// not that a completed search verified an absence of results.
	WebSearchGroundingFailed bool
}

type Citation struct {
	Title string
	URL   string
}

type CitationMetadata []Citation

type ImageGenerationRequest struct {
	Prompt        string
	Instructions  string
	Model         string
	Size          string
	Quality       string
	Moderation    string
	Action        string
	OutputFormat  string
	InputImages   []ImageGenerationInputImage
	InputFidelity string
}

type ImageGenerationInputImage struct {
	Data     []byte
	MIMEType string
	URL      string
	FileID   string
	Detail   string
}

type ImageGenerationResult struct {
	Usage         TokenUsage
	UsageReported bool
	Billing       analytics.Billing
	Text          string
	ImageData     []byte
	MIMEType      string
	Model         string
}

type ImageCompletionRequest struct {
	Messages  []Message
	ImageData []byte
	MIMEType  string
}

var ErrNoGeneratedImage = errors.New("cliproxy image generation returned no image")

var ErrImageGenerationRefused = errors.New("cliproxy image generation refused")

var ErrIncompleteImageStream = errors.New("cliproxy image generation stream did not complete")

var ErrStreamIncomplete = errors.New("cliproxy response stream did not complete")

var ErrStreamFailed = errors.New("cliproxy response stream reported failure")

var ErrMalformedProviderEnvelope = errors.New("cliproxy provider response envelope is malformed")

var ErrResponseOutputTooLarge = errors.New("cliproxy response output exceeds configured limit")

var ErrMalformedModelOutput = errors.New("cliproxy model output is malformed")

var ErrInputTokenCountUnsupported = errors.New("cliproxy input token count unavailable")

var ErrVideoInputUnsupported = errors.New("provider does not support native video input")

// ErrStructuredOutputsUnsupported는 strict·prompt-schema 구조화 출력을 모두 지원하지 않는 provider에 응답 형식을
// 요청했을 때 전송 전에 반환한다. 응답 형식을 낮춰 보내는 경로는 없다.
var ErrStructuredOutputsUnsupported = errors.New("cliproxy provider does not support structured outputs")

type provider string

const (
	providerOpenAIResponses         provider = "openai_responses"
	providerGoogleChatCompletions   provider = "google_chat_completions"
	providerMoonshotChatCompletions provider = "moonshot_chat_completions"
	providerDeepSeekChatCompletions provider = "deepseek_chat_completions"
)
