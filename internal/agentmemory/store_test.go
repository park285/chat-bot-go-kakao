package agentmemory

import (
	"math"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

const testSourceKindChatTurn = "chat_turn"

func TestScopeKeyPrefersUserAndFallsBackToRoom(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		scope Scope
		want  string
	}{
		{
			name:  "user scope",
			scope: Scope{RoomID: " room-1 ", UserID: " user-1 "},
			want:  "user::user-1",
		},
		{
			name:  "room fallback",
			scope: Scope{RoomID: " room-1 "},
			want:  "room::room-1",
		},
		{
			name:  "empty scope",
			scope: Scope{},
			want:  "",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := tt.scope.Key(); got != tt.want {
				t.Fatalf("Scope.Key() = %q, want %q", got, tt.want)
			}
		})
	}
}

func TestRecordConvertsToMemcaptureRecordOneToOne(t *testing.T) {
	t.Parallel()

	createdAt := time.Date(2026, time.June, 3, 8, 0, 0, 0, time.UTC)
	updatedAt := createdAt.Add(2 * time.Hour)

	record := Record{
		ID:         "mem-1",
		ScopeKey:   "user::user-1",
		RoomID:     "room-1",
		UserID:     "user-1",
		ThreadID:   "thread-1",
		Title:      "title",
		Summary:    "summary",
		Body:       "body",
		Tags:       []string{"preference", "language"},
		Importance: 0.75,
		SourceKind: testSourceKindChatTurn,
		Score:      0.9,
		CreatedAt:  createdAt,
		UpdatedAt:  updatedAt,
	}

	got := record.ToMemcaptureRecord()
	want := memcapture.Record{
		ID:         record.ID,
		Title:      record.Title,
		Summary:    record.Summary,
		Body:       record.Body,
		Tags:       []string{"preference", "language"},
		Importance: record.Importance,
		CreatedAt:  record.CreatedAt,
		UpdatedAt:  record.UpdatedAt,
	}

	if !equalMemcaptureRecord(got, want) {
		t.Fatalf("ToMemcaptureRecord() = %#v, want %#v", got, want)
	}

	record.Tags[0] = "mutated"
	if got.Tags[0] != "preference" {
		t.Fatalf("ToMemcaptureRecord() tags alias source slice, got %#v", got.Tags)
	}

	from := FromMemcaptureRecord(Scope{RoomID: "room-1", UserID: "user-1", ThreadID: "thread-1"}, testSourceKindChatTurn, got)
	if from.ID != record.ID || from.ScopeKey != "user::user-1" || from.RoomID != "room-1" ||
		from.UserID != "user-1" || from.ThreadID != "thread-1" || from.SourceKind != testSourceKindChatTurn {
		t.Fatalf("FromMemcaptureRecord() = %#v, want scope/source fields populated", from)
	}
}

func TestRankCandidatesBlendsQueryScoreImportanceAndRecency(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	candidates := []rankCandidate{
		{
			record: Record{ID: "recent-important", Importance: 1.0, UpdatedAt: now.Add(-1 * time.Hour)},
			text:   0.20,
		},
		{
			record: Record{ID: "text-match", Importance: 0.2, UpdatedAt: now.Add(-30 * 24 * time.Hour)},
			text:   0.95,
		},
		{
			record: Record{ID: "weak", Importance: 0.1, UpdatedAt: now.Add(-10 * 24 * time.Hour)},
			text:   0.10,
		},
	}

	got := rankCandidates(candidates, rankOptions{
		Limit:             2,
		QueryPresent:      true,
		Now:               now,
		FreshnessHalfLife: 30 * 24 * time.Hour,
	})

	if len(got) != 2 {
		t.Fatalf("rankCandidates() len = %d, want 2", len(got))
	}

	if got[0].ID != "text-match" {
		t.Fatalf("rankCandidates()[0].ID = %q, want text-match", got[0].ID)
	}

	if !(got[0].Score > got[1].Score) {
		t.Fatalf("rankCandidates() scores = %.6f, %.6f; want descending", got[0].Score, got[1].Score)
	}

	wantScore := (0.95*0.60 + 0.2*0.20 + 0.5*0.20) / (0.60 + 0.20 + 0.20)
	if math.Abs(got[0].Score-wantScore) > 1e-9 {
		t.Fatalf("rankCandidates()[0].Score = %.12f, want %.12f", got[0].Score, wantScore)
	}
}

func TestRankCandidatesWithoutQueryUsesRecency(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	candidates := []rankCandidate{
		{record: Record{ID: "old-important", Importance: 1.0, UpdatedAt: now.Add(-30 * 24 * time.Hour)}},
		{record: Record{ID: "new", Importance: 0.1, UpdatedAt: now.Add(-1 * time.Hour)}},
		{record: Record{ID: "middle", Importance: 0.5, UpdatedAt: now.Add(-24 * time.Hour)}},
	}

	got := rankCandidates(candidates, rankOptions{
		Limit:             2,
		Now:               now,
		FreshnessHalfLife: 30 * 24 * time.Hour,
	})

	if len(got) != 2 {
		t.Fatalf("rankCandidates() len = %d, want 2", len(got))
	}

	if got[0].ID != "new" || got[1].ID != "middle" {
		t.Fatalf("rankCandidates() order = [%s %s], want [new middle]", got[0].ID, got[1].ID)
	}
}

func TestEscapeLikePatternEscapesMetacharacters(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
		want  string
	}{
		{name: "plain text untouched", input: "kimchi recipe", want: "kimchi recipe"},
		{name: "percent escaped", input: "100% done", want: `100\% done`},
		{name: "underscore escaped", input: "user_id", want: `user\_id`},
		{name: "backslash escaped first", input: `a\b`, want: `a\\b`},
		{name: "mixed metacharacters", input: `\%_`, want: `\\\%\_`},
		{name: "empty string", input: "", want: ""},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := escapeLikePattern(tt.input); got != tt.want {
				t.Fatalf("escapeLikePattern(%q) = %q, want %q", tt.input, got, tt.want)
			}
		})
	}
}

func TestShouldUseTrigramRecallRejectsDegenerateQueries(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		query string
		want  bool
	}{
		{name: "empty", query: "", want: false},
		{name: "whitespace only", query: "   ", want: false},
		{name: "single korean rune", query: "안", want: false},
		{name: "single ascii rune", query: "a", want: false},
		{name: "single rune with surrounding space", query: " a ", want: false},
		{name: "two korean runes", query: "안녕", want: true},
		{name: "two ascii runes", query: "ab", want: true},
		{name: "long query", query: "kimchi recipe", want: true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := shouldUseTrigramRecall(tt.query); got != tt.want {
				t.Fatalf("shouldUseTrigramRecall(%q) = %v, want %v", tt.query, got, tt.want)
			}
		})
	}
}

func equalMemcaptureRecord(a, b memcapture.Record) bool {
	if a.ID != b.ID || a.Title != b.Title || a.Summary != b.Summary || a.Body != b.Body ||
		a.Importance != b.Importance || !a.CreatedAt.Equal(b.CreatedAt) || !a.UpdatedAt.Equal(b.UpdatedAt) {
		return false
	}

	if len(a.Tags) != len(b.Tags) {
		return false
	}

	for i := range a.Tags {
		if a.Tags[i] != b.Tags[i] {
			return false
		}
	}

	return true
}
