package corpus

import (
	"reflect"
	"strings"
	"testing"
	"time"
)

func TestHololiveEventHelperSignaturesUseConcreteTypes(t *testing.T) {
	t.Parallel()

	if got := reflect.TypeOf(HololiveMajorEventToUpsertInput).In(0); got != reflect.TypeFor[*HololiveMajorEvent]() {
		t.Fatalf("HololiveMajorEventToUpsertInput event type = %v, want %v", got, reflect.TypeFor[*HololiveMajorEvent]())
	}
}

func TestHololiveMajorEventToUpsertInput(t *testing.T) {
	t.Parallel()

	got := HololiveMajorEventToUpsertInput(&HololiveMajorEvent{
		ExternalID:     "ext-1",
		Type:           "news",
		Title:          "Concert Announced",
		Link:           "https://example.com/concert",
		Description:    "A new concert has been announced.",
		MembersText:    "Suisei, Miko",
		Status:         "active",
		LinkStatus:     "ok",
		PubDate:        time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC),
		EventStartDate: time.Date(2026, time.April, 1, 0, 0, 0, 0, time.UTC),
		EventEndDate:   time.Date(2026, time.April, 2, 0, 0, 0, 0, time.UTC),
	}, "", "gemini-embedding-2-preview", "gemini-3.1-flash-lite-preview", []float32{1, 2})

	if got.ScopeKey != DefaultHololiveScope {
		t.Fatalf("ScopeKey = %q, want %q", got.ScopeKey, DefaultHololiveScope)
	}

	if got.SourceKind != HololiveMajorEventSourceKind {
		t.Fatalf("SourceKind = %q, want %q", got.SourceKind, HololiveMajorEventSourceKind)
	}

	if got.Title != "Concert Announced" {
		t.Fatalf("Title = %q", got.Title)
	}

	if !strings.Contains(got.Summary, "hololive | news | 2026-04-01 ~ 2026-04-02 | active") {
		t.Fatalf("Summary = %q", got.Summary)
	}

	if !strings.Contains(got.Body, "members: Suisei, Miko") || !strings.Contains(got.Body, "source: https://example.com/concert") {
		t.Fatalf("Body = %q", got.Body)
	}

	if !reflect.DeepEqual(got.Tags, []string{"hololive", "hololive_corpus", "news"}) {
		t.Fatalf("Tags = %#v", got.Tags)
	}

	if got.Importance != 0.72 {
		t.Fatalf("Importance = %v, want %v", got.Importance, 0.72)
	}

	if !got.CreatedAt.Equal(time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC)) {
		t.Fatalf("CreatedAt = %v", got.CreatedAt)
	}

	if !reflect.DeepEqual(got.Embedding, []float32{1, 2}) {
		t.Fatalf("Embedding = %#v", got.Embedding)
	}
}

func TestHololiveMajorEventToUpsertInputFallsBackScopeAndType(t *testing.T) {
	t.Parallel()

	got := HololiveMajorEventToUpsertInput(&HololiveMajorEvent{
		Title:       "Generic Event",
		Description: "Description",
		UpdatedAt:   time.Date(2026, time.March, 10, 0, 0, 0, 0, time.UTC),
	}, "custom::scope", "", "", nil)

	if got.ScopeKey != "custom::scope" {
		t.Fatalf("ScopeKey = %q, want %q", got.ScopeKey, "custom::scope")
	}

	if !strings.HasPrefix(got.Summary, "hololive | event") {
		t.Fatalf("Summary = %q", got.Summary)
	}

	if !got.CreatedAt.Equal(time.Date(2026, time.March, 10, 0, 0, 0, 0, time.UTC)) {
		t.Fatalf("CreatedAt = %v", got.CreatedAt)
	}
}
