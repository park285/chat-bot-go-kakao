// Package vertexai implements ChatBotGo's first-class Google Vertex AI chat provider.
package vertexai

import (
	"context"
	"errors"
	"fmt"
	"iter"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

const apiVersion = "v1"

type modelService interface {
	GenerateContent(context.Context, string, []*genai.Content, *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error)
	GenerateContentStream(context.Context, string, []*genai.Content, *genai.GenerateContentConfig) iter.Seq2[*genai.GenerateContentResponse, error]
	CountTokens(context.Context, string, []*genai.Content, *genai.CountTokensConfig) (*genai.CountTokensResponse, error)
}

type Config struct {
	Recorder    analytics.Recorder
	Project     string
	Location    string
	Model       string
	Temperature float64
}

type Client struct {
	recorder    analytics.Recorder
	region      string
	models      modelService
	model       string
	temperature float64
}

var (
	_ interface {
		Complete(context.Context, *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
		CompleteStream(context.Context, *cliproxy.CompletionRequest, cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error)
		CountInputTokens(context.Context, *cliproxy.CompletionRequest) (int, error)
	} = (*Client)(nil)
	_ websearch.Grounder = (*Client)(nil)
)

func NewClient(ctx context.Context, cfg Config) (*Client, error) {
	project := strings.TrimSpace(cfg.Project)
	location := strings.TrimSpace(cfg.Location)
	model := strings.TrimSpace(cfg.Model)

	if project == "" {
		return nil, errors.New("vertex ai project is required")
	}

	if location == "" {
		return nil, errors.New("vertex ai location is required")
	}

	if model == "" {
		return nil, errors.New("vertex ai model is required")
	}

	sdkClient, err := genai.NewClient(ctx, &genai.ClientConfig{
		Backend:  genai.BackendVertexAI,
		Project:  project,
		Location: location,
		HTTPOptions: genai.HTTPOptions{
			APIVersion: apiVersion,
		},
	})
	if err != nil {
		return nil, fmt.Errorf("create vertex ai client with ADC: %w", err)
	}

	client := newClient(sdkClient.Models, model, cfg.Temperature)

	client.recorder = cfg.Recorder
	client.region = location

	return client, nil
}

func newClient(models modelService, model string, temperature float64) *Client {
	return &Client{
		models:      models,
		model:       strings.TrimSpace(model),
		temperature: temperature,
	}
}

func (*Client) SupportsStructuredOutputs() bool {
	return true
}
