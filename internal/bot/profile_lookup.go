package bot

import (
	"context"
	"errors"
	"fmt"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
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

type NicknameHistoryEntry = chatstats.NicknameHistoryEntry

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
