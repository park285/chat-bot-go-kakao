package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func paidWorkPartition(meta *types.MessageContext, lane types.ExecutionLane) (types.ExecutionPartition, error) {
	if meta == nil {
		return types.ExecutionPartition{}, ErrPaidWorkIdentityUnavailable
	}

	if partition := meta.ExecutionPartition; partition.Valid() {
		if partition.Lane() != lane {
			return types.ExecutionPartition{}, fmt.Errorf(
				"%w: resolved=%s requested=%s",
				ErrPaidWorkLaneMismatch,
				partition.Lane(),
				lane,
			)
		}

		return partition, nil
	}

	partition, ok := types.ResolveExecutionPartition(meta.UserID, meta.RoomID, meta.ThreadID, lane)
	if !ok {
		return types.ExecutionPartition{}, ErrPaidWorkIdentityUnavailable
	}

	return partition, nil
}

func acquirePaidWork(ctx context.Context, service *Service, meta *types.MessageContext, lane types.ExecutionLane) (func(), bool) {
	if service == nil || service.paidWork == nil {
		return func() {}, true
	}

	partition, err := paidWorkPartition(meta, lane)
	if err != nil {
		reportPaidWorkInvariantFailure(ctx, service, meta, lane, err)

		return nil, false
	}

	release, err := service.paidWork.acquire(ctx, partition)
	if err == nil {
		return release, true
	}

	if ctx.Err() != nil {
		return nil, false
	}

	if errors.Is(err, ErrPaidWorkQueueFull) || errors.Is(err, ErrPaidWorkWaitTimeout) {
		reportPaidWorkContention(ctx, service, meta, lane, err)

		return nil, false
	}

	reportPaidWorkInvariantFailure(ctx, service, meta, lane, err)

	return nil, false
}

func reportPaidWorkContention(ctx context.Context, service *Service, meta *types.MessageContext, lane types.ExecutionLane, err error) {
	if service.logger != nil {
		service.logger.Info("bot_paid_work_admission_rejected",
			slog.String("user_id", privacylog.Ref(paidWorkUserID(meta))),
			slog.String("lane", string(lane)),
			slog.Any("error", err),
		)
	}

	service.metrics.ObserveBotAlreadyProcessing()

	if !service.sendReplyWithPolicy(ctx, meta, service.messages.Get("bot.errors.already_processing"), types.ReplyPolicy{
		FailureLog: "send_paid_work_admission_message_failed",
	}) {
		reportQuestionProcessingFailure(ctx, service)
	}
}

func reportPaidWorkInvariantFailure(ctx context.Context, service *Service, meta *types.MessageContext, lane types.ExecutionLane, err error) {
	if service.logger != nil {
		service.logger.Error("bot_paid_work_partition_failed",
			slog.String("user_id", privacylog.Ref(paidWorkUserID(meta))),
			slog.String("lane", string(lane)),
			slog.Any("error", err),
		)
	}

	reportQuestionProcessingFailure(ctx, service)
}

func paidWorkUserID(meta *types.MessageContext) string {
	if meta == nil {
		return ""
	}

	return strings.TrimSpace(meta.UserID)
}

func runPaidCommandJob(ctx context.Context, service *Service, meta *types.MessageContext, run func(context.Context, *types.MessageContext)) {
	if run == nil {
		return
	}

	release, ok := acquirePaidWork(ctx, service, meta, types.ExecutionLaneStandard)
	if !ok {
		return
	}

	defer release()

	run(ctx, meta)
}
