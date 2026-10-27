package bot

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const (
	escalationStageMutedCheck = "muted_check"
	escalationStageRecord     = "record"
)

type escalationFailOpenMetrics interface {
	ObserveGuardEscalationFailOpen(stage string)
}

// escalationController는 가드 위반 누적 추적과 임시 mute 판정을 Service에서 분리해 담는다.
type escalationController struct {
	tracker  abuse.Tracker
	metrics  botMetrics
	failOpen escalationFailOpenMetrics
	logger   *slog.Logger
}

func newEscalationController(tracker abuse.Tracker, metrics botMetrics, logger *slog.Logger) escalationController {
	if tracker == nil {
		tracker = abuse.NoopTracker{}
	}

	controller := escalationController{tracker: tracker, metrics: metrics, logger: logger}
	if failOpen, ok := metrics.(escalationFailOpenMetrics); ok {
		controller.failOpen = failOpen
	}

	return controller
}

func (e escalationController) observeFailOpen(stage string) {
	if e.failOpen != nil {
		e.failOpen.ObserveGuardEscalationFailOpen(stage)
	}
}

// escalationKey는 위반 추적·mute 키로 room+user를 묶는다. 사용자를 특정할 수 없으면
// 빈 문자열을 돌려 에스컬레이션을 건너뛴다.
func escalationKey(meta *types.MessageContext) string {
	if meta == nil {
		return ""
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		return ""
	}

	roomID := strings.TrimSpace(meta.RoomID)
	if roomID == "" {
		roomID = "room-root"
	}

	return roomID + "/" + userID
}

// rejectIfMuted는 임시 mute된 사용자의 명령을 조용히 무시한다. 매번 응답하면 mute 자체가
// 스팸 증폭이 되므로 응답 없이 ignore로만 집계한다. Valkey 오류는 fail-open(정상 사용자 보호).
func (e escalationController) rejectIfMuted(ctx context.Context, meta *types.MessageContext) bool {
	if e.tracker == nil {
		return false
	}

	key := escalationKey(meta)
	if key == "" {
		return false
	}

	muted, err := e.tracker.Muted(ctx, key)
	if err != nil {
		e.observeFailOpen(escalationStageMutedCheck)

		if e.logger != nil {
			e.logger.Warn("guard_escalation_check_failed", slog.String("room", meta.RoomID), slog.String("user_id", privacylog.Ref(meta.UserID)), slog.Any("error", err))
		}

		return false
	}

	if !muted {
		return false
	}

	if e.metrics != nil {
		e.metrics.ObserveBotIgnored()
	}

	if e.logger != nil {
		e.logger.Info("guard_escalation_muted_ignored", slog.String("room", meta.RoomID), slog.String("user_id", privacylog.Ref(meta.UserID)))
	}

	return true
}

// recordViolation은 가드 차단 1건을 위반으로 기록한다. 백엔드 오류 시 통과(fail-open)로
// 동작하며, 이번 기록으로 mute가 발동하면 로그를 남긴다.
func (e escalationController) recordViolation(ctx context.Context, meta *types.MessageContext) {
	if e.tracker == nil {
		return
	}

	key := escalationKey(meta)
	if key == "" {
		return
	}

	result, err := e.tracker.Record(ctx, key)
	if err != nil {
		e.observeFailOpen(escalationStageRecord)

		if e.logger != nil {
			e.logger.Warn("guard_escalation_record_failed", slog.String("room", meta.RoomID), slog.String("user_id", privacylog.Ref(meta.UserID)), slog.Any("error", err))
		}

		return
	}

	if result.Muted && e.logger != nil {
		e.logger.Warn("guard_escalation_muted",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.Duration("mute_duration", result.Duration),
		)
	}
}
