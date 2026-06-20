package hangang

import (
	"bytes"
	"io"
	"net/http"
	"strings"
	"testing"
)

type byteCountingBody struct {
	reader io.Reader
	read   *int64
}

func (b *byteCountingBody) Read(p []byte) (int, error) {
	n, err := b.reader.Read(p)

	*b.read += int64(n)

	return n, err //nolint:wrapcheck // io.Reader 계약상 EOF 등 원본 error를 그대로 전달해야 한다.
}

func (b *byteCountingBody) Close() error { return nil }

func TestCB03eHangangResponseReadCapped_959380c4(t *testing.T) {
	t.Parallel()

	var read int64

	oversized := bytes.Repeat([]byte(`{"status":"OK","x":"`+strings.Repeat("a", 4096)+`"`), (maxResponseBytes/4096)+200)

	transport := roundTripFunc(func(req *http.Request) (*http.Response, error) {
		return &http.Response{
			StatusCode: http.StatusOK,
			Header:     http.Header{"Content-Type": []string{"application/json"}},
			Body:       &byteCountingBody{reader: bytes.NewReader(oversized), read: &read},
			Request:    req,
		}, nil
	})

	client := NewClient("http://primary.invalid", "http://fallback.invalid", &ClientOptions{HTTPClient: &http.Client{Transport: transport}})

	_, err := client.Fetch(t.Context())
	if err == nil {
		t.Fatal("Fetch() error = nil, want error from capped oversized body")
	}

	if maxPerRequest := int64(maxResponseBytes + 4096); read > 2*maxPerRequest {
		t.Fatalf("client read %d bytes, want <= %d (io.LimitReader cap not applied per request)", read, 2*maxPerRequest)
	}
}

type roundTripFunc func(*http.Request) (*http.Response, error)

func (f roundTripFunc) RoundTrip(req *http.Request) (*http.Response, error) {
	return f(req) //nolint:wrapcheck // RoundTripper 테스트 더블은 위임 error를 그대로 반환한다.
}
