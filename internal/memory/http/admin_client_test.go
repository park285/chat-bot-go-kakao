package memoryhttp

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

func TestClientListAdminMemories(t *testing.T) {
	t.Parallel()

	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.Method != http.MethodGet || r.URL.Path != "/admin/memories" {
			t.Fatalf("unexpected request %s %s", r.Method, r.URL.Path)
		}

		if got := r.Header.Get("X-Admin-Token"); got != "admin-token" {
			t.Fatalf("X-Admin-Token = %q", got)
		}

		if got := r.Header.Get("X-Admin-User-Id"); got != "admin-1" {
			t.Fatalf("X-Admin-User-Id = %q", got)
		}

		if got := r.URL.Query().Get("roomId"); got != "room-1" {
			t.Fatalf("roomId = %q", got)
		}

		if _, err := w.Write([]byte(`{"status":"ok","scopeKey":"user::user-1","items":[{"id":"m1","scopeKey":"user::user-1","roomId":"room-1","userId":"user-1","title":"title","summary":"summary","bodyPreview":"preview","bodyLength":7,"tags":["t1"],"importance":0.7,"sourceKind":"chat","createdAt":"2026-03-13T00:00:00Z","updatedAt":"2026-03-13T01:00:00Z"}]}`)); err != nil {
			t.Fatalf("Write() error = %v", err)
		}
	}))
	defer srv.Close()

	client := NewClient(srv.URL, "", ClientOptions{})

	got, err := client.ListAdminMemories(t.Context(), "admin-token", "admin-1", "room-1", "", 10)
	if err != nil {
		t.Fatalf("ListAdminMemories() error = %v", err)
	}

	if got.ScopeKey != "user::user-1" || len(got.Items) != 1 || got.Items[0].ID != "m1" {
		t.Fatalf("ListAdminMemories() = %#v", got)
	}
}

func TestClientDeleteAdminMemoryPropagatesAPIError(t *testing.T) {
	t.Parallel()

	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusBadRequest)

		if _, err := w.Write([]byte(`{"status":"error","error":"id is required"}`)); err != nil {
			t.Fatalf("Write() error = %v", err)
		}
	}))
	defer srv.Close()

	client := NewClient(srv.URL, "", ClientOptions{})

	err := client.DeleteAdminMemory(t.Context(), "admin-token", "admin-1", "m1")
	if err == nil || !strings.Contains(err.Error(), "id is required") {
		t.Fatalf("DeleteAdminMemory() error = %v", err)
	}
}

func TestClientMigrateAdminMemoryScope(t *testing.T) {
	t.Parallel()

	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.Method != http.MethodPost || r.URL.Path != "/admin/memories/migrate-scope" {
			t.Fatalf("unexpected request %s %s", r.Method, r.URL.Path)
		}

		if _, err := w.Write([]byte(`{"status":"ok","fromScope":"room-1::user-1","toScope":"user::user-1","processed":3,"deleted":1}`)); err != nil {
			t.Fatalf("Write() error = %v", err)
		}
	}))
	defer srv.Close()

	client := NewClient(srv.URL, "", ClientOptions{})

	got, err := client.MigrateAdminMemoryScope(t.Context(), "admin-token", "admin-1", "room-1", "user-1")
	if err != nil {
		t.Fatalf("MigrateAdminMemoryScope() error = %v", err)
	}

	if got.Processed != 3 || got.Deleted != 1 {
		t.Fatalf("MigrateAdminMemoryScope() = %#v", got)
	}
}

func TestClientListAdminCaptureDLQAndRequeue(t *testing.T) {
	t.Parallel()

	requests := 0

	srv := httptest.NewServer(adminCaptureDLQHandler(t, &requests))
	defer srv.Close()

	client := NewClient(srv.URL, "", ClientOptions{})

	items, err := client.ListAdminCaptureDLQ(t.Context(), "admin-token", "admin-1", 5)
	if err != nil {
		t.Fatalf("ListAdminCaptureDLQ() error = %v", err)
	}

	if len(items) != 1 || items[0].ID != "dlq-1" {
		t.Fatalf("ListAdminCaptureDLQ() = %#v", items)
	}

	if err := client.RequeueAdminCaptureDLQ(t.Context(), "admin-token", "admin-1", "dlq-1"); err != nil {
		t.Fatalf("RequeueAdminCaptureDLQ() error = %v", err)
	}

	if requests != 2 {
		t.Fatalf("requests = %d, want 2", requests)
	}
}

func adminCaptureDLQHandler(t *testing.T, requests *int) http.HandlerFunc {
	t.Helper()

	return func(w http.ResponseWriter, r *http.Request) {
		*requests++

		if r.Method == http.MethodGet && r.URL.Path == "/admin/capture-dlq" {
			writeAdminClientResponse(t, w, `{"status":"ok","items":[{"id":"dlq-1","roomId":"room-1","userId":"user-1","promptPreview":"prompt","promptLength":6,"answerPreview":"answer","answerLength":6,"attempts":2,"lastError":"boom","failedAt":"2026-03-13T00:00:00Z"}]}`)

			return
		}

		if r.Method == http.MethodPost && r.URL.Path == "/admin/capture-dlq/requeue" {
			writeAdminClientResponse(t, w, `{"status":"ok","id":"dlq-1"}`)

			return
		}

		t.Fatalf("unexpected request %s %s", r.Method, r.URL.Path)
	}
}

func writeAdminClientResponse(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	if _, err := w.Write([]byte(body)); err != nil {
		t.Fatalf("Write() error = %v", err)
	}
}
