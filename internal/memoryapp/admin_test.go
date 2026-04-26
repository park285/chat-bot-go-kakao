package memoryapp

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
)

func TestSanitizeMemoryRecordsHidesRawBody(t *testing.T) {
	t.Parallel()

	items := admin.SanitizeMemoryRecords([]memory.Record{{
		ID: "m1", ScopeKey: "scope", RoomID: "room-1", UserID: "user-1", ThreadID: "thread-1",
		Title: "취향", Summary: "커피", Body: strings.Repeat("원문", 100), Importance: 0.8,
		CreatedAt: time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC),
	}})
	if len(items) != 1 {
		t.Fatalf("len(items) = %d, want 1", len(items))
	}

	if items[0].BodyLength <= 0 {
		t.Fatalf("BodyLength = %d, want > 0", items[0].BodyLength)
	}

	if items[0].BodyPreview == strings.Repeat("원문", 100) {
		t.Fatal("BodyPreview should be truncated/sanitized, got full raw body")
	}
}

func TestSanitizeDLQItemsHidesRawPromptAndAnswer(t *testing.T) {
	t.Parallel()

	items := sanitizeDLQItems([]memoryqueue.DLQItem{{
		ID: "dlq-1",
		Task: memoryqueue.CaptureTask{
			RoomID: "room-1", UserID: "user-1", ThreadID: "thread-1",
			Prompt:    strings.Repeat("질문", 100),
			Answer:    strings.Repeat("답변", 100),
			Attempts:  3,
			LastError: "boom",
			FailedAt:  time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC),
		},
	}})
	if len(items) != 1 {
		t.Fatalf("len(items) = %d, want 1", len(items))
	}

	if items[0].PromptLength <= 0 || items[0].AnswerLength <= 0 {
		t.Fatalf("lengths = (%d,%d), want > 0", items[0].PromptLength, items[0].AnswerLength)
	}

	if items[0].PromptPreview == strings.Repeat("질문", 100) {
		t.Fatal("PromptPreview should be truncated/sanitized, got full raw prompt")
	}

	if items[0].AnswerPreview == strings.Repeat("답변", 100) {
		t.Fatal("AnswerPreview should be truncated/sanitized, got full raw answer")
	}
}

func TestAdminStatusUsesSharedReadyStatusText(t *testing.T) {
	t.Parallel()

	app := &App{startedAt: time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC)}
	handler := &adminHandler{app: app}

	rec := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/status", http.NoBody)

	app.readyCache = nil

	handler.handleStatus(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}

	if !strings.Contains(rec.Body.String(), `"status":"degraded"`) {
		t.Fatalf("body = %s, want degraded status", rec.Body.String())
	}

	if got := admin.ReadyStatusText([]string{"postgres"}); got != "degraded" {
		t.Fatalf("admin.ReadyStatusText() = %q, want degraded", got)
	}
}

func TestAdminHandleMigrateRejectsUnsupportedMediaType(t *testing.T) {
	t.Parallel()

	handler := &adminHandler{app: &App{}}
	rec := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/memories/migrate-scope", strings.NewReader(`{"roomId":"room-1","userId":"user-1"}`))
	req.Header.Set("Content-Type", "text/plain")

	handler.handleMigrate(rec, req)

	if rec.Code != http.StatusUnsupportedMediaType {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusUnsupportedMediaType, rec.Body.String())
	}
}

func TestAdminHandleDLQRequeueRejectsTooLargeRequest(t *testing.T) {
	t.Parallel()

	handler := &adminHandler{app: &App{}, consumer: &memoryqueue.Consumer{}}
	rec := httptest.NewRecorder()
	body := `{"id":"` + strings.Repeat("a", 70<<10) + `"}`
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/capture-dlq/requeue", strings.NewReader(body))
	req.Header.Set("Content-Type", "application/json")

	handler.handleDLQRequeue(rec, req)

	if rec.Code != http.StatusRequestEntityTooLarge {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusRequestEntityTooLarge, rec.Body.String())
	}
}

func TestAdminHandleDLQUnavailableWhenConsumerMissing(t *testing.T) {
	t.Parallel()

	handler := &adminHandler{app: &App{}}
	rec := httptest.NewRecorder()
	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/capture-dlq", http.NoBody)

	handler.handleDLQ(rec, req)

	if rec.Code != http.StatusServiceUnavailable {
		t.Fatalf("status = %d, want %d body=%q", rec.Code, http.StatusServiceUnavailable, rec.Body.String())
	}
}
