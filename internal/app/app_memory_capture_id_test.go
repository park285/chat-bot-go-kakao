package app

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

func captureIDTestRecordIDs(t *testing.T, input *memcapture.CaptureRequest) []string {
	t.Helper()

	p := &agentMemoryCapturePublisher{validator: &fakeMemoryCandidateValidator{}}
	candidates := []gemini.MemoryCandidate{
		{Title: "title-1", Summary: "summary-1", Body: "body-1"},
		{Title: "title-2", Summary: "summary-2", Body: "body-2"},
	}

	records, err := p.capturedRecords(input, candidates)
	if err != nil {
		t.Fatalf("capturedRecords() error = %v", err)
	}

	if len(records) != len(candidates) {
		t.Fatalf("capturedRecords() len = %d, want %d", len(records), len(candidates))
	}

	ids := make([]string, 0, len(records))
	for i := range records {
		if records[i].ID == "" {
			t.Fatalf("record %d has empty ID", i)
		}

		ids = append(ids, records[i].ID)
	}

	return ids
}

func TestCapturedRecordIDsDeterministicWithoutCaptureID(t *testing.T) {
	t.Parallel()

	input := &memcapture.CaptureRequest{
		RoomID: "room-1",
		UserID: "user-1",
		Prompt: "고양이 이름 기억해",
		When:   time.Date(2026, time.July, 10, 3, 4, 5, 0, time.UTC),
	}

	first := captureIDTestRecordIDs(t, input)
	second := captureIDTestRecordIDs(t, input)

	for i := range first {
		if first[i] != second[i] {
			t.Fatalf("record %d ID not deterministic: %q vs %q (retry of the same capture must upsert the same rows)", i, first[i], second[i])
		}
	}

	if first[0] == first[1] {
		t.Fatalf("candidate IDs collide within one capture: %q", first[0])
	}

	other := *input

	other.Prompt = "강아지 이름 기억해"

	otherIDs := captureIDTestRecordIDs(t, &other)
	if otherIDs[0] == first[0] {
		t.Fatalf("different prompts produced the same record ID %q", first[0])
	}
}

func TestCapturedRecordIDsUseCaptureIDWhenPresent(t *testing.T) {
	t.Parallel()

	input := &memcapture.CaptureRequest{
		CaptureID: "cap-123",
		RoomID:    "room-1",
		UserID:    "user-1",
		Prompt:    "p",
		When:      time.Date(2026, time.July, 10, 3, 4, 5, 0, time.UTC),
	}

	ids := captureIDTestRecordIDs(t, input)
	if ids[0] != "cap-123-1" || ids[1] != "cap-123-2" {
		t.Fatalf("IDs = %v, want capture-id derived cap-123-1/cap-123-2", ids)
	}
}

func TestCanonicalMessageRetryUsesSameCaptureRecordIDs(t *testing.T) {
	t.Parallel()

	captureID := memcapture.CanonicalCaptureID("message:canonical-retry")
	if captureID == "" || captureID != memcapture.CanonicalCaptureID(" message:canonical-retry ") {
		t.Fatalf("CanonicalCaptureID() = %q, want stable non-empty ID", captureID)
	}

	if captureID == memcapture.CanonicalCaptureID("message:other") {
		t.Fatalf("different canonical messages produced the same capture ID %q", captureID)
	}

	first := captureIDTestRecordIDs(t, &memcapture.CaptureRequest{CaptureID: captureID})
	second := captureIDTestRecordIDs(t, &memcapture.CaptureRequest{CaptureID: captureID})

	for i := range first {
		if first[i] != second[i] {
			t.Fatalf("record %d ID changed across retry: %q vs %q", i, first[i], second[i])
		}
	}
}

//nolint:wsl_v5 // first commit과 changed retry를 한 흐름에서 비교한다.
func TestCanonicalMessageCommittedRetrySkipsReExtraction(t *testing.T) {
	t.Parallel()

	store := &fakeAgentMemoryStore{}
	extractor := &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
		{Title: "title-1", Summary: "summary-1", Body: "body-1"},
		{Title: "title-2", Summary: "summary-2", Body: "body-2"},
	}}
	publisher := &agentMemoryCapturePublisher{
		store: store, validator: &fakeMemoryCandidateValidator{},
		extractor: extractor,
	}
	request := &memcapture.CaptureRequest{
		CaptureID: memcapture.CanonicalCaptureID("message:republish"),
		RoomID:    testRoomID, UserID: testUserID, When: time.Now().UTC(),
	}

	if err := publisher.Publish(t.Context(), request); err != nil {
		t.Fatalf("first Publish() error = %v", err)
	}

	extractor.candidates = []gemini.MemoryCandidate{{Title: "different", Summary: "different", Body: "different"}}
	if err := publisher.Publish(t.Context(), request); err != nil {
		t.Fatalf("retry Publish() error = %v", err)
	}

	if extractor.calls != 1 || len(store.batchCalls) != 1 || len(store.batchCalls[0]) != 2 {
		t.Fatalf("retry work = extractor calls %d, batches %#v; want first committed result only", extractor.calls, store.batchCalls)
	}
}
