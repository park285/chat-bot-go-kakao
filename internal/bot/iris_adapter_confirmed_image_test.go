package bot

import (
	jsonv2 "encoding/json/v2"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type confirmedImageReplyServerState struct {
	postCount   int
	statusCount int
}

func assertConfirmedImageReplyHeaders(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	if r.Method != http.MethodPost {
		t.Errorf("method = %s, want %s", r.Method, http.MethodPost)
		http.Error(w, "bad method", http.StatusBadRequest)

		return false
	}

	if r.URL.Path != iris.PathReply {
		t.Errorf("path = %s, want %s", r.URL.Path, iris.PathReply)
		http.Error(w, "bad path", http.StatusBadRequest)

		return false
	}

	if got := r.Header.Get(iris.HeaderIrisTimestamp); got == "" {
		t.Errorf("missing %s header", iris.HeaderIrisTimestamp)
		http.Error(w, "missing timestamp", http.StatusBadRequest)

		return false
	}

	if got := r.Header.Get(iris.HeaderIrisNonce); got == "" {
		t.Errorf("missing %s header", iris.HeaderIrisNonce)
		http.Error(w, "missing nonce", http.StatusBadRequest)

		return false
	}

	if got := r.Header.Get(iris.HeaderIrisSignature); got == "" {
		t.Errorf("missing %s header", iris.HeaderIrisSignature)
		http.Error(w, "missing signature", http.StatusBadRequest)

		return false
	}

	if got := r.Header.Get("X-Bot-Token"); got != "" {
		t.Errorf("X-Bot-Token = %q, want empty when HMAC signing is active", got)
		http.Error(w, "unexpected bot token header", http.StatusBadRequest)

		return false
	}

	contentType := r.Header.Get("Content-Type")
	if !strings.HasPrefix(contentType, "multipart/form-data") {
		t.Errorf("Content-Type = %q, want multipart/form-data", contentType)
		http.Error(w, "bad content type", http.StatusBadRequest)

		return false
	}

	return true
}

func assertConfirmedImageReplyMultipart(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
	if err := r.ParseMultipartForm(1 << 20); err != nil { //nolint:gosec // MaxBytesReader 이미 설정됨.
		t.Errorf("ParseMultipartForm() error = %v", err)
		http.Error(w, "bad multipart", http.StatusBadRequest)

		return false
	}

	if _, ok := assertConfirmedImageReplyMetadata(t, w, r); !ok {
		return false
	}

	return assertConfirmedImageReplyImage(t, w, r)
}

func assertConfirmedImageReplyMetadata(t *testing.T, w http.ResponseWriter, r *http.Request) (testutil.IrisReplyWire, bool) {
	t.Helper()

	metadata := r.MultipartForm.Value["metadata"]
	if len(metadata) == 0 || metadata[0] == "" {
		t.Error("missing metadata field")
		http.Error(w, "missing metadata", http.StatusBadRequest)

		return testutil.IrisReplyWire{}, false
	}

	var req testutil.IrisReplyWire

	if err := jsonv2.Unmarshal([]byte(metadata[0]), &req); err != nil {
		t.Errorf("decode metadata: %v", err)
		http.Error(w, "bad metadata", http.StatusBadRequest)

		return testutil.IrisReplyWire{}, false
	}

	if req.Type != testReplyTypeImage || req.Room != captureTestRoomID {
		t.Errorf("unexpected metadata: %+v", req)
		http.Error(w, "bad metadata", http.StatusBadRequest)

		return testutil.IrisReplyWire{}, false
	}

	return req, true
}

func assertConfirmedImageReplyImage(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	file, _, err := r.FormFile(testReplyTypeImage)
	if err != nil {
		t.Errorf("FormFile(image) error = %v", err)
		http.Error(w, "missing image", http.StatusBadRequest)

		return false
	}

	closeFile := func() {
		if closeErr := file.Close(); closeErr != nil {
			t.Errorf("Close(image) error = %v", closeErr)
		}
	}
	defer closeFile()

	body, err := io.ReadAll(file)
	if err != nil {
		t.Errorf("ReadAll(image) error = %v", err)
		http.Error(w, "bad image", http.StatusBadRequest)

		return false
	}

	if string(body) != testConfirmedImagePNG {
		t.Errorf("image body = %q, want %q", string(body), testConfirmedImagePNG)
		http.Error(w, "bad image", http.StatusBadRequest)

		return false
	}

	return true
}

func writeConfirmedImageReplyJSON(t *testing.T, w http.ResponseWriter, payload any) {
	t.Helper()

	if err := jsonv2.MarshalWrite(w, payload); err != nil {
		t.Errorf("encode response: %v", err)
	}
}

func newConfirmedImageReplyTestServer(t *testing.T, requestID string, statusFn func(call int) iris.ReplyStatusSnapshot) (*httptest.Server, *confirmedImageReplyServerState) {
	t.Helper()

	state := &confirmedImageReplyServerState{}

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			state.postCount++

			if !assertConfirmedImageReplyRequest(t, w, r) {
				return
			}

			writeConfirmedImageReplyJSON(t, w, iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  "queued",
				RequestID: requestID,
				Room:      captureTestRoomID,
				Type:      testReplyTypeImage,
			})
		case iris.PathReplyStatus + "/" + requestID:
			state.statusCount++

			if got := r.Header.Get(iris.HeaderIrisTimestamp); got == "" {
				t.Errorf("missing %s header on status poll", iris.HeaderIrisTimestamp)
				http.Error(w, "missing timestamp", http.StatusBadRequest)

				return
			}

			if got := r.Header.Get(iris.HeaderIrisSignature); got == "" {
				t.Errorf("missing %s header on status poll", iris.HeaderIrisSignature)
				http.Error(w, "missing signature", http.StatusBadRequest)

				return
			}

			writeConfirmedImageReplyJSON(t, w, statusFn(state.statusCount))
		default:
			http.NotFound(w, r)
		}
	})))

	return server, state
}

func runConfirmedImageReplySenderTest(t *testing.T, requestID string, statusFn func(call int) iris.ReplyStatusSnapshot, wantPolls int) {
	t.Helper()

	server, state := newConfirmedImageReplyTestServer(t, requestID, statusFn)
	defer server.Close()

	client := testutil.NewIrisClient(t, server, "bot-token",
		iris.WithHTTPClient(server.Client()),
	)
	sender := image.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	sender.SetPollInterval(5 * time.Millisecond)
	sender.SetPollTimeout(time.Second)

	err := sender.SendImageReply(t.Context(), bottypes.ImageReplyCommand{
		ClientRequestID: testConfirmedImageClientRequestID,
		RoomID:          captureTestRoomID,
		ImageData:       []byte(testConfirmedImagePNG),
	})

	require.NoError(t, err)
	assert.Equal(t, 1, state.postCount)
	assert.GreaterOrEqual(t, state.statusCount, wantPolls)
}

// testConfirmedImageClientRequestID는 canonical message identity에서 만든 것과 같은 형식의 고정 식별자다.
// 빈 clientRequestId는 전송 경계에서 거절되므로 확인 경로 테스트는 항상 식별자를 싣는다.
const testConfirmedImageClientRequestID = "chatbotgo:v1:test-image:image:0"

func assertConfirmedImageReplyRequest(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	return assertConfirmedImageReplyHeaders(t, w, r) && assertConfirmedImageReplyMultipart(t, w, r)
}

// testConfirmedImagePNG는 SDK가 형식을 판별할 수 있는 PNG magic으로 시작하는 이미지 본문이다.
const testConfirmedImagePNG = "\x89PNG\r\n\x1a\nconfirmed-image"
