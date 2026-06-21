package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func replyCommand(meta *messageContext, message string) ReplyCommand {
	if meta == nil {
		return ReplyCommand{Message: message}
	}

	return ReplyCommand{
		RoomID:          meta.RoomID,
		Message:         message,
		ClientRequestID: replyClientRequestID(meta, "reply", message),
		ThreadID:        meta.ThreadID,
		ThreadScope:     meta.ThreadScope,
	}
}

func replyClientRequestID(meta *messageContext, kind, payload string) string {
	if meta == nil {
		return ""
	}

	seed := replyDedupSeed(meta)
	if seed == "" {
		return ""
	}

	parts := []string{
		"chatbotgo",
		truncatedHash(seed),
		strings.TrimSpace(kind),
		truncatedHash(payload),
	}

	return strings.Join(parts, ":")
}

func replyDedupSeed(meta *messageContext) string {
	if chatLogID := strings.TrimSpace(meta.ChatLogID); chatLogID != "" {
		return chatLogID
	}

	roomID := strings.TrimSpace(meta.RoomID)
	if roomID == "" {
		return ""
	}

	return strings.Join([]string{
		"fb",
		roomID,
		strings.TrimSpace(meta.UserID),
		strings.TrimSpace(meta.ThreadID),
		strconv.Itoa(meta.ThreadScope),
	}, "\x1f")
}

func mentionReplyCommand(meta *messageContext, canonicalNickname string) (ReplyCommand, bool) {
	target, ok := mentionTargetFromContext(meta, canonicalNickname)
	if !ok {
		return ReplyCommand{}, false
	}

	cmd := replyCommand(meta, "@"+target.Nickname+" ")

	cmd.Mention = target

	return cmd, true
}

func mentionTargetFromContext(meta *messageContext, canonicalNickname string) (*MentionTarget, bool) {
	if meta == nil {
		return nil, false
	}

	userIDText := strings.TrimSpace(meta.UserID)

	nickname := strings.TrimSpace(canonicalNickname)
	if nickname == "" {
		nickname = strings.TrimSpace(meta.SenderName)
	}

	if userIDText == "" || nickname == "" {
		return nil, false
	}

	userID, err := strconv.ParseInt(userIDText, 10, 64)
	if err != nil || userID <= 0 {
		return nil, false
	}

	return &MentionTarget{UserID: userID, Nickname: nickname}, true
}

func (s *Service) sendAnswer(ctx context.Context, meta *messageContext, answer string) bool {
	return s.sendMarkdownReplyWithPolicy(ctx, meta, answer, replyPolicy{
		failureLog: "send_answer_failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotAnswerReply()
		},
		observeFailure: func(metrics botMetrics) {
			metrics.ObserveBotReplyFailure()
		},
	})
}

func (s *Service) renderAnswerOutput(answer string) string {
	if s == nil || s.answerRenderer == nil {
		return answer
	}

	return s.answerRenderer(answer)
}

func (s *Service) handleGuardFailure(ctx context.Context, meta *messageContext, err error) {
	var blocked *promptguard.BlockedError

	if errors.As(err, &blocked) {
		s.metrics.ObserveBotSafetyBlocked()
		s.metrics.ObserveGuardBlock()
		logGuardBlock(s.logger, meta, blocked)
		s.escalationCtl.recordViolation(ctx, meta)

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.safety_blocked"), replyPolicy{failureLog: "send_safety_block_message_failed"})

		return
	}

	s.metrics.ObserveBotTemplateFailure()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.template_failed"), replyPolicy{failureLog: "send_guard_failure_message_failed"})
}

func logGuardBlock(logger *slog.Logger, meta *messageContext, blocked *promptguard.BlockedError) {
	if logger == nil || blocked == nil {
		return
	}

	source := blocked.Source
	if source == "" {
		source = "unknown"
	}

	logger.Warn("guard_block_detected",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("room_type", meta.RoomType),
		slog.String("source", source),
		slog.Float64("score", blocked.Score),
		slog.Float64("threshold", blocked.Threshold),
		slog.Any("families", blocked.Families),
		slog.Any("rules", blocked.Rules),
	)
}

func (s *Service) sendReplyWithPolicy(ctx context.Context, meta *messageContext, message string, policy replyPolicy) bool {
	return s.applyReplyPolicy(s.sendReply(ctx, meta, message), meta, policy)
}

func (s *Service) sendMarkdownReplyWithPolicy(ctx context.Context, meta *messageContext, markdown string, policy replyPolicy) bool {
	return s.applyReplyPolicy(s.sendMarkdownReply(ctx, meta, markdown), meta, policy)
}

func (s *Service) sendResponseMention(ctx context.Context, meta *messageContext, failureLog string) {
	if s == nil || s.irisClient == nil {
		return
	}

	cmd, ok := mentionReplyCommand(meta, canonicalSenderNickname(ctx, s.profileLookup, meta))
	if !ok {
		return
	}

	replyCtx := replyContext(ctx)
	if err := s.irisClient.SendReply(replyCtx, cmd); err != nil && s.logger != nil {
		s.logger.Warn(failureLog, slog.Any("error", err), slog.String("room", meta.RoomID))
	}
}

func canonicalSenderNickname(ctx context.Context, lookup profile.LookupClient, meta *messageContext) string {
	if lookup == nil || meta == nil {
		return ""
	}

	userID := strings.TrimSpace(meta.UserID)
	roomID := strings.TrimSpace(meta.RoomID)

	if userID == "" || roomID == "" {
		return ""
	}

	members, err := lookup.ListMembersByUserID(ctx, roomID, []string{userID})
	if err != nil {
		return ""
	}

	for i := range members {
		if strings.TrimSpace(members[i].UserID) == userID {
			return strings.TrimSpace(members[i].Nickname)
		}
	}

	return ""
}

func (s *Service) applyReplyPolicy(err error, meta *messageContext, policy replyPolicy) bool {
	if err == nil {
		if policy.observeSuccess != nil {
			policy.observeSuccess(s.metrics)
		}

		return true
	}

	if policy.observeFailure != nil {
		policy.observeFailure(s.metrics)
	}

	if s.logger == nil {
		return false
	}

	failureLog := policy.failureLog
	if failureLog == "" {
		failureLog = "send_reply_failed"
	}

	s.logger.Error(failureLog, slog.Any("error", err), slog.String("room", meta.RoomID))

	return false
}

func (s *Service) sendReply(ctx context.Context, meta *messageContext, message string) error {
	replyCtx := replyContext(ctx)
	if err := s.irisClient.SendReply(replyCtx, replyCommand(meta, message)); err != nil {
		return fmt.Errorf("send iris reply: %w", err)
	}

	return nil
}

func (s *Service) sendMarkdownReply(ctx context.Context, meta *messageContext, markdown string) error {
	if s.markdownReplier == nil {
		if err := s.sendReply(ctx, meta, markdown); err != nil {
			return fmt.Errorf("send markdown reply fallback: %w", err)
		}

		return nil
	}

	replyCtx := replyContext(ctx)
	cmd := MarkdownReplyCommand{Markdown: markdown}

	if meta != nil {
		cmd.RoomID = meta.RoomID
		cmd.ClientRequestID = replyClientRequestID(meta, "markdown", markdown)
		cmd.ThreadID = meta.ThreadID
		cmd.ThreadScope = meta.ThreadScope
	}

	if err := s.markdownReplier.SendMarkdownReply(replyCtx, cmd); err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	return nil
}

func replyContext(ctx context.Context) context.Context {
	return context.WithoutCancel(ctx)
}
