//nolint:wsl_v5,nlreturn // reply policy와 delivery 분기의 기존 조기 반환 형식을 유지한다.
package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/v5/iris"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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

func sendAnswerConfirmed(ctx context.Context, s *Service, meta *types.MessageContext, answer string) (contracts.DeliveryOutcome, bool) {
	return sendAnswerConfirmedWithMention(ctx, s, meta, answer, false)
}

func sendStagedAnswerConfirmed(ctx context.Context, s *Service, meta *types.MessageContext, staged contracts.StagedReply, mention bool) (contracts.DeliveryOutcome, bool) {
	if staged.Kind == contracts.StagedReplyNotice {
		return sendStagedNoticeConfirmed(ctx, s, staged)
	}

	if staged.Artifact != nil {
		return sendStagedArtifactConfirmed(ctx, s, meta, staged)
	}

	cmd := types.MarkdownReplyCommand{
		Markdown: staged.ReplyText, ClientRequestID: staged.ClientRequestID,
		RoomID: staged.RoomID, ThreadID: staged.ThreadID,
		OpenChat: types.IsOpenChatContext(meta), Plaintext: !staged.RichText,
	}
	if mention {
		cmd.Mention, _ = mentionedAnswerTarget(meta, staged.ReplyText)
	}
	outcome, err := s.markdownReplier.SendMarkdownReplyConfirmed(ctx, cmd)
	confirmed := outcome == irisreply.DeliveryFresh || outcome == irisreply.DeliveryDuplicate
	if err == nil && confirmed {
		s.metrics.ObserveBotAnswerReply()
		return mapDeliveryOutcome(outcome), true
	}

	s.metrics.ObserveBotReplyFailure()
	if s.logger != nil {
		// HTTP 오류 본문에는 사용자 입력이 섞일 수 있어 상태와 검증된 코드만 기록한다.
		statusCode := 0
		if httpErr, ok := errors.AsType[*iris.HTTPError](err); ok && httpErr != nil {
			statusCode = httpErr.StatusCode
		}
		s.logger.Error("send_answer_failed",
			slog.String("room", staged.RoomID),
			slog.String("client_request_id", staged.ClientRequestID),
			slog.String("delivery_outcome", outcome.String()),
			slog.Int("http_status", statusCode),
			slog.String("iris_error_code", iris.HTTPErrorCode(err)),
		)
	}
	return mapDeliveryOutcome(outcome), false
}

func sendStagedNoticeConfirmed(ctx context.Context, s *Service, staged contracts.StagedReply) (contracts.DeliveryOutcome, bool) {
	command := types.ReplyCommand{
		RoomID: staged.RoomID, Message: staged.ReplyText, ClientRequestID: staged.ClientRequestID,
		ThreadID: staged.ThreadID,
	}
	outcome, err := s.irisClient.SendReplyConfirmed(ctx, command)
	confirmed := outcome == irisreply.DeliveryFresh || outcome == irisreply.DeliveryDuplicate
	if err == nil && confirmed {
		return mapDeliveryOutcome(outcome), true
	}

	if s.logger != nil {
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
	}

	return mapDeliveryOutcome(outcome), false
}

func mapDeliveryOutcome(outcome irisreply.DeliveryOutcome) contracts.DeliveryOutcome {
	switch outcome {
	case irisreply.DeliveryFresh:
		return contracts.DeliveryFresh
	case irisreply.DeliveryDuplicate:
		return contracts.DeliveryDuplicate
	case irisreply.DeliveryConflict:
		return contracts.DeliveryConflict
	case irisreply.DeliveryUnknown:
		return contracts.DeliveryUnknown
	}

	return contracts.DeliveryUnknown
}

func (s *Service) sendAnswer(ctx context.Context, meta *types.MessageContext, answer string, mention bool) bool {
	_, delivered := sendAnswerConfirmedWithMention(ctx, s, meta, answer, mention)

	return delivered
}

func sendAnswerConfirmedWithMention(ctx context.Context, s *Service, meta *types.MessageContext, answer string, mention bool) (contracts.DeliveryOutcome, bool) {
	staged := contracts.StagedReply{
		ReplyText: answer, ClientRequestID: irisreply.AnswerClientRequestID(meta), RichText: types.IsOpenChatContext(meta),
	}
	if meta != nil {
		staged.RoomID = meta.RoomID
		staged.ThreadID, _ = meta.OutboundThread()
	}

	return sendStagedAnswerConfirmed(ctx, s, meta, staged, mention)
}

func (s *Service) renderAnswerOutput(answer string) string {
	if s == nil || s.answerRenderer == nil {
		return answer
	}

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

// ownQuestionCausedGuardBlock은 스레드 원문을 자동으로 합친 질문이 차단됐을 때 질문자 본인 질문만 다시 검사한다.
// 스레드 원문은 질문자가 고르지 않은 다른 사람의 글일 수 있으므로, 본인 질문만으로도 차단될 때에만 위반을
// 질문자에게 귀속한다. 원문 작성자는 payload에 없어서 자기 글을 스레드 root로 둔 경우도 귀속하지 않지만, 합친 질문은
// 그대로 차단된다.
func (s *Service) ownQuestionCausedGuardBlock(meta *types.MessageContext) bool {
	if meta == nil || !meta.ThreadQuotePrompt {
		return true
	}

	if s.guard == nil {
		return false
	}

	_, err := s.guard.Check(promptguard.CheckRequest{
		Text: meta.OwnQuestionPrompt, Source: promptguard.SourceUserPrompt, Enforcement: promptguard.EnforcementInteractive,
	})
	blocked, ok := errors.AsType[*promptguard.BlockedError](err)

	return ok && shouldAttributeGuardBlockToUser(blocked)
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
		slog.String("user_id", privacylog.Ref(meta.UserID)),
		slog.String("source", source),
		slog.Float64("score", blocked.Score),
		slog.Float64("threshold", blocked.Threshold),
		slog.Any("families", blocked.Families),
		slog.Any("rules", blocked.Rules),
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

	if s.logger == nil {
		return false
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
