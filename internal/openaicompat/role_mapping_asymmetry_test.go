package openaicompat

import (
	jsonv2 "encoding/json/v2"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func roleOfTypedItem(t *testing.T, raw []byte) string {
	t.Helper()

	var decoded struct {
		Role string `json:"role"`
	}

	if err := jsonv2.Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("Unmarshal(typed item) error = %v", err)
	}

	return decoded.Role
}

func TestConvertMessagesMapsDeveloperAndDowngradesUnknownRole(t *testing.T) {
	t.Parallel()

	converted := convertRawMessages([]ai.Message{
		{Role: messageRoleDeveloper, Content: "a"},
		{Role: "tool", Content: "b"},
		{Role: messageRoleAssistant, Content: "c"},
		{Role: messageRoleSystem, Content: "d"},
	})

	if len(converted) != 4 {
		t.Fatalf("len(converted) = %d, want 4", len(converted))
	}

	wantRoles := []string{messageRoleDeveloper, messageRoleUser, messageRoleAssistant, messageRoleSystem}

	for i := range converted {
		raw, err := jsonv2.Marshal(converted[i])
		if err != nil {
			t.Fatalf("Marshal(converted[%d]) error = %v", i, err)
		}

		if got := roleOfTypedItem(t, raw); got != wantRoles[i] {
			t.Fatalf("typed item[%d] role = %q, want %q", i, got, wantRoles[i])
		}
	}
}

func chatMessageRole(t *testing.T, msg any) string {
	t.Helper()

	raw, err := jsonv2.Marshal(msg)
	if err != nil {
		t.Fatalf("Marshal(chat message) error = %v", err)
	}

	var decoded struct {
		Role string `json:"role"`
	}

	if err := jsonv2.Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("Unmarshal(chat message) error = %v", err)
	}

	return decoded.Role
}

func TestConvertChatMessagesDowngradesUnmappedRoleToUser(t *testing.T) {
	t.Parallel()

	converted := convertChatMessages([]ai.Message{
		{Role: "Developer", Content: "a"},
		{Role: "TOOL", Content: "b"},
		{Role: messageRoleAssistant, Content: "c"},
		{Role: messageRoleSystem, Content: "d"},
		{Role: messageRoleUser, Content: "e"},
	}, nil)

	if len(converted) != 5 {
		t.Fatalf("len(converted) = %d, want 5", len(converted))
	}

	wantRoles := []string{messageRoleUser, messageRoleUser, messageRoleAssistant, messageRoleSystem, messageRoleUser}

	for i := range converted {
		if got := chatMessageRole(t, converted[i]); got != wantRoles[i] {
			t.Fatalf("chat message[%d] role = %q, want %q (unmapped downgraded to user)", i, got, wantRoles[i])
		}
	}
}

func TestConvertRawMessagesMapsDeveloperAndDowngradesUnknownRole(t *testing.T) {
	t.Parallel()

	out := convertRawMessages([]ai.Message{
		{Role: "Developer", Content: "a"},
		{Role: "TOOL", Content: "b"},
		{Role: messageRoleAssistant, Content: "c"},
	})

	if len(out) != 3 {
		t.Fatalf("len(out) = %d, want 3", len(out))
	}

	wantRoles := []string{messageRoleDeveloper, messageRoleUser, messageRoleAssistant}

	for i := range out {
		got := testutil.AssertType[string](t, "got", out[i][payloadFieldRole])

		if got != wantRoles[i] {
			t.Fatalf("raw message[%d] role = %q, want %q", i, got, wantRoles[i])
		}
	}
}
