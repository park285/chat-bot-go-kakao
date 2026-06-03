package gemini

import (
	"context"
	"fmt"
	"io"
	"log/slog"
	"strings"
	"testing"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	testIndexModel = "index-model"
	testDrawPrompt = "draw a train"
	testQuestion   = "question"
	testContent    = "one"
)

type fakeModelAPI struct {
	generateResp *genai.GenerateContentResponse
	generateErr  error
	uploadResp   *genai.File
	uploadErr    error
	backend      genai.Backend

	generateModel   string
	generateContent []*genai.Content
	generateConfig  *genai.GenerateContentConfig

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

func (f *fakeModelAPI) GenerateContent(_ context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	f.recordGenerateCall(model, contents, config)

	result, err := fakeModelResult("generate content", f.generateResp, f.generateErr)
	if err != nil {
		return nil, fmt.Errorf("generate fake model content: %w", err)
	}

	return result, nil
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
		models:        models,
		indexModel:    testIndexModel,
		visionModel:   "vision-model",
		imageGenModel: "image-gen-model",
		timeout:       time.Second,
		prompts:       testPromptStore(t),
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
		models:     &fakeModelAPI{},
		indexModel: testIndexModel,
		timeout:    time.Second,
		prompts:    promptStoreFromYAML(t, promptYAML),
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

	client, err := NewClient(t.Context(), "test-project", "us-central1", " index-model ", " vision-model ", " image-gen-model ", 0, testPromptStore(t), nil)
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

	if client.IndexModel() != testIndexModel {
		t.Fatalf("IndexModel() = %q, want %q", client.IndexModel(), testIndexModel)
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

	if client.timeout != 20*time.Second || client.logger == nil {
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

	client, err := NewClient(t.Context(), "test-project", "us-central1", "index", "vision", "image-gen", time.Second, testPromptStore(t), nil, WithImageModels(imageFake))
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
