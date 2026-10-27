// Package ai는 공급자 구현에 의존하지 않는 생성 요청과 결과 계약을 정의한다.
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

// VideoProcessing은 영상 입력 하나의 공급자 처리 방식이다.
type VideoProcessing string

const (
	// VideoProcessingStatic은 고정 빈도로 추출한 전체 프레임을 한 번에 입력한다.
	VideoProcessingStatic VideoProcessing = "static"
	// VideoProcessingAgentic은 모델이 자막·프레임·오디오 중 필요한 구간만 골라 불러온다.
	VideoProcessingAgentic VideoProcessing = "agentic"
)

// VideoClip은 영상 하나에서 보낼 원본 기준 재생 구간이다. End가 0이면 자르지 않는다.
type VideoClip struct {
	Start time.Duration
	End   time.Duration
}

// IsZero는 구간을 지정하지 않았는지 반환한다.
func (c VideoClip) IsZero() bool { return c.End == 0 }

type CompletionRequest struct {
	Messages    []Message
	InputImages []ImageGenerationInputImage
	// InputVideoURLs는 이력에서 복원한 링크가 아닌 현재 차례에 명시된 미디어다.
	InputVideoURLs []string
	// InputVideoProcessing은 InputVideoURLs와 같은 순서의 영상별 처리 방식이다. 비어 있으면 공급자 기본값(static)을 쓴다.
	InputVideoProcessing []VideoProcessing
	// InputVideoFPS는 static 영상 입력의 프레임 추출 빈도다. 0이면 공급자 기본값(1fps)을 쓴다.
	InputVideoFPS float64
	// InputVideoClip은 영상이 하나인 요청에서 사용자가 지정한 재생 구간이다. 공급자는 static 처리에서만 구간을 받는다.
	InputVideoClip VideoClip
	// InputVideoDurations는 엔진이 사전 집계로 추정한 InputVideoURLs 순서의 영상별 길이(구간이 있으면 구간 길이)다.
	// static 프레임 상한 계산에만 쓰며 공급자 요청에는 넣지 않는다.
	InputVideoDurations []time.Duration
	CacheKey            string
	AllowWebSearch      bool
	RequireWebSearch    bool
	MaxToolCalls        int
	DisableRetries      bool
	ReasoningEffort     string
	Model               string
	ResponseFormat      *ResponseFormat
}

type TokenUsage struct {
	InputTokens     int
	OutputTokens    int
	TotalTokens     int
	CachedInput     int
	CacheWrite      int
	ReasoningOutput int
	// ToolUseInput은 InputTokens 밖에서 서버 측 도구 결과로 모델에 다시 입력된 토큰이다(Gemini의 영상 탐색 구간 등).
	// 입력 단가로 과금되지만 대화 기록에는 남지 않는다.
	ToolUseInput int
}

// Plus는 두 호출의 사용량을 필드별로 더한다. 같은 답변을 위해 생성을 두 번 호출했을 때 과금된 사용량 전체를
// 한 답변에 기록하려고 쓴다.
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
	Text                  string
	Usage                 TokenUsage
	UsageReported         bool
	Billing               analytics.Billing
	AdditionalCostUnknown bool
	Model                 string
	WebSearchCalls        int
	Citations             CitationMetadata
	// InputVideoURLs는 처리에 성공한 네이티브 영상 입력만 담는다.
	InputVideoURLs []string
	// WebSearchGroundingFailed는 검색 실패·사용 가능한 근거 부재를 뜻하며,
	// 검색 완료 후 결과가 없음을 확인한 상태와 다르다.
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

// ErrStructuredOutputsUnsupported는 strict·prompt-schema 구조화 출력을 모두 지원하지 않는 provider에 응답 형식을
// 요청했을 때 전송 전에 반환한다. 응답 형식을 낮춰 보내는 경로는 없다.
var ErrStructuredOutputsUnsupported = errors.New("provider provider does not support structured outputs")
