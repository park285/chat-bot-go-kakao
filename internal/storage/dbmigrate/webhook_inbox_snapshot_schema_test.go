package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestWebhookInboxBacklogSnapshotIndexContract(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	var definition string

	if err := db.QueryRowContext(t.Context(), `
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
