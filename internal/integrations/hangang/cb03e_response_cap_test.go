package hangang

import (
	"bytes"
	"errors"
	"io"
	"net/http"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"
)

type byteCountingBody struct {
	reader io.Reader
	read   *int64
}

func (b *byteCountingBody) Read(p []byte) (int, error) {
	n, err := b.reader.Read(p)

	*b.read += int64(n)

	return n, err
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

	client, err := NewClient("http://primary.invalid", &ClientOptions{Timeout: time.Second, HTTPClient: &http.Client{Transport: transport}})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	_, err = client.Fetch(t.Context())
	if !errors.Is(err, httputil.ErrResponseBodyTooLarge) {
		t.Fatalf("Fetch() error = %v, want %v", err, httputil.ErrResponseBodyTooLarge)
	}

	if maxPerRequest := int64(maxResponseBytes + 4096); read > maxPerRequest {
		t.Fatalf("client read %d bytes, want <= %d (io.LimitReader cap not applied)", read, maxPerRequest)
	}
}

type roundTripFunc func(*http.Request) (*http.Response, error)

func (f roundTripFunc) RoundTrip(req *http.Request) (*http.Response, error) {
	return f(req)
}
