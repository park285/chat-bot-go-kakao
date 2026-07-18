package answer

import (
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
)

const trustedSearchStatusPrefix = "TRUSTED_WEB_SEARCH_STATUS\n"

const (
	citationSuffixHeader   = "\n\n[웹 검색 적용]\n출처:"
	maxCitationSuffixRunes = 1000
)

type webSearchResolution struct {
	Contexts    []cliproxy.Message
	ReplySuffix string
}

func resolveSelectiveWebSearch(
	ctx context.Context,
	pipeline WebSearchResearcher,
	logger *slog.Logger,
	messages []cliproxy.Message,
) webSearchResolution {
	if pipeline == nil {
		return webSearchResolution{Contexts: []cliproxy.Message{searchStatusMessage("disabled", "")}}
	}

	decision, err := pipeline.Decide(ctx, messages)
	if err != nil {
		if logger != nil {
			logger.Warn("web_search_decision_failed")
		}

		return webSearchResolution{Contexts: []cliproxy.Message{searchStatusMessage("decision_error", "")}}
	}

	if !decision.NeedsSearch {
		return webSearchResolution{Contexts: []cliproxy.Message{searchStatusMessage("not_used", string(decision.Reason))}}
	}

	evidence, researchErr := pipeline.ResearchEvidence(ctx, decision.Query)
	if researchErr != nil || strings.TrimSpace(evidence.Message.Content) == "" {
		if logger != nil {
			logger.Warn("web_search_research_failed")
		}

		return webSearchResolution{
			Contexts:    []cliproxy.Message{searchStatusMessage("error", string(decision.Reason))},
			ReplySuffix: "\n\n[웹 검색 실패: 최신 정보 확인 불가]",
		}
	}

	return webSearchResolution{
		Contexts: []cliproxy.Message{
			searchStatusMessage("used", string(decision.Reason)),
			{Role: cliproxy.MessageRoleUser, Content: evidence.Message.Content},
		},
		ReplySuffix: formatCitationSuffix(evidence.Citations),
	}
}

func searchStatusMessage(status, reason string) cliproxy.Message {
	content := fmt.Sprintf(`{"search_status":%q,"reason":%q,"instruction":"현재 요청 안에서 완결된 답변을 작성하고, 검색하지 않았다면 검색했다고 주장하거나 나중에 검색하겠다고 약속하지 마세요."}`, status, reason)
	return cliproxy.Message{Role: cliproxy.MessageRoleDeveloper, Content: trustedSearchStatusPrefix + content}
}

func formatCitationSuffix(citations []websearch.Citation) string {
	if len(citations) == 0 {
		return ""
	}

	var builder strings.Builder

	builder.WriteString(citationSuffixHeader)

	remaining := maxCitationSuffixRunes - utf8.RuneCountInString(citationSuffixHeader)
	rendered := 0

	for _, citation := range citations {
		title := strings.TrimSpace(citation.Title)
		url := strings.TrimSpace(citation.URL)

		if title == "" || url == "" {
			continue
		}

		entry := "\n- " + title + " — " + url

		entryRunes := utf8.RuneCountInString(entry)
		if entryRunes > remaining {
			continue
		}

		builder.WriteString(entry)

		remaining -= entryRunes
		rendered++
	}

	if rendered == 0 {
		return ""
	}

	return builder.String()
}

func decorateWebSearchReply(reply, suffix string) string {
	if strings.TrimSpace(suffix) == "" {
		return reply
	}

	return strings.TrimRight(reply, " \t\r\n") + suffix
}

// withWebResearchContext is retained for focused tests and inserts the same
// selective context used by the answer pipeline.
func withWebResearchContext(
	ctx context.Context,
	pipeline WebSearchResearcher,
	logger *slog.Logger,
	query string,
	messages []cliproxy.Message,
) []cliproxy.Message {
	decisionMessages := messages
	if len(decisionMessages) == 0 {
		decisionMessages = []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: query}}
	}

	resolution := resolveSelectiveWebSearch(ctx, pipeline, logger, decisionMessages)
	if len(resolution.Contexts) == 0 {
		return messages
	}

	return insertContextMessages(messages, resolution.Contexts...)
}

// developer/system 메시지가 history 뒤에 오면 shared-go AdaptInstructionMessages가
// "developer ... follows history"로 요청을 거부하므로, 역할별로 삽입 지점을 나눈다.
func insertContextMessages(messages []cliproxy.Message, extra ...cliproxy.Message) []cliproxy.Message {
	if len(extra) == 0 {
		return messages
	}

	instructions := make([]cliproxy.Message, 0, len(extra))
	data := make([]cliproxy.Message, 0, len(extra))

	for _, msg := range extra {
		if isInstructionRole(msg.Role) {
			instructions = append(instructions, msg)

			continue
		}

		data = append(data, msg)
	}

	messages = insertAfterInstructionBlock(messages, instructions...)
	messages = insertBeforeFinalUser(messages, data...)

	return messages
}

func insertAfterInstructionBlock(messages []cliproxy.Message, instructions ...cliproxy.Message) []cliproxy.Message {
	if len(instructions) == 0 {
		return messages
	}

	insertAt := len(messages)
	for i := range messages {
		if !isInstructionRole(messages[i].Role) {
			insertAt = i

			break
		}
	}

	out := make([]cliproxy.Message, 0, len(messages)+len(instructions))

	out = append(out, messages[:insertAt]...)
	out = append(out, instructions...)
	out = append(out, messages[insertAt:]...)

	return out
}

func isInstructionRole(role string) bool {
	switch strings.ToLower(strings.TrimSpace(role)) {
	case cliproxy.MessageRoleSystem, cliproxy.MessageRoleDeveloper:
		return true
	default:
		return false
	}
}

func insertBeforeFinalUser(messages []cliproxy.Message, contextMessages ...cliproxy.Message) []cliproxy.Message {
	if len(contextMessages) == 0 {
		return messages
	}

	insertAt := len(messages)
	for i, v := range slices.Backward(messages) {
		if v.Role == cliproxy.MessageRoleUser {
			insertAt = i
			break
		}
	}

	out := make([]cliproxy.Message, 0, len(messages)+len(contextMessages))

	out = append(out, messages[:insertAt]...)
	out = append(out, contextMessages...)
	out = append(out, messages[insertAt:]...)

	return out
}
