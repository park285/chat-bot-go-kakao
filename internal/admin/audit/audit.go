package audit

import (
	"context"
	"errors"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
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

type StateAuditLog struct {
	db         *statedb.DB
	maxEntries int
	retention  time.Duration
	now        func() time.Time
}
