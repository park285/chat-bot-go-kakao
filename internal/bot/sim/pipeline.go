package sim

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s Controller) runSimulationPipeline(ctx context.Context, meta *types.MessageContext, promptText string, commandKind parse.CommandKind) {
	if err := checkSimGuard(s.Deps.Guard, promptText, promptguard.SourceUserPrompt, promptguard.EnforcementInteractive); err != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, err)

		return
	}

	turnState, ok := s.loadSimulationTurnState(ctx, meta)
	if !ok {
		return
	}

	sess, ok := s.loadSimulationSessionForPipeline(ctx, meta)
	if !ok {
		return
	}

	normalizedPrompt := normalizeSimPrompt(promptText, turnState.hasState)

	generationCtx, cancel := s.Deps.Runtime.NewGenerationContext(ctx, s.Deps.GenerationTimeout)
	defer cancel()

	narrativeResult, ok := s.generateSimulationNarrative(generationCtx, meta, &turnState, sess, normalizedPrompt, commandKind)
	if !ok {
		return
	}

	turnResult := simulationTurnResult{
		narrative:         narrativeResult.rendered,
		stateUpdateFailed: true,
	}

	s.updateSimulationStateForTurn(ctx, generationCtx, meta, &turnState, &turnResult, normalizedPrompt, narrativeResult.raw)
	s.commitSimulationTurn(ctx, meta, normalizedPrompt, &turnState, &turnResult)
}

func (s Controller) loadSimulationSessionForPipeline(ctx context.Context, meta *types.MessageContext) (session.Session, bool) {
	sess, err := s.loadSimulationSession(ctx, meta)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_session_load_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send_sim_session_load_failure_message_failed")

		return session.Session{}, false
	}

	return sess, true
}

func (s Controller) generateSimulationNarrative(ctx context.Context, meta *types.MessageContext, turnState *simulationTurnState, sess session.Session, normalizedPrompt string, commandKind parse.CommandKind) (simulationNarrativeResult, bool) {
	messages, err := s.composeSimulationNarrativeMessages(turnState, sess, normalizedPrompt, commandKind)
	if err != nil {
		s.handleSimComposeError(ctx, meta, err)

		return simulationNarrativeResult{}, false
	}

	protection, err := generationprotect.NewGenerationProtection(messages)
	if err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("create sim narrative generation protection: %w", err))

		return simulationNarrativeResult{}, false
	}

	req := &cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       s.Deps.Runtime.PromptCacheKey(meta) + ":sim:narrative",
		AllowWebSearch: false,
	}

	if format := s.Deps.Runtime.StructuredResponseFormat(commandKind); format != nil {
		req.ResponseFormat = format
	}

	generateStartedAt := time.Now()

	narrative, err := s.Deps.Generator.Complete(ctx, req)
	if err != nil {
		s.Deps.Runtime.HandleGenerationError(ctx, meta, normalizedPrompt, s.Deps.GenerationTimeout, err)

		return simulationNarrativeResult{}, false
	}

	if s.Deps.Metrics != nil {
		s.Deps.Metrics.ObserveLLMGeneration(time.Since(generateStartedAt), narrative.Usage.InputTokens, narrative.Usage.CachedInput, narrative.Usage.CacheWrite)
	}

	if err := protection.Validate(narrative.Text); err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("validate sim narrative output: %w", err))

		return simulationNarrativeResult{}, false
	}

	result := s.processSimulationNarrativeOutput(meta, normalizedPrompt, commandKind, resolveStoredModel(narrative.Model, s.Deps.ChatModel), narrative.Text)
	if err := protection.Validate(result.rendered); err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("validate rendered sim narrative: %w", err))

		return simulationNarrativeResult{}, false
	}

	if err := validateSimulationNarrativeResult(s.Deps.Runtime, result); err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

		return simulationNarrativeResult{}, false
	}

	return result, true
}

func (s Controller) composeSimulationNarrativeMessages(turnState *simulationTurnState, sess session.Session, normalizedPrompt string, commandKind parse.CommandKind) ([]cliproxy.Message, error) {
	composer := newSimPromptComposer(s.Deps.Prompts, s.Deps.Guard, s.Deps.Logger, s.currentTime)
	if s.Deps.Runtime.ShouldUseStructuredOutputs(commandKind) {
		composer = newStructuredSimPromptComposer(s.Deps.Prompts, s.Deps.Guard, s.Deps.Logger, s.currentTime)
	}

	messages, err := composer.Compose(&turnState.state, sess, normalizedPrompt)
	if err != nil {
		return nil, fmt.Errorf("compose sim narrative messages: %w", err)
	}

	return messages, nil
}

func (s Controller) processSimulationNarrativeOutput(meta *types.MessageContext, normalizedPrompt string, commandKind parse.CommandKind, model, narrative string) simulationNarrativeResult {
	rawNarrative := narrative
	renderedNarrative := s.Deps.Runtime.RenderAnswerOutput(narrative)

	if !s.Deps.Runtime.ShouldUseStructuredOutputs(commandKind) || s.Deps.StructuredOutputRenderer == nil {
		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	parsed, parseMeta, parseErr := botresponse.ParseForModel(model, narrative)
	if parseErr != nil {
		s.Deps.Runtime.LogStructuredOutputFallback(meta, commandKind, "parse_failed", parseErr)

		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	if parseMeta.UsedFallback {
		s.Deps.Runtime.LogStructuredOutputFallback(meta, commandKind, "parse_recovered", nil)
	}

	rawNarrative = parsed.AnswerBody
	renderedNarrative = s.Deps.Runtime.RenderAnswerOutput(parsed.AnswerBody)

	rendered, err := s.Deps.StructuredOutputRenderer.Render(&parsed, botresponse.RenderContext{
		Locale:      botresponse.ResolveLocale(normalizedPrompt),
		CurrentTime: s.currentTime(),
	})
	if err != nil {
		s.Deps.Runtime.LogStructuredOutputFallback(meta, commandKind, "render_failed", err)

		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	return simulationNarrativeResult{raw: rawNarrative, rendered: s.Deps.Runtime.RenderAnswerOutput(rendered)}
}

func validateSimulationNarrativeResult(runtime Runtime, result simulationNarrativeResult) error {
	if err := runtime.ValidateGeneratedAnswer(result.rendered); err != nil {
		return fmt.Errorf("validate rendered sim narrative: %w", err)
	}

	raw := strings.TrimSpace(result.raw)
	if raw != "" && raw != result.rendered {
		if err := runtime.ValidateGeneratedAnswer(raw); err != nil {
			return fmt.Errorf("validate raw sim narrative: %w", err)
		}
	}

	return nil
}

func (s Controller) updateSimulationStateForTurn(ctx, generationCtx context.Context, meta *types.MessageContext, turnState *simulationTurnState, turnResult *simulationTurnResult, normalizedPrompt, rawNarrative string) {
	nextState, ok := s.generateSimulationStateUpdate(generationCtx, meta, &turnState.state, normalizedPrompt, rawNarrative)
	if !ok {
		return
	}

	turnResult.nextState = nextState

	stateCtx, stateCancel := s.Deps.Runtime.NewSessionAppendContext(ctx)
	defer stateCancel()

	if err := s.persistSimulationState(stateCtx, meta, &nextState); err != nil {
		turnResult.stateUpdateFailed = true

		return
	}

	turnResult.stateUpdated = true
	turnResult.stateUpdateFailed = false
}

var resolveStoredModel = types.ResolveStoredModel
