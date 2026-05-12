package gemini

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"math"
	"reflect"
	"strings"
	"testing"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const testEmbeddingModel = "embedding-model"

type fakeModelAPI struct {
	generateResp *genai.GenerateContentResponse
	generateErr  error
	embedResp    *genai.EmbedContentResponse
	embedErr     error
	uploadResp   *genai.File
	uploadErr    error
	backend      genai.Backend

	generateModel   string
	generateContent []*genai.Content
	generateConfig  *genai.GenerateContentConfig

	embedModel   string
	embedContent []*genai.Content
	embedConfig  *genai.EmbedContentConfig

	uploadConfig *genai.UploadFileConfig
	uploadData   []byte
}

func fakeResponse[T any](resp *T, err error) (*T, error) {
	if err != nil {
		return nil, err
	}

	return resp, nil
}

func fakeModelResult[T any](kind string, resp *T, err error) (*T, error) {
	result, resultErr := fakeResponse(resp, err)
	if resultErr != nil {
		return nil, fmt.Errorf("fake %s: %w", kind, resultErr)
	}

	return result, nil
}

func (f *fakeModelAPI) recordGenerateCall(model string, contents []*genai.Content, config *genai.GenerateContentConfig) {
	f.generateModel = model
	f.generateContent = contents
	f.generateConfig = config
}

func (f *fakeModelAPI) recordEmbedCall(model string, contents []*genai.Content, config *genai.EmbedContentConfig) {
	f.embedModel = model
	f.embedContent = contents
	f.embedConfig = config
}

func (f *fakeModelAPI) GenerateContent(_ context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	f.recordGenerateCall(model, contents, config)

	result, err := fakeModelResult("generate content", f.generateResp, f.generateErr)
	if err != nil {
		return nil, fmt.Errorf("generate fake model content: %w", err)
	}

	return result, nil
}

func (f *fakeModelAPI) EmbedContent(_ context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	f.recordEmbedCall(model, contents, config)

	result, err := fakeModelResult("embed content", f.embedResp, f.embedErr)
	switch {
	case err != nil:
		return nil, fmt.Errorf("embed fake model content: %w", err)
	default:
		return result, nil
	}
}

func (f *fakeModelAPI) UploadFile(_ context.Context, r io.Reader, config *genai.UploadFileConfig) (*genai.File, error) {
	f.uploadConfig = config

	if r != nil {
		data, err := io.ReadAll(r)
		if err != nil {
			return nil, fmt.Errorf("read fake upload data: %w", err)
		}

		f.uploadData = append([]byte(nil), data...)
	}

	result, err := fakeModelResult("upload file", f.uploadResp, f.uploadErr)
	if err != nil {
		return nil, fmt.Errorf("upload fake model file: %w", err)
	}

	return result, nil
}

func (f *fakeModelAPI) Backend() genai.Backend {
	return f.backend
}

func testPromptStore(t *testing.T) *prompt.Store {
	t.Helper()

	store, err := prompt.NewStoreFromYAML(`
memory:
  extract:
    system: "extract system"
    user: "roomId={roomId}; userId={userId}; threadId={threadId}; prompt={prompt}; answer={answer}"
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	return store
}

func testClient(t *testing.T, models modelAPI) *Client {
	t.Helper()

	return &Client{
		models:         models,
		indexModel:     "index-model",
		embeddingModel: testEmbeddingModel,
		embeddingDim:   2,
		visionModel:    "vision-model",
		imageGenModel:  "image-gen-model",
		timeout:        time.Second,
		prompts:        testPromptStore(t),
	}
}

func promptStoreFromYAML(t *testing.T, content string) *prompt.Store {
	t.Helper()

	store, err := prompt.NewStoreFromYAML(content)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	return store
}

func assertExtractMemoriesPromptError(t *testing.T, promptYAML, want string) {
	t.Helper()

	client := &Client{
		models:         &fakeModelAPI{},
		indexModel:     "index-model",
		embeddingModel: testEmbeddingModel,
		embeddingDim:   2,
		timeout:        time.Second,
		prompts:        promptStoreFromYAML(t, promptYAML),
	}

	_, err := client.ExtractMemories(t.Context(), MemoryExtractionInput{})
	if err == nil || !strings.Contains(err.Error(), want) {
		t.Fatalf("ExtractMemories() error = %v", err)
	}
}

func TestNewClientUsesDefaultTimeoutAndTrimsModels(t *testing.T) {
	old := newModelAPI

	defer func() { newModelAPI = old }()

	fake := &fakeModelAPI{}
	captured := newModelFactoryCapture()

	newModelAPI = func(_ context.Context, project, location string, timeout time.Duration, _ *slog.Logger) (modelAPI, error) {
		captured.project = project
		captured.location = location
		captured.timeout = timeout

		return fake, nil
	}

	client, err := NewClient(t.Context(), "test-project", "us-central1", " index-model ", " embedding-model ", 1536, " vision-model ", " image-gen-model ", 0, testPromptStore(t), nil)
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	assertNewClientFactoryArgs(t, client, fake, captured)
	assertNewClientModels(t, client)
	assertNewClientMetadata(t, client)
}

type modelFactoryCapture struct {
	project  string
	location string
	timeout  time.Duration
}

func newModelFactoryCapture() *modelFactoryCapture {
	return &modelFactoryCapture{}
}

func assertNewClientFactoryArgs(t *testing.T, client *Client, fake *fakeModelAPI, captured *modelFactoryCapture) {
	t.Helper()

	if client.models != fake {
		t.Fatal("NewClient() did not store returned model API")
	}

	if captured.project != "test-project" || captured.location != "us-central1" || captured.timeout != 20*time.Second {
		t.Fatalf("factory args = (%q, %q, %v)", captured.project, captured.location, captured.timeout)
	}
}

func assertNewClientModels(t *testing.T, client *Client) {
	t.Helper()

	if client.IndexModel() != "index-model" || client.EmbeddingModel() != testEmbeddingModel {
		t.Fatalf("models = (%q, %q)", client.IndexModel(), client.EmbeddingModel())
	}

	if client.VisionModel() != "vision-model" {
		t.Fatalf("VisionModel() = %q, want %q", client.VisionModel(), "vision-model")
	}

	if client.ImageGenModel() != "image-gen-model" {
		t.Fatalf("ImageGenModel() = %q, want %q", client.ImageGenModel(), "image-gen-model")
	}
}

func assertNewClientMetadata(t *testing.T, client *Client) {
	t.Helper()

	if client.embeddingDim != 1536 || client.timeout != 20*time.Second || client.logger == nil {
		t.Fatalf("client = %#v", client)
	}
}

func TestImageAPIFallsBackToModels(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{}
	client := &Client{models: fake}

	if client.imageAPI() != fake {
		t.Fatal("imageAPI() should fall back to models when imageModels is nil")
	}
}

func TestEmbedAPIFallsBackToModels(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{}
	client := &Client{models: fake}

	if client.embedAPI() != fake {
		t.Fatal("embedAPI() should fall back to models when embedModels is nil")
	}
}

func TestEmbedAPIUsesEmbedModels(t *testing.T) {
	t.Parallel()

	defaultAPI := &fakeModelAPI{}
	embedAPI := &fakeModelAPI{}
	client := &Client{models: defaultAPI, embedModels: embedAPI}

	if client.embedAPI() != embedAPI {
		t.Fatal("embedAPI() should return embedModels when set")
	}
}

func TestEmbedUsesEmbedModelsWhenConfigured(t *testing.T) {
	t.Parallel()

	defaultAPI := &fakeModelAPI{}
	embedFake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{3, 4}}},
	}}
	client := &Client{
		models:         defaultAPI,
		embedModels:    embedFake,
		embeddingModel: testEmbeddingModel,
		embeddingDim:   2,
		timeout:        time.Second,
	}

	_, err := client.EmbedDocument(t.Context(), "title", "body")
	if err != nil {
		t.Fatalf("EmbedDocument() error = %v", err)
	}

	if embedFake.embedModel != testEmbeddingModel {
		t.Fatalf("embed API model = %q, want %q", embedFake.embedModel, testEmbeddingModel)
	}

	if defaultAPI.embedModel != "" {
		t.Fatalf("default API should not receive embed request, got %q", defaultAPI.embedModel)
	}
}

func TestBatchEmbedUsesEmbedModelsWhenConfigured(t *testing.T) {
	t.Parallel()

	defaultAPI := &fakeModelAPI{}
	embedFake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{3, 4}}, {Values: []float32{0, 5}}},
	}}
	client := &Client{
		models:         defaultAPI,
		embedModels:    embedFake,
		embeddingModel: testEmbeddingModel,
		embeddingDim:   2,
		timeout:        time.Second,
	}

	_, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{
		{Title: "A", Text: "alpha"},
		{Title: "B", Text: "beta"},
	})
	if err != nil {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}

	if embedFake.embedModel != testEmbeddingModel {
		t.Fatalf("embed API model = %q, want %q", embedFake.embedModel, testEmbeddingModel)
	}

	if defaultAPI.embedModel != "" {
		t.Fatalf("default API should not receive batch embed request, got %q", defaultAPI.embedModel)
	}
}

func TestImageAPIUsesImageModels(t *testing.T) {
	t.Parallel()

	defaultAPI := &fakeModelAPI{}
	imageAPI := &fakeModelAPI{}
	client := &Client{models: defaultAPI, imageModels: imageAPI}

	if client.imageAPI() != imageAPI {
		t.Fatal("imageAPI() should return imageModels when set")
	}
}

func TestWithImageModelsOption(t *testing.T) {
	old := newModelAPI

	defer func() { newModelAPI = old }()

	fake := &fakeModelAPI{}
	imageFake := &fakeModelAPI{}

	newModelAPI = func(context.Context, string, string, time.Duration, *slog.Logger) (modelAPI, error) {
		return fake, nil
	}

	client, err := NewClient(t.Context(), "test-project", "us-central1", "index", "embed", 2, "vision", "image-gen", time.Second, testPromptStore(t), nil, WithImageModels(imageFake))
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	if client.models != fake {
		t.Fatal("models should be the default API")
	}

	if client.imageModels != imageFake {
		t.Fatal("imageModels should be the image-specific API")
	}

	if client.imageAPI() != imageFake {
		t.Fatal("imageAPI() should return imageModels")
	}
}

func TestExtractMemoriesUsesIndexModelsWhenConfigured(t *testing.T) {
	t.Parallel()

	defaultAPI := &fakeModelAPI{}
	indexAPI := &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{Parts: []*genai.Part{{Text: `{"memories":[]}`}}},
		}},
	}}
	client := &Client{
		models:         defaultAPI,
		indexModels:    indexAPI,
		indexModel:     "index-model",
		embeddingModel: testEmbeddingModel,
		embeddingDim:   2,
		timeout:        time.Second,
		prompts:        testPromptStore(t),
	}

	_, err := client.ExtractMemories(t.Context(), MemoryExtractionInput{RoomID: "room-1"})
	if err != nil {
		t.Fatalf("ExtractMemories() error = %v", err)
	}

	if indexAPI.generateModel != "index-model" {
		t.Fatalf("index API generate model = %q, want %q", indexAPI.generateModel, "index-model")
	}

	if defaultAPI.generateModel != "" {
		t.Fatalf("default API should not receive extract request, got %q", defaultAPI.generateModel)
	}
}

func TestNewClientPropagatesFactoryError(t *testing.T) {
	old := newModelAPI

	defer func() { newModelAPI = old }()

	newModelAPI = func(context.Context, string, string, time.Duration, *slog.Logger) (modelAPI, error) {
		return nil, errors.New("factory failed")
	}

	_, err := NewClient(t.Context(), "test-project", "us-central1", "index", "embed", 2, "vision", "image-gen", time.Second, testPromptStore(t), nil)
	if err == nil || !strings.Contains(err.Error(), "initialize gemini model api") || !strings.Contains(err.Error(), "factory failed") {
		t.Fatalf("NewClient() error = %v, want wrapped factory error", err)
	}
}

func TestExtractMemoriesPromptStaticError(t *testing.T) {
	t.Parallel()

	assertExtractMemoriesPromptError(t, "memory:\n  extract:\n    user: \"roomId={roomId}\"\n", "load memory extract system prompt")
}

func TestExtractMemoriesPromptRenderError(t *testing.T) {
	t.Parallel()

	assertExtractMemoriesPromptError(t, `
memory:
  extract:
    system: "extract system"
    user: "{missing}"
`, "render memory extract prompt")
}

func TestExtractMemoriesGenerateError(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{generateErr: errors.New("generate failed")})

	_, err := client.ExtractMemories(t.Context(), MemoryExtractionInput{RoomID: "room"})
	if err == nil || !strings.Contains(err.Error(), "gemini extract memory") || !strings.Contains(err.Error(), "generate failed") {
		t.Fatalf("ExtractMemories() error = %v", err)
	}
}

func TestExtractMemoriesEmptyContent(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{}})

	_, err := client.ExtractMemories(t.Context(), MemoryExtractionInput{RoomID: "room"})
	if err == nil || err.Error() != "gemini extract memory returned empty content" {
		t.Fatalf("ExtractMemories() error = %v", err)
	}
}

func TestExtractMemoriesDecodeError(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{Content: &genai.Content{Parts: []*genai.Part{{Text: "{"}}}}},
	}})

	_, err := client.ExtractMemories(t.Context(), MemoryExtractionInput{RoomID: "room"})
	if err == nil || !strings.Contains(err.Error(), "parse memory extraction response") || !strings.Contains(err.Error(), "decode gemini memory candidate") {
		t.Fatalf("ExtractMemories() error = %v, want wrapped parse error", err)
	}
}

func TestExtractMemoriesSuccessNormalizesResult(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{Parts: []*genai.Part{{
				Text: `{"memories":[
						{"title":" Preferred Language ","summary":"한국어 선호","body":"한국어로 답변받고 싶어함","tags":[" Preference ","LANGUAGE"],"importance":1.2},
						{"title":"","summary":"빈 제목","body":"skip","tags":[],"importance":0.3},
							{"title":"preferred language","summary":"한국어 선호","body":"한국어로 답변받고 싶어함","tags":["language"],"importance":0.2},
						{"title":"Timezone","summary":"Asia/Seoul 사용","body":"서울 시간대 기반으로 질문함","tags":["TIME"],"importance":0.4}
					]}`,
			}}},
		}},
	}}
	client := testClient(t, fake)

	got, err := client.ExtractMemories(t.Context(), MemoryExtractionInput{
		RoomID:   "room-1",
		UserID:   "user-1",
		ThreadID: "thread-1",
		Prompt:   "hello",
		Answer:   "world",
		When:     time.Date(2026, time.March, 12, 16, 0, 0, 0, time.UTC),
	})
	if err != nil {
		t.Fatalf("ExtractMemories() error = %v", err)
	}

	want := []MemoryCandidate{
		{
			Title:      "Preferred Language",
			Summary:    "한국어 선호",
			Body:       "한국어로 답변받고 싶어함",
			Tags:       []string{"language", "preference"},
			Importance: 1,
		},
		{
			Title:      "Timezone",
			Summary:    "Asia/Seoul 사용",
			Body:       "서울 시간대 기반으로 질문함",
			Tags:       []string{"time"},
			Importance: 0.4,
		},
	}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("ExtractMemories() = %#v, want %#v", got, want)
	}

	if fake.generateModel != "index-model" {
		t.Fatalf("generate model = %q, want %q", fake.generateModel, "index-model")
	}

	if fake.generateConfig == nil || fake.generateConfig.ResponseMIMEType != "application/json" || fake.generateConfig.SystemInstruction == nil {
		t.Fatalf("generate config = %#v", fake.generateConfig)
	}

	if len(fake.generateContent) == 0 || len(fake.generateContent[0].Parts) == 0 || !strings.Contains(fake.generateContent[0].Parts[0].Text, "roomId=room-1") {
		t.Fatalf("generate contents = %#v", fake.generateContent)
	}
}

func TestBuildMemoryExtractionPrompts(t *testing.T) {
	t.Parallel()

	client := &Client{
		models:         &fakeModelAPI{},
		indexModel:     "index-model",
		embeddingModel: testEmbeddingModel,
		embeddingDim:   2,
		timeout:        time.Second,
		prompts:        testPromptStore(t),
	}

	prompts, err := client.buildMemoryExtractionPrompts(&MemoryExtractionInput{
		RoomID:   "room-1",
		UserID:   "user-1",
		ThreadID: "thread-1",
		Prompt:   "hello",
		Answer:   "world",
		When:     time.Date(2026, time.March, 12, 16, 0, 0, 0, time.UTC),
	})
	if err != nil {
		t.Fatalf("buildMemoryExtractionPrompts() error = %v", err)
	}

	systemPrompt := prompts.system
	userPrompt := prompts.user

	if systemPrompt != "extract system" {
		t.Fatalf("buildMemoryExtractionPrompts() systemPrompt = %q, want %q", systemPrompt, "extract system")
	}

	for _, want := range []string{
		"roomId=room-1",
		"userId=user-1",
		"threadId=thread-1",
		"prompt=hello",
		"answer=world",
	} {
		if !strings.Contains(userPrompt, want) {
			t.Fatalf("buildMemoryExtractionPrompts() userPrompt = %q, want substring %q", userPrompt, want)
		}
	}
}

func TestBuildMemoryExtractionConfig(t *testing.T) {
	t.Parallel()

	cfg := buildMemoryExtractionConfig("extract system")
	if cfg == nil {
		t.Fatal("buildMemoryExtractionConfig() = nil")
		return
	}

	if cfg.ResponseMIMEType != "application/json" {
		t.Fatalf("buildMemoryExtractionConfig() ResponseMIMEType = %q, want %q", cfg.ResponseMIMEType, "application/json")
	}

	if cfg.Temperature == nil || *cfg.Temperature != float32(0.1) {
		t.Fatalf("buildMemoryExtractionConfig() Temperature = %#v, want 0.1", cfg.Temperature)
	}

	if cfg.SystemInstruction == nil || len(cfg.SystemInstruction.Parts) == 0 || cfg.SystemInstruction.Parts[0] == nil || cfg.SystemInstruction.Parts[0].Text != "extract system" {
		t.Fatalf("buildMemoryExtractionConfig() SystemInstruction = %#v", cfg.SystemInstruction)
	}

	if cfg.ResponseJsonSchema == nil {
		t.Fatal("buildMemoryExtractionConfig() ResponseJsonSchema = nil")
	}
}

func TestEmbedDocumentSuccess(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{3, 4}}},
	}}
	client := testClient(t, fake)

	got, err := client.EmbedDocument(t.Context(), " title ", "body")
	if err != nil {
		t.Fatalf("EmbedDocument() error = %v", err)
	}

	if math.Abs(float64(got[0]-0.6)) > 1e-6 || math.Abs(float64(got[1]-0.8)) > 1e-6 {
		t.Fatalf("EmbedDocument() = %#v", got)
	}

	if fake.embedModel != testEmbeddingModel {
		t.Fatalf("embed model = %q, want %q", fake.embedModel, testEmbeddingModel)
	}

	if fake.embedConfig == nil || fake.embedConfig.TaskType != "RETRIEVAL_DOCUMENT" || fake.embedConfig.Title != "title" {
		t.Fatalf("embed config = %#v", fake.embedConfig)
	}
}

func TestEmbedQuerySuccess(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 0}}},
	}}
	client := testClient(t, fake)

	got, err := client.EmbedQuery(t.Context(), "hello")
	if err != nil {
		t.Fatalf("EmbedQuery() error = %v", err)
	}

	if !reflect.DeepEqual(got, []float32{1, 0}) {
		t.Fatalf("EmbedQuery() = %#v", got)
	}

	if fake.embedConfig == nil || fake.embedConfig.TaskType != "RETRIEVAL_QUERY" {
		t.Fatalf("embed config = %#v", fake.embedConfig)
	}
}

func TestEmbedErrorPaths(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{embedErr: errors.New("embed failed")})
	if _, err := client.EmbedDocument(t.Context(), "title", "hello"); err == nil || !strings.Contains(err.Error(), "embed document") || !strings.Contains(err.Error(), "embed failed") {
		t.Fatalf("EmbedDocument() error = %v", err)
	}

	if _, err := client.embed(t.Context(), "hello", &genai.EmbedContentConfig{}); err == nil || !strings.Contains(err.Error(), "gemini embed content") || !strings.Contains(err.Error(), "embed failed") {
		t.Fatalf("embed() error = %v", err)
	}

	client.models = &fakeModelAPI{embedResp: &genai.EmbedContentResponse{}}
	if _, err := client.embed(t.Context(), "hello", &genai.EmbedContentConfig{}); err == nil || err.Error() != "gemini embedding was empty" {
		t.Fatalf("embed() empty error = %v", err)
	}

	client.models = &fakeModelAPI{embedResp: &genai.EmbedContentResponse{Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 2, 3}}}}}
	if _, err := client.embed(t.Context(), "hello", &genai.EmbedContentConfig{}); err == nil || !strings.Contains(err.Error(), "gemini embedding dimension mismatch") {
		t.Fatalf("embed() mismatch error = %v", err)
	}
}

func TestBatchEmbedDocumentsEmptyInput(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{}
	client := testClient(t, fake)

	got, err := client.BatchEmbedDocuments(t.Context(), nil)
	if err != nil {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}

	if got != nil {
		t.Fatalf("BatchEmbedDocuments() = %#v, want nil", got)
	}

	if fake.embedContent != nil {
		t.Fatalf("EmbedContent() was called for empty input: %#v", fake.embedContent)
	}
}

func TestBatchEmbedDocumentsSingleDocument(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{3, 4}}},
	}}
	client := testClient(t, fake)

	got, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{{Title: " title ", Text: "body"}})
	if err != nil {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}

	want := [][]float32{{0.6, 0.8}}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("BatchEmbedDocuments() = %#v, want %#v", got, want)
	}

	if fake.embedConfig == nil || fake.embedConfig.TaskType != "RETRIEVAL_DOCUMENT" || fake.embedConfig.Title != "title" {
		t.Fatalf("embed config = %#v", fake.embedConfig)
	}

	if len(fake.embedContent) != 1 || len(fake.embedContent[0].Parts) != 1 || fake.embedContent[0].Parts[0].Text != "body" {
		t.Fatalf("embed contents = %#v", fake.embedContent)
	}
}

func TestBatchEmbedDocumentsMultipleDocuments(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{3, 4}}, {Values: []float32{0, 5}}},
	}}
	client := testClient(t, fake)

	got, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{
		{Title: " First ", Text: "alpha"},
		{Title: "Second", Text: "beta"},
	})
	if err != nil {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}

	want := [][]float32{{0.6, 0.8}, {0, 1}}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("BatchEmbedDocuments() = %#v, want %#v", got, want)
	}

	if fake.embedConfig == nil || fake.embedConfig.TaskType != "RETRIEVAL_DOCUMENT" || fake.embedConfig.Title != "" {
		t.Fatalf("embed config = %#v", fake.embedConfig)
	}

	if len(fake.embedContent) != 2 {
		t.Fatalf("embed contents len = %d, want 2", len(fake.embedContent))
	}

	if fake.embedContent[0].Parts[0].Text != "First\nalpha" || fake.embedContent[1].Parts[0].Text != "Second\nbeta" {
		t.Fatalf("embed contents = %#v", fake.embedContent)
	}
}

func TestBatchEmbedDocumentsCountMismatch(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 0}}},
	}})

	_, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{{Title: "one", Text: "a"}, {Title: "two", Text: "b"}})
	if err == nil || !strings.Contains(err.Error(), "extract batch embeddings") || !strings.Contains(err.Error(), "gemini batch embedding count mismatch") {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}
}

func TestBatchEmbedDocumentsAPIError(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{embedErr: errors.New("embed failed")})

	_, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{{Title: "one", Text: "a"}, {Title: "two", Text: "b"}})
	if err == nil || !strings.Contains(err.Error(), "gemini batch embed content") || !strings.Contains(err.Error(), "embed failed") {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}
}

func TestExtractGenerateContentText(t *testing.T) {
	t.Parallel()

	resp := &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{
				Parts: []*genai.Part{
					nil,
					{Text: "  first  "},
					{Text: ""},
					{Text: "second"},
				},
			},
		}},
	}

	if got := extractGenerateContentText(resp); got != "first\nsecond" {
		t.Fatalf("extractGenerateContentText() = %q, want %q", got, "first\nsecond")
	}
}

func TestMemoryCandidateSchema(t *testing.T) {
	t.Parallel()

	schema := memoryCandidateSchema()
	if got := schema["type"]; got != "object" {
		t.Fatalf("schema type = %#v, want %q", got, "object")
	}

	if got := schema["additionalProperties"]; got != false {
		t.Fatalf("additionalProperties = %#v, want false", got)
	}

	required, ok := schema["required"].([]string)
	if !ok || len(required) != 5 {
		t.Fatalf("required = %#v", schema["required"])
	}
}

func TestMemoryExtractionSchema(t *testing.T) {
	t.Parallel()

	schema := memoryExtractionSchema()

	properties, ok := schema["properties"].(map[string]any)
	if !ok {
		t.Fatalf("properties type = %T", schema["properties"])
	}

	memories, ok := properties["memories"].(map[string]any)
	if !ok || memories["maxItems"] != maxMemoryCandidates {
		t.Fatalf("memories schema = %#v", properties["memories"])
	}
}

func TestExtractText(t *testing.T) {
	t.Parallel()

	resp := &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{
				Parts: []*genai.Part{{Text: " first "}, nil, {Text: ""}, {Text: "second"}},
			},
		}},
	}
	if got := extractText(resp); got != "first\nsecond" {
		t.Fatalf("extractText() = %q, want %q", got, "first\nsecond")
	}

	if got := extractText(nil); got != "" {
		t.Fatalf("extractText(nil) = %q, want empty string", got)
	}
}

func TestNormalizeTags(t *testing.T) {
	t.Parallel()

	got := normalizeTags([]string{" Beta ", "alpha", "ALPHA", "", "beta", "gamma"})

	want := []string{"alpha", "beta", "gamma"}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeTags() = %#v, want %#v", got, want)
	}

	if got := normalizeTags(nil); got != nil {
		t.Fatalf("normalizeTags(nil) = %#v, want nil", got)
	}
}

func TestGeminiMemoryExtractionSignaturesUseConcreteTypes(t *testing.T) {
	t.Parallel()

	buildPromptsType := reflect.TypeOf((*Client).buildMemoryExtractionPrompts)
	if got := buildPromptsType.In(1); got != reflect.TypeFor[*MemoryExtractionInput]() {
		t.Fatalf("buildMemoryExtractionPrompts input type = %v, want %v", got, reflect.TypeFor[*MemoryExtractionInput]())
	}

	normalizeCandidateType := reflect.TypeOf(normalizeMemoryCandidate)
	if got := normalizeCandidateType.In(0); got != reflect.TypeFor[*MemoryCandidate]() {
		t.Fatalf("normalizeMemoryCandidate input type = %v, want %v", got, reflect.TypeFor[*MemoryCandidate]())
	}

	identityType := reflect.TypeOf(memoryCandidateIdentity)
	if got := identityType.In(0); got != reflect.TypeFor[*MemoryCandidate]() {
		t.Fatalf("memoryCandidateIdentity input type = %v, want %v", got, reflect.TypeFor[*MemoryCandidate]())
	}
}

func TestNormalizeMemoryCandidate(t *testing.T) {
	t.Parallel()

	got, ok := normalizeMemoryCandidate(&MemoryCandidate{
		Title:      " Preferred Language ",
		Summary:    "답변은 한국어를 선호함",
		Body:       "한국어로 답변받고 싶어함",
		Tags:       []string{" Preference ", "LANGUAGE"},
		Importance: 1.2,
	})
	if !ok {
		t.Fatal("normalizeMemoryCandidate() ok = false, want true")
	}

	want := MemoryCandidate{
		Title:      "Preferred Language",
		Summary:    "답변은 한국어를 선호함",
		Body:       "한국어로 답변받고 싶어함",
		Tags:       []string{"language", "preference"},
		Importance: 1,
	}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeMemoryCandidate() = %#v, want %#v", got, want)
	}

	if _, ok := normalizeMemoryCandidate(&MemoryCandidate{Title: "", Summary: "x", Body: "y"}); ok {
		t.Fatal("normalizeMemoryCandidate() accepted empty title candidate")
	}
}

func TestMemoryCandidateIdentity(t *testing.T) {
	t.Parallel()

	got := memoryCandidateIdentity(&MemoryCandidate{Title: " Preferred Language ", Body: " 한국어로 답변받고 싶어함 "})

	want := "preferred language\n한국어로 답변받고 싶어함"
	if got != want {
		t.Fatalf("memoryCandidateIdentity() = %q, want %q", got, want)
	}
}

func TestClamp01(t *testing.T) {
	t.Parallel()

	tests := []struct {
		input float64
		want  float64
	}{
		{input: -1, want: 0},
		{input: 0.4, want: 0.4},
		{input: 2, want: 1},
	}
	for _, tt := range tests {
		if got := clamp01(tt.input); got != tt.want {
			t.Fatalf("clamp01(%v) = %v, want %v", tt.input, got, tt.want)
		}
	}
}

func TestNormalizeVector(t *testing.T) {
	t.Parallel()

	got := normalizeVector([]float32{3, 4})
	if len(got) != 2 {
		t.Fatalf("len(normalizeVector()) = %d, want 2", len(got))
	}

	if math.Abs(float64(got[0]-0.6)) > 1e-6 || math.Abs(float64(got[1]-0.8)) > 1e-6 {
		t.Fatalf("normalizeVector() = %#v", got)
	}

	zero := normalizeVector([]float32{0, 0})
	if !reflect.DeepEqual(zero, []float32{0, 0}) {
		t.Fatalf("normalizeVector(zero) = %#v", zero)
	}
}
