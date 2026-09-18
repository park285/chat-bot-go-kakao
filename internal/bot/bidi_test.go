package bot

import (
	"testing"
	"unicode"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestMentionReplySanitizesVisiblePrefixButPreservesRawMetadata(t *testing.T) {
	const rawNickname = "민\u202e수"

	cmd, ok := mentionReplyCommand(&types.MessageContext{RoomID: "1", UserID: "7"}, rawNickname)
	if !ok {
		t.Fatal("mentionReplyCommand() ok = false")
	}

	if cmd.Message != "@민수 " {
		t.Fatalf("Message = %q, want sanitized visible prefix", cmd.Message)
	}

	if cmd.Mention == nil || cmd.Mention.Nickname != rawNickname {
		t.Fatalf("Mention = %#v, want raw nickname metadata %q", cmd.Mention, rawNickname)
	}
}

func TestMentionReplyControlsOnlyUsesVisiblePlaceholderAndRawMetadata(t *testing.T) {
	const rawNickname = "\u202e"

	cmd, ok := mentionReplyCommand(&types.MessageContext{RoomID: "1", UserID: "7"}, rawNickname)
	if !ok {
		t.Fatal("mentionReplyCommand() ok = false")
	}

	if cmd.Message != "@사용자 " || cmd.Mention == nil || cmd.Mention.Nickname != rawNickname {
		t.Fatalf("command = %#v, want placeholder prefix and raw metadata", cmd)
	}
}

func TestQuestionStatusNameStripsBidiControlsBeforePlaceholderAndTruncation(t *testing.T) {
	if got := question.SanitizedStatusName(&types.MessageContext{SenderName: "테\u202e스트"}); got != "테스트" {
		t.Fatalf("question.SanitizedStatusName() = %q, want %q", got, "테스트")
	}

	if got := question.SanitizedStatusName(&types.MessageContext{SenderName: "\u202d\u202e"}); got != "사용자" {
		t.Fatalf("question.SanitizedStatusName() = %q, want placeholder", got)
	}

	got := question.SanitizedStatusName(&types.MessageContext{SenderName: "가나다라마바사아자차카타파하가나다라마바사아자차카타파하가나다라마바사아자차카타파하\u202e"})
	if len([]rune(got)) != 40 {
		t.Fatalf("sanitizedStatusName rune count = %d, want 40", len([]rune(got)))
	}

	for _, character := range got {
		if unicode.Is(unicode.Bidi_Control, character) {
			t.Fatalf("status name contains Bidi_Control %U", character)
		}
	}
}
