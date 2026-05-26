package admin

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	HeaderAdminToken  = "X-Admin-Token"
	HeaderAdminUserID = "X-Admin-User-Id"
)

type DependencyStatus struct {
	Valkey        bool `json:"valkey"`
	Postgres      bool `json:"postgres"`
	Iris          bool `json:"iris"`
	MemoryService bool `json:"memoryService"`
	QuotaDB       bool `json:"quotaDB,omitempty"`
}

type RuntimeSummary struct {
	TraceConfigured      bool                      `json:"traceConfigured"`
	MetricsEnabled       bool                      `json:"metricsEnabled"`
	GuardEnabled         bool                      `json:"guardEnabled"`
	WebhookWorkerCount   int                       `json:"webhookWorkerCount"`
	WebhookQueueSize     int                       `json:"webhookQueueSize"`
	WorkerProfileVersion int                       `json:"workerProfileVersion"`
	WorkerProfileHash    string                    `json:"workerProfileHash,omitempty"`
	SessionMaxTurns      int                       `json:"sessionMaxTurns"`
	MemoryTopK           int                       `json:"memoryTopK"`
	MemoryContextLimit   int                       `json:"memoryContextLimit"`
	HandlerTimeout       string                    `json:"handlerTimeout"`
	ShutdownTimeout      string                    `json:"shutdownTimeout"`
	MemoryIndexTimeout   string                    `json:"memoryIndexTimeout"`
	IrisRequireHTTP2     bool                      `json:"irisRequireHTTP2"`
	Transport            string                    `json:"transport"`
	DrawWorkerProfile    *DrawWorkerProfileSummary `json:"drawWorkerProfile,omitempty"`
	DrawPool             *DrawPoolSummary          `json:"drawPool,omitempty"`
	DrawCounters         *DrawCountersSummary      `json:"drawCounters,omitempty"`
	WebhookReceive       *WebhookReceiveSummary    `json:"webhookReceive,omitempty"`
}

type DrawWorkerProfileSummary struct {
	Version           int    `json:"version"`
	ProfileID         string `json:"profileId,omitempty"`
	Source            string `json:"source,omitempty"`
	Hash              string `json:"hash,omitempty"`
	MinQueuePerWorker int    `json:"minQueuePerWorker,omitempty"`
}

type DrawPoolSummary struct {
	WorkersConfigured int `json:"workersConfigured"`
	QueueSize         int `json:"queueSize"`
}

type DrawCountersSummary struct {
	AcceptedCount  uint64 `json:"acceptedCount"`
	QueueFullCount uint64 `json:"queueFullCount"`
}

type WebhookReceiveSummary struct {
	WorkersConfigured int    `json:"workersConfigured"`
	QueueSize         int    `json:"queueSize"`
	Pending           int    `json:"pending"`
	InFlight          int    `json:"inFlight"`
	EnqueueRejected   uint64 `json:"enqueueRejected"`
	QueueFullCount    uint64 `json:"queueFullCount"`
	HandlerTimeouts   uint64 `json:"handlerTimeoutCount"`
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

type SessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type MemoryManager interface {
	ListByScope(ctx context.Context, scopeKey string, opts ...memory.ListOptions) (memory.ListResult, error)
	DeleteByID(ctx context.Context, id string) error
	MigrateScope(ctx context.Context, fromScope, toScope string) (memory.MigrationResult, error)
}

type statusBuilder func(context.Context) StatusResponse

type Handler struct {
	auth      *Authorizer
	startedAt time.Time
	now       func() time.Time
	build     statusBuilder
	sessions  SessionManager
	memory    MemoryManager
	auditLog  audit.AuditLogger
}

type adminPrincipalContextKey struct{}

func NewHandler(token string, allowedUserIDs []string, limiter *RateLimiter, startedAt time.Time, build statusBuilder, sessions SessionManager, memoryManager MemoryManager, auditLogger audit.AuditLogger) *Handler {
	return NewHandlerWithAuthorizer(NewAuthorizer(token, allowedUserIDs, nil, limiter), startedAt, build, sessions, memoryManager, auditLogger)
}

func NewHandlerWithAuthorizer(authorizer *Authorizer, startedAt time.Time, build statusBuilder, sessions SessionManager, memoryManager MemoryManager, auditLogger audit.AuditLogger) *Handler {
	return &Handler{
		auth:      authorizer,
		startedAt: startedAt.UTC(),
		now:       func() time.Time { return time.Now().UTC() },
		build:     build,
		sessions:  sessions,
		memory:    memoryManager,
		auditLog:  auditLogger,
	}
}
