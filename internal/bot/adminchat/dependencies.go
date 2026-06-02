package adminchat

import (
	"context"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type MessageMeta struct {
	RoomID string
	UserID string
}

type ReplyPolicy = bottypes.ReplyPolicy

type AuditLogger interface {
	Append(ctx context.Context, entry *audit.AuditEntry) error
	List(ctx context.Context, options audit.AuditListOptions) (audit.AuditListPage, error)
}

type MemoryManager interface {
	ListMemories(ctx context.Context, adminUserID, roomID, userID string, limit int) (MemoryListResult, error)
	DeleteMemory(ctx context.Context, adminUserID, id string) error
	MigrateMemoryScope(ctx context.Context, adminUserID, roomID, userID string) (MemoryMigrationResult, error)
	ListCaptureDLQ(ctx context.Context, adminUserID string, limit int) ([]DLQItem, error)
	RequeueCaptureDLQ(ctx context.Context, adminUserID, id string) error
}

type MemoryListResult struct {
	ScopeKey string
	Items    []MemoryItem
}

type MemoryItem = admin.MemoryPreview

type MemoryMigrationResult struct {
	FromScope string
	ToScope   string
	Processed int
	Deleted   int64
}

type DLQItem struct {
	ID            string
	RoomID        string
	UserID        string
	ThreadID      string
	PromptPreview string
	PromptLength  int
	AnswerPreview string
	AnswerLength  int
	Attempts      int
	LastError     string
	FailedAt      string
}

type SessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type Dependencies struct {
	Chat     *Chat
	Sessions SessionStore
	Messages *messageprovider.Provider
	Logger   *slog.Logger

	SendReplyWithPolicy func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
}

type Controller struct {
	chat     *Chat
	sessions SessionStore
	messages *messageprovider.Provider
	logger   *slog.Logger

	sendReplyWithPolicy func(ctx context.Context, meta *MessageMeta, message string, policy ReplyPolicy) bool
}

func NewController(deps Dependencies) Controller {
	return Controller{
		chat:                deps.Chat,
		sessions:            deps.Sessions,
		messages:            deps.Messages,
		logger:              deps.Logger,
		sendReplyWithPolicy: deps.SendReplyWithPolicy,
	}
}

type Options struct {
	RoomIDs          []string
	Authorizer       *admin.Authorizer
	Runtime          admin.RuntimeSummary
	DependencyStatus func(context.Context) (admin.DependencyStatus, []string)
	Audit            AuditLogger
	Memory           MemoryManager
}

type Chat struct {
	rooms            map[string]struct{}
	authorizer       *admin.Authorizer
	runtime          admin.RuntimeSummary
	dependencyStatus func(context.Context) (admin.DependencyStatus, []string)
	audit            AuditLogger
	memory           MemoryManager
}

func NewChat(opts *Options) *Chat {
	if opts == nil {
		return nil
	}

	c := &Chat{
		rooms:            make(map[string]struct{}, len(opts.RoomIDs)),
		authorizer:       opts.Authorizer,
		runtime:          opts.Runtime,
		dependencyStatus: opts.DependencyStatus,
		audit:            opts.Audit,
		memory:           opts.Memory,
	}
	for _, roomID := range opts.RoomIDs {
		roomID = strings.TrimSpace(roomID)
		if roomID == "" {
			continue
		}

		c.rooms[roomID] = struct{}{}
	}

	return c
}

func (c *Chat) Enabled() bool {
	return c != nil && len(c.rooms) > 0 && c.authorizer != nil
}

func (c *Chat) RoomAllowed(roomID string) bool {
	if !c.Enabled() {
		return false
	}

	_, ok := c.rooms[strings.TrimSpace(roomID)]

	return ok
}

func (c *Chat) AuthorizeUser(userID string, minimum admin.Role) (admin.Principal, int, bool) {
	if c == nil {
		return admin.Principal{}, 0, false
	}

	if c.authorizer == nil {
		return admin.Principal{}, 0, false
	}

	return c.authorizer.AuthorizeUser(strings.TrimSpace(userID), minimum)
}

func parsePositiveInt(options map[string]string, key string, defaultValue, maxValue int) (int, error) {
	if options == nil {
		return defaultValue, nil
	}

	raw := strings.TrimSpace(options[key])
	if raw == "" {
		return defaultValue, nil
	}

	value, err := strconv.Atoi(raw)
	if err != nil || value <= 0 {
		return 0, fmt.Errorf("%s must be a positive integer", key)
	}

	if maxValue > 0 && value > maxValue {
		value = maxValue
	}

	return value, nil
}

func parseNonNegativeInt(options map[string]string, key string, defaultValue int) (int, error) {
	if options == nil {
		return defaultValue, nil
	}

	raw := strings.TrimSpace(options[key])
	if raw == "" {
		return defaultValue, nil
	}

	value, err := strconv.Atoi(raw)
	if err != nil || value < 0 {
		return 0, fmt.Errorf("%s must be a non-negative integer", key)
	}

	return value, nil
}

func parseRFC3339Option(options map[string]string, key string) (time.Time, error) {
	if options == nil {
		return time.Time{}, nil
	}

	raw := strings.TrimSpace(options[key])
	if raw == "" {
		return time.Time{}, nil
	}

	parsed, err := time.Parse(time.RFC3339, raw)
	if err != nil {
		return time.Time{}, fmt.Errorf("%s must be RFC3339", key)
	}

	return parsed.UTC(), nil
}

func lookupOption(options map[string]string, positionals []string, key string, index int) string {
	if options != nil {
		if value := strings.TrimSpace(options[key]); value != "" {
			return value
		}
	}

	if index >= 0 && index < len(positionals) {
		return strings.TrimSpace(positionals[index])
	}

	return ""
}
