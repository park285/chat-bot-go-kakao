package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestWebhookInboxBacklogSnapshotIndexContract(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	var definition string

	if err := db.QueryRow(t.Context(), `
		SELECT pg_get_indexdef(indexrelid) || ' WHERE ' || pg_get_expr(indpred, indrelid)
		FROM pg_index
		WHERE indexrelid = 'idx_webhook_inbox_backlog_snapshot'::regclass`,
	).Scan(&definition); err != nil {
		t.Fatalf("query backlog snapshot index: %v", err)
	}

	for _, fragment := range []string{
		"USING btree (status, created_at) INCLUDE (completed_at, id)",
		"status = ANY",
		"pending",
		"retry",
		"processing",
		"dead",
	} {
		if !strings.Contains(definition, fragment) {
			t.Errorf("index definition = %q, want fragment %q", definition, fragment)
		}
	}
}

func TestRequiredSchemaRejectsWebhookInboxBacklogSnapshotIndexShapeDrift(t *testing.T) {
	tests := []struct {
		name        string
		createIndex string
	}{
		{
			name: "key order",
			createIndex: `CREATE INDEX idx_webhook_inbox_backlog_snapshot
				ON webhook_inbox (created_at, status)
				INCLUDE (completed_at, id)
				WHERE status IN ('pending', 'retry', 'processing', 'dead')`,
		},
		{
			name: "include order",
			createIndex: `CREATE INDEX idx_webhook_inbox_backlog_snapshot
				ON webhook_inbox (status, created_at)
				INCLUDE (id, completed_at)
				WHERE status IN ('pending', 'retry', 'processing', 'dead')`,
		},
		{
			name: "predicate",
			createIndex: `CREATE INDEX idx_webhook_inbox_backlog_snapshot
				ON webhook_inbox (status, created_at)
				INCLUDE (completed_at, id)
				WHERE status IN ('pending', 'retry', 'processing')`,
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			dsn := dbtest.RequireDSN(t)
			db, pool := newTempDBAndPool(t, dsn)

			if err := dbmigrate.Apply(t.Context(), pool); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			if _, err := db.Exec(t.Context(), "DROP INDEX idx_webhook_inbox_backlog_snapshot"); err != nil {
				t.Fatalf("drop backlog snapshot index: %v", err)
			}

			if _, err := db.Exec(t.Context(), test.createIndex); err != nil {
				t.Fatalf("create divergent backlog snapshot index: %v", err)
			}

			err := dbmigrate.VerifyRequiredSchema(t.Context(), pool)
			if err == nil || !strings.Contains(err.Error(), "idx_webhook_inbox_backlog_snapshot") {
				t.Fatalf("VerifyRequiredSchema() error = %v, want backlog snapshot index drift", err)
			}
		})
	}
}
