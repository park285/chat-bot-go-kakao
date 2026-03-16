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

	items := sanitizeMemoryRecords([]memory.Record{{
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
