package sim

import (
	"reflect"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestNormalizeSessionTurns(t *testing.T) {
	t.Parallel()

	got := session.NormalizeTurnMessages([]session.Turn{
		{Role: "user", Content: "  hi  "},
		{Role: "  ASSISTANT  ", Content: "ok"},
		{Role: "assistant", Content: "   "},
		{Role: "system", Content: "sys"},
		{Role: "", Content: "blank-role"},
		{Role: "developer", Content: ""},
	})

	want := []cliproxy.Message{
		{Role: "user", Content: "  hi  "},
		{Role: "assistant", Content: "ok"},
		{Role: "user", Content: "sys"},
		{Role: "user", Content: "blank-role", CacheBreakpoint: true},
	}

	if !reflect.DeepEqual(got, want) {
		t.Fatalf("session.NormalizeTurnMessages() = %#v, want %#v", got, want)
	}

	if empty := session.NormalizeTurnMessages(nil); len(empty) != 0 {
		t.Fatalf("session.NormalizeTurnMessages(nil) = %#v, want empty", empty)
	}
}
