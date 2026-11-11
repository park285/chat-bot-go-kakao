//go:build integration

package app

import (
	"bytes"
	"context"
	"crypto/tls"
	jsonv2 "encoding/json/v2"
	"errors"
	"log/slog"
	"net"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strconv"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

// liveE2EValkeyDB는 앱이 고정 key(writer guard, draw 인덱스)를 쓰므로 비워 쓰는 이 패키지 전용 논리 DB다.
const liveE2EValkeyDB = 2

func TestLiveIntegrationWebhookAndAdminCrossRoomFlow(t *testing.T) {
	if os.Getenv("CHATBOT_LIVE_E2E") != "1" {
		t.Skip("set CHATBOT_LIVE_E2E=1 to run live integration E2E")
	}

	valkeyAddr := strings.TrimSpace(os.Getenv(valkeytest.AddrEnv))
	if valkeyAddr == "" {
		t.Fatalf("%s must target a dedicated disposable Valkey server", valkeytest.AddrEnv)
	}

	valkeytest.NewExclusiveDBClient(t, liveE2EValkeyDB)

	databaseURL := os.Getenv("TEST_DATABASE_URL")
	if databaseURL == "" {
		t.Fatal("TEST_DATABASE_URL must target a dedicated disposable PostgreSQL server")
	}
	ownershipConn, err := pgx.Connect(t.Context(), databaseURL)
	if err != nil {
		t.Fatalf("open PostgreSQL ownership connection: %v", err)
	}
	t.Cleanup(func() { _ = ownershipConn.Close(context.Background()) })
	var ownershipToken string
	ownershipErr := ownershipConn.QueryRow(t.Context(), dbtest.SentinelQuery).Scan(&ownershipToken)
	dbtest.RequireOwnedAdmin(t, ownershipToken, ownershipErr)

	configDir := filepath.Join("..", "..", "configs")

	replyCh := make(chan testutil.IrisReplyWire, 1)
	irisBaseURL, irisCAFile := startLiveIrisH3Stub(t, testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReady:
			w.WriteHeader(http.StatusOK)
		case iris.PathReply:
			var req testutil.IrisReplyWire
			if err := jsonv2.UnmarshalRead(r.Body, &req); err != nil {
				t.Errorf("Decode reply: %v", err)
				w.WriteHeader(http.StatusBadRequest)

				return
			}

			select {
			case replyCh <- req:
			default:
			}

			w.Header().Set("Content-Type", "application/json")

			if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
				Success: true, Delivery: string(iris.ReplyStatusHandoffCompleted),
				RequestID: "live-e2e-reply", Room: req.Room, Type: req.Type,
			}); err != nil {
				t.Errorf("Encode reply acceptance: %v", err)
			}
		default:
			http.NotFound(w, r)
		}
	})))

	t.Setenv("IRIS_BASE_URL", "")
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")
	t.Setenv("IRIS_BOT_TOKEN", "")

	// 실제 bot runtime을 조립하므로 외부 AI 호출이 없는 명령(!변환 사용법 안내)으로 webhook→Iris reply 경로를 확인한다.
	cfg := newBotHTTPTransportConfig(repoFilePaths{
		messagesPath: filepath.Join(configDir, "messages.ko.yml"),
		promptsPath:  filepath.Join(configDir, "prompts.ko.yml"),
		personasPath: filepath.Join(configDir, "personas.yml"),
	})
	cfg.ServerPort = 30001
	cfg.LogLevel = slog.LevelInfo
	cfg.LogFormat = "json"
	cfg.LogDir = t.TempDir()
	cfg.LogFile = "live-e2e.log"
	cfg.LogMaxSizeMB = 5
	cfg.LogMaxBackups = 5
	cfg.LogMaxAgeDays = 30
	cfg.LogCompress = true
	cfg.ValkeyURL = "redis://" + valkeyAddr + "/" + strconv.Itoa(liveE2EValkeyDB)
	cfg.ValkeyDisableCache = true
	cfg.Session.TTL = 24 * time.Hour
	cfg.Session.IndexPruneInterval = time.Hour
	cfg.MetricsEnabled = true
	cfg.ReadyCacheTTL = time.Second
	cfg.ReadyTimeout = time.Second
	cfg.AdminEnabled = true
	cfg.AdminToken = "admin-secret"
	cfg.AdminUserIDs = []string{"admin-user"}
	cfg.AdminRateLimit = 10
	cfg.AdminRateWindow = time.Minute
	cfg.IrisBaseURL = irisBaseURL
	cfg.IrisTransport = iris.TransportH3
	cfg.IrisH3CACertFile = irisCAFile
	cfg.IrisWebhookToken = "webhook-secret"
	cfg.IrisBotToken = "bot-secret"
	migratePool, liveDatabaseURL := dbtest.NewTempDBWithDSN(t, databaseURL, t.Name())
	if err := dbmigrate.Apply(t.Context(), migratePool); err != nil {
		t.Fatalf("dbmigrate.Apply() error = %v", err)
	}
	cfg.DatabaseURL = liveDatabaseURL
	cfg.DatabaseMaxOpenConns = 4
	cfg.DatabaseQuotaMaxOpenConns = 4
	cfg.WebhookEnqueueTimeout = 100 * time.Millisecond
	cfg.WebhookDedupTimeout = 100 * time.Millisecond
	cfg.HTTPReadHeaderTimeout = 5 * time.Second
	cfg.HTTPIdleTimeout = 30 * time.Second
	cfg.HTTPShutdownTimeout = 5 * time.Second
	cfg.GuardCacheSize = 1000
	cfg.GuardCacheTTL = time.Hour

	app, err := New(context.Background(), cfg)
	if err != nil {
		t.Fatalf("New() error = %v", err)
	}
	defer func() { _ = app.Close(context.Background()) }()

	app.sessionTargets = routeSessionTargets{store: app.sessionStore, room: "room-other", thread: "thread-other", user: "user-other"}
	server := httptest.NewServer(app.routes())
	defer server.Close()

	webhookBody := `{"text":"!변환","room":"room-live","sender":"user","userId":"user-live","threadId":"101","messageId":"mid-live-1"}`
	reqBody := bytes.NewBufferString(webhookBody)
	req, err := http.NewRequest(http.MethodPost, server.URL+webhook.PathWebhook, reqBody)
	if err != nil {
		t.Fatalf("NewRequest() error = %v", err)
	}
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-live-1")
	req.Header.Set("Content-Type", "application/json")
	signIrisWebhookTestRequest(t, req, "webhook-secret", webhookBody)
	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		t.Fatalf("Do(webhook) error = %v", err)
	}
	defer resp.Body.Close()
	if resp.StatusCode != http.StatusOK {
		t.Fatalf("webhook status = %d, want %d", resp.StatusCode, http.StatusOK)
	}

	select {
	case reply := <-replyCh:
		if reply.Room != "room-live" || reply.Data == "" {
			t.Fatalf("reply = %#v", reply)
		}
	case <-time.After(3 * time.Second):
		t.Fatal("timed out waiting for Iris /reply")
	}

	store := app.sessionStore
	if err := store.AppendTurnPairIdempotent(context.Background(), "route-managed-session", "room-other", "user-other", "p", "a", ai.TokenUsage{}, "", "message:live-reset"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent() error = %v", err)
	}

	resetReq, err := http.NewRequest(http.MethodPost, server.URL+"/admin/sessions/reset", bytes.NewBufferString(`{"roomId":"room-other","threadId":"thread-other","userId":"user-other"}`))
	if err != nil {
		t.Fatalf("NewRequest(reset) error = %v", err)
	}
	resetReq.Header.Set(admin.HeaderAdminToken, "admin-secret")
	resetReq.Header.Set(admin.HeaderAdminUserID, "admin-user")
	resetReq.Header.Set("Content-Type", "application/json")
	resetResp, err := http.DefaultClient.Do(resetReq)
	if err != nil {
		t.Fatalf("Do(admin reset) error = %v", err)
	}
	defer resetResp.Body.Close()
	if resetResp.StatusCode != http.StatusOK {
		t.Fatalf("admin reset status = %d, want %d", resetResp.StatusCode, http.StatusOK)
	}

	loaded, err := store.Load(context.Background(), "route-managed-session")
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}
	if len(loaded.Turns) != 0 {
		t.Fatalf("loaded turns = %#v, want empty", loaded.Turns)
	}
}

// startLiveIrisH3Stub은 SDK가 /reply를 보내는 유일한 transport인 H3로 가짜 Iris를 띄운다.
// 자체 서명 인증서 파일을 CA로 돌려주므로 운영 설정(IRIS_H3_CA_FILE)과 같은 경로로 신뢰한다.
func startLiveIrisH3Stub(t *testing.T, handler http.Handler) (string, string) {
	t.Helper()

	certFile, keyFile, _ := writeLocalhostTestCert(t)

	certificate, err := tls.LoadX509KeyPair(certFile, keyFile)
	if err != nil {
		t.Fatalf("load Iris stub certificate: %v", err)
	}

	udp, err := (&net.ListenConfig{}).ListenPacket(t.Context(), "udp", testLocalhostAddr)
	if err != nil {
		t.Fatalf("listen Iris stub: %v", err)
	}

	testutil.CloseOnCleanup(t, "udp.Close", udp.Close)

	server := &http3.Server{
		Handler:   handler,
		TLSConfig: http3.ConfigureTLSConfig(&tls.Config{MinVersion: tls.VersionTLS13, Certificates: []tls.Certificate{certificate}}),
	}
	serveErr := make(chan error, 1)

	go func() { serveErr <- server.Serve(udp) }()

	t.Cleanup(func() {
		if err := server.Close(); err != nil {
			t.Errorf("close Iris stub: %v", err)
		}

		if err := <-serveErr; err != nil && !errors.Is(err, http.ErrServerClosed) {
			t.Errorf("serve Iris stub: %v", err)
		}
	})

	addr, ok := udp.LocalAddr().(*net.UDPAddr)
	if !ok {
		t.Fatalf("Iris stub address type = %T, want *net.UDPAddr", udp.LocalAddr())
	}

	return "https://127.0.0.1:" + strconv.Itoa(addr.Port), certFile
}
