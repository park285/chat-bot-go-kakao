package longtext

import (
	"context"
	"io"
	"net/http"
	"strings"
	"testing"

	"github.com/stretchr/testify/require"
)

const longTextMIME = "longtext/plain"

func TestAttachmentURLRejectsUntrustedTargets(t *testing.T) {
	t.Parallel()

	for _, path := range []string{"https://evil.test/x.txt", "//evil.test/x.txt", "/../x.txt", "/x/../y.txt", "/%2e%2e/x.txt", "/x.txt?secret=1", "/x.txt#fragment", "/x\\y.txt", "/x.json", "/x.txt\n"} {
		t.Run(path, func(t *testing.T) {
			t.Parallel()

			_, err := attachmentURL(attachment{Path: path, Size: 100})
			require.ErrorIs(t, err, ErrAttachment)
		})
	}

	for _, size := range []int64{-1, 0, maxBytes + 1} {
		_, err := attachmentURL(attachment{Path: "/test/x.txt", Size: size})
		require.ErrorIs(t, err, ErrAttachment)
	}
}

func TestDownloadRejectsInvalidOrIncompleteResponses(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name       string
		status     int
		mime, body string
		want       error
	}{
		{"missing", 404, "text/plain", "missing", ErrDownload},
		{"redirect", 302, "text/plain", "", ErrDownload},
		{"html", 200, "text/html", "!질문 preview tail", ErrContent},
		{"wrong prefix", 200, longTextMIME, "other question", ErrContent},
		{"preview only", 200, longTextMIME, "!질문 preview", ErrContent},
		{"invalid UTF8", 200, longTextMIME, "!질문 preview\xff", ErrContent},
		{"NUL", 200, longTextMIME, "!질문 preview\x00tail", ErrContent},
		{"too large", 200, longTextMIME, "!질문 preview" + strings.Repeat("a", maxBytes), ErrDownload},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			calls := 0
			resolver := Resolver{Client: &http.Client{Transport: roundTripFunc(func(*http.Request) (*http.Response, error) {
				calls++
				return &http.Response{StatusCode: test.status, Header: http.Header{"Content-Type": []string{test.mime}, "Location": []string{"https://evil.test/private"}}, Body: io.NopCloser(strings.NewReader(test.body))}, nil
			})}}
			size := int64(len(test.body))

			if size == 0 || size > maxBytes {
				size = 100
			}

			got, err := resolver.download(t.Context(), attachment{Path: "/private/capability.txt", Size: size}, "!질문 preview")
			require.ErrorIs(t, err, test.want)
			require.NotContains(t, err.Error(), "capability")
			require.Empty(t, got)
			require.Equal(t, 1, calls)
		})
	}
}

func TestDownloadHonorsCancellationWithoutLeakingURL(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	resolver := Resolver{Client: &http.Client{Transport: roundTripFunc(func(req *http.Request) (*http.Response, error) { return nil, req.Context().Err() })}}
	_, err := resolver.download(ctx, attachment{Path: "/private/capability.txt", Size: 100}, "preview")
	require.ErrorIs(t, err, ErrDownload)
	require.NotContains(t, err.Error(), "capability")
}

func TestDownloadRejectsDeclaredSizeMismatch(t *testing.T) {
	t.Parallel()

	const body = "preview with full text"

	resolver := Resolver{Client: &http.Client{Transport: roundTripFunc(func(*http.Request) (*http.Response, error) {
		return &http.Response{StatusCode: http.StatusOK, Header: http.Header{"Content-Type": []string{longTextMIME}}, Body: io.NopCloser(strings.NewReader(body))}, nil
	})}}
	_, err := resolver.download(t.Context(), attachment{Path: "/test/long.txt", Size: int64(len(body) + 1)}, "preview")
	require.ErrorIs(t, err, ErrContent)
}
