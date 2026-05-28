package bot

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
)

type serviceSimRuntime struct{ *Service }

func (r serviceSimRuntime) SendSimReply(ctx context.Context, meta *messageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

func (r serviceSimRuntime) SendSimAnswer(ctx context.Context, meta *messageContext, answer string) bool {
	return r.sendAnswer(ctx, meta, answer)
}

func (r serviceSimRuntime) RejectIfBanned(meta *messageContext) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceSimRuntime) HandleAnswerBlocked(ctx context.Context, meta *messageContext, err error) {
	r.handleAnswerBlocked(ctx, meta, err)
}

func (r serviceSimRuntime) HandleGenerationError(ctx context.Context, meta *messageContext, promptText string, generationTimeout time.Duration, err error) {
	r.handleGenerationError(ctx, meta, promptText, generationTimeout, err)
}

func (r serviceSimRuntime) HandleGuardFailure(ctx context.Context, meta *messageContext, err error) {
	r.handleGuardFailure(ctx, meta, err)
}

func (r serviceSimRuntime) AcquireUserLock(ctx context.Context, meta *messageContext, scope sim.UserLockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
}

func (r serviceSimRuntime) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return r.newGenerationContext(ctx, timeout)
}

func (r serviceSimRuntime) NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newSessionAppendContext(ctx)
}

func (r serviceSimRuntime) ShouldUseStructuredOutputs(commandKind parse.CommandKind) bool {
	return r.shouldUseStructuredOutputs(commandKind)
}

func (r serviceSimRuntime) StructuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat {
	return r.structuredResponseFormat(commandKind)
}

func (r serviceSimRuntime) LogStructuredOutputFallback(meta *messageContext, commandKind parse.CommandKind, reason string, err error) {
	logStructuredOutputFallback(r.logger, r.logAnswerPipelineStage, meta, commandKind, reason, err)
}

func (r serviceSimRuntime) RenderAnswerOutput(answer string) string {
	return r.renderAnswerOutput(answer)
}

func (r serviceSimRuntime) EnqueueCommandJob(ctx context.Context, meta *messageContext, release func(), run func(context.Context, *messageContext)) bool {
	return enqueueCommandJob(ctx, r.Service, meta, release, run)
}

func (r serviceSimRuntime) CommandLockTimeout(jobTimeout time.Duration) time.Duration {
	return commandLockTimeout(r.Service, jobTimeout)
}

func (r serviceSimRuntime) PromptCacheKey(meta *messageContext) string {
	return promptCacheKey(meta)
}

func (r serviceSimRuntime) ValidateGeneratedAnswer(answer string) error {
	if err := validateGeneratedAnswer(answer); err != nil {
		return fmt.Errorf("validate sim answer: %w", err)
	}

	return nil
}

func (s *Service) simDepsVal() sim.Deps {
	s = ensureServiceNilGuards(s)

	return sim.Deps{
		Runtime: serviceSimRuntime{s},

		Generator:                s.generator,
		Guard:                    s.guard,
		Logger:                   s.logger,
		Messages:                 s.messages,
		Metrics:                  s.metrics,
		Prompts:                  s.prompts,
		SimSessions:              s.simSessions,
		SimStates:                s.simStates,
		SimSerializer:            s.simSerializer,
		SimCheckpoints:           s.simCheckpoints,
		SimHistory:               s.simHistory,
		StructuredOutputRenderer: s.structuredOutputRenderer,
		GenerationTimeout:        s.generationTimeout,
	}
}

var _ sim.Runtime = serviceSimRuntime{}
