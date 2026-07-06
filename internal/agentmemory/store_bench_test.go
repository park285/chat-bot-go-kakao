package agentmemory

import (
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
)

var benchNow = time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)

func benchID(i int) string {
	return string(rune('a' + i%26))
}

func benchRecord(i int) Record {
	return Record{
		ID:         "mem-" + benchID(i),
		RoomID:     "room-1",
		UserID:     "user-7",
		ThreadID:   "thread-3",
		Title:      "회의 메모 " + benchID(i),
		Summary:    "오늘 논의한 핵심 결정 사항 요약 본문입니다.",
		Body:       strings.Repeat("일정 조율과 담당 배분에 대한 상세 내용. ", 4),
		Tags:       []string{"회의", "결정", "공유"},
		Importance: 0.42,
		SourceKind: "chat_turn",
		CreatedAt:  benchNow.Add(-time.Duration(i) * time.Hour),
		UpdatedAt:  benchNow.Add(-time.Duration(i) * time.Minute),
	}
}

func benchRecords(n int) []Record {
	records := make([]Record, n)
	for i := range records {
		records[i] = benchRecord(i)
	}

	return records
}

func benchCandidates(n int) []rankCandidate {
	candidates := make([]rankCandidate, n)
	for i := range candidates {
		candidates[i] = rankCandidate{record: benchRecord(i), text: float64(i%10) / 10.0}
	}

	return candidates
}

func BenchmarkNormalizeMemoryRecord(b *testing.B) {
	record := benchRecord(0)

	b.ReportAllocs()

	for b.Loop() {
		normalized, tags, err := normalizeRecord(record, benchNow)
		if err != nil {
			b.Fatalf("normalizeRecord() error = %v", err)
		}

		if normalized.ScopeKey == "" || len(tags) == 0 {
			b.Fatalf("normalizeRecord() = %+v tags=%s, want filled", normalized, tags)
		}
	}
}

func BenchmarkRankCandidatesShortQuery(b *testing.B) {
	candidates := benchCandidates(8)
	opts := rankOptions{Limit: 5, QueryPresent: false, Now: benchNow}

	b.ReportAllocs()

	for b.Loop() {
		if got := rankCandidates(candidates, opts); len(got) != 5 {
			b.Fatalf("rankCandidates() len = %d, want 5", len(got))
		}
	}
}

func BenchmarkRankCandidatesLongQuery(b *testing.B) {
	candidates := benchCandidates(40)
	opts := rankOptions{Limit: 10, QueryPresent: true, Now: benchNow}

	b.ReportAllocs()

	for b.Loop() {
		if got := rankCandidates(candidates, opts); len(got) != 10 {
			b.Fatalf("rankCandidates() len = %d, want 10", len(got))
		}
	}
}

func BenchmarkUpsertArgsBuild(b *testing.B) {
	normalized, tags, err := normalizeRecord(benchRecord(0), benchNow)
	if err != nil {
		b.Fatalf("normalizeRecord() error = %v", err)
	}

	b.ReportAllocs()

	for b.Loop() {
		if args := upsertArgs(normalized, tags); len(args) != 13 {
			b.Fatalf("upsertArgs() len = %d, want 13", len(args))
		}
	}
}

func BenchmarkUpsertBatchArgsBuild(b *testing.B) {
	records := benchRecords(16)

	b.ReportAllocs()

	for b.Loop() {
		batch := &pgx.Batch{}

		for i := range records {
			normalized, tags, err := normalizeRecord(records[i], benchNow)
			if err != nil {
				b.Fatalf("normalizeRecord() error = %v", err)
			}

			batch.Queue(queryUpsertMemory, upsertArgs(normalized, tags)...)
		}

		if batch.Len() != len(records) {
			b.Fatalf("batch.Len() = %d, want %d", batch.Len(), len(records))
		}
	}
}
