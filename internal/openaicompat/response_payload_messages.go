package openaicompat

import "github.com/kapu/chat-bot-go-kakao/internal/ai"

func convertRawInputTokenMessages(messages []ai.Message, inputImages ...ai.ImageGenerationInputImage) []map[string]any {
	ir := buildMessageIR(messages, inputImages)
	out := make([]map[string]any, 0, len(ir))
	attachedImages := false

	for _, entry := range ir {
		role := entry.streamingRole()
		if role == messageRoleAssistant {
			out = append(out, map[string]any{
				payloadFieldType:    payloadTypeMessage,
				payloadFieldRole:    role,
				payloadFieldContent: entry.content,
			})

			continue
		}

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
			payloadFieldRole:    role,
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

func convertRawMessages(messages []ai.Message, inputImages ...ai.ImageGenerationInputImage) []map[string]any {
	return convertRawCacheAwareMessages(messages, false, inputImages)
}

func convertRawCacheAwareMessages(messages []ai.Message, cacheable bool, inputImages []ai.ImageGenerationInputImage) []map[string]any {
	ir := buildCacheAwareMessageIR(messages, cacheable, inputImages)
	out := make([]map[string]any, 0, len(ir))
	attachedImages := false

	for _, entry := range ir {
		role := entry.streamingRole()

		if entry.attachImages {
			items, ok := rawInputContentWithImages(entry.content, inputImages)
			if ok {
				if entry.cacheBreakpoint {
					markPromptCacheBreakpoint(items)
				}

				out = append(out, map[string]any{payloadFieldRole: role, payloadFieldContent: items})
				attachedImages = true

				continue
			}
		}

		if entry.cacheBreakpoint {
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

func rawInputContentWithImages(content string, inputImages []ai.ImageGenerationInputImage) ([]map[string]any, bool) {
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

func rawImageOnlyMessage(inputImages []ai.ImageGenerationInputImage) (map[string]any, bool) {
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
