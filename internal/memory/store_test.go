package memory

import (
	"math"
	"reflect"
	"slices"
	"strings"
	"testing"
	"time"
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

	gotA := hashContent(testScope, " title ", " summary ", " body ")
	gotB := hashContent(testScope, fieldTitle, fieldSummary, fieldBody)
	gotC := hashContent(testScope, fieldTitle, fieldSummary, "other")
	gotD := hashContent(testScope, "other", fieldSummary, fieldBody)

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
		Title:       fieldTitle,
		Summary:     fieldSummary,
		Body:        fieldBody,
		Tags:        []string{"a", "b"},
		Importance:  0.8,
		SourceKind:  captureTypeChatTurn,
		EmbedModel:  testEmbedModel,
		IndexModel:  testIndexModel,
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
		fieldTitle,
		fieldSummary,
		fieldBody,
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

	normalized := opts.normalized()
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

	result, shouldMigrate, err = normalizeMigrationRequest(testScope, testScope)
	if err != nil {
		t.Fatalf("normalizeMigrationRequest(equal scopes) error = %v, want nil", err)
	}

	if shouldMigrate {
		t.Fatal("normalizeMigrationRequest(equal scopes) shouldMigrate = true, want false")
	}

	if result.FromScope != testScope || result.ToScope != testScope {
		t.Fatalf("normalizeMigrationRequest(equal scopes) result = %#v, want preserved trimmed scopes", result)
	}

	if _, _, err := normalizeMigrationRequest("", testScope); err == nil {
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

	validModes := []string{"relaxed_order", searchStrategyStrictOrder, "off"}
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
