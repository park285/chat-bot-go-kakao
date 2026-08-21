package cliproxy

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"io"
	"net/http"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

const maxInputTokenResponseBytes = 4 << 10

type inputTokenCountResponse struct {
	Object      string `json:"object"`
	InputTokens int    `json:"input_tokens"`
}

func (c *Client) CountInputTokens(ctx context.Context, req *CompletionRequest) (int, error) {
	if c == nil {
		return 0, errors.New("cliproxy client is nil")
	}

	if c.usesChatCompletions() {
		if req == nil {
			return estimateChatCompletionInputTokens(nil), nil
		}

		adaptedMessages, err := adaptInstructionMessages(req.Messages, c.resolvedInstructionProfile(req))
		if err != nil {
			return 0, fmt.Errorf("adapt chat completion instruction messages: %w", err)
		}

		schemaMessages, err := promptSchemaMessages(c.provider, adaptedMessages, req)
		if err != nil {
			return 0, fmt.Errorf("build chat completion prompt schema messages: %w", err)
		}

		adaptedReq := *req

		adaptedReq.Messages = schemaMessages

		return estimateChatCompletionInputTokens(&adaptedReq), nil
	}

	payload, err := c.buildInputTokenRequestBody(req)
	if err != nil {
		return 0, fmt.Errorf("build input token request body: %w", err)
	}

	if c.streamHTTP == nil {
		return 0, errors.New("input token http client unavailable")
	}

	endpoint := strings.TrimRight(c.baseURL, "/") + "/responses/input_tokens"

	httpReq, err := http.NewRequestWithContext(ctx, http.MethodPost, endpoint, bytes.NewReader(payload))
	if err != nil {
		return 0, fmt.Errorf("build input token request: %w", err)
	}

	httpReq.Header.Set("Content-Type", "application/json")

	if c.apiKey != "" {
		httpReq.Header.Set("Authorization", "Bearer "+c.apiKey)
	}

	resp, err := doHTTP(c.streamHTTP, httpReq)
	if err != nil {
		return 0, fmt.Errorf("do input token request: %w", err)
	}

	defer func() {
		_ = resp.Body.Close()
	}()

	if resp.StatusCode < http.StatusOK || resp.StatusCode >= http.StatusMultipleChoices {
		return 0, contentFreeProviderStatusError("input token", resp.StatusCode)
	}

	count, err := decodeInputTokenCount(resp.Body)
	if err != nil {
		return 0, fmt.Errorf("decode input token response: %w", err)
	}

	return count, nil
}

func decodeInputTokenCount(body io.Reader) (int, error) {
	if body == nil {
		return 0, errors.New("input token response body is nil")
	}

	raw, err := io.ReadAll(io.LimitReader(body, maxInputTokenResponseBytes+1))
	if err != nil {
		return 0, fmt.Errorf("read input token response: %w", err)
	}

	if len(raw) > maxInputTokenResponseBytes {
		return 0, fmt.Errorf("input token response exceeds %d bytes: %w", maxInputTokenResponseBytes, ErrResponseOutputTooLarge)
	}

	var decoded inputTokenCountResponse

	if err := json.Unmarshal(raw, &decoded); err != nil {
		return 0, fmt.Errorf("unmarshal input token response: %w", err)
	}

	return decoded.InputTokens, nil
}

func estimateChatCompletionInputTokens(req *CompletionRequest) int {
	if req == nil {
		return 0
	}

	total := 64

	for _, message := range req.Messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		total += 8 + conservativeTextTokenEstimate(content)
	}

	if req.ResponseFormat != nil {
		total += 128
	}

	if strings.TrimSpace(req.ReasoningEffort) != "" {
		total += 16
	}

	return total
}

func conservativeTextTokenEstimate(text string) int {
	if text == "" {
		return 0
	}

	return len(text)
}
