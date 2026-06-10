package bot

import (
	"encoding/json"
	"reflect"
	"testing"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
)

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
				Type:         memberidentity.MemberNicknameUpdatedEventType,
				EventPayload: json.RawMessage("  " + nicknamePayload + "  "),
			},
			want: nicknamePayload,
		},
		{
			name: "type empty but payload type matches returns payload",
			msg: &webhook.MessageJSON{
				Type:         "",
				EventPayload: json.RawMessage(nicknamePayload),
			},
			want: nicknamePayload,
		},
		{
			name: "unrelated type and payload returns empty",
			msg: &webhook.MessageJSON{
				Type:         testMessageTypeText,
				EventPayload: json.RawMessage(`{"type":"profile_change"}`),
			},
			want: "",
		},
		{
			name: "matching type with empty payload returns empty",
			msg: &webhook.MessageJSON{
				Type:         memberidentity.MemberNicknameUpdatedEventType,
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
