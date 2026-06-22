package profile

import (
	"cmp"
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"
)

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

	records, err := l.listNicknameHistoryRecords(ctx, chatID, &targetUserID, limits)
	if err != nil {
		return nil, fmt.Errorf("get room events: %w", err)
	}

	history := make([]NicknameHistoryEntry, 0, len(records))
	for i := range records {
		record := records[i]
		if record.EventType != iris.EventTypeMemberNicknameUpdated {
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

// SearchNicknameByExact는 닉네임 변경 이력에서 과거·현재 닉이 target과 정확히 일치하는
// 멤버를 찾아 각 멤버의 전체 이력과 현재 닉(이력상 최신값)을 반환한다. 역방향 닉 검색의
// 과거닉 소스를 담당한다.
func (l *irisProfileLookup) SearchNicknameByExact(ctx context.Context, roomID, nickname string) ([]NicknameLookupResult, error) {
	chatID, err := l.parseChatID(roomID)
	if err != nil {
		return nil, fmt.Errorf("resolve chat id for nickname search: %w", err)
	}

	target := strings.TrimSpace(nickname)
	if target == "" {
		return nil, nil
	}

	if results, hit := l.lookupProjection(ctx, roomID, target); hit && len(results) > 0 {
		return results, nil
	}

	if searchClient, ok := l.client.(irisNicknameHistorySearchClient); ok {
		results, head, truncated, searchErr := searchNicknameByExactViaIris(ctx, searchClient, chatID, target)
		if searchErr != nil {
			return nil, fmt.Errorf("iris nickname exact search: %w", searchErr)
		}

		l.writeThroughProjection(ctx, roomID, head, target, results, !truncated)

		return results, nil
	}

	results, err := l.searchNicknameByExactViaEventScan(ctx, chatID, target)
	if err != nil {
		return nil, fmt.Errorf("nickname exact search via event scan: %w", err)
	}

	return results, nil
}

func (l *irisProfileLookup) lookupProjection(ctx context.Context, roomID, target string) ([]NicknameLookupResult, bool) {
	if l.projection == nil {
		return nil, false
	}

	results, hit, err := l.projection.Lookup(ctx, roomID, target)
	if err != nil {
		l.logProjection("nickname_projection_lookup_failed", roomID, err)

		return nil, false
	}

	return results, hit
}

func (l *irisProfileLookup) writeThroughProjection(ctx context.Context, roomID string, durableHead int64, query string, results []NicknameLookupResult, complete bool) {
	if l.projection == nil {
		return
	}

	if err := l.projection.WriteThrough(ctx, roomID, irisNicknameSearchResult{
		complete:               complete,
		durableHeadSourceLogID: durableHead,
		query:                  query,
		matches:                results,
	}); err != nil {
		l.logProjection("nickname_projection_write_through_failed", roomID, err)
	}
}

func (l *irisProfileLookup) logProjection(msg, roomID string, err error) {
	if l.logger == nil {
		return
	}

	l.logger.Warn(msg, slog.String("room", roomID), slog.Any("error", err))
}

const nicknameExactSearchLimit = 50

func searchNicknameByExactViaIris(ctx context.Context, client irisNicknameHistorySearchClient, chatID int64, target string) ([]NicknameLookupResult, int64, bool, error) {
	resp, err := client.SearchNicknameHistoryExact(ctx, chatID, target, nicknameExactSearchLimit)
	if err != nil {
		return nil, 0, false, fmt.Errorf("search nickname history exact: %w", err)
	}

	if resp == nil || !resp.Complete {
		return nil, 0, false, fmt.Errorf("nickname history search incomplete for chat %d: %w", chatID, errNicknameSearchIncomplete)
	}

	results := make([]NicknameLookupResult, 0, len(resp.Matches))
	for i := range resp.Matches {
		match := resp.Matches[i]
		if match.UserID <= 0 {
			continue
		}

		history := nicknameHistoryFromSearchMatch(match)
		sortNicknameHistory(history)

		results = append(results, NicknameLookupResult{
			UserID:   strconv.FormatInt(match.UserID, 10),
			Nickname: latestNicknameFromHistory(history),
			History:  history,
		})
	}

	sortNicknameLookupResults(results)

	return results, resp.DurableHeadSourceLogID, resp.Truncated, nil
}

func nicknameHistoryFromSearchMatch(match iris.NicknameHistorySearchMatch) []NicknameHistoryEntry {
	history := make([]NicknameHistoryEntry, 0, len(match.History))
	for i := range match.History {
		entry := match.History[i]

		old := strings.TrimSpace(entry.PreviousDisplayName)
		current := strings.TrimSpace(entry.CurrentDisplayName)

		if old == "" && current == "" {
			continue
		}

		history = append(history, NicknameHistoryEntry{
			OldNickname: old,
			NewNickname: current,
			Timestamp:   NormalizeEventTimestamp(entry.CreatedAtMs),
		})
	}

	return history
}

func (l *irisProfileLookup) searchNicknameByExactViaEventScan(ctx context.Context, chatID int64, target string) ([]NicknameLookupResult, error) {
	records, err := l.listNicknameHistoryRecords(ctx, chatID, nil, nicknameHistoryLimits(0))
	if err != nil {
		return nil, fmt.Errorf("get room events: %w", err)
	}

	historiesByUserID := make(map[string][]NicknameHistoryEntry)

	for i := range records {
		record := records[i]
		if record.EventType != iris.EventTypeMemberNicknameUpdated {
			continue
		}

		userID, entry, ok := nicknameHistoryRecordFromRoomEvent(record)
		if !ok {
			continue
		}

		resolvedUserID := strconv.FormatInt(userID, 10)

		historiesByUserID[resolvedUserID] = append(historiesByUserID[resolvedUserID], entry)
	}

	results := make([]NicknameLookupResult, 0, len(historiesByUserID))
	for userID := range historiesByUserID {
		history := historiesByUserID[userID]
		sortNicknameHistory(history)

		if !nicknameHistoryContains(history, target) {
			continue
		}

		results = append(results, NicknameLookupResult{
			UserID:   userID,
			Nickname: latestNicknameFromHistory(history),
			History:  history,
		})
	}

	sortNicknameLookupResults(results)

	return results, nil
}

func sortNicknameLookupResults(results []NicknameLookupResult) {
	slices.SortStableFunc(results, func(a, b NicknameLookupResult) int {
		return cmp.Compare(latestNicknameHistoryTimestamp(b.History), latestNicknameHistoryTimestamp(a.History))
	})
}

func nicknameHistoryContains(history []NicknameHistoryEntry, target string) bool {
	for i := range history {
		if strings.TrimSpace(history[i].OldNickname) == target || strings.TrimSpace(history[i].NewNickname) == target {
			return true
		}
	}

	return false
}

func nicknameHistoryRecordFromRoomEvent(record iris.RoomEventRecord) (int64, NicknameHistoryEntry, bool) {
	var payload iris.MemberNicknameUpdatedEvent

	if err := json.Unmarshal([]byte(record.Payload), &payload); err != nil {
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
		Timestamp:   NormalizeEventTimestamp(payload.CreatedAtMs),
	}

	if strings.TrimSpace(entry.OldNickname) == "" && strings.TrimSpace(entry.NewNickname) == "" {
		return 0, NicknameHistoryEntry{}, false
	}

	return userID, entry, true
}

func sortNicknameHistory(history []NicknameHistoryEntry) {
	slices.SortStableFunc(history, func(a, b NicknameHistoryEntry) int {
		return cmp.Compare(NormalizeEventTimestamp(b.Timestamp), NormalizeEventTimestamp(a.Timestamp))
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

	return NormalizeEventTimestamp(history[0].Timestamp)
}

type nicknameHistoryLimitConfig struct {
	eventScanLimit int
	resultLimit    int
	fetchAll       bool
}

const irisRoomEventsPageLimit = 500

func nicknameHistoryLimits(limit int) nicknameHistoryLimitConfig {
	if limit <= 0 {
		return nicknameHistoryLimitConfig{eventScanLimit: irisRoomEventsPageLimit, fetchAll: true}
	}

	return nicknameHistoryLimitConfig{
		eventScanLimit: min(max(limit*20, 200), irisRoomEventsPageLimit),
		resultLimit:    limit,
	}
}

func (l *irisProfileLookup) listNicknameHistoryRecords(ctx context.Context, chatID int64, userID *int64, limits nicknameHistoryLimitConfig) ([]iris.RoomEventRecord, error) {
	if limits.resultLimit > 0 && userID != nil {
		if client, ok := l.client.(irisLatestRoomUserEventsByTypeClient); ok {
			records, err := client.GetLatestRoomUserEventsByType(ctx, chatID, *userID, iris.EventTypeMemberNicknameUpdated, limits.resultLimit)
			if err != nil {
				return nil, fmt.Errorf("get latest bounded user nickname events: %w", err)
			}

			return records, nil
		}
	}

	if !limits.fetchAll {
		records, err := l.client.GetRoomEventsByType(ctx, chatID, iris.EventTypeMemberNicknameUpdated, limits.eventScanLimit, 0)
		if err != nil {
			return nil, fmt.Errorf("get bounded room events: %w", err)
		}

		return records, nil
	}

	records, err := fetchAllRoomEvents(ctx, l.client, chatID)
	if err != nil {
		return nil, fmt.Errorf("fetch all room events: %w", err)
	}

	return records, nil
}

func fetchAllRoomEvents(ctx context.Context, client IrisRoomClient, chatID int64) ([]iris.RoomEventRecord, error) {
	records := make([]iris.RoomEventRecord, 0, irisRoomEventsPageLimit)
	after := int64(0)

	for {
		page, err := client.GetRoomEventsByType(ctx, chatID, iris.EventTypeMemberNicknameUpdated, irisRoomEventsPageLimit, after)
		if err != nil {
			return nil, fmt.Errorf("get paged room events after %d: %w", after, err)
		}

		records = append(records, page...)
		if len(page) < irisRoomEventsPageLimit {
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
