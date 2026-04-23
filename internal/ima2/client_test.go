package ima2

import (
	"context"
	"encoding/base64"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/stretchr/testify/require"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func TestClientGenerateImageSuccess(t *testing.T) {
	t.Parallel()

	server := newIMA2GenerateServer(t, func(t *testing.T, r *http.Request, body map[string]any) {
		t.Helper()

		require.Equal(t, http.MethodPost, r.Method)
		require.Equal(t, "/api/generate", r.URL.Path)
		require.Equal(t, "application/json", r.Header.Get("Content-Type"))
		require.Equal(t, "chat-bot-go-kakao", r.Header.Get("X-Ima2-Client"))
		require.Equal(t, "draw a blue robot", body["prompt"])
		require.Equal(t, "high", body["quality"])
		require.Equal(t, "1024x1024", body["size"])
		require.Equal(t, "png", body["format"])
		require.Equal(t, "oauth", body["provider"])
		require.Equal(t, "force", body["grounding"])

		if got := body["n"]; got != float64(1) {
			t.Fatalf("n = %#v, want 1", got)
		}
	}, `{"image":"data:image/png;base64,`+tinyPNGBase64+`","elapsed":"1.0","filename":"out.png"}`, http.StatusOK)
	defer server.Close()

	client := NewClient(Config{ServerURL: server.URL})

	got, err := client.GenerateImage(t.Context(), "draw a blue robot")
	require.NoError(t, err)
	require.NotNil(t, got)
	require.Equal(t, "image/png", got.MIMEType)
	require.Equal(t, decodeBase64(t, tinyPNGBase64), got.ImageData)
}

func TestClientGenerateImageUsesFirstImagesArrayItem(t *testing.T) {
	t.Parallel()

	server := newIMA2GenerateServer(t, nil, `{"images":[{"image":"data:image/png;base64,`+tinyPNGBase64+`","filename":"out.png"}]}`, http.StatusOK)
	defer server.Close()

	client := NewClient(Config{ServerURL: server.URL})

	got, err := client.GenerateImage(t.Context(), "draw a blue robot")
	require.NoError(t, err)
	require.Equal(t, "image/png", got.MIMEType)
	require.Equal(t, decodeBase64(t, tinyPNGBase64), got.ImageData)
}

func TestClientGenerateImageMissingServerURL(t *testing.T) {
	t.Parallel()

	client := NewClient(Config{})

	got, err := client.GenerateImage(t.Context(), "draw a blue robot")
	require.Nil(t, got)
	require.EqualError(t, err, "ima2 server URL not configured")
}

func TestClientGenerateImageServerError(t *testing.T) {
	t.Parallel()

	server := newIMA2GenerateServer(t, nil, `{"error":"Content generation refused after retries","code":"SAFETY_REFUSAL","status":422}`, http.StatusUnprocessableEntity)
	defer server.Close()

	client := NewClient(Config{ServerURL: server.URL})

	got, err := client.GenerateImage(t.Context(), "draw a blue robot")
	require.Nil(t, got)
	require.EqualError(t, err, "ima2 generate failed: status 422 SAFETY_REFUSAL: Content generation refused after retries")
	require.ErrorIs(t, err, ErrSafetyRefusal)
}

func TestClientGenerateImageRejectsTooLargeResponse(t *testing.T) {
	t.Parallel()

	server := newIMA2GenerateServer(t, nil, `{"image":"data:image/png;base64,`+tinyPNGBase64+`"}`, http.StatusOK)
	defer server.Close()

	client := NewClient(Config{ServerURL: server.URL, MaxResponseBytes: 16})

	got, err := client.GenerateImage(t.Context(), "draw a blue robot")
	require.Nil(t, got)
	require.ErrorContains(t, err, "ima2 response exceeds 16 bytes")
}

func TestClientGenerateImageRejectsEmptyImage(t *testing.T) {
	t.Parallel()

	server := newIMA2GenerateServer(t, nil, `{"image":""}`, http.StatusOK)
	defer server.Close()

	client := NewClient(Config{ServerURL: server.URL})

	got, err := client.GenerateImage(t.Context(), "draw a blue robot")
	require.Nil(t, got)
	require.ErrorContains(t, err, "ima2 response did not include an image")
}

func TestClientGenerateImageRejectsNonImageDataURL(t *testing.T) {
	t.Parallel()

	server := newIMA2GenerateServer(t, nil, `{"image":"data:text/plain;base64,bm90LWFuLWltYWdl"}`, http.StatusOK)
	defer server.Close()

	client := NewClient(Config{ServerURL: server.URL})

	got, err := client.GenerateImage(t.Context(), "draw a blue robot")
	require.Nil(t, got)
	require.ErrorContains(t, err, "ima2 generated output is not an image: text/plain")
}

func TestClientGenerateImageContextDeadline(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		time.Sleep(5 * time.Second)
	}))
	defer server.Close()

	client := NewClient(Config{ServerURL: server.URL})

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	got, err := client.GenerateImage(ctx, "draw a blue robot")
	require.Nil(t, got)
	require.Error(t, err)
	require.ErrorIs(t, err, context.DeadlineExceeded)
}

func newIMA2GenerateServer(
	t *testing.T,
	check func(t *testing.T, r *http.Request, body map[string]any),
	responseBody string,
	status int,
) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		var body map[string]any
		if err := jsonx.NewDecoder(r.Body).Decode(&body); err != nil {
			t.Fatalf("Decode(request body) error = %v", err)
		}

		if check != nil {
			check(t, r, body)
		}

		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(status)

		_, err := w.Write([]byte(responseBody))
		if err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}
	}))
}

func decodeBase64(t *testing.T, value string) []byte {
	t.Helper()

	data, err := base64.StdEncoding.DecodeString(value)
	require.NoError(t, err)

	return data
}

const tinyPNGBase64 = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+a7W0AAAAASUVORK5CYII="
