package cliproxy

import (
	"encoding/base64"
	"fmt"
	"strings"

	"github.com/openai/openai-go/v3/responses"
)

//nolint:gocritic // 바이트와 MIME 타입을 분리 반환하면 호출부가 더 명확하다.
func extractGeneratedImageFromOutputItem(item *responses.ResponseOutputItemUnion, outputFormat string) ([]byte, string, error) {
	imageCall := item.AsImageGenerationCall()
	if strings.TrimSpace(imageCall.Result) == "" {
		return nil, "", ErrNoGeneratedImage
	}

	imageData, err := base64.StdEncoding.DecodeString(imageCall.Result)
	if err != nil {
		return nil, "", fmt.Errorf("decode generated image: %w", err)
	}

	return imageData, imageGenerationMIMEType(outputFormat), nil
}

//nolint:gocritic // 바이트와 MIME 타입을 분리 반환하면 호출부가 더 명확하다.
func extractGeneratedImage(response *responses.Response, outputFormat string) ([]byte, string, error) {
	if response == nil {
		return nil, "", ErrNoGeneratedImage
	}

	for i := range response.Output {
		item := response.Output[i]
		if item.Type != "image_generation_call" {
			continue
		}

		imageCall := item.AsImageGenerationCall()
		if strings.TrimSpace(imageCall.Result) == "" {
			continue
		}

		imageData, err := base64.StdEncoding.DecodeString(imageCall.Result)
		if err != nil {
			return nil, "", fmt.Errorf("decode generated image: %w", err)
		}

		return imageData, imageGenerationMIMEType(outputFormat), nil
	}

	return nil, "", ErrNoGeneratedImage
}
