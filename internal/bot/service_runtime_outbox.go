package bot

import (
	"context"
	"errors"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type sessionThreadBindingMetrics interface {
	ObserveSessionThreadBindingFailure(code string)
}

func (r serviceRuntime) ReportQuestionUsageFailure(ctx context.Context) {
	reportQuestionProcessingFailure(ctx, r.Service)
}

func (r serviceRuntime) HandleQuestionReplyError(ctx context.Context, meta *types.MessageContext, err error) {
	if session.IsThreadBindingPermanentError(err) {
		r.reportThreadBindingPermanentFailure(meta, err)

		_ = r.sendReplyWithPolicy(ctx, meta, r.messages.Get("bot.errors.generation_failed"), types.ReplyPolicy{
			FailureLog: "send_thread_binding_failure_message_failed",
		})
		if r.questionStatus.ReportPermanent != nil {
			r.questionStatus.ReportPermanent(ctx)

			return
		}

		webhookinbox.ReportProcessingPermanentFailure(ctx)

		return
	}

	var messageKey, failureLog string

	switch {
	case errors.Is(err, usage.ErrSessionDeletionInProgress):
		messageKey = "bot.session.errors.delete_retry_required"
		failureLog = "send_session_deletion_in_progress_message_failed"
	case errors.Is(err, usage.ErrSessionDeleted):
		messageKey = "bot.session.errors.deleted_active"
		failureLog = "send_deleted_active_session_message_failed"
	default:
		r.ReportQuestionUsageFailure(ctx)

		return
	}

	if !r.sendReplyWithPolicy(ctx, meta, r.messages.Get(messageKey), types.ReplyPolicy{FailureLog: failureLog}) {
		r.ReportQuestionUsageFailure(ctx)

		return
	}

	if r.questionStatus.ReportPermanent != nil {
		r.questionStatus.ReportPermanent(ctx)

		return
	}

	webhookinbox.ReportProcessingPermanentFailure(ctx)
}

func (r serviceRuntime) reportThreadBindingPermanentFailure(meta *types.MessageContext, err error) {
	sqlState := session.ThreadBindingSQLState(err)

	if metrics, ok := r.metrics.(sessionThreadBindingMetrics); ok {
		metrics.ObserveSessionThreadBindingFailure(sqlState)
	}

	if r.logger != nil {
		r.logger.Warn("question_thread_binding_permanent_failure",
			slog.Any("error", err),
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("sqlstate", sqlState),
		)
	}
}

func (r serviceRuntime) ReportQuestionDeliveryConflict(ctx context.Context, meta *types.MessageContext) {
	if blockQuestionReply(ctx, r.Service, meta) {
		webhookinbox.ReportProcessingPermanentFailure(ctx)

		return
	}

	reportQuestionProcessingFailure(ctx, r.Service)
}

func (r serviceRuntime) LoadQuestionReply(ctx context.Context, meta *types.MessageContext) (contracts.StagedReply, bool, error) {
	staged, found, err := loadQuestionReply(ctx, r.Service, meta)

	return stagedReplyToAnswer(staged), found, err
}

func (r serviceRuntime) StageQuestionReply(ctx context.Context, meta *types.MessageContext, staged contracts.StagedReply) (contracts.StagedReply, error) {
	result, err := stageQuestionReply(ctx, r.Service, meta, usage.StagedReply{
		ReplyText: staged.ReplyText, StorageText: staged.StorageText, Artifact: staged.Artifact.Clone(),
		InputTokens: staged.Usage.InputTokens, OutputTokens: staged.Usage.OutputTokens, TotalTokens: staged.Usage.TotalTokens,
		CachedInput: staged.Usage.CachedInput, ReasoningOutput: staged.Usage.ReasoningOutput, Model: staged.Model,
		Kind:     usage.StagedReplyKind(staged.Kind),
		RichText: staged.Kind != contracts.StagedReplyNotice && types.IsOpenChatContext(meta),
	})
	if err == nil && result.Canceled && result.ActiveSessionID != "" {
		err = usage.ErrSessionDeleted
	}

	return stagedReplyToAnswer(result), err
}

func stagedReplyToAnswer(staged usage.StagedReply) contracts.StagedReply {
	return contracts.StagedReply{
		CanonicalMessageID: staged.CanonicalMessageID,
		ReplyText:          staged.ReplyText, StorageText: staged.StorageText, Artifact: staged.Artifact.Clone(),
		UserID: staged.UserID, RoomID: staged.RoomID, ThreadID: staged.ThreadID, ClientRequestID: staged.ClientRequestID,
		ActiveSessionID: staged.ActiveSessionID, SessionThreadID: staged.SessionThreadID,
		Kind: contracts.StagedReplyKind(staged.Kind), RichText: staged.RichText,
		Usage: ai.TokenUsage{InputTokens: staged.InputTokens, OutputTokens: staged.OutputTokens, TotalTokens: staged.TotalTokens, CachedInput: staged.CachedInput, ReasoningOutput: staged.ReasoningOutput},
		Model: staged.Model, Delivered: staged.Delivered, Blocked: staged.Blocked,
		Finalized: staged.Finalized, Canceled: staged.Canceled, Persisted: staged.Persisted,
	}
}

func (r serviceRuntime) MarkQuestionReplyDelivered(ctx context.Context, meta *types.MessageContext) bool {
	return markQuestionReplyDelivered(ctx, r.Service, meta)
}

func (r serviceRuntime) ClearQuestionReply(ctx context.Context, meta *types.MessageContext) bool {
	return clearQuestionReply(ctx, r.Service, meta)
}

func (r serviceRuntime) SendAnswerConfirmed(ctx context.Context, meta *types.MessageContext, staged contracts.StagedReply, mention bool) (contracts.DeliveryOutcome, bool) {
	return sendStagedAnswerConfirmed(ctx, r.Service, meta, staged, mention)
}
