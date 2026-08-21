package cliproxy

import (
	"strings"

	"github.com/openai/openai-go/v3"
)

func (p provider) supportsChatCompletionImages() bool {
	return p == providerDeepSeekChatCompletions
}

func convertChatMessages(messages []Message, inputImages []ImageGenerationInputImage) []openai.ChatCompletionMessageParamUnion {
	ir := buildMessageIR(messages, inputImages)
	result := make([]openai.ChatCompletionMessageParamUnion, 0, len(ir)+1)
	attachedImages := false

	for _, entry := range ir {
		if entry.attachImages {
			if message, ok := chatCompletionUserMessageWithImages(entry.content, inputImages); ok {
				result = append(result, message)
				attachedImages = true

				continue
			}
		}

		result = append(result, chatCompletionMessage(entry.rawRole, entry.content))
	}

	if len(inputImages) > 0 && !attachedImages {
		if message, ok := chatCompletionUserMessageWithImages("", inputImages); ok {
			result = append(result, message)
		}
	}

	return result
}

func chatCompletionUserMessageWithImages(content string, inputImages []ImageGenerationInputImage) (openai.ChatCompletionMessageParamUnion, bool) {
	attached := false
	parts := make([]openai.ChatCompletionContentPartUnionParam, 0, len(inputImages)+1)

	if content != "" {
		parts = append(parts, openai.TextContentPart(content))
	}

	for i := range inputImages {
		imageURL, ok := inputImageURL(&inputImages[i])
		if !ok {
			continue
		}

		parts = append(parts, openai.ImageContentPart(openai.ChatCompletionContentPartImageImageURLParam{
			URL:    imageURL,
			Detail: strings.TrimSpace(inputImages[i].Detail),
		}))
		attached = true
	}

	if !attached {
		return openai.ChatCompletionMessageParamUnion{}, false
	}

	return openai.ChatCompletionMessageParamUnion{
		OfUser: &openai.ChatCompletionUserMessageParam{
			Content: openai.ChatCompletionUserMessageParamContentUnion{OfArrayOfContentParts: parts},
		},
	}, true
}
