package bot

import (
	"context"
	"time"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	answercontracts "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/law"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
)

func (r serviceRuntime) LawLockTimeout(_ time.Duration) time.Duration {
	return commandLockTimeout(r.Service, commandJobTimeout(r.Service, string(parse.CommandLaw)))
}

func (r serviceRuntime) EnqueueLawJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	return enqueueCommandJob(ctx, r.Service, string(parse.CommandLaw), meta, release, func(jobCtx context.Context, jobMeta *types.MessageContext) {
		run(jobCtx, jobMeta)
	})
}

func (r serviceRuntime) PrepareLawAnswerOutput(meta *types.MessageContext, query, model, rawAnswer string) answercontracts.AnswerOutput {
	output := r.prepareAnswerOutput(meta, query, parse.CommandLaw, model, rawAnswer)

	// 법률 응답은 기존 plain-text 계약을 유지하고 artifact를 전달하지 않는다.
	output.Artifact = nil

	return output
}

func (r serviceRuntime) ValidateAnswerOutputs(output answercontracts.AnswerOutput) error {
	output.Artifact = nil
	return validateAnswerOutputs(output)
}

func (r serviceRuntime) ShouldUseLawStructuredOutputs() bool {
	return r.shouldUseStructuredOutputs(parse.CommandLaw)
}

func (r serviceRuntime) LawResponseFormat() *cliproxy.ResponseFormat {
	return r.structuredResponseFormat(parse.CommandLaw)
}

func (r serviceRuntime) WithTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withChildTimeout(ctx, timeout)
}

func (r serviceRuntime) IsNilLawProvider() bool {
	return reflectutil.IsNil(r.law.provider)
}

func lawDepsVal(s *Service) law.Deps {
	return law.Deps{
		Runtime: serviceRuntime{s},

		LawProvider:                s.law.provider,
		LawSystemPrompt:            s.law.systemPrompt,
		LawDeveloperPrompt:         s.law.developerPrompt,
		LawStructuredSystemPrompt:  s.law.structuredSystemPrompt,
		LawKeywordSystemPrompt:     s.law.keywordSystemPrompt,
		LawKeywordExtractionPrompt: s.law.keywordExtractionPrompt,
		LawFollowUpDeveloperPrompt: s.law.followUpDeveloperPrompt,
		LawNoResultsMsg:            s.law.noResultsMsg,
		GenerationTimeout:          s.generationTimeout,
		KeywordExtractionTimeout:   s.lawKeywordExtractionTimeout,
		Generator:                  s.generator,
		Guard:                      s.guard,
		Messages:                   s.messages,
		Logger:                     s.logger,
		Metrics:                    s.metrics,
		Sessions:                   s.sessions,
		ChatModel:                  s.defaultChatModel,
	}
}

var _ law.Runtime = serviceRuntime{}

func newLawPackageController(s *Service) law.Controller {
	return law.Controller{Deps: lawDepsVal(s)}
}

type serviceLawDeps struct {
	provider                *lawbot.Provider
	systemPrompt            string
	developerPrompt         string
	structuredSystemPrompt  string
	keywordSystemPrompt     string
	keywordExtractionPrompt string
	followUpDeveloperPrompt string
	noResultsMsg            string
}

func newServiceLawDeps(opts *Options) serviceLawDeps {
	return serviceLawDeps{
		provider:                opts.LawProvider,
		systemPrompt:            opts.LawSystemPrompt,
		developerPrompt:         opts.LawDeveloperPrompt,
		structuredSystemPrompt:  opts.LawStructuredSystemPrompt,
		keywordSystemPrompt:     opts.LawKeywordSystemPrompt,
		keywordExtractionPrompt: opts.LawKeywordExtractionPrompt,
		followUpDeveloperPrompt: opts.LawFollowUpDeveloperPrompt,
		noResultsMsg:            opts.LawNoResultsMsg,
	}
}
