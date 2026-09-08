package plaintext

import (
	"fmt"
	"regexp"
	"strings"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

var (
	reMarkdownCodeBlock  = regexp.MustCompile("(?s)\\A([ \t]*)```([^\n`]*)\n(.*?)\n```[ \t]*\\z")
	reMarkdownInlineCode = regexp.MustCompile("`([^`\n]+)`")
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

func formatKakaoFence(fence kakaoformat.CodeRange, input string) string {
	body := strings.TrimSuffix(strings.TrimSuffix(input[fence.BodyStart:fence.BodyEnd], "\n"), "\r")
	lang := fence.Language

	if lang == "" {
		lang = "Code"
	}

	if fence.Width >= 4 {
		// 본문 전체가 fence 하나일 때만 겹친 포장을 벗겨 앞뒤 코드가 누락되지 않게 한다.
		if inner := reMarkdownCodeBlock.FindStringSubmatch(body); len(inner) > 0 {
			if name := strings.TrimSpace(inner[2]); name != "" {
				lang = name
			}

			body = "```\n" + strings.TrimRight(inner[3], "\n") + "\n```"
		}
	}

	return kakaoCodeBox(fence.Indent, lang, renderKakaoCodeLines(body))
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
