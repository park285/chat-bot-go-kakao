package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	answercontracts "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	answerpresentation "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/presentation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const structuredBotResponseFormatName = "bot_response"

// structuredOutputFallbackEvent는 structured 답변 해석·렌더링 실패를 남기는 로그 메시지이자 pipeline stage다.
// 운영 로그 조회가 이 이름과 reason 값을 쓰므로 바꾸지 않는다.
const structuredOutputFallbackEvent = "structured_output_fallback"

type structuredOutputFallbackReason string

const (
	// Strict 해석 실패다. 답변은 오류로 끝나며 원문 전송으로 되돌리지 않는다.
	structuredOutputParseFailed structuredOutputFallbackReason = "parse_failed"
	// 해석한 답변의 렌더링 실패다. 보호할 검색 실패·입력 영상 근거가 없을 때만 answer_body로 되돌린다.
	structuredOutputRenderFailed structuredOutputFallbackReason = "render_failed"
)

func (s *Service) structuredResponseFormat(commandKind parse.CommandKind) *ai.ResponseFormat {
	if commandKind.IsQuestion() {
		return structuredResponseFormatForSchema(structuredBotResponseFormatName, s.structuredOutput.schema)
	}

	return nil
}

func prepareQuestionAnswerOutput(
	ctx context.Context,
	s *Service,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	completion ai.CompletionResult,
) (answercontracts.AnswerOutput, error) {
	// 질문 답변은 structured output으로 생성한다.
	parsed, err := botresponse.Parse(completion.Text)
	if err != nil {
		logStructuredOutputFallback(ctx, s.logger, s.logAnswerPipelineStage, meta, commandKind, structuredOutputParseFailed, err)

		return answercontracts.AnswerOutput{}, fmt.Errorf("parse strict question response: %w", err)
	}

	applySearchMetadata(&parsed, completion)

	if parsed.ResponseMode != botresponse.ModeArtifact {
		return prepareParsedAnswerOutput(ctx, s, meta, promptText, commandKind, parsed)
	}

	prepared, err := artifact.Prepare(artifact.Request{
		Format:   artifact.Format(parsed.Artifact.Format),
		FileName: parsed.Artifact.FileName,
		Language: parsed.Artifact.Language,
		Content:  parsed.Artifact.Content,
	})
	if err != nil {
		return answercontracts.AnswerOutput{}, fmt.Errorf("prepare generated artifact: %w", err)
	}

	if parsed.SearchStatus == botresponse.SearchStatusUnavailable || len(parsed.InputVideoURLs) > 0 {
		output, renderErr := prepareParsedAnswerOutput(ctx, s, meta, promptText, commandKind, parsed)
		if renderErr != nil {
			return answercontracts.AnswerOutput{}, renderErr
		}

		output.Artifact = prepared

		return output, nil
	}

	storageText := strings.TrimSpace(parsed.AnswerBody)

	return answercontracts.AnswerOutput{
		ReplyText:   s.renderAnswerOutput(storageText),
		StorageText: storageText,
		Artifact:    prepared,
	}, nil
}

func prepareParsedAnswerOutput(
	ctx context.Context,
	s *Service,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	parsed botresponse.AssistantResponse,
) (answercontracts.AnswerOutput, error) {
	storageText := strings.TrimSpace(parsed.AnswerBody)
	compactCasual := parsed.ResponseMode != botresponse.ModeArtifact &&
		answerpresentation.ShouldUseCompactCasualAnswer(promptText, commandKind)

	if compactCasual {
		if parsed.SearchStatus != botresponse.SearchStatusUnavailable && len(parsed.InputVideoURLs) == 0 {
			return compactCasualAnswerOutput(storageText, s.renderAnswerOutput), nil
		}

		storageText = answerpresentation.CompactCasualAnswerText(storageText)
		parsed.AnswerBody = storageText
	}

	fallbackReply := s.renderAnswerOutput(storageText)

	rendered, err := s.structuredOutput.renderer.Render(&parsed, botresponse.RenderContext{
		Locale:      botresponse.ResolveLocale(promptText),
		CurrentTime: s.currentTime(),
	})
	if err != nil {
		logStructuredOutputFallback(ctx, s.logger, s.logAnswerPipelineStage, meta, commandKind, structuredOutputRenderFailed, err)

		// 본문만 반환하면 관측된 검색 실패나 네이티브 영상 근거가 사라진다.
		if parsed.SearchStatus == botresponse.SearchStatusUnavailable {
			return answercontracts.AnswerOutput{}, fmt.Errorf("render unavailable search status: %w", err)
		}

		if len(parsed.InputVideoURLs) > 0 {
			return answercontracts.AnswerOutput{}, fmt.Errorf("render input video evidence: %w", err)
		}

		return answercontracts.AnswerOutput{ReplyText: fallbackReply, StorageText: storageText}, nil
	}

	return answercontracts.AnswerOutput{
		ReplyText:   s.renderAnswerOutput(rendered),
		StorageText: storageText,
	}, nil
}

func compactCasualAnswerOutput(storageText string, renderAnswerOutput func(string) string) answercontracts.AnswerOutput {
	compactText := answerpresentation.CompactCasualAnswerText(storageText)

	return answercontracts.AnswerOutput{
		ReplyText:   renderAnswerOutput(compactText),
		StorageText: compactText,
	}
}

func logStructuredOutputFallback(
	ctx context.Context,
	logger *slog.Logger,
	logAnswerPipelineStage func(context.Context, *types.MessageContext, parse.CommandKind, string, []slog.Attr),
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	reason structuredOutputFallbackReason,
	err error,
) {
	attrs := []slog.Attr{slog.String("reason", string(reason))}

	if err != nil {
		attrs = append(attrs, slog.Any("error", err))
	}

	if logAnswerPipelineStage != nil {
		logAnswerPipelineStage(ctx, meta, commandKind, structuredOutputFallbackEvent, attrs)
	}

	if logger == nil {
		return
	}

	logAttrs := append([]slog.Attr{
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
	}, attrs...)

	logger.LogAttrs(ctx, slog.LevelWarn, structuredOutputFallbackEvent, logAttrs...)
}

func structuredResponseFormatForSchema(name string, schema map[string]any) *ai.ResponseFormat {
	if strings.TrimSpace(name) == "" || len(schema) == 0 {
		return nil
	}

	return &ai.ResponseFormat{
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
	answerRenderer   func(string) string
	structuredOutput serviceStructuredOutputDeps
	markdownReplier  markdownReplier
	personaPrompts   personaPromptCatalog
	skillDeveloper   string
	clock            func() time.Time
}

type serviceStructuredOutputDeps struct {
	schema   map[string]any
	renderer structuredOutputRenderer
}

func newServicePromptDeps(opts *Options) servicePromptDeps {
	return servicePromptDeps{
		answerRenderer: opts.AnswerRenderer,
		structuredOutput: serviceStructuredOutputDeps{
			schema:   opts.StructuredOutputSchema,
			renderer: opts.StructuredOutputRenderer,
		},
		markdownReplier: opts.MarkdownReplier,
		personaPrompts:  opts.PersonaPrompts,
		skillDeveloper:  snapshotSkillDeveloperPrompt(opts.SkillPrompts),
	}
}
