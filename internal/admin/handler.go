package admin

import (
	"context"
	"errors"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	HeaderAdminToken  = "X-Admin-Token"
	HeaderAdminUserID = "X-Admin-User-Id"
)

type DependencyStatus struct {
	Valkey   bool `json:"valkey"`
	Postgres bool `json:"postgres"`
	Iris     bool `json:"iris"`
	QuotaDB  bool `json:"quotaDB"`
}

type RuntimeSummary struct {
	TraceConfigured       bool                       `json:"traceConfigured"`
	MetricsEnabled        bool                       `json:"metricsEnabled"`
	GuardEnabled          bool                       `json:"guardEnabled"`
	StackWorkerProfile    *StackWorkerProfileSummary `json:"stackWorkerProfile,omitempty"`
	HandlerTimeout        string                     `json:"handlerTimeout"`
	ShutdownTimeout       string                     `json:"shutdownTimeout"`
	WorkerShutdownTimeout string                     `json:"workerShutdownTimeout"`
	Transport             string                     `json:"transport"`
	DrawPool              *DrawPoolSummary           `json:"drawPool,omitempty"`
	DrawCounters          *DrawCountersSummary       `json:"drawCounters,omitempty"`
}

type StackWorkerProfileSummary struct {
	ContractVersion int    `json:"contractVersion"`
	ProfileID       string `json:"profileId"`
	ProfileHash     string `json:"profileHash"`
}

type DrawPoolSummary struct {
	WorkersConfigured int `json:"workersConfigured"`
	QueueSize         int `json:"queueSize"`
}

type DrawCountersSummary struct {
	AcceptedCount  uint64 `json:"acceptedCount"`
	QueueFullCount uint64 `json:"queueFullCount"`
}

type StatusResponse struct {
	Status        string           `json:"status"`
	StartedAt     string           `json:"startedAt"`
	UptimeSeconds int64            `json:"uptimeSeconds"`
	AdminUserID   string           `json:"adminUserId,omitempty"`
	AdminRole     string           `json:"adminRole,omitempty"`
	Dependencies  DependencyStatus `json:"dependencies"`
	Runtime       RuntimeSummary   `json:"runtime"`
}

// ErrSessionTargetBusy는 SessionManager.Reset이 대상 잠금 점유로 아무것도 바꾸지 않고 거절했음을 뜻한다.
// HTTP handler는 이를 409로 내며, 소비자는 실행하지 않았다고 확정된 거절로 다룬다.
var ErrSessionTargetBusy = errors.New("session target busy")

type SessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type statusBuilder func(context.Context) StatusResponse

type Handler struct {
	auth      *Authorizer
	startedAt time.Time
	now       func() time.Time
	build     statusBuilder
	sessions  SessionManager
	auditLog  audit.AuditLogger
	logger    *slog.Logger
}

type adminPrincipalContextKey struct{}

func NewHandler(token string, allowedUserIDs []string, limiter *RateLimiter, startedAt time.Time, build statusBuilder, sessions SessionManager, auditLogger audit.AuditLogger) *Handler {
	return NewHandlerWithAuthorizer(NewAuthorizer(token, allowedUserIDs, nil, limiter), startedAt, build, sessions, auditLogger, nil)
}

func NewHandlerWithAuthorizer(authorizer *Authorizer, startedAt time.Time, build statusBuilder, sessions SessionManager, auditLogger audit.AuditLogger, logger *slog.Logger) *Handler {
	return &Handler{
		auth:      authorizer,
		startedAt: startedAt.UTC(),
		now:       func() time.Time { return time.Now().UTC() },
		build:     build,
		sessions:  sessions,
		auditLog:  auditLogger,
		logger:    logger,
	}
}

func (h *Handler) deniedLogger() *slog.Logger {
	if h.logger != nil {
		return h.logger
	}

	return slog.Default()
}
