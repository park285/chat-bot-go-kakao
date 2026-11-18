package app

import (
	"context"
	"io"
	"log/slog"
	"net/http"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/quic-go/quic-go/http3"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type App struct {
	runtimeCancel     context.CancelFunc
	runtimeErrors     chan error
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
	startedAt         time.Time
	sessionStore      *session.Store
	sessionTargets    admin.SessionManager
	readyCache        *runtimekit.ReadyStatusCache
	irisReady         irisReadyState
	irisClient        appIrisClient
	valkeyClient      valkey.Client
	writerGuard       *runtimekit.ValkeyWriterGuard
	quotaPool         *pgxpool.Pool
	metadataPool      *pgxpool.Pool // 세션 메타데이터용 pgx pool (nil이면 비활성화)
	workerRegistry    *workercontract.Registry
	workerProfileLoop *backgroundLoop
	adminAuthorizer   *admin.Authorizer
	adminAudit        *audit.ValkeyAuditLog

	// 아래 loop는 공유 pool·Valkey를 쓰므로 하나라도 멈추지 않으면 Close가 공유 자원을 닫지 않는다.
	ghostPrune     *backgroundLoop
	readyWarmer    *backgroundLoop
	valkeySampler  *backgroundLoop
	mentionPrune   *backgroundLoop
	analyticsPrune *backgroundLoop
}

type appIrisClient interface {
	Ping(context.Context) error
	Close() error
}
