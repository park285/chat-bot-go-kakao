package gemini

import (
	"context"
	"errors"
	"log/slog"
	"math"
	"reflect"
	"strings"
	"testing"
	"time"

	"google.golang.org/genai"
)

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
		indexModel:     testIndexModel,
		embeddingModel: testEmbeddingModel,
		embeddingDim:   2,
		timeout:        time.Second,
		prompts:        testPromptStore(t),
	}

	_, err := client.ExtractMemories(t.Context(), MemoryExtractionInput{RoomID: "room-1"})
	if err != nil {
		t.Fatalf("ExtractMemories() error = %v", err)
	}

	if indexAPI.generateModel != testIndexModel {
		t.Fatalf("index API generate model = %q, want %q", indexAPI.generateModel, testIndexModel)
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

	if fake.generateModel != testIndexModel {
		t.Fatalf("generate model = %q, want %q", fake.generateModel, testIndexModel)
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
		indexModel:     testIndexModel,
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

	got, err := client.EmbedDocument(t.Context(), " title ", fieldBody)
	if err != nil {
		t.Fatalf("EmbedDocument() error = %v", err)
	}

	if math.Abs(float64(got[0]-0.6)) > 1e-6 || math.Abs(float64(got[1]-0.8)) > 1e-6 {
		t.Fatalf("EmbedDocument() = %#v", got)
	}

	if fake.embedModel != testEmbeddingModel {
		t.Fatalf("embed model = %q, want %q", fake.embedModel, testEmbeddingModel)
	}

	if fake.embedConfig == nil || fake.embedConfig.TaskType != taskTypeRetrievalDocument || fake.embedConfig.Title != "title" {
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

	got, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{{Title: " title ", Text: fieldBody}})
	if err != nil {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}

	want := [][]float32{{0.6, 0.8}}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("BatchEmbedDocuments() = %#v, want %#v", got, want)
	}

	if fake.embedConfig == nil || fake.embedConfig.TaskType != taskTypeRetrievalDocument || fake.embedConfig.Title != "title" {
		t.Fatalf("embed config = %#v", fake.embedConfig)
	}

	if len(fake.embedContent) != 1 || len(fake.embedContent[0].Parts) != 1 || fake.embedContent[0].Parts[0].Text != fieldBody {
		t.Fatalf("embed contents = %#v", fake.embedContent)
	}
}
