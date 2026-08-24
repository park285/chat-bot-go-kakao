package app

import (
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const imageAPIGroundingTestResponse = `{"id":"resp-ground","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"visual reference"}},{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{\"visual_facts\":[\"grounded violet face\"],\"uncertainties\":[]}","annotations":[]}]}]}`

type imagesAPIBackendRecorder struct {
	t                 *testing.T
	imageStatus       int
	quality           string
	groundingRequests atomic.Int32
	imageRequests     atomic.Int32
}

func (s *imagesAPIBackendRecorder) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	s.t.Helper()

	switch r.URL.Path {
	case "/v1/responses":
		s.handleGrounding(w, r)
	case "/v1/images/generations":
		s.handleGeneration(w, r)
	default:
		s.t.Fatalf("path = %q, want configured backend endpoints", r.URL.Path)
	}
}

func (s *imagesAPIBackendRecorder) handleGrounding(w http.ResponseWriter, r *http.Request) {
	s.t.Helper()

	s.groundingRequests.Add(1)

	body := decodeJSONRequestBody(s.t, r)
	if !isImageGroundingRequest(body) {
		s.t.Fatalf("responses request = %#v, want grounding only", body)
	}

	if got := body["model"]; got != config.DefaultImageAPIGroundingModel {
		http.Error(w, `{"error":{"code":"internal_server_error"}}`, http.StatusBadGateway)

		return
	}

	w.Header().Set("Content-Type", "application/json")

	if _, err := io.WriteString(w, imageAPIGroundingTestResponse); err != nil {
		s.t.Errorf("WriteString() error = %v", err)
	}
}

func (s *imagesAPIBackendRecorder) handleGeneration(w http.ResponseWriter, r *http.Request) {
	s.t.Helper()

	s.imageRequests.Add(1)

	body := decodeJSONRequestBody(s.t, r)
	assertImagesAPIGenerationRequest(s.t, body, s.quality)

	if s.imageStatus != http.StatusOK {
		http.Error(w, `{"error":{"code":"internal_server_error"}}`, s.imageStatus)

		return
	}

	w.Header().Set("Content-Type", "application/json")

	if _, err := io.WriteString(w, `{"created":1,"data":[{"b64_json":"aGVsbG8="}]}`); err != nil {
		s.t.Errorf("WriteString() error = %v", err)
	}
}

func assertImagesAPIGenerationRequest(t *testing.T, body map[string]any, quality string) {
	t.Helper()

	for field, want := range map[string]any{
		"model":         config.DefaultImageAPIModel,
		"n":             float64(1),
		"size":          appTestImageSize,
		"quality":       quality,
		"moderation":    appTestImageModeration,
		"output_format": "png",
	} {
		if got := body[field]; got != want {
			t.Fatalf("%s = %#v, want %#v", field, got, want)
		}
	}

	prompt := testutil.AssertType[string](t, "prompt", body["prompt"])

	for _, want := range []string{"blue cube", "draw safely", "grounded violet face", imageGenerationVisibleTextContract(), imageGroundingTrustBoundaryInstruction()} {
		if !strings.Contains(prompt, want) {
			t.Fatalf("prompt = %q, want substring %q", prompt, want)
		}
	}

	for _, unwanted := range []string{"Use the image_generation tool"} {
		if strings.Contains(prompt, unwanted) {
			t.Fatalf("prompt = %q, unwanted substring %q", prompt, unwanted)
		}
	}
}

func TestBuildImageRuntime_UsesImagesAPIBackend(t *testing.T) {
	t.Parallel()

	recorder := &imagesAPIBackendRecorder{t: t, imageStatus: http.StatusOK, quality: "medium"}
	server := httptest.NewServer(recorder)

	defer server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(server.URL)

	cfg.ImageGenerationBackend = config.ImageGenerationBackendImagesAPI
	cfg.ImageAPIGroundingModel = config.DefaultImageAPIGroundingModel
	cfg.ImageAPIModel = config.DefaultImageAPIModel
	cfg.ImageGenerationQuality = "medium"

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("ImageCreator.GenerateImage() = %#v, want decoded Images API PNG", result)
	}

	if got := recorder.imageRequests.Load(); got != 1 {
		t.Fatalf("Images API requests = %d, want 1", got)
	}

	if got := recorder.groundingRequests.Load(); got != 1 {
		t.Fatalf("grounding requests = %d, want 1 through API-key Responses", got)
	}
}

func TestImagesAPIBackendDoesNotFallbackToResponsesGeneration(t *testing.T) {
	t.Parallel()

	recorder := &imagesAPIBackendRecorder{t: t, imageStatus: http.StatusBadGateway, quality: appTestImageQuality}
	server := httptest.NewServer(recorder)

	defer server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(server.URL)

	cfg.ImageGenerationBackend = config.ImageGenerationBackendImagesAPI
	cfg.ImageAPIGroundingModel = config.DefaultImageAPIGroundingModel
	cfg.ImageAPIModel = config.DefaultImageAPIModel

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	_, err = runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err == nil {
		t.Fatal("ImageCreator.GenerateImage() error = nil, want Images API failure")
	}

	if got := recorder.groundingRequests.Load(); got != 1 {
		t.Fatalf("grounding requests = %d, want 1 through API-key Responses", got)
	}

	if got := recorder.imageRequests.Load(); got != 1 {
		t.Fatalf("Images API requests = %d, want 1 without fallback", got)
	}
}
