package bot

import (
	"testing"
	"time"
)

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

	assertSingleReply(t, replier.messages, "닉네임 변경 이력: 하지만 3연속 바꾸기는\nㄴ[260424 23:36] 왜 되냐 -> 하지만 3연속 바꾸기는\nㄴ[260424 23:35] 왜됨 -> 왜 되냐")
}

func TestHandleWhoCommandRendersUserIDsForDuplicateNickname(t *testing.T) {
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

	assertSingleReply(t, replier.messages, "닉네임 변경 이력: 동명이닉\n동명이닉 (111)\nㄴ[260424 23:30] 첫번째 -> 동명이닉\n\n동명이닉 (222)\nㄴ[260424 23:31] 두번째 -> 동명이닉")
}

func TestHandleWhoCommandPrefersStoredNicknameHistory(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "저장된닉"
	lookup := &stubProfileLookup{
		members: []nicknameMember{{UserID: "111", Nickname: targetNickname}},
		history: []NicknameHistoryEntry{
			{OldNickname: "iris-old", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 30, 0, 0, nicknameHistoryTimeZone).Unix()},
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

	assertSingleReply(t, replier.messages, "닉네임 변경 이력: 저장된닉\nㄴ[260424 23:31] db-old -> 저장된닉")

	if store.listCalls != 1 {
		t.Fatalf("store list calls = %d, want 1", store.listCalls)
	}

	if lookup.histCalls != 0 {
		t.Fatalf("iris history calls = %d, want 0", lookup.histCalls)
	}
}

func TestHandleWhoCommandBackfillsStoredNicknameHistory(t *testing.T) {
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

	assertSingleReply(t, replier.messages, "닉네임 변경 이력: 조회닉\nㄴ[260424 23:32] 처음닉 -> 조회닉")

	if store.listCalls != 1 {
		t.Fatalf("store list calls = %d, want 1", store.listCalls)
	}

	if lookup.histCalls != 1 {
		t.Fatalf("iris history calls = %d, want 1", lookup.histCalls)
	}

	if store.saveCalls != 1 || store.savedRoomID != "18219201472247343" || store.savedUserID != "111" {
		t.Fatalf("backfilled nickname history = calls:%d room:%q user:%q", store.saveCalls, store.savedRoomID, store.savedUserID)
	}

	if len(store.savedEntries) != len(irisHistory) || store.savedEntries[0] != irisHistory[0] {
		t.Fatalf("backfilled entries = %#v, want %#v", store.savedEntries, irisHistory)
	}
}
