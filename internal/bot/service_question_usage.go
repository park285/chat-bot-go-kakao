//nolint:wsl_v5,nlreturn // 짧은 DB adapter 단계의 조기 반환을 일관되게 유지한다.
package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func recordQuestionUsage(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if s == nil || s.questionStatus.usage == nil || meta == nil {
		return true
	}

	tokens, err := usage.CanonicalTokens(int64(tokenUsage.TotalTokens), int64(tokenUsage.InputTokens), int64(tokenUsage.OutputTokens))
	if err != nil {
		logUsageFailure(s, meta, err)

		return false
	}

	if tokens == 0 {
		return true
	}

	messageID := strings.TrimSpace(meta.CanonicalMessageID)
	if messageID == "" {
		return true
	}

	timeout := s.questionStatus.writeTimeout
	if timeout <= 0 {
		timeout = s.questionStatus.lookupTimeout
	}
	writeCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), timeout)

	if ledger, ok := s.questionStatus.usage.(questionUsageLedger); ok {
		_, err = ledger.Reserve(writeCtx, messageID, meta.UserID, tokens)
	} else {
		err = s.questionStatus.usage.Record(writeCtx, messageID, meta.UserID, tokens)
	}

	cancel()

	if err != nil {
		logUsageFailure(s, meta, err)

		return false
	}

	return true
}

func finalizeQuestionUsage(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage, preserve bool) bool {
	if s == nil || s.questionStatus.usage == nil || meta == nil {
		return true
	}
	tokens, err := usage.CanonicalTokens(int64(tokenUsage.TotalTokens), int64(tokenUsage.InputTokens), int64(tokenUsage.OutputTokens))
	if err != nil || tokens <= 0 || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return err == nil
	}
	timeout := s.questionStatus.writeTimeout
	if timeout <= 0 {
		timeout = s.questionStatus.lookupTimeout
	}
	ctx, cancel := context.WithTimeout(context.WithoutCancel(ctx), timeout)
	defer cancel()
	ledger, ok := s.questionStatus.usage.(questionUsageLedger)
	if !ok {
		return true
	}
	if err := ledger.Finalize(ctx, meta.CanonicalMessageID, tokens, preserve); err != nil {
		logUsageFailure(s, meta, err)
		return false
	}
	return true
}

func logUsageFailure(s *Service, meta *types.MessageContext, err error) {
	if s.logger != nil {
		s.logger.Error("question_usage_record_failed",
			slog.Any("error", err),
			slog.String("user_id", meta.UserID),
			slog.String("canonical_message_id", meta.CanonicalMessageID),
		)
	}
}

func loadQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) (usage.StagedReply, bool, error) {
	if s == nil || meta == nil || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return usage.StagedReply{}, false, nil
	}
	outbox, ok := s.questionStatus.usage.(questionReplyOutbox)
	if !ok {
		return usage.StagedReply{}, false, nil
	}
	readCtx, cancel := questionUsageWriteContext(ctx, s)
	defer cancel()
	if guard, guarded := s.questionStatus.usage.(questionReplySessionGuard); guarded {
		if err := guard.CheckSessionReplyAllowed(readCtx, meta.ActiveSessionID); err != nil {
			logUsageFailure(s, meta, err)

			return usage.StagedReply{}, false, fmt.Errorf("guard question reply session: %w", err)
		}
	}
	staged, found, err := outbox.LoadReply(readCtx, meta.CanonicalMessageID)
	if err != nil {
		logUsageFailure(s, meta, err)
		return usage.StagedReply{}, false, fmt.Errorf("load exact question reply: %w", err)
	}
	return staged, found, nil
}

func stageQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext, staged usage.StagedReply) (usage.StagedReply, error) {
	if s == nil || meta == nil {
		return staged, nil
	}
	if strings.TrimSpace(meta.CanonicalMessageID) == "" || strings.TrimSpace(meta.UserID) == "" || strings.TrimSpace(meta.RoomID) == "" {
		return staged, nil
	}
	staged.CanonicalMessageID = meta.CanonicalMessageID
	staged.UserID = meta.UserID
	staged.RoomID = meta.RoomID
	staged.ThreadID, staged.ThreadScope = meta.OutboundThread()
	if staged.Artifact != nil {
		staged.ClientRequestID = generatedArtifactClientRequestID(meta, staged.Artifact)
	} else {
		staged.ClientRequestID = generatedAnswerClientRequestID(meta, staged.ReplyText)
	}
	staged.ActiveSessionID = meta.ActiveSessionID
	staged.SessionThreadID = meta.SessionThreadKey()
	outbox, ok := s.questionStatus.usage.(questionReplyOutbox)
	if !ok {
		tokenUsage := cliproxy.TokenUsage{InputTokens: staged.InputTokens, OutputTokens: staged.OutputTokens, TotalTokens: staged.TotalTokens, CachedInput: staged.CachedInput, ReasoningOutput: staged.ReasoningOutput}
		if !recordQuestionUsage(ctx, s, meta, tokenUsage) {
			return usage.StagedReply{}, errors.New("record question usage")
		}
		return staged, nil
	}
	writeCtx, cancel := questionUsageWriteContext(ctx, s)
	defer cancel()
	result, err := outbox.StageReply(writeCtx, staged)
	if err != nil {
		// thread binding permanent 실패는 HandleQuestionReplyError가 sqlstate와 함께
		// 분류 로그를 남기므로 여기서 중복 방출하지 않는다.
		if !session.IsThreadBindingPermanentError(err) {
			logUsageFailure(s, meta, err)
		}
		return usage.StagedReply{}, fmt.Errorf("stage exact question reply: %w", err)
	}
	return result, nil
}

func markQuestionReplyDelivered(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if s == nil || meta == nil {
		return true
	}
	if outbox, ok := s.questionStatus.usage.(questionReplyOutbox); ok {
		writeCtx, cancel := questionUsageWriteContext(ctx, s)
		defer cancel()
		if err := outbox.MarkReplyDelivered(writeCtx, meta.CanonicalMessageID); err != nil {
			logUsageFailure(s, meta, err)
			return false
		}
		return true
	}
	return finalizeQuestionUsage(ctx, s, meta, tokenUsage, false)
}

func clearQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) bool {
	if s == nil || meta == nil {
		return true
	}
	outbox, ok := s.questionStatus.usage.(questionReplyOutbox)
	if !ok {
		return true
	}
	writeCtx, cancel := questionUsageWriteContext(ctx, s)
	defer cancel()
	if err := outbox.ClearReply(writeCtx, meta.CanonicalMessageID); err != nil {
		logUsageFailure(s, meta, err)
		return false
	}
	return true
}

func blockQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) bool {
	if s == nil || meta == nil {
		return false
	}
	outbox, ok := s.questionStatus.usage.(questionReplyOutbox)
	if !ok {
		return false
	}
	writeCtx, cancel := questionUsageWriteContext(ctx, s)
	defer cancel()
	if err := outbox.BlockReply(writeCtx, meta.CanonicalMessageID); err != nil {
		logUsageFailure(s, meta, err)
		return false
	}
	if s.logger != nil {
		s.logger.Error("question_reply_delivery_conflict",
			slog.String("canonical_message_id", meta.CanonicalMessageID),
			slog.String("user_id", meta.UserID))
	}

	return true
}

func questionUsageWriteContext(ctx context.Context, s *Service) (context.Context, context.CancelFunc) {
	timeout := s.questionStatus.writeTimeout
	if timeout <= 0 {
		timeout = s.questionStatus.lookupTimeout
	}
	return context.WithTimeout(context.WithoutCancel(ctx), timeout)
}
