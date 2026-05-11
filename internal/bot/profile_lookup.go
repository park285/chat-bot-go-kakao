package bot

import (
	"context"
	"errors"
	"fmt"
	"sort"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

var (
	errProfileLookupUnavailable = errors.New("profile lookup unavailable")
	errProfileImageNotFound     = errors.New("profile image not found")
)

type profileLookupClient interface {
	LookupProfileImages(ctx context.Context, roomID, userID string) ([]string, error)
	ListMembersByNickname(ctx context.Context, roomID, nickname string) ([]nicknameMember, error)
	ListMembersByUserID(ctx context.Context, roomID string, userIDs []string) ([]nicknameMember, error)
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
	listNicknameHistoriesByNickname(ctx context.Context, roomID, nickname string, limit int) ([]nicknameLookupResult, error)
}

type NicknameHistoryStore interface {
	SaveNicknameHistory(ctx context.Context, roomID, userID string, entry NicknameHistoryEntry) error
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
}

type nicknameUpdateStore interface {
	SaveNicknameUpdate(ctx context.Context, event *NicknameUpdateRecord) (bool, error)
}

type irisRoomClient interface {
	GetMembers(ctx context.Context, chatID int64) (*iris.MemberListResponse, error)
	GetRoomInfo(ctx context.Context, chatID int64) (*iris.RoomInfoResponse, error)
	GetRoomEvents(ctx context.Context, chatID int64, limit int, after int64) ([]iris.RoomEventRecord, error)
}

type irisProfileLookup struct {
	client irisRoomClient
}

type NicknameHistoryEntry struct {
	OldNickname string
	NewNickname string
	Timestamp   int64
}

type NicknameUpdateRecord struct {
	ChatID              string
	UserID              string
	PreviousDisplayName string
	CurrentDisplayName  string
	SourceLogID         int64
	CreatedAtMs         int64
}

type nicknameMember struct {
	UserID   string
	Nickname string
}

func NewIrisProfileLookup(client irisRoomClient) profileLookupClient {
	if client == nil {
		return nil
	}

	return &irisProfileLookup{client: client}
}

func (l *irisProfileLookup) LookupProfileImages(ctx context.Context, roomID, userID string) ([]string, error) {
	chatID, err := l.parseChatID(roomID)
	if err != nil {
		return nil, fmt.Errorf("resolve chat id for profile image lookup: %w", err)
	}

	target := strings.TrimSpace(userID)
	if target == "" {
		return nil, errProfileImageNotFound
	}

	members, err := l.client.GetMembers(ctx, chatID)
	if err != nil {
		return nil, fmt.Errorf("get room members: %w", err)
	}

	if members == nil {
		return nil, errProfileImageNotFound
	}

	if imageURLs, matched := profileImageURLsByUserID(members.Members, target); matched {
		if len(imageURLs) == 0 {
			return nil, errProfileImageNotFound
		}

		return imageURLs, nil
	}

	imageURLs, matched := profileImageURLsByNickname(members.Members, target)
	if matched {
		if len(imageURLs) == 0 {
			return nil, errProfileImageNotFound
		}

		return imageURLs, nil
	}

	if isNumericProfileTarget(target) {
		return nil, errProfileImageNotFound
	}

	if imageURL, err := l.openLinkProfileImageURL(ctx, chatID, target); err != nil {
		return nil, fmt.Errorf("get open link profile image: %w", err)
	} else if imageURL != "" {
		return []string{imageURL}, nil
	}

	return nil, errProfileImageNotFound
}

func profileImageURLsByUserID(members []iris.MemberInfo, target string) ([]string, bool) {
	for i := range members {
		member := members[i]
		if strconv.FormatInt(member.UserID, 10) != target {
			continue
		}

		imageURL := profileImageURLFromMember(member)
		if imageURL == "" {
			return nil, true
		}

		return []string{imageURL}, true
	}

	return nil, false
}

func isNumericProfileTarget(target string) bool {
	for _, char := range target {
		if char < '0' || char > '9' {
			return false
		}
	}

	return target != ""
}

func profileImageURLsByNickname(members []iris.MemberInfo, target string) ([]string, bool) {
	imageURLs := make([]string, 0, 1)
	matched := false

	for i := range members {
		member := members[i]
		if member.Nickname == nil || strings.TrimSpace(*member.Nickname) != target {
			continue
		}

		matched = true

		if imageURL := profileImageURLFromMember(member); imageURL != "" {
			imageURLs = append(imageURLs, imageURL)
		}
	}

	return imageURLs, matched
}

func profileImageURLFromMember(member iris.MemberInfo) string {
	if member.ProfileImageURL == nil {
		return ""
	}

	return strings.TrimSpace(*member.ProfileImageURL)
}

func (l *irisProfileLookup) openLinkProfileImageURL(ctx context.Context, chatID int64, target string) (string, error) {
	roomInfo, err := l.client.GetRoomInfo(ctx, chatID)
	if err != nil {
		return "", fmt.Errorf("get room info: %w", err)
	}

	if roomInfo == nil || roomInfo.OpenLink == nil || roomInfo.OpenLink.Name == nil {
		return "", nil
	}

	if *roomInfo.OpenLink.Name != target || roomInfo.OpenLink.ProfileImageURL == nil {
		return "", nil
	}

	return strings.TrimSpace(*roomInfo.OpenLink.ProfileImageURL), nil
}

func (l *irisProfileLookup) ListMembersByNickname(ctx context.Context, roomID, nickname string) ([]nicknameMember, error) {
	chatID, err := l.parseChatID(roomID)
	if err != nil {
		return nil, fmt.Errorf("resolve chat id for nickname member lookup: %w", err)
	}

	target := strings.TrimSpace(nickname)
	if target == "" {
		return nil, nil
	}

	members, err := l.client.GetMembers(ctx, chatID)
	if err != nil {
		return nil, fmt.Errorf("get room members: %w", err)
	}

	if members == nil {
		return nil, nil
	}

	matches := make([]nicknameMember, 0)

	for i := range members.Members {
		member := members.Members[i]
		if member.Nickname == nil || strings.TrimSpace(*member.Nickname) != target {
			continue
		}

		matches = append(matches, nicknameMember{
			UserID:   strconv.FormatInt(member.UserID, 10),
			Nickname: strings.TrimSpace(*member.Nickname),
		})
	}

	return matches, nil
}

func (l *irisProfileLookup) ListMembersByUserID(ctx context.Context, roomID string, userIDs []string) ([]nicknameMember, error) {
	chatID, err := l.parseChatID(roomID)
	if err != nil {
		return nil, fmt.Errorf("resolve chat id for user member lookup: %w", err)
	}

	targets := normalizeStringSet(userIDs)
	if len(targets) == 0 {
		return nil, nil
	}

	members, err := l.client.GetMembers(ctx, chatID)
	if err != nil {
		return nil, fmt.Errorf("get room members: %w", err)
	}

	if members == nil {
		return nil, nil
	}

	matches := make([]nicknameMember, 0, len(targets))
	for i := range members.Members {
		member := members.Members[i]
		userID := strconv.FormatInt(member.UserID, 10)
		if _, ok := targets[userID]; !ok {
			continue
		}

		nickname := ""
		if member.Nickname != nil {
			nickname = strings.TrimSpace(*member.Nickname)
		}

		matches = append(matches, nicknameMember{
			UserID:   userID,
			Nickname: nickname,
		})
	}

	return matches, nil
}

func (l *irisProfileLookup) ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error) {
	chatID, err := l.parseChatID(roomID)
	if err != nil {
		return nil, fmt.Errorf("resolve chat id for nickname history lookup: %w", err)
	}

	targetUserID, err := strconv.ParseInt(strings.TrimSpace(userID), 10, 64)
	if err != nil {
		return nil, fmt.Errorf("parse target user id: %w", err)
	}

	limits := nicknameHistoryLimits(limit)

	records, err := l.listNicknameHistoryRecords(ctx, chatID, limits)
	if err != nil {
		return nil, fmt.Errorf("get room events: %w", err)
	}

	history := make([]NicknameHistoryEntry, 0, len(records))
	for i := range records {
		record := records[i]
		if record.EventType != memberNicknameUpdatedEventType {
			continue
		}

		recordUserID, entry, ok := nicknameHistoryRecordFromRoomEvent(record)
		if !ok || recordUserID != targetUserID {
			continue
		}

		history = append(history, entry)
	}

	sortNicknameHistory(history)

	if limits.resultLimit > 0 && len(history) > limits.resultLimit {
		history = history[:limits.resultLimit]
	}

	return history, nil
}

//nolint:funlen // Iris 이벤트를 한 번 읽어 사용자별 이력과 매칭 유저를 함께 계산한다.
func (l *irisProfileLookup) listNicknameHistoriesByNickname(ctx context.Context, roomID, nickname string, limit int) ([]nicknameLookupResult, error) {
	chatID, err := l.parseChatID(roomID)
	if err != nil {
		return nil, fmt.Errorf("resolve chat id for nickname history lookup: %w", err)
	}

	target := strings.TrimSpace(nickname)
	if target == "" {
		return nil, nil
	}

	limits := nicknameHistoryLimits(limit)

	records, err := l.listNicknameHistoryRecords(ctx, chatID, limits)
	if err != nil {
		return nil, fmt.Errorf("get room events: %w", err)
	}

	historiesByUserID := make(map[string][]NicknameHistoryEntry)

	for i := range records {
		record := records[i]
		if record.EventType != memberNicknameUpdatedEventType {
			continue
		}

		userID, entry, ok := nicknameHistoryRecordFromRoomEvent(record)
		if !ok {
			continue
		}

		resolvedUserID := strconv.FormatInt(userID, 10)

		historiesByUserID[resolvedUserID] = append(historiesByUserID[resolvedUserID], entry)

	}

	results := make([]nicknameLookupResult, 0, len(historiesByUserID))
	for userID := range historiesByUserID {
		history := historiesByUserID[userID]
		sortNicknameHistory(history)
		if strings.TrimSpace(latestNicknameFromHistory(history)) != target {
			continue
		}

		if limits.resultLimit > 0 && len(history) > limits.resultLimit {
			history = history[:limits.resultLimit]
		}

		results = append(results, nicknameLookupResult{
			UserID:   userID,
			Nickname: latestNicknameFromHistory(history),
			History:  history,
		})
	}

	sort.SliceStable(results, func(i, j int) bool {
		return latestNicknameHistoryTimestamp(results[i].History) > latestNicknameHistoryTimestamp(results[j].History)
	})

	return results, nil
}

func nicknameHistoryRecordFromRoomEvent(record iris.RoomEventRecord) (int64, NicknameHistoryEntry, bool) {
	var payload memberNicknameUpdatedEvent
	if err := jsonx.Unmarshal([]byte(record.Payload), &payload); err != nil {
		return 0, NicknameHistoryEntry{}, false
	}

	userID := record.UserID
	if payload.UserID > 0 {
		userID = payload.UserID
	}

	if userID <= 0 {
		return 0, NicknameHistoryEntry{}, false
	}

	entry := NicknameHistoryEntry{
		OldNickname: strings.TrimSpace(payload.PreviousDisplayName),
		NewNickname: strings.TrimSpace(payload.CurrentDisplayName),
		Timestamp:   normalizeEventTimestamp(payload.CreatedAtMs),
	}

	if strings.TrimSpace(entry.OldNickname) == "" && strings.TrimSpace(entry.NewNickname) == "" {
		return 0, NicknameHistoryEntry{}, false
	}

	return userID, entry, true
}

func sortNicknameHistory(history []NicknameHistoryEntry) {
	sort.SliceStable(history, func(i, j int) bool {
		return normalizeEventTimestamp(history[i].Timestamp) > normalizeEventTimestamp(history[j].Timestamp)
	})
}

func latestNicknameFromHistory(history []NicknameHistoryEntry) string {
	if len(history) == 0 {
		return ""
	}

	if nickname := strings.TrimSpace(history[0].NewNickname); nickname != "" {
		return nickname
	}

	return strings.TrimSpace(history[0].OldNickname)
}

func latestNicknameHistoryTimestamp(history []NicknameHistoryEntry) int64 {
	if len(history) == 0 {
		return 0
	}

	return normalizeEventTimestamp(history[0].Timestamp)
}

type nicknameHistoryLimitConfig struct {
	eventScanLimit int
	resultLimit    int
	fetchAll       bool
}

func nicknameHistoryLimits(limit int) nicknameHistoryLimitConfig {
	if limit <= 0 {
		return nicknameHistoryLimitConfig{eventScanLimit: 1000, fetchAll: true}
	}

	return nicknameHistoryLimitConfig{
		eventScanLimit: max(limit*20, 200),
		resultLimit:    limit,
	}
}

func (l *irisProfileLookup) listNicknameHistoryRecords(ctx context.Context, chatID int64, limits nicknameHistoryLimitConfig) ([]iris.RoomEventRecord, error) {
	if !limits.fetchAll {
		records, err := l.client.GetRoomEvents(ctx, chatID, limits.eventScanLimit, 0)
		if err != nil {
			return nil, fmt.Errorf("get bounded room events: %w", err)
		}

		return records, nil
	}

	records := make([]iris.RoomEventRecord, 0, limits.eventScanLimit)
	after := int64(0)

	for {
		page, err := l.client.GetRoomEvents(ctx, chatID, limits.eventScanLimit, after)
		if err != nil {
			return nil, fmt.Errorf("get paged room events after %d: %w", after, err)
		}

		records = append(records, page...)
		if len(page) < limits.eventScanLimit {
			return records, nil
		}

		nextAfter := maxRoomEventID(page)
		if nextAfter <= after {
			return records, nil
		}

		after = nextAfter
	}
}

func maxRoomEventID(records []iris.RoomEventRecord) int64 {
	var maxID int64

	for i := range records {
		if records[i].ID > maxID {
			maxID = records[i].ID
		}
	}

	return maxID
}

func (l *irisProfileLookup) parseChatID(roomID string) (int64, error) {
	if l == nil || l.client == nil {
		return 0, errProfileLookupUnavailable
	}

	chatID, err := strconv.ParseInt(strings.TrimSpace(roomID), 10, 64)
	if err != nil {
		return 0, fmt.Errorf("parse room id: %w", err)
	}

	return chatID, nil
}
