package profile

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/v2/iris"
)

var (
	ErrProfileLookupUnavailable = errors.New("profile lookup unavailable")
	ErrProfileImageNotFound     = errors.New("profile image not found")

	errNicknameSearchIncomplete = errors.New("nickname history search did not complete")
)

type IrisRoomClient interface {
	GetMembers(ctx context.Context, chatID int64) (*iris.MemberListResponse, error)
	GetRoomEvents(ctx context.Context, chatID int64, limit int, after int64) ([]iris.RoomEventRecord, error)
	GetRoomEventsByType(ctx context.Context, chatID int64, eventType string, limit int, after int64) ([]iris.RoomEventRecord, error)
}

type irisLatestRoomUserEventsByTypeClient interface {
	GetLatestRoomUserEventsByType(ctx context.Context, chatID, userID int64, eventType string, limit int) ([]iris.RoomEventRecord, error)
}

type irisProfileRefreshRoomClient interface {
	GetMembersWithProfileRefresh(ctx context.Context, chatID, profileUserID int64) (*iris.MemberListResponse, error)
}

type irisProfileLookup struct {
	client     IrisRoomClient
	projection NicknameProjectionStore
	logger     *slog.Logger
}

type IrisProfileLookupOption func(*irisProfileLookup)

func WithNicknameProjection(store NicknameProjectionStore, logger *slog.Logger) IrisProfileLookupOption {
	return func(l *irisProfileLookup) {
		l.projection = store
		l.logger = logger
	}
}

func NewIrisProfileLookup(client IrisRoomClient, opts ...IrisProfileLookupOption) LookupClient {
	if client == nil {
		return nil
	}

	l := &irisProfileLookup{client: client}

	for _, opt := range opts {
		opt(l)
	}

	return l
}

func (l *irisProfileLookup) LookupProfileImages(ctx context.Context, roomID, userID string) ([]string, error) {
	chatID, err := l.parseChatID(roomID)
	if err != nil {
		return nil, fmt.Errorf("resolve chat id for profile image lookup: %w", err)
	}

	target := strings.TrimSpace(userID)
	if target == "" {
		return nil, ErrProfileImageNotFound
	}

	targetUserID, err := strconv.ParseInt(target, 10, 64)
	if err != nil || targetUserID <= 0 {
		return nil, ErrProfileImageNotFound
	}

	members, err := l.getMembersForProfileLookup(ctx, chatID, targetUserID)
	if err != nil {
		return nil, fmt.Errorf("get room members: %w", err)
	}

	if members == nil {
		return nil, ErrProfileImageNotFound
	}

	imageURLs, matched := profileImageURLsByUserID(members.Members, target)
	if !matched || len(imageURLs) == 0 {
		return nil, ErrProfileImageNotFound
	}

	return imageURLs, nil
}

func (l *irisProfileLookup) getMembersForProfileLookup(ctx context.Context, chatID, targetUserID int64) (*iris.MemberListResponse, error) {
	if refreshClient, ok := l.client.(irisProfileRefreshRoomClient); ok {
		members, err := refreshClient.GetMembersWithProfileRefresh(ctx, chatID, targetUserID)
		if err != nil {
			return nil, fmt.Errorf("get members with profile refresh: %w", err)
		}

		return members, nil
	}

	members, err := l.client.GetMembers(ctx, chatID)
	if err != nil {
		return nil, fmt.Errorf("get members: %w", err)
	}

	return members, nil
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

func profileImageURLFromMember(member iris.MemberInfo) string {
	if member.ProfileImageURL == nil {
		return ""
	}

	return strings.TrimSpace(*member.ProfileImageURL)
}

func (l *irisProfileLookup) ListMembers(ctx context.Context, roomID string) ([]NicknameMember, error) {
	chatID, err := l.parseChatID(roomID)
	if err != nil {
		return nil, fmt.Errorf("resolve chat id for member listing: %w", err)
	}

	members, err := l.client.GetMembers(ctx, chatID)
	if err != nil {
		return nil, fmt.Errorf("get room members: %w", err)
	}

	if members == nil {
		return nil, nil
	}

	out := make([]NicknameMember, 0, len(members.Members))

	for i := range members.Members {
		member := members.Members[i]

		nickname := ""

		if member.Nickname != nil {
			nickname = strings.TrimSpace(*member.Nickname)
		}

		out = append(out, NicknameMember{
			UserID:   strconv.FormatInt(member.UserID, 10),
			Nickname: nickname,
		})
	}

	return out, nil
}

func (l *irisProfileLookup) ListMembersByUserID(ctx context.Context, roomID string, userIDs []string) ([]NicknameMember, error) {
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

	matches := make([]NicknameMember, 0, len(targets))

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

		matches = append(matches, NicknameMember{
			UserID:   userID,
			Nickname: nickname,
		})
	}

	return matches, nil
}

func (l *irisProfileLookup) parseChatID(roomID string) (int64, error) {
	if l == nil || l.client == nil {
		return 0, ErrProfileLookupUnavailable
	}

	chatID, err := strconv.ParseInt(strings.TrimSpace(roomID), 10, 64)
	if err != nil {
		return 0, fmt.Errorf("parse room id: %w", err)
	}

	return chatID, nil
}
