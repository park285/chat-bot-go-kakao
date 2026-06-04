package profile

import (
	"context"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"
)

const defaultNicknameReconcileRecentSkipWindow = 5 * time.Minute

type ReconcileRoomSource interface {
	ListReconcileRooms(ctx context.Context) ([]string, error)
}

type NicknameEventsClient interface {
	GetRoomEventsByType(ctx context.Context, chatID int64, eventType string, limit int, after int64) ([]iris.RoomEventRecord, error)
}

type NicknameHistoryReconciler struct {
	RoomSource       ReconcileRoomSource
	ExtraRooms       []string
	Events           NicknameEventsClient
	Store            NicknameUpdateStore
	Logger           *slog.Logger
	Interval         time.Duration
	RecentSkipWindow time.Duration
	Now              func() time.Time
}

type ReconcileStats struct {
	RoomsScanned int
	EventsSeen   int
	Inserted     int
	RoomFailures int
}

func (r *NicknameHistoryReconciler) Run(ctx context.Context) {
	r.reconcileAndLog(ctx)

	if r == nil || r.Interval <= 0 {
		return
	}

	ticker := time.NewTicker(r.Interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
			r.reconcileAndLog(ctx)
		}
	}
}

func (r *NicknameHistoryReconciler) ReconcileOnce(ctx context.Context) ReconcileStats {
	var stats ReconcileStats

	if r == nil || r.Events == nil || r.Store == nil {
		return stats
	}

	rooms, err := r.reconcileRooms(ctx)
	if err != nil {
		stats.RoomFailures++

		r.logWarn("nickname_history_reconcile_room_source_failed", slog.Any("error", err))

		return stats
	}

	for _, roomID := range rooms {
		chatID, parseErr := strconv.ParseInt(roomID, 10, 64)
		if parseErr != nil || chatID <= 0 {
			stats.RoomFailures++

			r.logWarn("nickname_history_reconcile_room_invalid", slog.String("room", roomID), slog.Any("error", parseErr))

			continue
		}

		stats.RoomsScanned++

		roomStats, roomErr := r.reconcileRoom(ctx, chatID)

		stats.EventsSeen += roomStats.EventsSeen
		stats.Inserted += roomStats.Inserted

		if roomErr != nil {
			stats.RoomFailures++

			r.logWarn("nickname_history_reconcile_room_failed", slog.String("room", roomID), slog.Any("error", roomErr))
		}
	}

	return stats
}

func (r *NicknameHistoryReconciler) reconcileAndLog(ctx context.Context) {
	stats := r.ReconcileOnce(ctx)
	r.logInfo(
		"nickname_history_reconcile_done",
		slog.Int("rooms", stats.RoomsScanned),
		slog.Int("events", stats.EventsSeen),
		slog.Int("inserted", stats.Inserted),
		slog.Int("failures", stats.RoomFailures),
	)

	if stats.Inserted > 0 {
		r.logWarn("nickname_history_reconcile_gap_filled", slog.Int("inserted", stats.Inserted))
	}
}

func (r *NicknameHistoryReconciler) reconcileRooms(ctx context.Context) ([]string, error) {
	seen := make(map[string]struct{})
	rooms := make([]string, 0)

	if r.RoomSource != nil {
		sourceRooms, err := r.RoomSource.ListReconcileRooms(ctx)
		if err != nil {
			return nil, fmt.Errorf("list reconcile rooms: %w", err)
		}

		rooms = appendUniqueRoomIDs(rooms, seen, sourceRooms)
	}

	rooms = appendUniqueRoomIDs(rooms, seen, r.ExtraRooms)

	return rooms, nil
}

func appendUniqueRoomIDs(dst []string, seen map[string]struct{}, rooms []string) []string {
	for _, raw := range rooms {
		roomID := strings.TrimSpace(raw)
		if roomID == "" {
			continue
		}

		if _, ok := seen[roomID]; ok {
			continue
		}

		seen[roomID] = struct{}{}
		dst = append(dst, roomID)
	}

	return dst
}

func (r *NicknameHistoryReconciler) reconcileRoom(ctx context.Context, chatID int64) (ReconcileStats, error) {
	var stats ReconcileStats

	after := int64(0)

	for {
		page, err := r.Events.GetRoomEventsByType(ctx, chatID, memberNicknameUpdatedEventType, irisRoomEventsPageLimit, after)
		if err != nil {
			return stats, fmt.Errorf("get nickname events after %d: %w", after, err)
		}

		stats.EventsSeen += len(page)

		for i := range page {
			inserted, saveErr := r.reconcileEvent(ctx, page[i])
			if saveErr != nil {
				return stats, fmt.Errorf("reconcile nickname event: %w", saveErr)
			}

			if inserted {
				stats.Inserted++
			}
		}

		if len(page) < irisRoomEventsPageLimit {
			return stats, nil
		}

		nextAfter := maxRoomEventID(page)
		if nextAfter <= after {
			return stats, nil
		}

		after = nextAfter
	}
}

func (r *NicknameHistoryReconciler) reconcileEvent(ctx context.Context, record iris.RoomEventRecord) (bool, error) {
	if record.EventType != memberNicknameUpdatedEventType {
		return false, nil
	}

	update, ok := nicknameUpdateRecordFromRoomEvent(record)
	if !ok || r.shouldSkipRecent(update.CreatedAtMs) {
		return false, nil
	}

	inserted, err := r.Store.SaveNicknameUpdate(ctx, &update)
	if err != nil {
		return false, fmt.Errorf("save nickname update source_log_id=%d: %w", update.SourceLogID, err)
	}

	return inserted, nil
}

func nicknameUpdateRecordFromRoomEvent(record iris.RoomEventRecord) (NicknameUpdateRecord, bool) {
	var payload memberNicknameUpdatedEvent

	if err := json.Unmarshal([]byte(record.Payload), &payload); err != nil {
		return NicknameUpdateRecord{}, false
	}

	chatID := payload.ChatID
	if chatID <= 0 {
		chatID = record.ChatID
	}

	sourceLogID := payload.SourceLogID
	if sourceLogID <= 0 {
		sourceLogID = record.ID
	}

	userID := payload.UserID
	if userID <= 0 {
		userID = record.UserID
	}

	previousDisplayName := strings.TrimSpace(payload.PreviousDisplayName)
	currentDisplayName := strings.TrimSpace(payload.CurrentDisplayName)

	if chatID <= 0 || sourceLogID <= 0 || userID <= 0 || currentDisplayName == "" || previousDisplayName == currentDisplayName {
		return NicknameUpdateRecord{}, false
	}

	return NicknameUpdateRecord{
		ChatID:              strconv.FormatInt(chatID, 10),
		UserID:              strconv.FormatInt(userID, 10),
		PreviousDisplayName: previousDisplayName,
		CurrentDisplayName:  currentDisplayName,
		SourceLogID:         sourceLogID,
		CreatedAtMs:         payload.CreatedAtMs,
	}, true
}

func (r *NicknameHistoryReconciler) shouldSkipRecent(createdAtMs int64) bool {
	if createdAtMs <= 0 {
		return false
	}

	window := r.RecentSkipWindow
	if window <= 0 {
		window = defaultNicknameReconcileRecentSkipWindow
	}

	eventTime := time.Unix(NormalizeEventTimestamp(createdAtMs), 0)

	return r.now().Sub(eventTime) < window
}

func (r *NicknameHistoryReconciler) now() time.Time {
	if r != nil && r.Now != nil {
		return r.Now()
	}

	return time.Now()
}

func (r *NicknameHistoryReconciler) logInfo(message string, attrs ...any) {
	if r != nil && r.Logger != nil {
		r.Logger.Info(message, attrs...)
	}
}

func (r *NicknameHistoryReconciler) logWarn(message string, attrs ...any) {
	if r != nil && r.Logger != nil {
		r.Logger.Warn(message, attrs...)
	}
}
