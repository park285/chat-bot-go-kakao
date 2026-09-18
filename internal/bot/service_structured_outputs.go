package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	answercontracts "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	answerpresentation "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/presentation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	structuredBotResponseFormatName = "bot_response"
	structuredLawResponseFormatName = "law_response"
	structuredSimResponseFormatName = "sim_response"
)

type answerOutput = answercontracts.AnswerOutput

func (s *Service) shouldUseStructuredOutputs(commandKind parse.CommandKind) bool {
	if s == nil || !s.structuredOutput.enabled {
		return false
	}

	if commandKind.IsQuestion() {
		return true
	}

	return commandKind == parse.CommandLaw || isSimTurnCommand(commandKind)
}

func isSimTurnCommand(commandKind parse.CommandKind) bool {
	return commandKind == parse.CommandSimStart || commandKind == parse.CommandSimAction
}

func (s *Service) structuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat {
	if commandKind.IsQuestion() {
		return structuredResponseFormatForSchema(structuredBotResponseFormatName, s.structuredOutput.schema)
	}

	if commandKind == parse.CommandLaw {
		return structuredResponseFormatForSchema(structuredLawResponseFormatName, s.structuredOutput.lawSchema)
	}

	if isSimTurnCommand(commandKind) {
		return structuredResponseFormatForSchema(structuredSimResponseFormatName, s.structuredOutput.simSchema)
	}

	return nil
}

func prepareQuestionAnswerOutput(
	s *Service,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	model string,
	completion cliproxy.CompletionResult,
) (answerOutput, error) {
	if !commandKind.IsQuestion() || !s.shouldUseStructuredOutputs(commandKind) || s.structuredOutput.renderer == nil {
		return s.prepareAnswerOutput(meta, promptText, commandKind, model, completion.Text), nil
	}

	parsed, parseMeta, err := botresponse.ParseForModel(model, completion.Text)
	if err != nil {
		logStructuredOutputFallback(s.logger, s.logAnswerPipelineStage, meta, commandKind, "parse_failed", err)

		return answerOutput{}, fmt.Errorf("parse strict question response: %w", err)
	}

	if parseMeta.UsedFallback {
		logStructuredOutputFallback(s.logger, s.logAnswerPipelineStage, meta, commandKind, "parse_recovered", nil)
	}

	applySearchMetadata(&parsed, completion)

	if parsed.ResponseMode != botresponse.ModeArtifact {
		return prepareParsedAnswerOutput(s, meta, promptText, commandKind, parsed), nil
	}

	prepared, err := artifact.Prepare(artifact.Request{
		Format:   artifact.Format(parsed.Artifact.Format),
		FileName: parsed.Artifact.FileName,
		Language: parsed.Artifact.Language,
		Content:  parsed.Artifact.Content,
	})
	if err != nil {
		return answerOutput{}, fmt.Errorf("prepare generated artifact: %w", err)
	}

	storageText := strings.TrimSpace(parsed.AnswerBody)

	return answerOutput{
		ReplyText:   s.renderAnswerOutput(storageText),
		StorageText: storageText,
		Artifact:    prepared,
	}, nil
}

func (s *Service) prepareAnswerOutput(meta *types.MessageContext, promptText string, commandKind parse.CommandKind, model, rawAnswer string) answerOutput {
	storageText := strings.TrimSpace(rawAnswer)
	replyText := s.renderAnswerOutput(rawAnswer)
	compactCasual := answerpresentation.ShouldUseCompactCasualAnswer(promptText, commandKind)

	if !s.shouldUseStructuredOutputs(commandKind) || s.structuredOutput.renderer == nil {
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

	return prepareParsedAnswerOutput(s, meta, promptText, commandKind, parsed)
}

func prepareParsedAnswerOutput(
	s *Service,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	parsed botresponse.AssistantResponse,
) answerOutput {
	storageText := strings.TrimSpace(parsed.AnswerBody)
	compactCasual := answerpresentation.ShouldUseCompactCasualAnswer(promptText, commandKind)

	if compactCasual {
		return compactCasualAnswerOutput(storageText, s.renderAnswerOutput)
	}

	fallbackReply := s.renderAnswerOutput(storageText)

	rendered, err := s.structuredOutput.renderer.Render(&parsed, botresponse.RenderContext{
		Locale:      botresponse.ResolveLocale(promptText),
		CurrentTime: s.currentTime(),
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
	compactText := answerpresentation.CompactCasualAnswerText(storageText)

	return answerOutput{
		ReplyText:   renderAnswerOutput(compactText),
		StorageText: compactText,
	}
}

func logStructuredOutputFallback(
	logger *slog.Logger,
	logAnswerPipelineStage func(*types.MessageContext, parse.CommandKind, string, []slog.Attr),
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	reason string,
	err error,
) {
	attrs := []slog.Attr{slog.String("reason", reason)}

	if err != nil {
		attrs = append(attrs, slog.Any("error", err))
	}

	if logAnswerPipelineStage != nil {
		logAnswerPipelineStage(meta, commandKind, "structured_output_fallback", attrs)
	}

	if logger == nil {
		return
	}

	logAttrs := []slog.Attr{
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("reason", reason),
	}

	if err != nil {
		logAttrs = append(logAttrs, slog.Any("error", err))
	}

	logger.LogAttrs(context.Background(), slog.LevelWarn, "structured_output_fallback", logAttrs...)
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

// currentTime은 프롬프트 시간 문맥과 구조화 출력 렌더링에 쓰는 시계다. 주입이 없으면 KST 현재 시각을 쓴다.
func (s *Service) currentTime() time.Time {
	if s.clock != nil {
		return s.clock()
	}

	return time.Now().In(types.KSTZone)
}

type servicePromptDeps struct {
	userTemplates    *prompt.UserTemplateStore
	answerRenderer   func(string) string
	structuredOutput serviceStructuredOutputDeps
	markdownReplier  markdownReplier
	personaPrompts   personaPromptCatalog
	skillDeveloper   string
	clock            func() time.Time
}

type serviceStructuredOutputDeps struct {
	enabled   bool
	schema    map[string]any
	lawSchema map[string]any
	simSchema map[string]any
	renderer  structuredOutputRenderer
}

func newServicePromptDeps(opts *Options) servicePromptDeps {
	return servicePromptDeps{
		userTemplates:  opts.UserTemplateStore,
		answerRenderer: opts.AnswerRenderer,
		structuredOutput: serviceStructuredOutputDeps{
			enabled:   opts.StructuredOutputsEnabled,
			schema:    opts.StructuredOutputSchema,
			lawSchema: opts.StructuredOutputLawSchema,
			simSchema: opts.StructuredOutputSimSchema,
			renderer:  opts.StructuredOutputRenderer,
		},
		markdownReplier: opts.MarkdownReplier,
		personaPrompts:  opts.PersonaPrompts,
		skillDeveloper:  snapshotSkillDeveloperPrompt(opts.SkillPrompts),
	}
}
