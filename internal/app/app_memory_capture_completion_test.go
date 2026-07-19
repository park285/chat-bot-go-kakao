package app

import (
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

//nolint:wsl_v5 // publish 결과와 fake ledger 상태를 인접 검증한다.
func TestAgentMemoryCapturePublisherCompletesEmptyCapture(t *testing.T) {
	t.Parallel()

	store := &fakeAgentMemoryStore{}
	publisher := &agentMemoryCapturePublisher{
		store: store, extractor: &fakeMemoryExtractor{}, validator: &fakeMemoryCandidateValidator{},
	}
	request := &memcapture.CaptureRequest{CaptureID: "cap-empty", RoomID: testRoomID, UserID: testUserID, When: time.Now()}

	if err := publisher.Publish(t.Context(), request); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}
	if !store.captureRuns[request.CaptureID] || len(store.batchCalls) != 1 || len(store.batchCalls[0]) != 0 {
		t.Fatalf("empty capture state = completed:%v batches:%#v", store.captureRuns[request.CaptureID], store.batchCalls)
	}
}

//nolint:wsl_v5 // guard rejection과 zero-record completion을 함께 검증한다.
func TestAgentMemoryCapturePublisherCompletesAllRejectedCapture(t *testing.T) {
	t.Parallel()

	store := &fakeAgentMemoryStore{}
	publisher := &agentMemoryCapturePublisher{
		store: store,
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{{
			Title: "blocked", Summary: testMemorySummary, Body: "reject-sentinel", Importance: 0.5,
		}}},
		validator: &fakeMemoryCandidateValidator{blockSubstring: "reject-sentinel", decision: promptguard.DecisionBlock},
	}
	request := &memcapture.CaptureRequest{CaptureID: "cap-rejected", RoomID: testRoomID, UserID: testUserID, When: time.Now()}

	if err := publisher.Publish(t.Context(), request); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}
	if !store.captureRuns[request.CaptureID] || len(store.upserts) != 0 {
		t.Fatalf("rejected capture state = completed:%v upserts:%#v", store.captureRuns[request.CaptureID], store.upserts)
	}
}
