package answer

import (
	"strings"
	"unicode"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const CompactCasualReply = "대기 중입니다. 궁금한 게 있으면 말씀해 주세요."

var casualPromptTokens = map[string]struct{}{
	"뭐해":     {},
	"뭐함":     {},
	"뭐하니":    {},
	"뭐하세요":   {},
	"뭐하고있어":  {},
	"뭐하고있어요": {},
	"안녕":     {},
	"하이":     {},
	"ㅎㅇ":     {},
	"반가워":    {},
	"고마워":    {},
	"감사해":    {},
	"잘자":     {},
	"잘가":     {},
	"굿모닝":    {},
	"굿밤":     {},
}

var casualChromeLines = map[string]struct{}{
	"[웹 검색 적용]":           {},
	"[검색 결과 없음]":          {},
	"[검색 오류]":             {},
	"[web search used]":   {},
	"[no search results]": {},
	"[search error]":      {},
}

var casualSectionTitles = map[string]struct{}{
	"알아두면 좋은 연관 개념":    {},
	"검증된 출처":           {},
	"related concepts": {},
	"verified sources": {},
}

func ShouldUseCompactCasualAnswer(promptText string, commandKind parse.CommandKind) bool {
	return commandKind == parse.CommandAsk && isCasualSmallTalkPrompt(promptText)
}

func isCasualSmallTalkPrompt(promptText string) bool {
	normalized := normalizeCasualPromptToken(promptText)
	if normalized == "" {
		return false
	}

	_, ok := casualPromptTokens[normalized]

	return ok
}

func normalizeCasualPromptToken(raw string) string {
	trimmed := strings.TrimSpace(strings.ToLower(raw))
	if trimmed == "" {
		return ""
	}

	var b strings.Builder

	for _, ch := range trimmed {
		switch {
		case unicode.IsLetter(ch), unicode.IsNumber(ch):
			b.WriteRune(ch)
		case ch == 'ㅋ' || ch == 'ㅎ' || ch == 'ㅠ' || ch == 'ㅜ':
			b.WriteRune(ch)
		}
	}

	return b.String()
}

func CompactCasualAnswerText(raw string) string {
	lines := strings.Split(strings.TrimSpace(raw), "\n")
	filtered := make([]string, 0, len(lines))

	for _, line := range lines {
		trimmed := strings.TrimSpace(line)
		if trimmed == "" {
			continue
		}

		if strings.HasPrefix(trimmed, "[KST ") {
			continue
		}

		if _, ok := casualChromeLines[strings.ToLower(trimmed)]; ok {
			continue
		}

		if _, ok := casualSectionTitles[strings.ToLower(trimmed)]; ok {
			break
		}

		filtered = append(filtered, trimmed)
	}

	if len(filtered) == 0 {
		return CompactCasualReply
	}

	return normalizeCasualAnswerBody(strings.Join(filtered, "\n"))
}

func normalizeCasualAnswerBody(body string) string {
	cleaned := collapseLineWhitespace(stripServiceHonorifics(strings.TrimSpace(body)))
	if cleaned == "" {
		return CompactCasualReply
	}

	if strings.Contains(cleaned, "도와드릴 준비가 되어 있습니다") ||
		strings.Contains(cleaned, "무엇을 도와드릴까요") ||
		strings.Contains(cleaned, "궁금하신 내용이나 처리하고 싶은 일이 있으시면 말씀해 주세요") ||
		strings.Contains(cleaned, "궁금하신 내용이 있으시면 말씀해 주세요") {
		return CompactCasualReply
	}

	return cleaned
}

var serviceHonorificStripper = strings.NewReplacer(
	"고객님께서", "",
	"고객님께", "",
	"고객님을", "",
	"고객님은", "",
	"고객님,", "",
	"고객님", "",
	"사용자님", "",
)

func stripServiceHonorifics(body string) string {
	return serviceHonorificStripper.Replace(body)
}

func collapseLineWhitespace(body string) string {
	lines := strings.Split(body, "\n")

	for i, line := range lines {
		lines[i] = strings.Join(strings.Fields(line), " ")
	}

	return strings.TrimSpace(strings.Join(lines, "\n"))
}
