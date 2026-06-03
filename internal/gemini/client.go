package gemini

import (
	"context"
	"fmt"
	"io"
	"log/slog"
	"strings"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type modelAPI interface {
	GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error)
	UploadFile(ctx context.Context, r io.Reader, config *genai.UploadFileConfig) (*genai.File, error)
	Backend() genai.Backend
}

type genaiModelAdapter struct {
	client *genai.Client
}

func (a genaiModelAdapter) GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	resp, err := a.client.Models.GenerateContent(ctx, model, contents, config)
	if err != nil {
		return nil, fmt.Errorf("generate gemini content: %w", err)
	}

	return resp, nil
}

func (a genaiModelAdapter) UploadFile(ctx context.Context, r io.Reader, config *genai.UploadFileConfig) (*genai.File, error) {
	resp, err := a.client.Files.Upload(ctx, r, config)
	if err != nil {
		return nil, fmt.Errorf("upload gemini file: %w", err)
	}

	return resp, nil
}

func (a genaiModelAdapter) Backend() genai.Backend {
	if a.client == nil {
		return genai.BackendUnspecified
	}

	return a.client.ClientConfig().Backend
}

const httpSafetyTimeout = 5 * time.Minute

func NewImageModelAPI(ctx context.Context, project, location string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
	m, err := newModelAPI(ctx, project, location, timeout, logger)
	if err != nil {
		return nil, fmt.Errorf("create image model api: %w", err)
	}

	return m, nil
}

func NewIndexModelAPI(ctx context.Context, project, location string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
	m, err := newModelAPI(ctx, project, location, timeout, logger)
	if err != nil {
		return nil, fmt.Errorf("create index model api: %w", err)
	}

	return m, nil
}

var newModelAPI = func(ctx context.Context, project, location string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
	if timeout < httpSafetyTimeout {
		timeout = httpSafetyTimeout
	}

	client, err := genai.NewClient(ctx, &genai.ClientConfig{
		Backend:  genai.BackendVertexAI,
		Project:  project,
		Location: location,
		HTTPOptions: genai.HTTPOptions{
			Timeout: &timeout,
		},
	})
	if err != nil {
		return nil, fmt.Errorf("create gemini client: %w", err)
	}

	return &retryingModelAPI{
		inner:  genaiModelAdapter{client: client},
		logger: logger,
	}, nil
}

var newAPIKeyModelAPI = func(ctx context.Context, apiKey string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
	if timeout < httpSafetyTimeout {
		timeout = httpSafetyTimeout
	}

	client, err := genai.NewClient(ctx, &genai.ClientConfig{
		Backend: genai.BackendGeminiAPI,
		APIKey:  apiKey,
		HTTPOptions: genai.HTTPOptions{
			Timeout: &timeout,
		},
	})
	if err != nil {
		return nil, fmt.Errorf("create gemini api-key client: %w", err)
	}

	return &retryingModelAPI{
		inner:  genaiModelAdapter{client: client},
		logger: logger,
	}, nil
}

// Vertex AI global endpoint에서 미지원 모델(flash-lite 등)에 사용.
func NewAPIKeyModelAPI(ctx context.Context, apiKey string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
	m, err := newAPIKeyModelAPI(ctx, apiKey, timeout, logger)
	if err != nil {
		return nil, fmt.Errorf("create api-key model api: %w", err)
	}

	return m, nil
}

type ClientOption func(*Client)

func WithImageModels(m modelAPI) ClientOption {
	return func(c *Client) {
		c.imageModels = m
	}
}

func WithIndexModels(m modelAPI) ClientOption {
	return func(c *Client) {
		c.indexModels = m
	}
}

type Client struct {
	models        modelAPI
	indexModels   modelAPI
	imageModels   modelAPI
	indexModel    string
	visionModel   string
	imageGenModel string
	timeout       time.Duration
	prompts       *prompt.Store
	logger        *slog.Logger
}

func NewClient(ctx context.Context, project, location, indexModel, visionModel, imageGenModel string, timeout time.Duration, prompts *prompt.Store, logger *slog.Logger, opts ...ClientOption) (*Client, error) {
	if logger == nil {
		logger = slog.Default()
	}

	if timeout <= 0 {
		timeout = 20 * time.Second
	}

	models, err := newModelAPI(ctx, project, location, timeout, logger)
	if err != nil {
		return nil, fmt.Errorf("initialize gemini model api: %w", err)
	}

	c := &Client{
		models:        models,
		indexModel:    strings.TrimSpace(indexModel),
		visionModel:   strings.TrimSpace(visionModel),
		imageGenModel: strings.TrimSpace(imageGenModel),
		timeout:       timeout,
		prompts:       prompts,
		logger:        logger,
	}

	for _, opt := range opts {
		opt(c)
	}

	return c, nil
}

// NewImageOnlyClient는 제공된 modelAPI를 통해 이미지 생성만 지원하는 Client를 생성한다.
// 전체 Vertex AI 프로젝트 없이 API Key 기반 이미지 생성에 사용한다.
func NewImageOnlyClient(imageModels modelAPI, imageGenModel string, logger *slog.Logger) *Client {
	return &Client{
		imageModels:   imageModels,
		imageGenModel: imageGenModel,
		logger:        logger,
	}
}

// NewIndexOnlyClient는 제공된 modelAPI를 통해 메모리 추출(index) 호출만 지원하는 Client를 생성한다.
// 전체 Vertex AI 프로젝트 없이 API Key 기반 메모리 추출에 사용한다.
func NewIndexOnlyClient(indexModels modelAPI, indexModel string, timeout time.Duration, prompts *prompt.Store, logger *slog.Logger) *Client {
	if logger == nil {
		logger = slog.Default()
	}

	if timeout <= 0 {
		timeout = 20 * time.Second
	}

	return &Client{
		indexModels: indexModels,
		indexModel:  strings.TrimSpace(indexModel),
		timeout:     timeout,
		prompts:     prompts,
		logger:      logger,
	}
}

func (c *Client) indexAPI() modelAPI {
	if c.indexModels != nil {
		return c.indexModels
	}

	return c.models
}

func (c *Client) imageAPI() modelAPI {
	if c.imageModels != nil {
		return c.imageModels
	}

	return c.models
}

func (c *Client) IndexModel() string {
	return c.indexModel
}

func (c *Client) VisionModel() string {
	return c.visionModel
}

func (c *Client) ImageGenModel() string {
	return c.imageGenModel
}
