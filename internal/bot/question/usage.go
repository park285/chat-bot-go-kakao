package question

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync/atomic"

	"github.com/park285/shared-go/sqlite/sqlitedb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

const StatusUnavailable = "확인 불가"

var ErrReplyIdentityRequired = errors.New("question reply requires canonical message, user and room identity")

func (d *State) ReportProcessingFailure(ctx context.Context) {
	if d.ReportFailure != nil {
		d.ReportFailure(ctx)

		return
	}

	webhookinbox.ReportProcessingFailure(ctx)
}

func (d *State) UsageStatus(ctx context.Context, meta *types.MessageContext) string {
	if d.Usage == nil || meta == nil {
		return StatusUnavailable
	}

	daily, err := d.Usage.Get(ctx, meta.UserID)
	if err != nil {
		return StatusUnavailable
	}

	return fmt.Sprintf("%d 토큰", daily.Tokens)
}

func (d *State) LoadPreparationNotice(
	ctx context.Context,
	logger *slog.Logger,
	meta *types.MessageContext,
) (usage.StagedReply, bool, error) {
	if meta == nil || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return usage.StagedReply{}, false, nil
	}

	readCtx, cancel := d.usageWriteContext(ctx)

	defer cancel()

	staged, found, err := d.Usage.LoadReply(readCtx, meta.CanonicalMessageID)
	if err != nil {
		logUsageFailure(logger, meta, err)

		return usage.StagedReply{}, false, fmt.Errorf("load preparation notice: %w", err)
	}

	if !found || staged.Kind != usage.StagedReplyNotice {
		return usage.StagedReply{}, false, nil
	}

	return staged, true, nil
}

func (d *State) LoadReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) (usage.StagedReply, bool, error) {
	if meta == nil || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return usage.StagedReply{}, false, nil
	}

	readCtx, cancel := d.usageWriteContext(ctx)

	defer cancel()

	staged, found, err := d.Usage.LoadReply(readCtx, meta.CanonicalMessageID)
	if err != nil {
		logUsageFailure(logger, meta, err)

		return usage.StagedReply{}, false, fmt.Errorf("load exact question reply: %w", err)
	}

	if found && staged.Kind == usage.StagedReplyNotice {
		return staged, true, nil
	}

	if guard, guarded := d.Usage.(replySessionGuard); guarded {
		if err := guard.CheckSessionReplyAllowed(readCtx, meta.ActiveSessionID); err != nil {
			logUsageFailure(logger, meta, err)

			return usage.StagedReply{}, false, fmt.Errorf("guard question reply session: %w", err)
		}
	}

	return staged, found, nil
}

func (d *State) StageReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, staged usage.StagedReply) (usage.StagedReply, error) {
	if meta == nil || strings.TrimSpace(meta.CanonicalMessageID) == "" || strings.TrimSpace(meta.UserID) == "" || strings.TrimSpace(meta.RoomID) == "" {
		return usage.StagedReply{}, ErrReplyIdentityRequired
	}

	staged.CanonicalMessageID = meta.CanonicalMessageID
	staged.UserID = meta.UserID
	staged.RoomID = meta.RoomID
	staged.ThreadID, staged.ThreadScope = meta.OutboundThread()

	if staged.Kind == usage.StagedReplyNotice {
		staged.ClientRequestID = irisreply.ClientRequestID(meta, "reply", 0)
		staged.ActiveSessionID = ""
		staged.SessionThreadID = ""
	} else if staged.Artifact != nil {
		staged.ClientRequestID = irisreply.ArtifactClientRequestID(meta, staged.Artifact)
	} else {
		staged.ClientRequestID = irisreply.AnswerClientRequestID(meta)
	}

	if staged.Kind != usage.StagedReplyNotice {
		staged.ActiveSessionID = meta.ActiveSessionID
		staged.SessionThreadID = meta.SessionThreadKey()
	}

	writeCtx, cancel := d.usageWriteContext(ctx)

	defer cancel()

	if started, ok := ctx.Value(replyStageStartedContextKey{}).(*atomic.Bool); ok {
		started.Store(true)
	}

	result, err := d.Usage.StageReply(writeCtx, staged)
	if err != nil {
		if !session.IsThreadBindingPermanentError(err) {
			logUsageFailure(logger, meta, err)
		}

		return usage.StagedReply{}, fmt.Errorf("stage exact question reply: %w", err)
	}

	return result, nil
}

func (d *State) MarkReplyDelivered(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) bool {
	if meta == nil {
		return true
	}

	writeCtx, cancel := d.usageWriteContext(ctx)

	defer cancel()

	if err := d.Usage.MarkReplyDelivered(sqlitedb.WithWritePriority(writeCtx), meta.CanonicalMessageID); err != nil {
		logUsageFailure(logger, meta, err)

		return false
	}

	return true
}

func (d *State) ClearReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) bool {
	if meta == nil {
		return true
	}

	writeCtx, cancel := d.usageWriteContext(ctx)

	defer cancel()

	if err := d.Usage.ClearReply(sqlitedb.WithWritePriority(writeCtx), meta.CanonicalMessageID); err != nil {
		logUsageFailure(logger, meta, err)

		return false
	}

	return true
}

func (d *State) BlockReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) bool {
	if d.Usage == nil || meta == nil {
		return false
	}

	writeCtx, cancel := d.usageWriteContext(ctx)

	defer cancel()

	if err := d.Usage.BlockReply(sqlitedb.WithWritePriority(writeCtx), meta.CanonicalMessageID); err != nil {
		logUsageFailure(logger, meta, err)

		return false
	}

	if logger != nil {
		logger.Error("question_reply_delivery_conflict",
			slog.String("canonical_message_id", meta.CanonicalMessageID),
			slog.String("user_id", privacylog.Ref(meta.UserID)))
	}

	return true
}

func (d *State) usageWriteContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return context.WithTimeout(context.WithoutCancel(ctx), d.WriteTimeout)
}

func logUsageFailure(logger *slog.Logger, meta *types.MessageContext, err error) {
	if logger != nil {
		logger.Error("question_usage_record_failed",
			slog.Any("error", err),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("canonical_message_id", meta.CanonicalMessageID),
		)
	}
}
