package cliproxy

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"net/http"
	"strings"
)

type ImagesAPIClient struct {
	client *Client
}

func NewImagesAPIClient(client *Client) *ImagesAPIClient {
	return &ImagesAPIClient{client: client}
}

func (c *ImagesAPIClient) GenerateImage(ctx context.Context, req *ImageGenerationRequest) (observedResult *ImageGenerationResult, observedErr error) {
	if c == nil || c.client == nil {
		return nil, errors.New("images API client is nil")
	}

	finish := c.client.observeImage(ctx, req, "image_generation")

	defer func() { finish(observedResult, observedErr) }()

	if c.client.provider != providerOpenAIResponses {
		return nil, errors.New("images API generation requires responses provider")
	}

	if err := validateImagesAPIGenerationRequest(req); err != nil {
		return nil, fmt.Errorf("validate Images API generation request: %w", err)
	}

	body, err := buildImagesAPIGenerationRequestBody(req)
	if err != nil {
		return nil, fmt.Errorf("build Images API generation request: %w", err)
	}

	run := func() (*ImageGenerationResult, error) {
		result, runErr := c.runImageGeneration(ctx, body, req)
		if runErr != nil {
			return nil, fmt.Errorf("images API generation request: %w", runErr)
		}

		return result, nil
	}

	if c.client.breaker == nil {
		result, runErr := run()
		if runErr != nil {
			return nil, fmt.Errorf("run Images API generation: %w", runErr)
		}

		return result, nil
	}

	result, err := c.client.breaker.execute(ctx, run)
	if err != nil {
		return nil, fmt.Errorf("execute Images API generation breaker: %w", err)
	}

	return result, nil
}

func validateImagesAPIGenerationRequest(req *ImageGenerationRequest) error {
	if err := validateImageGenerationRequest(req); err != nil {
		return fmt.Errorf("validate base image generation request: %w", err)
	}

	if strings.TrimSpace(req.Model) == "" {
		return errors.New("images API generation model is empty")
	}

	if action := strings.TrimSpace(req.Action); action != "" && action != defaultAction {
		return fmt.Errorf("images API generation action is %q, want generate", action)
	}

	if len(req.InputImages) != 0 {
		return errors.New("images API generation does not accept input images")
	}

	return nil
}

func buildImagesAPIGenerationRequestBody(req *ImageGenerationRequest) ([]byte, error) {
	prompt := strings.TrimSpace(req.Prompt)
	if instructions := strings.TrimSpace(req.Instructions); instructions != "" {
		return nil, errors.New("images API generation cannot preserve instruction role separation")
	}

	payload := map[string]any{
		payloadFieldModel:   strings.TrimSpace(req.Model),
		"prompt":            prompt,
		"n":                 1,
		payloadFieldSize:    defaultImageGenerationSize(req.Size),
		payloadFieldQuality: defaultImageGenerationQuality(req.Quality),
		payloadFieldOutput:  defaultImageGenerationOutputFormat(req.OutputFormat),
	}

	if moderation := strings.TrimSpace(req.Moderation); moderation != "" {
		payload["moderation"] = moderation
	}

	raw, err := jsonv2.Marshal(payload)
	if err != nil {
		return nil, fmt.Errorf("marshal Images API generation payload: %w", err)
	}

	return raw, nil
}

func (c *ImagesAPIClient) runImageGeneration(ctx context.Context, body []byte, source *ImageGenerationRequest) (*ImageGenerationResult, error) {
	if c == nil || c.client == nil || c.client.imagesHTTP == nil {
		return nil, errors.New("images API http client unavailable")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.client.baseURL+"/images/generations", bytes.NewReader(body))
	if err != nil {
		return nil, fmt.Errorf("build Images API generation request: %w", err)
	}

	req.Header.Set("Authorization", "Bearer "+c.client.apiKey)
	req.Header.Set("Content-Type", "application/json")

	resp, err := doHTTP(c.client.imagesHTTP, req)
	if err != nil {
		return nil, fmt.Errorf("do Images API generation request: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.client.logger != nil {
			c.client.logger.Warn("cliproxy_image_generation_body_close_failed", "error", closeErr)
		}
	}()

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("classify Images API generation response: %w", imageAPIProviderError(resp, c.client.logger, "image generation", "image_generation_moderation_blocked"))
	}

	result, err := decodeImageAPIResponse(resp.Body, source, ErrNoGeneratedImage)
	if err != nil {
		return nil, fmt.Errorf("decode Images API generation response: %w", err)
	}

	return result, nil
}
