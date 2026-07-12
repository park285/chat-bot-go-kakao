package app

import (
	"bytes"
	"errors"
	"log/slog"
	"strings"
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

func TestAgentMemoryCapturePublisherRejectsReviewAndTagOnlyInjection(t *testing.T) {
	t.Parallel()

	var logs bytes.Buffer

	store := &fakeAgentMemoryStore{}
	validator := &fakeMemoryCandidateValidator{
		blockSubstring: "SENSITIVE_TAG_SENTINEL",
		decision:       promptguard.DecisionReview,
	}
	publisher := &agentMemoryCapturePublisher{
		store: store,
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
			{Title: "review", Summary: testMemorySummary, Body: testMemoryBody, Tags: []string{"SENSITIVE_TAG_SENTINEL"}, Importance: 0.4},
			{Title: testSafeTitle, Summary: testMemorySummary, Body: testMemoryBody, Tags: []string{"ordinary"}, Importance: 0.3},
		}},
		validator: validator,
		logger:    slog.New(slog.NewTextHandler(&logs, nil)),
	}

	if err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID, UserID: testUserID, When: time.Now()}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	if len(store.upserts) != 1 || store.upserts[0].Title != testSafeTitle {
		t.Fatalf("upserts = %#v", store.upserts)
	}

	if len(validator.requests) != 2 {
		t.Fatalf("guard requests = %d, want 2", len(validator.requests))
	}

	for _, request := range validator.requests {
		if request.Source != promptguard.SourceMemoryCandidate || request.Enforcement != promptguard.EnforcementPersistent {
			t.Fatalf("guard request = %#v", request)
		}
	}

	if strings.Contains(logs.String(), "SENSITIVE_TAG_SENTINEL") || strings.Contains(logs.String(), "review") {
		t.Fatalf("blocked candidate content leaked to logs: %s", logs.String())
	}
}

func TestAgentMemoryCapturePublisherFailsClosedWithoutGuard(t *testing.T) {
	t.Parallel()

	for _, validator := range []memoryCandidateValidator{nil, &fakeMemoryCandidateValidator{unavailable: true}} {
		store := &fakeAgentMemoryStore{}
		extractor := &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{{
			Title: testSafeTitle, Summary: testMemorySummary, Body: testMemoryBody, Importance: 0.2,
		}}}
		publisher := &agentMemoryCapturePublisher{store: store, extractor: extractor, validator: validator}
		err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID, UserID: testUserID, When: time.Now()})

		if !errors.Is(err, errMemoryCandidateValidationUnavailable) {
			t.Fatalf("Publish() error = %v, want validation unavailable", err)
		}

		if len(store.upserts) != 0 || len(store.batchCalls) != 0 {
			t.Fatalf("unavailable guard wrote memory: upserts=%d batches=%d", len(store.upserts), len(store.batchCalls))
		}
	}
}

func TestAgentMemoryCapturePublisherRejectsOversizeCandidate(t *testing.T) {
	t.Parallel()

	store := &fakeAgentMemoryStore{}
	publisher := &agentMemoryCapturePublisher{
		store: store,
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
			{Title: strings.Repeat("x", memcapture.MaxTitleRunes+1), Summary: testMemorySummary, Body: testMemoryBody, Importance: 0.2},
			{Title: testSafeTitle, Summary: testMemorySummary, Body: testMemoryBody, Importance: 0.2},
		}},
		validator: &fakeMemoryCandidateValidator{},
	}

	if err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID, UserID: testUserID, When: time.Now()}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	if len(store.upserts) != 1 || store.upserts[0].Title != testSafeTitle {
		t.Fatalf("upserts = %#v", store.upserts)
	}
}

func TestAgentMemoryCapturePublisherRejectsOversizeCandidateBatch(t *testing.T) {
	t.Parallel()

	store := &fakeAgentMemoryStore{}
	candidates := make([]gemini.MemoryCandidate, memcapture.MaxCandidates+1)

	for i := range candidates {
		candidates[i] = gemini.MemoryCandidate{Title: "title", Summary: testMemorySummary, Body: testMemoryBody, Importance: 0.2}
	}

	publisher := &agentMemoryCapturePublisher{
		store: store, extractor: &fakeMemoryExtractor{candidates: candidates}, validator: &fakeMemoryCandidateValidator{},
	}
	err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID, UserID: testUserID, When: time.Now()})

	if !errors.Is(err, memcapture.ErrInvalidMemoryDocument) {
		t.Fatalf("Publish() error = %v, want ErrInvalidMemoryDocument", err)
	}

	if len(store.upserts) != 0 || len(store.batchCalls) != 0 {
		t.Fatalf("oversize candidate batch wrote memory: upserts=%d batches=%d", len(store.upserts), len(store.batchCalls))
	}
}

type fakeMemoryCandidateValidator struct {
	blockSubstring string
	requests       []promptguard.CheckRequest
	unavailable    bool
	decision       promptguard.Decision
}

func (v *fakeMemoryCandidateValidator) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	v.requests = append(v.requests, req)
	if v.unavailable {
		return promptguard.Evaluation{}, promptguard.ErrGuardUnavailable
	}

	if v.blockSubstring != "" && strings.Contains(req.Text, v.blockSubstring) {
		decision := v.decision
		if decision == "" {
			decision = promptguard.DecisionBlock
		}

		evaluation := promptguard.Evaluation{Decision: decision}

		return evaluation, &promptguard.BlockedError{Decision: decision}
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}
