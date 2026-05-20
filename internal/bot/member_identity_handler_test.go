package bot

import (
	"context"
	"encoding/json"
	"fmt"
	"testing"
	"time"

	"github.com/park285/iris-client-go/iris/webhook"
)

type stubProfileLookup struct {
	imageURL                 string
	imageURLs                []string
	imageErr                 error
	members                  []nicknameMember
	memberErr                error
	history                  []NicknameHistoryEntry
	histories                map[string][]NicknameHistoryEntry
	historyResultsByNickname []nicknameLookupResult
	membersByUserID          []nicknameMember
	histErr                  error
	histCalls                int
	memberByUserIDCalls      int
	histByNicknameCalls      int
}

type stubNicknameHistoryStore struct {
	savedRoomID  string
	savedUserID  string
	savedEntry   NicknameHistoryEntry
	savedEntries []NicknameHistoryEntry
	saveCalls    int
	saveErr      error
	history      []NicknameHistoryEntry
	listCalls    int
	listErr      error
}

func (s *stubProfileLookup) LookupProfileImages(_ context.Context, _, _ string) ([]string, error) {
	if len(s.imageURLs) > 0 {
		return append([]string(nil), s.imageURLs...), s.imageErr
	}

	if s.imageURL != "" {
		return []string{s.imageURL}, s.imageErr
	}

	return nil, s.imageErr
}

func (s *stubProfileLookup) ListMembersByNickname(_ context.Context, _, _ string) ([]nicknameMember, error) {
	return append([]nicknameMember(nil), s.members...), s.memberErr
}

func (s *stubProfileLookup) ListMembersByUserID(_ context.Context, _ string, _ []string) ([]nicknameMember, error) {
	s.memberByUserIDCalls++

	if s.membersByUserID != nil {
		return append([]nicknameMember(nil), s.membersByUserID...), s.memberErr
	}

	return append([]nicknameMember(nil), s.members...), s.memberErr
}

func (s *stubProfileLookup) ListNicknameHistory(_ context.Context, _, userID string, _ int) ([]NicknameHistoryEntry, error) {
	s.histCalls++
	if s.histories != nil {
		return append([]NicknameHistoryEntry(nil), s.histories[userID]...), s.histErr
	}

	return append([]NicknameHistoryEntry(nil), s.history...), s.histErr
}

func (s *stubProfileLookup) listNicknameHistoriesByNickname(_ context.Context, _, _ string, _ int) ([]nicknameLookupResult, error) {
	s.histByNicknameCalls++

	return append([]nicknameLookupResult(nil), s.historyResultsByNickname...), s.histErr
}

func (s *stubNicknameHistoryStore) SaveNicknameHistory(_ context.Context, roomID, userID string, entry NicknameHistoryEntry) error {
	s.saveCalls++

	s.savedRoomID = roomID
	s.savedUserID = userID
	s.savedEntry = entry
	s.savedEntries = append(s.savedEntries, entry)

	return s.saveErr
}

func (s *stubNicknameHistoryStore) ListNicknameHistory(_ context.Context, _, _ string, _ int) ([]NicknameHistoryEntry, error) {
	s.listCalls++

	return append([]NicknameHistoryEntry(nil), s.history...), s.listErr
}

func TestHandleMemberNicknameUpdatedSendsHistoryNotification(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "unused"}
	replier := &stubReplier{}
	currentChangedAt := time.Date(2026, time.April, 5, 1, 21, 0, 0, nicknameHistoryTimeZone).Unix()
	store := &stubNicknameHistoryStore{}
	lookup := &stubProfileLookup{
		history: []NicknameHistoryEntry{
			{OldNickname: "우는 라이언", NewNickname: "우는라이언", Timestamp: currentChangedAt},
			{OldNickname: "하트 든 춘식이", NewNickname: "우는 라이언", Timestamp: time.Date(2026, time.April, 2, 17, 16, 0, 0, nicknameHistoryTimeZone).Unix()},
			{OldNickname: "명탐정코녕", NewNickname: "하트 든 춘식이", Timestamp: time.Date(2025, time.December, 1, 10, 45, 0, 0, nicknameHistoryTimeZone).Unix()},
		},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  fmt.Sprintf(`{"type":"member_nickname_updated","sourceLogId":165595,"chatId":18219201472247343,"userId":1234567890,"previousDisplayName":"우는 라이언","currentDisplayName":"우는라이언","createdAtMs":%d}`, currentChangedAt*1000),
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID: "1234567890",
			Type:   memberNicknameUpdatedEventType,
		},
	})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	assertSingleReply(t, replier.messages, "닉네임이 변경되었어요!\n이전 닉네임: 우는 라이언\n현재 닉네임: 우는라이언")

	if lookup.histCalls != 0 {
		t.Fatalf("nickname history lookup calls = %d, want 0", lookup.histCalls)
	}

	if store.saveCalls != 1 || store.savedRoomID != "18219201472247343" || store.savedUserID != "1234567890" {
		t.Fatalf("saved nickname history = calls:%d room:%q user:%q", store.saveCalls, store.savedRoomID, store.savedUserID)
	}

	if store.savedEntry.OldNickname != "우는 라이언" || store.savedEntry.NewNickname != "우는라이언" || store.savedEntry.Timestamp != currentChangedAt {
		t.Fatalf("saved nickname entry = %#v", store.savedEntry)
	}
}

func TestHandleMemberNicknameUpdatedUsesPayloadTypeAndIsIdempotent(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	store := &stubNicknameHistoryStore{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		NicknameHistoryStore: store,
	})

	payload := `{"type":"member_nickname_updated","sourceLogId":165595,"chatId":18219201472247343,"userId":1234567890,"previousDisplayName":"이전닉","currentDisplayName":"변경닉","createdAtMs":1711545600000}`
	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  ``,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:       "0",
			Type:         "",
			EventPayload: json.RawMessage(payload),
		},
	})
	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  ``,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:       "0",
			Type:         "",
			EventPayload: json.RawMessage(payload),
		},
	})

	if store.saveCalls != 1 || store.savedUserID != "1234567890" {
		t.Fatalf("saved nickname history = calls:%d user:%q, want user %q", store.saveCalls, store.savedUserID, "1234567890")
	}

	assertSingleReply(t, replier.messages, "닉네임이 변경되었어요!\n이전 닉네임: 이전닉\n현재 닉네임: 변경닉")
}

func TestHandleMemberNicknameUpdatedSendsNotificationToRoomRoot(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		NicknameHistoryStore: &stubNicknameHistoryStore{},
	})

	threadID := "thread-from-webhook"
	threadScope := 2
	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  `{"type":"member_nickname_updated","sourceLogId":13447,"chatId":18219201472247343,"userId":5011091868391606111,"previousDisplayName":"박스에 들어간 춘식이","currentDisplayName":"새닉","createdAtMs":1711545600000}`,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:      "5011091868391606111",
			Type:        memberNicknameUpdatedEventType,
			ChatLogID:   "13447",
			ThreadID:    &threadID,
			ThreadScope: &threadScope,
		},
	})

	assertSingleReply(t, replier.messages, "닉네임이 변경되었어요!\n이전 닉네임: 박스에 들어간 춘식이\n현재 닉네임: 새닉")

	if len(replier.commands) != 1 {
		t.Fatalf("commands = %#v, want single reply command", replier.commands)
	}

	if got := replier.commands[0].ThreadID; got != "" {
		t.Fatalf("reply ThreadID = %q, want room root", got)
	}

	if got := replier.commands[0].ThreadScope; got != 0 {
		t.Fatalf("reply ThreadScope = %d, want 0 for room root", got)
	}
}

func TestLegacyNicknameChangeDoesNotUseSemanticEventPath(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	store := &stubNicknameHistoryStore{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		NicknameHistoryStore: store,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  `{"chatId":18219201472247343,"userId":1234567890,"oldNickname":"이전닉","newNickname":"변경닉","timestamp":1711545600}`,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID: "1234567890",
			Type:   "nickname_change",
		},
	})

	if store.saveCalls != 0 {
		t.Fatalf("store.saveCalls = %d, want 0", store.saveCalls)
	}

	assertNoReplies(t, replier.messages)
}

func TestFormatNicknameHistoryTimestampSupportsMillisecondEpoch(t *testing.T) {
	t.Parallel()

	timestamp := time.Date(2026, time.April, 5, 1, 21, 0, 0, nicknameHistoryTimeZone).UnixMilli()
	if got := formatNicknameHistoryTimestamp(timestamp); got != "260405 01:21" {
		t.Fatalf("formatNicknameHistoryTimestamp() = %q, want %q", got, "260405 01:21")
	}
}

func TestHandleIncomingProfileChangeIsIgnoredWithoutReply(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "unused"}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  `{"chatId":18219201472247343,"userId":1234567890,"nickname":"변경닉","oldProfileImageUrl":"https://old.example.com/p.png","newProfileImageUrl":"https://new.example.com/p.png","timestamp":1711545600}`,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID: "1234567890",
			Type:   memberIdentityEventProfileChange,
		},
	})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	assertNoReplies(t, replier.messages)
}
