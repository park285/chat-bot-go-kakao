package cliproxy

import (
	"io"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func TestGenerateImageEditUsesMultipartImagesEndpoint(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertImageEditMultipartRequest(t, w, r)

		w.Header().Set("Content-Type", "application/json")

		_, _ = io.WriteString(w, `{"created":1,"data":[{"b64_json":"aGVsbG8="}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	got, err := client.GenerateImageEdit(t.Context(), &ImageGenerationRequest{
		Prompt:       "clean up the skin",
		Model:        "gpt-image-2",
		Size:         "1024x1536",
		Quality:      "high",
		Moderation:   "low",
		OutputFormat: "png",
		InputImages: []ImageGenerationInputImage{{
			Data:     []byte("previous-image"),
			MIMEType: imageEditPNGMediaType,
		}},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if string(got.ImageData) != testGeneratedImagePayload || got.MIMEType != imageEditPNGMediaType || got.Model != "gpt-image-2" {
		t.Fatalf("GenerateImageEdit() = %#v, want decoded PNG from gpt-image-2", got)
	}
}

func TestGenerateImageEditRejectsProviderStatusWithoutReadingErrorBody(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, strings.Repeat("private-provider-body", 1024), http.StatusBadRequest)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	_, err := client.GenerateImageEdit(t.Context(), &ImageGenerationRequest{
		Prompt: "clean up the skin",
		Model:  "gpt-image-2",
		InputImages: []ImageGenerationInputImage{{
			Data:     []byte("previous-image"),
			MIMEType: imageEditPNGMediaType,
		}},
	})
	if !IsProviderStatus(err, http.StatusBadRequest) {
		t.Fatalf("GenerateImageEdit() error = %v, want content-free provider status 400", err)
	}

	if strings.Contains(err.Error(), "private-provider-body") {
		t.Fatalf("GenerateImageEdit() leaked provider body: %v", err)
	}
}

func assertImageEditMultipartRequest(t *testing.T, w http.ResponseWriter, r *http.Request) {
	t.Helper()

	if r.URL.Path != "/v1/images/edits" {
		t.Fatalf("path = %q, want /v1/images/edits", r.URL.Path)
	}

	r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
	//nolint:gosec // httptest body는 바로 위 MaxBytesReader로 1MiB 제한된다.
	if err := r.ParseMultipartForm(1 << 20); err != nil {
		t.Fatalf("ParseMultipartForm() error = %v", err)
	}

	assertImageEditFields(t, r)
	assertImageEditFile(t, r)
}

func assertImageEditFields(t *testing.T, r *http.Request) {
	t.Helper()

	for field, want := range map[string]string{
		imageEditFieldModel: "gpt-image-2",
		"prompt":            "clean up the skin",
		"size":              "1024x1536",
		"quality":           "high",
		"moderation":        "low",
		"output_format":     "png",
		"response_format":   "b64_json",
	} {
		if got := r.FormValue(field); got != want {
			t.Fatalf("form %s = %q, want %q", field, got, want)
		}
	}
}

func assertImageEditFile(t *testing.T, r *http.Request) {
	t.Helper()

	file, header, err := r.FormFile("image")
	if err != nil {
		t.Fatalf("FormFile(image) error = %v", err)
	}

	defer func() {
		if closeErr := file.Close(); closeErr != nil {
			t.Errorf("Close(image) error = %v", closeErr)
		}
	}()

	if got := header.Header.Get("Content-Type"); got != imageEditPNGMediaType {
		t.Fatalf("image Content-Type = %q, want %s", got, imageEditPNGMediaType)
	}

	if got := header.Filename; got != "input.png" {
		t.Fatalf("image filename = %q, want input.png", got)
	}

	data, err := io.ReadAll(file)
	if err != nil {
		t.Fatalf("ReadAll(image) error = %v", err)
	}

	if string(data) != "previous-image" {
		t.Fatalf("image data = %q, want previous-image", data)
	}
}
