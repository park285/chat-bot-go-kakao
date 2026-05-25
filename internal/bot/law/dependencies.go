package law

import (
	"context"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type MessageMeta struct {
	RoomID             string
	ThreadID           string
	ActiveSessionID    string
	ActiveThreadID     string
	SessionModel       string
	SessionTemperature *float64
	ThreadScope        int
	ObservedThreadID   string
	ChatLogID          string
	RoomType           string
	RoomLinkID         string
	UserID             string
	SenderName         string
}

type sessionStoreKeys struct {
	roomID   string
	threadID string
	userID   string
}

func (m *MessageMeta) sessionKeyArgs() sessionStoreKeys {
	if m == nil {
		return sessionStoreKeys{}
	}

	if m.ActiveSessionID != "" {
		return sessionStoreKeys{roomID: m.ActiveSessionID}
	}

	return sessionStoreKeys{
		roomID:   m.RoomID,
		threadID: m.sessionThreadKey(),
		userID:   m.UserID,
	}
}

func (m *MessageMeta) sessionThreadKey() string {
	if m == nil {
		return ""
	}

	return strings.TrimSpace(m.ThreadID)
}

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

type LockScope string

type Metrics interface {
	ObserveBotAskAccepted()
	ObserveBotUsageReply()
	ObserveBotAnswerReply()
	ObserveBotReplyFailure()
}

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
}

type Generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type PromptGuard interface {
	EnsureSafeFrom(input, source string) error
}

//nolint:dupl // Dependencies-Controller 구조체 쌍은 Go 의존성 주입 패턴의 고유한 중복이다.
type Dependencies struct {
	LawProvider                *lawbot.Provider
	LawSystemPrompt            string
	LawStructuredSystemPrompt  string
	LawKeywordExtractionPrompt string
	LawNoResultsMsg            string
	GenerationTimeout          time.Duration
	KeywordExtractionTimeout   time.Duration
	Generator                  Generator
	Guard                      PromptGuard
	Messages                   *messageprovider.Provider
	Logger                     *slog.Logger
	Metrics                    Metrics
	Sessions                   SessionStore

	RejectIfBanned                func(meta *MessageMeta) bool
	SendReplyWithPolicy           func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	ResolveActiveSessionUnderLock func(ctx context.Context, meta *MessageMeta) bool
	AcquireUserLock               func(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool)
	CommandLockTimeout            func(jobTimeout time.Duration) time.Duration
	EnqueueCommandJob             func(ctx context.Context, meta *MessageMeta, release func(), run func(context.Context, *MessageMeta)) bool
	NewDependencyContext          func(ctx context.Context) (context.Context, context.CancelFunc)
	NewGenerationContext          func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	PrepareAnswerOutput           func(meta *MessageMeta, query, model, rawAnswer string) AnswerOutput
	ValidateAnswerOutputs         func(output AnswerOutput) error
	HandleAnswerBlocked           func(ctx context.Context, meta *MessageMeta, err error)
	HandleGuardFailure            func(ctx context.Context, meta *MessageMeta, err error)
	FinalizeAnswer                func(ctx context.Context, meta *MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string)
	ShouldUseStructuredOutputs    func() bool
	StructuredResponseFormat      func() *cliproxy.ResponseFormat
	PromptCacheKey                func(meta *MessageMeta) string
	WithDetachedTimeout           func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	IsNilLawProvider              func() bool
}

//nolint:dupl // Dependencies-Controller 구조체 쌍은 Go 의존성 주입 패턴의 고유한 중복이다.
type Controller struct {
	lawProvider                *lawbot.Provider
	lawSystemPrompt            string
	lawStructuredSystemPrompt  string
	lawKeywordExtractionPrompt string
	lawNoResultsMsg            string
	generationTimeout          time.Duration
	keywordExtractionTimeout   time.Duration
	generator                  Generator
	guard                      PromptGuard
	messages                   *messageprovider.Provider
	logger                     *slog.Logger
	metrics                    Metrics
	sessions                   SessionStore

	rejectIfBanned                func(meta *MessageMeta) bool
	sendReplyWithPolicy           func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
	resolveActiveSessionUnderLock func(ctx context.Context, meta *MessageMeta) bool
	acquireUserLock               func(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool)
	commandLockTimeout            func(jobTimeout time.Duration) time.Duration
	enqueueCommandJob             func(ctx context.Context, meta *MessageMeta, release func(), run func(context.Context, *MessageMeta)) bool
	newDependencyContext          func(ctx context.Context) (context.Context, context.CancelFunc)
	newGenerationContext          func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	prepareAnswerOutput           func(meta *MessageMeta, query, model, rawAnswer string) AnswerOutput
	validateAnswerOutputs         func(output AnswerOutput) error
	handleAnswerBlocked           func(ctx context.Context, meta *MessageMeta, err error)
	handleGuardFailure            func(ctx context.Context, meta *MessageMeta, err error)
	finalizeAnswer                func(ctx context.Context, meta *MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string)
	shouldUseStructuredOutputs    func() bool
	structuredResponseFormat      func() *cliproxy.ResponseFormat
	promptCacheKey                func(meta *MessageMeta) string
	withDetachedTimeout           func(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	isNilLawProvider              func() bool
}

func NewController(deps Dependencies) Controller {
	return Controller{
		lawProvider:                   deps.LawProvider,
		lawSystemPrompt:               deps.LawSystemPrompt,
		lawStructuredSystemPrompt:     deps.LawStructuredSystemPrompt,
		lawKeywordExtractionPrompt:    deps.LawKeywordExtractionPrompt,
		lawNoResultsMsg:               deps.LawNoResultsMsg,
		generationTimeout:             deps.GenerationTimeout,
		keywordExtractionTimeout:      deps.KeywordExtractionTimeout,
		generator:                     deps.Generator,
		guard:                         deps.Guard,
		messages:                      deps.Messages,
		logger:                        deps.Logger,
		metrics:                       deps.Metrics,
		sessions:                      deps.Sessions,
		rejectIfBanned:                deps.RejectIfBanned,
		sendReplyWithPolicy:           deps.SendReplyWithPolicy,
		resolveActiveSessionUnderLock: deps.ResolveActiveSessionUnderLock,
		acquireUserLock:               deps.AcquireUserLock,
		commandLockTimeout:            deps.CommandLockTimeout,
		enqueueCommandJob:             deps.EnqueueCommandJob,
		newDependencyContext:          deps.NewDependencyContext,
		newGenerationContext:          deps.NewGenerationContext,
		prepareAnswerOutput:           deps.PrepareAnswerOutput,
		validateAnswerOutputs:         deps.ValidateAnswerOutputs,
		handleAnswerBlocked:           deps.HandleAnswerBlocked,
		handleGuardFailure:            deps.HandleGuardFailure,
		finalizeAnswer:                deps.FinalizeAnswer,
		shouldUseStructuredOutputs:    deps.ShouldUseStructuredOutputs,
		structuredResponseFormat:      deps.StructuredResponseFormat,
		promptCacheKey:                deps.PromptCacheKey,
		withDetachedTimeout:           deps.WithDetachedTimeout,
		isNilLawProvider:              deps.IsNilLawProvider,
	}
}

func (c Controller) generationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if c.newGenerationContext == nil {
		return context.WithTimeout(ctx, timeout)
	}

	return c.newGenerationContext(ctx, timeout)
}

func (c Controller) dependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	if c.newDependencyContext == nil {
		return context.WithCancel(ctx)
	}

	return c.newDependencyContext(ctx)
}

func (c Controller) detachedTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if c.withDetachedTimeout == nil {
		base := context.WithoutCancel(ctx)

		if timeout <= 0 {
			return base, func() {}
		}

		return context.WithTimeout(base, timeout)
	}

	return c.withDetachedTimeout(ctx, timeout)
}

func resolveStoredModel(values ...string) string {
	for _, value := range values {
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}
	}

	return ""
}
