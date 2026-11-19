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

type escalationController struct {
	tracker abuse.Tracker
	metrics botMetrics
	logger  *slog.Logger
}

func newEscalationController(tracker abuse.Tracker, metrics botMetrics, logger *slog.Logger) escalationController {
	if tracker == nil {
		tracker = abuse.NoopTracker{}
	}

	return escalationController{tracker: tracker, metrics: metrics, logger: logger}
}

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

func (e escalationController) rejectIfMuted(ctx context.Context, meta *types.MessageContext) bool {
	key := escalationKey(meta)
	if key == "" {
		return false
	}

	muted, err := e.tracker.Muted(ctx, key)
	if err != nil {
		e.metrics.ObserveGuardEscalationFailOpen(escalationStageMutedCheck)
		e.logger.Warn("guard_escalation_check_failed", slog.String("room", meta.RoomID), slog.String("user_id", privacylog.Ref(meta.UserID)), slog.Any("error", err))

		return false
	}

	if !muted {
		return false
	}

	e.metrics.ObserveBotIgnored()
	e.logger.Info("guard_escalation_muted_ignored", slog.String("room", meta.RoomID), slog.String("user_id", privacylog.Ref(meta.UserID)))

	return true
}

func (e escalationController) recordViolation(ctx context.Context, meta *types.MessageContext) {
	key := escalationKey(meta)
	if key == "" {
		return
	}

	result, err := e.tracker.Record(ctx, key)
	if err != nil {
		e.metrics.ObserveGuardEscalationFailOpen(escalationStageRecord)
		e.logger.Warn("guard_escalation_record_failed", slog.String("room", meta.RoomID), slog.String("user_id", privacylog.Ref(meta.UserID)), slog.Any("error", err))

		return
	}

	if result.Muted {
		e.logger.Warn("guard_escalation_muted",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.Duration("mute_duration", result.Duration),
		)
	}
}
