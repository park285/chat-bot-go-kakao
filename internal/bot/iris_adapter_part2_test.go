package bot

import (
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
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

func assertConfirmedImageReplyMetadata(t *testing.T, w http.ResponseWriter, r *http.Request) (iris.ReplyRequest, bool) {
	t.Helper()

	metadata := r.MultipartForm.Value["metadata"]
	if len(metadata) == 0 || metadata[0] == "" {
		t.Error("missing metadata field")
		http.Error(w, "missing metadata", http.StatusBadRequest)

		return iris.ReplyRequest{}, false
	}

	var req iris.ReplyRequest

	if err := json.Unmarshal([]byte(metadata[0]), &req); err != nil {
		t.Errorf("decode metadata: %v", err)
		http.Error(w, "bad metadata", http.StatusBadRequest)

		return iris.ReplyRequest{}, false
	}

	if req.Type != "image" || req.Room != captureTestRoomID {
		t.Errorf("unexpected metadata: %+v", req)
		http.Error(w, "bad metadata", http.StatusBadRequest)

		return iris.ReplyRequest{}, false
	}

	return req, true
}

func assertConfirmedImageReplyImage(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	file, _, err := r.FormFile("image")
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

	if string(body) != "base64data" {
		t.Errorf("image body = %q, want %q", string(body), "base64data")
		http.Error(w, "bad image", http.StatusBadRequest)

		return false
	}

	return true
}

func writeConfirmedImageReplyJSON(t *testing.T, w http.ResponseWriter, payload any) {
	t.Helper()

	if err := json.NewEncoder(w).Encode(payload); err != nil {
		t.Errorf("encode response: %v", err)
	}
}

func newConfirmedImageReplyTestServer(t *testing.T, requestID string, statusFn func(call int) iris.ReplyStatusSnapshot) (*httptest.Server, *confirmedImageReplyServerState) {
	t.Helper()

	state := &confirmedImageReplyServerState{}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			state.postCount++

			if !assertConfirmedImageReplyRequest(t, w, r) {
				return
			}

			writeConfirmedImageReplyJSON(t, w, iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  "async",
				RequestID: requestID,
				Room:      captureTestRoomID,
				Type:      "image",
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
	}))

	return server, state
}

func runConfirmedImageReplySenderTest(t *testing.T, requestID string, statusFn func(call int) iris.ReplyStatusSnapshot, wantPolls int) {
	t.Helper()

	server, state := newConfirmedImageReplyTestServer(t, requestID, statusFn)
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token",
		iris.WithHTTPClient(server.Client()),
		iris.WithHMACSecret("bot-token"),
	)
	sender := image.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	sender.SetPollInterval(5 * time.Millisecond)
	sender.SetPollTimeout(time.Second)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    captureTestRoomID,
		ImageData: []byte("base64data"),
	})

	require.NoError(t, err)
	assert.Equal(t, 1, state.postCount)
	assert.GreaterOrEqual(t, state.statusCount, wantPolls)
}

func TestConfirmedImageReplySender_PollsUntilDelivered(t *testing.T) {
	t.Parallel()

	runConfirmedImageReplySenderTest(t, "req-1", func(call int) iris.ReplyStatusSnapshot {
		replyState := "pending"

		if call > 1 {
			replyState = "delivered"
		}

		return iris.ReplyStatusSnapshot{
			RequestID:        "req-1",
			State:            replyState,
			UpdatedAtEpochMs: time.Now().UnixMilli(),
		}
	}, 2)
}

func TestConfirmedImageReplySenderPreservesMIMEType(t *testing.T) {
	t.Parallel()

	var (
		gotMetadata struct {
			Images []struct {
				ContentType string `json:"contentType"`
			} `json:"images"`
		}
		gotPartContentType string
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if !assertConfirmedImageReplyHeaders(t, w, r) {
			return
		}

		r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
		if err := r.ParseMultipartForm(1 << 20); err != nil { //nolint:gosec // MaxBytesReader already caps the body.
			t.Errorf("ParseMultipartForm() error = %v", err)
			http.Error(w, "bad multipart", http.StatusBadRequest)

			return
		}

		metadata, ok := assertConfirmedImageReplyMetadata(t, w, r)
		if !ok {
			return
		}
		rawMetadata := r.MultipartForm.Value["metadata"]
		if len(rawMetadata) == 0 {
			t.Error("missing metadata field")
			http.Error(w, "missing metadata", http.StatusBadRequest)

			return
		}
		if err := json.Unmarshal([]byte(rawMetadata[0]), &gotMetadata); err != nil {
			t.Errorf("decode image metadata: %v", err)
			http.Error(w, "bad metadata", http.StatusBadRequest)

			return
		}
		if metadata.Room != captureTestRoomID {
			t.Errorf("metadata room = %q, want %q", metadata.Room, captureTestRoomID)
			http.Error(w, "bad metadata", http.StatusBadRequest)

			return
		}

		files := r.MultipartForm.File["image"]
		if len(files) != 1 {
			t.Errorf("image files = %d, want 1", len(files))
			http.Error(w, "missing image", http.StatusBadRequest)

			return
		}
		gotPartContentType = files[0].Header.Get("Content-Type")

		writeConfirmedImageReplyJSON(t, w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "req-mp4",
			Room:      captureTestRoomID,
			Type:      "image",
		})
	}))
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token",
		iris.WithHTTPClient(server.Client()),
		iris.WithHMACSecret("bot-token"),
	)
	sender := image.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    captureTestRoomID,
		ImageData: []byte("profile-media-without-mp4-signature"),
		MIMEType:  "video/mp4",
	})

	require.NoError(t, err)
	require.Len(t, gotMetadata.Images, 1)
	assert.Equal(t, "video/mp4", gotMetadata.Images[0].ContentType)
	assert.Equal(t, "video/mp4", gotPartContentType)
}

func TestConfirmedImageReplySender_TreatsOmittedAcceptedDefaultsAsQueued(t *testing.T) {
	t.Parallel()

	state := &confirmedImageReplyServerState{}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			state.postCount++

			if !assertConfirmedImageReplyRequest(t, w, r) {
				return
			}

			writeConfirmedImageReplyJSON(t, w, map[string]any{
				"requestId": "req-omitted",
				"room":      captureTestRoomID,
				"type":      "image",
			})
		case iris.PathReplyStatus + "/req-omitted":
			state.statusCount++

			writeConfirmedImageReplyJSON(t, w, iris.ReplyStatusSnapshot{
				RequestID:        "req-omitted",
				State:            "delivered",
				UpdatedAtEpochMs: time.Now().UnixMilli(),
			})
		default:
			http.NotFound(w, r)
		}
	}))
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token",
		iris.WithHTTPClient(server.Client()),
		iris.WithHMACSecret("bot-token"),
	)
	sender := image.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	sender.SetPollInterval(5 * time.Millisecond)
	sender.SetPollTimeout(time.Second)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    captureTestRoomID,
		ImageData: []byte("base64data"),
	})

	require.NoError(t, err)
	assert.Equal(t, 1, state.postCount)
	assert.Equal(t, 1, state.statusCount)
}

func TestConfirmedImageReplySender_TreatsPreparingStateAsPending(t *testing.T) {
	t.Parallel()

	runConfirmedImageReplySenderTest(t, "req-preparing", func(call int) iris.ReplyStatusSnapshot {
		replyState := "preparing"

		if call > 1 {
			replyState = "handoff_completed"
		}

		return iris.ReplyStatusSnapshot{
			RequestID:        "req-preparing",
			State:            replyState,
			UpdatedAtEpochMs: time.Now().UnixMilli(),
		}
	}, 2)
}

func TestConfirmedImageReplySender_ReturnsFailureStatus(t *testing.T) {
	t.Parallel()

	server, _ := newConfirmedImageReplyTestServer(t, "req-2", func(_ int) iris.ReplyStatusSnapshot {
		detail := "upload rejected"

		return iris.ReplyStatusSnapshot{
			RequestID:        "req-2",
			State:            "failed",
			UpdatedAtEpochMs: time.Now().UnixMilli(),
			Detail:           &detail,
		}
	})
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token",
		iris.WithHTTPClient(server.Client()),
		iris.WithHMACSecret("bot-token"),
	)
	sender := image.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	sender.SetPollInterval(5 * time.Millisecond)
	sender.SetPollTimeout(time.Second)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    captureTestRoomID,
		ImageData: []byte("base64data"),
	})

	require.Error(t, err)
	assert.ErrorContains(t, err, "upload rejected")
}

func assertConfirmedImageReplyRequest(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	return assertConfirmedImageReplyHeaders(t, w, r) && assertConfirmedImageReplyMultipart(t, w, r)
}
