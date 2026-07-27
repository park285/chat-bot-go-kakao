package bot

import (
	"bytes"
	"strings"
	"unicode/utf8"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	// 답장 컨텍스트 한 건이 일반 webhook text 한 건보다 커지지 않게 하는 애플리케이션 입력 예산이다.
	maxQuotedReplyRunes        = 16_000
	quotedReplyHeader          = "[답장한 원문]"
	truncatedQuotedReplyHeader = "[답장한 원문 — 길이 제한으로 일부 생략됨]"
	currentQuestionHeader      = "[현재 질문]"
)

type replyPromptAttachment struct {
	SourceType       json.RawMessage `json:"src_type"`
	SourceTypeAlt    json.RawMessage `json:"srcType"`
	SourceMessage    string          `json:"src_message"`
	SourceMessageAlt string          `json:"srcMessage"`
}

func applyQuotedReply(parsed *parse.ParsedCommand, msg *types.IncomingMessage) {
	if parsed == nil || msg == nil || parsed.Kind != parse.CommandAsk {
		return
	}

	referencedText, truncated := referencedReplyText(msg.Type, msg.Attachment)
	if referencedText == "" {
		return
	}

	header := quotedReplyHeader

	if truncated {
		header = truncatedQuotedReplyHeader
	}

	parsed.Prompt = header + "\n" + referencedText + "\n\n" + currentQuestionHeader + "\n" + parsed.Prompt
}

func referencedReplyText(messageType, attachment string) (string, bool) {
	if strings.TrimSpace(messageType) != image.ReplyMessageType {
		return "", false
	}

	var payload replyPromptAttachment

	if err := json.Unmarshal([]byte(strings.TrimSpace(attachment)), &payload); err != nil {
		return "", false
	}

	sourceType := payload.SourceType
	if len(sourceType) == 0 {
		sourceType = payload.SourceTypeAlt
	}

	if !isTextSourceType(sourceType) {
		return "", false
	}

	sourceMessage := strings.TrimSpace(payload.SourceMessage)
	if sourceMessage == "" {
		sourceMessage = strings.TrimSpace(payload.SourceMessageAlt)
	}

	if utf8.RuneCountInString(sourceMessage) <= maxQuotedReplyRunes {
		return sourceMessage, false
	}

	return string([]rune(sourceMessage)[:maxQuotedReplyRunes]), true
}

func isTextSourceType(raw json.RawMessage) bool {
	raw = bytes.TrimSpace(raw)

	return bytes.Equal(raw, []byte("1")) || bytes.Equal(raw, []byte(`"1"`))
}
