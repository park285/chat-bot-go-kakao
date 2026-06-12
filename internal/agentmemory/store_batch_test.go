package agentmemory

import (
	"bytes"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

func TestUpsertBatchGuards(t *testing.T) {
	t.Parallel()

	var nilStore *Store

	if err := nilStore.UpsertBatch(t.Context(), []Record{{ID: "x"}}); err == nil {
		t.Fatal("UpsertBatch(nil store) error = nil, want unavailable error")
	}

	emptyPool := &Store{}
	if err := emptyPool.UpsertBatch(t.Context(), []Record{{ID: "x"}}); err == nil {
		t.Fatal("UpsertBatch(nil pool) error = nil, want unavailable error")
	}

	// empty input은 store 가드를 통과해도 no-op nil이어야 한다 — pool 접근 없이 반환.
	if err := emptyPool.UpsertBatch(t.Context(), nil); err != nil {
		t.Fatalf("UpsertBatch(empty) error = %v, want nil no-op", err)
	}

	if err := emptyPool.UpsertBatch(t.Context(), []Record{}); err != nil {
		t.Fatalf("UpsertBatch(empty slice) error = %v, want nil no-op", err)
	}
}

func TestUpsertBatchRecordsBatchSizeMetric(t *testing.T) {
	t.Parallel()

	metrics := observability.NewMetrics()
	store := NewStoreWithMetrics(nil, metrics)

	err := store.UpsertBatch(t.Context(), []Record{
		{ID: "memory-1"},
		{ID: "memory-2"},
		{ID: "memory-3"},
	})
	if err == nil {
		t.Fatal("UpsertBatch(nil pool) error = nil, want unavailable error")
	}

	body := renderAgentMemoryMetrics(t, metrics)

	for _, want := range []string{
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="1"} 0`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="2"} 0`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="4"} 1`,
		`chat_bot_agentmemory_upsert_batch_size_sum 3`,
		`chat_bot_agentmemory_upsert_batch_size_count 1`,
	} {
		requireAgentMemoryMetricLine(t, body, want)
	}
}

func TestUpsertBatchEmptyRecordsDoNotObserveBatchSizeMetric(t *testing.T) {
	t.Parallel()

	metrics := observability.NewMetrics()
	store := NewStoreWithMetrics(nil, metrics)

	if err := store.UpsertBatch(t.Context(), []Record{
		{ID: "memory-1"},
		{ID: "memory-2"},
	}); err == nil {
		t.Fatal("UpsertBatch(nil pool) error = nil, want unavailable error")
	}

	for _, tc := range []struct {
		name    string
		records []Record
	}{
		{name: "nil", records: nil},
		{name: "empty slice", records: []Record{}},
	} {
		if err := store.UpsertBatch(t.Context(), tc.records); err != nil {
			t.Fatalf("UpsertBatch(%s) error = %v, want nil no-op", tc.name, err)
		}
	}

	body := renderAgentMemoryMetrics(t, metrics)

	for _, want := range []string{
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="1"} 0`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="2"} 1`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="4"} 1`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="+Inf"} 1`,
		`chat_bot_agentmemory_upsert_batch_size_sum 2`,
		`chat_bot_agentmemory_upsert_batch_size_count 1`,
	} {
		requireAgentMemoryMetricLine(t, body, want)
	}
}

func requireAgentMemoryMetricLine(t *testing.T, body, want string) {
	t.Helper()

	if !strings.Contains(body, want+"\n") {
		t.Fatalf("metrics body missing line %q:\n%s", want, body)
	}
}

func renderAgentMemoryMetrics(t *testing.T, metrics *observability.Metrics) string {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	rec := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("metrics status = %d, want %d", rec.Code, http.StatusOK)
	}

	return rec.Body.String()
}

//nolint:maintidx // 정규화 호환성 표 전체를 한 테스트에서 비교해야 회귀 원인이 명확하다.
func TestNormalizeRecordMatchesUpsertSemantics(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)

	tests := []struct {
		name      string
		in        Record
		wantScope string
		wantTags  string
		checkTime func(t *testing.T, got Record)
	}{
		{
			name:      "fills scope and defaults timestamps and tags",
			in:        Record{ID: "a", UserID: "u-1", RoomID: "r-1"},
			wantScope: "user::u-1",
			wantTags:  "[]",
			checkTime: func(t *testing.T, got Record) {
				t.Helper()

				if !got.CreatedAt.Equal(now) {
					t.Fatalf("CreatedAt = %v, want %v", got.CreatedAt, now)
				}

				if !got.UpdatedAt.Equal(now) {
					t.Fatalf("UpdatedAt = %v, want CreatedAt %v", got.UpdatedAt, now)
				}
			},
		},
		{
			name:      "room fallback when user empty",
			in:        Record{ID: "b", RoomID: "r-2"},
			wantScope: "room::r-2",
			wantTags:  "[]",
			checkTime: func(t *testing.T, _ Record) { t.Helper() },
		},
		{
			name:      "preserves explicit scope and timestamps and tags",
			in:        Record{ID: "c", ScopeKey: "user::explicit", UserID: "u-9", Tags: []string{"x", "y"}, CreatedAt: now.Add(-time.Hour), UpdatedAt: now.Add(time.Hour)},
			wantScope: "user::explicit",
			wantTags:  `["x","y"]`,
			checkTime: func(t *testing.T, got Record) {
				t.Helper()

				if !got.CreatedAt.Equal(now.Add(-time.Hour)) {
					t.Fatalf("CreatedAt = %v, want preserved", got.CreatedAt)
				}

				if !got.UpdatedAt.Equal(now.Add(time.Hour)) {
					t.Fatalf("UpdatedAt = %v, want preserved", got.UpdatedAt)
				}
			},
		},
		{
			name:      "updated_at defaults to created_at when only created set",
			in:        Record{ID: "d", UserID: "u-2", CreatedAt: now.Add(-2 * time.Hour)},
			wantScope: "user::u-2",
			wantTags:  "[]",
			checkTime: func(t *testing.T, got Record) {
				t.Helper()

				if !got.UpdatedAt.Equal(now.Add(-2 * time.Hour)) {
					t.Fatalf("UpdatedAt = %v, want CreatedAt %v", got.UpdatedAt, now.Add(-2*time.Hour))
				}
			},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got, tags, err := normalizeRecord(tt.in, now)
			if err != nil {
				t.Fatalf("normalizeRecord() error = %v", err)
			}

			if got.ScopeKey != tt.wantScope {
				t.Fatalf("normalizeRecord() ScopeKey = %q, want %q", got.ScopeKey, tt.wantScope)
			}

			if string(tags) != tt.wantTags {
				t.Fatalf("normalizeRecord() tags = %s, want %s", tags, tt.wantTags)
			}

			tt.checkTime(t, got)
		})
	}
}

func TestUpsertArgsOrderingMatchesColumns(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	record := Record{
		ID: "id-1", ScopeKey: "user::u", RoomID: "r", UserID: "u", ThreadID: "t",
		Title: "ti", Summary: "su", Body: "bo", Importance: 0.5, SourceKind: testSourceKindChatTurn,
		CreatedAt: now, UpdatedAt: now,
	}
	tags := []byte("[]")

	args := upsertArgs(record, tags)
	if len(args) != 13 {
		t.Fatalf("upsertArgs len = %d, want 13", len(args))
	}

	want := []any{
		record.ID, record.ScopeKey, record.RoomID, record.UserID, record.ThreadID,
		record.Title, record.Summary, record.Body, tags, record.Importance,
		record.SourceKind, record.CreatedAt, record.UpdatedAt,
	}

	for i := range want {
		if b, ok := args[i].([]byte); ok {
			if !bytes.Equal(b, want[i].([]byte)) {
				t.Fatalf("upsertArgs[%d] bytes mismatch", i)
			}

			continue
		}

		if args[i] != want[i] {
			t.Fatalf("upsertArgs[%d] = %v, want %v", i, args[i], want[i])
		}
	}
}
