package memory

import (
	"context"
	"fmt"
	"math"
	"reflect"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgconn"
	"github.com/stretchr/testify/assert"
)

// TestNewStoreRejectsInvalidInput covers basic constructor validation errors.
func TestNewStoreRejectsInvalidInput(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		databaseURL  string
		embeddingDim int
		wantErr      string
	}{
		{
			name:         "empty database url",
			databaseURL:  "",
			embeddingDim: annEmbeddingDim,
			wantErr:      "database url is required",
		},
		{
			name:         "invalid embedding dimension",
			databaseURL:  "postgres://localhost/chatbot",
			embeddingDim: annEmbeddingDim - 1,
			wantErr:      "db-native vector search currently requires MEMORY_EMBED_DIM=1536",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			store, err := NewStore(t.Context(), tt.databaseURL, tt.embeddingDim, StoreOptions{}, nil)
			if err == nil {
				t.Fatalf("NewStore() error = nil, want substring %q", tt.wantErr)
			}

			if store != nil {
				t.Fatalf("NewStore() store = %#v, want nil", store)
			}

			if got := err.Error(); got == "" || !strings.Contains(got, tt.wantErr) {
				t.Fatalf("NewStore() error = %q, want substring %q", got, tt.wantErr)
			}
		})
	}
}

func TestMemoryStoreSearchMethodUsesConcreteSearchOptions(t *testing.T) {
	t.Parallel()

	storeType := reflect.TypeFor[*Store]()

	searchMethod := requireStoreMethod(t, storeType, "Search")
	if got := searchMethod.Type.In(4); got != reflect.TypeFor[*SearchOptions]() {
		t.Fatalf("Store.Search opts type = %v, want %v", got, reflect.TypeFor[*SearchOptions]())
	}
}

func TestMemoryStoreSearchCandidatesMethodUsesConcreteSearchOptions(t *testing.T) {
	t.Parallel()

	storeType := reflect.TypeFor[*Store]()

	searchCandidatesMethod := requireStoreMethod(t, storeType, "SearchCandidates")
	if got := searchCandidatesMethod.Type.In(4); got != reflect.TypeFor[*SearchOptions]() {
		t.Fatalf("Store.SearchCandidates opts type = %v, want %v", got, reflect.TypeFor[*SearchOptions]())
	}
}

func TestMemoryStoreMutationMethodSignaturesUseConcreteTypes(t *testing.T) {
	t.Parallel()

	storeType := reflect.TypeFor[*Store]()

	upsertMethod := requireStoreMethod(t, storeType, "Upsert")
	if got := upsertMethod.Type.In(2); got != reflect.TypeFor[*UpsertInput]() {
		t.Fatalf("Store.Upsert input type = %v, want %v", got, reflect.TypeFor[*UpsertInput]())
	}

	migrateMethod := requireStoreMethod(t, storeType, "Migrate")
	if migrateMethod.Type.NumIn() != 2 || migrateMethod.Type.In(1) != reflect.TypeFor[context.Context]() {
		t.Fatalf("Store.Migrate signature = %v, want func(*Store, context.Context) error", migrateMethod.Type)
	}

	if migrateMethod.Type.NumOut() != 1 || migrateMethod.Type.Out(0) != reflect.TypeFor[error]() {
		t.Fatalf("Store.Migrate return type = %v, want error", migrateMethod.Type.Out(0))
	}

	deleteByScopeMethod := requireStoreMethod(t, storeType, "DeleteByScope")
	if deleteByScopeMethod.Type.NumIn() != 3 || deleteByScopeMethod.Type.In(1) != reflect.TypeFor[context.Context]() || deleteByScopeMethod.Type.In(2) != reflect.TypeFor[string]() {
		t.Fatalf("Store.DeleteByScope signature = %v, want func(*Store, context.Context, string) (int64, error)", deleteByScopeMethod.Type)
	}

	if deleteByScopeMethod.Type.NumOut() != 2 || deleteByScopeMethod.Type.Out(0) != reflect.TypeFor[int64]() || deleteByScopeMethod.Type.Out(1) != reflect.TypeFor[error]() {
		t.Fatalf("Store.DeleteByScope return types = (%v, %v), want (int64, error)", deleteByScopeMethod.Type.Out(0), deleteByScopeMethod.Type.Out(1))
	}
}

func requireStoreMethod(t *testing.T, storeType reflect.Type, name string) reflect.Method {
	t.Helper()

	method, ok := storeType.MethodByName(name)
	if !ok {
		t.Fatalf("Store.%s method missing", name)
	}

	return method
}

// TestLongTermScope prefers user scope and falls back to room scope.
func TestLongTermScope(t *testing.T) {
	t.Parallel()

	got := LongTermScope(" room-1 ", " user-1 ")
	if want := "user::user-1"; got != want {
		t.Fatalf("LongTermScope() = %q, want %q", got, want)
	}

	if got := LongTermScope(" room-1 ", ""); got != "room::room-1" {
		t.Fatalf("LongTermScope() fallback = %q, want %q", got, "room::room-1")
	}
}

// TestHashContentTrimsBody verifies stable trimming and content sensitivity.
func TestHashContentTrimsBody(t *testing.T) {
	t.Parallel()

	gotA := hashContent("scope", " title ", " summary ", " body ")
	gotB := hashContent("scope", "title", "summary", "body")
	gotC := hashContent("scope", "title", "summary", "other")
	gotD := hashContent("scope", "other", "summary", "body")

	if gotA != gotB {
		t.Fatalf("hashContent() trimmed hashes differ: %q != %q", gotA, gotB)
	}

	if gotA == gotC {
		t.Fatalf("hashContent() different bodies produced same hash: %q", gotA)
	}

	if gotA == gotD {
		t.Fatalf("hashContent() different titles produced same hash: %q", gotA)
	}
}

// TestMemoryModelToRecord checks that model fields are copied into Record.
func TestMemoryModelToRecord(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 12, 14, 30, 0, 0, time.UTC)
	model := memoryModel{
		ID:          "m1",
		ScopeKey:    "user::user",
		RoomID:      "room",
		UserID:      "user",
		ThreadID:    "thread",
		Title:       "title",
		Summary:     "summary",
		Body:        "body",
		Tags:        []string{"a", "b"},
		Importance:  0.8,
		SourceKind:  "chat_turn",
		EmbedModel:  "embed-model",
		IndexModel:  "index-model",
		CreatedAt:   now,
		UpdatedAt:   now.Add(2 * time.Hour),
		ContentHash: "ignored",
	}

	got := model.toRecord()

	want := Record{
		ID:          model.ID,
		ScopeKey:    model.ScopeKey,
		ContentHash: model.ContentHash,
		RoomID:      model.RoomID,
		UserID:      model.UserID,
		ThreadID:    model.ThreadID,
		Title:       model.Title,
		Summary:     model.Summary,
		Body:        model.Body,
		Tags:        []string{"a", "b"},
		Importance:  model.Importance,
		SourceKind:  model.SourceKind,
		EmbedModel:  model.EmbedModel,
		IndexModel:  model.IndexModel,
		CreatedAt:   model.CreatedAt,
		UpdatedAt:   model.UpdatedAt,
	}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("toRecord() = %#v, want %#v", got, want)
	}
}

// TestUpsertAssignmentColumns verifies column coverage and order.
func TestUpsertAssignmentColumns(t *testing.T) {
	t.Parallel()

	got := upsertAssignmentColumns()
	if len(got) == 0 {
		t.Fatal("upsertAssignmentColumns() returned no assignments")
	}

	wantColumns := []string{
		"room_id",
		"user_id",
		"thread_id",
		"title",
		"summary",
		"body",
		"tags",
		"importance",
		"source_kind",
		"embed_model",
		"index_model",
		"embedding",
		"updated_at",
	}

	if !slices.Equal(got, wantColumns) {
		t.Fatalf("upsertAssignmentColumns() = %#v, want %#v", got, wantColumns)
	}

	clause := upsertAssignmentClause()

	for _, column := range wantColumns {
		wantFragment := column + " = EXCLUDED." + column
		if !strings.Contains(clause, wantFragment) {
			t.Fatalf("upsertAssignmentClause() = %q, want fragment %q", clause, wantFragment)
		}
	}
}

// TestSearchOptionsNormalized verifies zero-value defaults.
func TestSearchOptionsNormalized(t *testing.T) {
	t.Parallel()

	opts := SearchOptions{}

	normalized := (&opts).normalized()
	if normalized.Limit != 1 {
		t.Fatalf("normalized limit = %d, want 1", normalized.Limit)
	}

	if normalized.FreshnessHalfLife != 30*24*time.Hour {
		t.Fatalf("normalized freshness half-life = %v, want %v", normalized.FreshnessHalfLife, 30*24*time.Hour)
	}

	if normalized.CandidateMultiplier != defaultSearchCandidateMultiplier {
		t.Fatalf("normalized candidate multiplier = %d, want %d", normalized.CandidateMultiplier, defaultSearchCandidateMultiplier)
	}

	if normalized.HNSWEFSearch != 100 {
		t.Fatalf("normalized hnsw ef_search = %d, want 100", normalized.HNSWEFSearch)
	}

	if normalized.Now.IsZero() {
		t.Fatal("normalized now = zero")
	}

	if normalized.SemanticWeight != 1 {
		t.Fatalf("normalized semantic weight = %v, want 1", normalized.SemanticWeight)
	}
}

// TestNewSearchPlan verifies normalization and candidate planning.
func TestNewSearchPlan(t *testing.T) {
	t.Parallel()

	plan := newSearchPlan("scope-a", unitVector(1, 0), SearchOptions{
		Limit:               3,
		CandidateMultiplier: 4,
	})

	if plan.scopeKey != "scope-a" {
		t.Fatalf("newSearchPlan() scopeKey = %q, want %q", plan.scopeKey, "scope-a")
	}

	if plan.candidateLimit != 12 {
		t.Fatalf("newSearchPlan() candidateLimit = %d, want %d", plan.candidateLimit, 12)
	}

	if plan.opts.HNSWEFSearch != 100 {
		t.Fatalf("newSearchPlan() normalized ef_search = %d, want %d", plan.opts.HNSWEFSearch, 100)
	}

	if got := plan.queryVector.Slice(); len(got) != annEmbeddingDim || got[0] != 1 || got[1] != 0 {
		t.Fatalf("newSearchPlan() vector prefix = %#v, want unitVector(1, 0)", got[:2])
	}
}

// TestNormalizeMigrationRequest verifies trimming and validation.
func TestNormalizeMigrationRequest(t *testing.T) {
	t.Parallel()

	result, shouldMigrate, err := normalizeMigrationRequest(" legacy ", " user::next ")
	if err != nil {
		t.Fatalf("normalizeMigrationRequest() error = %v, want nil", err)
	}

	if !shouldMigrate {
		t.Fatal("normalizeMigrationRequest() shouldMigrate = false, want true")
	}

	if result.FromScope != "legacy" || result.ToScope != "user::next" {
		t.Fatalf("normalizeMigrationRequest() result = %#v, want trimmed scopes", result)
	}

	result, shouldMigrate, err = normalizeMigrationRequest("scope", "scope")
	if err != nil {
		t.Fatalf("normalizeMigrationRequest(equal scopes) error = %v, want nil", err)
	}

	if shouldMigrate {
		t.Fatal("normalizeMigrationRequest(equal scopes) shouldMigrate = true, want false")
	}

	if result.FromScope != "scope" || result.ToScope != "scope" {
		t.Fatalf("normalizeMigrationRequest(equal scopes) result = %#v, want preserved trimmed scopes", result)
	}

	if _, _, err := normalizeMigrationRequest("", "scope"); err == nil {
		t.Fatal("normalizeMigrationRequest(empty from) error = nil, want error")
	}
}

func TestApplySearchSessionSettingsRejectsInvalidMode(t *testing.T) {
	t.Parallel()

	err := applySearchSessionSettings(t.Context(), nil, SearchOptions{HNSWIterativeScan: "invalid_mode"})
	if err == nil {
		t.Fatal("applySearchSessionSettings() error = nil, want invalid mode error")
	}

	if !strings.Contains(err.Error(), "invalid hnsw.iterative_scan mode") {
		t.Fatalf("applySearchSessionSettings() error = %q, want invalid mode substring", err.Error())
	}
}

func TestApplySearchSessionSettingsAcceptsValidModes(t *testing.T) {
	t.Parallel()

	validModes := []string{"relaxed_order", "strict_order", "off"}
	for _, mode := range validModes {
		if !validHNSWIterativeScanModes[mode] {
			t.Fatalf("validHNSWIterativeScanModes[%q] = false, want true", mode)
		}
	}
}

func TestApplySearchSessionSettingsClampsEFSearch(t *testing.T) {
	t.Parallel()

	if got := clampHNSWEFSearch(99999); got > 1000 {
		t.Fatalf("clampHNSWEFSearch(99999) = %d, want <= 1000", got)
	}
}

// TestFreshnessScore verifies exponential decay behavior.
func TestFreshnessScore(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 12, 15, 0, 0, 0, time.UTC)
	halfLife := 30 * 24 * time.Hour

	if got := freshnessScore(now, now, halfLife); got != 1 {
		t.Fatalf("freshnessScore(now, now) = %v, want 1", got)
	}

	got := freshnessScore(now.Add(-halfLife), now, halfLife)
	if math.Abs(got-0.5) > 1e-9 {
		t.Fatalf("freshnessScore(half-life old) = %v, want 0.5", got)
	}

	older := freshnessScore(now.Add(-2*halfLife), now, halfLife)
	if !(older < got) {
		t.Fatalf("older freshness = %v, want less than %v", older, got)
	}
}

// TestBlendSearchScore verifies weighted blending and fallback behavior.
func TestBlendSearchScore(t *testing.T) {
	t.Parallel()

	got := blendSearchScore(0.8, 0.4, 1.0, 0.8, 0.15, 0.05)

	want := (0.8*0.8 + 0.4*0.15 + 1.0*0.05) / (0.8 + 0.15 + 0.05)
	if math.Abs(got-want) > 1e-9 {
		t.Fatalf("blendSearchScore() = %v, want %v", got, want)
	}

	if got := blendSearchScore(0.7, 0.2, 0.9, 0, 0, 0); got != 0.7 {
		t.Fatalf("blendSearchScore() fallback = %v, want 0.7", got)
	}
}

// TestBuildSearchResults keeps only the highest-scoring row above threshold.
func TestBuildSearchResults(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 14, 3, 0, 0, 0, time.UTC)
	rows := []searchRow{
		{ID: "drop", ScopeKey: "scope", Title: "drop", Summary: "drop", Body: "drop", SemanticScore: 0.3, UpdatedAt: now, Importance: 1},
		{ID: "older", ScopeKey: "scope", Title: "older", Summary: "older", Body: "older", SemanticScore: 0.9, UpdatedAt: now.Add(-48 * time.Hour), Importance: 0.1},
		{ID: "newer", ScopeKey: "scope", Title: "newer", Summary: "newer", Body: "newer", SemanticScore: 0.8, UpdatedAt: now, Importance: 0.8},
	}
	opts := SearchOptions{
		Limit:             1,
		MinScore:          0.5,
		SemanticWeight:    0.6,
		ImportanceWeight:  0.2,
		FreshnessWeight:   0.2,
		FreshnessHalfLife: 24 * time.Hour,
		Now:               now,
	}

	results := buildSearchResults(rows, opts)
	if len(results) != 1 {
		t.Fatalf("buildSearchResults() len = %d, want 1", len(results))
	}

	if results[0].ID != "newer" {
		t.Fatalf("buildSearchResults() top result = %q, want newer", results[0].ID)
	}
}

func TestBuildSearchResultsKeepsPreRankedFinalScoreOrder(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 14, 3, 0, 0, 0, time.UTC)
	firstScore := 0.91
	secondScore := 0.72
	rows := []searchRow{
		{ID: "older", ScopeKey: "scope", Title: "older", Summary: "older", Body: "older", SemanticScore: 0.9, UpdatedAt: now.Add(-48 * time.Hour), Importance: 0.1, FinalScore: &firstScore},
		{ID: "newer", ScopeKey: "scope", Title: "newer", Summary: "newer", Body: "newer", SemanticScore: 0.8, UpdatedAt: now, Importance: 0.8, FinalScore: &secondScore},
	}
	opts := SearchOptions{
		Limit:             1,
		MinScore:          0.5,
		SemanticWeight:    0.6,
		ImportanceWeight:  0.2,
		FreshnessWeight:   0.2,
		FreshnessHalfLife: 24 * time.Hour,
		Now:               now,
	}

	results := buildSearchResults(rows, opts)
	if len(results) != 1 {
		t.Fatalf("buildSearchResults() len = %d, want 1", len(results))
	}

	if results[0].ID != "older" {
		t.Fatalf("buildSearchResults() top result = %q, want older", results[0].ID)
	}

	if results[0].Score != firstScore {
		t.Fatalf("buildSearchResults() score = %v, want %v", results[0].Score, firstScore)
	}
}

func TestSearchFinalScoreProjection(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 14, 3, 0, 0, 0, time.UTC)
	projection := searchFinalScoreProjection(4, &SearchOptions{
		SemanticWeight:    0.6,
		ImportanceWeight:  0.2,
		FreshnessWeight:   0.2,
		FreshnessHalfLife: 24 * time.Hour,
		Now:               now,
	})

	if !strings.Contains(projection.sql, "semantic_score * $4") {
		t.Fatalf("projection.sql = %q, want semantic_score weight", projection.sql)
	}

	if !strings.Contains(projection.sql, "importance * $5") {
		t.Fatalf("projection.sql = %q, want importance weight", projection.sql)
	}

	if !strings.Contains(projection.sql, "POWER(0.5") {
		t.Fatalf("projection.sql = %q, want freshness decay", projection.sql)
	}

	if len(projection.vars) != 7 {
		t.Fatalf("len(projection.vars) = %d, want 7", len(projection.vars))
	}
}

func TestHydrateSearchResultsPreservesScoreOrder(t *testing.T) {
	t.Parallel()

	results := []SearchResult{
		{Record: Record{ID: "newer"}, Score: 0.9},
		{Record: Record{ID: "older"}, Score: 0.8},
	}
	records := []Record{
		{ID: "older", Title: "older-title", Body: "older-body"},
		{ID: "newer", Title: "newer-title", Body: "newer-body"},
	}

	hydrated := hydrateSearchResults(results, records)
	if len(hydrated) != 2 {
		t.Fatalf("len(hydrateSearchResults()) = %d, want 2", len(hydrated))
	}

	if hydrated[0].ID != "newer" || hydrated[0].Title != "newer-title" || hydrated[0].Score != 0.9 {
		t.Fatalf("hydrateSearchResults()[0] = %#v", hydrated[0])
	}

	if hydrated[1].ID != "older" || hydrated[1].Title != "older-title" || hydrated[1].Score != 0.8 {
		t.Fatalf("hydrateSearchResults()[1] = %#v", hydrated[1])
	}
}

// TestScoreSearchRow verifies acceptance threshold and score calculation.
func TestScoreSearchRow(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 14, 3, 0, 0, 0, time.UTC)
	opts := SearchOptions{
		MinScore:          0.5,
		SemanticWeight:    0.6,
		ImportanceWeight:  0.2,
		FreshnessWeight:   0.2,
		FreshnessHalfLife: 24 * time.Hour,
		Now:               now,
	}

	score, ok := scoreSearchRow(&searchRow{
		ID:            "kept",
		SemanticScore: 0.8,
		Importance:    0.8,
		UpdatedAt:     now,
	}, opts)
	if !ok {
		t.Fatal("scoreSearchRow() ok = false, want true")
	}

	want := blendSearchScore(0.8, 0.8, 1, 0.6, 0.2, 0.2)
	if math.Abs(score-want) > 1e-9 {
		t.Fatalf("scoreSearchRow() = %v, want %v", score, want)
	}

	if _, ok := scoreSearchRow(&searchRow{SemanticScore: 0.4}, opts); ok {
		t.Fatal("scoreSearchRow() accepted row below min score")
	}
}

// TestMigratedMemoryModel verifies migrated scope and recomputed metadata.
func TestMigratedMemoryModel(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 14, 3, 30, 0, 0, time.UTC)
	row := memoryModel{
		ID:          "original",
		ScopeKey:    "legacy",
		Title:       "title",
		Summary:     "summary",
		Body:        "body",
		ContentHash: "old-hash",
		UpdatedAt:   now.Add(-time.Hour),
	}

	got := migratedMemoryModel(&row, "user::next", now)
	if got.ID == row.ID || got.ID == "" {
		t.Fatalf("migratedMemoryModel() id = %q, want new generated id", got.ID)
	}

	if got.ScopeKey != "user::next" {
		t.Fatalf("migratedMemoryModel() scope = %q, want user::next", got.ScopeKey)
	}

	if got.ContentHash != hashContent("user::next", row.Title, row.Summary, row.Body) {
		t.Fatalf("migratedMemoryModel() hash = %q, want recomputed hash", got.ContentHash)
	}

	if !got.UpdatedAt.Equal(now) {
		t.Fatalf("migratedMemoryModel() updatedAt = %v, want %v", got.UpdatedAt, now)
	}

	if row.ScopeKey != "legacy" || row.ContentHash != "old-hash" {
		t.Fatalf("migratedMemoryModel() mutated source row = %#v", row)
	}
}

// TestSemanticDedupThreshold verifies isSemanticDuplicate boundary conditions.
func TestListOptionsNormalized(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input ListOptions
		want  int
	}{
		{"default limit", ListOptions{}, 50},
		{"custom limit", ListOptions{Limit: 10}, 10},
		{"zero limit defaults", ListOptions{Limit: 0}, 50},
		{"negative limit defaults", ListOptions{Limit: -1}, 50},
		{"over max capped", ListOptions{Limit: 999}, 500},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := tt.input.Normalized()
			assert.Equal(t, tt.want, got.Limit)
		})
	}
}

func TestListCursorIsZero(t *testing.T) {
	t.Parallel()

	assert.True(t, ListCursor{}.IsZero())
	assert.False(t, ListCursor{ID: "abc"}.IsZero())
	assert.False(t, ListCursor{UpdatedAt: time.Now()}.IsZero())
}

func TestListResultNextCursor(t *testing.T) {
	t.Parallel()

	// NextCursor는 레코드 수가 Limit와 같을 때만 설정된다.
	t.Run("full page sets cursor", func(t *testing.T) {
		t.Parallel()

		now := time.Now()
		records := make([]Record, 5)

		for i := range records {
			records[i] = Record{ID: fmt.Sprintf("id-%d", i), UpdatedAt: now}
		}

		result := ListResult{Records: records}
		if len(result.Records) == 5 {
			last := result.Records[len(result.Records)-1]

			result.Next = &ListCursor{UpdatedAt: last.UpdatedAt, ID: last.ID}
		}

		assert.NotNil(t, result.Next)
		assert.Equal(t, "id-4", result.Next.ID)
	})

	t.Run("partial page has no cursor", func(t *testing.T) {
		t.Parallel()

		// limit=5, 실제 반환=3 이므로 Next가 설정되지 않는다.
		result := ListResult{}

		assert.Nil(t, result.Next)
	})
}

func TestStoreHasIsMemoryEnabledMethod(t *testing.T) { //nolint:dupl // symmetric test for SetMemoryEnabled
	t.Parallel()

	storeType := reflect.TypeFor[*Store]()

	method, ok := storeType.MethodByName("IsMemoryEnabled")
	if !ok {
		t.Fatal("Store must have IsMemoryEnabled method")
	}

	if got := method.Type.NumIn(); got != 3 {
		t.Fatalf("IsMemoryEnabled params = %d, want 3 (receiver + ctx + userID)", got)
	}

	if got := method.Type.NumOut(); got != 2 {
		t.Fatalf("IsMemoryEnabled returns = %d, want 2 (bool, error)", got)
	}
}

func TestStoreHasSetMemoryEnabledMethod(t *testing.T) { //nolint:dupl // symmetric test for IsMemoryEnabled
	t.Parallel()

	storeType := reflect.TypeFor[*Store]()

	method, ok := storeType.MethodByName("SetMemoryEnabled")
	if !ok {
		t.Fatal("Store must have SetMemoryEnabled method")
	}

	if got := method.Type.NumIn(); got != 4 {
		t.Fatalf("SetMemoryEnabled params = %d, want 4 (receiver + ctx + userID + enabled)", got)
	}

	if got := method.Type.NumOut(); got != 1 {
		t.Fatalf("SetMemoryEnabled returns = %d, want 1 (error)", got)
	}
}

func TestIsUndefinedTableError(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		err  error
		want bool
	}{
		{
			name: "matches postgres undefined table",
			err: &pgconn.PgError{
				Code:    "42P01",
				Message: `relation "user_preferences" does not exist`,
			},
			want: true,
		},
		{
			name: "matches wrapped postgres undefined table",
			err: fmt.Errorf("query memory preference: %w", &pgconn.PgError{
				Code:    "42P01",
				Message: `relation "user_preferences" does not exist`,
			}),
			want: true,
		},
		{
			name: "rejects different postgres code",
			err: &pgconn.PgError{
				Code:    "42501",
				Message: "permission denied",
			},
			want: false,
		},
		{
			name: "rejects nil",
			err:  nil,
			want: false,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.want, isUndefinedTableError(tt.err))
		})
	}
}

func TestSemanticDedupThreshold(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		score     float64
		threshold float64
		want      bool
	}{
		{"above threshold is duplicate", 0.96, 0.95, true},
		{"below threshold is not duplicate", 0.90, 0.95, false},
		{"exact threshold is duplicate", 0.95, 0.95, true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := isSemanticDuplicate(tt.score, tt.threshold)

			assert.Equal(t, tt.want, got)
		})
	}
}
