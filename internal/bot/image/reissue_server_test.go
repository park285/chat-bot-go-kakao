package image

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"mime/multipart"
	"net/http"
	"net/http/httptest"
	"sync"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	testImageDeliverySent  = "handoff_completed"
	testImageReplyBase     = "chatbotgo:image:test-1"
	testImageMultipartForm = "image"
)

type reissueResponse struct {
	statusCode int
	code       string
	duplicate  bool
}

type reissueRequest struct {
	clientRequestID string
	room            string
	replyType       string
	payloads        [][]byte
}

type reissueRecorder struct {
	mu       sync.Mutex
	requests []reissueRequest
}

func (r *reissueRecorder) record(request reissueRequest) {
	r.mu.Lock()
	defer r.mu.Unlock()

	r.requests = append(r.requests, request)
}

func (r *reissueRecorder) snapshot() []reissueRequest {
	r.mu.Lock()
	defer r.mu.Unlock()

	return append([]reissueRequest(nil), r.requests...)
}

func (r *reissueRecorder) clientRequestIDs() []string {
	requests := r.snapshot()
	ids := make([]string, 0, len(requests))

	for _, request := range requests {
		ids = append(ids, request.clientRequestID)
	}

	return ids
}

type imageReplyMetadata struct {
	ClientRequestID string `json:"clientRequestId"`
	Type            string `json:"type"`
	Room            string `json:"room"`
	ThreadID        string `json:"threadId"`
	Images          []struct {
		Index       int    `json:"index"`
		SHA256Hex   string `json:"sha256Hex"`
		ByteLength  int64  `json:"byteLength"`
		ContentType string `json:"contentType"`
	} `json:"images"`
}

func newReissueImageServer(
	t *testing.T,
	respond func(clientRequestID string) reissueResponse,
) (*httptest.Server, *reissueRecorder) {
	t.Helper()

	recorder := &reissueRecorder{}
	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		metadata, payloads, err := readImageReplyRequest(r)
		if err != nil {
			t.Errorf("read image reply request: %v", err)

			return
		}

		recorder.record(reissueRequest{
			clientRequestID: metadata.ClientRequestID,
			room:            metadata.Room,
			replyType:       metadata.Type,
			payloads:        payloads,
		})
		writeReissueResponse(t, w, respond(metadata.ClientRequestID))
	})))

	return server, recorder
}

func readImageReplyRequest(r *http.Request) (imageReplyMetadata, [][]byte, error) {
	reader, err := r.MultipartReader()
	if err != nil {
		return imageReplyMetadata{}, nil, fmt.Errorf("create multipart reader: %w", err)
	}

	var metadata imageReplyMetadata

	metadataPart, err := reader.NextPart()
	if err != nil {
		return imageReplyMetadata{}, nil, fmt.Errorf("read metadata part: %w", err)
	}

	if decodeErr := jsonv2.UnmarshalRead(metadataPart, &metadata); decodeErr != nil {
		return imageReplyMetadata{}, nil, fmt.Errorf("decode metadata part: %w", decodeErr)
	}

	if closeErr := metadataPart.Close(); closeErr != nil {
		return imageReplyMetadata{}, nil, fmt.Errorf("close metadata part: %w", closeErr)
	}

	payloads, err := readImageReplyPayloads(reader, len(metadata.Images))
	if err != nil {
		return imageReplyMetadata{}, nil, fmt.Errorf("read image parts: %w", err)
	}

	return metadata, payloads, nil
}

func readImageReplyPayloads(reader *multipart.Reader, expected int) ([][]byte, error) {
	payloads := make([][]byte, 0, expected)

	for {
		part, partErr := reader.NextPart()
		if errors.Is(partErr, io.EOF) {
			return payloads, nil
		}

		if partErr != nil {
			return nil, fmt.Errorf("read image part: %w", partErr)
		}

		if part.FormName() != testImageMultipartForm {
			return nil, fmt.Errorf("image form name: %q", part.FormName())
		}

		payload, readErr := io.ReadAll(part)
		if readErr != nil {
			return nil, fmt.Errorf("read image payload: %w", readErr)
		}

		payloads = append(payloads, payload)

		if closeErr := part.Close(); closeErr != nil {
			return nil, fmt.Errorf("close image part: %w", closeErr)
		}
	}
}

func writeReissueResponse(t *testing.T, w http.ResponseWriter, response reissueResponse) {
	t.Helper()

	if response.statusCode >= http.StatusBadRequest {
		w.WriteHeader(response.statusCode)

		payload := map[string]string{"message": "clientRequestId conflict"}

		if response.code != "" {
			payload["code"] = response.code
		}

		if err := jsonv2.MarshalWrite(w, payload); err != nil {
			t.Errorf("encode conflict response: %v", err)
		}

		return
	}

	accepted := iris.ReplyAcceptedResponse{
		Success:   true,
		Delivery:  testImageDeliverySent,
		RequestID: "reply-request-1",
		Room:      captureTestRoomID,
		Type:      "image",
	}

	if response.duplicate {
		duplicate := true

		accepted.Duplicate = &duplicate
	}

	w.WriteHeader(http.StatusAccepted)

	if err := jsonv2.MarshalWrite(w, accepted); err != nil {
		t.Errorf("encode accepted response: %v", err)
	}
}

func respondConflict(failed map[string]string, duplicate map[string]bool) func(string) reissueResponse {
	return func(clientRequestID string) reissueResponse {
		if code, ok := failed[clientRequestID]; ok {
			return reissueResponse{statusCode: http.StatusConflict, code: code}
		}

		return reissueResponse{statusCode: http.StatusAccepted, duplicate: duplicate[clientRequestID]}
	}
}

func reissueImageCommand() bottypes.ImageReplyCommand {
	return bottypes.ImageReplyCommand{
		RoomID:          captureTestRoomID,
		ImageData:       []byte{0x89, 'P', 'N', 'G', 0x0D, 0x0A, 0x1A, 0x0A, 0x01},
		MIMEType:        testMIMEImagePNG,
		ClientRequestID: testImageReplyBase,
	}
}

func newReissueImageSender(t *testing.T, server *httptest.Server) *ConfirmedIrisImageReplySender {
	t.Helper()

	return NewConfirmedIrisImageReplySender(
		testutil.NewIrisClient(t, server, ""),
		slog.New(slog.DiscardHandler),
	)
}
