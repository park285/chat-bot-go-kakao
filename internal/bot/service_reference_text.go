package bot

import (
	"context"
	"log/slog"
	"strings"

	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

func (r referencedReplyContext) allowsObservedImage(kind parse.CommandKind, attachment string) bool {
	return !kind.IsQuestion() || !r.ThreadReference || strings.TrimSpace(attachment) == "" ||
		(r.MatchesThread && r.SourceText != "")
}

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

	if strings.TrimSpace(meta.UserID) == "" || s.escalationCtl.rejectIfMuted(ctx, meta) {
		return true
	}

	s.logger.Warn("thread_reference_unavailable",
		slog.Bool("source_matches_thread", reference.MatchesThread),
		slog.Bool("text_present", reference.SourceText != ""),
	)

	_, found, err := loadQuestionReply(ctx, s, meta)
	if err != nil || found {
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

	(botanswer.DeliveryCoordinator{Deps: answerDepsVal(s)}).Deliver(ctx, meta, parsed.Prompt, parsed.Kind, staged)

	return true
}
