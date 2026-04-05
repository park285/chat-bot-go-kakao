package app

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestBuildAnswerRendererUsesPlaintextFlag(t *testing.T) {
	t.Parallel()

	input := "# 제목\n- **강조**\n> 인용"

	disabled := buildAnswerRenderer(&config.Config{PlaintextRenderEnabled: false})
	if got := disabled(input); got != input {
		t.Fatalf("buildAnswerRenderer(flag=false) = %q, want original %q", got, input)
	}

	enabled := buildAnswerRenderer(&config.Config{PlaintextRenderEnabled: true})

	got := enabled(input)
	if got == input {
		t.Fatalf("buildAnswerRenderer(flag=true) = %q, want transformed output", got)
	}

	for _, want := range []string{"**【제목】**", "⦁ **강조**", "`‖ 인용`"} {
		if !strings.Contains(got, want) {
			t.Fatalf("buildAnswerRenderer(flag=true) = %q, want substring %q", got, want)
		}
	}
}
