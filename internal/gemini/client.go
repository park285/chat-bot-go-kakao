package gemini

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"math"
	"strings"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type modelAPI interface {
	GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error)
	EmbedContent(ctx context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error)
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

func (a genaiModelAdapter) EmbedContent(ctx context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	resp, err := a.client.Models.EmbedContent(ctx, model, contents, config)
	if err != nil {
		return nil, fmt.Errorf("embed gemini content: %w", err)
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

// httpSafetyTimeout은 HTTP 클라이언트의 안전 상한이다.
// 개별 연산(embed, extract, vision)은 context timeout으로 제어하며,
// HTTP timeout은 가장 긴 연산(vision)보다 여유 있게 설정하여 간섭을 방지한다.
const httpSafetyTimeout = 5 * time.Minute

// NewImageModelAPI는 vision/imageGen 전용 modelAPI를 생성한다.
// 이미지 모델이 다른 리전에서만 사용 가능할 때 WithImageModels와 함께 사용한다.
func NewImageModelAPI(ctx context.Context, project, location string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
	m, err := newModelAPI(ctx, project, location, timeout, logger)
	if err != nil {
		return nil, fmt.Errorf("create image model api: %w", err)
	}

	return m, nil
}

// NewIndexModelAPI는 memory extract 전용 modelAPI를 생성한다.
// 추출 모델이 embedding과 다른 리전에서만 사용 가능할 때 WithIndexModels와 함께 사용한다.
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

// NewAPIKeyModelAPI는 Gemini API Key 기반 modelAPI를 생성한다.
// Vertex AI global endpoint에서 미지원 모델(embedding, flash-lite 등)에 사용한다.
func NewAPIKeyModelAPI(ctx context.Context, apiKey string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
	m, err := newAPIKeyModelAPI(ctx, apiKey, timeout, logger)
	if err != nil {
		return nil, fmt.Errorf("create api-key model api: %w", err)
	}

	return m, nil
}

type BatchEmbedInput struct {
	Title string
	Text  string
}

type ClientOption func(*Client)

// WithImageModels는 vision/imageGen 전용 modelAPI를 설정한다.
// 미설정 시 기본 models를 사용한다.
func WithImageModels(m modelAPI) ClientOption {
	return func(c *Client) {
		c.imageModels = m
	}
}

// WithIndexModels는 memory extract 전용 modelAPI를 설정한다.
// 미설정 시 기본 models를 사용한다.
func WithIndexModels(m modelAPI) ClientOption {
	return func(c *Client) {
		c.indexModels = m
	}
}

// WithEmbedModels는 embedding 전용 modelAPI를 설정한다.
// 미설정 시 기본 models를 사용한다.
func WithEmbedModels(m modelAPI) ClientOption {
	return func(c *Client) {
		c.embedModels = m
	}
}

type Client struct {
	models         modelAPI
	indexModels    modelAPI
	imageModels    modelAPI
	embedModels    modelAPI
	indexModel     string
	embeddingModel string
	embeddingDim   int32
	visionModel    string
	imageGenModel  string
	timeout        time.Duration
	prompts        *prompt.Store
	logger         *slog.Logger
}

func NewClient(ctx context.Context, project, location, indexModel, embeddingModel string, embeddingDim int, visionModel, imageGenModel string, timeout time.Duration, prompts *prompt.Store, logger *slog.Logger, opts ...ClientOption) (*Client, error) {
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
		models:         models,
		indexModel:     strings.TrimSpace(indexModel),
		embeddingModel: strings.TrimSpace(embeddingModel),
		embeddingDim:   safeEmbeddingDim(embeddingDim),
		visionModel:    strings.TrimSpace(visionModel),
		imageGenModel:  strings.TrimSpace(imageGenModel),
		timeout:        timeout,
		prompts:        prompts,
		logger:         logger,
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

func (c *Client) indexAPI() modelAPI {
	if c.indexModels != nil {
		return c.indexModels
	}

	return c.models
}

func (c *Client) embedAPI() modelAPI {
	if c.embedModels != nil {
		return c.embedModels
	}

	return c.models
}

func (c *Client) imageAPI() modelAPI {
	if c.imageModels != nil {
		return c.imageModels
	}

	return c.models
}

func safeEmbeddingDim(value int) int32 {
	if value < 0 {
		return 0
	}

	if value > math.MaxInt32 {
		return math.MaxInt32
	}

	return int32(value)
}

func (c *Client) IndexModel() string {
	return c.indexModel
}

func (c *Client) EmbeddingModel() string {
	return c.embeddingModel
}

func (c *Client) VisionModel() string {
	return c.visionModel
}

func (c *Client) ImageGenModel() string {
	return c.imageGenModel
}

func (c *Client) EmbedDocument(ctx context.Context, title, text string) ([]float32, error) {
	vector, err := c.embed(ctx, text, &genai.EmbedContentConfig{
		TaskType: "RETRIEVAL_DOCUMENT",
		// Title config 힌트는 batch 경로에서 사용 불가 — batchEmbedMultiple 참고.
		Title:                strings.TrimSpace(title),
		OutputDimensionality: &c.embeddingDim,
	})
	if err != nil {
		return nil, fmt.Errorf("embed document: %w", err)
	}

	return vector, nil
}

func (c *Client) EmbedQuery(ctx context.Context, query string) ([]float32, error) {
	vector, err := c.embed(ctx, query, &genai.EmbedContentConfig{
		TaskType:             "RETRIEVAL_QUERY",
		OutputDimensionality: &c.embeddingDim,
	})
	if err != nil {
		return nil, fmt.Errorf("embed query: %w", err)
	}

	return vector, nil
}

func (c *Client) BatchEmbedDocuments(ctx context.Context, docs []BatchEmbedInput) ([][]float32, error) {
	switch len(docs) {
	case 0:
		return nil, nil
	case 1:
		vectors, err := c.batchEmbedSingle(ctx, docs[0])
		if err != nil {
			return nil, fmt.Errorf("batch embed documents: %w", err)
		}

		return vectors, nil
	default:
		vectors, err := c.batchEmbedMultiple(ctx, docs)
		if err != nil {
			return nil, fmt.Errorf("batch embed documents: %w", err)
		}

		return vectors, nil
	}
}

func (c *Client) batchEmbedSingle(ctx context.Context, doc BatchEmbedInput) ([][]float32, error) {
	vector, err := c.EmbedDocument(ctx, doc.Title, doc.Text)
	if err != nil {
		return nil, fmt.Errorf("batch embed single document: %w", err)
	}

	return [][]float32{vector}, nil
}

// Gemini batch embed API는 개별 문서별 Title 힌트를 지원하지 않으므로,
// Title을 본문에 포함시켜 전달한다. 단일 경로(EmbedDocument)의 Title config 힌트와
// 미세한 벡터 차이가 발생할 수 있으나, batch fallback 시 개별 호출로 재시도되므로
// 실질적 영향은 제한적이다.
func (c *Client) batchEmbedMultiple(ctx context.Context, docs []BatchEmbedInput) ([][]float32, error) {
	contents := make([]*genai.Content, 0, len(docs))
	for _, doc := range docs {
		contents = append(contents, genai.Text(strings.TrimSpace(doc.Title)+"\n"+doc.Text)...)
	}

	embedCtx, cancel := context.WithTimeout(ctx, c.timeout)
	defer cancel()

	resp, err := c.embedAPI().EmbedContent(embedCtx, c.embeddingModel, contents, &genai.EmbedContentConfig{
		TaskType:             "RETRIEVAL_DOCUMENT",
		OutputDimensionality: &c.embeddingDim,
	})
	if err != nil {
		return nil, fmt.Errorf("gemini batch embed content: %w", err)
	}

	vectors, err := c.extractBatchEmbeddings(resp, len(docs))
	if err != nil {
		return nil, fmt.Errorf("extract batch embeddings: %w", err)
	}

	return vectors, nil
}

func (c *Client) extractBatchEmbeddings(resp *genai.EmbedContentResponse, wantCount int) ([][]float32, error) {
	if resp == nil || len(resp.Embeddings) == 0 {
		return nil, errors.New("gemini batch embedding was empty")
	}

	if len(resp.Embeddings) != wantCount {
		return nil, fmt.Errorf("gemini batch embedding count mismatch: got %d want %d", len(resp.Embeddings), wantCount)
	}

	vectors := make([][]float32, 0, len(resp.Embeddings))
	for _, embedding := range resp.Embeddings {
		if embedding == nil || len(embedding.Values) == 0 {
			return nil, errors.New("gemini batch embedding was empty")
		}

		if len(embedding.Values) != int(c.embeddingDim) {
			return nil, fmt.Errorf("gemini embedding dimension mismatch: got %d want %d", len(embedding.Values), c.embeddingDim)
		}

		vectors = append(vectors, normalizeVector(embedding.Values))
	}

	return vectors, nil
}

func (c *Client) embed(ctx context.Context, text string, cfg *genai.EmbedContentConfig) ([]float32, error) {
	embedCtx, cancel := context.WithTimeout(ctx, c.timeout)
	defer cancel()

	resp, err := c.embedAPI().EmbedContent(embedCtx, c.embeddingModel, genai.Text(text), cfg)
	if err != nil {
		return nil, fmt.Errorf("gemini embed content: %w", err)
	}

	if resp == nil || len(resp.Embeddings) == 0 || resp.Embeddings[0] == nil || len(resp.Embeddings[0].Values) == 0 {
		return nil, errors.New("gemini embedding was empty")
	}

	values := resp.Embeddings[0].Values
	if len(values) != int(c.embeddingDim) {
		return nil, fmt.Errorf("gemini embedding dimension mismatch: got %d want %d", len(values), c.embeddingDim)
	}

	return normalizeVector(values), nil
}

func normalizeVector(values []float32) []float32 {
	var sum float64

	for _, value := range values {
		sum += float64(value * value)
	}

	if sum == 0 {
		return append([]float32(nil), values...)
	}

	norm := float32(math.Sqrt(sum))

	out := make([]float32, len(values))
	for i, value := range values {
		out[i] = value / norm
	}

	return out
}
