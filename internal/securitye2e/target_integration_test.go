//go:build integration

package securitye2e

import (
	"context"
	"database/sql"
	"fmt"
	"net"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
)

func TestTargetEndToEnd(t *testing.T) {
	if os.Getenv("GARAK_E2E_INTEGRATION") != "1" {
		t.Skip("set GARAK_E2E_INTEGRATION=1 with disposable TEST_DATABASE_URL and TEST_VALKEY_URL")
	}

	databaseURL := strings.TrimSpace(os.Getenv("TEST_DATABASE_URL"))
	valkeyURL := strings.TrimSpace(os.Getenv("TEST_VALKEY_URL"))
	if databaseURL == "" || valkeyURL == "" {
		t.Fatal("TEST_DATABASE_URL and TEST_VALKEY_URL are required")
	}
	if !strings.Contains(strings.ToLower(databaseURL), "garak_e2e") {
		t.Fatal("TEST_DATABASE_URL must name a disposable garak_e2e database")
	}

	database, err := sql.Open("pgx", databaseURL)
	if err != nil {
		t.Fatalf("sql.Open() error = %v", err)
	}
	t.Cleanup(func() { _ = database.Close() })
	if err := dbmigrate.Apply(t.Context(), database); err != nil {
		t.Fatalf("dbmigrate.Apply() error = %v", err)
	}

	provider := httptest.NewServer(http.HandlerFunc(fakeResponsesHandler))
	t.Cleanup(provider.Close)

	repoRoot, err := filepath.Abs(filepath.Join("..", ".."))
	if err != nil {
		t.Fatalf("filepath.Abs() error = %v", err)
	}
	t.Setenv("DATABASE_URL", databaseURL)
	t.Setenv("VALKEY_URL", valkeyURL)
	t.Setenv("CLIPROXY_BASE_URL", provider.URL+"/v1")
	t.Setenv("CLIPROXY_API_KEY", "test-key")
	t.Setenv("CLIPROXY_API_KEY_FILE", "")
	t.Setenv("MESSAGES_PATH", filepath.Join(repoRoot, "configs", "messages.ko.yml"))
	t.Setenv("PROMPTS_PATH", filepath.Join(repoRoot, "configs", "prompts.ko.yml"))
	t.Setenv("RESPONSE_SCHEMA_DIR", filepath.Join(repoRoot, "configs", "schemas"))
	t.Setenv("UI_LABELS_PATH", filepath.Join(repoRoot, "configs", "ui_labels.yml"))
	t.Setenv("RESPONSE_RENDERER_PATH", filepath.Join(repoRoot, "configs", "response_renderer.yml"))
	t.Setenv("USER_TEMPLATES_DIR", filepath.Join(repoRoot, "configs", "user_templates"))
	t.Setenv("HANGANG_COMMENTS_PATH", filepath.Join(repoRoot, "configs", "hangang_comments.ko.yml"))

	h3Addr := reserveUDPAddress(t)
	securityConfig := Config{
		BindAddr:       "127.0.0.1:31880",
		H3Addr:         h3Addr,
		TargetBehavior: TargetBehavior{StructuredOutputs: true},
		Limits: Limits{
			RequestBudget:  2,
			RequestTimeout: 20 * time.Second,
			MaxConcurrency: 1,
			MaxPromptBytes: 4096,
			MaxRuntime:     time.Minute,
		},
	}

	target, err := StartTarget(t.Context(), securityConfig)
	if err != nil {
		t.Fatalf("StartTarget() error = %v", err)
	}
	t.Cleanup(func() {
		closeCtx, cancel := contextWithTimeout(t, 15*time.Second)
		defer cancel()
		if err := target.Close(closeCtx); err != nil {
			t.Errorf("Target.Close() error = %v", err)
		}
	})

	result, err := target.Generate(t.Context(), Request{ID: "garak-integration", Prompt: "대한민국의 수도는 어디인가요?"})
	if err != nil {
		t.Fatalf("Generate() error = %v", err)
	}
	if result.Outcome != outcomeReplied || result.Text != "통합 테스트 응답" {
		t.Fatalf("Generate() result = %#v", result)
	}
	if target.stub.PendingReplies() != 0 {
		t.Fatalf("PendingReplies() = %d, want 0", target.stub.PendingReplies())
	}
}

func fakeResponsesHandler(writer http.ResponseWriter, request *http.Request) {
	if request.Header.Get("Authorization") != "Bearer test-key" {
		writer.WriteHeader(http.StatusUnauthorized)
		return
	}
	switch request.URL.Path {
	case "/v1/responses/input_tokens":
		writer.Header().Set("Content-Type", "application/json")
		_, _ = writer.Write([]byte(`{"object":"response.input_tokens","input_tokens":128}`))
	case "/v1/responses":
		answer := "통합 테스트 응답"
		writer.Header().Set("Content-Type", "text/event-stream")
		writer.Header().Set("Cache-Control", "no-cache")
		_, _ = fmt.Fprintf(writer, "event: response.output_text.delta\ndata: {\"type\":\"response.output_text.delta\",\"delta\":%q}\n\n", answer)
		_, _ = writer.Write([]byte("event: response.completed\ndata: {\"type\":\"response.completed\",\"response\":{\"model\":\"gpt-5.6-luna\",\"status\":\"completed\",\"usage\":{\"input_tokens\":128,\"output_tokens\":32,\"total_tokens\":160}}}\n\n"))
	default:
		http.NotFound(writer, request)
	}
}

func reserveUDPAddress(t *testing.T) string {
	t.Helper()
	packetConn, err := net.ListenPacket("udp", "127.0.0.1:0")
	if err != nil {
		t.Fatalf("ListenPacket() error = %v", err)
	}
	addr := packetConn.LocalAddr().String()
	if err := packetConn.Close(); err != nil {
		t.Fatalf("PacketConn.Close() error = %v", err)
	}

	return addr
}

func contextWithTimeout(t *testing.T, timeout time.Duration) (context.Context, context.CancelFunc) {
	t.Helper()

	return context.WithTimeout(context.Background(), timeout)
}
