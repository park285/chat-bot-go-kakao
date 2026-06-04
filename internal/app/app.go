package app

import (
	"context"
	"database/sql"
	"io"
	"log/slog"
	"net/http"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/quic-go/quic-go/http3"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type App struct {
	cfg                   *config.Config
	logger                *slog.Logger
	logCloser             io.Closer
	server                *http.Server
	h3Server              *http3.Server
	webhook               *iris.WebhookHandler
	webhookTaskPool       interface{ StopAndWait() }
	botCloser             interface{ Close() error }
	metrics               *observability.Metrics
	traceShutdown         func(context.Context) error
	startedAt             time.Time
	sessionStore          appSessionManager
	readyCache            *ReadyStatusCache
	irisClient            appIrisClient
	valkeyClient          valkey.Client
	quotaDB               *sql.DB
	metadataPool          *pgxpool.Pool      // 세션 메타데이터용 pgx pool (nil이면 비활성화)
	stopGhostPrune        context.CancelFunc // ghost prune goroutine 중지 (nil이면 미실행)
	ghostPruneDone        chan struct{}      // ghost prune goroutine 종료 신호
	stopNicknameReconcile context.CancelFunc // 닉네임 이력 reconciler goroutine 중지 (nil이면 미실행)
	nicknameReconcileDone chan struct{}      // 닉네임 이력 reconciler goroutine 종료 신호
}

type appIrisClient interface {
	Ping(context.Context) bool
	Close() error
}

type appSessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}
