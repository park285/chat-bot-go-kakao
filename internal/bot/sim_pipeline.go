package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s simController) runSimulationPipeline(ctx context.Context, meta *messageContext, promptText string, commandKind parse.CommandKind) {
	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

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

	generationCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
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

func (s simController) loadSimulationSessionForPipeline(ctx context.Context, meta *messageContext) (session.Session, bool) {
	sess, err := s.loadSimulationSession(ctx, meta)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_session_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim session load failure message failed"})

		return session.Session{}, false
	}

	return sess, true
}

func (s simController) generateSimulationNarrative(ctx context.Context, meta *messageContext, turnState *simulationTurnState, sess session.Session, normalizedPrompt string, commandKind parse.CommandKind) (simulationNarrativeResult, bool) {
	messages, err := s.composeSimulationNarrativeMessages(turnState, sess, normalizedPrompt, commandKind)
	if err != nil {
		s.handleSimComposeError(ctx, meta, err)

		return simulationNarrativeResult{}, false
	}

	req := &cliproxy.CompletionRequest{
		Messages:       messages,
		CacheKey:       promptCacheKey(meta) + ":sim:narrative",
		AllowWebSearch: false,
	}

	if format := s.structuredResponseFormat(commandKind); format != nil {
		req.ResponseFormat = format
	}

	narrative, err := s.generator.Complete(ctx, req)
	if err != nil {
		s.handleGenerationError(ctx, meta, normalizedPrompt, s.generationTimeout, err)

		return simulationNarrativeResult{}, false
	}

	result := s.processSimulationNarrativeOutput(meta, normalizedPrompt, commandKind, resolveStoredModel(narrative.Model, meta.sessionModel), narrative.Text)

	if err := validateSimulationNarrativeResult(result); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)

		return simulationNarrativeResult{}, false
	}

	return result, true
}

func (s simController) composeSimulationNarrativeMessages(turnState *simulationTurnState, sess session.Session, normalizedPrompt string, commandKind parse.CommandKind) ([]cliproxy.Message, error) {
	composer := newSimPromptComposer(s.prompts, s.guard, s.logger)
	if s.shouldUseStructuredOutputs(commandKind) {
		composer = newStructuredSimPromptComposer(s.prompts, s.guard, s.logger)
	}

	messages, err := composer.Compose(&turnState.state, sess, normalizedPrompt)
	if err != nil {
		return nil, fmt.Errorf("compose sim narrative messages: %w", err)
	}

	return messages, nil
}

func (s simController) processSimulationNarrativeOutput(meta *messageContext, normalizedPrompt string, commandKind parse.CommandKind, model, narrative string) simulationNarrativeResult {
	rawNarrative := narrative
	renderedNarrative := s.renderAnswerOutput(narrative)

	if !s.shouldUseStructuredOutputs(commandKind) || s.structuredOutputRenderer == nil {
		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	parsed, parseMeta, parseErr := botresponse.ParseForModel(model, narrative)
	if parseErr != nil {
		s.logStructuredOutputFallback(meta, commandKind, "parse_failed", parseErr)
		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	if parseMeta.UsedFallback {
		s.logStructuredOutputFallback(meta, commandKind, "parse_recovered", nil)
	}

	rawNarrative = parsed.AnswerBody
	renderedNarrative = s.renderAnswerOutput(parsed.AnswerBody)

	rendered, err := s.structuredOutputRenderer.Render(&parsed, botresponse.RenderContext{
		Locale:      botresponse.ResolveLocale(normalizedPrompt),
		CurrentTime: currentTimeInKSTNow(),
	})
	if err != nil {
		s.logStructuredOutputFallback(meta, commandKind, "render_failed", err)
		return simulationNarrativeResult{raw: rawNarrative, rendered: renderedNarrative}
	}

	return simulationNarrativeResult{raw: rawNarrative, rendered: s.renderAnswerOutput(rendered)}
}

func validateSimulationNarrativeResult(result simulationNarrativeResult) error {
	if err := validateGeneratedAnswer(result.rendered); err != nil {
		return fmt.Errorf("validate rendered sim narrative: %w", err)
	}

	raw := strings.TrimSpace(result.raw)
	if raw != "" && raw != result.rendered {
		if err := validateGeneratedAnswer(raw); err != nil {
			return fmt.Errorf("validate raw sim narrative: %w", err)
		}
	}

	return nil
}

func (s simController) updateSimulationStateForTurn(ctx, generationCtx context.Context, meta *messageContext, turnState *simulationTurnState, turnResult *simulationTurnResult, normalizedPrompt, rawNarrative string) {
	nextState, ok := s.generateSimulationStateUpdate(generationCtx, meta, &turnState.state, normalizedPrompt, rawNarrative)
	if !ok {
		return
	}

	turnResult.nextState = nextState

	stateCtx, stateCancel := s.newSessionAppendContext(ctx)
	defer stateCancel()

	if err := s.persistSimulationState(stateCtx, meta, &nextState); err != nil {
		turnResult.stateUpdateFailed = true

		return
	}

	turnResult.stateUpdated = true
	turnResult.stateUpdateFailed = false
}
