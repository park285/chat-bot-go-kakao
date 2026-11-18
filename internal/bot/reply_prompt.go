package bot

import (
	"fmt"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	maxQuotedReplyRunes        = 16_000
	quotedReplyHeader          = "[답장한 원문]"
	truncatedQuotedReplyHeader = "[답장한 원문 — 길이 제한으로 일부 생략됨]"
	currentQuestionHeader      = "[현재 질문]"
)

func applyReferencedReplyContext(parsed *parse.ParsedCommand, context referencedReplyContext) bool {
	if parsed == nil || !context.Applicable {
		return false
	}

	if !parsed.Kind.IsQuestion() || (context.ThreadReference && !context.MatchesThread) {
		return false
	}

	referencedText, textTruncated := boundedReferencedReplyText(context.SourceText)
	imageCount := referencedImageCount(context)

	if context.ThreadReference {
		imageCount = 0
	}

	if referencedText == "" && imageCount == 0 {
		return false
	}

	sections := make([]string, 0, 3)

	if referencedText != "" {
		header := quotedReplyHeader

		if textTruncated {
			header = truncatedQuotedReplyHeader
		}

		sections = append(sections, header+"\n"+referencedText)
	}

	if imageCount > 0 {
		sections = append(sections, fmt.Sprintf("[답장 이미지: %d개]", imageCount))
	}

	sections = append(sections, currentQuestionHeader+"\n"+parsed.Prompt)
	parsed.Prompt = strings.Join(sections, "\n\n")

	return true
}

func referencedImageCount(context referencedReplyContext) int {
	if len(context.ImageSources) > 0 {
		return len(context.ImageSources)
	}

	return len(context.ImageURLs)
}

func boundedReferencedReplyText(sourceMessage string) (string, bool) {
	sourceMessage = strings.TrimSpace(sourceMessage)
	if utf8.RuneCountInString(sourceMessage) <= maxQuotedReplyRunes {
		return sourceMessage, false
	}

	return string([]rune(sourceMessage)[:maxQuotedReplyRunes]), true
}
