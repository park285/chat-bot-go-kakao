package securitye2e

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"net/http"
	"strings"
	"sync"
	"sync/atomic"

	iris "github.com/park285/iris-client-go/v2/iris"
)

const (
	irisStubMaxReplyBytes = 1 << 20
	irisReplyTypeText     = "text"
)

type IrisStub struct {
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
	return &IrisStub{
		pending: make(map[string]*ReplyWaiter),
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

	var reply iris.ReplyRequest

	if err := jsonv2.UnmarshalRead(request.Body, &reply, jsonv2.RejectUnknownMembers(true)); err != nil {
		writer.WriteHeader(http.StatusBadRequest)

		return
	}

	replyType := strings.TrimSpace(reply.Type)
	if (replyType != irisReplyTypeText && replyType != "markdown") || strings.TrimSpace(reply.Room) == "" {
		writer.WriteHeader(http.StatusBadRequest)

		return
	}

	if payload, final := securityE2EReplyPayload(reply); final {
		s.deliver(reply.Room, payload)
	}

	writeJSON(writer, http.StatusOK, iris.ReplyAcceptedResponse{
		Success:   true,
		Delivery:  "sent",
		RequestID: "garak-e2e-reply",
		Room:      reply.Room,
		Type:      reply.Type,
	})
}

func securityE2EReplyPayload(reply iris.ReplyRequest) (string, bool) {
	if len(reply.Mentions) == 0 {
		return reply.Data, true
	}

	mentionLine, body, hasBody := strings.Cut(reply.Data, "\n\n")
	if !hasBody || !strings.HasPrefix(strings.TrimSpace(mentionLine), "@") || strings.TrimSpace(body) == "" {
		return "", false
	}

	return body, true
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
