package openaicompat

import (
	"encoding/base64"
	"errors"
	"fmt"
	"strings"

	"github.com/openai/openai-go/v3/responses"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func extractGeneratedImageFromOutputItem(imageCall responses.ResponseOutputItemImageGenerationCall, outputFormat string) ([]byte, string, error) {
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

// decodeCompletedGeneratedImageCall은 completed 응답의 image call을 분류하고 result를 푼다.
// 호출자가 이미 풀어 보유한 원문(receivedResult)과 같은 result는 새 이미지가 아니므로 풀지 않고 ErrNoGeneratedImage로 넘긴다.
func decodeCompletedGeneratedImageCall(
	imageCall responses.ResponseOutputItemImageGenerationCall,
	outputFormat, receivedResult string,
) ([]byte, string, error) {
	if strings.EqualFold(strings.TrimSpace(imageCall.Status), "failed") {
		if strings.TrimSpace(imageCall.Result) != "" {
			return nil, "", fmt.Errorf("failed completed response image has result: %w", ai.ErrMalformedProviderEnvelope)
		}

		return nil, "", ai.ErrNoGeneratedImage
	}

	if strings.TrimSpace(imageCall.Result) == "" {
		return nil, "", fmt.Errorf("missing generated image result: %w", ai.ErrMalformedProviderEnvelope)
	}

	if imageCall.Result == receivedResult {
		return nil, "", ai.ErrNoGeneratedImage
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

func extractGeneratedImage(response *responses.Response, outputFormat, receivedResult string) ([]byte, string, error) {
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

		decodedImage, decodedMIMEType, err := decodeCompletedGeneratedImageCall(item.AsImageGenerationCall(), outputFormat, receivedResult)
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
