package app

import (
	"log/slog"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestBuildBotRuntime_ReturnsServiceAndClients(t *testing.T) {
	t.Parallel()

	runtime := buildBotRuntimeForTest(t)

	if runtime.Handler == nil || runtime.Service == nil || runtime.IrisClient == nil {
		t.Fatalf("runtime = %#v", runtime)
	}
}

func TestOpenAIRequestTimeoutCoversLongestGenerationBudget(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		text, image, stream, want time.Duration
	}{
		{text: 60 * time.Second, image: 90 * time.Second, stream: 30 * time.Second, want: 90 * time.Second},
		{text: 120 * time.Second, image: 90 * time.Second, stream: 30 * time.Second, want: 120 * time.Second},
		// 운영 AI_STREAM_TIMEOUT(600s)이 가장 길면 !질문 스트림이 클라이언트 상한에 먼저 끊기지 않아야 한다.
		{text: 180 * time.Second, image: 90 * time.Second, stream: 600 * time.Second, want: 600 * time.Second},
	} {
		if got := aiRequestTimeout(tc.text, tc.image, tc.stream); got != tc.want {
			t.Fatalf("aiRequestTimeout(%v, %v, %v) = %v, want %v", tc.text, tc.image, tc.stream, got, tc.want)
		}
	}
}

func TestIrisTransportH3PassesTransportToSDK(t *testing.T) {
	setup := newBuildBotRuntimeTestSetup(t)
	certFile, _, _ := writeLocalhostTestCert(t)

	setup.cfg.IrisBaseURL = "https://127.0.0.1:31001"
	setup.cfg.IrisTransport = "h3"
	setup.cfg.IrisH3CACertFile = certFile
	setup.cfg.IrisH3ServerName = "iris.example"

	clients, err := buildBoundaryClients(t.Context(), &botBuildInput{
		Cfg:          setup.cfg,
		Logger:       slog.New(slog.DiscardHandler),
		Metrics:      observability.NewMetrics(),
		ValkeyClient: setup.valkeyClient,
	})
	if err != nil {
		t.Fatalf("buildBoundaryClients() error = %v", err)
	}

	testutil.CloseOnCleanup(t, "clients.IrisClient.Close", clients.IrisClient.Close)
}

func TestNew(t *testing.T) {
	app, err := New(t.Context(), newLiveStorageAppConfig(t))
	if err != nil {
		t.Fatalf("New() error = %v", err)
	}

	defer func() {
		if closeErr := app.Close(t.Context()); closeErr != nil {
			t.Fatalf("app.Close() error = %v", closeErr)
		}
	}()

	if app.webhook == nil || app.metrics == nil || app.webhookInbox == nil || app.writerGuard == nil {
		t.Fatalf("app = %#v", app)
	}
}

func TestBuildBoundaryClientsRejectsMissingHangangComments(t *testing.T) {
	setup := newBuildBotRuntimeTestSetup(t)

	setup.cfg.HangangCommentsPath = filepath.Join(t.TempDir(), "missing.yml")

	_, err := buildBoundaryClients(t.Context(), &botBuildInput{
		Cfg:          setup.cfg,
		Logger:       slog.New(slog.DiscardHandler),
		Metrics:      observability.NewMetrics(),
		ValkeyClient: setup.valkeyClient,
	})
	if err == nil || !strings.Contains(err.Error(), "load hangang comments") {
		t.Fatalf("buildBoundaryClients() error = %v, want hangang asset rejection", err)
	}
}
