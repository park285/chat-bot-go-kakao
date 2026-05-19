package bot

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"log/slog"
	"strconv"
	"strings"
)

func messageContextFromIncoming(msg *IncomingMessage) *messageContext {
	if msg == nil {
		return &messageContext{}
	}

	mentions := normalizedIncomingMentionTargets(msg.Mentions)
	if len(mentions) == 0 {
		mentions = incomingMentionTargetsFromAttachment(msg.Attachment)
	}

	meta := &messageContext{
		roomID:           strings.TrimSpace(msg.RoomID),
		userID:           strings.TrimSpace(msg.UserID),
		chatLogID:        strings.TrimSpace(msg.ChatLogID),
		roomType:         strings.TrimSpace(msg.RoomType),
		roomLinkID:       strings.TrimSpace(msg.RoomLinkID),
		threadID:         strings.TrimSpace(msg.ThreadID),
		observedThreadID: strings.TrimSpace(msg.ThreadID),
		senderName:       strings.TrimSpace(msg.SenderName),
		mentions:         mentions,
	}

	if msg.ThreadScope > 0 {
		meta.threadScope = msg.ThreadScope
	}

	if isEmptyMessageContext(meta) {
		return meta
	}

	normalizeMessageThreadContext(meta)

	return meta
}

func isEmptyMessageContext(meta *messageContext) bool {
	return meta.chatLogID == "" && meta.threadID == "" && meta.userID == "" && meta.roomID == ""
}

func normalizeMessageThreadContext(meta *messageContext) {
	if meta.threadID == "" && meta.chatLogID != "" {
		meta.threadID = meta.chatLogID

		if meta.threadScope == 0 {
			meta.threadScope = 2
		}
	}
}

func replyCommand(meta *messageContext, message string) ReplyCommand {
	if meta == nil {
		return ReplyCommand{Message: message}
	}

	return ReplyCommand{
		RoomID:          meta.roomID,
		Message:         message,
		ClientRequestID: replyClientRequestID(meta, "reply", message),
		ThreadID:        meta.threadID,
		ThreadScope:     meta.threadScope,
	}
}

func replyClientRequestID(meta *messageContext, kind, payload string) string {
	if meta == nil {
		return ""
	}

	chatLogID := strings.TrimSpace(meta.chatLogID)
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

	userIDText := strings.TrimSpace(meta.userID)
	nickname := strings.TrimSpace(meta.senderName)

	if userIDText == "" || nickname == "" {
		return nil, false
	}

	userID, err := strconv.ParseInt(userIDText, 10, 64)
	if err != nil || userID <= 0 {
		return nil, false
	}

	return &MentionTarget{UserID: userID, Nickname: nickname}, true
}

func isOpenChat(meta *messageContext) bool {
	roomType := strings.TrimSpace(meta.roomType)
	if roomType != "" && strings.HasPrefix(strings.ToUpper(roomType), "O") {
		return true
	}

	return strings.TrimSpace(meta.roomLinkID) != ""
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

func (s *Service) isBannedUser(meta *messageContext) bool {
	if s == nil || len(s.bannedUserIDs) == 0 {
		return false
	}

	_, ok := s.bannedUserIDs[strings.TrimSpace(meta.userID)]

	return ok
}

func (s *Service) isImageQuotaExemptRoom(meta *messageContext) bool {
	if s == nil || len(s.imageQuotaExemptRooms) == 0 || meta == nil {
		return false
	}

	_, ok := s.imageQuotaExemptRooms[strings.TrimSpace(meta.roomID)]

	return ok
}

func (s *Service) isImageQuotaExemptUser(meta *messageContext) bool {
	if s == nil || len(s.imageQuotaExemptUsers) == 0 || meta == nil {
		return false
	}

	_, ok := s.imageQuotaExemptUsers[strings.TrimSpace(meta.userID)]

	return ok
}

func (s *Service) rejectIfBanned(meta *messageContext) bool {
	if !s.isBannedUser(meta) {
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

	if meta.threadID == "" {
		return false
	}

	if s.logger != nil {
		s.logger.Info(
			"draw_skipped_graft_not_ready",
			slog.String("room", meta.roomID),
			slog.String("thread_id", meta.threadID),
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
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("room_type", meta.roomType),
		slog.String("room_link_id", meta.roomLinkID),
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

func classifyGenerationError(err error) string {
	switch {
	case errors.Is(err, errInsufficientImageVisionBudget):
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
	if meta.activeSessionID != "" {
		parts := []string{meta.activeSessionID}
		if meta.sessionModel != "" {
			parts = append(parts, meta.sessionModel)
		}

		return "kakao:" + truncatedHash(strings.Join(parts, ":"))
	}

	parts := []string{
		strings.TrimSpace(meta.roomID),
		meta.sessionThreadKey(),
		strings.TrimSpace(meta.userID),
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
