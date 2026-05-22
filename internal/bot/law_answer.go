package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s lawController) generateLawFollowUpReply(ctx context.Context, meta *messageContext, query string, sess session.Session) (lawAnswerResult, bool) {
	answer, err := s.generateLawFollowUpAnswer(ctx, meta, query, sess)
	if err != nil {
		s.logger.Error("law_followup_generation_failed", slog.Any("error", err))
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send law followup generation error failed",
		})

		return lawAnswerResult{}, false
	}

	return s.buildLawAnswerResult(ctx, meta, query, answer)
}

func (s lawController) buildLawAnswerResult(ctx context.Context, meta *messageContext, query string, answer cliproxy.CompletionResult) (lawAnswerResult, bool) {
	parseModel := resolveStoredModel(answer.Model, meta.sessionModel)
	output := s.prepareAnswerOutput(meta, query, parse.CommandLaw, parseModel, answer.Text)

	output.StorageText = preserveLawGrounding(parseModel, answer.Text, output.StorageText)

	if err := validateAnswerOutputs(output); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)

		return lawAnswerResult{}, false
	}

	return lawAnswerResult{
		replyText:   output.ReplyText,
		storageText: output.StorageText,
		rawAnswer:   answer.Text,
		usage:       answer.Usage,
		model:       resolveStoredModel(answer.Model, meta.sessionModel),
	}, true
}

func preserveLawGrounding(model, rawAnswer, storageText string) string {
	if containsGroundedLawMaterial(storageText) {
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

func (s lawController) handleLawFollowUp(ctx context.Context, meta *messageContext, query string, sess session.Session) (lawAnswerResult, bool) {
	return s.generateLawFollowUpReply(ctx, meta, query, sess)
}

func (s lawController) generateLawReply(ctx context.Context, meta *messageContext, query, lawContext string, sess session.Session) (lawAnswerResult, bool) {
	answer, err := s.generateLawAnswer(ctx, meta, query, lawContext, sess)
	if err != nil {
		s.logger.Error("law_generation_failed", slog.Any("error", err))
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send law generation error failed",
		})

		return lawAnswerResult{}, false
	}

	return s.buildLawAnswerResult(ctx, meta, query, answer)
}

func (s lawController) buildLawContext(ctx context.Context, plan *lawbot.RetrievalPlan) (string, error) {
	lookupCtx, cancel := withDetachedTimeout(ctx, 0)
	defer cancel()

	lawContext, err := s.lawProvider.BuildContext(lookupCtx, plan)
	if err != nil {
		return "", fmt.Errorf("build law context: %w", err)
	}

	return lawContext, nil
}

func (s lawController) handleLawSearchWithFallback(ctx context.Context, meta *messageContext, originalQuery string, plan *lawbot.RetrievalPlan, sess session.Session) (lawAnswerResult, bool) {
	combinedContext, err := s.buildLawContext(ctx, plan)
	if err != nil {
		s.logger.Error("law_context_build_failed", slog.Any("error", err))
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send law error message failed",
		})

		return lawAnswerResult{}, false
	}

	switch {
	case combinedContext != "":
		if !s.ensureLawContextAllowed(ctx, meta, combinedContext) {
			return lawAnswerResult{}, false
		}

		return s.generateLawReply(ctx, meta, originalQuery, combinedContext, sess)

	case canUseLawFollowUp(sess, originalQuery):
		if s.logger != nil {
			s.logger.Info("law_search_empty_session_fallback", slog.Int("session_turns", len(sess.Turns)))
		}

		return s.handleLawFollowUp(ctx, meta, originalQuery, sess)

	default:
		s.sendReplyWithPolicy(ctx, meta, s.lawNoResultsMsg, replyPolicy{
			failureLog: "send law no results message failed",
		})

		return lawAnswerResult{}, false
	}
}
