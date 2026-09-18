package bot

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (r serviceRuntime) SendSimReply(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: failureLog})
}

func (r serviceRuntime) SendSimAnswer(ctx context.Context, meta *types.MessageContext, text string) bool {
	return r.sendAnswer(ctx, meta, text, false)
}

func (r serviceRuntime) NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newSessionAppendContext(ctx)
}

func (r serviceRuntime) LogStructuredOutputFallback(meta *types.MessageContext, commandKind parse.CommandKind, reason string, err error) {
	logStructuredOutputFallback(r.logger, r.logAnswerPipelineStage, meta, commandKind, reason, err)
}

func (r serviceRuntime) RenderAnswerOutput(text string) string {
	return r.renderAnswerOutput(text)
}

func (r serviceRuntime) EnqueueSimJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	return enqueueCommandJob(ctx, r.Service, "sim", meta, release, run)
}

func (r serviceRuntime) SimLockTimeout(_ time.Duration) time.Duration {
	return commandLockTimeout(r.Service, commandJobTimeout(r.Service, "sim"))
}

func (r serviceRuntime) ValidateSimAnswer(text string) error {
	if err := validateGeneratedAnswer(text); err != nil {
		return fmt.Errorf("validate sim answer: %w", err)
	}

	return nil
}

func (r serviceRuntime) ObserveSessionAppendFailure() {
	if r.metrics != nil {
		r.metrics.ObserveBotSessionAppendFailure()
	}
}

func simDepsVal(s *Service) sim.Deps {
	return sim.Deps{
		Runtime: serviceRuntime{s},

		Generator:                s.generator,
		Guard:                    s.guard,
		Logger:                   s.logger,
		Messages:                 s.messages,
		Metrics:                  s.metrics,
		Prompts:                  s.prompts,
		SimSessions:              s.sim.sessions,
		SimStates:                s.sim.states,
		SimSerializer:            s.sim.serializer,
		SimCheckpoints:           s.sim.checkpoints,
		SimHistory:               s.sim.history,
		StructuredOutputRenderer: s.structuredOutput.renderer,
		GenerationTimeout:        s.generationTimeout,
		ChatModel:                s.defaultChatModel,
		Now:                      s.currentTime,
	}
}

var _ sim.Runtime = serviceRuntime{}

type serviceSimDeps struct {
	sessions    simSessionStore
	states      simStateStore
	serializer  simStateSerializer
	checkpoints simCheckpointStore
	history     simHistoryStore
}
