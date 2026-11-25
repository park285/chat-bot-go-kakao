package profile

import (
	"bytes"
	"fmt"
	"io"
	"net/http"
	"testing"

	iris "github.com/park285/iris-client-go/v6/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type profileMediaFixtureRoundTripper func(*http.Request) (*http.Response, error)

func (f profileMediaFixtureRoundTripper) RoundTrip(req *http.Request) (*http.Response, error) {
	response, err := f(req)
	if err != nil {
		return nil, fmt.Errorf("run profile media fixture transport: %w", err)
	}

	return response, nil
}

func TestLookupProfileImageProviderURLFeedsMediaDownload(t *testing.T) {
	t.Parallel()

	const (
		roomID      = "100"
		userID      = "777"
		providerURL = "https://open.kakaocdn.net/dn/profile/fixture.jpg?type=thumb&opt=C200x200&v=fixture"
	)

	lookup := requireIrisProfileLookup(t, &stubIrisProfileRefreshRoomClient{
		refreshMembers: &iris.MemberListResponse{
			Members: []iris.MemberInfo{{
				UserID:          777,
				ProfileImageURL: new(providerURL),
			}},
		},
	})

	imageURLs, err := lookup.LookupProfileImages(t.Context(), roomID, userID)
	if err != nil {
		t.Fatalf("LookupProfileImages() error = %v", err)
	}

	if len(imageURLs) != 1 || imageURLs[0] != providerURL {
		t.Fatalf("LookupProfileImages() = %#v, want [%q]", imageURLs, providerURL)
	}

	if imageURLs[0] == "" {
		t.Fatal("LookupProfileImages() returned a blank provider URL")
	}

	candidates := profileImageDownloadCandidates(imageURLs[0])
	if len(candidates) != 1 || candidates[0] != providerURL {
		t.Fatalf("profileImageDownloadCandidates() = %#v, want [%q]", candidates, providerURL)
	}

	parsedURL, err := media.ValidateImageDownloadURL(candidates[0])
	if err != nil {
		t.Fatalf("ValidateImageDownloadURL() error = %v", err)
	}

	if parsedURL.RawQuery != "type=thumb&opt=C200x200&v=fixture" {
		t.Fatalf("provider URL query = %q, want preserved CDN query", parsedURL.RawQuery)
	}

	jpeg := []byte{0xff, 0xd8, 0xff, 0xe0, 'J', 'F', 'I', 'F'}

	result, seenRequest := downloadProfileMediaFixture(t, candidates[0], jpeg)
	assertProfileMediaDownload(t, result, seenRequest, providerURL, jpeg)
}

func assertProfileMediaDownload(
	t *testing.T,
	result *types.ImageDownloadResult,
	seenRequest *http.Request,
	providerURL string,
	jpeg []byte,
) {
	t.Helper()

	if seenRequest == nil {
		t.Fatal("fixture transport did not receive a request")
	}

	if seenRequest.Method != http.MethodGet {
		t.Fatalf("request method = %q, want GET", seenRequest.Method)
	}

	if seenRequest.URL.String() != providerURL {
		t.Fatalf("request URL = %q, want provider URL with query", seenRequest.URL.String())
	}

	if len(result.Data) == 0 {
		t.Fatal("DownloadMediaWithClient() returned zero media bytes")
	}

	if result.MIMEType != "image/jpeg" {
		t.Fatalf("MIMEType = %q, want image/jpeg", result.MIMEType)
	}

	if !bytes.HasPrefix(result.Data, []byte{0xff, 0xd8, 0xff}) {
		t.Fatalf("downloaded media has no JPEG signature: %x", result.Data)
	}

	if !bytes.Equal(result.Data, jpeg) {
		t.Fatalf("downloaded media = %x, want deterministic fixture bytes %x", result.Data, jpeg)
	}
}

func downloadProfileMediaFixture(
	t *testing.T,
	providerURL string,
	jpeg []byte,
) (*types.ImageDownloadResult, *http.Request) {
	t.Helper()

	var seenRequest *http.Request

	client := &http.Client{
		Transport: profileMediaFixtureRoundTripper(func(req *http.Request) (*http.Response, error) {
			seenRequest = req.Clone(req.Context())

			return &http.Response{
				StatusCode: http.StatusOK,
				Header:     http.Header{"Content-Type": []string{"image/jpeg; charset=binary"}},
				Body:       io.NopCloser(bytes.NewReader(jpeg)),
				Request:    req,
			}, nil
		}),
	}

	result, err := media.DownloadMediaWithClient(t.Context(), providerURL, client, MediaContentType)
	if err != nil {
		t.Fatalf("DownloadMediaWithClient() error = %v", err)
	}

	return result, seenRequest
}
