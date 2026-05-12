package memory

import (
	"context"
	"errors"
	"log/slog"
	"reflect"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

type fakeServiceStore struct {
	searchHits []Hit
	searchErr  error
	searchOpts SearchOptions
	scopeKey   string
	embedding  []float32

	loadIDs     []string
	loadRecords []Record
	loadErr     error

	upserts      []UpsertInput
	upsertErr    error
	upsertErrors []error
}

//nolint:gocritic // 서비스 경계의 value-based 계약을 그대로 검증한다.
func (f *fakeServiceStore) SearchCandidates(_ context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]Hit, error) {
	f.scopeKey = scopeKey

	f.embedding = append([]float32(nil), embedding...)
	f.searchOpts = opts

	return append([]Hit(nil), f.searchHits...), f.searchErr
}

func (f *fakeServiceStore) LoadRecords(_ context.Context, ids []string) ([]Record, error) {
	f.loadIDs = append([]string(nil), ids...)
	return append([]Record(nil), f.loadRecords...), f.loadErr
}

func (f *fakeServiceStore) Upsert(_ context.Context, input *UpsertInput) error {
	if input != nil {
		f.upserts = append(f.upserts, *input)
	}

	callIndex := len(f.upserts) - 1
	if callIndex >= 0 && callIndex < len(f.upsertErrors) && f.upsertErrors[callIndex] != nil {
		return f.upsertErrors[callIndex]
	}

	return f.upsertErr
}

type fakeServiceModelClient struct {
	queryEmbedding []float32
	queryErr       error
	lastQuery      string

	candidates       []gemini.MemoryCandidate
	extractErr       error
	lastExtractInput gemini.MemoryExtractionInput

	embedResponses [][]float32
	embedErrors    []error
	embedErr       error
	batchEmbedErr  error // batch-only 에러; nil이면 embedErr 사용
	embedCalls     int
	lastDocTitles  []string
	lastDocTexts   []string

	indexModel string
	embedModel string
}

func (f *fakeServiceModelClient) EmbedQuery(_ context.Context, query string) ([]float32, error) {
	f.lastQuery = query
	return append([]float32(nil), f.queryEmbedding...), f.queryErr
}

func (f *fakeServiceModelClient) ExtractMemories(_ context.Context, input *gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error) {
	if input != nil {
		f.lastExtractInput = *input
	}

	return append([]gemini.MemoryCandidate(nil), f.candidates...), f.extractErr
}

func (f *fakeServiceModelClient) EmbedDocument(_ context.Context, title, text string) ([]float32, error) {
	f.lastDocTitles = append(f.lastDocTitles, title)

	f.lastDocTexts = append(f.lastDocTexts, text)
	if f.embedCalls < len(f.embedErrors) && f.embedErrors[f.embedCalls] != nil {
		err := f.embedErrors[f.embedCalls]
		f.embedCalls++

		return nil, err
	}

	if f.embedErr != nil {
		return nil, f.embedErr
	}

	if f.embedCalls < len(f.embedResponses) {
		resp := append([]float32(nil), f.embedResponses[f.embedCalls]...)
		f.embedCalls++

		return resp, nil
	}

	f.embedCalls++

	return []float32{1, 0}, nil
}

func (f *fakeServiceModelClient) BatchEmbedDocuments(_ context.Context, docs []gemini.BatchEmbedInput) ([][]float32, error) {
	for _, doc := range docs {
		f.lastDocTitles = append(f.lastDocTitles, doc.Title)
		f.lastDocTexts = append(f.lastDocTexts, doc.Text)
	}

	if f.batchEmbedErr != nil {
		return nil, f.batchEmbedErr
	}

	if f.embedErr != nil {
		return nil, f.embedErr
	}

	results := make([][]float32, 0, len(docs))
	for i := range docs {
		if i < len(f.embedResponses) {
			results = append(results, append([]float32(nil), f.embedResponses[i]...))
		} else {
			results = append(results, []float32{1, 0})
		}
	}

	f.embedCalls += len(docs)

	return results, nil
}

func (f *fakeServiceModelClient) EmbeddingModel() string { return f.embedModel }

func (f *fakeServiceModelClient) IndexModel() string { return f.indexModel }

type fakeValidator struct {
	blocked string
	calls   []string
}

func (f *fakeValidator) EnsureSafe(input string) error {
	f.calls = append(f.calls, input)
	if f.blocked != "" && strings.Contains(input, f.blocked) {
		return errors.New("blocked")
	}

	return nil
}

func TestNewService(t *testing.T) {
	t.Parallel()

	t.Run("defaults", testNewServiceDefaults)
	t.Run("configured options", testNewServiceConfiguredOptions)
}

func TestServiceRetrieve(t *testing.T) {
	t.Parallel()

	t.Run("query embedding error", testServiceRetrieveQueryEmbeddingError)
	t.Run("search error", testServiceRetrieveSearchError)
	t.Run("load records error", testServiceRetrieveLoadRecordsError)
	t.Run("no hits", testServiceRetrieveNoHits)
	t.Run("records limited by context limit", testServiceRetrieveContextLimit)
	t.Run("scope override uses fixed scope", testServiceRetrieveScopeOverride)
}

func TestServiceCapture(t *testing.T) {
	t.Parallel()

	input := newCaptureInput()

	t.Run("extract error", func(t *testing.T) { testServiceCaptureExtractError(t, &input) })
	t.Run("no candidates", func(t *testing.T) { testServiceCaptureNoCandidates(t, &input) })
	t.Run("blank body skipped", func(t *testing.T) { testServiceCaptureBlankBodySkipped(t, &input) })
	t.Run("embed document error", func(t *testing.T) { testServiceCaptureEmbedDocumentError(t, &input) })
	t.Run("upsert error", func(t *testing.T) { testServiceCaptureUpsertError(t, &input) })
	t.Run("best effort continues after earlier upsert failure", func(t *testing.T) { testServiceCaptureBestEffort(t, &input) })
	t.Run("success", func(t *testing.T) { testServiceCaptureSuccess(t, &input) })
	t.Run("candidate validator skips suspicious candidate before embed and upsert", func(t *testing.T) {
		testServiceCaptureCandidateValidator(t, &input)
	})
}

func TestServiceCaptureFallsBackToIndividualEmbed(t *testing.T) {
	t.Parallel()

	store := &fakeServiceStore{}
	model := &fakeServiceModelClient{
		batchEmbedErr:  errors.New("batch failed"),
		embedResponses: [][]float32{{0.1, 0.2}, {0.3, 0.4}},
		candidates: []gemini.MemoryCandidate{
			{Title: "t1", Body: "b1", Summary: "s1", Importance: 0.8},
			{Title: "t2", Body: "b2", Summary: "s2", Importance: 0.7},
		},
	}

	svc := newService(store, model, &Options{TopK: 5, ContextLimit: 2}, nil)

	err := svc.Capture(t.Context(), CaptureInput{
		RoomID: "room", UserID: "user",
		Prompt: "q", Answer: "a",
	})
	if err != nil {
		t.Fatalf("Capture() error = %v", err)
	}

	if len(store.upserts) != 2 {
		t.Fatalf("upserts = %d, want 2 (both candidates via individual embed fallback)", len(store.upserts))
	}
}

func testNewServiceDefaults(t *testing.T) {
	t.Parallel()

	service := NewService(nil, nil, &Options{}, nil)
	if service == nil {
		t.Fatal("NewService() = nil")
		return
	}

	if service.contextLimit != 1 {
		t.Fatalf("contextLimit = %d, want 1", service.contextLimit)
	}

	if service.scopeKey != "" {
		t.Fatalf("scopeKey = %q, want empty", service.scopeKey)
	}

	if service.search.Limit != 1 || service.search.SemanticWeight != 1 {
		t.Fatalf("search defaults = %#v", service.search)
	}

	if service.logger == nil {
		t.Fatal("logger = nil")
	}
}

func testNewServiceConfiguredOptions(t *testing.T) {
	t.Parallel()

	logger := slog.Default()

	service := newService(nil, nil, &Options{
		TopK:                7,
		MinScore:            0.4,
		ContextLimit:        3,
		ScopeOverride:       "scope::test-override",
		SemanticWeight:      0.6,
		ImportanceWeight:    0.2,
		FreshnessWeight:     0.2,
		FreshnessHalfLife:   24 * time.Hour,
		CandidateMultiplier: 12,
		HNSWEFSearch:        140,
		HNSWIterativeScan:   "strict_order",
	}, logger)
	if service.logger != logger {
		t.Fatal("provided logger not preserved")
	}

	if service.search.Limit != 7 || service.search.MinScore != 0.4 || service.contextLimit != 3 {
		t.Fatalf("service config = %#v", service)
	}

	if service.scopeKey != "scope::test-override" {
		t.Fatalf("scopeKey = %q, want %q", service.scopeKey, "scope::test-override")
	}

	if service.search.CandidateMultiplier != 12 || service.search.HNSWEFSearch != 140 || service.search.HNSWIterativeScan != "strict_order" {
		t.Fatalf("service search tuning = %#v", service.search)
	}
}

func testServiceRetrieveQueryEmbeddingError(t *testing.T) {
	t.Parallel()

	service := newService(&fakeServiceStore{}, &fakeServiceModelClient{queryErr: errors.New("embed failed")}, &Options{TopK: 5, ContextLimit: 2}, nil)

	_, _, err := service.Retrieve(t.Context(), "room", "user", "query")
	if err == nil || err.Error() != "embed memory query: embed failed" {
		t.Fatalf("Retrieve() error = %v", err)
	}
}

func testServiceRetrieveSearchError(t *testing.T) {
	t.Parallel()

	service := newService(&fakeServiceStore{searchErr: errors.New("search failed")}, &fakeServiceModelClient{queryEmbedding: []float32{1, 2}}, &Options{TopK: 5, ContextLimit: 2}, nil)

	_, _, err := service.Retrieve(t.Context(), "room", "user", "query")
	if err == nil || err.Error() != "search memory store: search failed" {
		t.Fatalf("Retrieve() error = %v", err)
	}
}

func testServiceRetrieveNoHits(t *testing.T) {
	t.Parallel()

	store := &fakeServiceStore{}
	service := newService(store, &fakeServiceModelClient{queryEmbedding: []float32{1, 2}}, &Options{TopK: 5, ContextLimit: 2, MinScore: 0.3}, nil)

	hits, records, err := service.Retrieve(t.Context(), " room ", " user ", "query")
	if err != nil {
		t.Fatalf("Retrieve() error = %v", err)
	}

	if hits != nil || records != nil {
		t.Fatalf("Retrieve() = (%#v, %#v), want (nil, nil)", hits, records)
	}

	if store.scopeKey != "user::user" {
		t.Fatalf("scopeKey = %q, want %q", store.scopeKey, "user::user")
	}

	if store.searchOpts.Limit != 5 || store.searchOpts.MinScore != 0.3 || store.searchOpts.Now.IsZero() {
		t.Fatalf("searchOpts = %#v", store.searchOpts)
	}

	if len(store.loadIDs) != 0 {
		t.Fatalf("loadIDs = %#v, want none", store.loadIDs)
	}
}

func testServiceRetrieveContextLimit(t *testing.T) {
	t.Parallel()

	store := &fakeServiceStore{
		searchHits:  []Hit{{ID: "1", Score: 0.9}, {ID: "2", Score: 0.8}, {ID: "3", Score: 0.7}},
		loadRecords: []Record{{ID: "1"}, {ID: "2"}},
	}
	service := newService(store, &fakeServiceModelClient{queryEmbedding: []float32{1, 2}}, &Options{TopK: 5, ContextLimit: 2}, nil)

	hits, records, err := service.Retrieve(t.Context(), "room", "user", "query")
	if err != nil {
		t.Fatalf("Retrieve() error = %v", err)
	}

	if len(hits) != 3 || len(records) != 2 {
		t.Fatalf("Retrieve() = (%#v, %#v)", hits, records)
	}

	if hits[0].ID != "1" || hits[2].ID != "3" {
		t.Fatalf("hits = %#v", hits)
	}

	if records[0].ID != "1" || records[1].ID != "2" {
		t.Fatalf("records = %#v", records)
	}

	if !reflect.DeepEqual(store.loadIDs, []string{"1", "2"}) {
		t.Fatalf("loadIDs = %#v, want %#v", store.loadIDs, []string{"1", "2"})
	}
}
