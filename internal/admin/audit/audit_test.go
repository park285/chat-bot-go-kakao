package audit

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

const (
	auditActionMemoryDelete = "memory_delete"
	testAdminID             = "admin-1"
)

type auditLogTestEnv struct {
	client valkey.Client
	now    time.Time
	log    *ValkeyAuditLog
}

type recordingValkeyClient struct {
	valkey.Client

	commands [][]string
}

func (c *recordingValkeyClient) Do(ctx context.Context, cmd valkey.Completed) valkey.ValkeyResult {
	c.commands = append(c.commands, append([]string(nil), cmd.Commands()...))
	return c.Client.Do(ctx, cmd)
}

func (c *recordingValkeyClient) DoMulti(ctx context.Context, multi ...valkey.Completed) []valkey.ValkeyResult {
	for _, cmd := range multi {
		c.commands = append(c.commands, append([]string(nil), cmd.Commands()...))
	}

	return c.Client.DoMulti(ctx, multi...)
}

func (c *recordingValkeyClient) resetCommands() {
	c.commands = nil
}

func newAuditLogTestEnv(t *testing.T, retention time.Duration) auditLogTestEnv {
	t.Helper()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(func() {
		client.Close()
		server.Close()
	})

	now := time.Date(2026, time.March, 13, 12, 0, 0, 0, time.UTC)
	log := NewValkeyAuditLog(client, 10, retention)

	log.now = func() time.Time { return now }

	return auditLogTestEnv{
		client: client,
		now:    now,
		log:    log,
	}
}

func appendAuditEntries(ctx context.Context, t *testing.T, log *ValkeyAuditLog, entries ...AuditEntry) {
	t.Helper()

	for i := range entries {
		entry := entries[i]

		if err := log.Append(ctx, &entry); err != nil {
			t.Fatalf("Append(%s) error = %v", entry.Action, err)
		}
	}
}

func newAuditListFixture(now time.Time) []AuditEntry {
	return []AuditEntry{
		{Action: testActionSessionReset, AdminUserID: testAdminID, CreatedAt: now.Add(-3 * time.Hour).Format(time.RFC3339)},
		{Action: auditActionMemoryDelete, AdminUserID: testAdminID, CreatedAt: now.Add(-90 * time.Minute).Format(time.RFC3339)},
		{Action: auditActionMemoryDelete, AdminUserID: testAdminID, CreatedAt: now.Add(-30 * time.Minute).Format(time.RFC3339)},
	}
}

func TestValkeyAuditLogNilClientBehavior(t *testing.T) {
	t.Parallel()

	log := NewValkeyAuditLog(nil, 10, time.Hour)

	if err := log.Append(t.Context(), &AuditEntry{Action: testActionSessionReset}); !errors.Is(err, ErrAuditLogUnavailable) {
		t.Fatalf("Append() error = %v, want %v", err, ErrAuditLogUnavailable)
	}

	page, err := log.List(t.Context(), AuditListOptions{Limit: 10})
	if !errors.Is(err, ErrAuditLogUnavailable) {
		t.Fatalf("List() error = %v, want %v", err, ErrAuditLogUnavailable)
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

	env := newAuditLogTestEnv(t, time.Hour)
	appendAuditEntries(t.Context(), t, env.log,
		AuditEntry{
			Action:      testActionSessionReset,
			AdminUserID: testAdminID,
			CreatedAt:   env.now.Add(-2 * time.Hour).Format(time.RFC3339),
		},
		AuditEntry{
			Action:      auditActionMemoryDelete,
			AdminUserID: testAdminID,
			CreatedAt:   env.now.Add(-30 * time.Minute).Format(time.RFC3339),
		},
	)

	page, err := env.log.List(t.Context(), AuditListOptions{Limit: 10})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(page.Items) != 1 || page.Items[0].Action != auditActionMemoryDelete {
		t.Fatalf("page = %#v", page)
	}

	if page.HasMore {
		t.Fatal("page.HasMore = true, want false")
	}

	if got, want := page.TotalCount, 1; got != want {
		t.Fatalf("page.TotalCount = %d, want %d", got, want)
	}
}

func TestValkeyAuditLogListAppliesSinceAndHasMore(t *testing.T) {
	t.Parallel()

	env := newAuditLogTestEnv(t, 24*time.Hour)
	appendAuditEntries(t.Context(), t, env.log, newAuditListFixture(env.now)...)

	page, err := env.log.List(t.Context(), AuditListOptions{
		Limit:  1,
		Offset: 0,
		Since:  env.now.Add(-2 * time.Hour),
	})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if got, want := len(page.Items), 1; got != want {
		t.Fatalf("len(page.Items) = %d, want %d", got, want)
	}

	if got, want := page.Items[0].Action, auditActionMemoryDelete; got != want {
		t.Fatalf("page.Items[0].Action = %q, want %q", got, want)
	}

	if !page.HasMore {
		t.Fatal("page.HasMore = false, want true")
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

	ctx := t.Context()

	for _, entry := range []AuditEntry{
		{
			Action:      auditActionMemoryDelete,
			AdminUserID: testAdminID,
			CreatedAt:   now.Add(-45 * time.Minute).Format(time.RFC3339),
		},
		{
			Action:      auditActionMemoryDelete,
			AdminUserID: testAdminID,
			CreatedAt:   now.Add(-30 * time.Minute).Format(time.RFC3339),
		},
	} {
		appendErr := log.Append(ctx, &entry)
		if appendErr != nil {
			t.Fatalf("Append(%s) error = %v", entry.Action, appendErr)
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
		t.Fatal("page.HasMore = true, want false")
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

	ctx := t.Context()

	since := now.Add(-2 * time.Hour)
	if appendErr := log.Append(ctx, &AuditEntry{
		Action:      testActionSessionReset,
		AdminUserID: testAdminID,
		CreatedAt:   since.Format(time.RFC3339),
	}); appendErr != nil {
		t.Fatalf("Append() error = %v", appendErr)
	}

	page, err := log.List(ctx, AuditListOptions{Limit: 10, Since: since})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if got, want := len(page.Items), 1; got != want {
		t.Fatalf("len(page.Items) = %d, want %d", got, want)
	}

	if got, want := page.Items[0].Action, testActionSessionReset; got != want {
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

	ctx := t.Context()

	for i := range 3 {
		if appendErr := log.Append(ctx, &AuditEntry{
			Action:      auditActionMemoryDelete,
			AdminUserID: testAdminID,
			UserID:      fmt.Sprintf("user-%d", i),
			CreatedAt:   now.Add(time.Duration(i) * time.Minute).Format(time.RFC3339),
		}); appendErr != nil {
			t.Fatalf("Append(%d) error = %v", i, appendErr)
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

	if got, want := secondPage.Items[0].UserID, "user-1"; got != want {
		t.Fatalf("secondPage.Items[0].UserID = %q, want %q", got, want)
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

	_, err = log.List(t.Context(), AuditListOptions{Limit: 10, Cursor: "not-base64"})
	if !errors.Is(err, ErrInvalidAuditCursor) {
		t.Fatalf("List() error = %v, want %v", err, ErrInvalidAuditCursor)
	}
}

const testActionSessionReset = "session_reset"

func TestValkeyAuditLogListSkipsMalformedEntries(t *testing.T) {
	t.Parallel()

	env := newAuditLogTestEnv(t, 24*time.Hour)
	appendAuditEntries(t.Context(), t, env.log, AuditEntry{
		Action:      testActionSessionReset,
		AdminUserID: testAdminID,
		CreatedAt:   env.now.Add(-2 * time.Hour).Format(time.RFC3339),
	})

	if pushErr := env.client.Do(t.Context(), env.client.B().Lpush().Key(env.log.key).Element(`{"action":"broken","adminUserId":testAdminID,"createdAt":"not-a-time"}`).Build()).Error(); pushErr != nil {
		t.Fatalf("Lpush(invalid createdAt) error = %v", pushErr)
	}

	if pushErr := env.client.Do(t.Context(), env.client.B().Lpush().Key(env.log.key).Element(`{"action":`).Build()).Error(); pushErr != nil {
		t.Fatalf("Lpush(invalid json) error = %v", pushErr)
	}

	appendAuditEntries(t.Context(), t, env.log, AuditEntry{
		Action:      auditActionMemoryDelete,
		AdminUserID: testAdminID,
		CreatedAt:   env.now.Add(-30 * time.Minute).Format(time.RFC3339),
	})

	page, err := env.log.List(t.Context(), AuditListOptions{Limit: 10})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if got, want := len(page.Items), 2; got != want {
		t.Fatalf("len(page.Items) = %d, want %d", got, want)
	}

	if got, want := page.Items[0].Action, "memory_delete"; got != want {
		t.Fatalf("page.Items[0].Action = %q, want %q", got, want)
	}

	if got, want := page.Items[1].Action, testActionSessionReset; got != want {
		t.Fatalf("page.Items[1].Action = %q, want %q", got, want)
	}

	if got, want := page.TotalCount, 2; got != want {
		t.Fatalf("page.TotalCount = %d, want %d", got, want)
	}
}

func TestValkeyAuditLogListAvoidsFullRangeRead(t *testing.T) {
	t.Parallel()

	env := newAuditLogTestEnv(t, 24*time.Hour)
	recordingClient := &recordingValkeyClient{Client: env.client}

	env.log.client = recordingClient

	appendAuditEntries(t.Context(), t, env.log, newAuditListFixture(env.now)...)
	recordingClient.resetCommands()

	if _, err := env.log.List(t.Context(), AuditListOptions{Limit: 1, Since: env.now.Add(-2 * time.Hour)}); err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if hasRecordedCommand(recordingClient.commands, "LRANGE", env.log.key, "0", "-1") {
		t.Fatalf("List() used full range read: %#v", recordingClient.commands)
	}
}

func TestValkeyAuditLogAppendPrunesWithoutFullRangeReload(t *testing.T) {
	t.Parallel()

	env := newAuditLogTestEnv(t, time.Hour)
	recordingClient := &recordingValkeyClient{Client: env.client}

	env.log.client = recordingClient

	appendAuditEntries(t.Context(), t, env.log,
		AuditEntry{Action: testActionSessionReset, AdminUserID: testAdminID, CreatedAt: env.now.Add(-2 * time.Hour).Format(time.RFC3339)},
		AuditEntry{Action: auditActionMemoryDelete, AdminUserID: testAdminID, CreatedAt: env.now.Add(-30 * time.Minute).Format(time.RFC3339)},
	)
	recordingClient.resetCommands()

	if err := env.log.Append(t.Context(), &AuditEntry{Action: auditActionMemoryDelete, AdminUserID: testAdminID, CreatedAt: env.now.Format(time.RFC3339)}); err != nil {
		t.Fatalf("Append() error = %v", err)
	}

	if hasRecordedCommand(recordingClient.commands, "LRANGE", env.log.key, "0", "-1") {
		t.Fatalf("Append() prune used full range read: %#v", recordingClient.commands)
	}

	page, err := env.log.List(t.Context(), AuditListOptions{Limit: 10})
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if got, want := page.TotalCount, 2; got != want {
		t.Fatalf("page.TotalCount = %d, want %d", got, want)
	}
}

func hasRecordedCommand(commands [][]string, want ...string) bool {
	for _, command := range commands {
		if slices.Equal(command, want) {
			return true
		}
	}

	return false
}
