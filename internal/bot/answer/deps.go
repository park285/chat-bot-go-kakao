package answer

import (
	"context"
	"log/slog"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type Controller struct {
	Deps Deps
}

type Deps struct {
	Runtime Runtime

	Sessions         SessionStore
	Memory           MemoryContextClient
	Generator        Generator
	Guard            PromptGuard
	Messages         *messageprovider.Provider
	Prompts          *prompt.Store
	UserTemplates    *prompt.UserTemplateStore
	Metrics          BotMetrics
	LLMMetrics       BotLLMMetrics
	WebSearchMetrics WebSearchCallMetrics
	Logger           *slog.Logger

	MemoryCapture MemoryCaptureCoordinator
	MetadataRepo  SessionMetadataRepo

	StreamGen               StreamGenerator
	GenerationTimeout       time.Duration
	StreamGenerationTimeout time.Duration
	StreamNotifyFirstDelay  time.Duration
	StreamNotifySecondDelay time.Duration
	SessionAppendTimeout    time.Duration
	ImageVisionMinBudget    time.Duration
	LongTermMemoryEnabled   bool
	ChatModel               string
	NativeWebSearchEnabled  bool
}

type DeliveryOutcome uint8

const (
	DeliveryUnknown DeliveryOutcome = iota
	DeliveryFresh
	DeliveryDuplicate
	DeliveryConflict
)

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
	CaptureThreadID    string
	MemoryEnabled      bool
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
	HandleGuardFailure(ctx context.Context, meta *messageContext, err error)
	HandleAnswerBlocked(ctx context.Context, meta *messageContext, err error)
	HandleGenerationError(ctx context.Context, meta *messageContext, promptText string, generationTimeout time.Duration, err error)
	SendReplyWithPolicy(ctx context.Context, meta *messageContext, message, failureLog string) bool
	RecordQuestionUsage(ctx context.Context, meta *messageContext, usage cliproxy.TokenUsage) bool
	FinalizeQuestionUsage(ctx context.Context, meta *messageContext, usage cliproxy.TokenUsage, outcome DeliveryOutcome) bool
	LoadQuestionReply(ctx context.Context, meta *messageContext) (StagedReply, bool, error)
	StageQuestionReply(ctx context.Context, meta *messageContext, staged StagedReply) (StagedReply, error)
	MarkQuestionReplyDelivered(ctx context.Context, meta *messageContext, usage cliproxy.TokenUsage) bool
	ClearQuestionReply(ctx context.Context, meta *messageContext) bool
	SendAnswerConfirmed(ctx context.Context, meta *messageContext, staged StagedReply) (DeliveryOutcome, bool)
	HandleQuestionReplyError(ctx context.Context, meta *messageContext, err error)
	ReportQuestionUsageFailure(ctx context.Context)
	ReportQuestionDeliveryConflict(ctx context.Context, meta *messageContext)
	SendAnswer(ctx context.Context, meta *messageContext, answer string) bool
	SendResponseMention(ctx context.Context, meta *messageContext, failureLog string)
	LogAnswerPipelineStage(meta *messageContext, commandKind parse.CommandKind, stage string, extra []any)
	NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc)
	NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	ShouldUseStructuredOutputs(commandKind parse.CommandKind) bool
	StructuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat
	PrepareAnswerOutput(meta *messageContext, promptText string, commandKind parse.CommandKind, model, rawAnswer string) (AnswerOutput, error)
	PromptCacheKey(meta *messageContext) string
	NewPromptComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard PromptGuard, logger *slog.Logger) PromptComposer
	NewStructuredPromptComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard PromptGuard, logger *slog.Logger) PromptComposer
}

type AnswerOutput struct {
	ReplyText   string
	StorageText string
	Artifact    *artifact.Prepared
}

type GenerateFunc func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error)

type Generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type StreamGenerator interface {
	CompleteStream(ctx context.Context, req *cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error)
}

type InputTokenCounter interface {
	CountInputTokens(ctx context.Context, req *cliproxy.CompletionRequest) (int, error)
}

type GenerationBudgetCompactor interface {
	CompactBeforeGeneration(ctx context.Context, roomID, threadID, userID, model string, inputTokens int) (bool, error)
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
	ObservePromiseCorrection(observation PromiseCorrectionObservation)
}

type BotLLMMetrics interface {
	ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens int)
}

type WebSearchCallMetrics interface {
	ObserveWebSearchCalls(calls int)
}

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error
	AppendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type IdempotentSessionStore interface {
	AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
	AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error
}

type SessionIdempotencyCleaner interface {
	RemoveAppliedExchange(ctx context.Context, roomID, threadID, userID, idempotencyKey string) error
	RemoveManagedAppliedExchange(ctx context.Context, sessionID, idempotencyKey string) error
}

type MemoryContextClient interface {
	LoadContext(ctx context.Context, roomID, threadID, userID, query string) (memcapture.Context, error)
	ResetMemory(ctx context.Context, roomID, userID string) error
	IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
	SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
}

type SessionMetadataRepo interface {
	IncrementTurnCount(ctx context.Context, sessionID, promptText string) error
}

type IdempotentSessionMetadataRepo interface {
	IncrementTurnCountOnce(ctx context.Context, sessionID, canonicalMessageID, promptText string) (session.TurnCountApplyResult, error)
}

type MemoryCaptureCoordinator interface {
	Enqueue(ctx context.Context, roomID, userID, threadID, promptText, answer, model string)
	Capture(ctx context.Context, captureID, roomID, userID, threadID, promptText, answer, model string) error
}

type PromptComposer interface {
	Compose(sess session.Session, memoryHits []memcapture.Hit, memories []memcapture.Record, promptText string) ([]cliproxy.Message, error)
	ValidationCause(err error) error
}

type messageContext = bottypes.MessageContext
