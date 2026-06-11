package bot

import (
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
)

const (
	structuredLawResponseFormatName = "law_response"
	structuredSimResponseFormatName = "sim_response"
)

type answerOutput struct {
	ReplyText   string
	StorageText string
}

func (s *Service) shouldUseStructuredOutputs(commandKind parse.CommandKind) bool {
	if s == nil || !s.structuredOutputsEnabled {
		return false
	}

	switch commandKind {
	case parse.CommandLaw, parse.CommandSimStart, parse.CommandSimAction:
		return true
	default:
		return false
	}
}

func (s *Service) structuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat {
	switch commandKind {
	case parse.CommandLaw:
		return structuredResponseFormatForSchema(structuredLawResponseFormatName, s.structuredOutputLawSchema)
	case parse.CommandSimStart, parse.CommandSimAction:
		return structuredResponseFormatForSchema(structuredSimResponseFormatName, s.structuredOutputSimSchema)
	default:
		return nil
	}
}

func (s *Service) prepareAnswerOutput(meta *messageContext, promptText string, commandKind parse.CommandKind, model, rawAnswer string) answerOutput {
	storageText := strings.TrimSpace(rawAnswer)
	replyText := s.renderAnswerOutput(rawAnswer)
	compactCasual := answer.ShouldUseCompactCasualAnswer(promptText, commandKind)

	if !s.shouldUseStructuredOutputs(commandKind) || s.structuredOutputRenderer == nil {
		return finalizePreparedOutput(storageText, replyText, compactCasual, s.renderAnswerOutput)
	}

	parsed, parseMeta, err := botresponse.ParseForModel(model, rawAnswer)
	if err != nil {
		logStructuredOutputFallback(s.logger, s.logAnswerPipelineStage, meta, commandKind, "parse_failed", err)

		return finalizePreparedOutput(storageText, replyText, compactCasual, s.renderAnswerOutput)
	}

	if parseMeta.UsedFallback {
		logStructuredOutputFallback(s.logger, s.logAnswerPipelineStage, meta, commandKind, "parse_recovered", nil)
	}

	storageText = strings.TrimSpace(parsed.AnswerBody)

	if compactCasual {
		return compactCasualAnswerOutput(storageText, s.renderAnswerOutput)
	}

	fallbackReply := s.renderAnswerOutput(storageText)

	rendered, err := s.structuredOutputRenderer.Render(&parsed, botresponse.RenderContext{
		Locale:      botresponse.ResolveLocale(promptText),
		CurrentTime: promptcomposer.CurrentTimeInKSTNow(),
	})
	if err != nil {
		logStructuredOutputFallback(s.logger, s.logAnswerPipelineStage, meta, commandKind, "render_failed", err)

		return answerOutput{ReplyText: fallbackReply, StorageText: storageText}
	}

	return answerOutput{
		ReplyText:   s.renderAnswerOutput(rendered),
		StorageText: storageText,
	}
}

func finalizePreparedOutput(storageText, replyText string, compactCasual bool, renderAnswerOutput func(string) string) answerOutput {
	if compactCasual {
		return compactCasualAnswerOutput(storageText, renderAnswerOutput)
	}

	return answerOutput{ReplyText: replyText, StorageText: storageText}
}

func compactCasualAnswerOutput(storageText string, renderAnswerOutput func(string) string) answerOutput {
	compactText := answer.CompactCasualAnswerText(storageText)

	return answerOutput{
		ReplyText:   renderAnswerOutput(compactText),
		StorageText: compactText,
	}
}

func logStructuredOutputFallback(
	logger *slog.Logger,
	logAnswerPipelineStage func(*messageContext, parse.CommandKind, string, []any),
	meta *messageContext,
	commandKind parse.CommandKind,
	reason string,
	err error,
) {
	attrs := []any{slog.String("reason", reason)}

	if err != nil {
		attrs = append(attrs, slog.Any("error", err))
	}

	if logAnswerPipelineStage != nil {
		logAnswerPipelineStage(meta, commandKind, "structured_output_fallback", attrs)
	}

	if logger == nil {
		return
	}

	logAttrs := []any{
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("reason", reason),
	}

	if err != nil {
		logAttrs = append(logAttrs, slog.Any("error", err))
	}

	logger.Warn("structured_output_fallback", logAttrs...)
}

func structuredResponseFormatForSchema(name string, schema map[string]any) *cliproxy.ResponseFormat {
	if strings.TrimSpace(name) == "" || len(schema) == 0 {
		return nil
	}

	return &cliproxy.ResponseFormat{
		Name:   name,
		Schema: schema,
		Strict: true,
	}
}
