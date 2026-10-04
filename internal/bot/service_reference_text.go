package bot

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

// allowsObservedImage는 첨부가 없는 스레드에서 기존 방·스레드별 관찰 이미지 경로를 유지한다.
// 손상되거나 불일치하는 질문 참조를 관찰 이미지로 대체하지 않는다.
func (r referencedReplyContext) allowsObservedImage(kind parse.CommandKind, attachment string) bool {
	return !kind.IsQuestion() || !r.ThreadReference || strings.TrimSpace(attachment) == "" ||
		(r.MatchesThread && r.SourceText != "")
}

// handleUnavailableThreadReference는 이미지 경로가 처리하지 않은 스레드 질문의 원문을 검증한다.
// 원문 확인 실패를 현재 질문만으로 생성하거나 다른 사용자의 세션 조회로 대체하지 않는다.
func (s *Service) handleUnavailableThreadReference(
	ctx context.Context,
	meta *types.MessageContext,
	parsed parse.ParsedCommand,
	reference referencedReplyContext,
) bool {
	if !parsed.Accepted || !parsed.Kind.IsQuestion() || strings.TrimSpace(parsed.Prompt) == "" || !reference.ThreadReference {
		return false
	}

	if reference.MatchesThread && reference.SourceText != "" {
		observeReferencedContext(s.logger, reference)

		return false
	}

	if s.rejectIfBanned(meta) || strings.TrimSpace(meta.UserID) == "" || s.escalationCtl.rejectIfMuted(ctx, meta) {
		return true
	}

	if s.logger != nil {
		s.logger.Warn("thread_reference_unavailable",
			slog.Bool("source_matches_thread", reference.MatchesThread),
			slog.Bool("text_present", reference.SourceText != ""),
		)
	}

	_, found, err := loadQuestionReply(ctx, s, meta)
	if err != nil || found {
		// 저장된 답변을 안내로 바꾸거나 원문이 빠진 prompt로 세션에 기록하지 않는다.
		reportQuestionProcessingFailure(ctx, s)

		return true
	}

	staged, err := stageQuestionReply(ctx, s, meta, usage.StagedReply{
		Kind:      usage.StagedReplyNotice,
		ReplyText: s.messages.Get("bot.errors.thread_reference_unavailable"),
	})
	if err != nil {
		(serviceRuntime{Service: s}).HandleQuestionReplyError(ctx, meta, err)

		return true
	}

	(delivery.Coordinator{Deps: answerDepsVal(s)}).Deliver(ctx, meta, parsed.Prompt, parsed.Kind, stagedReplyToAnswer(staged))

	return true
}
