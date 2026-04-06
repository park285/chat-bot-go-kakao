package bot

import (
	"context"
	"fmt"
	"testing"
	"time"

	"github.com/park285/iris-client-go/iris/webhook"
)

type stubProfileLookup struct {
	imageURL string
	imageErr error
	history  []nicknameHistoryEntry
	histErr  error
}

func (s *stubProfileLookup) LookupProfileImage(_ context.Context, _, _ string) (string, error) {
	return s.imageURL, s.imageErr
}

func (s *stubProfileLookup) ListNicknameHistory(_ context.Context, _, _ string, _ int) ([]nicknameHistoryEntry, error) {
	return append([]nicknameHistoryEntry(nil), s.history...), s.histErr
}

func TestHandleIncomingNicknameChangeSendsHistoryNotification(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "unused"}
	replier := &stubReplier{}
	currentChangedAt := time.Date(2026, time.April, 5, 1, 21, 0, 0, nicknameHistoryTimeZone).Unix()
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		ProfileLookup: &stubProfileLookup{
			history: []nicknameHistoryEntry{
				{OldNickname: "우는 라이언", NewNickname: "우는라이언", Timestamp: currentChangedAt},
				{OldNickname: "하트 든 춘식이", NewNickname: "우는 라이언", Timestamp: time.Date(2026, time.April, 2, 17, 16, 0, 0, nicknameHistoryTimeZone).Unix()},
				{OldNickname: "명탐정코녕", NewNickname: "하트 든 춘식이", Timestamp: time.Date(2025, time.December, 1, 10, 45, 0, 0, nicknameHistoryTimeZone).Unix()},
			},
		},
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  fmt.Sprintf(`{"chatId":18219201472247343,"userId":1234567890,"oldNickname":"우는 라이언","newNickname":"우는라이언","timestamp":%d}`, currentChangedAt),
		Room: "room-1",
		JSON: &webhook.MessageJSON{
			UserID: "1234567890",
			Type:   memberIdentityEventNicknameChange,
		},
	})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	assertSingleReply(t, replier.messages, "닉네임이 변경되었어요!\n우는 라이언 -> 우는라이언\nㄴ[260405 01:21] 우는라이언\nㄴ[260402 17:16] 우는 라이언\nㄴ[251201 10:45] 하트 든 춘식이\nㄴ 명탐정코녕")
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
		Room: "room-1",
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
