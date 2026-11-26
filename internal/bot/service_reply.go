//nolint:wsl_v5,nlreturn // reply policy와 delivery 분기의 기존 조기 반환 형식을 유지한다.
package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/v6/iris"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func replyCommand(meta *types.MessageContext, message string) types.ReplyCommand {
	if meta == nil {
		return types.ReplyCommand{Message: message}
	}

	threadID, _ := meta.OutboundThread()

	return types.ReplyCommand{
		RoomID:          meta.RoomID,
		Message:         message,
		ClientRequestID: irisreply.ClientRequestID(meta, "reply", 0),
		ThreadID:        threadID,
	}
}

func sendStagedAnswerConfirmed(ctx context.Context, s *Service, meta *types.MessageContext, staged usage.StagedReply, mention bool) (botanswer.DeliveryOutcome, bool) {
	if staged.Kind == usage.StagedReplyNotice {
		return sendStagedNoticeConfirmed(ctx, s, staged)
	}

	if staged.Artifact != nil {
		return sendStagedArtifactConfirmed(ctx, s, meta, staged)
	}

	parts := splitReplyText(staged.ReplyText, maxReplyPartRunes)
	fresh := false
	for index, part := range parts {
		cmd := types.MarkdownReplyCommand{
			Markdown: part, ClientRequestID: answerPartClientRequestID(staged, len(parts), index),
			RoomID: staged.RoomID, ThreadID: staged.ThreadID,
			OpenChat: types.IsOpenChatContext(meta), Plaintext: !staged.RichText,
		}
		if mention && index == 0 {
			cmd.Mention, _ = mentionedAnswerTarget(meta, part)
		}
		if cmd.ClientRequestID == "" {
			return reportAnswerFailure(s, staged, cmd.ClientRequestID, irisreply.DeliveryUnknown, errReplyPartIdentityRequired)
		}
		outcome, err := s.markdownReplier.SendMarkdownReplyConfirmed(ctx, cmd)
		if err != nil || (outcome != irisreply.DeliveryFresh && outcome != irisreply.DeliveryDuplicate) {
			return reportAnswerFailure(s, staged, cmd.ClientRequestID, outcome, err)
		}
		fresh = fresh || outcome == irisreply.DeliveryFresh
	}

	s.metrics.ObserveBotAnswerReply()
	if fresh {
		return botanswer.DeliveryFresh, true
	}
	return botanswer.DeliveryDuplicate, true
}

var errReplyPartIdentityRequired = errors.New("reply part client request id requires a canonical message id")

func answerPartClientRequestID(staged usage.StagedReply, total, index int) string {
	if total == 1 {
		return staged.ClientRequestID
	}

	return irisreply.ClientRequestID(&types.MessageContext{CanonicalMessageID: staged.CanonicalMessageID}, "answer-part", index)
}

func reportAnswerFailure(s *Service, staged usage.StagedReply, clientRequestID string, outcome irisreply.DeliveryOutcome, err error) (botanswer.DeliveryOutcome, bool) {
	s.metrics.ObserveBotReplyFailure()
	statusCode := 0
	if httpErr, ok := errors.AsType[*iris.HTTPError](err); ok && httpErr != nil {
		statusCode = httpErr.StatusCode
	}
	s.logger.Error("send_answer_failed",
		slog.String("room", staged.RoomID),
		slog.String("client_request_id", clientRequestID),
		slog.String("delivery_outcome", outcome.String()),
		slog.Int("http_status", statusCode),
		slog.String("iris_error_code", iris.HTTPErrorCode(err)),
	)
	return mapDeliveryOutcome(outcome), false
}

func sendStagedNoticeConfirmed(ctx context.Context, s *Service, staged usage.StagedReply) (botanswer.DeliveryOutcome, bool) {
	command := types.ReplyCommand{
		RoomID: staged.RoomID, Message: staged.ReplyText, ClientRequestID: staged.ClientRequestID,
		ThreadID: staged.ThreadID,
	}
	outcome, err := s.irisClient.SendReplyConfirmed(ctx, command)
	confirmed := outcome == irisreply.DeliveryFresh || outcome == irisreply.DeliveryDuplicate
	if err == nil && confirmed {
		return mapDeliveryOutcome(outcome), true
	}

	statusCode := 0
	if httpErr, ok := errors.AsType[*iris.HTTPError](err); ok && httpErr != nil {
		statusCode = httpErr.StatusCode
	}
	s.logger.Error("send_question_notice_failed",
		slog.String("room", staged.RoomID),
		slog.String("client_request_id", staged.ClientRequestID),
		slog.String("delivery_outcome", outcome.String()),
		slog.Int("http_status", statusCode),
		slog.String("iris_error_code", iris.HTTPErrorCode(err)),
	)

	return mapDeliveryOutcome(outcome), false
}

func mapDeliveryOutcome(outcome irisreply.DeliveryOutcome) botanswer.DeliveryOutcome {
	switch outcome {
	case irisreply.DeliveryFresh:
		return botanswer.DeliveryFresh
	case irisreply.DeliveryDuplicate:
		return botanswer.DeliveryDuplicate
	case irisreply.DeliveryConflict:
		return botanswer.DeliveryConflict
	case irisreply.DeliveryUnknown:
		return botanswer.DeliveryUnknown
	}

	return botanswer.DeliveryUnknown
}

func (s *Service) renderAnswerOutput(answer string) string {
	return s.answerRenderer(answer)
}

func (s *Service) handleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	if blocked, ok := errors.AsType[*promptguard.BlockedError](err); ok {
		s.metrics.ObserveBotSafetyBlocked()
		s.metrics.ObserveGuardBlock()
		logGuardBlock(s.logger, meta, blocked)

		if shouldAttributeGuardBlockToUser(blocked) && s.ownQuestionCausedGuardBlock(meta) {
			s.escalationCtl.recordViolation(ctx, meta)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.safety_blocked"), types.ReplyPolicy{FailureLog: "send_safety_block_message_failed"})

		return
	}

	s.metrics.ObserveBotTemplateFailure()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.template_failed"), types.ReplyPolicy{FailureLog: "send_guard_failure_message_failed"})
}

func shouldAttributeGuardBlockToUser(blocked *promptguard.BlockedError) bool {
	if blocked == nil || blocked.Decision != promptguard.DecisionBlock {
		return false
	}

	source := promptguard.Source(blocked.Source)

	return len(blocked.Families) > 0 && (source == promptguard.SourceUserPrompt || source == promptguard.SourceImagePrompt)
}

func (s *Service) ownQuestionCausedGuardBlock(meta *types.MessageContext) bool {
	if meta == nil || !meta.ThreadQuotePrompt {
		return true
	}

	_, err := s.guard.Check(promptguard.CheckRequest{
		Text: meta.OwnQuestionPrompt, Source: promptguard.SourceUserPrompt, Enforcement: promptguard.EnforcementInteractive,
	})
	blocked, ok := errors.AsType[*promptguard.BlockedError](err)

	return ok && shouldAttributeGuardBlockToUser(blocked)
}

func logGuardBlock(logger *slog.Logger, meta *types.MessageContext, blocked *promptguard.BlockedError) {
	if blocked == nil {
		return
	}

	source := blocked.Source
	if source == "" {
		source = "unknown"
	}

	logger.Warn("guard_block_detected",
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
		slog.String("source", source),
		slog.Float64("score", blocked.Score),
		slog.Float64("threshold", blocked.Threshold),
		slog.GroupAttrs("families", slog.Int("count", len(blocked.Families))),
		slog.GroupAttrs("rules", slog.Int("count", len(blocked.Rules))),
	)
}

func (s *Service) sendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
	return s.applyReplyPolicy(s.sendReply(ctx, meta, message, policy.RequestPhase), meta, policy)
}

func (s *Service) sendMarkdownReplyWithPolicy(ctx context.Context, meta *types.MessageContext, markdown string, policy types.ReplyPolicy) {
	s.applyReplyPolicy(s.sendMarkdownReply(ctx, meta, markdown), meta, policy)
}

func (s *Service) applyReplyPolicy(err error, meta *types.MessageContext, policy types.ReplyPolicy) bool {
	if err == nil {
		if policy.ObserveSuccess != nil {
			policy.ObserveSuccess(s.metrics)
		}

		return true
	}

	if policy.ObserveFailure != nil {
		policy.ObserveFailure(s.metrics)
	}

	failureLog := policy.FailureLog
	if failureLog == "" {
		failureLog = "send_reply_failed"
	}

	s.logger.Error(failureLog, slog.Any("error", err), slog.String("room", meta.RoomID))

	return false
}

func (s *Service) sendReply(ctx context.Context, meta *types.MessageContext, message, phase string) error {
	command := replyCommand(meta, message)
	if phase != "" {
		command.ClientRequestID = irisreply.ClientRequestID(meta, phase, 0)
	}
	outcome, err := s.irisClient.SendReplyConfirmed(ctx, command)
	if err != nil {
		return fmt.Errorf("send iris reply: %w", err)
	}

	if err := outcome.RequireConfirmation(); err != nil {
		return fmt.Errorf("confirm reply delivery: %w", err)
	}

	return nil
}

func (s *Service) sendMarkdownReply(ctx context.Context, meta *types.MessageContext, markdown string) error {
	cmd := types.MarkdownReplyCommand{Markdown: markdown, Plaintext: !types.IsOpenChatContext(meta)}

	if meta != nil {
		cmd.RoomID = meta.RoomID
		cmd.ClientRequestID = irisreply.ClientRequestID(meta, "markdown", 0)
		cmd.ThreadID, _ = meta.OutboundThread()
		cmd.OpenChat = types.IsOpenChatContext(meta)
	}

	outcome, err := s.markdownReplier.SendMarkdownReplyConfirmed(ctx, cmd)
	if err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	if err := outcome.RequireConfirmation(); err != nil {
		return fmt.Errorf("confirm markdown reply delivery: %w", err)
	}

	return nil
}
