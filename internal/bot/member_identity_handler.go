package bot

import (
	"context"
	"log/slog"
	"strconv"
	"strings"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const (
	memberIdentityEventNicknameChange = "nickname_change"
	memberIdentityEventProfileChange  = "profile_change"
)

var nicknameHistoryTimeZone = time.FixedZone("KST", 9*60*60)

type nicknameChangeEvent struct {
	OldNickname string `json:"oldNickname"`
	NewNickname string `json:"newNickname"`
	UserID      int64  `json:"userId"`
	Timestamp   int64  `json:"timestamp"`
}

type profileChangeEvent struct {
	Nickname           string `json:"nickname"`
	OldProfileImageURL string `json:"oldProfileImageUrl"`
	NewProfileImageURL string `json:"newProfileImageUrl"`
}

func (s memberIdentityController) handleMemberIdentityEvent(ctx context.Context, msg *IncomingMessage) bool {
	if s.Service == nil || msg == nil {
		return false
	}

	switch strings.TrimSpace(msg.Type) {
	case memberIdentityEventNicknameChange:
		s.handleIncomingNicknameChange(ctx, msg)
		return true
	case memberIdentityEventProfileChange:
		s.handleIncomingProfileChange(msg)
		return true
	default:
		return false
	}
}

func (s memberIdentityController) handleIncomingNicknameChange(ctx context.Context, msg *IncomingMessage) {
	meta := messageContextFromIncoming(msg)

	var event nicknameChangeEvent
	if !decodeMemberIdentityEvent(msg.Text, &event) {
		s.logMemberIdentityDecodeFailure(meta, memberIdentityEventNicknameChange, msg.Text)
		return
	}

	oldNickname := strings.TrimSpace(event.OldNickname)
	newNickname := strings.TrimSpace(event.NewNickname)

	if newNickname == "" || oldNickname == newNickname {
		return
	}

	targetUserID := nicknameChangeEventUserID(meta, event)

	if s.logger != nil {
		s.logger.Info(
			"member_identity_nickname_change_received",
			slog.String("room", meta.roomID),
			slog.String("user_id", targetUserID),
			slog.String("old_nickname", oldNickname),
			slog.String("new_nickname", newNickname),
		)
	}

	s.saveNicknameChange(ctx, meta, targetUserID, NicknameHistoryEntry{
		OldNickname: oldNickname,
		NewNickname: newNickname,
		Timestamp:   event.Timestamp,
	})

	message := s.messages.Get("bot.profile.nickname_changed",
		messageprovider.P("OldNickname", oldNickname),
		messageprovider.P("NewNickname", newNickname),
	)

	s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{
		failureLog: "send nickname change notification failed",
	})
}

func nicknameChangeEventUserID(meta *messageContext, event nicknameChangeEvent) string {
	if event.UserID > 0 {
		return strconv.FormatInt(event.UserID, 10)
	}

	if meta == nil {
		return ""
	}

	return strings.TrimSpace(meta.userID)
}

func (s memberIdentityController) saveNicknameChange(ctx context.Context, meta *messageContext, userID string, entry NicknameHistoryEntry) {
	userID = strings.TrimSpace(userID)
	if s.Service == nil || s.nicknameHistoryStore == nil || meta == nil || userID == "" {
		return
	}

	if err := s.nicknameHistoryStore.SaveNicknameHistory(ctx, meta.roomID, userID, entry); err != nil && s.logger != nil {
		s.logger.Warn("nickname_history_save_failed",
			slog.String("room", meta.roomID),
			slog.String("user_id", userID),
			slog.Any("error", err),
		)
	}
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
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("nickname", strings.TrimSpace(event.Nickname)),
		slog.String("old_profile_image_url", strings.TrimSpace(event.OldProfileImageURL)),
		slog.String("new_profile_image_url", strings.TrimSpace(event.NewProfileImageURL)),
	)
}

func decodeMemberIdentityEvent(raw string, target any) bool {
	if strings.TrimSpace(raw) == "" || target == nil {
		return false
	}

	return jsonx.Unmarshal([]byte(raw), target) == nil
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
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("event_type", eventType),
		slog.String("payload_hash", hashForLog(raw)),
	)
}
