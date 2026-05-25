package bot

import (
	"errors"
	"strings"
	"testing"
	"time"
	"unicode/utf8"
)

const whoTestHedgehogNickname = "고슴도치"

func whoMentionMessage(nickname, userID string) *IncomingMessage {
	return &IncomingMessage{
		Text:     "!누구 @" + nickname,
		RoomID:   "18219201472247343",
		UserID:   testOperatorID,
		Mentions: []IncomingMentionTarget{{UserID: userID, Nickname: nickname}},
	}
}

func TestHandleWhoCommandRendersMentionTargetHistoryByUserID(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "하지만 3연속 바꾸기는"
	userID := "1234567890"
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			membersByUserID: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: {
					{OldNickname: "왜 되냐", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 36, 0, 0, nicknameHistoryTimeZone).Unix()},
					{OldNickname: "왜됨", NewNickname: "왜 되냐", Timestamp: time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	})

	svc.HandleIncoming(t.Context(), whoMentionMessage(targetNickname, userID))

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 하지만 3연속 바꾸기는\n총 2건 · 최신순\n\n1. 260424 23:36\n   왜 되냐 → 하지만 3연속 바꾸기는\n\n2. 260424 23:35\n   왜됨 → 왜 되냐")
}

func TestHandleWhoCommandUsesAttachmentMentionUserIDAndResolvedMemberNickname(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "엉엉 우는 어피치"
	mentionText := "엉엉 우는 어피치 이전표시"
	userID := "7028243593573494382"
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			membersByUserID: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: {
					{OldNickname: "어피치", NewNickname: targetNickname, Timestamp: time.Date(2026, time.May, 11, 17, 8, 47, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:       "!누구 @" + mentionText,
		RoomID:     "18219201472247343",
		UserID:     testOperatorID,
		Attachment: `{"mentions":[{"user_id":7028243593573494382,"at":[1],"len":9}]}`,
	})

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 엉엉 우는 어피치\n총 1건 · 최신순\n\n1. 260511 17:08\n   어피치 → 엉엉 우는 어피치")

	if strings.Contains(replier.messages[0], userID) {
		t.Fatalf("reply leaked mention user id: %q", replier.messages[0])
	}
}

func TestHandleWhoCommandPrefersTextMentionNameForTargetLabel(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	textMentionName := "텍스트 표시명"
	resolvedNickname := "조회된 닉네임"
	userID := "7028243593573494382"
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			membersByUserID: []nicknameMember{{UserID: userID, Nickname: resolvedNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: {
					{OldNickname: "이전", NewNickname: resolvedNickname, Timestamp: time.Date(2026, time.May, 11, 17, 8, 47, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:       "!누구 @" + textMentionName + " 뒤쪽 텍스트",
		RoomID:     "18219201472247343",
		UserID:     testOperatorID,
		Attachment: `{"mentions":[{"user_id":7028243593573494382,"at":[1],"len":7}]}`,
	})

	if len(replier.messages) != 1 {
		t.Fatalf("messages = %#v, want one who reply", replier.messages)
	}

	if !strings.Contains(replier.messages[0], "대상: "+textMentionName) {
		t.Fatalf("reply = %q, want text mention name label %q", replier.messages[0], textMentionName)
	}

	if strings.Contains(replier.messages[0], "대상: "+resolvedNickname) {
		t.Fatalf("reply label used resolved nickname instead of text mention name: %q", replier.messages[0])
	}
}

func TestHandleWhoCommandShowsUsageWithoutMention(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 카푸치노",
		RoomID: "18219201472247343",
		UserID: testOperatorID,
	})

	assertSingleReply(t, replier.messages, "who_usage")
}

func TestHandleWhoCommandRendersMultipleMentionTargetsWithPerResultLabels(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	firstUserID := "111"
	secondUserID := "222"
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			membersByUserID: []nicknameMember{
				{UserID: firstUserID, Nickname: "카푸치노"},
				{UserID: secondUserID, Nickname: "라떼"},
			},
			histories: map[string][]NicknameHistoryEntry{
				firstUserID: {
					{OldNickname: "카푸", NewNickname: "카푸치노", Timestamp: time.Date(2026, time.May, 11, 16, 10, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
				secondUserID: {
					{OldNickname: "우유", NewNickname: "라떼", Timestamp: time.Date(2026, time.May, 11, 16, 11, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!누구 @카푸치노 @라떼",
		RoomID: "18219201472247343",
		UserID: testOperatorID,
		Mentions: []IncomingMentionTarget{
			{UserID: firstUserID, Nickname: "카푸치노"},
			{UserID: secondUserID, Nickname: "라떼"},
		},
	})

	if len(replier.messages) != 2 {
		t.Fatalf("reply count = %d, want 2: %#v", len(replier.messages), replier.messages)
	}

	if !strings.Contains(replier.messages[0], "대상: 카푸치노") || !strings.Contains(replier.messages[0], "카푸 → 카푸치노") {
		t.Fatalf("first reply = %q, want first mention history", replier.messages[0])
	}

	if !strings.Contains(replier.messages[1], "대상: 라떼") || !strings.Contains(replier.messages[1], "우유 → 라떼") {
		t.Fatalf("second reply = %q, want second mention history", replier.messages[1])
	}
}

func TestHandleWhoCommandRendersMissingOldNicknamePlaceholder(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := whoTestHedgehogNickname
	userID := "1234567890"
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			membersByUserID: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: {
					{OldNickname: "", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 25, 19, 16, 0, 0, nicknameHistoryTimeZone).Unix()},
				},
			},
		},
	})

	svc.HandleIncoming(t.Context(), whoMentionMessage(targetNickname, userID))

	assertSingleReply(t, replier.messages, "닉네임 변경 이력\n대상: 고슴도치\n총 1건 · 최신순\n\n1. 260425 19:16\n   (이전 없음) → 고슴도치")
}

func TestHandleWhoCommandUsesStoredNicknameHistoryAsSourceOfTruth(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "기준닉"
	userID := "111"
	lookup := &stubProfileLookup{
		membersByUserID: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
		history: []NicknameHistoryEntry{
			{OldNickname: "iris-new", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 32, 0, 0, nicknameHistoryTimeZone).Unix()},
		},
	}
	store := &stubNicknameHistoryStore{
		history: []NicknameHistoryEntry{
			{OldNickname: "db-old", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 31, 0, 0, nicknameHistoryTimeZone).Unix()},
		},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	svc.HandleIncoming(t.Context(), whoMentionMessage(targetNickname, userID))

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

func TestHandleWhoCommandFailsWhenStoredHistoryLookupFails(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "저장소오류닉"
	userID := "111"
	lookup := &stubProfileLookup{
		membersByUserID: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
		history: []NicknameHistoryEntry{
			{OldNickname: "iris-old", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 31, 0, 0, nicknameHistoryTimeZone).Unix()},
		},
	}
	store := &stubNicknameHistoryStore{listErr: errors.New("postgres unavailable")}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	svc.HandleIncoming(t.Context(), whoMentionMessage(targetNickname, userID))

	assertSingleReply(t, replier.messages, "who_lookup_failed")

	if store.listCalls != 1 {
		t.Fatalf("store list calls = %d, want 1", store.listCalls)
	}

	if lookup.histCalls != 0 {
		t.Fatalf("iris history calls = %d, want 0", lookup.histCalls)
	}
}

func TestHandleWhoCommandDoesNotBackfillStoredNicknameHistory(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	targetNickname := "조회닉"
	userID := "111"
	irisHistory := []NicknameHistoryEntry{
		{OldNickname: "처음닉", NewNickname: targetNickname, Timestamp: time.Date(2026, time.April, 24, 23, 32, 0, 0, nicknameHistoryTimeZone).Unix()},
	}
	lookup := &stubProfileLookup{
		membersByUserID: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
		history:         irisHistory,
	}
	store := &stubNicknameHistoryStore{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup:        lookup,
		NicknameHistoryStore: store,
	})

	svc.HandleIncoming(t.Context(), whoMentionMessage(targetNickname, userID))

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

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			membersByUserID: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: history,
			},
		},
	})

	svc.HandleIncoming(t.Context(), whoMentionMessage(targetNickname, userID))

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

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			membersByUserID: []nicknameMember{{UserID: userID, Nickname: targetNickname}},
			histories: map[string][]NicknameHistoryEntry{
				userID: history,
			},
		},
	})

	svc.HandleIncoming(t.Context(), whoMentionMessage(targetNickname, userID))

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
