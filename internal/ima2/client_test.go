package ima2

import (
	"context"
	"encoding/base64"
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"
)

const testPNGBase64 = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+a7W0AAAAASUVORK5CYII="

func TestClientGenerateImageUsesDirectGroundedContract(t *testing.T) {
	t.Parallel()

	server := newTestServer(t, func(t *testing.T, r *http.Request, body map[string]any) {
		t.Helper()

		if r.URL.Path != "/api/generate" {
			t.Fatalf("path = %q, want /api/generate", r.URL.Path)
		}

		for field, want := range map[string]any{
			"prompt":     "draw a blue robot",
			"quality":    "high",
			"size":       "1024x1536",
			"format":     "png",
			"provider":   "oauth",
			"grounding":  "force",
			"moderation": "low",
			"mode":       "direct",
			"n":          float64(1),
		} {
			if got := body[field]; got != want {
				t.Fatalf("%s = %#v, want %#v", field, got, want)
			}
		}
	}, http.StatusOK, `{"image":"data:image/png;base64,`+testPNGBase64+`"}`)
	defer server.Close()

	result, err := NewClient(Config{ServerURL: server.URL}).GenerateImage(t.Context(), "draw a blue robot")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != "image/png" {
		t.Fatalf("GenerateImage() result = %#v, want PNG", result)
	}
}

func TestClientEditImageUsesDirectContract(t *testing.T) {
	t.Parallel()

	server := newTestServer(t, func(t *testing.T, r *http.Request, body map[string]any) {
		t.Helper()

		if r.URL.Path != "/api/edit" {
			t.Fatalf("path = %q, want /api/edit", r.URL.Path)
		}

		for field, want := range map[string]any{
			"prompt":     "add more plushies",
			"quality":    "high",
			"size":       "1536x1024",
			"format":     "png",
			"provider":   "oauth",
			"action":     "edit",
			"moderation": "low",
			"mode":       "direct",
		} {
			if got := body[field]; got != want {
				t.Fatalf("%s = %#v, want %#v", field, got, want)
			}
		}

		image, ok := body["image"].(string)
		if !ok || image != "data:image/jpeg;base64,"+base64.StdEncoding.EncodeToString([]byte("base-image")) {
			t.Fatalf("image = %#v, want encoded JPEG data URL", body["image"])
		}
	}, http.StatusOK, `{"image":"data:image/png;base64,`+testPNGBase64+`"}`)
	defer server.Close()

	result, err := NewClient(Config{ServerURL: server.URL, ImageSize: "1536x1024"}).EditImage(t.Context(), EditRequest{
		Prompt:    "add more plushies",
		ImageData: []byte("base-image"),
		MIMEType:  "image/jpeg",
	})
	if err != nil {
		t.Fatalf("EditImage() error = %v", err)
	}

	if result == nil || result.MIMEType != "image/png" {
		t.Fatalf("EditImage() result = %#v, want PNG", result)
	}
}

func TestClientMapsSafetyRefusalAndHonorsDeadline(t *testing.T) {
	t.Run("safety refusal", func(t *testing.T) {
		server := newTestServer(t, nil, http.StatusUnprocessableEntity, `{"error":"refused","code":"SAFETY_REFUSAL"}`)
		defer server.Close()

		_, err := NewClient(Config{ServerURL: server.URL}).GenerateImage(t.Context(), "blocked")
		if !errors.Is(err, ErrSafetyRefusal) {
			t.Fatalf("GenerateImage() error = %v, want ErrSafetyRefusal", err)
		}
	})

	t.Run("deadline", func(t *testing.T) {
		server := httptest.NewServer(http.HandlerFunc(func(http.ResponseWriter, *http.Request) {
			time.Sleep(200 * time.Millisecond)
		}))
		defer server.Close()

		ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)
		defer cancel()

		_, err := NewClient(Config{ServerURL: server.URL}).GenerateImage(ctx, "slow")
		if err == nil || !strings.Contains(err.Error(), context.DeadlineExceeded.Error()) {
			t.Fatalf("GenerateImage() error = %v, want deadline exceeded", err)
		}
	})
}

func TestClientBoundsResponsesAndRedactsProviderErrors(t *testing.T) {
	t.Run("response limit", func(t *testing.T) {
		server := newTestServer(t, nil, http.StatusOK, `{"image":"data:image/png;base64,`+testPNGBase64+`"}`)
		defer server.Close()

		_, err := NewClient(Config{ServerURL: server.URL, MaxResponseBytes: 16}).GenerateImage(t.Context(), "large")
		if err == nil || !strings.Contains(err.Error(), "response exceeds 16 bytes") {
			t.Fatalf("GenerateImage() error = %v, want bounded response failure", err)
		}
	})

	t.Run("declared image content validation", func(t *testing.T) {
		server := newTestServer(t, nil, http.StatusOK, `{"image":"data:image/png;base64,bm90LWFuLWltYWdl"}`)
		defer server.Close()

		_, err := NewClient(Config{ServerURL: server.URL}).GenerateImage(t.Context(), "invalid image")
		if err == nil || !strings.Contains(err.Error(), "generated output is not an image") {
			t.Fatalf("GenerateImage() error = %v, want content validation failure", err)
		}
	})

	t.Run("provider error redaction", func(t *testing.T) {
		server := newTestServer(t, nil, http.StatusBadGateway, `{"error":"private-provider-detail","code":"UPSTREAM_FAILURE"}`)
		defer server.Close()

		_, err := NewClient(Config{ServerURL: server.URL}).GenerateImage(t.Context(), "failed")
		if err == nil {
			t.Fatal("GenerateImage() error = nil, want provider status failure")
		}

		if strings.Contains(err.Error(), "private-provider-detail") {
			t.Fatalf("GenerateImage() leaked provider body: %v", err)
		}
	})
}

func newTestServer(
	t *testing.T,
	check func(*testing.T, *http.Request, map[string]any),
	status int,
	response string,
) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		var body map[string]any

		if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
			t.Fatalf("Decode(request) error = %v", err)
		}

		if check != nil {
			check(t, r, body)
		}

		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(status)

		_, _ = w.Write([]byte(response))
	}))
}
