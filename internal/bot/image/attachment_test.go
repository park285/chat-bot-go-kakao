package image

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"
)

type imageURLValidationCase struct {
	name    string
	rawURL  string
	wantErr error
}

func imageURLValidationCases() []imageURLValidationCase {
	return []imageURLValidationCase{
		{
			name:    "https + allowed host",
			rawURL:  "https://dn-m.talk.kakao.com/img.jpg",
			wantErr: nil,
		},
		{
			name:    "https + second allowed host",
			rawURL:  "https://dn.talk.kakao.com/path/photo.png",
			wantErr: nil,
		},
		{
			name:    "https + mud-kage host",
			rawURL:  "https://mud-kage.kakao.com/thumb.jpg",
			wantErr: nil,
		},
		{
			name:    "http scheme rejected",
			rawURL:  "http://dn-m.talk.kakao.com/img.jpg",
			wantErr: ErrImageDownloadNotHTTPS,
		},
		{
			name:    "ftp scheme rejected",
			rawURL:  "ftp://dn-m.talk.kakao.com/img.jpg",
			wantErr: ErrImageDownloadNotHTTPS,
		},
		{
			name:    "empty scheme rejected",
			rawURL:  "//dn-m.talk.kakao.com/img.jpg",
			wantErr: ErrImageDownloadNotHTTPS,
		},
		{
			name:    "https + kakaocdn host",
			rawURL:  "https://talk.kakaocdn.net/dna/path/img.jpg?credential=abc",
			wantErr: nil,
		},
		{
			name:    "subdomain of allowed suffix accepted",
			rawURL:  "https://sub.dn-m.talk.kakao.com/img.jpg",
			wantErr: nil,
		},
		{
			name:    "unknown host rejected",
			rawURL:  "https://evil.example.com/img.jpg",
			wantErr: ErrImageDownloadHostDenied,
		},
		{
			name:    "localhost rejected",
			rawURL:  "https://127.0.0.1/secret",
			wantErr: ErrImageDownloadHostDenied,
		},
		{
			name:    "suffix spoof rejected",
			rawURL:  "https://evil-kakao.com/img.jpg",
			wantErr: ErrImageDownloadHostDenied,
		},
	}
}

func assertValidateImageDownloadURL(t *testing.T, tc imageURLValidationCase) {
	t.Helper()

	_, err := ValidateImageDownloadURL(tc.rawURL)

	if tc.wantErr == nil {
		if err != nil {
			t.Fatalf("ValidateImageDownloadURL(%q) unexpected error: %v", tc.rawURL, err)
		}

		return
	}

	if err == nil {
		t.Fatalf("ValidateImageDownloadURL(%q) expected error wrapping %v, got nil", tc.rawURL, tc.wantErr)
	}

	if !errors.Is(err, tc.wantErr) {
		t.Errorf("ValidateImageDownloadURL(%q) error = %v, want %v", tc.rawURL, err, tc.wantErr)
	}
}

func writeResponseBody(t *testing.T, w http.ResponseWriter, body []byte) {
	t.Helper()

	if _, err := w.Write(body); err != nil {
		t.Fatalf("Write() error = %v", err)
	}
}

func TestDownloadImage_ClientTimeout(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		time.Sleep(2 * time.Second)
		w.WriteHeader(http.StatusOK)
	}))
	defer server.Close()

	_, err := DownloadImageWithClient(t.Context(), server.URL+"/slow.jpg", &http.Client{Timeout: 50 * time.Millisecond})
	if err == nil {
		t.Fatal("expected timeout error from HTTP client")
	}
}

func TestExtractImageURL(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name       string
		msgType    string
		attachment string
		want       string
	}{
		{
			name:       "text message type 1",
			msgType:    "1",
			attachment: `{"url":"https://example.com/img.jpg"}`,
			want:       "",
		},
		{
			name:       "image message type 2 with valid url",
			msgType:    "2",
			attachment: `{"url":"https://dn-m.talk.kakao.com/img.jpg","w":640,"h":480}`,
			want:       "https://dn-m.talk.kakao.com/img.jpg",
		},
		{
			name:       "image message empty attachment",
			msgType:    "2",
			attachment: "",
			want:       "",
		},
		{
			name:       "image message invalid json",
			msgType:    "2",
			attachment: "not-json",
			want:       "",
		},
		{
			name:       "image message missing url field",
			msgType:    "2",
			attachment: `{"w":640}`,
			want:       "",
		},
		{
			name:       "reply message type 26",
			msgType:    "26",
			attachment: `{"url":"https://example.com/img.jpg"}`,
			want:       "",
		},
		{
			name:       "empty type with attachment",
			msgType:    "",
			attachment: `{"url":"https://example.com/img.jpg"}`,
			want:       "",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := ExtractImageURL(tt.msgType, tt.attachment)
			if got != tt.want {
				t.Errorf("ExtractImageURL() = %q, want %q", got, tt.want)
			}
		})
	}
}

func TestExtractReferencedImageURL(t *testing.T) {
	t.Parallel()

	for _, tt := range referencedImageURLCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := ExtractReferencedImageURL(tt.msgType, tt.attachment, tt.threadID, tt.threadScope)
			if got != tt.want {
				t.Errorf("ExtractReferencedImageURL() = %q, want %q", got, tt.want)
			}
		})
	}
}

func referencedImageURLCases() []struct {
	name        string
	msgType     string
	attachment  string
	threadID    string
	threadScope int
	want        string
} {
	return []struct {
		name        string
		msgType     string
		attachment  string
		threadID    string
		threadScope int
		want        string
	}{
		{
			name:       "direct image message is not a reference",
			msgType:    ImageMessageType,
			attachment: `{"url":"https://dn-m.talk.kakao.com/image.jpg"}`,
			want:       "",
		},
		{
			name:       "reply source attachment string",
			msgType:    "26",
			attachment: `{"src_type":2,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
			want:       "https://dn-m.talk.kakao.com/source.jpg",
		},
		{
			name:       "reply nested source attachment",
			msgType:    "26",
			attachment: `{"source":{"type":"photo","attachment":{"url":"https://talk.kakaocdn.net/source.png"}}}`,
			want:       "https://talk.kakaocdn.net/source.png",
		},
		{
			name:        "open chat thread source attachment string",
			msgType:     "1",
			threadID:    "source-chat-log-1",
			threadScope: 3,
			attachment:  `{"src_type":"2","src_logId":"source-chat-log-1","src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
			want:        "https://dn-m.talk.kakao.com/source.jpg",
		},
		{
			name:        "thread source attachment without thread scope is ignored",
			msgType:     "1",
			threadID:    "source-chat-log-1",
			threadScope: 1,
			attachment:  `{"src_type":"2","src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
			want:        "",
		},
		{
			name:       "reply plain url without image marker is ignored",
			msgType:    "26",
			attachment: `{"url":"https://dn-m.talk.kakao.com/not-marked.jpg"}`,
			want:       "",
		},
		{
			name:       "reply source non-image type is ignored",
			msgType:    "26",
			attachment: `{"src_type":1,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
			want:       "",
		},
		{
			name:    "invalid json",
			msgType: "26", attachment: "not-json",
			want: "",
		},
	}
}

func TestValidateImageDownloadURL(t *testing.T) {
	t.Parallel()

	for _, tc := range imageURLValidationCases() {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			assertValidateImageDownloadURL(t, tc)
		})
	}
}

func TestDownloadImage_RejectsHTTP(t *testing.T) {
	t.Parallel()

	_, err := DownloadImage(t.Context(), "http://dn-m.talk.kakao.com/img.jpg")
	if err == nil {
		t.Fatal("expected error for http URL")
	}

	if !errors.Is(err, ErrImageDownloadNotHTTPS) {
		t.Errorf("error = %v, want %v", err, ErrImageDownloadNotHTTPS)
	}
}

func TestDownloadImage_RejectsUnknownHost(t *testing.T) {
	t.Parallel()

	_, err := DownloadImage(t.Context(), "https://evil.example.com/img.jpg")
	if err == nil {
		t.Fatal("expected error for unknown host")
	}

	if !errors.Is(err, ErrImageDownloadHostDenied) {
		t.Errorf("error = %v, want %v", err, ErrImageDownloadHostDenied)
	}
}

func TestDownloadImage_RejectsRedirect(t *testing.T) {
	t.Parallel()

	server := httptest.NewTLSServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		http.Redirect(w, r, "https://evil.example.com/stolen", http.StatusFound)
	}))
	defer server.Close()

	client := server.Client()

	client.CheckRedirect = func(_ *http.Request, _ []*http.Request) error {
		return ErrImageDownloadRedirect
	}

	_, err := DownloadImageWithClient(t.Context(), server.URL+"/img.jpg", client)
	if err == nil {
		t.Fatal("expected error for redirect response")
	}

	if !errors.Is(err, ErrImageDownloadRedirect) {
		t.Errorf("error = %v, want %v", err, ErrImageDownloadRedirect)
	}
}

func TestDownloadImage_RejectsNonImageContentType(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "text/html")
		w.WriteHeader(http.StatusOK)
		writeResponseBody(t, w, []byte("<html>phishing</html>"))
	}))
	defer server.Close()

	_, err := DownloadImageWithClient(t.Context(), server.URL+"/page.html", &http.Client{Timeout: 5 * time.Second})
	if err == nil {
		t.Fatal("expected error for non-image content type")
	}

	if !errors.Is(err, ErrImageDownloadContentType) {
		t.Errorf("error = %v, want %v", err, ErrImageDownloadContentType)
	}
}

func TestDownloadImage_RejectsOctetStreamContentType(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/octet-stream")
		w.WriteHeader(http.StatusOK)
		writeResponseBody(t, w, []byte{0xFF, 0xD8, 0xFF})
	}))
	defer server.Close()

	_, err := DownloadImageWithClient(t.Context(), server.URL+"/img.jpg", &http.Client{Timeout: 5 * time.Second})
	if err == nil {
		t.Fatal("expected error for non-image content type")
	}

	if !errors.Is(err, ErrImageDownloadContentType) {
		t.Errorf("error = %v, want %v", err, ErrImageDownloadContentType)
	}
}

func TestDownloadImageWithClient_AcceptsImageContentType(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/png")
		w.WriteHeader(http.StatusOK)
		writeResponseBody(t, w, []byte("fake-png-data"))
	}))
	defer server.Close()

	result, err := DownloadImageWithClient(t.Context(), server.URL+"/img.png", &http.Client{Timeout: 5 * time.Second})
	if err != nil {
		t.Fatalf("unexpected error: %v", err)
	}

	if result.MIMEType != "image/png" {
		t.Errorf("MIMEType = %q, want %q", result.MIMEType, "image/png")
	}

	if string(result.Data) != "fake-png-data" {
		t.Errorf("Data = %q, want %q", string(result.Data), "fake-png-data")
	}
}
