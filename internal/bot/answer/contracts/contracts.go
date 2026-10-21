package contracts

import (
	"context"
	"log/slog"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type Deps struct {
	Runtime Runtime

	Sessions         SessionStore
	Generator        Generator
	Guard            PromptGuard
	Messages         *messageprovider.Provider
	Prompts          *prompt.Store
	UserTemplates    *prompt.UserTemplateStore
	Metrics          BotMetrics
	LLMMetrics       BotLLMMetrics
	WebSearchMetrics WebSearchCallMetrics
	Logger           *slog.Logger

	MetadataRepo SessionMetadataRepo

	StreamGenerationTimeout time.Duration
	StreamNotifyFirstDelay  time.Duration
	StreamNotifySecondDelay time.Duration
	SessionAppendTimeout    time.Duration
	ImageVisionMinBudget    time.Duration
	ChatModel               string
	NativeWebSearchEnabled  bool

	WebSearchGrounder         websearch.Grounder
	WebSearchGroundingTimeout time.Duration
}

// WebSearchGroundingMetrics는 PromiseCorrectionMetrics처럼 선택적으로 구현되는 계측 확장이다.
type WebSearchGroundingMetrics interface {
	ObserveWebSearchGrounding(status string)
}

type DeliveryOutcome uint8

const (
	DeliveryUnknown DeliveryOutcome = iota
	DeliveryFresh
	DeliveryDuplicate
	DeliveryConflict
)

// StagedReplyKind는 outbox payload가 session exchange를 남기는 답변인지 notice인지 구분한다.
// Zero value는 기존 answer 계약이다.
type StagedReplyKind uint8

const (
	StagedReplyAnswer StagedReplyKind = iota
	StagedReplyNotice
)

// GenerationPreparation은 생성 입력 준비 결과를 나타낸다.
// Ready가 false이면 ReplyText를 durable notice로 stage한 뒤 생성을 종료한다.
type GenerationPreparation struct {
	ReplyText string
	Ready     bool
}

type StagedReply struct {
	CanonicalMessageID string
	ReplyText          string
	StorageText        string
	Artifact           *artifact.Prepared
	UserID             string
	RoomID             string
	ThreadID           string
	ThreadScope        int
	ClientRequestID    string
	ActiveSessionID    string
	SessionThreadID    string
	Kind               StagedReplyKind
	Usage              cliproxy.TokenUsage
	Model              string
	Delivered          bool
	Blocked            bool
	Finalized          bool
	Canceled           bool
	Persisted          bool
}

//nolint:interfacebloat // 답변 파이프라인의 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	HandleGuardFailure(ctx context.Context, meta *bottypes.MessageContext, err error)
	HandleAnswerBlocked(ctx context.Context, meta *bottypes.MessageContext, err error)
	HandleGenerationError(ctx context.Context, meta *bottypes.MessageContext, promptText string, generationTimeout time.Duration, err error)
	SendReplyWithLog(ctx context.Context, meta *bottypes.MessageContext, message, failureLog string) bool
	SendReplyWithPolicy(ctx context.Context, meta *bottypes.MessageContext, message string, policy bottypes.ReplyPolicy) bool
	LoadQuestionReply(ctx context.Context, meta *bottypes.MessageContext) (StagedReply, bool, error)
	StageQuestionReply(ctx context.Context, meta *bottypes.MessageContext, staged StagedReply) (StagedReply, error)
	MarkQuestionReplyDelivered(ctx context.Context, meta *bottypes.MessageContext) bool
	ClearQuestionReply(ctx context.Context, meta *bottypes.MessageContext) bool
	SendAnswerConfirmed(ctx context.Context, meta *bottypes.MessageContext, staged StagedReply, mention bool) (DeliveryOutcome, bool)
	HandleQuestionReplyError(ctx context.Context, meta *bottypes.MessageContext, err error)
	ReportQuestionUsageFailure(ctx context.Context)
	ReportQuestionDeliveryConflict(ctx context.Context, meta *bottypes.MessageContext)
	PrepareMentionedAnswer(ctx context.Context, meta *bottypes.MessageContext, answer string) string
	SendAnswer(ctx context.Context, meta *bottypes.MessageContext, answer string, mention bool) bool
	SendResponseMention(ctx context.Context, meta *bottypes.MessageContext, failureLog string)
	LogAnswerPipelineStage(ctx context.Context, meta *bottypes.MessageContext, commandKind parse.CommandKind, stage string, extra []slog.Attr)
	NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	StructuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat
	PrepareAnswerOutput(ctx context.Context, meta *bottypes.MessageContext, promptText string, commandKind parse.CommandKind, completion cliproxy.CompletionResult) (AnswerOutput, error)
	PromptCacheKey(meta *bottypes.MessageContext) string
	NewStructuredPromptComposer(meta *bottypes.MessageContext, prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard PromptGuard, logger *slog.Logger) PromptComposer
}

// AnswerOutput은 표시·저장 텍스트와 선택적 파일 artifact를 함께 보존하는 공용 결과다.
type AnswerOutput struct {
	ReplyText   string
	StorageText string
	Artifact    *artifact.Prepared
}

type GenerateFunc func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error)

type Generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type InputTokenCounter interface {
	CountInputTokens(ctx context.Context, req *cliproxy.CompletionRequest) (int, error)
}

// AgenticVideoEstimator는 영상별 처리 방식과 static 프레임 상한을 정하는 데 필요한 공급자 정보를 제공한다.
// SupportsAgenticVideo의 빈 model은 공급자 기본 모델이다. EstimateVideoDurations는 req.InputVideoURLs와
// 같은 순서·길이로 static 처리 토큰 수에서 환산한 영상 길이(req.InputVideoClip이 있으면 구간 길이)를 돌려준다.
type AgenticVideoEstimator interface {
	SupportsAgenticVideo(model string) bool
	EstimateVideoDurations(ctx context.Context, req *cliproxy.CompletionRequest) ([]time.Duration, error)
}

type GenerationBudgetCompactor interface {
	CompactBeforeGeneration(ctx context.Context, roomID, threadID, userID, model string, inputTokens int, requireBudget bool) (bool, error)
}

// GenerationInputAdmission은 GenerationBudgetCompactor가 압축 후에도 거절하는 입력 상한을 알려 준다. 0은 상한을 모른다는 뜻이다.
type GenerationInputAdmission interface {
	InputAdmissionLimit(model string) int
}

type PromptGuard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

type BotMetrics interface {
	ObserveBotAskAccepted()
	ObserveBotTemplateFailure()
	ObserveBotGenerationFailure()
	ObserveBotSafetyBlocked()
	ObserveBotSessionAppendFailure()
}

type PromiseCorrectionMetrics interface {
	ObservePromiseCorrection(observation answermetrics.PromiseCorrectionObservation)
}

type FirstProgressMetrics interface {
	ObserveQuestionFirstProgress(observation answermetrics.FirstProgressObservation)
}

type BotLLMMetrics interface {
	ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens, cacheWriteTokens int)
	ObserveInputTokenPreflight(outcome llmmetrics.InputTokenPreflightOutcome, reason llmmetrics.InputTokenPreflightReason)
}

type WebSearchCallMetrics interface {
	ObserveWebSearchCalls(calls int)
}

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
	AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type SessionIdempotencyCleaner interface {
	RemoveAppliedExchange(ctx context.Context, roomID, threadID, userID, idempotencyKey string) error
	RemoveManagedAppliedExchange(ctx context.Context, sessionID, idempotencyKey string) error
}

type SessionMetadataRepo interface {
	IncrementTurnCountOnce(ctx context.Context, sessionID, canonicalMessageID, promptText string) (session.TurnCountApplyResult, error)
}

type PromptComposer interface {
	Compose(sess session.Session, promptText string) ([]cliproxy.Message, error)
	ValidationCause(err error) error
}
