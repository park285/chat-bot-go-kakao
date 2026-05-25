package bot

import (
	"context"
	"log/slog"
	"strconv"
	"strings"
	"sync"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const (
	memberNicknameUpdatedEventType   = "member_nickname_updated"
	memberIdentityEventProfileChange = "profile_change"
)

var nicknameHistoryTimeZone = time.FixedZone("KST", 9*60*60)

type memberNicknameUpdatedEvent = iris.MemberNicknameUpdatedEvent

type profileChangeEvent struct {
	Nickname           string `json:"nickname"`
	OldProfileImageURL string `json:"oldProfileImageUrl"`
	NewProfileImageURL string `json:"newProfileImageUrl"`
}

type nicknameEventDeduper struct {
	mu   sync.Mutex
	seen map[string]struct{}
}

func newNicknameEventDeduper() *nicknameEventDeduper {
	return &nicknameEventDeduper{seen: make(map[string]struct{})}
}

func (s memberIdentityController) handleMemberIdentityEvent(ctx context.Context, msg *IncomingMessage) bool {
	if s.Service == nil || msg == nil {
		return false
	}

	switch strings.TrimSpace(msg.Type) {
	case memberNicknameUpdatedEventType:
		s.handleMemberNicknameUpdated(ctx, msg)

		return true
	case memberIdentityEventProfileChange:
		s.handleIncomingProfileChange(msg)

		return true
	default:
		return false
	}
}

func (s memberIdentityController) handleMemberNicknameUpdated(ctx context.Context, msg *IncomingMessage) {
	meta := messageContextFromIncoming(msg)

	var event memberNicknameUpdatedEvent

	if !decodeMemberIdentityEvent(msg.Text, &event) {
		s.logMemberIdentityDecodeFailure(meta, memberNicknameUpdatedEventType, msg.Text)

		return
	}

	previousDisplayName := strings.TrimSpace(event.PreviousDisplayName)
	currentDisplayName := strings.TrimSpace(event.CurrentDisplayName)

	if event.ChatID <= 0 || event.SourceLogID <= 0 || event.UserID <= 0 || currentDisplayName == "" || previousDisplayName == currentDisplayName {
		return
	}

	if !s.markNicknameEventUnseen(event.ChatID, event.SourceLogID) {
		return
	}

	targetUserID := strconv.FormatInt(event.UserID, 10)
	roomID := strconv.FormatInt(event.ChatID, 10)

	meta.RoomID = roomID
	meta.ThreadID = ""
	meta.ObservedThreadID = ""
	meta.ThreadScope = 0

	if s.logger != nil {
		s.logger.Info(
			"member_nickname_updated_received",
			slog.String("room", meta.RoomID),
			slog.String("user_id", targetUserID),
			slog.Int64("source_log_id", event.SourceLogID),
			slog.String("previous_display_name", previousDisplayName),
			slog.String("current_display_name", currentDisplayName),
		)
	}

	if !s.saveNicknameUpdate(ctx, &NicknameUpdateRecord{
		ChatID:              roomID,
		UserID:              targetUserID,
		PreviousDisplayName: previousDisplayName,
		CurrentDisplayName:  currentDisplayName,
		SourceLogID:         event.SourceLogID,
		CreatedAtMs:         event.CreatedAtMs,
	}) {
		return
	}

	message := s.messages.Get(
		"bot.profile.nickname_changed",
		messageprovider.P("OldNickname", previousDisplayName),
		messageprovider.P("NewNickname", currentDisplayName),
	)

	s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{
		failureLog: "send nickname change notification failed",
	})
}

func (s memberIdentityController) markNicknameEventUnseen(chatID, sourceLogID int64) bool {
	if s.Service == nil || s.nicknameEvents == nil {
		return true
	}

	key := strconv.FormatInt(chatID, 10) + ":" + strconv.FormatInt(sourceLogID, 10)

	s.nicknameEvents.mu.Lock()
	defer s.nicknameEvents.mu.Unlock()

	if _, ok := s.nicknameEvents.seen[key]; ok {
		return false
	}

	s.nicknameEvents.seen[key] = struct{}{}

	return true
}

func (s memberIdentityController) saveNicknameUpdate(ctx context.Context, event *NicknameUpdateRecord) bool {
	if s.Service == nil || s.nicknameHistoryStore == nil || event == nil {
		return true
	}

	if store, ok := s.nicknameHistoryStore.(nicknameUpdateStore); ok {
		inserted, err := store.SaveNicknameUpdate(ctx, event)
		if err != nil {
			s.logNicknameHistorySaveFailure(event, err)

			return true
		}

		return inserted
	}

	err := s.nicknameHistoryStore.SaveNicknameHistory(ctx, event.ChatID, event.UserID, NicknameHistoryEntry{
		OldNickname: event.PreviousDisplayName,
		NewNickname: event.CurrentDisplayName,
		Timestamp:   normalizeEventTimestamp(event.CreatedAtMs),
	})
	if err != nil {
		s.logNicknameHistorySaveFailure(event, err)
	}

	return true
}

func (s memberIdentityController) logNicknameHistorySaveFailure(event *NicknameUpdateRecord, err error) {
	if s.Service == nil || s.logger == nil || event == nil {
		return
	}

	s.logger.Warn(
		"nickname_history_save_failed",
		slog.String("room", event.ChatID),
		slog.String("user_id", event.UserID),
		slog.Int64("source_log_id", event.SourceLogID),
		slog.Any("error", err),
	)
}

func (s memberIdentityController) handleIncomingProfileChange(msg *IncomingMessage) {
	meta := messageContextFromIncoming(msg)

	var event profileChangeEvent

	if !decodeMemberIdentityEvent(msg.Text, &event) {
		s.logMemberIdentityDecodeFailure(meta, memberIdentityEventProfileChange, msg.Text)

		return
	}

	if s.logger == nil {
		return
	}

	s.logger.Info(
		"member_identity_profile_change_received",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("nickname", strings.TrimSpace(event.Nickname)),
		slog.String("old_profile_image_url", strings.TrimSpace(event.OldProfileImageURL)),
		slog.String("new_profile_image_url", strings.TrimSpace(event.NewProfileImageURL)),
	)
}

func decodeMemberIdentityEvent(raw string, target any) bool {
	if strings.TrimSpace(raw) == "" || target == nil {
		return false
	}

	return json.Unmarshal([]byte(raw), target) == nil
}

func formatNicknameHistoryTimestamp(timestamp int64) string {
	return time.Unix(normalizeEventTimestamp(timestamp), 0).In(nicknameHistoryTimeZone).Format("060102 15:04")
}

func normalizeEventTimestamp(timestamp int64) int64 {
	const millisecondEpochThreshold = int64(1_000_000_000_000)

	if timestamp >= millisecondEpochThreshold || timestamp <= -millisecondEpochThreshold {
		return timestamp / 1000
	}

	return timestamp
}

func (s memberIdentityController) logMemberIdentityDecodeFailure(meta *messageContext, eventType, raw string) {
	if s.Service == nil || s.logger == nil {
		return
	}

	s.logger.Warn(
		"member_identity_event_decode_failed",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("event_type", eventType),
		slog.String("payload_hash", hashForLog(raw)),
	)
}
