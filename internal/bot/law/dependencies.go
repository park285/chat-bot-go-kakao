package law

import (
	"context"
	"log/slog"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type AnswerOutput struct {
	ReplyText   string
	StorageText string
}

type AnswerResult struct {
	ReplyText   string
	StorageText string
	RawAnswer   string
	Usage       cliproxy.TokenUsage
	Model       string
}

type ReplyPolicy struct {
	FailureLog     string
	ObserveSuccess func(Metrics)
	ObserveFailure func(Metrics)
}

type Metrics interface {
	ObserveBotAskAccepted()
	ObserveBotUsageReply()
	ObserveBotAnswerReply()
	ObserveBotReplyFailure()
	ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens, cacheWriteTokens int)
}

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
}

type Generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type PromptGuard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

//nolint:interfacebloat // 법령 명령 파이프라인의 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	RejectIfBanned(meta *types.MessageContext) bool
	SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy ReplyPolicy) bool
	NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string)
	ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool
	AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool)
	CommandLockTimeout(jobTimeout time.Duration) time.Duration
	EnqueueCommandJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool
	NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc)
	NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	PrepareAnswerOutput(meta *types.MessageContext, query, model, rawAnswer string) AnswerOutput
	ValidateAnswerOutputs(output AnswerOutput) error
	HandleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error)
	HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error)
	FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answer string, usage cliproxy.TokenUsage, model string)
	ShouldUseStructuredOutputs() bool
	StructuredResponseFormat() *cliproxy.ResponseFormat
	PromptCacheKey(meta *types.MessageContext) string
	WithTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	IsNilLawProvider() bool
}

type Deps struct {
	Runtime Runtime

	LawProvider                *lawbot.Provider
	LawSystemPrompt            string
	LawDeveloperPrompt         string
	LawStructuredSystemPrompt  string
	LawKeywordSystemPrompt     string
	LawKeywordExtractionPrompt string
	LawFollowUpDeveloperPrompt string
	LawNoResultsMsg            string
	GenerationTimeout          time.Duration
	KeywordExtractionTimeout   time.Duration
	Generator                  Generator
	Guard                      PromptGuard
	Messages                   *messageprovider.Provider
	Logger                     *slog.Logger
	Metrics                    Metrics
	Sessions                   SessionStore
	ChatModel                  string
}

type Controller struct {
	Deps Deps
}

const defaultLawContextLookupTimeout = 30 * time.Second

func (c Controller) lawContextLookupTimeout() time.Duration {
	if c.Deps.KeywordExtractionTimeout > 0 {
		return c.Deps.KeywordExtractionTimeout
	}

	if c.Deps.GenerationTimeout > 0 {
		return c.Deps.GenerationTimeout
	}

	return defaultLawContextLookupTimeout
}

var resolveStoredModel = types.ResolveStoredModel
