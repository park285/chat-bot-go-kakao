package bot

import (
	"encoding/json"
	"reflect"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
)

func TestServiceUsesConversationScopedPromptCacheKey(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	threadID := captureTestThreadID
	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:   captureTestUserID,
			ThreadID: &threadID,
		},
	})

	wantKey := "kakao:" + stringutil.TruncatedLogHash("room-1:thread-1:user-1")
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
	memoryClient := &stubMemoryContextClient{memoryEnabled: true}
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, memoryClient, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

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

	wantKey := "kakao:" + stringutil.TruncatedLogHash("room-1:"+logicalThreadKey+":user-1")
	if generator.input.CacheKey != wantKey {
		t.Fatalf("cache key = %q, want %q", generator.input.CacheKey, wantKey)
	}

	if sessions.loadThread != logicalThreadKey {
		t.Fatalf("session load thread = %q, want %q", sessions.loadThread, logicalThreadKey)
	}

	if sessions.appendedThread != logicalThreadKey {
		t.Fatalf("session append thread = %q, want %q", sessions.appendedThread, logicalThreadKey)
	}

	if memoryClient.loadThread != logicalThreadKey {
		t.Fatalf("memory load thread = %q, want %q", memoryClient.loadThread, logicalThreadKey)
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
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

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
	if cmd.Message != questionHelpPlaintext() {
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
		{testRoomTypeDirectChat, "3796822474849894401"},
		{"MultiChat", "3796822474849894401"},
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

func TestReplyCommandDerivesClientRequestIDFromChatLogIDAndPayload(t *testing.T) {
	t.Parallel()

	meta := &messageContext{
		RoomID:    captureTestRoomID,
		ChatLogID: "3796822474849894401",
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

	if first.ClientRequestID == changed.ClientRequestID {
		t.Fatalf("ClientRequestID = %q, want payload-sensitive id", first.ClientRequestID)
	}
}

func TestReplyCommandLegacyChatLogIDIsRoomScoped(t *testing.T) {
	first := &messageContext{RoomID: "room-1", ChatLogID: "shared-chat-log"}
	firstID := replyCommand(first, testActionAnswer).ClientRequestID

	if retryID := replyCommand(first, testActionAnswer).ClientRequestID; retryID != firstID {
		t.Fatalf("legacy retry ID = %q, want stable %q", retryID, firstID)
	}

	if otherRoomID := replyCommand(&messageContext{RoomID: "room-2", ChatLogID: "shared-chat-log"}, testActionAnswer).ClientRequestID; otherRoomID == firstID {
		t.Fatalf("same legacy ChatLogID in different rooms shares reply ID %q", firstID)
	}
}

func TestReplyCommandFallbackClientRequestIDWhenNoChatLogID(t *testing.T) {
	t.Parallel()

	base := &messageContext{
		RoomID:   captureTestRoomID,
		UserID:   captureTestUserID,
		ThreadID: "thread-1",
	}

	first := replyCommand(base, testActionAnswer)
	if first.ClientRequestID == "" {
		t.Fatal("fallback ClientRequestID is empty, want dedup id when chatLogId absent")
	}

	second := replyCommand(base, testActionAnswer)
	if first.ClientRequestID != second.ClientRequestID {
		t.Fatalf("ClientRequestID = %q then %q, want retry-stable id", first.ClientRequestID, second.ClientRequestID)
	}

	if changed := replyCommand(base, "different answer"); changed.ClientRequestID == first.ClientRequestID {
		t.Fatalf("ClientRequestID = %q, want payload-sensitive id", first.ClientRequestID)
	}

	otherUser := &messageContext{RoomID: captureTestRoomID, UserID: "other-user", ThreadID: "thread-1"}
	if replyCommand(otherUser, testActionAnswer).ClientRequestID == first.ClientRequestID {
		t.Fatal("distinct user produced same dedup id, want user-distinct fallback")
	}

	withChatLog := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: "thread-1", ChatLogID: "3796822474849894401"}
	if replyCommand(withChatLog, testActionAnswer).ClientRequestID == first.ClientRequestID {
		t.Fatal("fallback id collided with chatLogId-based id, want namespace separation")
	}

	noRoom := &messageContext{UserID: captureTestUserID}
	if id := replyCommand(noRoom, testActionAnswer).ClientRequestID; id != "" {
		t.Fatalf("ClientRequestID = %q with no room/chatLogId, want empty (no-dedup)", id)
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
			EventPayload: json.RawMessage(payload),
		},
	})

	if incoming.Text != payload {
		t.Fatalf("Text = %q, want event payload", incoming.Text)
	}

	if incoming.Type != memberidentity.MemberNicknameUpdatedEventType {
		t.Fatalf("Type = %q, want %q", incoming.Type, memberidentity.MemberNicknameUpdatedEventType)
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
			EventPayload: json.RawMessage(payload),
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

func TestPromptCacheKeyFitsUpstreamLengthLimit(t *testing.T) {
	t.Parallel()

	threadID := captureTestThreadID
	key := promptCacheKey(&messageContext{
		RoomID:   "451788135895779",
		ThreadID: threadID,
		UserID:   "267947734",
	})

	if len(key) > 64 {
		t.Fatalf("cache key length = %d, want <= 64 (key=%q)", len(key), key)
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
