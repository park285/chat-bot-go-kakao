package openaicompat

import (
	"strings"

	"github.com/openai/openai-go/v3/responses"
	"github.com/park285/shared-go/openai/openaipreset"
)

func responseMessageCompletion(response *responses.Response, model string) (openaipreset.CompletionResponse, bool) {
	eligible := *response

	eligible.Output = nil

	provided := false

	for index := range response.Output {
		item := &response.Output[index]

		if item.Type != "message" {
			continue
		}

		var text strings.Builder

		for index := range item.Content {
			content := &item.Content[index]

			if content.Type == "output_text" {
				provided = true

				text.WriteString(content.Text)
			}
		}

		candidate := strings.TrimSpace(text.String())
		if candidate == "" {
			continue
		}

		if item.Status != "" && item.Status != "completed" || openaipreset.LooksLikeToolCallEnvelope(candidate) {
			continue
		}

		eligible.Output = append(eligible.Output, *item)
	}

	return openaipreset.CompletionFromResponse(&eligible, model), provided
}
