package plaintext

import (
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func TestRenderMathMarkdownPreservesNativeRichTextSource(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		"# 제목\n- **강조**\n> 인용",
		"**'응급환자 이송(구급차)'**과 **'국가 원수 경호 및 안보(대통령 탑승)'**라는 목적",
		"***굵은 기울임***과 ~~취소선~~, ||스포일러||",
		"| 이름 | 값 |\n| --- | --- |\n| `a|b` | **강조** |",
		"```tex\n$\\frac12$\n```\n`$\\pi$`",
		"[**링크**](https://example.com/a_(b))\n\n[참조][id]\n\n[id]: /$x^2$/file",
		"원래\u200b문자와 결합 문자 x\u0336",
	} {
		if got := RenderMathMarkdown(input); got != input {
			t.Fatalf("RenderMathMarkdown() = %q, want unchanged %q", got, input)
		}
	}
}

func TestRenderPlainKeepsReadableContentAndLinkDestinations(t *testing.T) {
	t.Parallel()

	input := "# 제목\n- **강조**\n> 인용\n\n[출처](https://example.com/source)"
	got := kakaoformat.Render(input)

	for _, want := range []string{"제목", "강조", "인용", "출처", "https://example.com/source"} {
		if !strings.Contains(got, want) {
			t.Fatalf("kakaoformat.Render() = %q, missing %q", got, want)
		}
	}

	for _, markup := range []string{"# 제목", "**강조**", "[출처]("} {
		if strings.Contains(got, markup) {
			t.Fatalf("kakaoformat.Render() = %q, contains Markdown %q", got, markup)
		}
	}
}

func TestRenderMathMarkdownSupportsLooseBracketAndInlineLatex(t *testing.T) {
	t.Parallel()

	input := "즉,\n[\n\\pi=\\frac{a}{b}\\quad(a,b\\in \\mathbb{Z},\\ b>0)\n]\n또한 (\\sin x>0)이고 (n\\in\\mathbb{N})입니다."
	got := RenderMathMarkdown(input)

	for _, banned := range []string{`\frac`, `\mathbb`, `\sin`} {
		if strings.Contains(got, banned) {
			t.Fatalf("RenderMathMarkdown() = %q, should not contain raw latex token %q", got, banned)
		}
	}

	for _, want := range []string{"π", "ℤ", "sin x > 0", "n ∈ ℕ"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderMathMarkdown() = %q, want substring %q", got, want)
		}
	}
}

func TestRenderMathMarkdownDoesNotConvertLooseNonLatexParensOrBlocks(t *testing.T) {
	t.Parallel()

	input := "일반 괄호 (hello_world) 와\n[\nnot_math_block\n]"
	got := RenderMathMarkdown(input)

	for _, want := range []string{"(hello_world)", "[\nnot_math_block\n]"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderMathMarkdown() = %q, want substring %q", got, want)
		}
	}
}

func TestRenderMathMarkdownDoesNotTreatWindowsPathAsLooseLatex(t *testing.T) {
	t.Parallel()

	input := "경로 (C:\\temp\\foo) 와\n[\nC:\\Users\\kapu\\notes.txt\n]"
	got := RenderMathMarkdown(input)

	for _, want := range []string{"(C:\\temp\\foo)", "[\nC:\\Users\\kapu\\notes.txt\n]"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderMathMarkdown() = %q, want substring %q", got, want)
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
