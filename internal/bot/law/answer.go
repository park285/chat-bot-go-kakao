package law

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	outputguard "github.com/park285/shared-go/v2/pkg/outputguard"

	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (c Controller) generateLawFollowUpReply(ctx context.Context, meta *types.MessageContext, query string, sess session.Session) (AnswerResult, bool) {
	answer, err := c.generateLawFollowUpAnswer(ctx, meta, query, sess)
	if err != nil {
		if errors.Is(err, outputguard.ErrRestrictedGeneratedText) {
			c.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

			return AnswerResult{}, false
		}

		c.Deps.Logger.Error("law_followup_generation_failed", slog.Any("error", err))
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.errors.generation_failed"), types.ReplyPolicy{
			FailureLog: "send_law_followup_generation_error_failed",
		})

		return AnswerResult{}, false
	}

	return c.buildLawAnswerResult(ctx, meta, query, answer, true)
}

func (c Controller) buildLawAnswerResult(ctx context.Context, meta *types.MessageContext, query string, answer cliproxy.CompletionResult, followUp bool) (AnswerResult, bool) {
	parseModel := resolveStoredModel(answer.Model, c.Deps.ChatModel)
	output := c.Deps.Runtime.PrepareLawAnswerOutput(meta, query, parseModel, answer.Text)

	output.StorageText = PreserveLawGrounding(parseModel, answer.Text, output.StorageText)

	protection, err := c.lawOutputProtection(followUp)
	if err != nil {
		c.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("create law output protection: %w", err))

		return AnswerResult{}, false
	}

	if err := protection.Validate(output.ReplyText); err != nil {
		c.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("validate rendered law output: %w", err))

		return AnswerResult{}, false
	}

	if storage := strings.TrimSpace(output.StorageText); storage != "" && storage != output.ReplyText {
		if err := protection.Validate(storage); err != nil {
			c.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("validate stored law output: %w", err))

			return AnswerResult{}, false
		}
	}

	if err := c.Deps.Runtime.ValidateAnswerOutputs(output); err != nil {
		c.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

		return AnswerResult{}, false
	}

	return AnswerResult{
		ReplyText:   output.ReplyText,
		StorageText: output.StorageText,
		RawAnswer:   answer.Text,
		Usage:       answer.Usage,
		Model:       resolveStoredModel(c.Deps.ChatModel, answer.Model),
	}, true
}

func PreserveLawGrounding(model, rawAnswer, storageText string) string {
	if ContainsGroundedLawMaterial(storageText) {
		return storageText
	}

	parsed, _, err := botresponse.ParseForModel(model, rawAnswer)
	if err != nil || len(parsed.Sources) == 0 {
		return storageText
	}

	titles := make([]string, 0, len(parsed.Sources))
	for i := range parsed.Sources {
		title := strings.TrimSpace(parsed.Sources[i].Title)
		if title == "" {
			continue
		}

		titles = append(titles, title)
	}

	if len(titles) == 0 {
		return storageText
	}

	if strings.TrimSpace(storageText) == "" {
		return "(근거: " + strings.Join(titles, ", ") + ")"
	}

	return strings.TrimSpace(storageText) + "\n\n(근거: " + strings.Join(titles, ", ") + ")"
}

func (c Controller) handleLawFollowUp(ctx context.Context, meta *types.MessageContext, query string, sess session.Session) (AnswerResult, bool) {
	return c.generateLawFollowUpReply(ctx, meta, query, sess)
}

func (c Controller) generateLawReply(ctx context.Context, meta *types.MessageContext, query, lawContext string, sess session.Session) (AnswerResult, bool) {
	answer, err := c.GenerateLawAnswer(ctx, meta, query, lawContext, sess)
	if err != nil {
		if errors.Is(err, outputguard.ErrRestrictedGeneratedText) {
			c.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

			return AnswerResult{}, false
		}

		c.Deps.Logger.Error("law_generation_failed", slog.Any("error", err))
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.errors.generation_failed"), types.ReplyPolicy{
			FailureLog: "send_law_generation_error_failed",
		})

		return AnswerResult{}, false
	}

	return c.buildLawAnswerResult(ctx, meta, query, answer, false)
}

func (c Controller) BuildLawContext(ctx context.Context, plan *lawbot.RetrievalPlan) (string, error) {
	lookupCtx, cancel := c.Deps.Runtime.WithTimeout(ctx, c.lawContextLookupTimeout())
	defer cancel()

	lawContext, err := c.Deps.LawProvider.BuildContext(lookupCtx, plan)
	if err != nil {
		return "", fmt.Errorf("build law context: %w", err)
	}

	return lawContext, nil
}

func (c Controller) handleLawSearchWithFallback(ctx context.Context, meta *types.MessageContext, originalQuery string, plan *lawbot.RetrievalPlan, sess session.Session) (AnswerResult, bool) {
	combinedContext, err := c.BuildLawContext(ctx, plan)
	if err != nil {
		c.Deps.Logger.Error("law_context_build_failed", slog.Any("error", err))
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.errors.generation_failed"), types.ReplyPolicy{
			FailureLog: "send_law_error_message_failed",
		})

		return AnswerResult{}, false
	}

	switch {
	case combinedContext != "":
		if !c.ensureLawContextAllowed(ctx, meta, combinedContext) {
			return AnswerResult{}, false
		}

		return c.generateLawReply(ctx, meta, originalQuery, combinedContext, sess)

	case CanUseLawFollowUp(sess, originalQuery):
		if c.Deps.Logger != nil {
			c.Deps.Logger.Info("law_search_empty_session_fallback", slog.Int("session_turns", len(sess.Turns)))
		}

		return c.handleLawFollowUp(ctx, meta, originalQuery, sess)

	default:
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.LawNoResultsMsg, types.ReplyPolicy{
			FailureLog: "send_law_no_results_message_failed",
		})

		return AnswerResult{}, false
	}
}
