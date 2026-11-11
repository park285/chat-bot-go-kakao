package bot

import (
	jsonv2 "encoding/json/v2"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestConfirmedImageReplySender_PollsUntilDelivered(t *testing.T) {
	t.Parallel()

	runConfirmedImageReplySenderTest(t, "req-1", func(call int) iris.ReplyStatusSnapshot {
		replyState := "queued"

		if call > 1 {
			replyState = "handoff_completed"
		}

		return iris.ReplyStatusSnapshot{
			RequestID:        "req-1",
			State:            replyState,
			UpdatedAtEpochMs: time.Now().UnixMilli(),
		}
	}, 2)
}

//nolint:maintidx // multipart metadata와 MIME part 검증을 한 회귀 테스트에서 함께 확인한다.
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

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if !assertConfirmedImageReplyHeaders(t, w, r) {
			return
		}

		r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
		if err := r.ParseMultipartForm(1 << 20); err != nil { //nolint:gosec // MaxBytesReader가 이미 body를 상한 처리한다.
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

		if err := jsonv2.Unmarshal([]byte(rawMetadata[0]), &gotMetadata); err != nil {
			t.Errorf("decode image metadata: %v", err)
			http.Error(w, "bad metadata", http.StatusBadRequest)

			return
		}

		if metadata.Room != captureTestRoomID {
			t.Errorf("metadata room = %q, want %q", metadata.Room, captureTestRoomID)
			http.Error(w, "bad metadata", http.StatusBadRequest)

			return
		}

		files := r.MultipartForm.File[testReplyTypeImage]
		if len(files) != 1 {
			t.Errorf("image files = %d, want 1", len(files))
			http.Error(w, "missing image", http.StatusBadRequest)

			return
		}

		gotPartContentType = files[0].Header.Get("Content-Type")

		writeConfirmedImageReplyJSON(t, w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "handoff_completed",
			RequestID: "req-mp4",
			Room:      captureTestRoomID,
			Type:      testReplyTypeImage,
		})
	})))
	defer server.Close()

	client := testutil.NewIrisClient(t, server, "bot-token",
		iris.WithHTTPClient(server.Client()),
	)
	sender := irisreply.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	err := sender.SendImageReply(t.Context(), bottypes.ImageReplyCommand{
		ClientRequestID: testConfirmedImageClientRequestID,
		RoomID:          captureTestRoomID,
		ImageData:       []byte("\x00\x00\x00\x18ftypmp42profile-media"),
		MIMEType:        "video/mp4",
	})

	require.NoError(t, err)
	require.Len(t, gotMetadata.Images, 1)
	assert.Equal(t, "video/mp4", gotMetadata.Images[0].ContentType)
	assert.Equal(t, "video/mp4", gotPartContentType)
}

func TestConfirmedImageReplySenderRejectsOmittedAcceptedDefaults(t *testing.T) {
	t.Parallel()

	state := &confirmedImageReplyServerState{}

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			state.postCount++

			if !assertConfirmedImageReplyRequest(t, w, r) {
				return
			}

			writeConfirmedImageReplyJSON(t, w, map[string]any{
				"requestId": "req-omitted",
				"room":      captureTestRoomID,
				"type":      testReplyTypeImage,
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
	})))
	defer server.Close()

	client := testutil.NewIrisClient(t, server, "bot-token",
		iris.WithHTTPClient(server.Client()),
	)
	sender := irisreply.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	sender.SetPollInterval(5 * time.Millisecond)
	sender.SetPollTimeout(time.Second)

	err := sender.SendImageReply(t.Context(), bottypes.ImageReplyCommand{
		ClientRequestID: testConfirmedImageClientRequestID,
		RoomID:          captureTestRoomID,
		ImageData:       []byte(testConfirmedImagePNG),
	})

	require.Error(t, err)
	assert.Equal(t, 1, state.postCount)
	assert.Equal(t, 0, state.statusCount)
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

	client := testutil.NewIrisClient(t, server, "bot-token",
		iris.WithHTTPClient(server.Client()),
	)
	sender := irisreply.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	sender.SetPollInterval(5 * time.Millisecond)
	sender.SetPollTimeout(time.Second)

	err := sender.SendImageReply(t.Context(), bottypes.ImageReplyCommand{
		ClientRequestID: testConfirmedImageClientRequestID,
		RoomID:          captureTestRoomID,
		ImageData:       []byte(testConfirmedImagePNG),
	})

	require.Error(t, err)
	assert.ErrorContains(t, err, "upload rejected")
}

func TestConfirmedImageReplySender_SurfacesExplicitRejection(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if !assertConfirmedImageReplyHeaders(t, w, r) {
			return
		}

		writeConfirmedImageReplyJSON(t, w, iris.ReplyAcceptedResponse{
			Success:   false,
			Delivery:  "sync",
			RequestID: "req-rejected",
			Room:      captureTestRoomID,
			Type:      testReplyTypeImage,
		})
	})))
	defer server.Close()

	client := testutil.NewIrisClient(t, server, "bot-token",
		iris.WithHTTPClient(server.Client()),
	)
	sender := irisreply.NewConfirmedIrisImageReplySender(client, slog.New(slog.DiscardHandler))

	err := sender.SendImageReply(t.Context(), bottypes.ImageReplyCommand{
		ClientRequestID: testConfirmedImageClientRequestID,
		RoomID:          captureTestRoomID,
		ImageData:       []byte(testConfirmedImagePNG),
	})

	require.Error(t, err)
	assert.ErrorContains(t, err, "not accepted")
}
