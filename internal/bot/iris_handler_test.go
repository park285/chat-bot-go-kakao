package bot

import (
	"reflect"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestIncomingMessageFromIrisNilMessageReturnsZeroValue(t *testing.T) {
	t.Parallel()

	incoming := incomingMessageFromIris(nil)

	if !reflect.DeepEqual(incoming, types.IncomingMessage{}) {
		t.Fatalf("incoming = %#v, want zero IncomingMessage", incoming)
	}
}

func TestIncomingMessageFromIrisNilJSONKeepsRoomAndSender(t *testing.T) {
	t.Parallel()

	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:    testHello,
		Room:   captureTestRoomID,
		Sender: new("  Alice  "),
		JSON:   nil,
	})

	if incoming.Text != testHello {
		t.Fatalf("Text = %q, want %q", incoming.Text, testHello)
	}

	if incoming.RoomID != captureTestRoomID {
		t.Fatalf("RoomID = %q, want %q", incoming.RoomID, captureTestRoomID)
	}

	if incoming.SenderName != "Alice" {
		t.Fatalf("SenderName = %q, want trimmed %q", incoming.SenderName, "Alice")
	}

	if incoming.UserID != "" || incoming.ChatLogID != "" || incoming.Type != "" {
		t.Fatalf("JSON-derived fields populated without JSON: %#v", incoming)
	}

	if incoming.Mentions != nil {
		t.Fatalf("Mentions = %#v, want nil without JSON", incoming.Mentions)
	}
}

func TestIncomingMessageFromIrisPreservesSourceCreatedAtMilliseconds(t *testing.T) {
	t.Parallel()

	incoming := incomingMessageFromIris(&webhook.Message{
		JSON: &webhook.MessageJSON{SourceCreatedAtMS: 1_700_000_000_000},
	})

	if incoming.SourceCreatedAtMS != 1_700_000_000_000 {
		t.Fatalf("SourceCreatedAtMS = %d, want 1700000000000", incoming.SourceCreatedAtMS)
	}
}

func TestTrimWebhookDisplayTextPreservesTrimSpaceSemantics(t *testing.T) {
	t.Parallel()

	for _, value := range []string{
		"Alice",
		"  Alice  ",
		"표시이름",
		"\u00a0표시이름\u00a0",
		"이름 안쪽 공백",
		"",
	} {
		if got, want := trimWebhookDisplayText(value), strings.TrimSpace(value); got != want {
			t.Fatalf("trimWebhookDisplayText(%q) = %q, want %q", value, got, want)
		}
	}
}

func TestIncomingMessageFromIrisBlankChatIDDoesNotOverrideRoom(t *testing.T) {
	t.Parallel()

	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID: captureTestUserID,
			ChatID: "   ",
		},
	})

	if incoming.RoomID != captureTestRoomID {
		t.Fatalf("RoomID = %q, want room alias preserved for blank chat_id", incoming.RoomID)
	}
}

func TestIncomingMessageFromIrisTrimsStringFields(t *testing.T) {
	t.Parallel()

	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskCommand,
		Room: "room-alias",
		JSON: &webhook.MessageJSON{
			ChatID:     "  chat-9  ",
			UserID:     "  user-9  ",
			ChatLogID:  "  log-9  ",
			RoomType:   "  DirectChat  ",
			RoomLinkID: "  link-9  ",
			Type:       "  text  ",
		},
	})

	if incoming.RoomID != "chat-9" {
		t.Fatalf("RoomID = %q, want trimmed chat-9", incoming.RoomID)
	}

	if incoming.UserID != "user-9" {
		t.Fatalf("UserID = %q, want trimmed user-9", incoming.UserID)
	}

	if incoming.ChatLogID != "log-9" {
		t.Fatalf("ChatLogID = %q, want trimmed log-9", incoming.ChatLogID)
	}

	if incoming.RoomType != testRoomTypeDirectChat {
		t.Fatalf("RoomType = %q, want trimmed DirectChat", incoming.RoomType)
	}

	if incoming.RoomLinkID != "link-9" {
		t.Fatalf("RoomLinkID = %q, want trimmed link-9", incoming.RoomLinkID)
	}

	if incoming.Type != testMessageTypeText {
		t.Fatalf("Type = %q, want trimmed text", incoming.Type)
	}
}

func TestIncomingMessageFromIrisThreadScopeOnlyAppliedWhenPositive(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name      string
		scope     *int
		wantScope int
	}{
		{name: "nil", scope: nil, wantScope: 0},
		{name: "zero", scope: new(0), wantScope: 0},
		{name: "negative", scope: new(-3), wantScope: 0},
		{name: "positive", scope: new(2), wantScope: 2},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			incoming := incomingMessageFromIris(&webhook.Message{
				Msg:  testAskCommand,
				Room: captureTestRoomID,
				JSON: &webhook.MessageJSON{
					UserID:      captureTestUserID,
					ThreadScope: tc.scope,
				},
			})

			if incoming.ThreadScope != tc.wantScope {
				t.Fatalf("ThreadScope = %d, want %d", incoming.ThreadScope, tc.wantScope)
			}
		})
	}
}

func TestIncomingMessageFromIrisTrimsThreadID(t *testing.T) {
	t.Parallel()

	withThread := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:   captureTestUserID,
			ThreadID: new("  thread-9  "),
		},
	})

	if withThread.ThreadID != "thread-9" {
		t.Fatalf("ThreadID = %q, want trimmed thread-9", withThread.ThreadID)
	}

	withoutThread := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:   captureTestUserID,
			ThreadID: nil,
		},
	})

	if withoutThread.ThreadID != "" {
		t.Fatalf("ThreadID = %q, want empty for nil thread_id", withoutThread.ThreadID)
	}
}

func TestIncomingMessageFromIrisDoesNotTrustAttachmentMentions(t *testing.T) {
	t.Parallel()

	attachment := `{"mentions":[{"user_id":"8691114094424718810","name":"카푸치노","at":[4],"len":4}]}`
	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  "!누구 @카푸치노",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:     testOperatorID,
			Attachment: attachment,
		},
	})

	if incoming.Attachment != attachment {
		t.Fatalf("Attachment = %q, want raw attachment preserved", incoming.Attachment)
	}

	if incoming.Mentions != nil {
		t.Fatalf("Mentions = %#v, want nil (attachment fallback deferred to messageContextFromIncoming)", incoming.Mentions)
	}

	meta := messageContextFromIncoming(&incoming)
	if len(meta.Mentions) != 0 {
		t.Fatalf("meta.Mentions = %#v, want no attachment-derived targets", meta.Mentions)
	}
}

func TestIncomingMessageFromIrisStructuredMentionsTakePrecedenceOverAttachment(t *testing.T) {
	t.Parallel()

	attachment := `{"mentions":[{"user_id":"111","name":"fromAttachment","at":[0],"len":1}]}`
	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  "@x",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:     testOperatorID,
			Attachment: attachment,
			Mentions: []webhook.WebhookMention{
				{UserID: "222", Nickname: "fromStructured", At: []int{0}, Len: 1},
			},
		},
	})

	if len(incoming.Mentions) != 1 {
		t.Fatalf("Mentions len = %d, want 1", len(incoming.Mentions))
	}

	if incoming.Mentions[0].UserID != "222" || incoming.Mentions[0].Nickname != "fromStructured" {
		t.Fatalf("Mentions[0] = %#v, want structured mention to win", incoming.Mentions[0])
	}
}

func TestIncomingMessageFromIrisTypeFromEventPayloadOnlyWhenTypeEmpty(t *testing.T) {
	t.Parallel()

	payload := `{"type":"member_nickname_updated"}`

	emptyType := incomingMessageFromIris(&webhook.Message{
		Msg:  testHello,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:       captureTestUserID,
			Type:         "",
			EventPayload: []byte(payload),
		},
	})

	if emptyType.Type != iris.EventTypeMemberNicknameUpdated {
		t.Fatalf("Type = %q, want event payload type fallback", emptyType.Type)
	}

	presetType := incomingMessageFromIris(&webhook.Message{
		Msg:  testHello,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:       captureTestUserID,
			Type:         testMessageTypeText,
			EventPayload: []byte(payload),
		},
	})

	if presetType.Type != testMessageTypeText {
		t.Fatalf("Type = %q, want preset type preserved over payload fallback", presetType.Type)
	}
}

func TestIncomingMentionTargetsFromWebhookMentions(t *testing.T) {
	t.Parallel()

	if got := incomingMentionTargetsFromWebhookMentions(nil); got != nil {
		t.Fatalf("nil input = %#v, want nil", got)
	}

	if got := incomingMentionTargetsFromWebhookMentions([]webhook.WebhookMention{}); got != nil {
		t.Fatalf("empty input = %#v, want nil", got)
	}

	got := incomingMentionTargetsFromWebhookMentions([]webhook.WebhookMention{
		{UserID: "  ", Nickname: "blank-skipped"},
		{UserID: "  42  ", Nickname: "  Bob  ", At: []int{1, 2}, Len: 3},
	})

	if len(got) != 1 {
		t.Fatalf("targets len = %d, want 1 (blank userID skipped)", len(got))
	}

	target := got[0]
	if target.UserID != "42" {
		t.Fatalf("UserID = %q, want trimmed 42", target.UserID)
	}

	if target.Nickname != "Bob" {
		t.Fatalf("Nickname = %q, want trimmed Bob", target.Nickname)
	}

	if !reflect.DeepEqual(target.At, []int{1, 2}) {
		t.Fatalf("At = %#v, want [1 2]", target.At)
	}

	if target.Len != 3 {
		t.Fatalf("Len = %d, want 3", target.Len)
	}
}

func TestIncomingMentionTargetsCopiesAtSlice(t *testing.T) {
	t.Parallel()

	source := []webhook.WebhookMention{
		{UserID: "99", At: []int{5, 6}, Len: 2},
	}

	got := incomingMentionTargetsFromWebhookMentions(source)
	if len(got) != 1 {
		t.Fatalf("targets len = %d, want 1", len(got))
	}

	got[0].At[0] = 1000
	if source[0].At[0] != 5 {
		t.Fatalf("source At mutated to %d, want defensive copy keeping 5", source[0].At[0])
	}
}

func TestEventPayloadType(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name string
		raw  string
		want string
	}{
		{name: "empty", raw: "", want: ""},
		{name: "whitespace", raw: "   ", want: ""},
		{name: "invalid json", raw: "{not json", want: ""},
		{name: "no type field", raw: `{"foo":"bar"}`, want: ""},
		{name: "type field", raw: `{"type":"member_nickname_updated"}`, want: "member_nickname_updated"},
		{name: "type padded", raw: `{"type":"  text  "}`, want: testMessageTypeText},
		{name: "surrounding whitespace", raw: "  " + `{"type":"x"}` + "  ", want: "x"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := eventPayloadType([]byte(tc.raw)); got != tc.want {
				t.Fatalf("eventPayloadType(%q) = %q, want %q", tc.raw, got, tc.want)
			}
		})
	}
}

func TestSemanticEventPayloadText(t *testing.T) {
	t.Parallel()

	if got := semanticEventPayloadText(nil); got != "" {
		t.Fatalf("nil MessageJSON = %q, want empty", got)
	}

	nicknamePayload := `{"type":"member_nickname_updated","currentDisplayName":"변경닉"}`

	cases := []struct {
		name string
		msg  *webhook.MessageJSON
		want string
	}{
		{
			name: "type matches member_nickname_updated returns trimmed payload",
			msg: &webhook.MessageJSON{
				Type:         iris.EventTypeMemberNicknameUpdated,
				EventPayload: []byte("  " + nicknamePayload + "  "),
			},
			want: nicknamePayload,
		},
		{
			name: "type empty but payload type matches returns payload",
			msg: &webhook.MessageJSON{
				Type:         "",
				EventPayload: []byte(nicknamePayload),
			},
			want: nicknamePayload,
		},
		{
			name: "unrelated type and payload returns empty",
			msg: &webhook.MessageJSON{
				Type:         testMessageTypeText,
				EventPayload: []byte(`{"type":"profile_change"}`),
			},
			want: "",
		},
		{
			name: "matching type with empty payload returns empty",
			msg: &webhook.MessageJSON{
				Type:         iris.EventTypeMemberNicknameUpdated,
				EventPayload: nil,
			},
			want: "",
		},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := semanticEventPayloadText(tc.msg); got != tc.want {
				t.Fatalf("semanticEventPayloadText = %q, want %q", got, tc.want)
			}
		})
	}
}
