package gemini

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

type contextErrorModelAPI struct {
	fakeModelAPI

	err error
}

func (f *contextErrorModelAPI) GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	f.recordGenerateCall(model, contents, config)

	if ctx.Err() == nil {
		return nil, errors.New("context should be expired")
	}

	return nil, f.err
}

func assertVisionSystemInstruction(t *testing.T, fake *fakeModelAPI, wantParts []string) {
	t.Helper()

	if fake.generateConfig == nil || fake.generateConfig.SystemInstruction == nil {
		t.Fatalf("generate config = %#v", fake.generateConfig)
	}

	instruction := fake.generateConfig.SystemInstruction
	if len(instruction.Parts) != len(wantParts) {
		t.Fatalf("system instruction parts len = %d, want %d", len(instruction.Parts), len(wantParts))
	}

	for i, want := range wantParts {
		if instruction.Parts[i] == nil || instruction.Parts[i].Text != want {
			t.Fatalf("system instruction part[%d] = %#v, want %q", i, instruction.Parts[i], want)
		}
	}
}

func assertVisionGoogleSearchEnabled(t *testing.T, fake *fakeModelAPI) {
	t.Helper()

	if fake.generateConfig == nil {
		t.Fatal("generate config is nil")
	}

	tools := fake.generateConfig.Tools
	if len(tools) != 1 || tools[0] == nil || tools[0].GoogleSearch == nil {
		t.Fatalf("tools = %#v, want single GoogleSearch tool", tools)
	}
}

func assertVisionThinkingLevel(t *testing.T, fake *fakeModelAPI, want genai.ThinkingLevel) {
	t.Helper()

	if fake.generateConfig == nil || fake.generateConfig.ThinkingConfig == nil {
		t.Fatal("ThinkingConfig is nil")
	}

	if got := fake.generateConfig.ThinkingConfig.ThinkingLevel; got != want {
		t.Fatalf("ThinkingLevel = %q, want %q", got, want)
	}
}

func assertVisionLastUserContent(t *testing.T, fake *fakeModelAPI, wantText, wantMIMEType string) {
	t.Helper()

	if len(fake.generateContent) != 3 {
		t.Fatalf("generate contents len = %d, want %d", len(fake.generateContent), 3)
	}

	last := fake.generateContent[len(fake.generateContent)-1]
	if last == nil || last.Role != messageRoleUser {
		t.Fatalf("last content = %#v", last)
	}

	if len(last.Parts) != 2 {
		t.Fatalf("last content parts len = %d, want %d", len(last.Parts), 2)
	}

	if last.Parts[0] == nil || last.Parts[0].Text != wantText {
		t.Fatalf("last text part = %#v", last.Parts[0])
	}

	if last.Parts[1] == nil {
		t.Fatalf("last image part = %#v", last.Parts[1])
	}

	if last.Parts[1].InlineData != nil {
		if last.Parts[1].InlineData.MIMEType != wantMIMEType {
			t.Fatalf("inline data mime type = %q, want %q", last.Parts[1].InlineData.MIMEType, wantMIMEType)
		}

		return
	}

	if last.Parts[1].FileData == nil {
		t.Fatalf("last image part = %#v", last.Parts[1])
	}

	if last.Parts[1].FileData.MIMEType != wantMIMEType {
		t.Fatalf("file data mime type = %q, want %q", last.Parts[1].FileData.MIMEType, wantMIMEType)
	}
}

func TestCompleteWithImageSuccess(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{backend: genai.BackendGeminiAPI, uploadResp: &genai.File{URI: "files/vision-image", MIMEType: mimeImagePNG}, generateResp: &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{Parts: []*genai.Part{{Text: "vision answer"}}},
		}},
	}}
	client := testClient(t, fake)

	messages := []cliproxy.Message{
		{Role: "system", Content: "system prompt"},
		{Role: messageRoleUser, Content: "first user"},
		{Role: "assistant", Content: "assistant reply"},
		{Role: messageRoleUser, Content: "describe this image"},
	}
	imageData := []byte("png-bytes")

	got, err := client.CompleteWithImage(t.Context(), cliproxy.ImageCompletionRequest{
		Messages:  messages,
		ImageData: imageData,
		MIMEType:  mimeImagePNG,
	})
	if err != nil {
		t.Fatalf("CompleteWithImage() error = %v", err)
	}

	if got != "vision answer" {
		t.Fatalf("CompleteWithImage() = %q, want %q", got, "vision answer")
	}

	if fake.generateModel != "vision-model" {
		t.Fatalf("generate model = %q, want %q", fake.generateModel, "vision-model")
	}

	assertVisionSystemInstruction(t, fake, []string{"system prompt"})
	assertVisionLastUserContent(t, fake, "describe this image", mimeImagePNG)
	assertVisionGoogleSearchEnabled(t, fake)
	assertVisionThinkingLevel(t, fake, genai.ThinkingLevelLow)

	if got := string(fake.uploadData); got != string(imageData) {
		t.Fatalf("uploaded image data = %q, want %q", got, string(imageData))
	}

	if fake.uploadConfig == nil || fake.uploadConfig.MIMEType != mimeImagePNG {
		t.Fatalf("upload config = %#v", fake.uploadConfig)
	}
}

func TestCompleteWithImageMultipleSystemMessages(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{backend: genai.BackendVertexAI, generateResp: &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{Parts: []*genai.Part{{Text: "vision answer"}}},
		}},
	}}
	client := testClient(t, fake)

	_, err := client.CompleteWithImage(t.Context(), cliproxy.ImageCompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: "system one"},
			{Role: "system", Content: "system two"},
			{Role: messageRoleUser, Content: testQuestion},
		},
		ImageData: []byte("image"),
		MIMEType:  mimeImageJPEG,
	})
	if err != nil {
		t.Fatalf("CompleteWithImage() error = %v", err)
	}

	instruction := fake.generateConfig.SystemInstruction
	if instruction == nil || len(instruction.Parts) != 2 {
		t.Fatalf("system instruction = %#v", instruction)
	}
}

func TestCompleteWithImageGenerateError(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{backend: genai.BackendVertexAI, generateErr: errors.New("generate failed")})

	_, err := client.CompleteWithImage(t.Context(), cliproxy.ImageCompletionRequest{
		Messages:  []cliproxy.Message{{Role: messageRoleUser, Content: testQuestion}},
		ImageData: []byte("image"),
		MIMEType:  mimeImagePNG,
	})
	if err == nil || !strings.Contains(err.Error(), "gemini vision generate") {
		t.Fatalf("CompleteWithImage() error = %v", err)
	}
}

func TestCompleteWithImageDeadlineExceededWrapsContextError(t *testing.T) {
	t.Parallel()

	fake := &contextErrorModelAPI{
		fakeModelAPI: fakeModelAPI{backend: genai.BackendVertexAI},
		err:          genai.APIError{Code: 499, Message: "The operation was canceled."},
	}
	client := testClient(t, fake)

	ctx, cancel := context.WithTimeout(t.Context(), time.Nanosecond)
	defer cancel()

	<-ctx.Done()

	_, err := client.CompleteWithImage(ctx, cliproxy.ImageCompletionRequest{
		Messages:  []cliproxy.Message{{Role: messageRoleUser, Content: testQuestion}},
		ImageData: []byte("image"),
		MIMEType:  mimeImagePNG,
	})
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("CompleteWithImage() error = %v, want errors.Is context.DeadlineExceeded", err)
	}
}

func TestCompleteWithImageEmptyResponse(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{backend: genai.BackendVertexAI, generateResp: &genai.GenerateContentResponse{}})

	_, err := client.CompleteWithImage(t.Context(), cliproxy.ImageCompletionRequest{
		Messages:  []cliproxy.Message{{Role: messageRoleUser, Content: testQuestion}},
		ImageData: []byte("image"),
		MIMEType:  mimeImagePNG,
	})
	if err == nil || !strings.Contains(err.Error(), "empty") {
		t.Fatalf("CompleteWithImage() error = %v", err)
	}
}

func TestCompleteWithImageVisionModelEmpty(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{backend: genai.BackendVertexAI})

	client.visionModel = ""

	_, err := client.CompleteWithImage(t.Context(), cliproxy.ImageCompletionRequest{
		Messages:  []cliproxy.Message{{Role: messageRoleUser, Content: testQuestion}},
		ImageData: []byte("image"),
		MIMEType:  mimeImagePNG,
	})
	if err == nil || !strings.Contains(err.Error(), "vision model not configured") {
		t.Fatalf("CompleteWithImage() error = %v", err)
	}
}
