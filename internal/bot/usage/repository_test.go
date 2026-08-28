package usage

import (
	"math"
	"testing"
	"time"
)

func TestCanonicalTokens(t *testing.T) {
	tests := []struct {
		name                 string
		total, input, output int64
		want                 int64
		wantErr              bool
	}{
		{name: "total is authoritative", total: 9, input: 100, output: 200, want: 9},
		{name: "negative component rejected with total", total: 9, input: -1, wantErr: true},
		{name: "components fallback", input: 4, output: 5, want: 9},
		{name: "zero usage", want: 0},
		{name: "negative total", total: -1, wantErr: true},
		{name: "negative component", input: -1, wantErr: true},
		{name: "overflow", input: math.MaxInt64, output: 1, wantErr: true},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			got, err := CanonicalTokens(test.total, test.input, test.output)
			if (err != nil) != test.wantErr {
				t.Fatalf("CanonicalTokens() error = %v, wantErr %v", err, test.wantErr)
			}

			if got != test.want {
				t.Fatalf("CanonicalTokens() = %d, want %d", got, test.want)
			}
		})
	}
}

func TestKSTDateUsesMidnightBoundary(t *testing.T) {
	before := kstDate(time.Date(2026, time.July, 18, 14, 59, 59, 0, time.UTC))
	after := kstDate(time.Date(2026, time.July, 18, 15, 0, 0, 0, time.UTC))

	if before.Day() != 18 || after.Day() != 19 {
		t.Fatalf("KST dates = %v and %v, want July 18 and 19", before, after)
	}
}

func TestRepositoryRejectsInvalidInputsBeforeDatabase(t *testing.T) {
	repository := NewRepository(nil)

	for _, input := range []struct {
		messageID string
		userID    string
		tokens    int64
	}{
		{messageID: "", userID: "user-1", tokens: 1},
		{messageID: "message:1", userID: "", tokens: 1},
		{messageID: "message:1", userID: "user-1", tokens: -1},
		{messageID: "message:1", userID: "user-1", tokens: 0},
	} {
		if err := repository.Record(t.Context(), input.messageID, input.userID, input.tokens); err == nil {
			t.Fatalf("Record(%q, %q, %d) error = nil", input.messageID, input.userID, input.tokens)
		}
	}

	if _, err := repository.PruneBefore(t.Context(), time.Now(), MaxPruneBatch+1); err == nil {
		t.Fatal("PruneBefore() error = nil with unavailable repository")
	}
}

func TestRepositoryWithNilPoolReportsUnavailable(t *testing.T) {
	repository := NewRepository(nil)

	if err := repository.Record(t.Context(), "message:1", "user-1", 1); err == nil {
		t.Fatal("Record() error = nil with unavailable repository")
	}

	if _, err := repository.PruneBefore(t.Context(), time.Now(), 1); err == nil {
		t.Fatal("PruneBefore() error = nil with unavailable repository")
	}
}
