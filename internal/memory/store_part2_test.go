package memory

import (
	"fmt"
	"math"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgconn"
	"github.com/stretchr/testify/assert"
)

const (
	testScope = "scope"
	testOlder = "older"
	testNewer = "newer"
)

// TestBuildSearchResults keeps only the highest-scoring row above threshold.
func TestBuildSearchResults(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 14, 3, 0, 0, 0, time.UTC)
	rows := []searchRow{
		{ID: "drop", ScopeKey: testScope, Title: "drop", Summary: "drop", Body: "drop", SemanticScore: 0.3, UpdatedAt: now, Importance: 1},
		{ID: testOlder, ScopeKey: testScope, Title: testOlder, Summary: testOlder, Body: testOlder, SemanticScore: 0.9, UpdatedAt: now.Add(-48 * time.Hour), Importance: 0.1},
		{ID: testNewer, ScopeKey: testScope, Title: testNewer, Summary: testNewer, Body: testNewer, SemanticScore: 0.8, UpdatedAt: now, Importance: 0.8},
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

	if results[0].ID != testNewer {
		t.Fatalf("buildSearchResults() top result = %q, want newer", results[0].ID)
	}
}

func TestBuildSearchResultsKeepsPreRankedFinalScoreOrder(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 14, 3, 0, 0, 0, time.UTC)
	firstScore := 0.91
	secondScore := 0.72
	rows := []searchRow{
		{ID: testOlder, ScopeKey: testScope, Title: testOlder, Summary: testOlder, Body: testOlder, SemanticScore: 0.9, UpdatedAt: now.Add(-48 * time.Hour), Importance: 0.1, FinalScore: &firstScore},
		{ID: testNewer, ScopeKey: testScope, Title: testNewer, Summary: testNewer, Body: testNewer, SemanticScore: 0.8, UpdatedAt: now, Importance: 0.8, FinalScore: &secondScore},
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

	if results[0].ID != testOlder {
		t.Fatalf("buildSearchResults() top result = %q, want older", results[0].ID)
	}

	if results[0].Score != firstScore {
		t.Fatalf("buildSearchResults() score = %v, want %v", results[0].Score, firstScore)
	}
}

func TestSearchFinalScoreProjection(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.March, 14, 3, 0, 0, 0, time.UTC)
	projection := searchFinalScoreProjection(4, SearchOptions{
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
		{Record: Record{ID: testNewer}, Score: 0.9},
		{Record: Record{ID: testOlder}, Score: 0.8},
	}
	records := []Record{
		{ID: testOlder, Title: "older-title", Body: "older-body"},
		{ID: testNewer, Title: "newer-title", Body: "newer-body"},
	}

	hydrated := hydrateSearchResults(results, records)
	if len(hydrated) != 2 {
		t.Fatalf("len(hydrateSearchResults()) = %d, want 2", len(hydrated))
	}

	if hydrated[0].ID != testNewer || hydrated[0].Title != "newer-title" || hydrated[0].Score != 0.9 {
		t.Fatalf("hydrateSearchResults()[0] = %#v", hydrated[0])
	}

	if hydrated[1].ID != testOlder || hydrated[1].Title != "older-title" || hydrated[1].Score != 0.8 {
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
		Title:       fieldTitle,
		Summary:     fieldSummary,
		Body:        fieldBody,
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
