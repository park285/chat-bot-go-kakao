package plaintext

import (
	"strings"
	"testing"
)

func TestRenderMarkdownMatchesUpstreamPlainFixtures(t *testing.T) {
	t.Parallel()

	testCases := []struct {
		name     string
		input    string
		expected string
	}{
		{
			name:  "basic",
			input: "# 제목\n- **강조** 항목\n- `code`\n[링크](https://example.com)",
			expected: "\n      【제목】\n\n" +
				"⦁ ❪강조❫ 항목\n" +
				"⦁ ⦗ code ⦘\n" +
				"링크( https://example.com )",
		},
		{
			name:  "table",
			input: "| Name | Score |\n| --- | --- |\n| Kim | 10 |\n| Lee | 20 |",
			expected: "【Name】\n" +
				"    《1》 Kim\n" +
				"    《2》 Lee\n" +
				"-------------------------\n" +
				"【Score】\n" +
				"    《1》 10\n" +
				"    《2》 20\n" +
				"-------------------------\n",
		},
		{
			name:     "rule and checkbox",
			input:    "---\n- [x] done\n- [ ] todo",
			expected: "━━━━━━━━━━━━━━━━━━━━\n✔ done\n✖ todo",
		},
		{
			name:     "image",
			input:    "![도표](https://example.com/a.png)",
			expected: "도표( https://example.com/a.png )",
		},
		{
			name:     "ascii emphasis",
			input:    "***abc*** **abc** *abc* ~~abc~~",
			expected: "𝙖𝙗𝙘 𝗮𝗯𝗰 𝘢𝘣𝘤 a̶b̶c̶",
		},
	}

	for _, tc := range testCases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := RenderMarkdown(tc.input, MarkdownOptions{})
			if got != tc.expected {
				t.Fatalf("RenderMarkdown() = %q, want %q", got, tc.expected)
			}
		})
	}
}

func TestRenderMarkdownMatchesUpstreamKakaoFixture(t *testing.T) {
	t.Parallel()

	input := "# 제목\n- **강조**\n> 인용\n```js\nconst x=1\n```"
	expected := "\n**【제목】**\n\n" +
		"⦁ **강조**\n" +
		"`‖ 인용`\n\n" +
		"┏━━━━━ js ━━━━━┓\n" +
		"`const x=1`\n" +
		"┗━━━━━━━━━━━┛\n"

	got := RenderMarkdown(input, MarkdownOptions{UseKakaoMarkdown: true})
	if got != expected {
		t.Fatalf("RenderMarkdown(kakao) = %q, want %q", got, expected)
	}
}

func TestMarkdownLineRenderersLeaveNonMatchesUnchanged(t *testing.T) {
	t.Parallel()

	const line = "plain text"

	for name, render := range map[string]func(string) string{
		"heading":    func(input string) string { return renderMarkdownHeadingLine(input, MarkdownOptions{}) },
		"blockquote": func(input string) string { return renderMarkdownBlockquoteLine(input, MarkdownOptions{}) },
		"checklist":  func(input string) string { return renderMarkdownChecklistLineWithMode(input, false) },
		"ordered":    func(input string) string { return renderMarkdownOrderedListLineWithMode(input, false) },
		"bullet":     func(input string) string { return renderMarkdownBulletListLineWithMode(input, false) },
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			if got := render(line); got != line {
				t.Fatalf("renderer(%q) = %q, want unchanged", line, got)
			}
		})
	}
}

func TestRenderMarkdownMatchesUpstreamWrappedCodeBlockFixture(t *testing.T) {
	t.Parallel()

	input := "````\n```js\nconst x=1\n```\n````"
	expected := "\n┏━━━━━ js ━━━━━┓\n```\nconst x=1\n```\n┗━━━━━━━━━━━┛\n"

	got := RenderMarkdown(input, MarkdownOptions{})
	if got != expected {
		t.Fatalf("RenderMarkdown(wrapped code) = %q, want %q", got, expected)
	}
}

func TestRenderMarkdownMatchesUpstreamAdditionalKakaoFixtures(t *testing.T) {
	t.Parallel()

	testCases := []struct {
		name     string
		input    string
		expected string
	}{
		{
			name:     "nested list",
			input:    "# 제목\n  - child\n    - grandchild",
			expected: "\n**【제목】**\n\n　￮ child\n　　▸ grandchild",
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

			got := RenderMarkdown(tc.input, MarkdownOptions{UseKakaoMarkdown: true})
			if got != tc.expected {
				t.Fatalf("RenderMarkdown(kakao) = %q, want %q", got, tc.expected)
			}
		})
	}
}

func TestRenderMarkdownKakaoKeepsMalformedMixedDelimitersRaw(t *testing.T) {
	t.Parallel()

	input := "**bold__ and *italic__"

	got := RenderMarkdown(input, MarkdownOptions{UseKakaoMarkdown: true})
	if got != input {
		t.Fatalf("RenderMarkdown(kakao malformed) = %q, want %q", got, input)
	}
}

func TestRenderMarkdownKeepsLatexInsideCodeUntouched(t *testing.T) {
	t.Parallel()

	input := "```tex\n\\frac{x}{y}\n```\n`\\pi`"
	got := RenderMarkdown(input, MarkdownOptions{})

	for _, want := range []string{`\frac{x}{y}`, `⦗ \pi ⦘`} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderMarkdown(code) = %q, want substring %q", got, want)
		}
	}
}

func TestRenderMarkdownTableKeepsPipeInsideInlineCode(t *testing.T) {
	t.Parallel()

	input := "| Expr | Value |\n| --- | --- |\n| `x|y` | ok |"
	got := RenderMarkdown(input, MarkdownOptions{})

	for _, want := range []string{"【Expr】", "《1》 ⦗ x|y ⦘", "【Value】", "《1》 ok"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderMarkdown(table inline code) = %q, want substring %q", got, want)
		}
	}
}

func TestRenderMarkdownKakaoTableKeepsPipeInsideInlineCode(t *testing.T) {
	t.Parallel()

	input := "| Expr | Value |\n| --- | --- |\n| `x|y` | ok |"
	got := RenderMarkdown(input, MarkdownOptions{UseKakaoMarkdown: true})

	for _, want := range []string{"【Expr】", "《1》 `x|y`", "【Value】", "《1》 ok"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderMarkdown(kakao table inline code) = %q, want substring %q", got, want)
		}
	}
}

func TestRenderMarkdownLeavesUnclosedLooseBracketBlockRaw(t *testing.T) {
	t.Parallel()

	input := "앞문장\n[\n\\pi=\\frac{a}{b}\n닫힘없음"
	got := RenderKakao(input)

	if got != input {
		t.Fatalf("RenderKakao(unclosed block) = %q, want %q", got, input)
	}
}

func TestRenderMarkdownWrappedCodeBlockKeepsEmbeddedBackticks(t *testing.T) {
	t.Parallel()

	input := "````\n```js\nconst s = `a`\n```\n````"
	got := RenderMarkdown(input, MarkdownOptions{})

	for _, want := range []string{"┏━━━━━ js ━━━━━┓", "```\nconst s = `a`\n```"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderMarkdown(wrapped embedded backticks) = %q, want substring %q", got, want)
		}
	}
}

func TestRenderMarkdownKakaoCodeFenceExpandsForEmbeddedBackticks(t *testing.T) {
	t.Parallel()

	input := "```js\nconst s = `a`\n```"
	got := RenderMarkdown(input, MarkdownOptions{UseKakaoMarkdown: true})

	for _, want := range []string{"┏━━━━━ js ━━━━━┓", "```\nconst s = `a`\n```"} {
		if !strings.Contains(got, want) {
			t.Fatalf("RenderMarkdown(kakao code fence) = %q, want substring %q", got, want)
		}
	}
}

func TestRenderMarkdownPlainKeepsMalformedMixedDelimitersRaw(t *testing.T) {
	t.Parallel()

	input := "**bold__ and __ok__"
	got := RenderMarkdown(input, MarkdownOptions{})

	if !strings.Contains(got, "**bold__") {
		t.Fatalf("RenderMarkdown(plain malformed) = %q, want raw malformed delimiter preserved", got)
	}

	if !strings.Contains(got, "𝗼𝗸") && !strings.Contains(got, "❪𝗼𝗸❫") {
		t.Fatalf("RenderMarkdown(plain malformed) = %q, want valid bold segment still converted", got)
	}
}
