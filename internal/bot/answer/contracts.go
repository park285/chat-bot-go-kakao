package answer

import (
	"context"
	"log/slog"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type Deps struct {
	Runtime Runtime

	Sessions  SessionStore
	Generator Generator
	Guard     PromptGuard
	Messages  *messageprovider.Provider
	Prompts   *prompt.Store
	Metrics   Metrics
	Logger    *slog.Logger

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

type DeliveryOutcome uint8

const (
	DeliveryUnknown DeliveryOutcome = iota
	DeliveryFresh
	DeliveryDuplicate
	DeliveryConflict
)

type GenerationPreparation struct {
	ReplyText string
	Ready     bool
}

//nolint:interfacebloat // 답변 파이프라인의 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	bottypes.PolicyReplier
	HandleGuardFailure(ctx context.Context, meta *bottypes.MessageContext, err error)
	HandleAnswerBlocked(ctx context.Context, meta *bottypes.MessageContext, err error)
	HandleGenerationError(ctx context.Context, meta *bottypes.MessageContext, promptText string, generationTimeout time.Duration, err error)
	LoadQuestionReply(ctx context.Context, meta *bottypes.MessageContext) (usage.StagedReply, bool, error)
	StageQuestionReply(ctx context.Context, meta *bottypes.MessageContext, staged usage.StagedReply) (usage.StagedReply, error)
	MarkQuestionReplyDelivered(ctx context.Context, meta *bottypes.MessageContext) bool
	ClearQuestionReply(ctx context.Context, meta *bottypes.MessageContext) bool
	SendAnswerConfirmed(ctx context.Context, meta *bottypes.MessageContext, staged usage.StagedReply, mention bool) (DeliveryOutcome, bool)
	HandleQuestionReplyError(ctx context.Context, meta *bottypes.MessageContext, err error)
	ReportQuestionUsageFailure(ctx context.Context)
	ReportQuestionDeliveryConflict(ctx context.Context, meta *bottypes.MessageContext)
	PrepareMentionedAnswer(ctx context.Context, meta *bottypes.MessageContext, answer string) string
	SendResponseMention(ctx context.Context, meta *bottypes.MessageContext, failureLog string)
	LogAnswerPipelineStage(ctx context.Context, meta *bottypes.MessageContext, commandKind parse.CommandKind, stage string, extra []slog.Attr)
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	StructuredResponseFormat(commandKind parse.CommandKind) *ai.ResponseFormat
	PrepareAnswerOutput(ctx context.Context, meta *bottypes.MessageContext, promptText string, commandKind parse.CommandKind, completion ai.CompletionResult) (AnswerOutput, error)
	NewStructuredPromptComposer(meta *bottypes.MessageContext, prompts *prompt.Store, guard PromptGuard, logger *slog.Logger) PromptComposer
}

type AnswerOutput struct {
	ReplyText   string
	StorageText string
	Artifact    *artifact.Prepared
}

type GenerateFunc func(ctx context.Context, messages []ai.Message) (ai.CompletionResult, error)

type Generator interface {
	Complete(ctx context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error)
}

type InputTokenCounter interface {
	CountInputTokens(ctx context.Context, req *ai.CompletionRequest) (int, error)
}

type AgenticVideoEstimator interface {
	SupportsAgenticVideo(model string) bool
	EstimateVideoDurations(ctx context.Context, req *ai.CompletionRequest) ([]time.Duration, error)
}

type GenerationBudgetCompactor interface {
	CompactBeforeGeneration(ctx context.Context, sessionID, model string, inputTokens int, requireBudget bool) (bool, error)
	InputAdmissionLimit(model string) int
}

type PromptGuard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

type Metrics interface {
	BotMetrics
	BotLLMMetrics
	WebSearchMetrics
	PromiseCorrectionMetrics
	AnswerLatencyMetrics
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

type AnswerLatencyMetrics interface {
	FirstProgressMetrics
	deliverylatency.Observer
}

type BotLLMMetrics interface {
	ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens, cacheWriteTokens int)
	ObserveInputTokenPreflight(outcome llmmetrics.InputTokenPreflightOutcome, reason llmmetrics.InputTokenPreflightReason)
}

type WebSearchMetrics interface {
	ObserveWebSearchCalls(calls int)
	ObserveWebSearchGrounding(status string)
}

type SessionStore interface {
	Load(ctx context.Context, sessionID string) (session.Session, error)
	SessionAppender
	GenerationBudgetCompactor
}

type SessionIdempotencyCleaner interface {
	RemoveAppliedExchange(ctx context.Context, sessionID, idempotencyKey string) error
}

type SessionMetadataRepo interface {
	IncrementTurnCountOnce(ctx context.Context, sessionID, canonicalMessageID, promptText string) (session.TurnCountApplyResult, error)
}

type PromptComposer interface {
	Compose(sess session.Session, promptText string) ([]ai.Message, error)
	ValidationCause(err error) error
}
