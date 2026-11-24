//go:build integration

package app

import (
	"bytes"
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
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/quic-go/quic-go/http3"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

const liveE2EValkeyDB = 2

func TestLiveIntegrationWebhookAndAdminCrossRoomFlow(t *testing.T) {
	if os.Getenv("CHATBOT_LIVE_E2E") != "1" {
		t.Skip("set CHATBOT_LIVE_E2E=1 to run live integration E2E")
	}

	replyCh := make(chan testutil.IrisReplyWire, 1)
	app, cache := newLiveIntegrationApp(t, replyCh)

	closeFirst := sync.OnceValue(func() error { return app.Close(t.Context()) })
	defer testutil.CloseNow(t, "first app.Close", closeFirst)

	server := httptest.NewServer(app.routes())

	defer server.Close()

	webhookBody := `{"text":"!변환","room":"room-live","sender":"user","userId":"user-live","threadId":"101","messageId":"mid-live-1"}`
	req := postLiveWebhook(t, server.URL, replyCh, webhookBody)
	sessionID := seedRouteSession(t, app, "room-other", "thread-other", "user-other")

	if err := app.sessionStore.AppendTurnPairIdempotent(t.Context(), sessionID, "room-other", "user-other", "p", "a", ai.TokenUsage{}, "", "message:live-reset"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent() error = %v", err)
	}

	reopened := reopenLiveIntegrationApp(t, app, cache, closeFirst)
	defer testutil.CloseNow(t, "reopened app.Close", func() error { return reopened.Close(t.Context()) })

	restartedRoutes := reopened.routes()
	requireLiveReplayRejected(t, reopened, restartedRoutes, req, webhookBody)

	restartedServer := httptest.NewServer(restartedRoutes)
	defer restartedServer.Close()

	resetReq, err := http.NewRequestWithContext(t.Context(), http.MethodPost, restartedServer.URL+"/admin/sessions/reset", bytes.NewBufferString(`{"roomId":"room-other","threadId":"thread-other","userId":"user-other"}`))
	if err != nil {
		t.Fatalf("NewRequest(reset) error = %v", err)
	}

	resetReq.Header.Set(admin.HeaderAdminToken, "admin-secret")
	resetReq.Header.Set(admin.HeaderAdminUserID, "admin-user")
	resetReq.Header.Set("Content-Type", "application/json")

	requireLiveOK(t, resetReq)

	loaded, err := reopened.sessionStore.Load(t.Context(), sessionID)
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if len(loaded.Turns) != 0 {
		t.Fatalf("loaded turns = %#v, want empty", loaded.Turns)
	}
}

func postLiveWebhook(t *testing.T, serverURL string, replyCh <-chan testutil.IrisReplyWire, body string) *http.Request {
	t.Helper()

	req, err := http.NewRequestWithContext(t.Context(), http.MethodPost, serverURL+webhook.PathWebhook, bytes.NewBufferString(body))
	if err != nil {
		t.Fatalf("NewRequest() error = %v", err)
	}

	req.Header.Set(webhook.HeaderIrisMessageID, "mid-live-1")
	req.Header.Set("Content-Type", "application/json")
	signIrisWebhookTestRequest(t, req, "webhook-secret", body)

	requireLiveOK(t, req)

	select {
	case reply := <-replyCh:
		if reply.Room != "room-live" || reply.Data == "" {
			t.Fatalf("reply = %#v", reply)
		}
	case <-time.After(3 * time.Second):
		t.Fatal("timed out waiting for Iris /reply")
	}

	return req
}

func reopenLiveIntegrationApp(t *testing.T, app *App, cache valkey.Client, closeFirst func() error) *App {
	t.Helper()

	if err := closeFirst(); err != nil {
		t.Fatal(err)
	}

	if err := cache.Do(t.Context(), cache.B().Flushdb().Build()).Error(); err != nil {
		t.Fatalf("reset exclusive test cache: %v", err)
	}

	reopened, err := New(t.Context(), app.cfg)
	if err != nil {
		t.Fatal(err)
	}

	recovered, err := reopened.sessionTargets.Load(t.Context(), "room-other", "thread-other", "user-other")
	if err != nil || len(recovered.Turns) != 2 || recovered.Turns[0].Content != "p" || recovered.Turns[1].Content != "a" {
		testutil.CloseNow(t, "reopened app.Close", func() error { return reopened.Close(t.Context()) })
		t.Fatalf("session after cold cache restart: turns=%d, error=%v", len(recovered.Turns), err)
	}

	return reopened
}

func requireLiveReplayRejected(t *testing.T, reopened *App, routes http.Handler, req *http.Request, body string) {
	t.Helper()

	replay := httptest.NewRequestWithContext(t.Context(), http.MethodPost, req.URL.String(), strings.NewReader(body))

	replay.Header = req.Header.Clone()

	replayRec := httptest.NewRecorder()

	routes.ServeHTTP(replayRec, replay)

	if validated := reopened.webhook.SignatureVersionDiagnostics().V3Validated; replayRec.Code != http.StatusUnauthorized || validated != 1 {
		t.Fatalf("signed replay after restart: status=%d, validated=%d; want 401 after validating the signature", replayRec.Code, validated)
	}
}

func requireLiveOK(t *testing.T, req *http.Request) {
	t.Helper()

	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		t.Fatalf("POST %s: %v", req.URL.Path, err)
	}
	defer resp.Body.Close()

	if resp.StatusCode != http.StatusOK {
		t.Fatalf("POST %s status = %d, want %d", req.URL.Path, resp.StatusCode, http.StatusOK)
	}
}

func newLiveIntegrationApp(t *testing.T, replyCh chan<- testutil.IrisReplyWire) (*App, valkey.Client) {
	t.Helper()

	valkeyAddr := strings.TrimSpace(os.Getenv(valkeytest.AddrEnv))
	if valkeyAddr == "" {
		t.Fatalf("%s must target a dedicated disposable Valkey server", valkeytest.AddrEnv)
	}

	cache := valkeytest.NewExclusiveDBClient(t, liveE2EValkeyDB)

	pool, databaseURL := newLiveDatabase(t)
	configDir := filepath.Join("..", "..", "configs")

	irisBaseURL, irisCAFile := startLiveIrisH3Stub(t, liveIrisHandler(t, replyCh))

	t.Setenv("IRIS_BASE_URL", "")
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")
	t.Setenv("IRIS_BOT_TOKEN", "")

	cfg := newBotHTTPTransportConfig(repoFilePaths{
		messagesPath: filepath.Join(configDir, "messages.ko.yml"),
		promptsPath:  filepath.Join(configDir, "prompts.ko.yml"),
		personasPath: filepath.Join(configDir, "personas.yml"),
	})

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

	cfg.DatabaseURL = databaseURL
	cfg.DatabaseMaxOpenConns = 4
	cfg.DatabaseQuotaMaxOpenConns = 4
	cfg.DatabaseConnMaxLifetime = time.Hour
	cfg.DatabaseConnMaxIdleTime = time.Minute
	cfg.WebhookEnqueueTimeout = 100 * time.Millisecond
	cfg.WebhookDedupTimeout = 100 * time.Millisecond
	cfg.HTTPReadHeaderTimeout = 5 * time.Second
	cfg.HTTPIdleTimeout = 30 * time.Second
	cfg.HTTPShutdownTimeout = 5 * time.Second
	cfg.GuardCacheSize = 1000
	cfg.GuardCacheTTL = time.Hour

	initializeFreshTestDatabase(t, pool, cfg)

	app, err := New(t.Context(), cfg)
	if err != nil {
		t.Fatalf("New() error = %v", err)
	}

	return app, cache
}

func newLiveDatabase(t *testing.T) (*pgxpool.Pool, string) {
	t.Helper()

	databaseURL := os.Getenv(dbtest.DSNEnv)
	if databaseURL == "" {
		t.Fatal("TEST_DATABASE_URL must target a dedicated disposable PostgreSQL server")
	}

	migratePool, liveDatabaseURL := dbtest.NewTempDBWithDSN(t, databaseURL, t.Name())
	if err := dbmigrate.Apply(t.Context(), migratePool, migratePool.Config().ConnConfig.User); err != nil {
		t.Fatalf("dbmigrate.Apply() error = %v", err)
	}

	return migratePool, liveDatabaseURL
}

func liveIrisHandler(t *testing.T, replyCh chan<- testutil.IrisReplyWire) http.Handler {
	t.Helper()

	return testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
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
	}))
}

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
