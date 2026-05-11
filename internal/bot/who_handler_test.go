package bot

import (
	"errors"
	"strings"
	"testing"
	"time"
	"unicode/utf8"
)

const whoTestHedgehogNickname = "고슴도치"

func TestHandleWhoCommandRendersFullNicknameHistoryForSingleMatch(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "하지만 3연속 바꾸기는"
	userID := "1234567890"
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			members: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: {
					{OldNickname: "왜 되냐", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 36, 0, 0, nicknameHistoryTimeZone).Unix()},
					{OldNickname: "왜됨", NewNickname: "왜 되냐", Timestamp: time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 하지만 3연속 바꾸기는\n총 2건 · 최신순\n\n1. 260424 23:36\n   왜 되냐 → 하지만 3연속 바꾸기는\n\n2. 260424 23:35\n   왜됨 → 왜 되냐")
}

func TestHandleWhoCommandSendsSeparateRepliesForDuplicateNickname(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "동명이닉"
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			members: []nicknameMember{
				{UserID: "111", Nickname: targetNickname},
				{UserID: "222", Nickname: targetNickname},
			},
			histories: map[string][]NicknameHistoryEntry{
				"111": {
					{OldNickname: "첫번째", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 30, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
				"222": {
					{OldNickname: "두번째", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 31, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	want := []string{
		"닉네임 변경 이력 (1/2)\n대상: 동명이닉\nUser ID: 111\n총 1건 · 최신순\n\n1. 260424 23:30\n   첫번째 → 동명이닉",
		"닉네임 변경 이력 (2/2)\n대상: 동명이닉\nUser ID: 222\n총 1건 · 최신순\n\n1. 260424 23:31\n   두번째 → 동명이닉",
	}
	if len(replier.messages) != len(want) || replier.messages[0] != want[0] || replier.messages[1] != want[1] {
		t.Fatalf("messages = %#v, want %#v", replier.messages, want)
	}
}

func TestHandleWhoCommandRendersMissingOldNicknamePlaceholder(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := whoTestHedgehogNickname
	userID := "1234567890"
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			members: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: {
					{OldNickname: "", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 25, 19, 16, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 고슴도치\n총 1건 · 최신순\n\n1. 260425 19:16\n   (이전 없음) → 고슴도치")
}

func TestHandleWhoCommandUsesStoredNicknameHistoryAsSourceOfTruth(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "기준닉"
	lookup := &stubProfileLookup{
		members: []nicknameMember{{UserID: "111", Nickname: targetNickname}},
		history: []NicknameHistoryEntry{
			{OldNickname: "iris-new", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 32, 0, 0, nicknameHistoryTimeZone).Unix()},
		},
	}
	store := &stubNicknameHistoryStore{
		history: []NicknameHistoryEntry{
			{OldNickname: "db-old", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 31, 0, 0, nicknameHistoryTimeZone).Unix()},
		},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 기준닉\n총 1건 · 최신순\n\n1. 260424 23:31\n   db-old → 기준닉")

	if store.listCalls != 1 {
		t.Fatalf("store list calls = %d, want 1", store.listCalls)
	}

	if lookup.histCalls != 0 {
		t.Fatalf("iris history calls = %d, want 0", lookup.histCalls)
	}

	if store.saveCalls != 0 {
		t.Fatalf("store save calls = %d, want 0", store.saveCalls)
	}
}

func TestHandleWhoCommandDoesNotRequireIrisHistoryWhenStoredHistoryExists(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "저장된닉"
	lookup := &stubProfileLookup{
		members: []nicknameMember{{UserID: "111", Nickname: targetNickname}},
		histErr: errors.New("iris unavailable"),
	}
	store := &stubNicknameHistoryStore{
		history: []NicknameHistoryEntry{
			{OldNickname: "db-old", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 31, 0, 0, nicknameHistoryTimeZone).Unix()},
		},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 저장된닉\n총 1건 · 최신순\n\n1. 260424 23:31\n   db-old → 저장된닉")

	if store.listCalls != 1 {
		t.Fatalf("store list calls = %d, want 1", store.listCalls)
	}

	if lookup.histCalls != 0 {
		t.Fatalf("iris history calls = %d, want 0", lookup.histCalls)
	}
}

func TestHandleWhoCommandFailsWhenStoredHistoryLookupFails(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "저장소오류닉"
	lookup := &stubProfileLookup{
		members: []nicknameMember{{UserID: "111", Nickname: targetNickname}},
		history: []NicknameHistoryEntry{
			{OldNickname: "iris-old", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 31, 0, 0, nicknameHistoryTimeZone).Unix()},
		},
	}
	store := &stubNicknameHistoryStore{listErr: errors.New("postgres unavailable")}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	assertSingleReply(t, replier.messages, "who_lookup_failed")

	if store.listCalls != 1 {
		t.Fatalf("store list calls = %d, want 1", store.listCalls)
	}

	if lookup.histCalls != 0 {
		t.Fatalf("iris history calls = %d, want 0", lookup.histCalls)
	}
}

func TestHandleWhoCommandDoesNotFindHistoryByPastNicknameWhenCurrentMemberDoesNotMatch(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := whoTestHedgehogNickname
	userID := "111"
	lookup := &stubProfileLookup{
		historyResultsByNickname: []nicknameLookupResult{
			{
				UserID:   userID,
				Nickname: "https://고슴도치.com",
				History: []NicknameHistoryEntry{
					{OldNickname: targetNickname, NewNickname: "https://고슴도치.com", Timestamp: time.Date(2026, time.April, 25, 19, 2, 0, 0, nicknameHistoryTimeZone).Unix()},
					{OldNickname: "초기닉", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 25, 18, 27, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup: lookup,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	assertSingleReply(t, replier.messages, "who_not_found")

	if lookup.histByNicknameCalls != 1 {
		t.Fatalf("history-by-nickname calls = %d, want 1", lookup.histByNicknameCalls)
	}
}

func TestHandleWhoCommandUsesStoredHistoryForHistoricalNicknameLookup(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "현재닉"
	userID := "111"
	lookup := &stubProfileLookup{
		historyResultsByNickname: []nicknameLookupResult{
			{
				UserID:   "222",
				Nickname: targetNickname,
				History: []NicknameHistoryEntry{
					{OldNickname: "iris-old", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 25, 19, 2, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	}
	store := &stubNicknameHistoryStore{
		historyResultsByNickname: []nicknameLookupResult{
			{
				UserID:   userID,
				Nickname: targetNickname,
				History: []NicknameHistoryEntry{
					{OldNickname: "db-old", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 25, 19, 3, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 현재닉\n총 1건 · 최신순\n\n1. 260425 19:03\n   db-old → 현재닉")

	if store.listByNicknameCalls != 1 {
		t.Fatalf("store history-by-nickname calls = %d, want 1", store.listByNicknameCalls)
	}

	if lookup.histByNicknameCalls != 0 {
		t.Fatalf("iris history-by-nickname calls = %d, want 0", lookup.histByNicknameCalls)
	}
}

func TestHandleWhoCommandDoesNotBackfillStoredNicknameHistory(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "조회닉"
	irisHistory := []NicknameHistoryEntry{
		{OldNickname: "처음닉", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 32, 0, 0, nicknameHistoryTimeZone).Unix()},
	}
	lookup := &stubProfileLookup{
		members: []nicknameMember{{UserID: "111", Nickname: targetNickname}},
		history: irisHistory,
	}
	store := &stubNicknameHistoryStore{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 조회닉\n총 1건 · 최신순\n\n1. 260424 23:32\n   처음닉 → 조회닉")

	if store.listCalls != 1 {
		t.Fatalf("store list calls = %d, want 1", store.listCalls)
	}

	if lookup.histCalls != 1 {
		t.Fatalf("iris history calls = %d, want 1", lookup.histCalls)
	}

	if store.saveCalls != 0 {
		t.Fatalf("store save calls = %d, want 0", store.saveCalls)
	}
}

func TestHandleWhoCommandRendersEveryNicknameHistoryEntry(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := whoTestHedgehogNickname
	userID := "1234567890"
	history := make([]NicknameHistoryEntry, 0, 11)

	for i := range 11 {
		history = append(history, NicknameHistoryEntry{
			OldNickname: "old-" + string(rune('A'+i)),
			NewNickname: "new-" + string(rune('A'+i)),
			Timestamp:   time.Date(2026, time.April, 25, 18, 27-i, 0, 0, nicknameHistoryTimeZone).Unix(),
		})
	}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			members: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: history,
			},
		},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	if len(replier.messages) != 1 {
		t.Fatalf("messages = %#v, want single reply", replier.messages)
	}

	got := replier.messages[0]
	if !strings.Contains(got, "총 11건 · 최신순") {
		t.Fatalf("reply = %q, want total count", got)
	}

	if count := strings.Count(got, " → "); count != 11 {
		t.Fatalf("history entry count = %d, want 11 in reply %q", count, got)
	}

	if !strings.Contains(got, "11. 260425 18:17\n   old-K → new-K") {
		t.Fatalf("reply = %q, want final history entry", got)
	}
}

func TestHandleWhoCommandCapsNicknameHistoryReplyAtSafeLength(t *testing.T) {
	t.Parallel()

	const maxReplyRunes = 65536

	replier := &stubReplier{}
	targetNickname := whoTestHedgehogNickname
	userID := "1234567890"
	history := make([]NicknameHistoryEntry, 0, 3000)
	oldNickname := strings.Repeat("가", 20)
	newNickname := strings.Repeat("나", 20)

	for i := range 3000 {
		history = append(history, NicknameHistoryEntry{
			OldNickname: oldNickname,
			NewNickname: newNickname,
			Timestamp:   time.Date(2026, time.April, 25, 18, 27-i, 0, 0, nicknameHistoryTimeZone).Unix(),
		})
	}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			members: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: history,
			},
		},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 " + targetNickname,
		RoomID: "18219201472247343",
		UserID: "operator-1",
	})

	if len(replier.messages) != 1 {
		t.Fatalf("messages = %#v, want single reply", replier.messages)
	}

	got := replier.messages[0]
	if gotRunes := utf8.RuneCountInString(got); gotRunes > maxReplyRunes {
		t.Fatalf("reply runes = %d, want <= %d", gotRunes, maxReplyRunes)
	}

	if !utf8.ValidString(got) {
		t.Fatal("reply is not valid UTF-8")
	}

	if strings.Contains(got, "\n3000. ") {
		t.Fatal("reply includes final entry despite length cap")
	}
}
