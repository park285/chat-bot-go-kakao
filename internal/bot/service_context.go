package bot

import (
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile/designated"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func messageContextFromIncoming(msg *types.IncomingMessage) *types.MessageContext {
	if msg == nil {
		return &types.MessageContext{}
	}

	mentionTargets := mentions.NormalizedTargets(msg.Mentions)

	meta := &types.MessageContext{
		RoomID:              strings.TrimSpace(msg.RoomID),
		UserID:              strings.TrimSpace(msg.UserID),
		ChatLogID:           strings.TrimSpace(msg.ChatLogID),
		RoomType:            strings.TrimSpace(msg.RoomType),
		RoomLinkID:          strings.TrimSpace(msg.RoomLinkID),
		ThreadID:            strings.TrimSpace(msg.ThreadID),
		ObservedThreadID:    strings.TrimSpace(msg.ThreadID),
		SenderName:          strings.TrimSpace(msg.SenderName),
		Mentions:            mentionTargets,
		CanonicalMessageID:  strings.TrimSpace(msg.CanonicalMessageID),
		SourceCreatedAtMS:   msg.SourceCreatedAtMS,
		InboxAdmittedAt:     msg.InboxAdmittedAt,
		ProcessingStartedAt: msg.ProcessingStartedAt,
		ExecutionPartition:  msg.ExecutionPartition,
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

func isEmptyMessageContext(meta *types.MessageContext) bool {
	return meta.ChatLogID == "" && meta.ThreadID == "" && meta.UserID == "" && meta.RoomID == ""
}

func normalizeMessageThreadContext(meta *types.MessageContext) {
	if meta.ThreadID == "" && meta.ChatLogID != "" {
		meta.ThreadID = meta.ChatLogID
		meta.ThreadFromChatLogGraft = true

		if meta.ThreadScope == 0 {
			meta.ThreadScope = 2
		}
	}
}

func isOpenChatContext(meta *types.MessageContext) bool {
	if meta == nil {
		return false
	}

	roomType := strings.TrimSpace(meta.RoomType)
	if roomType != "" && strings.HasPrefix(strings.ToUpper(roomType), "O") {
		return true
	}

	return strings.TrimSpace(meta.RoomLinkID) != ""
}

func normalizeUserIDSet(userIDs []string) map[string]struct{} {
	return normalizeStringSet(userIDs)
}

func normalizeStringSet(values []string) map[string]struct{} {
	return types.NormalizeStringSet(values)
}

func normalizeRoomIDSet(roomIDs []string) map[string]struct{} {
	return normalizeStringSet(roomIDs)
}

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

func normalizeRoomScopedUserIntMap(flat map[string]int) map[string]map[string]int {
	if len(flat) == 0 {
		return nil
	}

	out := make(map[string]map[string]int)

	for composite, value := range flat {
		roomID, userID, ok := strings.Cut(strings.TrimSpace(composite), "/")
		if !ok {
			continue
		}

		roomID = strings.TrimSpace(roomID)
		userID = strings.TrimSpace(userID)

		if roomID == "" || userID == "" || value <= 0 {
			continue
		}

		if out[roomID] == nil {
			out[roomID] = make(map[string]int)
		}

		out[roomID][userID] = value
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

func logDesignatedNameIndexBuilt(logger *slog.Logger, scoped map[string]map[string]string, index designated.Index) {
	if logger == nil || len(index) == 0 {
		return
	}

	entries := 0

	for _, room := range scoped {
		entries += len(room)
	}

	distinctNames := 0

	for _, byName := range index {
		distinctNames += len(byName)
	}

	logger.Info("designated_name_index_built",
		slog.Int("rooms", len(index)),
		slog.Int("distinct_names", distinctNames),
		slog.Int("entries", entries),
	)
}

func isBannedUser(bannedUserIDs map[string]struct{}, meta *types.MessageContext) bool {
	if len(bannedUserIDs) == 0 {
		return false
	}

	_, ok := bannedUserIDs[strings.TrimSpace(meta.UserID)]

	return ok
}

func isBannedRoom(bannedRoomIDs map[string]struct{}, meta *types.MessageContext) bool {
	if len(bannedRoomIDs) == 0 {
		return false
	}

	_, ok := bannedRoomIDs[strings.TrimSpace(meta.RoomID)]

	return ok
}

func nicknameHistoryDisplayLimit(limits map[string]map[string]int, roomID, userID string) int {
	if len(limits) == 0 {
		return 0
	}

	roomLimits := limits[strings.TrimSpace(roomID)]
	if len(roomLimits) == 0 {
		return 0
	}

	return roomLimits[strings.TrimSpace(userID)]
}

func isImageQuotaExemptRoom(imageQuotaExemptRooms map[string]struct{}, meta *types.MessageContext) bool {
	if len(imageQuotaExemptRooms) == 0 || meta == nil {
		return false
	}

	_, ok := imageQuotaExemptRooms[strings.TrimSpace(meta.RoomID)]

	return ok
}

func isImageQuotaExemptUser(imageQuotaExemptUsers map[string]struct{}, meta *types.MessageContext) bool {
	if len(imageQuotaExemptUsers) == 0 || meta == nil {
		return false
	}

	_, ok := imageQuotaExemptUsers[strings.TrimSpace(meta.UserID)]

	return ok
}

func (s *Service) rejectIfBanned(meta *types.MessageContext) bool {
	if s == nil {
		return false
	}

	if isBannedUser(s.bannedUserIDs, meta) {
		s.observeIgnoredCommand()
		logBannedUser(s.logger, meta)

		return true
	}

	if isBannedRoom(s.bannedRoomIDs, meta) {
		s.observeIgnoredCommand()
		logBannedRoom(s.logger, meta)

		return true
	}

	return false
}

func (s *Service) skipThreadedImageIfGraftNotReady(meta *types.MessageContext) bool {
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

func logBannedUser(logger *slog.Logger, meta *types.MessageContext) {
	if logger == nil {
		return
	}

	logger.Info(
		"bot_ask_rejected_banned_user",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("room_type", meta.RoomType),
		slog.String("chat_log_id", meta.ChatLogID),
	)
}

func logBannedRoom(logger *slog.Logger, meta *types.MessageContext) {
	if logger == nil {
		return
	}

	logger.Info(
		"bot_ask_rejected_banned_room",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("room_type", meta.RoomType),
		slog.String("chat_log_id", meta.ChatLogID),
	)
}
