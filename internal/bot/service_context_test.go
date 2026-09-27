package bot

import (
	"reflect"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestMessageContextPreservesFirstProgressTiming(t *testing.T) {
	t.Parallel()

	admittedAt := time.Unix(1_700_000_001, 0)
	startedAt := admittedAt.Add(time.Second)
	meta := messageContextFromIncoming(&types.IncomingMessage{
		SourceCreatedAtMS:   1_700_000_000_000,
		InboxAdmittedAt:     admittedAt,
		ProcessingStartedAt: startedAt,
	})

	if meta.SourceCreatedAtMS != 1_700_000_000_000 ||
		!meta.InboxAdmittedAt.Equal(admittedAt) ||
		!meta.ProcessingStartedAt.Equal(startedAt) {
		t.Fatalf("first-progress timing = %#v", meta)
	}
}

func TestServiceUsesSharedPromptCacheKey(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})

	threadID := captureTestThreadID
	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:   captureTestUserID,
			ThreadID: &threadID,
		},
	})

	wantKey := sharedPromptCacheKey
	if generator.input.CacheKey != wantKey {
		t.Fatalf("cache key = %q, want %q", generator.input.CacheKey, wantKey)
	}

	if generator.input.AllowWebSearch {
		t.Fatal("AllowWebSearch = true, want false by default (CB-03g c44c7add: web search must be gated)")
	}
}

func TestServiceDirectChatUsesChatLogThreadReply(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	preferences := &stubUserPreferences{}
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, preferences, generator, replier, allowGuard{}, nil, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:    captureTestUserID,
			ChatLogID: "3796822474849894401",
			RoomType:  testRoomTypeDirectChat,
		},
	})

	const logicalThreadKey = "3796822474849894401"

	wantKey := sharedPromptCacheKey
	if generator.input.CacheKey != wantKey {
		t.Fatalf("cache key = %q, want %q", generator.input.CacheKey, wantKey)
	}

	if sessions.loadThread != "" {
		t.Fatalf("session load thread = %q, want room/user root for ChatLog graft", sessions.loadThread)
	}

	if sessions.appendedThread != "" {
		t.Fatalf("session append thread = %q, want room/user root for ChatLog graft", sessions.appendedThread)
	}

	if len(replier.commands) != 1 {
		t.Fatalf("reply commands = %d, want 1", len(replier.commands))
	}

	if got := replier.commands[0].ThreadID; got != logicalThreadKey {
		t.Fatalf("reply ThreadID = %q, want DirectChat chatLogID thread", got)
	}

	if got := replier.commands[0].ThreadScope; got != 2 {
		t.Fatalf("reply ThreadScope = %d, want 2 for DirectChat thread reply", got)
	}
}

func TestServiceDirectChatAskUsageOpensChatLogThread(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: chatSummaryUnusedReply}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  testAskBare,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:    captureTestUserID,
			ChatLogID: "3796822474849894401",
			RoomType:  testRoomTypeDirectChat,
		},
	})

	if generator.calls != 0 {
		t.Fatalf("generator calls = %d, want 0 for ask usage", generator.calls)
	}

	if len(replier.commands) != 1 {
		t.Fatalf("reply commands = %d, want 1", len(replier.commands))
	}

	cmd := replier.commands[0]
	if cmd.Message != questionhelp.Plaintext() {
		t.Fatalf("reply message = %q, want catalog help", cmd.Message)
	}

	if cmd.ThreadID != "3796822474849894401" || cmd.ThreadScope != 2 {
		t.Fatalf("reply thread = (%q, %d), want chatLogID thread scope 2", cmd.ThreadID, cmd.ThreadScope)
	}
}

func TestMessageContextFallsBackToChatLogIDForThreadReply(t *testing.T) {
	t.Parallel()

	cases := []struct {
		roomType       string
		wantSessionKey string
	}{
		{"OD", ""},
		{"OM", ""},
		{"open", ""},
		{testRoomTypeDirectChat, ""},
		{"MultiChat", ""},
	}

	for _, tc := range cases {
		t.Run(tc.roomType, func(t *testing.T) {
			t.Parallel()

			incoming := incomingMessageFromIris(&webhook.Message{
				Msg:  testAskCommand,
				Room: captureTestRoomID,
				JSON: &webhook.MessageJSON{
					UserID:    captureTestUserID,
					ChatLogID: "3796822474849894401",
					RoomType:  tc.roomType,
				},
			})
			meta := messageContextFromIncoming(&incoming)

			if meta.ThreadID != "3796822474849894401" {
				t.Fatalf("threadID = %q, want chatLogID fallback for reply targeting", meta.ThreadID)
			}

			if meta.ThreadScope != 2 {
				t.Fatalf("threadScope = %d, want 2", meta.ThreadScope)
			}

			if got := meta.SessionThreadKey(); got != tc.wantSessionKey {
				t.Fatalf("sessionThreadKey() = %q, want %q for roomType %q", got, tc.wantSessionKey, tc.roomType)
			}
		})
	}
}

func TestMessageContextLeavesNonOpenChatWithoutThreadWhenNoThreadSignal(t *testing.T) {
	t.Parallel()

	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:   captureTestUserID,
			RoomType: testRoomTypeDirectChat,
		},
	})
	meta := messageContextFromIncoming(&incoming)

	if meta.ThreadID != "" {
		t.Fatalf("threadID = %q, want empty without chatLogID", meta.ThreadID)
	}

	if meta.ThreadScope != 0 {
		t.Fatalf("threadScope = %d, want 0 without thread signal", meta.ThreadScope)
	}

	if meta.ThreadID != "" || meta.ThreadScope != 0 {
		t.Fatalf("thread reply context = %#v, want no thread context", meta)
	}

	if got := meta.SessionThreadKey(); got != "" {
		t.Fatalf("sessionThreadKey() = %q, want empty without thread signal", got)
	}

	cmd := replyCommand(meta, testActionAnswer)
	if cmd.ThreadID != "" || cmd.ThreadScope != 0 {
		t.Fatalf("reply command thread = (%q, %d), want no reply thread", cmd.ThreadID, cmd.ThreadScope)
	}
}

func TestReplyCommandDerivesClientRequestIDFromCanonicalMessageIDWithoutPayload(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{
		RoomID:             captureTestRoomID,
		ChatLogID:          "3796822474849894401",
		CanonicalMessageID: "canonical-reply-1",
	}

	first := replyCommand(meta, testActionAnswer)
	second := replyCommand(meta, testActionAnswer)
	changed := replyCommand(meta, "different answer")

	if first.ClientRequestID == "" {
		t.Fatal("ClientRequestID is empty, want deterministic id")
	}

	if first.ClientRequestID != second.ClientRequestID {
		t.Fatalf("ClientRequestID = %q then %q, want stable id", first.ClientRequestID, second.ClientRequestID)
	}

	if first.ClientRequestID != changed.ClientRequestID {
		t.Fatalf("ClientRequestID = %q, want payload-independent id", first.ClientRequestID)
	}
}

// TestReplyCommandDoesNotDeriveIdentityFromChatLogID는 room+chatLogID 해시 폴백이 없어졌는지 고정한다.
// 따라서 canonical message ID가 없는 reply는 빈 식별자로 전송 경계에서 거절된다.
func TestReplyCommandDoesNotDeriveIdentityFromChatLogID(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: captureTestRoomID, ChatLogID: "shared-chat-log"}
	if got := replyCommand(meta, testActionAnswer).ClientRequestID; got != "" {
		t.Fatalf("ChatLogID-only reply generated ID %q, want empty", got)
	}
}

// TestMemberIdentityMetaKeepsCanonicalMessageID는 nickname 변경 알림 경로가 canonical message ID를
// 떨어뜨려 reply 식별자를 잃지 않는지 고정한다. 수신 webhook 경로는 canonical ID가 없으면 처리 전에 거절하므로
// 파생 metadata가 이 값을 보존해야 모든 reply가 canonical 식별자를 가진다.
func TestMemberIdentityMetaKeepsCanonicalMessageID(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: "user-1", ChatLogID: "3796822474849894401", CanonicalMessageID: "canonical-nickname-1"}

	derived := memberIdentityMetaFrom(meta)
	if derived.CanonicalMessageID != meta.CanonicalMessageID {
		t.Fatalf("CanonicalMessageID = %q, want %q", derived.CanonicalMessageID, meta.CanonicalMessageID)
	}

	if got, want := replyCommand(derived, testActionAnswer).ClientRequestID, irisreply.ClientRequestID(meta, "reply", 0); got != want || got == "" {
		t.Fatalf("nickname notification ClientRequestID = %q, want canonical %q", got, want)
	}
}

func TestReplyCommandDoesNotInventIdentityFromUserOrThread(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: "room", UserID: "user", ThreadID: "thread"}
	if got := replyCommand(meta, "first").ClientRequestID; got != "" {
		t.Fatalf("missing message identity generated ID %q", got)
	}
}

func TestReplyClientRequestIDSeparatesStablePhasesAndOrdinals(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{CanonicalMessageID: "message-123"}
	ids := map[string]bool{}

	for _, phase := range []string{"reply", "markdown", "answer", "mention", "draw-accepted", "draw-quota"} {
		for ordinal := range 2 {
			id := irisreply.ClientRequestID(meta, phase, ordinal)
			if ids[id] {
				t.Fatalf("colliding phase/ordinal ID %q", id)
			}

			ids[id] = true
			if err := iris.ValidateClientRequestID(id); err != nil {
				t.Fatal(err)
			}
		}
	}

	if got := irisreply.ClientRequestID(meta, "reply", 0); got != "chatbotgo:v1:message-123:reply:0" {
		t.Fatal(got)
	}

	meta.CanonicalMessageID = "invalid / message"

	id := irisreply.ClientRequestID(meta, "reply", 0)

	if len(id) != 64 || iris.ValidateClientRequestID(id) != nil {
		t.Fatal(id)
	}
}

func TestIncomingMessageFromIrisPrefersChatIDOverRoomAlias(t *testing.T) {
	t.Parallel()

	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskCommand,
		Room: "room-alias",
		JSON: &webhook.MessageJSON{
			UserID: captureTestUserID,
			ChatID: "18219201472247343",
		},
	})

	if incoming.RoomID != "18219201472247343" {
		t.Fatalf("RoomID = %q, want chat_id override", incoming.RoomID)
	}
}

func TestIncomingMessageFromIrisUsesEventPayloadForMemberNicknameUpdated(t *testing.T) {
	t.Parallel()

	payload := `{"type":"member_nickname_updated","sourceLogId":165595,"chatId":18219201472247343,"userId":1234567890,"previousDisplayName":"이전닉","currentDisplayName":"변경닉","createdAtMs":1711545600000}`
	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  ``,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:       "1234567890",
			Type:         "",
			EventPayload: []byte(payload),
		},
	})

	if incoming.Text != payload {
		t.Fatalf("Text = %q, want event payload", incoming.Text)
	}

	if incoming.Type != iris.EventTypeMemberNicknameUpdated {
		t.Fatalf("Type = %q, want %q", incoming.Type, iris.EventTypeMemberNicknameUpdated)
	}
}

func TestIncomingMessageFromIrisIgnoresRetiredProfileChangeEventPayload(t *testing.T) {
	t.Parallel()

	payload := `{"type":"profile_change","nickname":"카푸","oldProfileImageUrl":"old","newProfileImageUrl":"new"}`
	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  `original text`,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:       "1234567890",
			Type:         "profile_change",
			EventPayload: []byte(payload),
		},
	})

	if incoming.Text != "original text" {
		t.Fatalf("Text = %q, want original message text", incoming.Text)
	}
}

func TestIncomingMessageFromIrisUsesStructuredMentions(t *testing.T) {
	t.Parallel()

	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  "!누구 @카푸치노",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID: testOperatorID,
			Mentions: []webhook.WebhookMention{
				{UserID: "8691114094424718810", At: []int{4}, Len: 4},
			},
		},
	})

	if len(incoming.Mentions) != 1 {
		t.Fatalf("Mentions len = %d, want 1", len(incoming.Mentions))
	}

	if incoming.Mentions[0].UserID != "8691114094424718810" || incoming.Mentions[0].Len != 4 {
		t.Fatalf("Mentions[0] = %#v, want structured mention", incoming.Mentions[0])
	}
}

func TestNormalizeStringSet(t *testing.T) {
	t.Parallel()

	if got := normalizeStringSet(nil); got != nil {
		t.Fatalf("normalizeStringSet(nil) = %#v, want nil", got)
	}

	if got := normalizeStringSet([]string{"", "   "}); got != nil {
		t.Fatalf("normalizeStringSet(blank) = %#v, want nil", got)
	}

	got := normalizeStringSet([]string{" a ", "b", "", "a"})
	want := map[string]struct{}{"a": {}, "b": {}}

	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeStringSet() = %#v, want %#v", got, want)
	}
}
