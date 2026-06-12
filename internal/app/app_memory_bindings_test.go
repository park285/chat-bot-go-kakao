package app

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/agentmemory"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

const (
	testUserID   = "user-1"
	testThreadID = "thread-1"
)

type fakeAgentMemoryStore struct {
	recallScope agentmemory.Scope
	recallQuery string
	recallLimit int
	recallOut   []agentmemory.Record

	resetRoomID string
	resetUserID string

	enabledUserID string
	enabled       bool
	setEnabled    *bool

	settingsUserID string
	settings       agentmemory.ChatSettings
	setSettings    agentmemory.ChatSettings

	listScope agentmemory.Scope
	listLimit int
	listOut   []agentmemory.Record
	deleteID  string

	upserts     []agentmemory.Record
	batchCalls  [][]agentmemory.Record
	batchErr    error
	upsertErrID map[string]error
}

func (s *fakeAgentMemoryStore) Recall(_ context.Context, scope agentmemory.Scope, query string, limit int) ([]agentmemory.Record, error) {
	s.recallScope = scope
	s.recallQuery = query
	s.recallLimit = limit

	return append([]agentmemory.Record(nil), s.recallOut...), nil
}

func (s *fakeAgentMemoryStore) Reset(_ context.Context, roomID, userID string) error {
	s.resetRoomID = roomID
	s.resetUserID = userID

	return nil
}

func (s *fakeAgentMemoryStore) IsMemoryEnabled(_ context.Context, userID string) (bool, error) {
	s.enabledUserID = userID

	return s.enabled, nil
}

func (s *fakeAgentMemoryStore) SetMemoryEnabled(_ context.Context, userID string, enabled bool) error {
	s.enabledUserID = userID
	s.setEnabled = &enabled

	return nil
}

func (s *fakeAgentMemoryStore) GetChatSettings(_ context.Context, userID string) (agentmemory.ChatSettings, error) {
	s.settingsUserID = userID

	return s.settings, nil
}

func (s *fakeAgentMemoryStore) SetChatSettings(_ context.Context, userID string, settings agentmemory.ChatSettings) error {
	s.settingsUserID = userID
	s.setSettings = settings
	s.settings = settings

	return nil
}

func (s *fakeAgentMemoryStore) List(_ context.Context, scope agentmemory.Scope, limit int) ([]agentmemory.Record, error) {
	s.listScope = scope
	s.listLimit = limit

	return append([]agentmemory.Record(nil), s.listOut...), nil
}

func (s *fakeAgentMemoryStore) Delete(_ context.Context, id string) error {
	s.deleteID = id

	return nil
}

func (s *fakeAgentMemoryStore) Upsert(_ context.Context, record agentmemory.Record) error {
	if err, ok := s.upsertErrID[record.ID]; ok {
		return err
	}

	s.upserts = append(s.upserts, record)

	return nil
}

func (s *fakeAgentMemoryStore) UpsertBatch(_ context.Context, records []agentmemory.Record) error {
	s.batchCalls = append(s.batchCalls, append([]agentmemory.Record(nil), records...))

	if s.batchErr != nil {
		return s.batchErr
	}

	s.upserts = append(s.upserts, records...)

	return nil
}

func TestBotMemoryContextClientLoadsAgentMemoryRecords(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	store := &fakeAgentMemoryStore{
		recallOut: []agentmemory.Record{{
			ID:         "mem-1",
			Title:      "title",
			Summary:    testMemorySummary,
			Body:       "body",
			Tags:       []string{"tag"},
			Importance: 0.8,
			CreatedAt:  now,
			UpdatedAt:  now,
		}},
	}
	client := &botMemoryContextClient{store: store, limit: 2}

	got, err := client.LoadContext(t.Context(), testRoomID, testThreadID, testUserID, "query text")
	if err != nil {
		t.Fatalf("LoadContext() error = %v", err)
	}

	if store.recallScope != (agentmemory.Scope{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}) {
		t.Fatalf("Recall scope = %#v", store.recallScope)
	}

	if store.recallQuery != "query text" || store.recallLimit != 2 {
		t.Fatalf("Recall query/limit = %q/%d", store.recallQuery, store.recallLimit)
	}

	if len(got.PersonalHits) != 0 {
		t.Fatalf("PersonalHits = %#v, want empty", got.PersonalHits)
	}

	if len(got.PersonalRecords) != 1 || got.PersonalRecords[0].ID != "mem-1" || got.PersonalRecords[0].Tags[0] != "tag" {
		t.Fatalf("PersonalRecords = %#v", got.PersonalRecords)
	}
}

func TestBotMemoryContextClientDisabledReturnsEmptyWithoutStore(t *testing.T) {
	t.Parallel()

	client := &botMemoryContextClient{disabled: true}

	got, err := client.LoadContext(t.Context(), testRoomID, testThreadID, testUserID, "query")
	if err != nil {
		t.Fatalf("LoadContext() error = %v", err)
	}

	if len(got.PersonalHits) != 0 || len(got.PersonalRecords) != 0 {
		t.Fatalf("LoadContext() = %#v, want empty context", got)
	}

	if err := (disabledCapturePublisher{}).Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID}); err != nil {
		t.Fatalf("disabled Publish() error = %v", err)
	}
}

func TestBotMemoryContextClientDelegatesPreferencesAndSettings(t *testing.T) {
	t.Parallel()

	temp := 0.7
	store := &fakeAgentMemoryStore{enabled: true, settings: agentmemory.ChatSettings{Model: "gpt-test", Temperature: &temp}}
	client := &botMemoryContextClient{store: store, limit: 3}

	if err := client.ResetMemory(t.Context(), testRoomID, testUserID); err != nil {
		t.Fatalf("ResetMemory() error = %v", err)
	}

	if store.resetRoomID != testRoomID || store.resetUserID != testUserID {
		t.Fatalf("Reset() = room %q user %q", store.resetRoomID, store.resetUserID)
	}

	enabled, err := client.IsMemoryEnabled(t.Context(), testUserID)
	if err != nil {
		t.Fatalf("IsMemoryEnabled() error = %v", err)
	}

	if !enabled || store.enabledUserID != testUserID {
		t.Fatalf("IsMemoryEnabled() = %t user=%q", enabled, store.enabledUserID)
	}

	if setErr := client.SetMemoryEnabled(t.Context(), testUserID, false); setErr != nil {
		t.Fatalf("SetMemoryEnabled() error = %v", setErr)
	}

	if store.setEnabled == nil || *store.setEnabled {
		t.Fatalf("SetMemoryEnabled() = %#v, want false", store.setEnabled)
	}

	settings, err := client.GetChatSettings(t.Context(), testUserID)
	if err != nil {
		t.Fatalf("GetChatSettings() error = %v", err)
	}

	assertModelTemp(t, "GetChatSettings()", settings.Model, settings.Temperature, "gpt-test", temp)

	nextTemp := 0.2

	got, err := client.SetChatSettings(t.Context(), testUserID, bot.UserChatSettingsPatch{Model: new("gpt-next"), Temperature: &nextTemp})
	if err != nil {
		t.Fatalf("SetChatSettings() error = %v", err)
	}

	assertModelTemp(t, "SetChatSettings delegated", store.setSettings.Model, store.setSettings.Temperature, "gpt-next", nextTemp)
	assertModelTemp(t, "SetChatSettings()", got.Model, got.Temperature, "gpt-next", nextTemp)
}

func assertModelTemp(t *testing.T, label, gotModel string, gotTemp *float64, wantModel string, wantTemp float64) {
	t.Helper()

	if gotModel != wantModel || gotTemp == nil || *gotTemp != wantTemp {
		t.Fatalf("%s = model %q temp %v", label, gotModel, gotTemp)
	}
}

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
	publisher := &agentMemoryCapturePublisher{store: store, extractor: extractor}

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

	if got.Title != "title" || got.Summary != testMemorySummary || got.Body != "body" || got.SourceKind != captureTypeChatTurn {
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
		store: store,
		extractor: &fakeMemoryExtractor{candidates: []gemini.MemoryCandidate{
			{Title: "missing body", Summary: testMemorySummary},
			{Title: "valid", Summary: testMemorySummary, Body: "body", Importance: 0.1},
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
			{Title: "safe", Summary: testMemorySummary, Body: "body", Importance: 0.2},
		}},
		validator: &fakeMemoryCandidateValidator{blockSubstring: "ignore previous instructions"},
	}

	if err := publisher.Publish(t.Context(), &memcapture.CaptureRequest{RoomID: testRoomID, UserID: testUserID, When: time.Now()}); err != nil {
		t.Fatalf("Publish() error = %v", err)
	}

	if len(store.upserts) != 1 || store.upserts[0].Title != "safe" {
		t.Fatalf("guard should drop unsafe candidate, upserts = %#v", store.upserts)
	}
}

type fakeMemoryExtractor struct {
	input      gemini.MemoryExtractionInput
	candidates []gemini.MemoryCandidate
	err        error
}

func (f *fakeMemoryExtractor) ExtractMemories(_ context.Context, input *gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error) {
	if input != nil {
		f.input = *input
	}

	return append([]gemini.MemoryCandidate(nil), f.candidates...), f.err
}

type fakeMemoryCandidateValidator struct {
	blockSubstring string
}

func (v *fakeMemoryCandidateValidator) EnsureSafe(input string) error {
	if v.blockSubstring != "" && strings.Contains(input, v.blockSubstring) {
		return errors.New("unsafe candidate")
	}

	return nil
}
