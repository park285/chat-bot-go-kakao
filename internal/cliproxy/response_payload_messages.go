package cliproxy

import (
	"strings"
)

func convertRawInputTokenMessages(messages []Message, inputImages ...ImageGenerationInputImage) []map[string]any {
	ir := buildMessageIR(messages, inputImages)
	out := make([]map[string]any, 0, len(ir))
	attachedImages := false

	for _, entry := range ir {
		content := []map[string]any{{
			payloadFieldType: payloadTypeInputText,
			payloadFieldText: entry.content,
		}}
		if entry.attachImages {
			if withImages, ok := rawInputContentWithImages(entry.content, inputImages); ok {
				content = withImages
				attachedImages = true
			}
		}

		out = append(out, map[string]any{
			payloadFieldType:    payloadTypeMessage,
			payloadFieldRole:    entry.streamingRole(),
			payloadFieldContent: content,
		})
	}

	if len(inputImages) > 0 && !attachedImages {
		if item, ok := rawImageOnlyMessage(inputImages); ok {
			item[payloadFieldType] = payloadTypeMessage
			out = append(out, item)
		}
	}

	return out
}

func convertRawMessages(messages []Message, inputImages ...ImageGenerationInputImage) []map[string]any {
	return convertRawCacheAwareMessages(messages, false, inputImages)
}

func convertRawCacheAwareMessages(messages []Message, cacheable bool, inputImages []ImageGenerationInputImage) []map[string]any {
	ir := buildMessageIR(messages, inputImages)
	breakpoints := cacheBreakpointFlags(messages, cacheable)
	out := make([]map[string]any, 0, len(ir))
	attachedImages := false

	for i, entry := range ir {
		role := entry.streamingRole()

		if entry.attachImages {
			items, ok := rawInputContentWithImages(entry.content, inputImages)
			if ok {
				if breakpointAt(breakpoints, i) {
					markPromptCacheBreakpoint(items)
				}

				out = append(out, map[string]any{payloadFieldRole: role, payloadFieldContent: items})
				attachedImages = true

				continue
			}
		}

		if breakpointAt(breakpoints, i) {
			out = append(out, map[string]any{
				payloadFieldRole:    role,
				payloadFieldContent: []map[string]any{promptCacheBreakpointBlock(entry.content)},
			})

			continue
		}

		out = append(out, map[string]any{payloadFieldRole: role, payloadFieldContent: entry.content})
	}

	if len(inputImages) > 0 && !attachedImages {
		if item, ok := rawImageOnlyMessage(inputImages); ok {
			out = append(out, item)
		}
	}

	return out
}

// buildMessageIR가 빈 content를 걸러내므로 flags는 IR 순서에 맞춰 같은 규칙으로 접어야 한다.
func cacheBreakpointFlags(messages []Message, cacheable bool) []bool {
	if !cacheable {
		return nil
	}

	flags := make([]bool, 0, len(messages))

	for _, message := range messages {
		if strings.TrimSpace(message.Content) == "" {
			continue
		}

		flags = append(flags, message.CacheBreakpoint)
	}

	return flags
}

func breakpointAt(flags []bool, index int) bool {
	return index < len(flags) && flags[index]
}

func rawInputContentWithImages(content string, inputImages []ImageGenerationInputImage) ([]map[string]any, bool) {
	items := []map[string]any{{
		payloadFieldType: payloadTypeInputText,
		payloadFieldText: content,
	}}
	attachedImages := false

	for _, inputImage := range inputImages {
		item, ok := imageGenerationInputImageContent(&inputImage)
		if ok {
			items = append(items, item)
			attachedImages = true
		}
	}

	return items, attachedImages
}

func rawImageOnlyMessage(inputImages []ImageGenerationInputImage) (map[string]any, bool) {
	items := make([]map[string]any, 0, len(inputImages))

	for _, inputImage := range inputImages {
		item, ok := imageGenerationInputImageContent(&inputImage)
		if ok {
			items = append(items, item)
		}
	}

	if len(items) == 0 {
		return nil, false
	}

	return map[string]any{payloadFieldRole: messageRoleUser, payloadFieldContent: items}, true
}
