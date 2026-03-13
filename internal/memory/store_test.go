package memory

import (
	"context"
	"math"
	"slices"
	"strings"
	"testing"
	"time"

	"gorm.io/gorm/clause"
)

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
		tt := tt
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			store, err := NewStore(context.Background(), tt.databaseURL, tt.embeddingDim, StoreOptions{}, nil)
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
	if got.ID != model.ID ||
		got.ScopeKey != model.ScopeKey ||
		got.RoomID != model.RoomID ||
		got.UserID != model.UserID ||
		got.ThreadID != model.ThreadID ||
		got.Title != model.Title ||
		got.Summary != model.Summary ||
		got.Body != model.Body ||
		got.Importance != model.Importance ||
		got.SourceKind != model.SourceKind ||
		got.EmbedModel != model.EmbedModel ||
		got.IndexModel != model.IndexModel ||
		!got.CreatedAt.Equal(model.CreatedAt) ||
		!got.UpdatedAt.Equal(model.UpdatedAt) {
		t.Fatalf("toRecord() = %#v, want fields copied from %#v", got, model)
	}
	if len(got.Tags) != len(model.Tags) || got.Tags[0] != model.Tags[0] || got.Tags[1] != model.Tags[1] {
		t.Fatalf("toRecord() tags = %#v, want %#v", got.Tags, model.Tags)
	}
}

func TestUpsertAssignmentColumns(t *testing.T) {
	t.Parallel()

	got := upsertAssignmentColumns()
	if len(got) == 0 {
		t.Fatal("upsertAssignmentColumns() returned no assignments")
	}

	gotByColumn := make(map[string]clause.Assignment, len(got))
	for _, assignment := range got {
		gotByColumn[assignment.Column.Name] = assignment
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
	for _, column := range wantColumns {
		assignment, ok := gotByColumn[column]
		if !ok {
			t.Fatalf("upsertAssignmentColumns() missing %q in %#v", column, got)
		}
		excludedColumn, ok := assignment.Value.(clause.Column)
		if !ok {
			t.Fatalf("assignment for %q uses %T, want clause.Column", column, assignment.Value)
		}
		if excludedColumn.Table != "excluded" || excludedColumn.Name != column {
			t.Fatalf("assignment for %q = %#v, want excluded.%s", column, excludedColumn, column)
		}
	}

	gotColumns := make([]string, 0, len(got))
	for _, assignment := range got {
		gotColumns = append(gotColumns, assignment.Column.Name)
	}
	if !slices.Equal(gotColumns, wantColumns) {
		t.Fatalf("upsertAssignmentColumns() order = %#v, want %#v", gotColumns, wantColumns)
	}
}

func TestSearchOptionsNormalized(t *testing.T) {
	t.Parallel()

	opts := (SearchOptions{}).normalized()
	if opts.Limit != 1 {
		t.Fatalf("normalized limit = %d, want 1", opts.Limit)
	}
	if opts.FreshnessHalfLife != 30*24*time.Hour {
		t.Fatalf("normalized freshness half-life = %v, want %v", opts.FreshnessHalfLife, 30*24*time.Hour)
	}
	if opts.CandidateMultiplier != defaultSearchCandidateMultiplier {
		t.Fatalf("normalized candidate multiplier = %d, want %d", opts.CandidateMultiplier, defaultSearchCandidateMultiplier)
	}
	if opts.HNSWEFSearch != 100 {
		t.Fatalf("normalized hnsw ef_search = %d, want 100", opts.HNSWEFSearch)
	}
	if opts.Now.IsZero() {
		t.Fatal("normalized now = zero")
	}
	if opts.SemanticWeight != 1 {
		t.Fatalf("normalized semantic weight = %v, want 1", opts.SemanticWeight)
	}
}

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
