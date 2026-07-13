package cliproxy

import (
	"encoding/base64"
	"fmt"
	"strings"

	"github.com/openai/openai-go/v3/responses"
)

func extractGeneratedImageFromOutputItem(item *responses.ResponseOutputItemUnion, outputFormat string) ([]byte, string, error) {
	imageCall := item.AsImageGenerationCall()

	imageData, mimeType, err := decodeGeneratedImageCall(imageCall, outputFormat)
	if err != nil {
		return nil, "", fmt.Errorf("decode output item generated image: %w", err)
	}

	return imageData, mimeType, nil
}

func decodeGeneratedImageCall(imageCall responses.ResponseOutputItemImageGenerationCall, outputFormat string) ([]byte, string, error) {
	if imageCall.Status != "completed" || strings.TrimSpace(imageCall.Result) == "" {
		return nil, "", ErrMalformedProviderEnvelope
	}

	imageData, err := base64.StdEncoding.DecodeString(imageCall.Result)
	if err != nil {
		return nil, "", fmt.Errorf("decode generated image: %w", ErrMalformedProviderEnvelope)
	}

	return imageData, imageGenerationMIMEType(outputFormat), nil
}

func extractGeneratedImage(response *responses.Response, outputFormat string) ([]byte, string, error) {
	if response == nil {
		return nil, "", ErrMalformedProviderEnvelope
	}

	var (
		imageData []byte
		mimeType  string
	)

	foundImageCall := false

	for i := range response.Output {
		item := response.Output[i]
		if item.Type != "image_generation_call" {
			continue
		}

		foundImageCall = true

		decodedImage, decodedMIMEType, err := decodeGeneratedImageCall(item.AsImageGenerationCall(), outputFormat)
		if err != nil {
			return nil, "", fmt.Errorf("decode generated image output item: %w", err)
		}

		if len(imageData) == 0 {
			imageData = decodedImage
			mimeType = decodedMIMEType
		}
	}

	if foundImageCall {
		return imageData, mimeType, nil
	}

	return nil, "", ErrNoGeneratedImage
}
