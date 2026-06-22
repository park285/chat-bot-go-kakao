package mentions

import (
	"testing"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestTargetsWithPromptNamesPreferOffsetsOverOrdinalOrder(t *testing.T) {
	t.Parallel()

	prompt := "!채팅 😀 @첫번째 @두번째"
	targets := []bottypes.IncomingMentionTarget{
		{UserID: "2", Nickname: "attachment-second", At: []int{12}, Len: 3},
		{UserID: "1", Nickname: "attachment-first", At: []int{7}, Len: 3},
	}

	got := TargetsWithPromptNames(prompt, targets)
	if len(got) != 2 {
		t.Fatalf("targets len = %d, want 2", len(got))
	}

	if got[0].Nickname != "두번째" {
		t.Fatalf("first nickname = %q, want offset-selected second mention", got[0].Nickname)
	}

	if got[1].Nickname != "첫번째" {
		t.Fatalf("second nickname = %q, want offset-selected first mention", got[1].Nickname)
	}
}

func TestTargetsWithPromptNamesFallsBackToOrdinalWhenOffsetInvalid(t *testing.T) {
	t.Parallel()

	prompt := "!채팅 @첫번째 @두번째"
	targets := []bottypes.IncomingMentionTarget{
		{UserID: "1", Nickname: "attachment-first", At: []int{99}, Len: 3},
		{UserID: "2", Nickname: "attachment-second", Len: 3},
	}

	got := TargetsWithPromptNames(prompt, targets)
	if len(got) != 2 {
		t.Fatalf("targets len = %d, want 2", len(got))
	}

	if got[0].Nickname != "첫번째" {
		t.Fatalf("first nickname = %q, want ordinal fallback first mention", got[0].Nickname)
	}

	if got[1].Nickname != "두번째" {
		t.Fatalf("second nickname = %q, want ordinal fallback second mention", got[1].Nickname)
	}
}

func TestTargetsWithPromptNamesDropsUnmatchedMetadata_da81189b(t *testing.T) {
	t.Parallel()

	targets := []bottypes.IncomingMentionTarget{
		{UserID: "1", Nickname: "stale-attachment", At: []int{99}, Len: 3},
	}

	got := TargetsWithPromptNames("!프로필 1234567890", targets)
	if len(got) != 0 {
		t.Fatalf("targets len = %d, want 0 for prompt without matching @mention", len(got))
	}
}
