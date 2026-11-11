package delivery

import (
	"context"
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

//nolint:nestif,wsl_v5 // 전달 상태별 fail-closed 전이를 한곳에서 조율한다.
func (c Coordinator) Deliver(ctx context.Context, meta *types.MessageContext, promptText string, commandKind parse.CommandKind, staged contracts.StagedReply) {
	writer := finalization.New(c.Deps.Sessions, c.Deps.MetadataRepo, c.Deps.Metrics, c.Deps.Logger, c.Deps.SessionAppendTimeout)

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
		mention := ShouldMention(commandKind, staged.Kind)
		if shouldSendSeparateResponseMention(mention, staged.Artifact != nil) {
			c.Deps.Runtime.SendResponseMention(ctx, meta, "send_answer_mention_failed")
		}
		delivery, sent := c.Deps.Runtime.SendAnswerConfirmed(ctx, meta, staged, mention)
		if delivery == contracts.DeliveryConflict {
			c.Deps.Runtime.ReportQuestionDeliveryConflict(ctx, meta)
			return
		}
		if !sent || delivery == contracts.DeliveryUnknown {
			c.Deps.Runtime.ReportQuestionUsageFailure(ctx)
			return
		}
		markStartedAt := time.Now()
		markedDelivered := c.Deps.Runtime.MarkQuestionReplyDelivered(ctx, meta)
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutboxMarkDelivered, time.Since(markStartedAt))
		if !markedDelivered {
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

func shouldSendSeparateResponseMention(mention, artifact bool) bool {
	return mention && artifact
}

// ShouldMention은 답변에 질문자 mention을 붙일지 정하는 유일한 판단이다. 생성 단계의 본문 mention과
// 전달 단계의 mention 전송은 모두 이 결과를 따른다. 준비 안내(notice)에는 mention을 붙이지 않는다.
func ShouldMention(commandKind parse.CommandKind, kind contracts.StagedReplyKind) bool {
	return kind != contracts.StagedReplyNotice && (commandKind == parse.CommandAsk || commandKind == parse.CommandAskImage)
}

func (c Coordinator) reportSessionMarkerCleanupFailure(ctx context.Context, err error) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Warn("session_idempotency_cleanup_failed", slog.Any("error", err))
	}

	c.Deps.Runtime.ReportQuestionUsageFailure(ctx)
}
