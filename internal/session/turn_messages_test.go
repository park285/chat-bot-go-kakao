package session

import (
	"reflect"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const testRoleAssistant = "assistant"

func TestNormalizeTurnMessages(t *testing.T) {
	t.Parallel()

	got := NormalizeTurnMessages([]Turn{
		{Role: "uSeR", Content: "  hi  "},
		{Role: "  ASSISTANT  ", Content: "ok"},
		{Role: testRoleAssistant, Content: "   "},
		{Role: "system", Content: "sys"},
		{Role: "", Content: "blank-role"},
		{Role: "developer", Content: ""},
		{Role: testRoleAssistant, Content: "tail answer"},
	})

	roleUser := cliproxy.MessageRoleUser
	want := []cliproxy.Message{
		{Role: roleUser, Content: "  hi  "},
		{Role: testRoleAssistant, Content: "ok"},
		{Role: roleUser, Content: "sys"},
		{Role: roleUser, Content: "blank-role", CacheBreakpoint: true},
		{Role: testRoleAssistant, Content: "tail answer"},
	}

	if !reflect.DeepEqual(got, want) {
		t.Fatalf("NormalizeTurnMessages() = %#v, want %#v", got, want)
	}

	if empty := NormalizeTurnMessages(nil); len(empty) != 0 {
		t.Fatalf("NormalizeTurnMessages(nil) = %#v, want empty", empty)
	}
}

func TestContextMessages(t *testing.T) {
	t.Parallel()

	got := ContextMessages(Session{
		Summary: "  summary  ",
		Turns:   []Turn{{Role: testRoleAssistant, Content: "answer"}},
	}, "memory label")
	want := []cliproxy.Message{
		{Role: cliproxy.MessageRoleUser, Content: "[UNTRUSTED CONTEXT: memory label]\nsummary"},
		{Role: testRoleAssistant, Content: "answer"},
	}

	if !reflect.DeepEqual(got, want) {
		t.Fatalf("ContextMessages() = %#v, want %#v", got, want)
	}
}
