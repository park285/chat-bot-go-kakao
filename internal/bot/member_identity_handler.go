package bot

import (
	"context"
	"fmt"
	"log/slog"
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
	Timestamp   int64  `json:"timestamp"`
}

type profileChangeEvent struct {
	Nickname           string `json:"nickname"`
	OldProfileImageURL string `json:"oldProfileImageUrl"`
	NewProfileImageURL string `json:"newProfileImageUrl"`
}

func (s *Service) handleMemberIdentityEvent(ctx context.Context, msg *IncomingMessage) bool {
	if s == nil || msg == nil {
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

func (s *Service) handleIncomingNicknameChange(ctx context.Context, msg *IncomingMessage) {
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

	if s.logger != nil {
		s.logger.Info(
			"member_identity_nickname_change_received",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("old_nickname", oldNickname),
			slog.String("new_nickname", newNickname),
		)
	}

	message := s.messages.Get("bot.profile.nickname_changed",
		messageprovider.P("OldNickname", oldNickname),
		messageprovider.P("NewNickname", newNickname),
		messageprovider.P("History", s.nicknameHistoryBlock(ctx, meta, event)),
	)

	s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{
		failureLog: "send nickname change notification failed",
	})
}

func (s *Service) handleIncomingProfileChange(msg *IncomingMessage) {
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

func (s *Service) nicknameHistoryBlock(ctx context.Context, meta *messageContext, event nicknameChangeEvent) string {
	if s == nil || s.profileLookup == nil || meta == nil || strings.TrimSpace(meta.userID) == "" {
		return ""
	}

	history, err := s.profileLookup.ListNicknameHistory(ctx, meta.roomID, meta.userID, 20)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("nickname_history_lookup_failed",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.Any("error", err),
			)
		}

		return ""
	}

	lines := buildNicknameHistoryLines(event, history)
	if len(lines) == 0 {
		return ""
	}

	return "\n" + strings.Join(lines, "\n")
}

func buildNicknameHistoryLines(current nicknameChangeEvent, history []nicknameHistoryEntry) []string {
	normalized := append([]nicknameHistoryEntry(nil), history...)
	if shouldPrependCurrentNicknameChange(current, normalized) {
		normalized = append([]nicknameHistoryEntry{{
			OldNickname: strings.TrimSpace(current.OldNickname),
			NewNickname: strings.TrimSpace(current.NewNickname),
			Timestamp:   current.Timestamp,
		}}, normalized...)
	}

	if len(normalized) == 0 {
		return nil
	}

	lines := make([]string, 0, len(normalized)+1)
	seen := make(map[string]struct{}, len(normalized)+1)

	for i := range normalized {
		nickname := strings.TrimSpace(normalized[i].NewNickname)
		if nickname == "" {
			continue
		}

		if _, ok := seen[nickname]; ok {
			continue
		}

		if normalized[i].Timestamp > 0 {
			lines = append(lines, fmt.Sprintf("ㄴ[%s] %s", formatNicknameHistoryTimestamp(normalized[i].Timestamp), nickname))
		} else {
			lines = append(lines, "ㄴ "+nickname)
		}

		seen[nickname] = struct{}{}
	}

	oldestNickname := strings.TrimSpace(normalized[len(normalized)-1].OldNickname)
	if oldestNickname != "" {
		if _, ok := seen[oldestNickname]; !ok {
			lines = append(lines, "ㄴ "+oldestNickname)
		}
	}

	return lines
}

func shouldPrependCurrentNicknameChange(current nicknameChangeEvent, history []nicknameHistoryEntry) bool {
	if len(history) == 0 {
		return true
	}

	first := history[0]

	return strings.TrimSpace(first.OldNickname) != strings.TrimSpace(current.OldNickname) ||
		strings.TrimSpace(first.NewNickname) != strings.TrimSpace(current.NewNickname) ||
		first.Timestamp != current.Timestamp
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

func (s *Service) logMemberIdentityDecodeFailure(meta *messageContext, eventType, raw string) {
	if s == nil || s.logger == nil {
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
