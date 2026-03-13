package gemini

import (
	"context"
	"errors"
	"math"
	"reflect"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"google.golang.org/genai"
)

type fakeModelAPI struct {
	generateResp *genai.GenerateContentResponse
	generateErr  error
	embedResp    *genai.EmbedContentResponse
	embedErr     error

	generateModel   string
	generateContent []*genai.Content
	generateConfig  *genai.GenerateContentConfig

	embedModel   string
	embedContent []*genai.Content
	embedConfig  *genai.EmbedContentConfig
}

func (f *fakeModelAPI) GenerateContent(_ context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	f.generateModel = model
	f.generateContent = contents
	f.generateConfig = config
	return f.generateResp, f.generateErr
}

func (f *fakeModelAPI) EmbedContent(_ context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	f.embedModel = model
	f.embedContent = contents
	f.embedConfig = config
	return f.embedResp, f.embedErr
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

func TestNewClient(t *testing.T) {
	t.Parallel()

	t.Run("uses default timeout and trims models", func(t *testing.T) {
		old := newModelAPI
		defer func() { newModelAPI = old }()

		fake := &fakeModelAPI{}
		var gotAPIKey string
		var gotTimeout time.Duration
		newModelAPI = func(_ context.Context, apiKey string, timeout time.Duration) (modelAPI, error) {
			gotAPIKey = apiKey
			gotTimeout = timeout
			return fake, nil
		}

		client, err := NewClient(context.Background(), "api-key", " index-model ", " embedding-model ", 1536, 0, testPromptStore(t), nil)
		if err != nil {
			t.Fatalf("NewClient() error = %v", err)
		}
		if client.models != fake {
			t.Fatal("NewClient() did not store returned model API")
		}
		if gotAPIKey != "api-key" || gotTimeout != 20*time.Second {
			t.Fatalf("factory args = (%q, %v)", gotAPIKey, gotTimeout)
		}
		if client.IndexModel() != "index-model" || client.EmbeddingModel() != "embedding-model" {
			t.Fatalf("models = (%q, %q)", client.IndexModel(), client.EmbeddingModel())
		}
		if client.embeddingDim != 1536 || client.timeout != 20*time.Second || client.logger == nil {
			t.Fatalf("client = %#v", client)
		}
	})

	t.Run("propagates factory error", func(t *testing.T) {
		old := newModelAPI
		defer func() { newModelAPI = old }()

		newModelAPI = func(context.Context, string, time.Duration) (modelAPI, error) {
			return nil, errors.New("factory failed")
		}

		_, err := NewClient(context.Background(), "api-key", "index", "embed", 2, time.Second, testPromptStore(t), nil)
		if err == nil || err.Error() != "factory failed" {
			t.Fatalf("NewClient() error = %v", err)
		}
	})
}

func TestExtractMemories(t *testing.T) {
	t.Parallel()

	t.Run("prompt static error", func(t *testing.T) {
		t.Parallel()

		store, err := prompt.NewStoreFromYAML("memory:\n  extract:\n    user: \"roomId={roomId}\"\n")
		if err != nil {
			t.Fatalf("NewStoreFromYAML() error = %v", err)
		}
		client := &Client{models: &fakeModelAPI{}, indexModel: "index-model", embeddingModel: "embedding-model", embeddingDim: 2, timeout: time.Second, prompts: store}

		_, err = client.ExtractMemories(context.Background(), MemoryExtractionInput{})
		if err == nil || !strings.Contains(err.Error(), "load memory extract system prompt") {
			t.Fatalf("ExtractMemories() error = %v", err)
		}
	})

	t.Run("prompt render error", func(t *testing.T) {
		t.Parallel()

		store, err := prompt.NewStoreFromYAML(`
memory:
  extract:
    system: "extract system"
    user: "{missing}"
`)
		if err != nil {
			t.Fatalf("NewStoreFromYAML() error = %v", err)
		}
		client := &Client{models: &fakeModelAPI{}, indexModel: "index-model", embeddingModel: "embedding-model", embeddingDim: 2, timeout: time.Second, prompts: store}

		_, err = client.ExtractMemories(context.Background(), MemoryExtractionInput{})
		if err == nil || !strings.Contains(err.Error(), "render memory extract prompt") {
			t.Fatalf("ExtractMemories() error = %v", err)
		}
	})

	t.Run("generate error", func(t *testing.T) {
		t.Parallel()

		client := &Client{
			models:         &fakeModelAPI{generateErr: errors.New("generate failed")},
			indexModel:     "index-model",
			embeddingModel: "embedding-model",
			embeddingDim:   2,
			timeout:        time.Second,
			prompts:        testPromptStore(t),
		}

		_, err := client.ExtractMemories(context.Background(), MemoryExtractionInput{RoomID: "room"})
		if err == nil || err.Error() != "gemini extract memory: generate failed" {
			t.Fatalf("ExtractMemories() error = %v", err)
		}
	})

	t.Run("empty content", func(t *testing.T) {
		t.Parallel()

		client := &Client{
			models:         &fakeModelAPI{generateResp: &genai.GenerateContentResponse{}},
			indexModel:     "index-model",
			embeddingModel: "embedding-model",
			embeddingDim:   2,
			timeout:        time.Second,
			prompts:        testPromptStore(t),
		}

		_, err := client.ExtractMemories(context.Background(), MemoryExtractionInput{RoomID: "room"})
		if err == nil || err.Error() != "gemini extract memory returned empty content" {
			t.Fatalf("ExtractMemories() error = %v", err)
		}
	})

	t.Run("decode error", func(t *testing.T) {
		t.Parallel()

		client := &Client{
			models: &fakeModelAPI{generateResp: &genai.GenerateContentResponse{
				Candidates: []*genai.Candidate{{Content: &genai.Content{Parts: []*genai.Part{{Text: "{"}}}}},
			}},
			indexModel:     "index-model",
			embeddingModel: "embedding-model",
			embeddingDim:   2,
			timeout:        time.Second,
			prompts:        testPromptStore(t),
		}

		_, err := client.ExtractMemories(context.Background(), MemoryExtractionInput{RoomID: "room"})
		if err == nil || !strings.Contains(err.Error(), "decode gemini memory candidate") {
			t.Fatalf("ExtractMemories() error = %v", err)
		}
	})

	t.Run("success normalizes result", func(t *testing.T) {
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
		client := &Client{
			models:         fake,
			indexModel:     "index-model",
			embeddingModel: "embedding-model",
			embeddingDim:   2,
			timeout:        time.Second,
			prompts:        testPromptStore(t),
		}

		got, err := client.ExtractMemories(context.Background(), MemoryExtractionInput{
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
	})
}

func TestEmbedDocumentAndQuery(t *testing.T) {
	t.Parallel()

	t.Run("embed document success", func(t *testing.T) {
		t.Parallel()

		fake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
			Embeddings: []*genai.ContentEmbedding{{Values: []float32{3, 4}}},
		}}
		client := &Client{
			models:         fake,
			indexModel:     "index-model",
			embeddingModel: "embedding-model",
			embeddingDim:   2,
			timeout:        time.Second,
			prompts:        testPromptStore(t),
		}

		got, err := client.EmbedDocument(context.Background(), " title ", "body")
		if err != nil {
			t.Fatalf("EmbedDocument() error = %v", err)
		}
		if math.Abs(float64(got[0]-0.6)) > 1e-6 || math.Abs(float64(got[1]-0.8)) > 1e-6 {
			t.Fatalf("EmbedDocument() = %#v", got)
		}
		if fake.embedModel != "embedding-model" {
			t.Fatalf("embed model = %q, want %q", fake.embedModel, "embedding-model")
		}
		if fake.embedConfig == nil || fake.embedConfig.TaskType != "RETRIEVAL_DOCUMENT" || fake.embedConfig.Title != "title" {
			t.Fatalf("embed config = %#v", fake.embedConfig)
		}
	})

	t.Run("embed query success", func(t *testing.T) {
		t.Parallel()

		fake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
			Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 0}}},
		}}
		client := &Client{
			models:         fake,
			indexModel:     "index-model",
			embeddingModel: "embedding-model",
			embeddingDim:   2,
			timeout:        time.Second,
			prompts:        testPromptStore(t),
		}

		got, err := client.EmbedQuery(context.Background(), "hello")
		if err != nil {
			t.Fatalf("EmbedQuery() error = %v", err)
		}
		if !reflect.DeepEqual(got, []float32{1, 0}) {
			t.Fatalf("EmbedQuery() = %#v", got)
		}
		if fake.embedConfig == nil || fake.embedConfig.TaskType != "RETRIEVAL_QUERY" {
			t.Fatalf("embed config = %#v", fake.embedConfig)
		}
	})

	t.Run("embed error paths", func(t *testing.T) {
		t.Parallel()

		client := &Client{
			models:         &fakeModelAPI{embedErr: errors.New("embed failed")},
			indexModel:     "index-model",
			embeddingModel: "embedding-model",
			embeddingDim:   2,
			timeout:        time.Second,
			prompts:        testPromptStore(t),
		}
		if _, err := client.embed(context.Background(), "hello", &genai.EmbedContentConfig{}); err == nil || err.Error() != "gemini embed content: embed failed" {
			t.Fatalf("embed() error = %v", err)
		}

		client.models = &fakeModelAPI{embedResp: &genai.EmbedContentResponse{}}
		if _, err := client.embed(context.Background(), "hello", &genai.EmbedContentConfig{}); err == nil || err.Error() != "gemini embedding was empty" {
			t.Fatalf("embed() empty error = %v", err)
		}

		client.models = &fakeModelAPI{embedResp: &genai.EmbedContentResponse{Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 2, 3}}}}}
		if _, err := client.embed(context.Background(), "hello", &genai.EmbedContentConfig{}); err == nil || !strings.Contains(err.Error(), "gemini embedding dimension mismatch") {
			t.Fatalf("embed() mismatch error = %v", err)
		}
	})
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

func TestNormalizeMemoryCandidates(t *testing.T) {
	t.Parallel()

	got := normalizeMemoryCandidates([]MemoryCandidate{
		{Title: " Preferred Language ", Summary: "답변은 한국어를 선호함", Body: "한국어로 답변받고 싶어함", Tags: []string{" Preference ", "LANGUAGE"}, Importance: 1.2},
		{Title: "preferred language", Summary: "답변은 한국어를 선호함", Body: "한국어로 답변받고 싶어함", Tags: []string{"language"}, Importance: 0.2},
		{Title: "", Summary: "빈 제목은 제거", Body: "skip", Importance: 0.3},
	})
	want := []MemoryCandidate{{
		Title:      "Preferred Language",
		Summary:    "답변은 한국어를 선호함",
		Body:       "한국어로 답변받고 싶어함",
		Tags:       []string{"language", "preference"},
		Importance: 1,
	}}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeMemoryCandidates() = %#v, want %#v", got, want)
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
