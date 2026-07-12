package app

import (
	"context"
	"database/sql"
	"io"
	"log/slog"
	"net/http"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/webhook"
	"github.com/quic-go/quic-go/http3"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/webhookinbox"
)

type App struct {
	cfg                    *config.Config
	logger                 *slog.Logger
	logCloser              io.Closer
	h3Server               *http3.Server
	metricsServer          *http.Server
	pprofServer            *http.Server
	webhook                *webhook.Handler
	webhookInbox           *webhookinbox.Runtime
	webhookTaskPool        interface{ StopAndWait() }
	botCloser              interface{ Close() error }
	metrics                *observability.Metrics
	traceShutdown          func(context.Context) error
	startedAt              time.Time
	sessionStore           appSessionManager
	readyCache             *runtimekit.ReadyStatusCache
	irisClient             appIrisClient
	irisDiagnosticsClient  workerProfileDiagnosticsClient
	valkeyClient           valkey.Client
	writerGuard            *runtimekit.ValkeyWriterGuard
	quotaDB                *sql.DB
	metadataPool           *pgxpool.Pool      // 세션 메타데이터용 pgx pool (nil이면 비활성화)
	stopGhostPrune         context.CancelFunc // ghost prune goroutine 중지 (nil이면 미실행)
	ghostPruneDone         chan struct{}      // ghost prune goroutine 종료 신호
	stopReadyWarm          context.CancelFunc
	readyWarmDone          chan struct{}
	stopMemoryPrune        context.CancelFunc
	memoryPruneDone        chan struct{}
	stopWorkerProfileDrift context.CancelFunc
	workerProfileDriftDone chan struct{}
}

type appIrisClient interface {
	Ping(context.Context) bool
	Close() error
}

type appSessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}
