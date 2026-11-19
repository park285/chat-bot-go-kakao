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
	metadataPool      *pgxpool.Pool
	workerRegistry    *workercontract.Registry
	workerProfileLoop *backgroundLoop
	adminAuthorizer   *admin.Authorizer
	adminAudit        *audit.ValkeyAuditLog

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
