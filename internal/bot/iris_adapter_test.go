package bot

import (
	"context"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

type fakeIrisClient struct {
	sentMessages []fakeSentMessage
	sentImages   []fakeSentImage
	sendErr      error
}

type fakeSentMessage struct {
	room    string
	message string
	opts    []iris.SendOption
}

type fakeSentImage struct {
	room        string
	imageBase64 string
	opts        []iris.SendOption
}

func (f *fakeIrisClient) SendMessage(_ context.Context, room, message string, opts ...iris.SendOption) error {
	f.sentMessages = append(f.sentMessages, fakeSentMessage{room: room, message: message, opts: opts})

	return f.sendErr
}

func (f *fakeIrisClient) SendImage(_ context.Context, room, imageBase64 string, opts ...iris.SendOption) error {
	f.sentImages = append(f.sentImages, fakeSentImage{room: room, imageBase64: imageBase64, opts: opts})

	return f.sendErr
}

func TestSendImageReply_WithThread(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "base64data",
		ThreadID:    "thread-42",
		ThreadScope: 2,
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Equal(t, "room-1", fake.sentImages[0].room)
	assert.Equal(t, "base64data", fake.sentImages[0].imageBase64)
	assert.GreaterOrEqual(t, len(fake.sentImages[0].opts), 2)
}

func TestSendImageReply_WithoutThread(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "base64data",
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Empty(t, fake.sentImages[0].opts)
}

func TestSendImageReply_Error(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{sendErr: assert.AnError}
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "data",
	})

	require.Error(t, err)
}

type confirmedImageReplyServerState struct {
	postCount   int
	statusCount int
}

func assertConfirmedImageReplyRequest(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	if r.Method != http.MethodPost {
		t.Errorf("method = %s, want %s", r.Method, http.MethodPost)
		http.Error(w, "bad method", http.StatusBadRequest)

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

	var req iris.ReplyRequest
	if err := jsonx.NewDecoder(r.Body).Decode(&req); err != nil {
		t.Errorf("decode reply image request: %v", err)
		http.Error(w, "bad request", http.StatusBadRequest)

		return false
	}

	if req.Type != "image" || req.Room != "room-1" || req.Data != "base64data" {
		t.Errorf("unexpected reply image request: %+v", req)
		http.Error(w, "bad request", http.StatusBadRequest)

		return false
	}

	return true
}

func writeConfirmedImageReplyJSON(t *testing.T, w http.ResponseWriter, payload any) {
	t.Helper()

	if err := jsonx.NewEncoder(w).Encode(payload); err != nil {
		t.Errorf("encode response: %v", err)
	}
}

func newConfirmedImageReplyTestServer(t *testing.T, requestID string, statusFn func(call int) iris.ReplyStatusSnapshot) (*httptest.Server, *confirmedImageReplyServerState) {
	t.Helper()

	state := &confirmedImageReplyServerState{}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReplyImage:
			state.postCount++

			if !assertConfirmedImageReplyRequest(t, w, r) {
				return
			}

			writeConfirmedImageReplyJSON(t, w, iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  "async",
				RequestID: requestID,
				Room:      "room-1",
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

func TestConfirmedImageReplySender_PollsUntilDelivered(t *testing.T) {
	t.Parallel()

	server, state := newConfirmedImageReplyTestServer(t, "req-1", func(call int) iris.ReplyStatusSnapshot {
		replyState := "pending"

		if call > 1 {
			replyState = "delivered"
		}

		return iris.ReplyStatusSnapshot{
			RequestID:        "req-1",
			State:            replyState,
			UpdatedAtEpochMs: time.Now().UnixMilli(),
		}
	})
	defer server.Close()

	sender := NewConfirmedIrisImageReplySender(server.URL, "bot-token", "", server.Client(), slog.New(slog.NewTextHandler(io.Discard, nil)))

	sender.pollInterval = time.Millisecond
	sender.pollTimeout = 50 * time.Millisecond

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "base64data",
	})

	require.NoError(t, err)
	assert.Equal(t, 1, state.postCount)
	assert.GreaterOrEqual(t, state.statusCount, 2)
}

func TestConfirmedImageReplySender_TreatsOmittedAcceptedDefaultsAsQueued(t *testing.T) {
	t.Parallel()

	state := &confirmedImageReplyServerState{}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReplyImage:
			state.postCount++

			if !assertConfirmedImageReplyRequest(t, w, r) {
				return
			}

			writeConfirmedImageReplyJSON(t, w, map[string]any{
				"requestId": "req-omitted",
				"room":      "room-1",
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

	sender := NewConfirmedIrisImageReplySender(server.URL, "bot-token", "", server.Client(), slog.New(slog.NewTextHandler(io.Discard, nil)))

	sender.pollInterval = time.Millisecond
	sender.pollTimeout = 50 * time.Millisecond

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "base64data",
	})

	require.NoError(t, err)
	assert.Equal(t, 1, state.postCount)
	assert.Equal(t, 1, state.statusCount)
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

	sender := NewConfirmedIrisImageReplySender(server.URL, "bot-token", "", server.Client(), slog.New(slog.NewTextHandler(io.Discard, nil)))

	sender.pollInterval = time.Millisecond
	sender.pollTimeout = 50 * time.Millisecond

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "base64data",
	})

	require.Error(t, err)
	assert.ErrorContains(t, err, "upload rejected")
}
