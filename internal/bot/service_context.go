package bot

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"log/slog"
	"strconv"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
)

func messageContextFromIncoming(msg *IncomingMessage) *messageContext {
	if msg == nil {
		return &messageContext{}
	}

	mentionTargets := mentions.NormalizedTargets(msg.Mentions)
	if len(mentionTargets) == 0 {
		mentionTargets = mentions.TargetsFromAttachment(msg.Attachment)
	}

	meta := &messageContext{
		RoomID:           strings.TrimSpace(msg.RoomID),
		UserID:           strings.TrimSpace(msg.UserID),
		ChatLogID:        strings.TrimSpace(msg.ChatLogID),
		RoomType:         strings.TrimSpace(msg.RoomType),
		RoomLinkID:       strings.TrimSpace(msg.RoomLinkID),
		ThreadID:         strings.TrimSpace(msg.ThreadID),
		ObservedThreadID: strings.TrimSpace(msg.ThreadID),
		SenderName:       strings.TrimSpace(msg.SenderName),
		Mentions:         mentionTargets,
	}

	if msg.ThreadScope > 0 {
		meta.ThreadScope = msg.ThreadScope
	}

	if isEmptyMessageContext(meta) {
		return meta
	}

	normalizeMessageThreadContext(meta)

	return meta
}

func isEmptyMessageContext(meta *messageContext) bool {
	return meta.ChatLogID == "" && meta.ThreadID == "" && meta.UserID == "" && meta.RoomID == ""
}

func normalizeMessageThreadContext(meta *messageContext) {
	if meta.ThreadID == "" && meta.ChatLogID != "" {
		meta.ThreadID = meta.ChatLogID

		if meta.ThreadScope == 0 {
			meta.ThreadScope = 2
		}
	}
}

func replyCommand(meta *messageContext, message string) ReplyCommand {
	if meta == nil {
		return ReplyCommand{Message: message}
	}

	return ReplyCommand{
		RoomID:          meta.RoomID,
		Message:         message,
		ClientRequestID: replyClientRequestID(meta, "reply", message),
		ThreadID:        meta.ThreadID,
		ThreadScope:     meta.ThreadScope,
	}
}

func replyClientRequestID(meta *messageContext, kind, payload string) string {
	if meta == nil {
		return ""
	}

	chatLogID := strings.TrimSpace(meta.ChatLogID)
	if chatLogID == "" {
		return ""
	}

	parts := []string{
		"chatbotgo",
		truncatedHash(chatLogID),
		strings.TrimSpace(kind),
		truncatedHash(payload),
	}

	return strings.Join(parts, ":")
}

func mentionReplyCommand(meta *messageContext) (ReplyCommand, bool) {
	target, ok := mentionTargetFromContext(meta)
	if !ok {
		return ReplyCommand{}, false
	}

	cmd := replyCommand(meta, "@"+target.Nickname+" ")

	cmd.Mention = target

	return cmd, true
}

func mentionTargetFromContext(meta *messageContext) (*MentionTarget, bool) {
	if meta == nil {
		return nil, false
	}

	userIDText := strings.TrimSpace(meta.UserID)
	nickname := strings.TrimSpace(meta.SenderName)

	if userIDText == "" || nickname == "" {
		return nil, false
	}

	userID, err := strconv.ParseInt(userIDText, 10, 64)
	if err != nil || userID <= 0 {
		return nil, false
	}

	return &MentionTarget{UserID: userID, Nickname: nickname}, true
}

func normalizeUserIDSet(userIDs []string) map[string]struct{} {
	return normalizeStringSet(userIDs)
}

func normalizeStringSet(values []string) map[string]struct{} {
	if len(values) == 0 {
		return nil
	}

	out := make(map[string]struct{}, len(values))
	for _, value := range values {
		normalized := strings.TrimSpace(value)
		if normalized == "" {
			continue
		}

		out[normalized] = struct{}{}
	}

	if len(out) == 0 {
		return nil
	}

	return out
}

func normalizeRoomIDSet(roomIDs []string) map[string]struct{} {
	return normalizeStringSet(roomIDs)
}

// normalizeRoomScopedUserNames는 평면 "roomID/userID:name" 항목을 방별 맵으로 분해한다.
// 항목에 roomID 구분자('/')가 없으면 방을 특정하지 못하므로 버린다(방별 격리 — 전역 fallback 없음).
func normalizeRoomScopedUserNames(flat map[string]string) map[string]map[string]string {
	if len(flat) == 0 {
		return nil
	}

	out := make(map[string]map[string]string)

	for composite, name := range flat {
		roomID, userID, ok := strings.Cut(strings.TrimSpace(composite), "/")
		if !ok {
			continue
		}

		roomID = strings.TrimSpace(roomID)
		userID = strings.TrimSpace(userID)
		name = strings.TrimSpace(name)

		if roomID == "" || userID == "" || name == "" {
			continue
		}

		if out[roomID] == nil {
			out[roomID] = make(map[string]string)
		}

		out[roomID][userID] = name
	}

	if len(out) == 0 {
		return nil
	}

	return out
}

// warnIfDesignatedNamesDropped는 입력 항목 중 방별 맵으로 살아남지 못한 수를 startup에 알린다.
// 구형 전역 포맷(userID:name)이 KV에 남은 채 배포되면 모든 고정닉이 조용히 사라지므로,
// 마이그레이션 누락을 로그로 드러낸다. 식별 정보(user id·이름·room id)는 남기지 않고 count만 찍는다.
func warnIfDesignatedNamesDropped(logger *slog.Logger, input map[string]string, scoped map[string]map[string]string) {
	if logger == nil || len(input) == 0 {
		return
	}

	loaded := 0

	for _, room := range scoped {
		loaded += len(room)
	}

	if loaded == len(input) {
		return
	}

	logger.Warn("designated_user_names_entries_dropped",
		slog.Int("input_entries", len(input)),
		slog.Int("loaded_entries", loaded),
		slog.Int("rooms", len(scoped)),
		slog.String("hint", "entries without a roomID/userID '/' separator are dropped (room isolation, no global fallback) — check DESIGNATED_USER_NAMES migration"),
	)
}

func isBannedUser(bannedUserIDs map[string]struct{}, meta *messageContext) bool {
	if len(bannedUserIDs) == 0 {
		return false
	}

	_, ok := bannedUserIDs[strings.TrimSpace(meta.UserID)]

	return ok
}

func isImageQuotaExemptRoom(imageQuotaExemptRooms map[string]struct{}, meta *messageContext) bool {
	if len(imageQuotaExemptRooms) == 0 || meta == nil {
		return false
	}

	_, ok := imageQuotaExemptRooms[strings.TrimSpace(meta.RoomID)]

	return ok
}

func isImageQuotaExemptUser(imageQuotaExemptUsers map[string]struct{}, meta *messageContext) bool {
	if len(imageQuotaExemptUsers) == 0 || meta == nil {
		return false
	}

	_, ok := imageQuotaExemptUsers[strings.TrimSpace(meta.UserID)]

	return ok
}

func (s *Service) rejectIfBanned(meta *messageContext) bool {
	if s == nil || !isBannedUser(s.bannedUserIDs, meta) {
		return false
	}

	s.observeIgnoredCommand()
	s.logBannedUser(meta)

	return true
}

func (s *Service) skipThreadedImageIfGraftNotReady(meta *messageContext) bool {
	if s.imageThreadGraftReady {
		return false
	}

	if meta.ThreadID == "" {
		return false
	}

	if s.logger != nil {
		s.logger.Info(
			"draw_skipped_graft_not_ready",
			slog.String("room", meta.RoomID),
			slog.String("thread_id", meta.ThreadID),
		)
	}

	return true
}

func (s *Service) logBannedUser(meta *messageContext) {
	if s == nil || s.logger == nil {
		return
	}

	s.logger.Info(
		"bot_ask_rejected_banned_user",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("room_type", meta.RoomType),
		slog.String("room_link_id", meta.RoomLinkID),
	)
}

func normalizeForLog(value string) string {
	value = strings.Join(strings.Fields(strings.TrimSpace(value)), " ")
	return value
}

func hashForLog(value string) string {
	normalized := normalizeForLog(value)
	if normalized == "" {
		return ""
	}

	sum := sha256.Sum256([]byte(normalized))

	return hex.EncodeToString(sum[:])
}

// 레벨 미달로 버려지는 레코드에서 SHA-256 선평가를 피하기 위해 emit 시점에 해시한다.
type lazyHash string

func (h lazyHash) LogValue() slog.Value {
	return slog.StringValue(hashForLog(string(h)))
}

func classifyGenerationError(err error) string {
	switch {
	case errors.Is(err, answer.ErrInsufficientImageVisionBudget):
		return "insufficient_generation_budget"
	case errors.Is(err, context.DeadlineExceeded):
		return "deadline_exceeded"
	case errors.Is(err, context.Canceled):
		return "canceled"
	default:
		return "generator_error"
	}
}

func promptCacheKey(meta *messageContext) string {
	if meta.ActiveSessionID != "" {
		parts := []string{meta.ActiveSessionID}
		if meta.SessionModel != "" {
			parts = append(parts, meta.SessionModel)
		}

		return "kakao:" + truncatedHash(strings.Join(parts, ":"))
	}

	parts := []string{
		strings.TrimSpace(meta.RoomID),
		meta.SessionThreadKey(),
		strings.TrimSpace(meta.UserID),
	}

	filtered := make([]string, 0, len(parts))
	for _, part := range parts {
		if part == "" {
			continue
		}

		filtered = append(filtered, part)
	}

	if len(filtered) == 0 {
		return ""
	}

	return "kakao:" + truncatedHash(strings.Join(filtered, ":"))
}

func truncatedHash(input string) string {
	const maxHexChars = 32

	sum := hashForLog(input)
	if len(sum) <= maxHexChars {
		return sum
	}

	return sum[:maxHexChars]
}
