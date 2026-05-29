//nolint:gocritic,nlreturn,wsl_v5 // 원본 markdown helper 규칙을 파일 분리 후에도 보존한다.
package plaintext

import (
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/plaintext/latex"
)

type markdownPlaceholderStore struct {
	values []string
	kind   string
}

func newMarkdownPlaceholderStore(kind string) *markdownPlaceholderStore {
	return &markdownPlaceholderStore{kind: kind}
}

func (s *markdownPlaceholderStore) Put(value string) string {
	token := fmt.Sprintf("\x00%s%d\x00", s.kind, len(s.values))
	s.values = append(s.values, value)
	return token
}

func (s *markdownPlaceholderStore) Restore(text string) string {
	if len(s.values) == 0 {
		return text
	}

	// 토큰은 인덱스마다 고유(\x00kind idx\x00)하므로 단일 패스 Replacer로
	// 한 번에 복원한다. N회 ReplaceAll(O(N*len))을 O(len)으로 줄인다.
	pairs := make([]string, 0, len(s.values)*2)
	for index, value := range s.values {
		pairs = append(pairs, fmt.Sprintf("\x00%s%d\x00", s.kind, index), value)
	}

	return strings.NewReplacer(pairs...).Replace(text)
}

// RenderMarkdown은 upstream helper 규칙에 맞춰 Markdown을 텍스트로 바꾼다.

func protectMarkdownCodeBlocks(input string, store *markdownPlaceholderStore, opts MarkdownOptions) string {
	return reMarkdownCodeBlock.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownCodeBlock.FindStringSubmatch(match)
		indent := parts[1]
		lang := strings.TrimSpace(parts[2])
		code := strings.TrimRight(parts[3], "\n")
		if lang == "" {
			lang = "Code"
		}

		displayCode := code
		if opts.UseKakaoMarkdown {
			displayCode = renderKakaoCodeLines(code)
		}

		block := fmt.Sprintf(
			"\n%s┏%s %s %s┓\n%s\n%s┗%s┛\n",
			indent,
			strings.Repeat("━", 5),
			lang,
			strings.Repeat("━", 5),
			displayCode,
			indent,
			strings.Repeat("━", 10+((len([]rune(lang))+1)/2)),
		)

		return store.Put(block)
	})
}

func protectMarkdownWrappedCodeBlocks(input string, store *markdownPlaceholderStore, opts MarkdownOptions) string {
	return reMarkdownWrappedCode.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownWrappedCode.FindStringSubmatch(match)
		indent := parts[1]
		body := strings.Trim(parts[2], "\n")
		lang := "Code"
		displayCode := body

		if inner := reMarkdownCodeBlock.FindStringSubmatch(body); len(inner) > 0 {
			langCandidate := strings.TrimSpace(inner[2])
			if langCandidate != "" {
				lang = langCandidate
			}

			displayCode = "```\n" + strings.TrimRight(inner[3], "\n") + "\n```"
		}

		if opts.UseKakaoMarkdown {
			displayCode = renderKakaoCodeLines(displayCode)
		}

		block := fmt.Sprintf(
			"\n%s┏%s %s %s┓\n%s\n%s┗%s┛\n",
			indent,
			strings.Repeat("━", 5),
			lang,
			strings.Repeat("━", 5),
			displayCode,
			indent,
			strings.Repeat("━", 10+((len([]rune(lang))+1)/2)),
		)

		return store.Put(block)
	})
}

func protectMarkdownInlineCode(input string, store *markdownPlaceholderStore, opts MarkdownOptions) string {
	return reMarkdownInlineCode.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownInlineCode.FindStringSubmatch(match)
		if opts.UseKakaoMarkdown {
			return store.Put("`" + parts[1] + "`")
		}
		return store.Put("⦗ " + parts[1] + " ⦘")
	})
}

func renderStandaloneLatexBlocks(input string) string {
	return reStandaloneLatexBlock.ReplaceAllStringFunc(input, func(match string) string {
		return latex.RenderLaTeX(match)
	})
}

func renderMarkdownDisplayMath(input string) string {
	return reMarkdownDisplayMath.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownDisplayMath.FindStringSubmatch(match)
		content := firstNonEmptyString(parts[1], parts[2])
		return "\n" + latex.RenderLaTeX(content) + "\n"
	})
}

func renderMarkdownInlineMath(input string) string {
	return reMarkdownInlineMath.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownInlineMath.FindStringSubmatch(match)
		return latex.RenderLaTeX(firstNonEmptyString(parts[1], parts[2]))
	})
}

func firstNonEmptyString(values ...string) string {
	for _, value := range values {
		if strings.TrimSpace(value) != "" {
			return value
		}
	}
	return ""
}
