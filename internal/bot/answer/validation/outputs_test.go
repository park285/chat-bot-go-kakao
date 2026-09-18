package validation

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestOutputsRejectsNULBeforeOutbox(t *testing.T) {
	t.Parallel()

	protection, err := bottypes.NewGenerationProtectionFromInstructions("Explain mathematical expressions accurately and keep the user's original code examples unchanged.")
	if err != nil {
		t.Fatal(err)
	}

	for _, structured := range []bool{false, true} {
		for _, output := range []contracts.AnswerOutput{
			{ReplyText: "\x00𝐌𝐀𝐓𝐇𝐂𝐎𝐃𝐄0\x005", StorageText: `$\mathbf{\$5}$`},
			{ReplyText: "ok", StorageText: "original\x00"},
		} {
			if err := Outputs(protection, output, structured); err == nil || !strings.Contains(err.Error(), "NUL") {
				t.Fatalf("expected NUL rejection, got %v", err)
			}
		}

		if err := Outputs(protection, contracts.AnswerOutput{ReplyText: "$𝟓", StorageText: `$\mathbf{\$5}$`}, structured); err != nil {
			t.Fatalf("valid math rejected: %v", err)
		}
	}
}
