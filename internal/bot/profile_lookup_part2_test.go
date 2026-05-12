package bot

import (
	"strconv"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
)

func TestIrisProfileLookupListNicknameHistoriesByNicknameMatchesOnlyLatestNickname(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, 123, "초기닉", "거쳐간닉", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()),
			nicknameChangeRoomEvent(2, 123, "거쳐간닉", "현재닉", time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()),
		},
	}
	lookup := NewIrisProfileLookup(client)

	past, err := lookup.listNicknameHistoriesByNickname(t.Context(), "18478615493603057", "거쳐간닉", 0)
	if err != nil {
		t.Fatalf("listNicknameHistoriesByNickname(past) error = %v", err)
	}

	if len(past) != 0 {
		t.Fatalf("listNicknameHistoriesByNickname(past) = %#v, want none", past)
	}

	current, err := lookup.listNicknameHistoriesByNickname(t.Context(), "18478615493603057", "현재닉", 0)
	if err != nil {
		t.Fatalf("listNicknameHistoriesByNickname(current) error = %v", err)
	}

	if len(current) != 1 || current[0].UserID != "123" {
		t.Fatalf("listNicknameHistoriesByNickname(current) = %#v, want user 123", current)
	}
}

func newTestIrisProfileLookup() (string, profileLookupClient) {
	nickname := "카푸"
	profileURL := "https://example.com/profile.png"
	lookup := NewIrisProfileLookup(&stubIrisRoomClient{
		members: &iris.MemberListResponse{
			Members: []iris.MemberInfo{{
				UserID:          6729110572752592365,
				Nickname:        &nickname,
				ProfileImageURL: &profileURL,
			}},
		},
	})

	return profileURL, lookup
}

func nicknameChangeRoomEvent(id, userID int64, previousDisplayName, currentDisplayName string, timestamp int64) iris.RoomEventRecord {
	return iris.RoomEventRecord{
		ID:        id,
		ChatID:    18478615493603057,
		EventType: memberNicknameUpdatedEventType,
		UserID:    userID,
		Payload:   `{"type":"member_nickname_updated","sourceLogId":` + strconv.FormatInt(id, 10) + `,"chatId":18478615493603057,"userId":` + strconv.FormatInt(userID, 10) + `,"previousDisplayName":"` + previousDisplayName + `","currentDisplayName":"` + currentDisplayName + `","createdAtMs":` + strconv.FormatInt(timestamp*1000, 10) + `}`,
		CreatedAt: timestamp,
	}
}
