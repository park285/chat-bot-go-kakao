package memberidentity

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"
	"unicode"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestNicknameUpdateSanitizesNotificationAndLogButKeepsRawEventEquality(t *testing.T) {
	var logs bytes.Buffer

	runtime := &recordingRuntime{}
	controller := Controller{Deps: Deps{
		Replier: runtime, Messages: newTestMessages(t), NicknameEvents: NewNicknameEventDeduper(),
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), `{"type":"member_nickname_updated","sourceLogId":7,"chatId":8,"userId":9,"previousDisplayName":"같음","currentDisplayName":"같\u202e음","createdAtMs":10}`, &types.MessageContext{})

	if runtime.calls != 1 {
		t.Fatalf("notification calls = %d, want 1 because raw event names differ", runtime.calls)
	}

	assertMemberIdentityNoBidi(t, runtime.messages[0])
	assertMemberIdentityNoBidi(t, logs.String())

	if !strings.Contains(runtime.messages[0], "이전 닉네임: 같음") || !strings.Contains(runtime.messages[0], "현재 닉네임: 같음") {
		t.Fatalf("message = %q, want sanitized names", runtime.messages[0])
	}
}

func TestNicknameUpdateControlsOnlyUsesDisplayPlaceholders(t *testing.T) {
	runtime := &recordingRuntime{}
	controller := Controller{Deps: Deps{Replier: runtime, Messages: newTestMessages(t), NicknameEvents: NewNicknameEventDeduper()}}

	controller.HandleMemberNicknameUpdated(t.Context(), `{"type":"member_nickname_updated","sourceLogId":7,"chatId":8,"userId":9,"previousDisplayName":"\u202d","currentDisplayName":"\u202e","createdAtMs":10}`, &types.MessageContext{})

	if runtime.calls != 1 || !strings.Contains(runtime.messages[0], "(이전 닉 없음)") || !strings.Contains(runtime.messages[0], "(현재 닉 없음)") {
		t.Fatalf("messages = %#v, want controls-only placeholders", runtime.messages)
	}
}

func assertMemberIdentityNoBidi(t *testing.T, value string) {
	t.Helper()

	for _, character := range value {
		if unicode.Is(unicode.Bidi_Control, character) {
			t.Fatalf("value contains Bidi_Control %U: %q", character, value)
		}
	}
}
