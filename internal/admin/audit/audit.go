package audit

import (
	"context"
	"errors"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"
)

const (
	DefaultAuditLogKey = "chatbot:admin:audit"
	AuditListMaxLimit  = 200
	AuditListChunkSize = 64
)

var (
	ErrAuditLogUnavailable = errors.New("admin audit log unavailable")
	ErrInvalidAuditCursor  = errors.New("invalid admin audit cursor")
)

type AuditEntry struct {
	Action      string `json:"action"`
	AdminUserID string `json:"adminUserId"`
	RoomID      string `json:"roomId,omitempty"`
	ThreadID    string `json:"threadId,omitempty"`
	UserID      string `json:"userId,omitempty"`
	MemoryID    string `json:"memoryId,omitempty"`
	FromScope   string `json:"fromScope,omitempty"`
	ToScope     string `json:"toScope,omitempty"`
	CreatedAt   string `json:"createdAt"`
}

type AuditLogger interface {
	Append(ctx context.Context, entry *AuditEntry) error
	List(ctx context.Context, options AuditListOptions) (AuditListPage, error)
}

type AuditListOptions struct {
	Limit  int
	Offset int
	Since  time.Time
	Cursor string
}

type AuditListPage struct {
	Items      []AuditEntry `json:"items"`
	HasMore    bool         `json:"hasMore"`
	TotalCount int          `json:"totalCount"`
	NextCursor string       `json:"nextCursor,omitempty"`
}

type normalizedAuditListOptions struct {
	limit  int
	offset int
}

type auditTailValue struct {
	value  string
	exists bool
}

type ValkeyAuditLog struct {
	client     valkey.Client
	key        string
	maxEntries int
	retention  time.Duration
	now        func() time.Time
	mu         sync.Mutex
}
