package securitye2e

import (
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"net/http"
	"strings"
	"sync"
	"sync/atomic"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/shared-go/pkg/workerconfig"
)

const (
	irisStubWorkerProfileID = "chatbotgo-garak-e2e"
	irisStubMaxReplyBytes   = 1 << 20
	irisReplyTypeText       = "text"
)

type IrisStub struct {
	diagnostics []byte

	mu        sync.Mutex
	pending   map[string]*ReplyWaiter
	discarded atomic.Int64
}

type ReplyWaiter struct {
	stub *IrisStub
	room string
	ch   chan string
}

func NewIrisStub() (*IrisStub, error) {
	profile := workerconfig.DefaultIrisBotWebhookWorkerProfile()

	profile.ProfileID = irisStubWorkerProfileID

	diagnostics, err := json.Marshal(map[string]any{
		"state": "running",
		"workers": map[string]any{
			"webhook": map[string]any{
				"webhookPipeline": map[string]any{
					"profileEnabled": true,
					"profileVersion": profile.Version,
					"profileId":      profile.ProfileID,
					"profileHash":    profile.ProfileHash(),
					"workerProfile":  json.RawMessage(profile.CanonicalJSON()),
				},
			},
		},
	})
	if err != nil {
		return nil, fmt.Errorf("marshal Iris stub diagnostics: %w", err)
	}

	return &IrisStub{
		diagnostics: diagnostics,
		pending:     make(map[string]*ReplyWaiter),
	}, nil
}

func (s *IrisStub) RegisterReply(room string) (*ReplyWaiter, error) {
	room = strings.TrimSpace(room)
	if room == "" {
		return nil, errors.New("reply room is required")
	}

	waiter := &ReplyWaiter{stub: s, room: room, ch: make(chan string, 1)}
	s.mu.Lock()
	defer s.mu.Unlock()

	if _, exists := s.pending[room]; exists {
		return nil, errors.New("reply room is already pending")
	}

	s.pending[room] = waiter

	return waiter, nil
}

func (w *ReplyWaiter) Wait(ctx context.Context) (string, error) {
	if w == nil || w.stub == nil {
		return "", errors.New("reply waiter is not initialized")
	}

	if ctx == nil {
		ctx = context.Background()
	}

	defer w.stub.removeWaiter(w)

	select {
	case reply := <-w.ch:
		return reply, nil
	case <-ctx.Done():
		return "", fmt.Errorf("wait for Iris stub reply: %w", ctx.Err())
	}
}

func (w *ReplyWaiter) Cancel() {
	if w == nil || w.stub == nil {
		return
	}

	w.stub.removeWaiter(w)
}

func (s *IrisStub) PendingReplies() int {
	s.mu.Lock()
	defer s.mu.Unlock()

	return len(s.pending)
}

func (s *IrisStub) DiscardedReplies() int64 {
	return s.discarded.Load()
}

func (s *IrisStub) ServeHTTP(writer http.ResponseWriter, request *http.Request) {
	switch request.URL.Path {
	case "/ready":
		if request.Method != http.MethodGet {
			writer.WriteHeader(http.StatusMethodNotAllowed)

			return
		}

		writer.WriteHeader(http.StatusOK)
	case "/diagnostics/runtime":
		if request.Method != http.MethodGet {
			writer.WriteHeader(http.StatusMethodNotAllowed)

			return
		}

		writer.Header().Set("Content-Type", "application/json")
		writer.WriteHeader(http.StatusOK)

		_, _ = writer.Write(s.diagnostics)
	case "/reply":
		s.serveReply(writer, request)
	default:
		http.NotFound(writer, request)
	}
}

func (s *IrisStub) serveReply(writer http.ResponseWriter, request *http.Request) {
	if request.Method != http.MethodPost {
		writer.WriteHeader(http.StatusMethodNotAllowed)

		return
	}

	if !hasIrisControlSignature(request.Header) {
		writer.WriteHeader(http.StatusUnauthorized)

		return
	}

	request.Body = http.MaxBytesReader(writer, request.Body, irisStubMaxReplyBytes)

	decoder := json.NewDecoder(request.Body)
	decoder.DisallowUnknownFields()

	var reply iris.ReplyRequest

	if err := decoder.Decode(&reply); err != nil || requireReplyJSONEOF(decoder) != nil {
		writer.WriteHeader(http.StatusBadRequest)

		return
	}

	replyType := strings.TrimSpace(reply.Type)
	if (replyType != irisReplyTypeText && replyType != "markdown") || strings.TrimSpace(reply.Room) == "" {
		writer.WriteHeader(http.StatusBadRequest)

		return
	}

	if len(reply.Mentions) == 0 {
		s.deliver(reply.Room, reply.Data)
	}

	writeJSON(writer, http.StatusOK, iris.ReplyAcceptedResponse{
		Success:   true,
		Delivery:  "sent",
		RequestID: "garak-e2e-reply",
		Room:      reply.Room,
		Type:      reply.Type,
	})
}

func requireReplyJSONEOF(decoder *json.Decoder) error {
	var trailing any

	if err := decoder.Decode(&trailing); errors.Is(err, io.EOF) {
		return nil
	} else if err != nil {
		return fmt.Errorf("decode trailing Iris reply data: %w", err)
	}

	return errors.New("multiple JSON values")
}

func hasIrisControlSignature(header http.Header) bool {
	return strings.TrimSpace(header.Get(iris.HeaderIrisTimestamp)) != "" &&
		strings.TrimSpace(header.Get(iris.HeaderIrisNonce)) != "" &&
		strings.TrimSpace(header.Get(iris.HeaderIrisSignature)) != "" &&
		strings.TrimSpace(header.Get(iris.HeaderIrisBodySHA256)) != ""
}

func (s *IrisStub) deliver(room, reply string) {
	room = strings.TrimSpace(room)

	s.mu.Lock()

	waiter, exists := s.pending[room]
	if exists {
		delete(s.pending, room)
	}

	s.mu.Unlock()

	if !exists {
		s.discarded.Add(1)

		return
	}

	select {
	case waiter.ch <- reply:
	default:
		s.discarded.Add(1)
	}
}

func (s *IrisStub) removeWaiter(waiter *ReplyWaiter) {
	s.mu.Lock()
	defer s.mu.Unlock()

	if current := s.pending[waiter.room]; current == waiter {
		delete(s.pending, waiter.room)
	}
}
