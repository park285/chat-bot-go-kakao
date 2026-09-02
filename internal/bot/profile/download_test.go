package profile

import (
	"bytes"
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type nilResponseRoundTripper struct{}

func (nilResponseRoundTripper) RoundTrip(*http.Request) (*http.Response, error) {
	return nil, nil //nolint:nilnil // 잘못 구현된 RoundTripper의 nil response 경계를 재현한다.
}

func TestDownloadMediaWithClientRejectsNilResponse(t *testing.T) {
	t.Parallel()

	client := &http.Client{Transport: nilResponseRoundTripper{}}

	_, err := image.DownloadMediaWithClient(t.Context(), "https://example.com/profile.jpg", client, MediaContentType)
	if err == nil {
		t.Fatal("DownloadMediaWithClient() error = nil, want missing response error")
	}
}

func TestDownloadMediaWithClientAcceptsVideoMP4(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", contentTypeVideoMP4)

		testutil.WriteResponse(t, w, "mp4-profile-media")
	}))

	defer server.Close()

	result, err := image.DownloadMediaWithClient(t.Context(), server.URL+"/profile.mp4", server.Client(), MediaContentType)
	if err != nil {
		t.Fatalf("DownloadMediaWithClient() error = %v", err)
	}

	if result.MIMEType != contentTypeVideoMP4 {
		t.Fatalf("MIMEType = %q, want video/mp4", result.MIMEType)
	}

	if string(result.Data) != "mp4-profile-media" {
		t.Fatalf("Data = %q, want mp4-profile-media", result.Data)
	}
}

func TestDownloadMediaWithClientSniffsOctetStreamMP4(t *testing.T) {
	t.Parallel()

	mp4 := []byte{0x00, 0x00, 0x00, 0x18, 'f', 't', 'y', 'p', 'm', 'p', '4', '2'}
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/octet-stream")

		if _, err := w.Write(mp4); err != nil {
			t.Errorf("Write() error = %v", err)
		}
	}))

	defer server.Close()

	result, err := image.DownloadMediaWithClient(t.Context(), server.URL+"/profile.bin", server.Client(), MediaContentType)
	if err != nil {
		t.Fatalf("DownloadMediaWithClient() error = %v", err)
	}

	if result.MIMEType != contentTypeVideoMP4 {
		t.Fatalf("MIMEType = %q, want video/mp4", result.MIMEType)
	}

	if !bytes.Equal(result.Data, mp4) {
		t.Fatalf("Data = %q, want mp4 bytes", string(result.Data))
	}
}

func TestDownloadMediaWithClientRejectsUnknownOctetStream(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/octet-stream")

		testutil.WriteResponse(t, w, "not-profile-media")
	}))

	defer server.Close()

	_, err := image.DownloadMediaWithClient(t.Context(), server.URL+"/profile.bin", server.Client(), MediaContentType)
	if !errors.Is(err, image.ErrImageDownloadContentType) {
		t.Fatalf("DownloadMediaWithClient() error = %v, want content type error", err)
	}
}

func TestDownloadMediaWithClientRejectsHTML(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "text/html")

		testutil.WriteResponse(t, w, "<html></html>")
	}))

	defer server.Close()

	_, err := image.DownloadMediaWithClient(t.Context(), server.URL+"/profile.html", server.Client(), MediaContentType)
	if !errors.Is(err, image.ErrImageDownloadContentType) {
		t.Fatalf("DownloadMediaWithClient() error = %v, want content type error", err)
	}
}
