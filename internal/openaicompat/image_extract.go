package openaicompat

import (
	"encoding/base64"
	"errors"
	"fmt"
	"strings"

	"github.com/openai/openai-go/v3/responses"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func extractGeneratedImageFromOutputItem(item *responses.ResponseOutputItemUnion, outputFormat string) ([]byte, string, error) {
	imageCall := item.AsImageGenerationCall()

	imageData, mimeType, err := decodeTerminalGeneratedImageCall(imageCall, outputFormat)
	if err != nil {
		return nil, "", fmt.Errorf("decode output item generated image: %w", err)
	}

	return imageData, mimeType, nil
}

func decodeTerminalGeneratedImageCall(imageCall responses.ResponseOutputItemImageGenerationCall, outputFormat string) ([]byte, string, error) {
	if !hasFinalGeneratedImageResult(imageCall) {
		return nil, "", ai.ErrMalformedProviderEnvelope
	}

	imageData, mimeType, err := decodeGeneratedImageResult(imageCall.Result, outputFormat)
	if err != nil {
		return nil, "", fmt.Errorf("decode terminal generated image result: %w", err)
	}

	return imageData, mimeType, nil
}

func decodeCompletedGeneratedImageCall(imageCall responses.ResponseOutputItemImageGenerationCall, outputFormat string) ([]byte, string, error) {
	if strings.EqualFold(strings.TrimSpace(imageCall.Status), "failed") {
		if strings.TrimSpace(imageCall.Result) != "" {
			return nil, "", fmt.Errorf("failed completed response image has result: %w", ai.ErrMalformedProviderEnvelope)
		}

		return nil, "", ai.ErrNoGeneratedImage
	}

	if strings.TrimSpace(imageCall.Result) == "" {
		return nil, "", fmt.Errorf("missing generated image result: %w", ai.ErrMalformedProviderEnvelope)
	}

	imageData, mimeType, err := decodeGeneratedImageResult(imageCall.Result, outputFormat)
	if err != nil {
		return nil, "", fmt.Errorf("decode completed generated image result: %w", err)
	}

	return imageData, mimeType, nil
}

func decodeGeneratedImageResult(result, outputFormat string) ([]byte, string, error) {
	imageData, err := base64.StdEncoding.DecodeString(result)
	if err != nil {
		return nil, "", fmt.Errorf("decode generated image: %w", ai.ErrMalformedProviderEnvelope)
	}

	return imageData, imageGenerationMIMEType(outputFormat), nil
}

func hasFinalGeneratedImageResult(imageCall responses.ResponseOutputItemImageGenerationCall) bool {
	status := strings.TrimSpace(imageCall.Status)
	// Codex Responses SSE는 terminal event의 image_generation_call에서 status를 생략한다.
	return (status == "" || status == responseStatusCompleted) && strings.TrimSpace(imageCall.Result) != ""
}

func extractGeneratedImage(response *responses.Response, outputFormat string) ([]byte, string, error) {
	if response == nil {
		return nil, "", ai.ErrMalformedProviderEnvelope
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

		decodedImage, decodedMIMEType, err := decodeCompletedGeneratedImageCall(item.AsImageGenerationCall(), outputFormat)
		if err != nil {
			if errors.Is(err, ai.ErrNoGeneratedImage) {
				continue
			}

			return nil, "", fmt.Errorf("decode generated image output item: %w", err)
		}

		if len(imageData) == 0 {
			imageData = decodedImage
			mimeType = decodedMIMEType
		}
	}

	if foundImageCall {
		if len(imageData) == 0 {
			return nil, "", ai.ErrNoGeneratedImage
		}

		return imageData, mimeType, nil
	}

	return nil, "", ai.ErrNoGeneratedImage
}
