package sim

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type Controller struct {
	Deps Deps
}

type Deps struct {
	Runtime Runtime

	Generator                Generator
	Guard                    PromptGuard
	Logger                   *slog.Logger
	Messages                 *messageprovider.Provider
	Metrics                  BotMetrics
	Prompts                  *prompt.Store
	SimSessions              SessionStore
	SimStates                SimStateStore
	SimSerializer            SimStateSerializer
	SimCheckpoints           SimCheckpointStore
	SimHistory               SimHistoryStore
	StructuredOutputRenderer StructuredOutputRenderer
	GenerationTimeout        time.Duration
	ChatModel                string
}

//nolint:interfacebloat // 시뮬레이션 답변 파이프라인 런타임 게이트는 단일 워크플로에서 모두 사용된다.
type Runtime interface {
	SendSimReply(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool
	NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string)
	SendSimAnswer(ctx context.Context, meta *types.MessageContext, answer string) bool
	RejectIfBanned(meta *types.MessageContext) bool
	HandleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error)
	HandleGenerationError(ctx context.Context, meta *types.MessageContext, promptText string, generationTimeout time.Duration, err error)
	HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error)
	AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope UserLockScope, ttl time.Duration) (func(), bool)
	NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc)
	NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc)
	ShouldUseStructuredOutputs(commandKind parse.CommandKind) bool
	StructuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat
	LogStructuredOutputFallback(meta *types.MessageContext, commandKind parse.CommandKind, reason string, err error)
	RenderAnswerOutput(answer string) string
	EnqueueCommandJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool
	CommandLockTimeout(jobTimeout time.Duration) time.Duration
	PromptCacheKey(meta *types.MessageContext) string
	ValidateGeneratedAnswer(answer string) error
	ObserveSessionAppendFailure()
}

type UserLockScope string

const (
	UserLockScopeSim UserLockScope = "sim"
)

type Generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type PromptGuard interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

func checkSimGuard(guard PromptGuard, text string, source promptguard.Source, enforcement promptguard.Enforcement) error {
	if guard == nil {
		return promptguard.ErrGuardUnavailable
	}

	_, err := guard.Check(promptguard.CheckRequest{Text: text, Source: source, Enforcement: enforcement})
	if err != nil {
		return fmt.Errorf("check simulation guard: %w", err)
	}

	return nil
}

type BotMetrics interface {
	ObserveBotAskAccepted()
	ObserveBotTemplateFailure()
	ObserveLLMGeneration(d time.Duration, inputTokens, cachedInputTokens, cacheWriteTokens int)
}

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type SimStateStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (simstate.SimState, bool, error)
	Save(ctx context.Context, roomID, threadID, userID string, state simstate.SimState) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type SimStateSerializer interface {
	Export(state simstate.SimState) (string, error)
	Import(raw string) (simstate.SimState, error)
}

type SimCheckpointStore interface {
	LoadCheckpoint(ctx context.Context, roomID, threadID, userID string) (simstate.Checkpoint, bool, error)
	SaveCheckpoint(ctx context.Context, roomID, threadID, userID string, checkpoint simstate.Checkpoint) error
	ResetCheckpoint(ctx context.Context, roomID, threadID, userID string) error
}

type SimHistoryStore interface {
	Append(ctx context.Context, roomID, threadID, userID string, record simstate.TurnRecord) error
	LoadAll(ctx context.Context, roomID, threadID, userID string) ([]simstate.TurnRecord, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type StructuredOutputRenderer interface {
	Render(resp *botresponse.AssistantResponse, ctx botresponse.RenderContext) (string, error)
}

const userLockSlack = 15 * time.Second
