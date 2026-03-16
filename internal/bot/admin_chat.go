package bot

import (
	"context"
	"fmt"
	"strconv"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
)

type adminAuditLogger interface {
	Append(ctx context.Context, entry *admin.AuditEntry) error
	List(ctx context.Context, options admin.AuditListOptions) (admin.AuditListPage, error)
}

type adminMemoryManager interface {
	ListMemories(ctx context.Context, adminUserID, roomID, userID string, limit int) (AdminMemoryListResult, error)
	DeleteMemory(ctx context.Context, adminUserID, id string) error
	MigrateMemoryScope(ctx context.Context, adminUserID, roomID, userID string) (AdminMemoryMigrationResult, error)
	ListCaptureDLQ(ctx context.Context, adminUserID string, limit int) ([]AdminDLQItem, error)
	RequeueCaptureDLQ(ctx context.Context, adminUserID, id string) error
}

type AdminMemoryListResult struct {
	ScopeKey string
	Items    []AdminMemoryItem
}

type AdminMemoryItem struct {
	ID          string
	ScopeKey    string
	RoomID      string
	UserID      string
	ThreadID    string
	Title       string
	Summary     string
	BodyPreview string
	BodyLength  int
	Tags        []string
	Importance  float64
	SourceKind  string
	CreatedAt   time.Time
	UpdatedAt   time.Time
}

type AdminMemoryMigrationResult struct {
	FromScope string
	ToScope   string
	Processed int
	Deleted   int64
}

type AdminDLQItem struct {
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

type AdminOptions struct {
	RoomIDs          []string
	Authorizer       *admin.Authorizer
	Runtime          admin.RuntimeSummary
	DependencyStatus func(context.Context) (admin.DependencyStatus, []string)
	Audit            adminAuditLogger
	Memory           adminMemoryManager
}

type adminChatController struct {
	rooms            map[string]struct{}
	authorizer       *admin.Authorizer
	runtime          admin.RuntimeSummary
	dependencyStatus func(context.Context) (admin.DependencyStatus, []string)
	audit            adminAuditLogger
	memory           adminMemoryManager
}

func newAdminChatController(opts *AdminOptions) *adminChatController {
	if opts == nil {
		return nil
	}

	controller := &adminChatController{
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

		controller.rooms[roomID] = struct{}{}
	}

	return controller
}

func (c *adminChatController) enabled() bool {
	return c != nil && len(c.rooms) > 0 && c.authorizer != nil
}

func (c *adminChatController) roomAllowed(roomID string) bool {
	if !c.enabled() {
		return false
	}

	_, ok := c.rooms[strings.TrimSpace(roomID)]

	return ok
}

func (c *adminChatController) authorizeUser(userID string, minimum admin.Role) (admin.Principal, int, bool) {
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
