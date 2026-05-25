package audit

import (
	"slices"
	"testing"
	"time"
)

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
