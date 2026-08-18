package profile

import (
	"context"
	"errors"
	"slices"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

type stubNicknameHistorySearchClient struct {
	stubIrisRoomClient

	resp        *iris.NicknameHistorySearchResponse
	respByName  map[string]*iris.NicknameHistorySearchResponse
	err         error
	searchCalls int
	gotName     string
	gotLimit    int
}

func (s *stubNicknameHistorySearchClient) SearchNicknameHistoryExact(_ context.Context, _ int64, name string, limit int) (*iris.NicknameHistorySearchResponse, error) {
	s.searchCalls++

	s.gotName = name
	s.gotLimit = limit

	if s.err != nil {
		return nil, s.err
	}

	if s.respByName != nil {
		return s.respByName[name], nil
	}

	return s.resp, nil
}

func assertNicknameLookupResultsEqual(t *testing.T, got, want []NicknameLookupResult) {
	t.Helper()

	if len(got) != len(want) {
		t.Fatalf("results = %#v, want %#v", got, want)
	}

	for i := range want {
		if got[i].UserID != want[i].UserID || got[i].Nickname != want[i].Nickname {
			t.Fatalf("results[%d] = %#v, want %#v", i, got[i], want[i])
		}

		if !slices.Equal(got[i].History, want[i].History) {
			t.Fatalf("results[%d].History = %#v, want %#v", i, got[i].History, want[i].History)
		}
	}
}

type nicknameSearchFastPathCase struct {
	name        string
	resp        *iris.NicknameHistorySearchResponse
	err         error
	wantErr     bool
	wantResults []NicknameLookupResult
}

func nicknameSearchFastPathCases() []nicknameSearchFastPathCase {
	return []nicknameSearchFastPathCase{
		{
			name: "complete with one match",
			resp: &iris.NicknameHistorySearchResponse{
				Complete: true,
				Matches: []iris.NicknameHistorySearchMatch{
					{
						UserID:         123,
						LatestNickname: testCurrentNick,
						History: []iris.NicknameHistoryEntry{
							{PreviousDisplayName: testInitialNick, CurrentDisplayName: testPastNickname, CreatedAtMs: 1000},
							{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: 2000},
						},
					},
				},
			},
			wantResults: []NicknameLookupResult{
				{
					UserID:   "123",
					Nickname: testCurrentNick,
					History: []chatstats.NicknameHistoryEntry{
						{OldNickname: testPastNickname, NewNickname: testCurrentNick, Timestamp: NormalizeEventTimestamp(2000)},
						{OldNickname: testInitialNick, NewNickname: testPastNickname, Timestamp: NormalizeEventTimestamp(1000)},
					},
				},
			},
		},
		{
			name:        "complete and empty is authoritative not_found",
			resp:        &iris.NicknameHistorySearchResponse{Complete: true},
			wantResults: []NicknameLookupResult{},
		},
		{
			name:    "incomplete returns error",
			resp:    &iris.NicknameHistorySearchResponse{Complete: false},
			wantErr: true,
		},
		{
			name:    "transport error returns error",
			err:     errors.New("transport boom"),
			wantErr: true,
		},
		{
			name:    "nil response returns error",
			resp:    nil,
			wantErr: true,
		},
	}
}

func TestSearchNicknameByExactUsesIrisSearchFastPath(t *testing.T) {
	t.Parallel()

	for _, tt := range nicknameSearchFastPathCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			stub := &stubNicknameHistorySearchClient{resp: tt.resp, err: tt.err}
			lookup := requireIrisProfileLookup(t, stub)

			got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)

			if tt.wantErr {
				if err == nil {
					t.Fatal("SearchNicknameByExact() error = nil, want error")
				}

				if got != nil {
					t.Fatalf("SearchNicknameByExact() = %#v, want nil on error", got)
				}

				return
			}

			if err != nil {
				t.Fatalf("SearchNicknameByExact() error = %v", err)
			}

			if stub.searchCalls != 1 {
				t.Fatalf("search calls = %d, want 1 (fast path)", stub.searchCalls)
			}

			if len(stub.byTypeEventType) != 0 {
				t.Fatalf("fast path fell back to event scan: byType=%#v", stub.byTypeEventType)
			}

			assertNicknameLookupResultsEqual(t, got, tt.wantResults)
		})
	}
}

func TestSearchNicknameByExactFastPathPassesTrimmedNameAndLimit(t *testing.T) {
	t.Parallel()

	stub := &stubNicknameHistorySearchClient{resp: &iris.NicknameHistorySearchResponse{Complete: true}}
	lookup := requireIrisProfileLookup(t, stub)

	if _, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", "  카푸치노  "); err != nil {
		t.Fatalf("SearchNicknameByExact() error = %v", err)
	}

	if stub.gotName != "카푸치노" {
		t.Fatalf("search name = %q, want trimmed 카푸치노", stub.gotName)
	}

	if stub.gotLimit != nicknameExactSearchLimit {
		t.Fatalf("search limit = %d, want %d", stub.gotLimit, nicknameExactSearchLimit)
	}
}

func TestSearchNicknameByExactRequiresIrisSearchAPI(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, 123, testInitialNick, testCurrentNick, 1778226335),
		},
	}
	lookup := requireIrisProfileLookup(t, client)

	got, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if !errors.Is(err, ErrProfileLookupUnavailable) {
		t.Fatalf("SearchNicknameByExact() error = %v, want ErrProfileLookupUnavailable", err)
	}

	if got != nil {
		t.Fatalf("SearchNicknameByExact() = %#v, want nil on unsupported native API", got)
	}

	if len(client.byTypeEventType) != 0 {
		t.Fatalf("unsupported native API fell back to GetRoomEventsByType: %#v", client.byTypeEventType)
	}
}
