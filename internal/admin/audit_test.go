package admin

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func TestValkeyAuditLogNilClientBehavior(t *testing.T) {
	t.Parallel()

	log := NewValkeyAuditLog(nil, 10, time.Hour)

	if err := log.Append(context.Background(), AuditEntry{Action: "session_reset"}); !errors.Is(err, errAuditLogUnavailable) {
		t.Fatalf("Append() error = %v, want %v", err, errAuditLogUnavailable)
	}

	page, err := log.List(context.Background(), AuditListOptions{Limit: 10})
	if !errors.Is(err, errAuditLogUnavailable) {
		t.Fatalf("List() error = %v, want %v", err, errAuditLogUnavailable)
	}
	if len(page.Items) != 0 || page.HasMore {
		t.Fatalf("page = %#v, want empty result on unavailable audit log", page)
	}
	if page.TotalCount != 0 {
		t.Fatalf("page.TotalCount = %d, want 0", page.TotalCount)
	}
}

func TestValkeyAuditLogPrunesExpiredEntries(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	now := time.Date(2026, time.March, 13, 12, 0, 0, 0, time.UTC)
	log := NewValkeyAuditLog(client, 10, time.Hour)
	log.now = func() time.Time { return now }

	ctx := context.Background()
	if err := log.Append(ctx, AuditEntry{
		Action:      "session_reset",
		AdminUserID: "admin-1",
		CreatedAt:   now.Add(-2 * time.Hour).Format(time.RFC3339),
	}); err != nil {
		t.Fatalf("Append(old) error = %v", err)
	}
	if err := log.Append(ctx, AuditEntry{
		Action:      "memory_delete",
		AdminUserID: "admin-1",
		CreatedAt:   now.Add(-30 * time.Minute).Format(time.RFC3339),
	}); err != nil {
		t.Fatalf("Append(new) error = %v", err)
	}

	page, err := log.List(ctx, AuditListOptions{Limit: 10})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}
	if len(page.Items) != 1 || page.Items[0].Action != "memory_delete" {
		t.Fatalf("page = %#v", page)
	}
	if page.HasMore {
		t.Fatalf("page.HasMore = true, want false")
	}
	if got, want := page.TotalCount, 1; got != want {
		t.Fatalf("page.TotalCount = %d, want %d", got, want)
	}
}

func TestValkeyAuditLogListAppliesSinceAndHasMore(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	now := time.Date(2026, time.March, 13, 12, 0, 0, 0, time.UTC)
	log := NewValkeyAuditLog(client, 10, 24*time.Hour)
	log.now = func() time.Time { return now }

	ctx := context.Background()
	for _, entry := range []AuditEntry{
		{
			Action:      "session_reset",
			AdminUserID: "admin-1",
			CreatedAt:   now.Add(-3 * time.Hour).Format(time.RFC3339),
		},
		{
			Action:      "memory_delete",
			AdminUserID: "admin-1",
			CreatedAt:   now.Add(-90 * time.Minute).Format(time.RFC3339),
		},
		{
			Action:      "memory_delete",
			AdminUserID: "admin-1",
			CreatedAt:   now.Add(-30 * time.Minute).Format(time.RFC3339),
		},
	} {
		if err := log.Append(ctx, entry); err != nil {
			t.Fatalf("Append(%s) error = %v", entry.Action, err)
		}
	}

	page, err := log.List(ctx, AuditListOptions{
		Limit:  1,
		Offset: 0,
		Since:  now.Add(-2 * time.Hour),
	})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if got, want := len(page.Items), 1; got != want {
		t.Fatalf("len(page.Items) = %d, want %d", got, want)
	}
	if got, want := page.Items[0].Action, "memory_delete"; got != want {
		t.Fatalf("page.Items[0].Action = %q, want %q", got, want)
	}
	if !page.HasMore {
		t.Fatalf("page.HasMore = false, want true")
	}
	if got, want := page.TotalCount, 2; got != want {
		t.Fatalf("page.TotalCount = %d, want %d", got, want)
	}
}

func TestValkeyAuditLogListOffsetPastFilteredResults(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	now := time.Date(2026, time.March, 13, 12, 0, 0, 0, time.UTC)
	log := NewValkeyAuditLog(client, 10, 24*time.Hour)
	log.now = func() time.Time { return now }

	ctx := context.Background()
	for _, entry := range []AuditEntry{
		{
			Action:      "memory_delete",
			AdminUserID: "admin-1",
			CreatedAt:   now.Add(-45 * time.Minute).Format(time.RFC3339),
		},
		{
			Action:      "memory_delete",
			AdminUserID: "admin-1",
			CreatedAt:   now.Add(-30 * time.Minute).Format(time.RFC3339),
		},
	} {
		if err := log.Append(ctx, entry); err != nil {
			t.Fatalf("Append(%s) error = %v", entry.Action, err)
		}
	}

	page, err := log.List(ctx, AuditListOptions{
		Limit:  10,
		Offset: 5,
		Since:  now.Add(-time.Hour),
	})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}
	if len(page.Items) != 0 {
		t.Fatalf("len(page.Items) = %d, want 0", len(page.Items))
	}
	if page.HasMore {
		t.Fatalf("page.HasMore = true, want false")
	}
	if got, want := page.TotalCount, 2; got != want {
		t.Fatalf("page.TotalCount = %d, want %d", got, want)
	}
}

func TestValkeyAuditLogListIncludesSinceBoundary(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	now := time.Date(2026, time.March, 13, 12, 0, 0, 0, time.UTC)
	log := NewValkeyAuditLog(client, 10, 24*time.Hour)
	log.now = func() time.Time { return now }

	ctx := context.Background()
	since := now.Add(-2 * time.Hour)
	if err := log.Append(ctx, AuditEntry{
		Action:      "session_reset",
		AdminUserID: "admin-1",
		CreatedAt:   since.Format(time.RFC3339),
	}); err != nil {
		t.Fatalf("Append() error = %v", err)
	}

	page, err := log.List(ctx, AuditListOptions{Limit: 10, Since: since})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}
	if got, want := len(page.Items), 1; got != want {
		t.Fatalf("len(page.Items) = %d, want %d", got, want)
	}
	if got, want := page.Items[0].Action, "session_reset"; got != want {
		t.Fatalf("page.Items[0].Action = %q, want %q", got, want)
	}
	if got, want := page.TotalCount, 1; got != want {
		t.Fatalf("page.TotalCount = %d, want %d", got, want)
	}
}

func TestValkeyAuditLogListUsesCursorForNextPage(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	now := time.Date(2026, time.March, 13, 12, 0, 0, 0, time.UTC)
	log := NewValkeyAuditLog(client, 10, 24*time.Hour)
	log.now = func() time.Time { return now }

	ctx := context.Background()
	for i := range 3 {
		if err := log.Append(ctx, AuditEntry{
			Action:      "memory_delete",
			AdminUserID: "admin-1",
			MemoryID:    fmt.Sprintf("m%d", i),
			CreatedAt:   now.Add(time.Duration(i) * time.Minute).Format(time.RFC3339),
		}); err != nil {
			t.Fatalf("Append(%d) error = %v", i, err)
		}
	}

	firstPage, err := log.List(ctx, AuditListOptions{Limit: 1})
	if err != nil {
		t.Fatalf("List(firstPage) error = %v", err)
	}
	if !firstPage.HasMore || firstPage.NextCursor == "" {
		t.Fatalf("firstPage = %#v, want next cursor", firstPage)
	}

	secondPage, err := log.List(ctx, AuditListOptions{Limit: 1, Cursor: firstPage.NextCursor})
	if err != nil {
		t.Fatalf("List(secondPage) error = %v", err)
	}
	if got, want := len(secondPage.Items), 1; got != want {
		t.Fatalf("len(secondPage.Items) = %d, want %d", got, want)
	}
	if got, want := secondPage.Items[0].MemoryID, "m1"; got != want {
		t.Fatalf("secondPage.Items[0].MemoryID = %q, want %q", got, want)
	}
	if got, want := secondPage.TotalCount, 3; got != want {
		t.Fatalf("secondPage.TotalCount = %d, want %d", got, want)
	}
}

func TestValkeyAuditLogListRejectsInvalidCursor(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	log := NewValkeyAuditLog(client, 10, time.Hour)
	_, err = log.List(context.Background(), AuditListOptions{Limit: 10, Cursor: "not-base64"})
	if !errors.Is(err, errInvalidAuditCursor) {
		t.Fatalf("List() error = %v, want %v", err, errInvalidAuditCursor)
	}
}

func TestValkeyAuditLogListSkipsMalformedEntries(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	now := time.Date(2026, time.March, 13, 12, 0, 0, 0, time.UTC)
	log := NewValkeyAuditLog(client, 10, 24*time.Hour)
	log.now = func() time.Time { return now }

	ctx := context.Background()
	if err := log.Append(ctx, AuditEntry{
		Action:      "session_reset",
		AdminUserID: "admin-1",
		CreatedAt:   now.Add(-2 * time.Hour).Format(time.RFC3339),
	}); err != nil {
		t.Fatalf("Append(old valid) error = %v", err)
	}
	if err := client.Do(ctx, client.B().Lpush().Key(log.key).Element(`{"action":"broken","adminUserId":"admin-1","createdAt":"not-a-time"}`).Build()).Error(); err != nil {
		t.Fatalf("Lpush(invalid createdAt) error = %v", err)
	}
	if err := client.Do(ctx, client.B().Lpush().Key(log.key).Element(`{"action":`).Build()).Error(); err != nil {
		t.Fatalf("Lpush(invalid json) error = %v", err)
	}
	if err := log.Append(ctx, AuditEntry{
		Action:      "memory_delete",
		AdminUserID: "admin-1",
		CreatedAt:   now.Add(-30 * time.Minute).Format(time.RFC3339),
	}); err != nil {
		t.Fatalf("Append(new valid) error = %v", err)
	}

	page, err := log.List(ctx, AuditListOptions{Limit: 10})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}
	if got, want := len(page.Items), 2; got != want {
		t.Fatalf("len(page.Items) = %d, want %d", got, want)
	}
	if got, want := page.Items[0].Action, "memory_delete"; got != want {
		t.Fatalf("page.Items[0].Action = %q, want %q", got, want)
	}
	if got, want := page.Items[1].Action, "session_reset"; got != want {
		t.Fatalf("page.Items[1].Action = %q, want %q", got, want)
	}
	if got, want := page.TotalCount, 2; got != want {
		t.Fatalf("page.TotalCount = %d, want %d", got, want)
	}
}
