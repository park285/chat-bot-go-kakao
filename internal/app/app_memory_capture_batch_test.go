package app

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

func TestAgentMemoryCapturePublisherUsesBatchPath(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	store := &fakeAgentMemoryStore{}
	publisher := &agentMemoryCapturePublisher{
		store:     store,
		validator: &fakeMemoryCandidateValidator{},
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
			{Title: "t1", Summary: testMemorySummary, Body: "b1", Importance: 0.2},
			{Title: "t2", Summary: testMemorySummary, Body: "b2", Importance: 0.5},
		}},
	}

	if err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{CaptureID: "cap-1", RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, When: now}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	if len(store.batchCalls) != 1 {
		t.Fatalf("UpsertBatch calls = %d, want 1 (capture must use batch path)", len(store.batchCalls))
	}

	batched := store.batchCalls[0]
	if len(batched) != 2 {
		t.Fatalf("batched records = %d, want 2", len(batched))
	}

	// captureRecordID는 결정적: captureID + "-" + (index+1).
	if batched[0].ID != "cap-1-1" || batched[1].ID != "cap-1-2" {
		t.Fatalf("batched IDs = %q,%q, want cap-1-1,cap-1-2", batched[0].ID, batched[1].ID)
	}
}

func TestAgentMemoryCapturePublisherFallsBackToPerRecordOnBatchError(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	store := &fakeAgentMemoryStore{batchErr: errors.New("batch send failed")}
	publisher := &agentMemoryCapturePublisher{
		store:     store,
		validator: &fakeMemoryCandidateValidator{},
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
			{Title: "t1", Summary: testMemorySummary, Body: "b1", Importance: 0.2},
			{Title: "t2", Summary: testMemorySummary, Body: "b2", Importance: 0.5},
		}},
	}

	if err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{CaptureID: "cap-2", RoomID: testRoomID, UserID: testUserID, When: now}); err != nil {
		t.Fatalf("Publish() error = %v, want nil (per-record fallback succeeds)", err)
	}

	if len(store.batchCalls) != 1 {
		t.Fatalf("UpsertBatch calls = %d, want 1 attempt before fallback", len(store.batchCalls))
	}

	// batch 실패 후 동일 record들이 per-record로 재시도되어야 한다(결정적 ID로 멱등).
	if len(store.upserts) != 2 {
		t.Fatalf("per-record upserts = %d, want 2 fallback writes", len(store.upserts))
	}

	if store.upserts[0].ID != "cap-2-1" || store.upserts[1].ID != "cap-2-2" {
		t.Fatalf("fallback upsert IDs = %q,%q, want cap-2-1,cap-2-2", store.upserts[0].ID, store.upserts[1].ID)
	}
}

func TestAgentMemoryCapturePublisherFallbackPreservesPerRecordErrors(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	store := &fakeAgentMemoryStore{
		batchErr:    errors.New("batch send failed"),
		upsertErrID: map[string]error{"cap-3-2": errors.New("row 2 conflict")},
	}
	publisher := &agentMemoryCapturePublisher{
		store:     store,
		validator: &fakeMemoryCandidateValidator{},
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
			{Title: "good", Summary: testMemorySummary, Body: "b1", Importance: 0.2},
			{Title: "bad", Summary: testMemorySummary, Body: "b2", Importance: 0.5},
		}},
	}

	err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{CaptureID: "cap-3", RoomID: testRoomID, UserID: testUserID, When: now})
	if err == nil {
		t.Fatal("Publish() error = nil, want per-record error from fallback")
	}

	if strings.Contains(err.Error(), "bad") || !strings.Contains(err.Error(), "row 2 conflict") {
		t.Fatalf("Publish() error = %v, want content-free per-record context", err)
	}

	// 성공한 record는 여전히 기록돼야 한다(부분 성공 보존).
	if len(store.upserts) != 1 || store.upserts[0].ID != "cap-3-1" {
		t.Fatalf("fallback upserts = %#v, want only cap-3-1 stored", store.upserts)
	}
}
