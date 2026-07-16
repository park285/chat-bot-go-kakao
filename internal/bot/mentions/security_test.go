package mentions

import (
	"fmt"
	"strings"
	"testing"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestTargetsFromAttachmentRequiresNumericUserIDsAndDeduplicates(t *testing.T) {
	t.Parallel()

	attachment := `{"mentions":[` +
		`{"user_id":"00123","nickname":"first","at":[4],"len":1},` +
		`{"userId":123,"nickname":"duplicate","at":[7],"len":1},` +
		`{"user_id":"not-a-user","nickname":"forged","at":[10],"len":1}` +
		`]}`

	got := TargetsFromAttachment(attachment)
	if len(got) != 1 {
		t.Fatalf("TargetsFromAttachment() len = %d, want 1", len(got))
	}

	if got[0].UserID != "123" || got[0].Nickname != "first" {
		t.Fatalf("target = %#v, want canonical first target", got[0])
	}
}

func TestNormalizedTargetsCapsLookupAmplification(t *testing.T) {
	t.Parallel()

	targets := make([]bottypes.IncomingMentionTarget, 0, maxMentionTargets+4)
	for i := 1; i <= maxMentionTargets+4; i++ {
		targets = append(targets, bottypes.IncomingMentionTarget{UserID: fmt.Sprintf("%d", i)})
	}

	got := NormalizedTargets(targets)
	if len(got) != maxMentionTargets {
		t.Fatalf("NormalizedTargets() len = %d, want %d", len(got), maxMentionTargets)
	}
}

func TestTargetsWithPromptNamesCapsAndDeduplicatesBeforeMatching(t *testing.T) {
	t.Parallel()

	promptParts := make([]string, 0, maxMentionTargets+2)
	targets := make([]bottypes.IncomingMentionTarget, 0, maxMentionTargets+3)

	for i := 1; i <= maxMentionTargets+2; i++ {
		promptParts = append(promptParts, "@a")
		targets = append(targets, bottypes.IncomingMentionTarget{UserID: fmt.Sprintf("%d", i), Nickname: "n", Len: 1})
	}

	targets = append(targets, bottypes.IncomingMentionTarget{UserID: "1", Nickname: "duplicate", Len: 1})

	got := TargetsWithPromptNames(strings.Join(promptParts, " "), targets)
	if len(got) != maxMentionTargets {
		t.Fatalf("TargetsWithPromptNames() len = %d, want %d", len(got), maxMentionTargets)
	}
}
