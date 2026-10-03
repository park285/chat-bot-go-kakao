package delivery

import (
	"context"
	"errors"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/finalization"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

type Coordinator struct {
	Deps contracts.Deps
}

var (
	ErrArtifactPersistenceRequired = errors.New("generated artifact requires a durable reply outbox")
	ErrNoticePersistenceRequired   = errors.New("preparation notice requires a durable reply outbox")
)

//nolint:gocyclo,maintidx,nestif,wsl_v5,nlreturn // 전달 상태별 fail-closed 전이를 한곳에서 조율한다.
func (c Coordinator) Deliver(ctx context.Context, meta *types.MessageContext, promptText string, commandKind parse.CommandKind, staged contracts.StagedReply) {
	writer := finalization.New(c.Deps.Sessions, c.Deps.MetadataRepo, c.Deps.Metrics, c.Deps.Logger, c.Deps.SessionAppendTimeout)

	if !staged.Persisted {
		c.deliverUnpersisted(ctx, writer, meta, promptText, commandKind, staged)
		return
	}
	if staged.Finalized || staged.Canceled {
		if staged.Kind == contracts.StagedReplyNotice {
			return
		}
		if err := writer.CleanupStagedMarker(ctx, staged); err != nil {
			c.reportSessionMarkerCleanupFailure(ctx, err)
		}

		return
	}
	if staged.Blocked {
		c.Deps.Runtime.ReportQuestionDeliveryConflict(ctx, meta)
		return
	}

	if !staged.Delivered {
		mention := staged.Kind != contracts.StagedReplyNotice && ShouldMention(commandKind)
		if shouldSendSeparateResponseMention(mention, staged.Artifact != nil) {
			c.Deps.Runtime.SendResponseMention(ctx, meta, "send_answer_mention_failed")
		}
		delivery, sent := c.Deps.Runtime.SendAnswerConfirmed(ctx, meta, staged, mention)
		if delivery == contracts.DeliveryConflict {
			deliverylatency.Fail(ctx)
			c.Deps.Runtime.ReportQuestionDeliveryConflict(ctx, meta)
			return
		}
		if !sent || delivery == contracts.DeliveryUnknown {
			deliverylatency.Fail(ctx)
			c.Deps.Runtime.ReportQuestionUsageFailure(ctx)
			return
		}
		markStartedAt := time.Now()
		markedDelivered := c.Deps.Runtime.MarkQuestionReplyDelivered(ctx, meta)
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutboxMarkDelivered, time.Since(markStartedAt))
		if !markedDelivered {
			deliverylatency.Fail(ctx)
			c.Deps.Runtime.ReportQuestionUsageFailure(ctx)
			return
		}
		deliverylatency.Finish(ctx)
	}

	c.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "reply_sent", nil)
	if staged.Kind != contracts.StagedReplyNotice && !writer.FinalizeStaged(ctx, staged, promptText) {
		c.Deps.Runtime.ReportQuestionUsageFailure(ctx)
		return
	}
	if !c.Deps.Runtime.ClearQuestionReply(ctx, meta) {
		// outbox는 exact payload를 지우지 않고 finalized tombstone으로 전이한다.
		// ambiguous commit도 다음 retry에서 terminal 상태를 읽어 side effect를 건너뛴다.
		c.Deps.Runtime.ReportQuestionUsageFailure(ctx)

		return
	}

	if staged.Kind == contracts.StagedReplyNotice {
		return
	}

	if err := writer.CleanupStagedMarker(ctx, staged); err != nil {
		c.reportSessionMarkerCleanupFailure(ctx, err)
	}
}

// deliverUnpersisted는 outbox에 저장되지 않은 답변을 보낸다. Notice와 artifact는 durable outbox 없이 보내지 않는다.
func (c Coordinator) deliverUnpersisted(ctx context.Context, writer finalization.Writer, meta *types.MessageContext, promptText string, commandKind parse.CommandKind, staged contracts.StagedReply) {
	if staged.Kind == contracts.StagedReplyNotice {
		c.Deps.Runtime.HandleQuestionReplyError(ctx, meta, ErrNoticePersistenceRequired)

		return
	}

	if staged.Artifact != nil {
		c.Deps.Runtime.HandleQuestionReplyError(ctx, meta, ErrArtifactPersistenceRequired)

		return
	}

	if !c.Send(ctx, meta, commandKind, staged.ReplyText) {
		return
	}

	// 전송 receipt가 없어 inbox 재처리가 같은 답변을 다시 보내므로 세션 기록 실패를 처리 실패로 보고하지 않는다.
	// 실패는 writer의 session_append_failed 로그·metric과 이 stage로 남긴다.
	if !writer.Finalize(ctx, meta, promptText, staged.StorageText, staged.Usage, staged.Model) {
		c.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "session_finalize_failed", nil)
	}
}

func shouldSendSeparateResponseMention(mention, artifact bool) bool {
	return mention && artifact
}

func (c Coordinator) Send(ctx context.Context, meta *types.MessageContext, commandKind parse.CommandKind, answer string) bool {
	sendStartedAt := time.Now()

	if !c.Deps.Runtime.SendAnswer(ctx, meta, answer, ShouldMention(commandKind)) {
		c.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "reply_failed", []slog.Attr{
			slog.Duration("elapsed", time.Since(sendStartedAt)),
		})

		return false
	}

	c.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "reply_sent", []slog.Attr{
		slog.Duration("elapsed", time.Since(sendStartedAt)),
	})

	return true
}

func ShouldMention(commandKind parse.CommandKind) bool {
	return commandKind == parse.CommandAsk || commandKind == parse.CommandAskImage
}

func (c Coordinator) reportSessionMarkerCleanupFailure(ctx context.Context, err error) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Warn("session_idempotency_cleanup_failed", slog.Any("error", err))
	}

	c.Deps.Runtime.ReportQuestionUsageFailure(ctx)
}
