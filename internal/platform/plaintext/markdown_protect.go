package plaintext

import (
	"fmt"
	"strings"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext/latex"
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

func protectMarkdownCodeBlocks(input string, store *markdownPlaceholderStore) string {
	return reMarkdownCodeBlock.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownCodeBlock.FindStringSubmatch(match)
		lang := strings.TrimSpace(parts[2])

		if lang == "" {
			lang = "Code"
		}

		return store.Put(kakaoCodeBox(parts[1], lang, renderKakaoCodeLines(strings.TrimRight(parts[3], "\n"))))
	})
}

func protectMarkdownWrappedCodeBlocks(input string, store *markdownPlaceholderStore) string {
	return reMarkdownWrappedCode.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownWrappedCode.FindStringSubmatch(match)
		body := strings.Trim(parts[2], "\n")
		lang := "Code"
		displayCode := body

		if inner := reMarkdownCodeBlock.FindStringSubmatch(body); len(inner) > 0 {
			if name := strings.TrimSpace(inner[2]); name != "" {
				lang = name
			}

			displayCode = "```\n" + strings.TrimRight(inner[3], "\n") + "\n```"
		}

		return store.Put(kakaoCodeBox(parts[1], lang, renderKakaoCodeLines(displayCode)))
	})
}

func protectMarkdownInlineCode(input string, store *markdownPlaceholderStore) string {
	return reMarkdownInlineCode.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownInlineCode.FindStringSubmatch(match)

		return store.Put("`" + parts[1] + "`")
	})
}

func kakaoCodeBox(indent, lang, body string) string {
	return fmt.Sprintf(
		"\n%s┏%s %s %s┓\n%s\n%s┗%s┛\n",
		indent,
		strings.Repeat("━", 5),
		lang,
		strings.Repeat("━", 5),
		body,
		indent,
		strings.Repeat("━", 10+((len([]rune(lang))+1)/2)),
	)
}

func renderStandaloneLatexBlocks(input string) string {
	return reStandaloneLatexBlock.ReplaceAllStringFunc(input, latex.RenderLaTeX)
}

func renderMarkdownDisplayMath(input string) string {
	return reMarkdownDisplayMath.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownDisplayMath.FindStringSubmatch(match)
		content := bottypes.FirstNonEmptyString(parts[1], parts[2])

		return "\n" + latex.RenderLaTeX(content) + "\n"
	})
}

func renderMarkdownInlineMath(input string) string {
	return reMarkdownInlineMath.ReplaceAllStringFunc(input, func(match string) string {
		parts := reMarkdownInlineMath.FindStringSubmatch(match)
		return latex.RenderLaTeX(bottypes.FirstNonEmptyString(parts[1], parts[2]))
	})
}
