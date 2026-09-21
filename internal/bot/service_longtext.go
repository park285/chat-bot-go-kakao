package bot

import (
	"context"
	"log/slog"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/longtext"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func (s *Service) restoreLongText(ctx context.Context, msg *types.IncomingMessage, meta *types.MessageContext, parsed parse.ParsedCommand) (*types.IncomingMessage, bool) {
	if !parsed.Accepted || !longtext.IsCandidate(msg) {
		return msg, true
	}

	if s.rejectIfBanned(meta) || s.escalationCtl.rejectIfMuted(ctx, meta) {
		return nil, false
	}

	text, err := s.longText.Resolve(ctx, msg)
	if err != nil {
		s.handleLongTextFailure(ctx, meta, parsed, err)

		return nil, false
	}

	if text == msg.Text {
		return msg, true
	}

	if s.logger != nil {
		s.logger.Info("long_text_restored", slog.Int("preview_runes", utf8.RuneCountInString(msg.Text)), slog.Int("full_runes", utf8.RuneCountInString(text)))
	}

	restored := *msg

	restored.Text = text

	return &restored, true
}

func (s *Service) handleLongTextFailure(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand, err error) {
	if s.logger != nil {
		s.logger.Warn("long_text_restore_failed", slog.Any("error", err))
	}

	if parsed.Kind.IsQuestion() {
		_, found, loadErr := loadQuestionReply(ctx, s, meta)
		if loadErr != nil || found {
			// 이미 저장된 답변의 복구를 첨부 읽기 실패 안내로 대체하거나 종결하지 않는다.
			reportQuestionProcessingFailure(ctx, s)

			return
		}
	}

	if shouldLoadThreadReplyPreference(parsed) {
		loadThreadReplyPreference(ctx, s, meta)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.long_text_unavailable"), types.ReplyPolicy{
		RequestPhase: "long-text-error", FailureLog: "send_long_text_error_failed",
	})
	webhookinbox.ReportProcessingPermanentFailure(ctx)
}
