package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestWebhookInboxBacklogSnapshotIndexContract(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	var definition string

	if err := db.QueryRow(t.Context(), `
		SELECT pg_get_indexdef(indexrelid) || ' WHERE ' || pg_get_expr(indpred, indrelid)
		FROM pg_index
		WHERE indexrelid = 'idx_chatbot_inbox_backlog'::regclass`,
	).Scan(&definition); err != nil {
		t.Fatalf("query backlog snapshot index: %v", err)
	}

	for _, fragment := range []string{
		"USING btree (scope, status, created_at) INCLUDE (terminal_at, attempts, id)",
		"status = ANY",
		testInboxPending,
		testInboxProcessing,
		"manual_review",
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
			createIndex: `CREATE INDEX idx_chatbot_inbox_backlog
				ON iris_webhook_inbox (scope, created_at, status)
				INCLUDE (terminal_at, attempts, id)
				WHERE status IN ('pending', 'processing', 'manual_review')`,
		},
		{
			name: "include order",
			createIndex: `CREATE INDEX idx_chatbot_inbox_backlog
				ON iris_webhook_inbox (scope, status, created_at)
				INCLUDE (id, terminal_at, attempts)
				WHERE status IN ('pending', 'processing', 'manual_review')`,
		},
		{
			name: "predicate",
			createIndex: `CREATE INDEX idx_chatbot_inbox_backlog
				ON iris_webhook_inbox (scope, status, created_at)
				INCLUDE (terminal_at, attempts, id)
				WHERE status IN ('pending', 'processing')`,
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			dsn := dbtest.RequireDSN(t)
			db, pool := newTempDBAndPool(t, dsn)

			if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			if _, err := db.Exec(t.Context(), "DROP INDEX idx_chatbot_inbox_backlog"); err != nil {
				t.Fatalf("drop backlog snapshot index: %v", err)
			}

			if _, err := db.Exec(t.Context(), test.createIndex); err != nil {
				t.Fatalf("create divergent backlog snapshot index: %v", err)
			}

			err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
			if err == nil || !strings.Contains(err.Error(), "idx_chatbot_inbox_backlog") {
				t.Fatalf("VerifyRequiredSchema() error = %v, want backlog snapshot index drift", err)
			}
		})
	}
}
