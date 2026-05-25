package session

import (
	"strings"
	"testing"
)

func TestNewPGMetadataRepo_NilPool(t *testing.T) {
	t.Parallel()

	repo := NewPGMetadataRepo(nil)
	if repo == nil {
		t.Fatal("NewPGMetadataRepo(nil) returned nil, want non-nil struct")
	}

	if repo.pool != nil {
		t.Fatal("NewPGMetadataRepo(nil).pool is non-nil, want nil")
	}
}

func TestPGMetadataRepo_NilReceiverPanics(t *testing.T) {
	t.Parallel()

	var repo *PGMetadataRepo

	ctx := t.Context()

	// nil receiver 호출 시 pool 역참조로 panic이 발생해야 한다.
	calls := []struct {
		name string
		fn   func()
	}{
		{"Bootstrap", func() { _ = repo.Bootstrap(ctx) }},
		{"Upsert", func() { _ = repo.Upsert(ctx, &SessionMetadata{}) }},
		{"GetBySessionIDs", func() { _, _ = repo.GetBySessionIDs(ctx, []string{"x"}) }},
		{"GetBySeq", func() { _, _ = repo.GetBySeq(ctx, "r", "u", 1) }},
		{"Delete", func() { _ = repo.Delete(ctx, "x") }},
		{"SetPinned", func() { _ = repo.SetPinned(ctx, "x", true) }},
		{"NextSeq", func() { _, _ = repo.NextSeq(ctx, "r", "u") }},
		{"UpdateModel", func() { _ = repo.UpdateModel(ctx, "x", "m") }},
		{"UpdateTemperature", func() { _ = repo.UpdateTemperature(ctx, "x", nil) }},
		{"IncrementTurnCount", func() { _ = repo.IncrementTurnCount(ctx, "x", "p") }},
		{"UpdateSummary", func() { _ = repo.UpdateSummary(ctx, "x", "s") }},
		{"ResetTurnCount", func() { _ = repo.ResetTurnCount(ctx, "x") }},
		{"CountPinned", func() { _, _ = repo.CountPinned(ctx, "r", "u") }},
	}

	for _, tc := range calls {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			defer func() {
				if r := recover(); r == nil {
					t.Fatal("expected panic on nil receiver, got none")
				}
			}()

			tc.fn()
		})
	}
}

func TestPGMetadataRepo_GetBySessionIDs_EmptySlice(t *testing.T) {
	t.Parallel()

	// nil pool — empty input short-circuits before pool 접근
	repo := NewPGMetadataRepo(nil)

	got, err := repo.GetBySessionIDs(t.Context(), nil)
	if err != nil {
		t.Fatalf("GetBySessionIDs(nil) error = %v, want nil", err)
	}

	if got != nil {
		t.Fatalf("GetBySessionIDs(nil) = %v, want nil", got)
	}

	got, err = repo.GetBySessionIDs(t.Context(), []string{})
	if err != nil {
		t.Fatalf("GetBySessionIDs([]) error = %v, want nil", err)
	}

	if got != nil {
		t.Fatalf("GetBySessionIDs([]) = %v, want nil", got)
	}
}

func TestTruncatePreview(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name     string
		input    string
		maxRunes int
		want     string
	}{
		{"empty", "", 40, ""},
		{"within_limit", "hello", 40, "hello"},
		{"exact_limit", "abcd", 4, "abcd"},
		{"over_limit", "abcde", 4, "abcd"},
		{"multibyte_within", "가나다", 3, "가나다"},
		{"multibyte_over", "가나다라", 3, "가나다"},
		{"whitespace_trimmed", "  hello  ", 40, "hello"},
		{"whitespace_then_truncate", "  abcde  ", 4, "abcd"},
		{"zero_max", "hello", 0, ""},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := truncatePreview(tc.input, tc.maxRunes)
			if got != tc.want {
				t.Fatalf("truncatePreview(%q, %d) = %q, want %q", tc.input, tc.maxRunes, got, tc.want)
			}
		})
	}
}

func TestDDLNotEmpty(t *testing.T) {
	t.Parallel()

	if strings.TrimSpace(DDL) == "" {
		t.Fatal("DDL constant is empty")
	}

	if !strings.Contains(DDL, "session_metadata") {
		t.Fatal("DDL does not reference session_metadata table")
	}
}

func TestErrMetadataNotFoundSentinel(t *testing.T) {
	t.Parallel()

	if ErrMetadataNotFound == nil {
		t.Fatal("ErrMetadataNotFound is nil")
	}

	if ErrMetadataNotFound.Error() == "" {
		t.Fatal("ErrMetadataNotFound.Error() is empty")
	}
}
