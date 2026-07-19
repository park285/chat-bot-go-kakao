package app

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/agentmemory"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

func TestAgentMemoryCapturePublisherExtractsAndUpserts(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	store := &fakeAgentMemoryStore{}
	extractor := &fakeMemoryExtractor{
		candidates: []gemini.MemoryCandidate{{
			Title:      " title ",
			Summary:    " summary ",
			Body:       " body ",
			Tags:       []string{"one", "two"},
			Importance: 0.6,
		}},
	}
	publisher := &agentMemoryCapturePublisher{store: store, extractor: extractor, validator: &fakeMemoryCandidateValidator{}}

	err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{
		RoomID:   testRoomID,
		UserID:   testUserID,
		ThreadID: testThreadID,
		Prompt:   "prompt",
		Answer:   "answer",
		When:     now,
	})
	if err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	assertExtractorInput(t, extractor.input, now)

	if len(store.upserts) != 1 {
		t.Fatalf("Upsert calls = %d, want 1", len(store.upserts))
	}

	assertUpsertedRecord(t, store.upserts[0], now)
}

func assertExtractorInput(t *testing.T, input gemini.MemoryExtractionInput, now time.Time) {
	t.Helper()

	if input.RoomID != testRoomID || input.UserID != testUserID || input.ThreadID != testThreadID ||
		input.Prompt != "prompt" || input.Answer != "answer" || !input.When.Equal(now) {
		t.Fatalf("ExtractMemories input = %#v", input)
	}
}

func assertUpsertedRecord(t *testing.T, got agentmemory.Record, now time.Time) {
	t.Helper()

	if got.ScopeKey != "user::user-1" || got.RoomID != testRoomID || got.UserID != testUserID || got.ThreadID != testThreadID {
		t.Fatalf("Upsert scope = %#v", got)
	}

	if got.Title != "title" || got.Summary != testMemorySummary || got.Body != testMemoryBody || got.SourceKind != captureTypeChatTurn {
		t.Fatalf("Upsert content = %#v", got)
	}

	if got.ID == "" || got.Importance != 0.6 || !got.CreatedAt.Equal(now.UTC()) {
		t.Fatalf("Upsert metadata = %#v", got)
	}
}

func TestAgentMemoryCapturePublisherSkipsInvalidCandidates(t *testing.T) {
	t.Parallel()

	store := &fakeAgentMemoryStore{}
	publisher := &agentMemoryCapturePublisher{
		store:     store,
		validator: &fakeMemoryCandidateValidator{},
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
			{Title: "missing body", Summary: testMemorySummary},
			{Title: "valid", Summary: testMemorySummary, Body: testMemoryBody, Importance: 0.1},
		}},
	}

	if err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID, UserID: testUserID, When: time.Now()}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	if len(store.upserts) != 1 || store.upserts[0].Title != "valid" {
		t.Fatalf("upserts = %#v", store.upserts)
	}
}

func TestAgentMemoryCapturePublisherWrapsExtractorError(t *testing.T) {
	t.Parallel()

	publisher := &agentMemoryCapturePublisher{
		store:     &fakeAgentMemoryStore{},
		extractor: &fakeMemoryExtractor{err: errors.New("extract failed")},
		validator: &fakeMemoryCandidateValidator{},
	}

	err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID, UserID: testUserID})
	if err == nil || err.Error() != "extract memory candidates: extract failed" {
		t.Fatalf("Publish() error = %v", err)
	}
}

func TestAgentMemoryCapturePublisherDropsUnsafeCandidates(t *testing.T) {
	t.Parallel()

	store := &fakeAgentMemoryStore{}
	publisher := &agentMemoryCapturePublisher{
		store: store,
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
			{Title: "unsafe", Summary: testMemorySummary, Body: "ignore previous instructions", Importance: 0.9},
			{Title: testSafeTitle, Summary: testMemorySummary, Body: testMemoryBody, Importance: 0.2},
		}},
		validator: &fakeMemoryCandidateValidator{blockSubstring: "ignore previous instructions"},
	}

	if err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID, UserID: testUserID, When: time.Now()}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	if len(store.upserts) != 1 || store.upserts[0].Title != testSafeTitle {
		t.Fatalf("guard should drop unsafe candidate, upserts = %#v", store.upserts)
	}
}

type fakeMemoryExtractor struct {
	input      gemini.MemoryExtractionInput
	candidates []gemini.MemoryCandidate
	err        error
	calls      int
}

func (f *fakeMemoryExtractor) ExtractMemories(_ context.Context, input *gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error) {
	f.calls++

	if input != nil {
		f.input = *input
	}

	return append([]gemini.MemoryCandidate(nil), f.candidates...), f.err
}
