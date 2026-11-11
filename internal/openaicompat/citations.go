package openaicompat

import (
	"net/url"
	"regexp"
	"strings"

	"github.com/openai/openai-go/v3/responses"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

var completionHTTPSURLPattern = regexp.MustCompile(`https://[^\s<>"\]\)]+`)

const (
	responseAnnotationURLCitation = "url_citation"
	responseOutputContentTypeText = "output_text"
)

// extractResponseCitations는 최종 답변 message의 url_citation만 골라 OpenAI 추적 매개변수를 지운 뒤
// 다른 공급자와 같은 websearch 출처 규칙(URL 안전성·중복 제거·제목·개수)으로 정규화한다.
func extractResponseCitations(items []responses.ResponseOutputItemUnion, selectedText string) ai.CitationMetadata {
	item := selectedResponseMessage(items, selectedText)
	if item == nil {
		return nil
	}

	var sources []ai.Citation

	for j := range item.Content {
		content := &item.Content[j]
		if content.Type != responseOutputContentTypeText {
			continue
		}

		for k := range content.Annotations {
			annotation := &content.Annotations[k]
			if annotation.Type == responseAnnotationURLCitation {
				sources = append(sources, ai.Citation{Title: annotation.Title, URL: stripOpenAITrackingParam(annotation.URL)})
			}
		}
	}

	normalized := (websearch.Result{Sources: sources}).Normalized()

	return ai.CitationMetadata(normalized.Sources)
}

func selectedResponseMessage(items []responses.ResponseOutputItemUnion, selectedText string) *responses.ResponseOutputItemUnion {
	selectedText = strings.TrimSpace(selectedText)
	if selectedText == "" {
		return nil
	}

	var fallback *responses.ResponseOutputItemUnion

	for i := range items {
		item := &items[i]
		if item.Type != payloadTypeMessage || item.Status != responseStatusCompleted || responseMessageText(item.Content) != selectedText {
			continue
		}

		if item.Phase == responses.ResponseOutputMessagePhaseFinalAnswer {
			return item
		}

		fallback = item
	}

	return fallback
}

func responseMessageText(content []responses.ResponseOutputMessageContentUnion) string {
	var builder strings.Builder

	for i := range content {
		if content[i].Type == responseOutputContentTypeText {
			builder.WriteString(content[i].Text)
		}
	}

	return strings.TrimSpace(builder.String())
}

func stripOpenAITrackingParams(text string) string {
	return completionHTTPSURLPattern.ReplaceAllStringFunc(text, stripOpenAITrackingParam)
}

func stripOpenAITrackingParam(raw string) string {
	parsed, err := url.Parse(raw)
	if err != nil || parsed.Scheme != "https" || parsed.Host == "" || parsed.RawQuery == "" {
		return raw
	}

	queryStart := strings.IndexByte(raw, '?')
	if queryStart < 0 {
		return raw
	}

	queryEnd := len(raw)
	if fragmentOffset := strings.IndexByte(raw[queryStart+1:], '#'); fragmentOffset >= 0 {
		queryEnd = queryStart + 1 + fragmentOffset
	}

	pairs := strings.Split(raw[queryStart+1:queryEnd], "&")
	kept := make([]string, 0, len(pairs))
	removed := false

	for _, pair := range pairs {
		rawKey, rawValue, hasValue := strings.Cut(pair, "=")
		key, keyErr := url.QueryUnescape(rawKey)
		value, valueErr := url.QueryUnescape(rawValue)

		if hasValue && keyErr == nil && valueErr == nil && key == "utm_source" &&
			strings.EqualFold(strings.TrimSpace(value), "openai") {
			removed = true

			continue
		}

		kept = append(kept, pair)
	}

	if !removed {
		return raw
	}

	if len(kept) == 0 {
		return raw[:queryStart] + raw[queryEnd:]
	}

	return raw[:queryStart+1] + strings.Join(kept, "&") + raw[queryEnd:]
}
