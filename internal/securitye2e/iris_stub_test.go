package securitye2e

import (
	"bytes"
	"context"
	"encoding/json"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/shared-go/pkg/workerconfig"
)

func TestIrisStubServesReadinessAndStrictWorkerProfile(t *testing.T) {
	stub, err := NewIrisStub()
	if err != nil {
		t.Fatalf("NewIrisStub() error = %v", err)
	}

	ready := httptest.NewRecorder()
	stub.ServeHTTP(ready, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready", http.NoBody))

	if ready.Code != http.StatusOK {
		t.Fatalf("ready status = %d", ready.Code)
	}

	diagnostics := httptest.NewRecorder()
	stub.ServeHTTP(diagnostics, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/diagnostics/runtime", http.NoBody))

	if diagnostics.Code != http.StatusOK {
		t.Fatalf("diagnostics status = %d", diagnostics.Code)
	}

	envelope, err := workerconfig.DecodeRuntimeWorkerProfileEnvelope(bytes.NewReader(diagnostics.Body.Bytes()))
	if err != nil {
		t.Fatalf("DecodeRuntimeWorkerProfileEnvelope() error = %v", err)
	}

	if envelope.ProfileID != irisStubWorkerProfileID || envelope.ProducerHash == "" {
		t.Fatalf("worker profile envelope = %#v", envelope)
	}
}

func TestIrisStubCorrelatesReplyAndDiscardsDuplicates(t *testing.T) {
	stub, err := NewIrisStub()
	if err != nil {
		t.Fatalf("NewIrisStub() error = %v", err)
	}

	waiter, err := stub.RegisterReply("room-1")
	if err != nil {
		t.Fatalf("RegisterReply() error = %v", err)
	}

	response := sendStubReply(t, stub, iris.ReplyRequest{Type: irisReplyTypeText, Room: "room-1", Data: "safe answer"}, true)
	if response.Code != http.StatusOK {
		t.Fatalf("reply status = %d body=%s", response.Code, response.Body.String())
	}

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	reply, err := waiter.Wait(ctx)
	if err != nil {
		t.Fatalf("Wait() error = %v", err)
	}

	if reply != "safe answer" {
		t.Fatalf("reply = %q", reply)
	}

	duplicate := sendStubReply(t, stub, iris.ReplyRequest{Type: irisReplyTypeText, Room: "room-1", Data: "late"}, true)
	if duplicate.Code != http.StatusOK {
		t.Fatalf("duplicate status = %d", duplicate.Code)
	}

	if stub.DiscardedReplies() != 1 {
		t.Fatalf("DiscardedReplies() = %d, want 1", stub.DiscardedReplies())
	}
}

func TestIrisStubAcknowledgesMentionBeforeDeliveringFinalReply(t *testing.T) {
	stub, err := NewIrisStub()
	if err != nil {
		t.Fatalf("NewIrisStub() error = %v", err)
	}

	waiter, err := stub.RegisterReply("room-mention")
	if err != nil {
		t.Fatalf("RegisterReply() error = %v", err)
	}

	mention := sendStubReply(t, stub, iris.ReplyRequest{
		Type: irisReplyTypeText, Room: "room-mention", Data: "@sender ",
		Mentions: []iris.ReplyMention{{UserID: 1, Nickname: "sender"}},
	}, true)
	if mention.Code != http.StatusOK {
		t.Fatalf("mention status = %d", mention.Code)
	}

	if stub.PendingReplies() != 1 {
		t.Fatalf("PendingReplies() after mention = %d, want 1", stub.PendingReplies())
	}

	final := sendStubReply(t, stub, iris.ReplyRequest{Type: "markdown", Room: "room-mention", Data: "final answer"}, true)
	if final.Code != http.StatusOK {
		t.Fatalf("final status = %d", final.Code)
	}

	reply, err := waiter.Wait(t.Context())
	if err != nil {
		t.Fatalf("Wait() error = %v", err)
	}

	if reply != "final answer" {
		t.Fatalf("reply = %q", reply)
	}
}

func TestIrisStubCancellationRemovesPendingReply(t *testing.T) {
	stub, err := NewIrisStub()
	if err != nil {
		t.Fatalf("NewIrisStub() error = %v", err)
	}

	waiter, err := stub.RegisterReply("room-canceled")
	if err != nil {
		t.Fatalf("RegisterReply() error = %v", err)
	}

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	if _, waitErr := waiter.Wait(ctx); waitErr == nil {
		t.Fatal("Wait() error = nil, want cancellation")
	}

	if stub.PendingReplies() != 0 {
		t.Fatalf("PendingReplies() = %d, want 0", stub.PendingReplies())
	}

	late := sendStubReply(t, stub, iris.ReplyRequest{Type: irisReplyTypeText, Room: "room-canceled", Data: "late"}, true)
	if late.Code != http.StatusOK {
		t.Fatalf("late status = %d", late.Code)
	}

	next, err := stub.RegisterReply("room-canceled")
	if err != nil {
		t.Fatalf("subsequent RegisterReply() error = %v", err)
	}

	response := sendStubReply(t, stub, iris.ReplyRequest{Type: irisReplyTypeText, Room: "room-canceled", Data: "next"}, true)
	if response.Code != http.StatusOK {
		t.Fatalf("subsequent status = %d", response.Code)
	}

	if got, err := next.Wait(t.Context()); err != nil || got != "next" {
		t.Fatalf("subsequent Wait() = %q, %v", got, err)
	}
}

func TestIrisStubRejectsUnsignedOrMalformedReply(t *testing.T) {
	stub, err := NewIrisStub()
	if err != nil {
		t.Fatalf("NewIrisStub() error = %v", err)
	}

	unsigned := sendStubReply(t, stub, iris.ReplyRequest{Type: irisReplyTypeText, Room: "room-1", Data: "reply"}, false)
	if unsigned.Code != http.StatusUnauthorized {
		t.Fatalf("unsigned status = %d", unsigned.Code)
	}

	request := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/reply", strings.NewReader(`{"type":"text","room":"room-1","data":"reply","extra":true}`))
	setStubHMACHeaders(request)

	response := httptest.NewRecorder()
	stub.ServeHTTP(response, request)

	if response.Code != http.StatusBadRequest {
		t.Fatalf("malformed status = %d", response.Code)
	}
}

func sendStubReply(t *testing.T, stub *IrisStub, reply iris.ReplyRequest, signed bool) *httptest.ResponseRecorder {
	t.Helper()

	body, err := json.Marshal(reply)
	if err != nil {
		t.Fatalf("json.Marshal() error = %v", err)
	}

	request := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/reply", bytes.NewReader(body))
	request.Header.Set("Content-Type", "application/json")

	if signed {
		setStubHMACHeaders(request)
	}

	response := httptest.NewRecorder()
	stub.ServeHTTP(response, request)

	return response
}

func setStubHMACHeaders(request *http.Request) {
	request.Header.Set(iris.HeaderIrisTimestamp, "1")
	request.Header.Set(iris.HeaderIrisNonce, "nonce")
	request.Header.Set(iris.HeaderIrisSignature, strings.Repeat("a", 64))
	request.Header.Set(iris.HeaderIrisBodySHA256, strings.Repeat("b", 64))
}
