package admin

import (
	"context"
	"fmt"
	"time"

	"github.com/valkey-io/valkey-go"
)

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

func (l *ValkeyAuditLog) popTailValueLocked(ctx context.Context, operation string) error {
	if err := l.client.Do(ctx, l.client.B().Rpop().Key(l.key).Build()).Error(); err != nil && !valkey.IsValkeyNil(err) {
		return fmt.Errorf("%s: %w", operation, err)
	}

	return nil
}
