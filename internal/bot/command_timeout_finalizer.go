package bot

import (
	"context"
	"log/slog"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func commandInboxOutcome(
	cleanupCtx context.Context,
	service *Service,
	commandKind string,
	meta *types.MessageContext,
	outcome workerpool.JobOutcome,
) workerpool.JobOutcome {
	if outcome != workerpool.JobOutcomeTimeout {
		return outcome
	}

	if service == nil || meta == nil {
		return outcome
	}

	noticeCtx, cancel := withDetachedCleanupTimeout(cleanupCtx, service.workerPolicy.commandCleanupTimeout)
	defer cancel()

	_, found, err := loadQuestionReply(noticeCtx, service, meta)
	if err != nil || found {
		// stage 이후에는 기존 pipeline이 exact delivery/session-only/terminal marker를 복원한다.
		// 조회 실패나 안내 메시지의 성공으로 이 재진입을 permanent로 덮어쓰면 안 된다.
		return outcome
	}

	sent := service.sendReplyWithPolicy(
		noticeCtx,
		meta,
		service.messages.Get("bot.errors.generation_failed"),
		types.ReplyPolicy{FailureLog: "send_command_timeout_message_failed"},
	)
	if !sent {
		return outcome
	}

	if service.logger != nil {
		service.logger.Warn("command_timeout_finalized",
			slog.String("command_kind", commandKind),
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
		)
	}

	return webhookinbox.JobOutcomePermanentFailure
}
