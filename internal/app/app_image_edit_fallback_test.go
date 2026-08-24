package app

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	appTestEditRefusalPrompt = "이 캐릭을 고슴도치 버전으로 만들어줘"
	payloadFieldType         = "type"
)

type editFallbackServerCounts struct {
	edits     atomic.Int32
	responses atomic.Int32
}

func (c *editFallbackServerCounts) assertSingleAttemptPerPath(t *testing.T) {
	t.Helper()

	if edits := c.edits.Load(); edits != 1 {
		t.Fatalf("edits endpoint requests = %d, want exactly 1", edits)
	}

	if responses := c.responses.Load(); responses != 1 {
		t.Fatalf("responses fallback requests = %d, want exactly 1", responses)
	}
}

func newModerationBlockedEditServer(t *testing.T, onResponses http.HandlerFunc) (*httptest.Server, *editFallbackServerCounts) {
	t.Helper()

	counts := &editFallbackServerCounts{}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case "/v1/images/edits":
			counts.edits.Add(1)
			w.Header().Set("Content-Type", "application/json")
			w.WriteHeader(http.StatusBadRequest)

			testutil.WriteResponse(t, w, `{"error":{"message":"private-provider-message","type":"image_generation_user_error","code":"moderation_blocked","moderation_details":{"moderation_stage":"input","categories":["sexual"]}}}`)
		case "/v1/responses":
			counts.responses.Add(1)
			onResponses(w, r)
		default:
			t.Errorf("path = %q, want /v1/images/edits or /v1/responses", r.URL.Path)
		}
	}))

	return server, counts
}

func newModerationBlockedEditClient(serverURL string) *cliproxy.Client {
	return cliproxy.NewClient(serverURL, "proxy-key", appTestImageModel, appTestImageModeration, 0.4, &cliproxy.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})
}

func TestCLIProxyImageCreatorEditRefusalFallsBackToResponsesEdit(t *testing.T) {
	t.Parallel()

	bodyCh := make(chan map[string]any, 1)

	server, counts := newModerationBlockedEditServer(t, func(w http.ResponseWriter, r *http.Request) {
		bodyCh <- decodeJSONRequestBody(t, r)

		writeCLIProxyImageSSE(t, w, appTestImageModel, "aGVsbG8=")
	})
	defer server.Close()

	adapter := newTestCLIProxyImageCreator(newModerationBlockedEditClient(server.URL))

	result, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:            appTestEditRefusalPrompt,
		SystemInstruction: testDrawSafely,
		BaseImage:         draw.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want fallback image data", result)
	}

	counts.assertSingleAttemptPerPath(t)

	select {
	case body := <-bodyCh:
		assertResponsesEditFallbackRequest(t, body)
	default:
		t.Fatal("responses fallback request was not sent")
	}
}

func assertResponsesEditFallbackRequest(t *testing.T, body map[string]any) {
	t.Helper()

	if got := body["model"]; got != appTestImageModel {
		t.Fatalf("fallback model = %#v, want %q", got, appTestImageModel)
	}

	instructions := testutil.AssertType[string](t, "instructions", body["instructions"])

	for _, want := range []string{testDrawSafely, imageGenerationVisibleTextContract()} {
		if !strings.Contains(instructions, want) {
			t.Fatalf("fallback instructions = %q, want substring %q", instructions, want)
		}
	}

	tool := singleObjectFromArray(t, body["tools"], "tools", "single image_generation tool")

	for field, want := range map[string]any{
		payloadFieldType: "image_generation",
		"action":         "edit",
		"moderation":     appTestImageModeration,
	} {
		if got := tool[field]; got != want {
			t.Fatalf("fallback tool %s = %#v, want %#v", field, got, want)
		}
	}

	assertResponsesEditFallbackContent(t, body)
}

func assertResponsesEditFallbackContent(t *testing.T, body map[string]any) {
	t.Helper()

	input := singleObjectFromArray(t, body["input"], "input", "single user message")

	content, ok := input["content"].([]any)
	if !ok || len(content) != 2 {
		t.Fatalf("fallback content = %#v, want prompt text and input_image", input["content"])
	}

	text := testutil.AssertType[map[string]any](t, "text", content[0])

	prompt := testutil.AssertType[string](t, "prompt", text["text"])

	if !strings.HasPrefix(prompt, "Apply this edit to the provided input image:") || !strings.Contains(prompt, appTestEditRefusalPrompt) {
		t.Fatalf("fallback prompt = %q, want apply-edit prefix with user request", prompt)
	}

	if strings.Contains(prompt, testDrawSafely) {
		t.Fatalf("fallback prompt = %q, want no prompt-preparation system instruction", prompt)
	}

	image := testutil.AssertType[map[string]any](t, "image", content[1])

	imageURL := testutil.AssertType[string](t, "imageURL", image["image_url"])

	if image[payloadFieldType] != "input_image" || !strings.HasPrefix(imageURL, "data:image/png;base64,") {
		t.Fatalf("fallback image item = %#v, want base64 input_image", image)
	}
}

func TestCLIProxyImageCreatorEditRefusalFallbackFailureKeepsRefusal(t *testing.T) {
	t.Parallel()

	server, counts := newModerationBlockedEditServer(t, func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, `{"error":{"message":"private-provider-message"}}`, http.StatusInternalServerError)
	})
	defer server.Close()

	adapter := newTestCLIProxyImageCreator(newModerationBlockedEditClient(server.URL))

	_, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:            appTestEditRefusalPrompt,
		SystemInstruction: testDrawSafely,
		BaseImage:         draw.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if !errors.Is(err, draw.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImageEdit() error = %v, want terminal draw.ErrImageGenerationRefused", err)
	}

	if strings.Contains(err.Error(), "private-provider-message") {
		t.Fatalf("GenerateImageEdit() leaked provider message: %v", err)
	}

	counts.assertSingleAttemptPerPath(t)
}

func TestCLIProxyImageCreatorEditFallbackFailuresDoNotOpenSharedBreaker(t *testing.T) {
	t.Parallel()

	server, counts := newModerationBlockedEditServer(t, func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, `{"error":{"message":"fallback failed"}}`, http.StatusInternalServerError)
	})
	defer server.Close()

	client := cliproxy.NewClient(server.URL, "proxy-key", appTestImageModel, appTestImageModeration, 0.4, &cliproxy.ClientOptions{
		Timeout:             time.Second,
		BreakerEnabled:      true,
		BreakerFailureCount: 1,
	})
	adapter := newTestCLIProxyImageCreator(client)

	for range 2 {
		_, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
			Prompt:            appTestEditRefusalPrompt,
			SystemInstruction: testDrawSafely,
			BaseImage:         draw.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
		})
		if !errors.Is(err, draw.ErrImageGenerationRefused) {
			t.Fatalf("GenerateImageEdit() error = %v, want refusal on every attempt", err)
		}
	}

	if edits := counts.edits.Load(); edits != 2 {
		t.Fatalf("edits endpoint requests = %d, want 2 (breaker must stay closed)", edits)
	}

	if responses := counts.responses.Load(); responses != 2 {
		t.Fatalf("responses fallback requests = %d, want 2 (breaker must stay closed)", responses)
	}
}
