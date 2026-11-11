package app

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const testAdminAccessUserID = "admin-user"

// newLiveStorageAppConfig는 migration을 적용한 임시 PostgreSQL과 miniredis를 가리키는 New용 설정이다.
// New는 프로세스 기본 logger를 바꾸므로 테스트가 끝나면 되돌린다.
func newLiveStorageAppConfig(t *testing.T) *config.Config {
	t.Helper()

	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })

	migratePool, databaseURL := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), migratePool); err != nil {
		t.Fatalf("dbmigrate.Apply() error = %v", err)
	}

	valkeyServer := testutil.RunMiniredis(t)
	dir := t.TempDir()
	cfg := newBotHTTPTransportConfig(writeRepoFiles(t, dir))

	cfg.ServerPort = 30001
	cfg.LogLevel = slog.LevelInfo
	cfg.LogDir = dir
	cfg.LogFile = defaultLogFileName
	cfg.LogMaxSizeMB = 5
	cfg.LogMaxBackups = 5
	cfg.LogMaxAgeDays = 30
	cfg.LogCompress = true
	cfg.ValkeyURL = "redis://" + valkeyServer.Addr() + "/0"
	cfg.ValkeyDisableCache = true
	cfg.MetricsEnabled = true
	cfg.ReadyCacheTTL = time.Second
	cfg.ReadyTimeout = time.Second
	cfg.DatabaseURL = databaseURL
	cfg.DatabaseMaxOpenConns = 4
	cfg.DatabaseQuotaMaxOpenConns = 4
	cfg.DatabaseConnMaxLifetime = time.Hour
	cfg.DatabaseConnMaxIdleTime = time.Minute
	cfg.IrisBaseURL = "http://127.0.0.1:1"
	cfg.IrisBotToken = "stub-token"
	cfg.IrisWebhookToken = "webhook-token"
	cfg.HTTPReadHeaderTimeout = time.Second
	cfg.HTTPIdleTimeout = time.Second

	return cfg
}

func enableSingleRequestAdminAccess(cfg *config.Config) {
	cfg.AdminEnabled = true
	cfg.AdminToken = strings.Repeat("a", 32)
	cfg.AdminUserIDs = []string{testAdminAccessUserID}
	cfg.AdminRateLimit = 1
	cfg.AdminRateWindow = time.Minute
}

func serveAdminRequest(t *testing.T, handler http.Handler, token, path string) *httptest.ResponseRecorder {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, path, http.NoBody)
	req.Header.Set(admin.HeaderAdminToken, token)
	req.Header.Set(admin.HeaderAdminUserID, testAdminAccessUserID)

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	return rec
}

func TestNewSharesAdminRateLimitAcrossHTTPSurfaces(t *testing.T) {
	cfg := newLiveStorageAppConfig(t)
	enableSingleRequestAdminAccess(cfg)

	app, err := New(t.Context(), cfg)
	if err != nil {
		t.Fatalf("New() error = %v", err)
	}

	defer func() {
		if closeErr := app.Close(t.Context()); closeErr != nil {
			t.Errorf("app.Close() error = %v", closeErr)
		}
	}()

	handler := app.routes()

	if rec := serveAdminRequest(t, handler, cfg.AdminToken, "/admin/status"); rec.Code != http.StatusOK {
		t.Fatalf("/admin/status status = %d, want %d body=%s", rec.Code, http.StatusOK, rec.Body.String())
	}

	rec := serveAdminRequest(t, handler, cfg.AdminToken, "/ready/runtime")
	if rec.Code != http.StatusTooManyRequests || rec.Header().Get("Retry-After") != "60" {
		t.Fatalf("/ready/runtime after /admin/status = %d Retry-After=%q, want 429 from the shared admin limit", rec.Code, rec.Header().Get("Retry-After"))
	}
}

func TestAdminChatAndPprofShareHTTPAdminLimit(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{ReadyCacheTTL: time.Second, ReadyTimeout: time.Second}
	enableSingleRequestAdminAccess(cfg)

	app := withAdminAccess(&App{cfg: cfg, readyCache: newReadyStatusCache(), webhook: newTestWebhook(t.Context())})

	if rec := serveAdminRequest(t, app.routes(), cfg.AdminToken, "/ready/runtime"); rec.Code == http.StatusTooManyRequests {
		t.Fatalf("first /ready/runtime status = %d, want the request inside the limit", rec.Code)
	}

	if rec := serveAdminRequest(t, newPprofListener(cfg, app.adminAuthorizer).Handler, cfg.AdminToken, "/debug/pprof/"); rec.Code != http.StatusTooManyRequests {
		t.Fatalf("pprof status after HTTP admin request = %d, want 429", rec.Code)
	}

	chat := buildAdminRuntime((&botInitBundle{}).toBotBuildInput(app), nil)
	if _, status, ok := chat.Authorizer.AuthorizeUser(testAdminAccessUserID, admin.RoleViewer); ok || status != http.StatusTooManyRequests {
		t.Fatalf("chat admin authorization = ok:%v status:%d, want 429 from the shared admin limit", ok, status)
	}

	if chat.Audit != app.adminAudit {
		t.Fatal("chat admin audit log differs from the HTTP admin audit log")
	}
}
