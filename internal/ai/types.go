package ai

import (
	"errors"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	MessageRoleSystem    = "system"
	MessageRoleDeveloper = "developer"
	MessageRoleUser      = "user"
	MessageRoleAssistant = "assistant"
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

type VideoProcessing string

const (
	VideoProcessingStatic  VideoProcessing = "static"
	VideoProcessingAgentic VideoProcessing = "agentic"
)

type VideoClip struct {
	Start time.Duration
	End   time.Duration
}

func (c VideoClip) IsZero() bool { return c.End == 0 }

const ReasoningEffortLowest = "lowest"

type CompletionRequest struct {
	Messages             []Message
	InputImages          []ImageGenerationInputImage
	InputVideoURLs       []string
	InputVideoProcessing []VideoProcessing
	InputVideoFPS        float64
	InputVideoClip       VideoClip
	InputVideoDurations  []time.Duration
	CacheKey             string
	AllowWebSearch       bool
	RequireWebSearch     bool
	MaxToolCalls         int
	DisableRetries       bool
	ReasoningEffort      string
	Model                string
	ResponseFormat       *ResponseFormat
}

type TokenUsage struct {
	InputTokens     int
	OutputTokens    int
	TotalTokens     int
	CachedInput     int
	CacheWrite      int
	ReasoningOutput int
	ToolUseInput    int
}

func (u TokenUsage) Plus(other TokenUsage) TokenUsage {
	return TokenUsage{
		InputTokens:     u.InputTokens + other.InputTokens,
		OutputTokens:    u.OutputTokens + other.OutputTokens,
		TotalTokens:     u.TotalTokens + other.TotalTokens,
		CachedInput:     u.CachedInput + other.CachedInput,
		CacheWrite:      u.CacheWrite + other.CacheWrite,
		ReasoningOutput: u.ReasoningOutput + other.ReasoningOutput,
		ToolUseInput:    u.ToolUseInput + other.ToolUseInput,
	}
}

type CompletionResult struct {
	Text                     string
	Usage                    TokenUsage
	UsageReported            bool
	Billing                  analytics.Billing
	AdditionalCostUnknown    bool
	Model                    string
	WebSearchCalls           int
	Citations                CitationMetadata
	InputVideoURLs           []string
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

var ErrNoGeneratedImage = errors.New("provider image generation returned no image")

var ErrImageGenerationRefused = errors.New("provider image generation refused")

var ErrIncompleteImageStream = errors.New("provider image generation stream did not complete")

var ErrStreamIncomplete = errors.New("provider response stream did not complete")

var ErrStreamFailed = errors.New("provider response stream reported failure")

var ErrMalformedProviderEnvelope = errors.New("provider provider response envelope is malformed")

var ErrResponseOutputTooLarge = errors.New("provider response output exceeds configured limit")

var ErrMalformedModelOutput = errors.New("provider model output is malformed")

var ErrInputTokenCountUnsupported = errors.New("provider input token count unavailable")

var ErrVideoInputUnsupported = errors.New("provider does not support native video input")

var ErrAgenticVideoUnsupported = errors.New("provider model does not support agentic video processing")
