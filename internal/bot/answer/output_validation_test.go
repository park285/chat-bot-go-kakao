package answer

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func TestOutputsRejectsNULBeforeOutbox(t *testing.T) {
	t.Parallel()

	protection, err := prompt.NewGenerationProtectionFromInstructions("Explain mathematical expressions accurately and keep the user's original code examples unchanged.")
	if err != nil {
		t.Fatal(err)
	}

	for _, output := range []AnswerOutput{
		{ReplyText: "\x00𝐌𝐀𝐓𝐇𝐂𝐎𝐃𝐄0\x005", StorageText: `$\mathbf{\$5}$`},
		{ReplyText: "ok", StorageText: "original\x00"},
	} {
		if err := validateOutputs(protection, output); err == nil || !strings.Contains(err.Error(), "NUL") {
			t.Fatalf("expected NUL rejection, got %v", err)
		}
	}

	if err := validateOutputs(protection, AnswerOutput{ReplyText: "$𝟓", StorageText: `$\mathbf{\$5}$`}); err != nil {
		t.Fatalf("valid math rejected: %v", err)
	}
}
