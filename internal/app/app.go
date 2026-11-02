package app

import (
	"context"
	"io"
	"log/slog"
	"net/http"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/quic-go/quic-go/http3"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type App struct {
	cfg               *config.Config
	logger            *slog.Logger
	logCloser         io.Closer
	h3Server          *http3.Server
	metricsServer     *http.Server
	pprofServer       *http.Server
	webhook           *webhook.Handler
	webhookInbox      *webhookinbox.Runtime
	botCloser         interface{ CloseContext(context.Context) error }
	metrics           *observability.Metrics
	analytics         *analytics.Repository
	traceShutdown     func(context.Context) error
	startedAt         time.Time
	sessionStore      *session.Store
	sessionTargets    admin.SessionManager
	readyCache        *runtimekit.ReadyStatusCache
	irisReady         irisReadyState
	irisClient        appIrisClient
	valkeyClient      valkey.Client
	writerGuard       *runtimekit.ValkeyWriterGuard
	quotaPool         *pgxpool.Pool
	metadataPool      *pgxpool.Pool      // 세션 메타데이터용 pgx pool (nil이면 비활성화)
	stopGhostPrune    context.CancelFunc // ghost prune goroutine 중지 (nil이면 미실행)
	ghostPruneDone    chan struct{}      // ghost prune goroutine 종료 신호
	stopReadyWarm     context.CancelFunc
	readyWarmDone     chan struct{}
	workerRegistry    *workercontract.Registry
	stopWorkerProfile context.CancelFunc
	workerProfileDone chan struct{}
	stopValkeySample  context.CancelFunc
	valkeySampleDone  chan struct{}
}

type appIrisClient interface {
	Ping(context.Context) error
	Close() error
}
