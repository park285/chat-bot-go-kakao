package plaintext

import (
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func TestRenderKakaoMatchesUpstreamFixture(t *testing.T) {
	t.Parallel()

	input := "# 제목\n- **강조**\n> 인용\n```js\nconst x=1\n```"
	expected := "**【제목】**\n\n" +
		"⦁ **강조**\n" +
		"`‖ 인용`\n\n" +
		"┏━━━━━ js ━━━━━┓\n" +
		"`const x=1`\n" +
		"┗━━━━━━━━━━━┛"

	got := RenderKakao(input)
	if got != expected {
		t.Fatalf("RenderKakao() = %q, want %q", got, expected)
	}
}

func TestMarkdownLineRenderersLeaveNonMatchesUnchanged(t *testing.T) {
	t.Parallel()

	const line = "plain text"

	for name, render := range map[string]func(string) string{
		"heading":    renderMarkdownHeadingLine,
		"blockquote": renderMarkdownBlockquoteLine,
		"checklist":  renderMarkdownChecklistLine,
		"ordered":    renderMarkdownOrderedListLine,
		"bullet":     renderMarkdownBulletListLine,
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			if got := render(line); got != line {
				t.Fatalf("renderer(%q) = %q, want unchanged", line, got)
			}
		})
	}
}

func TestRenderKakaoAdditionalFixtures(t *testing.T) {
	t.Parallel()

	testCases := []struct {
		name     string
		input    string
		expected string
	}{
		{
			name:     "nested list",
			input:    "# 제목\n  - child\n    - grandchild",
			expected: "**【제목】**\n\n　￮ child\n　　▸ grandchild",
		},
		{
			name:     "closing punctuation zwsp",
			input:    "**끝!**이다",
			expected: "**끝!\u200b**이다",
		},
		{
			name:     "blockquote",
			input:    "> hi\n>> deeper",
			expected: "`‖ hi`\n`  ‖ deeper`",
		},
		{
			name:     "inline quote",
			input:    "> `code`\n> plain",
			expected: "`‖ ⦗ code ⦘`\n`plain`",
		},
	}

	for _, tc := range testCases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := RenderKakao(tc.input)
			if got != tc.expected {
				t.Fatalf("RenderKakao() = %q, want %q", got, tc.expected)
			}
		})
	}
}

func TestRenderKakaoKeepsMalformedMixedDelimitersRaw(t *testing.T) {
	t.Parallel()

	input := "**bold__ and *italic__"
	if got := RenderKakao(input); got != input {
		t.Fatalf("RenderKakao(malformed) = %q, want %q", got, input)
	}
}

func TestRenderKakaoKeepsLatexInsideCodeUntouched(t *testing.T) {
	t.Parallel()

	got := RenderKakao("```tex\n\\frac{x}{y}\n```\n`\\pi`")

	for _, want := range []string{`\frac{x}{y}`, "`\\pi`"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderKakao(code) = %q, want %q", got, want)
		}
	}
}

func TestRenderKakaoTableKeepsPipeInsideInlineCode(t *testing.T) {
	t.Parallel()

	got := RenderKakao("| Expr | Value |\n| --- | --- |\n| `x|y` | ok |")

	for _, want := range []string{"【Expr】", "《1》 `x|y`", "【Value】", "《1》 ok"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderKakao(table) = %q, want %q", got, want)
		}
	}
}

func TestRenderKakaoLeavesUnclosedLooseBracketBlockRaw(t *testing.T) {
	t.Parallel()

	input := "앞문장\n[\n\\pi=\\frac{a}{b}\n닫힘없음"
	if got := RenderKakao(input); got != input {
		t.Fatalf("RenderKakao(unclosed) = %q, want %q", got, input)
	}
}

func TestRenderKakaoCodeFenceExpandsForEmbeddedBackticks(t *testing.T) {
	t.Parallel()

	got := RenderKakao("```js\nconst s = `a`\n```")

	for _, want := range []string{"┏━━━━━ js ━━━━━┓", "```\nconst s = `a`\n```"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderKakao(fence) = %q, want %q", got, want)
		}
	}
}

func TestRenderPlainDelegatesUnicodeConversion(t *testing.T) {
	t.Parallel()

	got := kakaoformat.Render("# 제목\n**hello** and `code`")
	if got != "【제목】\n\n𝗵𝗲𝗹𝗹𝗼 and ⦗ code ⦘" {
		t.Fatalf("kakaoformat.Render() = %q", got)
	}
}
