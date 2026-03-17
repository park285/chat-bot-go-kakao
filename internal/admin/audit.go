package admin

import (
	"context"
	"encoding/base64"
	"errors"
	"fmt"
	"strings"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const (
	defaultAuditLogKey = "chatbot:admin:audit"
	auditListMaxLimit  = 200
	auditListChunkSize = 64
)

var (
	errAuditLogUnavailable = errors.New("admin audit log unavailable")
	errInvalidAuditCursor  = errors.New("invalid admin audit cursor")
)

const auditCursorPrefix = "offset:"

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

func NewValkeyAuditLog(client valkey.Client, maxEntries int, retention time.Duration) *ValkeyAuditLog {
	if maxEntries <= 0 {
		maxEntries = 500
	}

	return &ValkeyAuditLog{
		client:     client,
		key:        defaultAuditLogKey,
		maxEntries: maxEntries,
		retention:  retention,
		now:        func() time.Time { return time.Now().UTC() },
	}
}

func (l *ValkeyAuditLog) Append(ctx context.Context, entry *AuditEntry) error {
	client, err := l.clientOrError()
	if err != nil {
		return fmt.Errorf("get admin audit client: %w", err)
	}

	if client == nil {
		return nil
	}

	l.mu.Lock()
	defer l.mu.Unlock()

	entry.Action = strings.TrimSpace(entry.Action)
	entry.AdminUserID = strings.TrimSpace(entry.AdminUserID)
	entry.RoomID = strings.TrimSpace(entry.RoomID)
	entry.ThreadID = strings.TrimSpace(entry.ThreadID)
	entry.UserID = strings.TrimSpace(entry.UserID)
	entry.MemoryID = strings.TrimSpace(entry.MemoryID)
	entry.FromScope = strings.TrimSpace(entry.FromScope)

	entry.ToScope = strings.TrimSpace(entry.ToScope)
	if entry.CreatedAt == "" {
		entry.CreatedAt = time.Now().UTC().Format(time.RFC3339)
	}

	raw, err := jsonx.Marshal(entry)
	if err != nil {
		return fmt.Errorf("encode admin audit entry: %w", err)
	}

	results := client.DoMulti(ctx,
		client.B().Lpush().Key(l.key).Element(string(raw)).Build(),
		client.B().Ltrim().Key(l.key).Start(0).Stop(int64(l.maxEntries-1)).Build(),
	)
	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("append admin audit entry: %w", err)
		}
	}

	if err := l.pruneExpiredLocked(ctx); err != nil {
		return fmt.Errorf("prune expired admin audit entries: %w", err)
	}

	return nil
}

func (l *ValkeyAuditLog) List(ctx context.Context, options AuditListOptions) (AuditListPage, error) {
	client, err := l.clientOrError()
	if err != nil {
		return AuditListPage{}, fmt.Errorf("get admin audit client: %w", err)
	}

	if client == nil {
		return AuditListPage{}, nil
	}

	l.mu.Lock()
	defer l.mu.Unlock()

	normalized, err := normalizeAuditListOptions(options)
	if err != nil {
		return AuditListPage{}, fmt.Errorf("normalize audit list options: %w", err)
	}

	if pruneErr := l.pruneExpiredLocked(ctx); pruneErr != nil {
		return AuditListPage{}, fmt.Errorf("prune expired admin audit entries before list: %w", pruneErr)
	}

	page, err := l.listEntriesLocked(ctx, normalized, options.Since.UTC())
	if err != nil {
		return AuditListPage{}, fmt.Errorf("list admin audit entries: %w", err)
	}

	return page, nil
}

func (l *ValkeyAuditLog) pruneExpiredLocked(ctx context.Context) error {
	if l == nil {
		return nil
	}

	if l.client == nil {
		return errAuditLogUnavailable
	}

	if l.retention <= 0 {
		return nil
	}

	pruneExpired, cutoff := l.auditFilterCutoff()
	if !pruneExpired {
		return nil
	}

	for {
		tail, err := l.loadTailValueLocked(ctx, "load admin audit tail for pruning")
		if err != nil {
			return fmt.Errorf("load admin audit tail for pruning: %w", err)
		}

		if !tail.exists {
			return nil
		}

		_, createdAt, ok := decodeAuditValue(tail.value)
		if ok && !createdAt.Before(cutoff) {
			return nil
		}

		if err := l.popTailValueLocked(ctx, "pop pruned admin audit tail"); err != nil {
			return fmt.Errorf("pop pruned admin audit tail: %w", err)
		}
	}
}

func parseAuditCreatedAt(raw string) (time.Time, bool) {
	createdAt, err := time.Parse(time.RFC3339Nano, strings.TrimSpace(raw))
	if err != nil {
		return time.Time{}, false
	}

	return createdAt.UTC(), true
}

func normalizeAuditListOptions(options AuditListOptions) (normalizedAuditListOptions, error) {
	limit := options.Limit
	if limit <= 0 {
		limit = 50
	}

	if limit > auditListMaxLimit {
		limit = auditListMaxLimit
	}

	offset := options.Offset
	if strings.TrimSpace(options.Cursor) != "" {
		parsed, err := decodeAuditCursor(options.Cursor)
		if err != nil {
			return normalizedAuditListOptions{}, fmt.Errorf("decode audit cursor: %w", err)
		}

		offset = parsed
	}

	if offset < 0 {
		offset = 0
	}

	return normalizedAuditListOptions{limit: limit, offset: offset}, nil
}

func (l *ValkeyAuditLog) listEntriesLocked(ctx context.Context, options normalizedAuditListOptions, since time.Time) (AuditListPage, error) {
	totalValues, err := l.loadValueCountLocked(ctx, "load admin audit length")
	if err != nil {
		return AuditListPage{}, fmt.Errorf("load admin audit length: %w", err)
	}

	if totalValues == 0 {
		return AuditListPage{}, nil
	}

	pruneExpired, cutoff := l.auditFilterCutoff()
	scan := newAuditPageScan(options)

	for start := 0; start < totalValues; start += auditListChunkSize {
		if err := l.scanAuditChunkLocked(ctx, start, totalValues, since, pruneExpired, cutoff, &scan); err != nil {
			return AuditListPage{}, fmt.Errorf("scan admin audit entries chunk: %w", err)
		}
	}

	page := AuditListPage{
		Items:      scan.items,
		TotalCount: scan.totalCount,
		HasMore:    options.offset+len(scan.items) < scan.totalCount,
	}
	if page.HasMore {
		page.NextCursor = encodeAuditCursor(options.offset + len(scan.items))
	}

	return page, nil
}

type auditPageScan struct {
	items      []AuditEntry
	limit      int
	offset     int
	totalCount int
}

func newAuditPageScan(options normalizedAuditListOptions) auditPageScan {
	return auditPageScan{
		items:  make([]AuditEntry, 0, options.limit),
		limit:  options.limit,
		offset: options.offset,
	}
}

func (l *ValkeyAuditLog) scanAuditChunkLocked(ctx context.Context, start, totalValues int, since time.Time, pruneExpired bool, cutoff time.Time, scan *auditPageScan) error {
	stop := min(totalValues-1, start+auditListChunkSize-1)

	values, err := l.loadValuesRangeLocked(ctx, start, stop, "load admin audit entries page")
	if err != nil {
		return fmt.Errorf("load admin audit entries page: %w", err)
	}

	for _, value := range values {
		entry, include := includeAuditEntry(value, since, pruneExpired, cutoff)
		if !include {
			continue
		}

		if scan.totalCount >= scan.offset && len(scan.items) < scan.limit {
			scan.items = append(scan.items, entry)
		}

		scan.totalCount++
	}

	return nil
}

func (l *ValkeyAuditLog) loadValueCountLocked(ctx context.Context, operation string) (int, error) {
	resp := l.client.Do(ctx, l.client.B().Llen().Key(l.key).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return 0, fmt.Errorf("%s: %w", operation, err)
	}

	count, err := resp.ToInt64()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return 0, nil
		}

		return 0, fmt.Errorf("decode %s: %w", operation, err)
	}

	return int(count), nil
}

func (l *ValkeyAuditLog) auditFilterCutoff() (bool, time.Time) {
	if l.retention <= 0 {
		return false, time.Time{}
	}

	return true, l.now().Add(-l.retention)
}

func (l *ValkeyAuditLog) loadValuesRangeLocked(ctx context.Context, start, stop int, operation string) ([]string, error) {
	resp := l.client.Do(ctx, l.client.B().Lrange().Key(l.key).Start(int64(start)).Stop(int64(stop)).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return nil, fmt.Errorf("%s: %w", operation, err)
	}

	values, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return []string{}, nil
		}

		return nil, fmt.Errorf("decode %s: %w", operation, err)
	}

	return values, nil
}

func (l *ValkeyAuditLog) loadTailValueLocked(ctx context.Context, operation string) (auditTailValue, error) {
	resp := l.client.Do(ctx, l.client.B().Lindex().Key(l.key).Index(-1).Build())

	respErr := resp.Error()
	if respErr != nil && !valkey.IsValkeyNil(respErr) {
		return auditTailValue{}, fmt.Errorf("%s: %w", operation, respErr)
	}

	value, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return auditTailValue{}, nil
		}

		return auditTailValue{}, fmt.Errorf("decode %s: %w", operation, err)
	}

	return auditTailValue{value: value, exists: true}, nil
}

func includeAuditEntry(value string, since time.Time, pruneExpired bool, cutoff time.Time) (AuditEntry, bool) {
	entry, createdAt, ok := decodeAuditValue(value)
	if !ok {
		return AuditEntry{}, false
	}

	if pruneExpired && createdAt.Before(cutoff) {
		return AuditEntry{}, false
	}

	if !since.IsZero() && createdAt.Before(since) {
		return AuditEntry{}, false
	}

	return entry, true
}

func decodeAuditValue(value string) (AuditEntry, time.Time, bool) {
	var entry AuditEntry
	if err := jsonx.Unmarshal([]byte(value), &entry); err != nil {
		return AuditEntry{}, time.Time{}, false
	}

	createdAt, ok := parseAuditCreatedAt(entry.CreatedAt)
	if !ok {
		return AuditEntry{}, time.Time{}, false
	}

	return entry, createdAt, true
}

func (l *ValkeyAuditLog) popTailValueLocked(ctx context.Context, operation string) error {
	if err := l.client.Do(ctx, l.client.B().Rpop().Key(l.key).Build()).Error(); err != nil && !valkey.IsValkeyNil(err) {
		return fmt.Errorf("%s: %w", operation, err)
	}

	return nil
}

func (l *ValkeyAuditLog) clientOrError() (valkey.Client, error) {
	if l == nil {
		return nil, errAuditLogUnavailable
	}

	if l.client == nil {
		return nil, errAuditLogUnavailable
	}

	return l.client, nil
}

func encodeAuditCursor(offset int) string {
	if offset < 0 {
		offset = 0
	}

	raw := fmt.Sprintf("%s%d", auditCursorPrefix, offset)

	return base64.RawURLEncoding.EncodeToString([]byte(raw))
}

func decodeAuditCursor(raw string) (int, error) {
	raw = strings.TrimSpace(raw)
	if raw == "" {
		return 0, nil
	}

	decoded, err := base64.RawURLEncoding.DecodeString(raw)
	if err != nil {
		return 0, errInvalidAuditCursor
	}

	text := string(decoded)
	if !strings.HasPrefix(text, auditCursorPrefix) {
		return 0, errInvalidAuditCursor
	}

	offsetText := strings.TrimPrefix(text, auditCursorPrefix)
	if offsetText == "" {
		return 0, errInvalidAuditCursor
	}

	var offset int
	if _, err := fmt.Sscanf(offsetText, "%d", &offset); err != nil || offset < 0 {
		return 0, errInvalidAuditCursor
	}

	return offset, nil
}
