package cliproxy

import (
	"testing"

	json "github.com/park285/shared-go/pkg/json"
)

func roleOfTypedItem(t *testing.T, raw []byte) string {
	t.Helper()

	var decoded struct {
		Role string `json:"role"`
	}

	if err := json.Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("Unmarshal(typed item) error = %v", err)
	}

	return decoded.Role
}

func TestConvertMessagesDowngradesUnmappedRoleToUser(t *testing.T) {
	t.Parallel()

	converted := convertMessages([]Message{
		{Role: "developer", Content: "a"},
		{Role: "tool", Content: "b"},
		{Role: messageRoleAssistant, Content: "c"},
		{Role: messageRoleSystem, Content: "d"},
	})

	if len(converted) != 4 {
		t.Fatalf("len(converted) = %d, want 4", len(converted))
	}

	wantRoles := []string{messageRoleUser, messageRoleUser, messageRoleAssistant, messageRoleSystem}

	for i := range converted {
		raw, err := json.Marshal(converted[i])
		if err != nil {
			t.Fatalf("Marshal(converted[%d]) error = %v", i, err)
		}

		if got := roleOfTypedItem(t, raw); got != wantRoles[i] {
			t.Fatalf("typed item[%d] role = %q, want %q (unmapped downgraded to user)", i, got, wantRoles[i])
		}
	}
}

func chatMessageRole(t *testing.T, msg any) string {
	t.Helper()

	raw, err := json.Marshal(msg)
	if err != nil {
		t.Fatalf("Marshal(chat message) error = %v", err)
	}

	var decoded struct {
		Role string `json:"role"`
	}

	if err := json.Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("Unmarshal(chat message) error = %v", err)
	}

	return decoded.Role
}

func TestConvertChatMessagesDowngradesUnmappedRoleToUser(t *testing.T) {
	t.Parallel()

	converted := convertChatMessages(&CompletionRequest{
		Messages: []Message{
			{Role: "Developer", Content: "a"},
			{Role: "TOOL", Content: "b"},
			{Role: messageRoleAssistant, Content: "c"},
			{Role: messageRoleSystem, Content: "d"},
			{Role: messageRoleUser, Content: "e"},
		},
	})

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

func TestConvertRawMessagesPreservesUnmappedRoleAsymmetry(t *testing.T) {
	t.Parallel()

	out := convertRawMessages([]Message{
		{Role: "Developer", Content: "a"},
		{Role: "TOOL", Content: "b"},
		{Role: messageRoleAssistant, Content: "c"},
	})

	if len(out) != 3 {
		t.Fatalf("len(out) = %d, want 3", len(out))
	}

	wantRoles := []string{"developer", "tool", messageRoleAssistant}

	for i := range out {
		got, _ := out[i][payloadFieldRole].(string)
		if got != wantRoles[i] {
			t.Fatalf("raw message[%d] role = %q, want %q (streaming preserves lowercased original)", i, got, wantRoles[i])
		}
	}
}
