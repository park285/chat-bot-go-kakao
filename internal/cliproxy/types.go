package cliproxy

import (
	"errors"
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

	payloadFieldType        = "type"
	payloadFieldRole        = "role"
	payloadFieldContent     = "content"
	payloadFieldText        = "text"
	payloadFieldModel       = "model"
	payloadFieldInput       = "input"
	payloadFieldSize        = "size"
	payloadFieldQuality     = "quality"
	payloadFieldOutput      = "output_format"
	payloadFieldStream      = "stream"
	payloadTypeMessage      = "message"
	payloadTypeInputText    = "input_text"
	toolChoiceAuto          = "auto"
	toolChoiceRequired      = "required"
	responseStatusCompleted = "completed"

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
	Messages              []Message
	InputImages           []ImageGenerationInputImage
	CacheKey              string
	AllowWebSearch        bool
	RequireWebSearch      bool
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
	Text           string
	Usage          TokenUsage
	Model          string
	WebSearchCalls int
	Citations      CitationMetadata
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

	// 투기적 재시도 전용: 실패가 예상되는 부가 시도라 provider 건강 신호가 아니며,
	// breaker는 채팅 트래픽과 공유되므로 여기 실패가 집계되면 전체 트래픽이 차단된다.
	ExcludeFailuresFromBreaker bool
}

type ImageGenerationInputImage struct {
	Data     []byte
	MIMEType string
	URL      string
	FileID   string
	Detail   string
}

type ImageGenerationResult struct {
	Text      string
	ImageData []byte
	MIMEType  string
	Model     string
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

type provider string

const (
	providerOpenAIResponses         provider = "openai_responses"
	providerGoogleChatCompletions   provider = "google_chat_completions"
	providerMoonshotChatCompletions provider = "moonshot_chat_completions"
	providerDeepSeekChatCompletions provider = "deepseek_chat_completions"
)
