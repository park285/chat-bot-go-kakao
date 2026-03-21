package bot

import (
	"net/http"
	"net/http/httptest"
	"testing"
	"time"
)

func TestDownloadImage_ClientTimeout(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		time.Sleep(2 * time.Second)
		w.WriteHeader(http.StatusOK)
	}))
	defer server.Close()

	orig := imageHTTPClient

	imageHTTPClient = &http.Client{Timeout: 50 * time.Millisecond}

	t.Cleanup(func() { imageHTTPClient = orig })

	_, err := downloadImage(t.Context(), server.URL+"/slow.jpg")
	if err == nil {
		t.Fatal("expected timeout error from HTTP client")
	}
}

func TestExtractImageURL(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		msg  *IncomingMessage
		want string
	}{
		{
			name: "nil message",
			msg:  nil,
			want: "",
		},
		{
			name: "text message type 1",
			msg:  &IncomingMessage{Type: "1", Attachment: `{"url":"https://example.com/img.jpg"}`},
			want: "",
		},
		{
			name: "image message type 2 with valid url",
			msg:  &IncomingMessage{Type: "2", Attachment: `{"url":"https://dn-m.talk.kakao.com/img.jpg","w":640,"h":480}`},
			want: "https://dn-m.talk.kakao.com/img.jpg",
		},
		{
			name: "image message empty attachment",
			msg:  &IncomingMessage{Type: "2", Attachment: ""},
			want: "",
		},
		{
			name: "image message invalid json",
			msg:  &IncomingMessage{Type: "2", Attachment: "not-json"},
			want: "",
		},
		{
			name: "image message missing url field",
			msg:  &IncomingMessage{Type: "2", Attachment: `{"w":640}`},
			want: "",
		},
		{
			name: "reply message type 26",
			msg:  &IncomingMessage{Type: "26", Attachment: `{"url":"https://example.com/img.jpg"}`},
			want: "",
		},
		{
			name: "empty type with attachment",
			msg:  &IncomingMessage{Type: "", Attachment: `{"url":"https://example.com/img.jpg"}`},
			want: "",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := extractImageURL(tt.msg)
			if got != tt.want {
				t.Errorf("extractImageURL() = %q, want %q", got, tt.want)
			}
		})
	}
}
