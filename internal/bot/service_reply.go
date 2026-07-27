//nolint:wsl_v5,nlreturn // reply policy와 delivery 분기의 기존 조기 반환 형식을 유지한다.
package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"
	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func replyCommand(meta *types.MessageContext, message string) types.ReplyCommand {
	if meta == nil {
		return types.ReplyCommand{Message: message}
	}

	threadID, threadScope := meta.OutboundThread()

	return types.ReplyCommand{
		RoomID:          meta.RoomID,
		Message:         message,
		ClientRequestID: replyClientRequestID(meta, "reply", message),
		ThreadID:        threadID,
		ThreadScope:     threadScope,
	}
}

func sendAnswerConfirmed(ctx context.Context, s *Service, meta *types.MessageContext, answer string) (contracts.DeliveryOutcome, bool) {
	staged := contracts.StagedReply{ReplyText: answer, ClientRequestID: generatedAnswerClientRequestID(meta, answer)}
	if meta != nil {
		staged.RoomID = meta.RoomID
		staged.ThreadID, staged.ThreadScope = meta.OutboundThread()
	}
	return sendStagedAnswerConfirmed(ctx, s, meta, staged, false)
}

func sendStagedAnswerConfirmed(ctx context.Context, s *Service, meta *types.MessageContext, staged contracts.StagedReply, mention bool) (contracts.DeliveryOutcome, bool) {
	if staged.Artifact != nil {
		return sendStagedArtifactConfirmed(ctx, s, staged)
	}

	if sender, ok := s.markdownReplier.(interface {
		SendMarkdownReplyConfirmed(context.Context, types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error)
	}); ok {
		cmd := types.MarkdownReplyCommand{
			Markdown: staged.ReplyText, ClientRequestID: staged.ClientRequestID,
			RoomID: staged.RoomID, ThreadID: staged.ThreadID, ThreadScope: staged.ThreadScope,
		}
		if mention {
			cmd.Mention, _ = mentionedAnswerTarget(meta, staged.ReplyText)
		}
		outcome, err := sender.SendMarkdownReplyConfirmed(replyContext(ctx), cmd)
		confirmed := outcome == irisreply.DeliveryFresh || outcome == irisreply.DeliveryDuplicate
		if err == nil && confirmed {
			s.metrics.ObserveBotAnswerReply()
		} else {
			s.metrics.ObserveBotReplyFailure()
		}
		return mapDeliveryOutcome(outcome), err == nil
	}
	// usage/outbox 경로는 handoff_completed를 증명할 수 없는 legacy sender로
	// 성공을 추정하지 않는다. 일반 command는 기존 sendAnswer 경로를 계속 사용한다.
	s.metrics.ObserveBotReplyFailure()
	return contracts.DeliveryUnknown, false
}

func mapDeliveryOutcome(outcome irisreply.DeliveryOutcome) contracts.DeliveryOutcome {
	switch outcome {
	case irisreply.DeliveryFresh:
		return contracts.DeliveryFresh
	case irisreply.DeliveryDuplicate:
		return contracts.DeliveryDuplicate
	case irisreply.DeliveryConflict:
		return contracts.DeliveryConflict
	default:
		return contracts.DeliveryUnknown
	}
}

func replyClientRequestID(meta *types.MessageContext, kind, payload string) string {
	if meta == nil {
		return ""
	}

	seed := replyDedupSeed(meta)
	if seed == "" {
		return ""
	}

	parts := []string{
		"chatbotgo",
		stringutil.TruncatedLogHash(seed),
		strings.TrimSpace(kind),
		stringutil.TruncatedLogHash(payload),
	}

	return strings.Join(parts, ":")
}

func replyDedupSeed(meta *types.MessageContext) string {
	if canonicalMessageID := strings.TrimSpace(meta.CanonicalMessageID); canonicalMessageID != "" {
		return "canonical\x1f" + canonicalMessageID
	}

	roomID := strings.TrimSpace(meta.RoomID)
	if roomID == "" {
		return ""
	}

	if chatLogID := strings.TrimSpace(meta.ChatLogID); chatLogID != "" {
		return strings.Join([]string{"chatlog", roomID, chatLogID}, "\x1f")
	}

	return strings.Join([]string{
		"fb",
		roomID,
		strings.TrimSpace(meta.UserID),
		strings.TrimSpace(meta.ThreadID),
		strconv.Itoa(meta.ThreadScope),
	}, "\x1f")
}

func (s *Service) sendAnswer(ctx context.Context, meta *types.MessageContext, answer string, mention bool) bool {
	return s.applyReplyPolicy(sendGeneratedAnswer(ctx, s, meta, answer, mention), meta, replyPolicy{
		failureLog: "send_answer_failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotAnswerReply()
		},
		observeFailure: func(metrics botMetrics) {
			metrics.ObserveBotReplyFailure()
		},
	})
}

func sendGeneratedAnswer(ctx context.Context, s *Service, meta *types.MessageContext, answer string, mention bool) error {
	clientRequestID := generatedAnswerClientRequestID(meta, answer)
	target, _ := mentionedAnswerTarget(meta, answer)
	if !mention {
		target = nil
	}

	if s.markdownReplier == nil {
		cmd := replyCommand(meta, answer)

		cmd.ClientRequestID = clientRequestID
		cmd.Mention = target

		if err := s.irisClient.SendReply(replyContext(ctx), cmd); err != nil {
			return fmt.Errorf("send generated iris reply: %w", err)
		}

		return nil
	}

	cmd := types.MarkdownReplyCommand{Markdown: answer, ClientRequestID: clientRequestID, Mention: target}

	if meta != nil {
		cmd.RoomID = meta.RoomID
		cmd.ThreadID, cmd.ThreadScope = meta.OutboundThread()
	}

	if err := s.markdownReplier.SendMarkdownReply(replyContext(ctx), cmd); err != nil {
		return fmt.Errorf("send generated iris markdown reply: %w", err)
	}

	return nil
}

func generatedAnswerClientRequestID(meta *types.MessageContext, payload string) string {
	if meta == nil {
		return ""
	}

	if canonical := strings.TrimSpace(meta.CanonicalMessageID); canonical != "" {
		return strings.Join([]string{"chatbotgo", stringutil.TruncatedLogHash(canonical), "answer"}, ":")
	}

	return replyClientRequestID(meta, "answer", payload)
}

func (s *Service) renderAnswerOutput(answer string) string {
	if s == nil || s.answerRenderer == nil {
		return answer
	}

	return s.answerRenderer(answer)
}

func (s *Service) handleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	var blocked *promptguard.BlockedError

	if errors.As(err, &blocked) {
		s.metrics.ObserveBotSafetyBlocked()
		s.metrics.ObserveGuardBlock()
		logGuardBlock(s.logger, meta, blocked)

		if shouldAttributeGuardBlockToUser(blocked) {
			s.escalationCtl.recordViolation(ctx, meta)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.safety_blocked"), replyPolicy{failureLog: "send_safety_block_message_failed"})

		return
	}

	s.metrics.ObserveBotTemplateFailure()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.template_failed"), replyPolicy{failureLog: "send_guard_failure_message_failed"})
}

func shouldAttributeGuardBlockToUser(blocked *promptguard.BlockedError) bool {
	if blocked == nil || blocked.Decision != promptguard.DecisionBlock || blocked.Source != string(promptguard.SourceUserPrompt) {
		return false
	}

	return len(blocked.Families) > 0
}

func logGuardBlock(logger *slog.Logger, meta *types.MessageContext, blocked *promptguard.BlockedError) {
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
		slog.String("source", source),
		slog.Float64("score", blocked.Score),
		slog.Float64("threshold", blocked.Threshold),
		slog.Any("families", blocked.Families),
		slog.Any("rules", blocked.Rules),
	)
}

func (s *Service) sendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy replyPolicy) bool {
	return s.applyReplyPolicy(s.sendReply(ctx, meta, message), meta, policy)
}

func (s *Service) sendMarkdownReplyWithPolicy(ctx context.Context, meta *types.MessageContext, markdown string, policy replyPolicy) bool {
	return s.applyReplyPolicy(s.sendMarkdownReply(ctx, meta, markdown), meta, policy)
}

func (s *Service) applyReplyPolicy(err error, meta *types.MessageContext, policy replyPolicy) bool {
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

func (s *Service) sendReply(ctx context.Context, meta *types.MessageContext, message string) error {
	replyCtx := replyContext(ctx)
	if err := s.irisClient.SendReply(replyCtx, replyCommand(meta, message)); err != nil {
		return fmt.Errorf("send iris reply: %w", err)
	}

	return nil
}

func (s *Service) sendMarkdownReply(ctx context.Context, meta *types.MessageContext, markdown string) error {
	if s.markdownReplier == nil {
		if err := s.sendReply(ctx, meta, markdown); err != nil {
			return fmt.Errorf("send markdown reply fallback: %w", err)
		}

		return nil
	}

	replyCtx := replyContext(ctx)
	cmd := types.MarkdownReplyCommand{Markdown: markdown}

	if meta != nil {
		cmd.RoomID = meta.RoomID
		cmd.ClientRequestID = replyClientRequestID(meta, "markdown", markdown)
		cmd.ThreadID, cmd.ThreadScope = meta.OutboundThread()
	}

	if err := s.markdownReplier.SendMarkdownReply(replyCtx, cmd); err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	return nil
}

func replyContext(ctx context.Context) context.Context {
	if ctx == nil {
		return context.Background()
	}

	return ctx
}
