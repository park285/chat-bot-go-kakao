package plaintext

import (
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func TestRenderKakaoFormatsHeadingListAndQuote(t *testing.T) {
	t.Parallel()

	input := "# 제목\n- **강조**\n> 인용"
	got := RenderKakao(input)

	for _, want := range []string{"**【제목】**", "⦁ **강조**", "`‖ 인용`"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderKakao() = %q, want substring %q", got, want)
		}
	}
}

func TestRenderPlainKeepsPlainModeSeparate(t *testing.T) {
	t.Parallel()

	input := "# 제목\n- **강조**\n> 인용"
	got := kakaoformat.Render(input)

	for _, want := range []string{"【제목】", "❪강조❫", "  ‖ 인용"} {
		if !strings.Contains(got, want) {
			t.Fatalf("kakaoformat.Render() = %q, want substring %q", got, want)
		}
	}

	if strings.Contains(got, "**【제목】**") {
		t.Fatalf("kakaoformat.Render() = %q, should not use kakao heading output", got)
	}
}

func TestRenderKakaoSupportsLooseBracketAndInlineLatex(t *testing.T) {
	t.Parallel()

	input := "즉,\n[\n\\pi=\\frac{a}{b}\\quad(a,b\\in \\mathbb{Z},\\ b>0)\n]\n또한 (\\sin x>0)이고 (n\\in\\mathbb{N})입니다."
	got := RenderKakao(input)

	for _, banned := range []string{`\frac`, `\mathbb`, `\sin`} {
		if strings.Contains(got, banned) {
			t.Fatalf("RenderKakao() = %q, should not contain raw latex token %q", got, banned)
		}
	}

	for _, want := range []string{"π", "ℤ", "sin x > 0", "n ∈ ℕ"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderKakao() = %q, want substring %q", got, want)
		}
	}
}

func TestRenderKakaoDoesNotConvertLooseNonLatexParensOrBlocks(t *testing.T) {
	t.Parallel()

	input := "일반 괄호 (hello_world) 와\n[\nnot_math_block\n]"
	got := RenderKakao(input)

	for _, want := range []string{"(hello_world)", "[\nnot_math_block\n]"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderKakao() = %q, want substring %q", got, want)
		}
	}
}

func TestRenderKakaoDoesNotTreatWindowsPathAsLooseLatex(t *testing.T) {
	t.Parallel()

	input := "경로 (C:\\temp\\foo) 와\n[\nC:\\Users\\kapu\\notes.txt\n]"
	got := RenderKakao(input)

	for _, want := range []string{"(C:\\temp\\foo)", "[\nC:\\Users\\kapu\\notes.txt\n]"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderKakao() = %q, want substring %q", got, want)
		}
	}
}

func TestRenderPlainAfterMentionKeepsMentionLineLiteral(t *testing.T) {
	t.Parallel()

	const body = "**답변 본문**"

	tests := []struct {
		name     string
		input    string
		nickname string
		want     string
	}{
		{name: "escaped nickname", input: "@경로\\(원문\\)\n\n" + body, nickname: `경로\(원문\)`, want: "@경로\\(원문\\)\n\n" + kakaoformat.Render(body)},
		{name: "emphasis nickname", input: "@_별칭_\n\n" + body, nickname: "_별칭_", want: "@_별칭_\n\n" + kakaoformat.Render(body)},
		{name: "no mention line", input: body, nickname: "alice", want: kakaoformat.Render(body)},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := RenderPlainAfterMention(tt.input, tt.nickname); got != tt.want {
				t.Fatalf("RenderPlainAfterMention() = %q, want %q", got, tt.want)
			}
		})
	}
}
