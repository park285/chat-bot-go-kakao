package bot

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
			wantErr: errImageDownloadNotHTTPS,
		},
		{
			name:    "ftp scheme rejected",
			rawURL:  "ftp://dn-m.talk.kakao.com/img.jpg",
			wantErr: errImageDownloadNotHTTPS,
		},
		{
			name:    "empty scheme rejected",
			rawURL:  "//dn-m.talk.kakao.com/img.jpg",
			wantErr: errImageDownloadNotHTTPS,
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
			wantErr: errImageDownloadHostDenied,
		},
		{
			name:    "localhost rejected",
			rawURL:  "https://127.0.0.1/secret",
			wantErr: errImageDownloadHostDenied,
		},
		{
			name:    "suffix spoof rejected",
			rawURL:  "https://evil-kakao.com/img.jpg",
			wantErr: errImageDownloadHostDenied,
		},
	}
}

func assertValidateImageDownloadURL(t *testing.T, tc imageURLValidationCase) {
	t.Helper()

	_, err := validateImageDownloadURL(tc.rawURL)

	if tc.wantErr == nil {
		if err != nil {
			t.Fatalf("validateImageDownloadURL(%q) unexpected error: %v", tc.rawURL, err)
		}

		return
	}

	if err == nil {
		t.Fatalf("validateImageDownloadURL(%q) expected error wrapping %v, got nil", tc.rawURL, tc.wantErr)
	}

	if !errors.Is(err, tc.wantErr) {
		t.Errorf("validateImageDownloadURL(%q) error = %v, want %v", tc.rawURL, err, tc.wantErr)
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

	_, err := downloadImageWithClient(t.Context(), server.URL+"/slow.jpg", &http.Client{Timeout: 50 * time.Millisecond})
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

func TestExtractReferencedImageURL(t *testing.T) {
	t.Parallel()

	for _, tt := range referencedImageURLCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := extractReferencedImageURL(tt.msg)
			if got != tt.want {
				t.Errorf("extractReferencedImageURL() = %q, want %q", got, tt.want)
			}
		})
	}
}

func referencedImageURLCases() []struct {
	name string
	msg  *IncomingMessage
	want string
} {
	return []struct {
		name string
		msg  *IncomingMessage
		want string
	}{
		{name: "nil message", msg: nil, want: ""},
		{name: "direct image message is not a reference", msg: &IncomingMessage{
			Type: imageMessageType, Attachment: `{"url":"https://dn-m.talk.kakao.com/image.jpg"}`,
		}, want: ""},
		{name: "reply source attachment string", msg: &IncomingMessage{
			Type:       "26",
			Attachment: `{"src_type":2,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
		}, want: "https://dn-m.talk.kakao.com/source.jpg"},
		{name: "reply nested source attachment", msg: &IncomingMessage{
			Type:       "26",
			Attachment: `{"source":{"type":"photo","attachment":{"url":"https://talk.kakaocdn.net/source.png"}}}`,
		}, want: "https://talk.kakaocdn.net/source.png"},
		{name: "open chat thread source attachment string", msg: &IncomingMessage{
			Type:        "1",
			ThreadID:    "source-chat-log-1",
			ThreadScope: 3,
			Attachment:  `{"src_type":"2","src_logId":"source-chat-log-1","src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
		}, want: "https://dn-m.talk.kakao.com/source.jpg"},
		{name: "thread source attachment without thread scope is ignored", msg: &IncomingMessage{
			Type:        "1",
			ThreadID:    "source-chat-log-1",
			ThreadScope: 1,
			Attachment:  `{"src_type":"2","src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
		}, want: ""},
		{name: "reply plain url without image marker is ignored", msg: &IncomingMessage{
			Type:       "26",
			Attachment: `{"url":"https://dn-m.talk.kakao.com/not-marked.jpg"}`,
		}, want: ""},
		{name: "reply source non-image type is ignored", msg: &IncomingMessage{
			Type:       "26",
			Attachment: `{"src_type":1,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
		}, want: ""},
		{name: "invalid json", msg: &IncomingMessage{Type: "26", Attachment: "not-json"}, want: ""},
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

	_, err := downloadImage(t.Context(), "http://dn-m.talk.kakao.com/img.jpg")
	if err == nil {
		t.Fatal("expected error for http URL")
	}

	if !errors.Is(err, errImageDownloadNotHTTPS) {
		t.Errorf("error = %v, want %v", err, errImageDownloadNotHTTPS)
	}
}

func TestDownloadImage_RejectsUnknownHost(t *testing.T) {
	t.Parallel()

	_, err := downloadImage(t.Context(), "https://evil.example.com/img.jpg")
	if err == nil {
		t.Fatal("expected error for unknown host")
	}

	if !errors.Is(err, errImageDownloadHostDenied) {
		t.Errorf("error = %v, want %v", err, errImageDownloadHostDenied)
	}
}

func TestDownloadImage_RejectsRedirect(t *testing.T) {
	t.Parallel()

	// redirect를 반환하는 테스트 서버
	server := httptest.NewTLSServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		http.Redirect(w, r, "https://evil.example.com/stolen", http.StatusFound)
	}))
	defer server.Close()

	// redirect 차단 클라이언트 (테스트 서버의 TLS 인증서 신뢰)
	client := server.Client()

	client.CheckRedirect = func(_ *http.Request, _ []*http.Request) error {
		return errImageDownloadRedirect
	}

	_, err := downloadImageWithClient(t.Context(), server.URL+"/img.jpg", client)
	if err == nil {
		t.Fatal("expected error for redirect response")
	}

	if !errors.Is(err, errImageDownloadRedirect) {
		t.Errorf("error = %v, want %v", err, errImageDownloadRedirect)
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

	_, err := downloadImageWithClient(t.Context(), server.URL+"/page.html", &http.Client{Timeout: 5 * time.Second})
	if err == nil {
		t.Fatal("expected error for non-image content type")
	}

	if !errors.Is(err, errImageDownloadContentType) {
		t.Errorf("error = %v, want %v", err, errImageDownloadContentType)
	}
}

func TestDownloadImage_RejectsOctetStreamContentType(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		// image/* 가 아닌 바이너리 타입으로 응답
		w.Header().Set("Content-Type", "application/octet-stream")
		w.WriteHeader(http.StatusOK)
		writeResponseBody(t, w, []byte{0xFF, 0xD8, 0xFF})
	}))
	defer server.Close()

	_, err := downloadImageWithClient(t.Context(), server.URL+"/img.jpg", &http.Client{Timeout: 5 * time.Second})
	if err == nil {
		t.Fatal("expected error for non-image content type")
	}

	if !errors.Is(err, errImageDownloadContentType) {
		t.Errorf("error = %v, want %v", err, errImageDownloadContentType)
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

	result, err := downloadImageWithClient(t.Context(), server.URL+"/img.png", &http.Client{Timeout: 5 * time.Second})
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
