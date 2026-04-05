package bot

import (
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
)

const (
	structuredResponseFormatName    = "assistant_response"
	structuredLawResponseFormatName = "law_response"
	structuredSimResponseFormatName = "sim_response"
)

type answerOutput struct {
	ReplyText   string
	StorageText string
}

func (s *Service) shouldUseStructuredOutputs(commandKind CommandKind) bool {
	if s == nil || !s.structuredOutputsEnabled {
		return false
	}

	switch commandKind {
	case CommandAsk, CommandLaw, CommandSimStart, CommandSimAction:
		return true
	default:
		return false
	}
}

func (s *Service) structuredResponseFormat(commandKind CommandKind) *cliproxy.ResponseFormat {
	switch commandKind {
	case CommandAsk:
		return structuredResponseFormatForSchema(structuredResponseFormatName, s.structuredOutputSchema)
	case CommandLaw:
		return structuredResponseFormatForSchema(structuredLawResponseFormatName, s.structuredOutputLawSchema)
	case CommandSimStart, CommandSimAction:
		return structuredResponseFormatForSchema(structuredSimResponseFormatName, s.structuredOutputSimSchema)
	default:
		return nil
	}
}

func (s *Service) prepareAnswerOutput(meta *messageContext, promptText string, commandKind CommandKind, rawAnswer string) answerOutput {
	storageText := strings.TrimSpace(rawAnswer)
	replyText := s.renderAnswerOutput(rawAnswer)

	if !s.shouldUseStructuredOutputs(commandKind) || s.structuredOutputRenderer == nil {
		return answerOutput{ReplyText: replyText, StorageText: storageText}
	}

	parsed, parseMeta, err := botresponse.Parse(rawAnswer)
	if err != nil {
		s.logStructuredOutputFallback(meta, commandKind, "parse_failed", err)
		return answerOutput{ReplyText: replyText, StorageText: storageText}
	}

	if parseMeta.UsedFallback {
		s.logStructuredOutputFallback(meta, commandKind, "parse_recovered", nil)
	}

	storageText = strings.TrimSpace(parsed.AnswerBody)

	fallbackReply := s.renderAnswerOutput(storageText)

	rendered, err := s.structuredOutputRenderer.Render(&parsed, botresponse.RenderContext{
		Locale:      botresponse.ResolveLocale(promptText),
		CurrentTime: currentTimeInKSTNow(),
	})
	if err != nil {
		s.logStructuredOutputFallback(meta, commandKind, "render_failed", err)
		return answerOutput{ReplyText: fallbackReply, StorageText: storageText}
	}

	return answerOutput{
		ReplyText:   s.renderAnswerOutput(rendered),
		StorageText: storageText,
	}
}

func (s *Service) logStructuredOutputFallback(meta *messageContext, commandKind CommandKind, reason string, err error) {
	attrs := []any{slog.String("reason", reason)}

	if err != nil {
		attrs = append(attrs, slog.Any("error", err))
	}

	s.logAnswerPipelineStage(meta, commandKind, "structured_output_fallback", attrs)

	if s.logger == nil {
		return
	}

	logAttrs := []any{
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("reason", reason),
	}

	if err != nil {
		logAttrs = append(logAttrs, slog.Any("error", err))
	}

	s.logger.Warn("structured_output_fallback", logAttrs...)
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
