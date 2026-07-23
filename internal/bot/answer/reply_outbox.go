package answer

import (
	"context"
	"errors"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

var ErrArtifactPersistenceRequired = errors.New("generated artifact requires a durable reply outbox")

//nolint:nestif,wsl_v5,nlreturn // 전달 상태별 fail-closed 전이를 한곳에서 조율한다.
func (s Controller) deliverStagedQuestionReply(ctx context.Context, meta *messageContext, promptText string, commandKind parse.CommandKind, staged StagedReply) {
	if !staged.Persisted {
		if staged.Artifact != nil {
			s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, ErrArtifactPersistenceRequired)

			return
		}

		if !s.sendAnswerAndLog(ctx, meta, commandKind, staged.ReplyText) {
			return
		}
		_ = s.finalizeAnswer(ctx, meta, promptText, staged.StorageText, staged.Usage, staged.Model)
		return
	}
	if staged.Finalized || staged.Canceled {
		if err := s.cleanupStagedAnswerMarker(ctx, staged); err != nil {
			s.reportSessionMarkerCleanupFailure(ctx, err)
		}

		return
	}
	if staged.Blocked {
		s.Deps.Runtime.ReportQuestionDeliveryConflict(ctx, meta)
		return
	}

	if !staged.Delivered {
		mention := shouldMentionGeneratedAnswer(commandKind)
		if shouldSendSeparateResponseMention(mention, staged.Artifact != nil) {
			s.Deps.Runtime.SendResponseMention(ctx, meta, "send_answer_mention_failed")
		}
		delivery, sent := s.Deps.Runtime.SendAnswerConfirmed(ctx, meta, staged, mention)
		if !sent || delivery == DeliveryUnknown {
			s.Deps.Runtime.ReportQuestionUsageFailure(ctx)
			return
		}
		if delivery == DeliveryConflict {
			s.Deps.Runtime.ReportQuestionDeliveryConflict(ctx, meta)
			return
		}
		if !s.Deps.Runtime.MarkQuestionReplyDelivered(ctx, meta, staged.Usage) {
			s.Deps.Runtime.ReportQuestionUsageFailure(ctx)
			return
		}
	}

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "reply_sent", nil)
	if !s.finalizeStagedAnswer(ctx, staged, promptText) {
		s.Deps.Runtime.ReportQuestionUsageFailure(ctx)
		return
	}
	if !s.Deps.Runtime.ClearQuestionReply(ctx, meta) {
		// outbox는 exact payload를 지우지 않고 finalized tombstone으로 전이한다.
		// ambiguous commit도 다음 retry에서 terminal 상태를 읽어 side effect를 건너뛴다.
		s.Deps.Runtime.ReportQuestionUsageFailure(ctx)

		return
	}

	if err := s.cleanupStagedAnswerMarker(ctx, staged); err != nil {
		s.reportSessionMarkerCleanupFailure(ctx, err)
	}
}

func shouldSendSeparateResponseMention(mention, artifact bool) bool {
	return mention && artifact
}

func (s Controller) reportSessionMarkerCleanupFailure(ctx context.Context, err error) {
	if s.Deps.Logger != nil {
		s.Deps.Logger.Warn("session_idempotency_cleanup_failed", slog.Any("error", err))
	}

	s.Deps.Runtime.ReportQuestionUsageFailure(ctx)
}
