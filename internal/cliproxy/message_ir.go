package cliproxy

import (
	"strings"

	"github.com/park285/shared-go/pkg/llm/openaipreset"
)

type messageIR struct {
	rawRole         string
	content         string
	attachImages    bool
	cacheBreakpoint bool
}

func buildMessageIR(messages []Message, inputImages []ImageGenerationInputImage) []messageIR {
	return buildCacheAwareMessageIR(messages, false, inputImages)
}

func buildCacheAwareMessageIR(messages []Message, cacheable bool, inputImages []ImageGenerationInputImage) []messageIR {
	lastUserIndex := lastUserMessageIndex(messages)
	hasImages := len(inputImages) > 0

	out := make([]messageIR, 0, len(messages))

	for i, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		out = append(out, messageIR{
			rawRole:         strings.ToLower(strings.TrimSpace(message.Role)),
			content:         content,
			attachImages:    hasImages && i == lastUserIndex,
			cacheBreakpoint: cacheable && message.CacheBreakpoint,
		})
	}

	return out
}

func (m messageIR) streamingRole() string {
	return string(openaipreset.CompletionRole(m.rawRole))
}
