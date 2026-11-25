package profile

import (
	"errors"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestListNicknameHistoryUsesLedgerBackedByTypeAPIBounded(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, testInitialNick, testCurrentNick, time.Date(2026, time.April, 24, 23, 34, 0, 0, types.KSTZone).Unix()),
		},
	}
	lookup := requireIrisProfileLookup(t, client)

	if _, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 5); err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	if client.latestCalls != 1 {
		t.Fatalf("latest nickname history calls = %d, want 1", client.latestCalls)
	}

	if client.latestUserID != 123 {
		t.Fatalf("latest userID = %d, want 123", client.latestUserID)
	}

	if client.latestEventType != iris.EventTypeMemberNicknameUpdated {
		t.Fatalf("latest eventType = %q, want %q", client.latestEventType, iris.EventTypeMemberNicknameUpdated)
	}

	if client.latestLimit != 5 {
		t.Fatalf("latest limit = %d, want 5", client.latestLimit)
	}
}

func TestListNicknameHistoryRejectsNonPositiveLimitWithoutCallingIris(t *testing.T) {
	t.Parallel()

	for _, limit := range []int{0, -1} {
		client := &stubIrisRoomClient{}
		lookup := requireIrisProfileLookup(t, client)

		got, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", limit)
		if !errors.Is(err, errNicknameHistoryLimitRequired) {
			t.Fatalf("ListNicknameHistory(limit=%d) error = %v, want %v", limit, err, errNicknameHistoryLimitRequired)
		}

		if got != nil {
			t.Fatalf("ListNicknameHistory(limit=%d) = %#v, want nil", limit, got)
		}

		if client.latestCalls != 0 {
			t.Fatalf("ListNicknameHistory(limit=%d) called Iris %d time(s), want 0", limit, client.latestCalls)
		}
	}
}
