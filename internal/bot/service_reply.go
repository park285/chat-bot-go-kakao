//nolint:wsl_v5,nlreturn // reply policy와 delivery 분기의 기존 조기 반환 형식을 유지한다.
package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/v2/iris"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	stringutil "github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const answerReplyKind = "answer"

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
	return sendAnswerConfirmedWithMention(ctx, s, meta, answer, false)
}

func sendStagedAnswerConfirmed(ctx context.Context, s *Service, meta *types.MessageContext, staged contracts.StagedReply, mention bool) (contracts.DeliveryOutcome, bool) {
	if staged.Kind == contracts.StagedReplyNotice {
		return sendStagedNoticeConfirmed(ctx, s, staged)
	}

	if staged.Artifact != nil {
		return sendStagedArtifactConfirmed(ctx, s, staged)
	}

	cmd := types.MarkdownReplyCommand{
		Markdown: staged.ReplyText, ClientRequestID: staged.ClientRequestID,
		RoomID: staged.RoomID, ThreadID: staged.ThreadID, ThreadScope: staged.ThreadScope,
		OpenChat: isOpenChatContext(meta),
	}
	if mention {
		cmd.Mention, _ = mentionedAnswerTarget(meta, staged.ReplyText)
	}
	outcome, err := s.markdownReplier.SendMarkdownReplyConfirmed(replyContext(ctx), cmd)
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
		ThreadID: staged.ThreadID, ThreadScope: staged.ThreadScope,
	}
	outcome, err := s.irisClient.SendReplyConfirmed(replyContext(ctx), command)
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
	_, delivered := sendAnswerConfirmedWithMention(ctx, s, meta, answer, mention)

	return delivered
}

func sendAnswerConfirmedWithMention(ctx context.Context, s *Service, meta *types.MessageContext, answer string, mention bool) (contracts.DeliveryOutcome, bool) {
	staged := contracts.StagedReply{ReplyText: answer, ClientRequestID: generatedAnswerClientRequestID(meta, answer)}
	if meta != nil {
		staged.RoomID = meta.RoomID
		staged.ThreadID, staged.ThreadScope = meta.OutboundThread()
	}

	return sendStagedAnswerConfirmed(ctx, s, meta, staged, mention)
}

func generatedAnswerClientRequestID(meta *types.MessageContext, payload string) string {
	if meta == nil {
		return ""
	}

	if canonical := strings.TrimSpace(meta.CanonicalMessageID); canonical != "" {
		return strings.Join([]string{"chatbotgo", stringutil.TruncatedLogHash(canonical), answerReplyKind}, ":")
	}

	return replyClientRequestID(meta, answerReplyKind, payload)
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

		if shouldAttributeGuardBlockToUser(blocked) {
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

func (s *Service) sendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
	return s.applyReplyPolicy(s.sendReply(ctx, meta, message), meta, policy)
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

func (s *Service) sendReply(ctx context.Context, meta *types.MessageContext, message string) error {
	replyCtx := replyContext(ctx)

	outcome, err := s.irisClient.SendReplyConfirmed(replyCtx, replyCommand(meta, message))
	if err != nil {
		return fmt.Errorf("send iris reply: %w", err)
	}

	if err := requireConfirmedDelivery(outcome); err != nil {
		return fmt.Errorf("confirm reply delivery: %w", err)
	}

	return nil
}

func (s *Service) sendMarkdownReply(ctx context.Context, meta *types.MessageContext, markdown string) error {
	replyCtx := replyContext(ctx)
	cmd := types.MarkdownReplyCommand{Markdown: markdown}

	if meta != nil {
		cmd.RoomID = meta.RoomID
		cmd.ClientRequestID = replyClientRequestID(meta, "markdown", markdown)
		cmd.ThreadID, cmd.ThreadScope = meta.OutboundThread()
		cmd.OpenChat = isOpenChatContext(meta)
	}

	outcome, err := s.markdownReplier.SendMarkdownReplyConfirmed(replyCtx, cmd)
	if err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	if err := requireConfirmedDelivery(outcome); err != nil {
		return fmt.Errorf("confirm markdown reply delivery: %w", err)
	}

	return nil
}

func requireConfirmedDelivery(outcome irisreply.DeliveryOutcome) error {
	if outcome == irisreply.DeliveryFresh || outcome == irisreply.DeliveryDuplicate {
		return nil
	}

	// DeliveryConflict는 sender가 원본 409 HTTPError를 소거한 뒤의 terminal 판정이라, 여기서
	// ErrPermanent를 다시 실어주지 않으면 mention inbox 등의 permanent 분류가 재시도로 오분류한다.
	if outcome == irisreply.DeliveryConflict {
		return fmt.Errorf("unconfirmed reply delivery outcome %d: %w", outcome, iris.ErrPermanent)
	}

	return fmt.Errorf("unconfirmed reply delivery outcome: %d", outcome)
}

func replyContext(ctx context.Context) context.Context {
	if ctx == nil {
		return context.Background()
	}

	return ctx
}
