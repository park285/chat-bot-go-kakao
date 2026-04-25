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
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
}

type NicknameHistoryStore interface {
	SaveNicknameHistory(ctx context.Context, roomID, userID string, entry NicknameHistoryEntry) error
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
}

type irisRoomClient interface {
	GetMembers(ctx context.Context, chatID int64) (*iris.MemberListResponse, error)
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

	imageURLs := profileImageURLsByNickname(members.Members, target)

	if len(imageURLs) == 0 {
		return nil, errProfileImageNotFound
	}

	return imageURLs, nil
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

func profileImageURLsByNickname(members []iris.MemberInfo, target string) []string {
	imageURLs := make([]string, 0, 1)

	for i := range members {
		member := members[i]
		if member.Nickname == nil || strings.TrimSpace(*member.Nickname) != target {
			continue
		}

		if imageURL := profileImageURLFromMember(member); imageURL != "" {
			imageURLs = append(imageURLs, imageURL)
		}
	}

	return imageURLs
}

func profileImageURLFromMember(member iris.MemberInfo) string {
	if member.ProfileImageURL == nil {
		return ""
	}

	return strings.TrimSpace(*member.ProfileImageURL)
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

//nolint:gocognit // 이벤트 페이지를 읽고 대상 유저 history만 남기는 경로를 한곳에 둔다.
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
		if record.EventType != memberIdentityEventNicknameChange || record.UserID != targetUserID {
			continue
		}

		var payload iris.NicknameChangeEvent
		if unmarshalErr := jsonx.Unmarshal([]byte(record.Payload), &payload); unmarshalErr != nil {
			continue
		}

		entry := NicknameHistoryEntry{Timestamp: payload.Timestamp}
		if payload.OldNickname != nil {
			entry.OldNickname = strings.TrimSpace(*payload.OldNickname)
		}

		if payload.NewNickname != nil {
			entry.NewNickname = strings.TrimSpace(*payload.NewNickname)
		}

		history = append(history, entry)
	}

	sort.Slice(history, func(i, j int) bool {
		return history[i].Timestamp > history[j].Timestamp
	})

	if limits.resultLimit > 0 && len(history) > limits.resultLimit {
		history = history[:limits.resultLimit]
	}

	return history, nil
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
