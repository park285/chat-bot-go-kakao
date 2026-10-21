package dbmigrate_test

import (
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

const (
	deadResolutionMigration   = "0038_webhook_inbox_dead_resolution.sql"
	testResolutionOperator    = "kapu"
	testResolutionDisposition = "closed_without_replay"
	testResolutionStatus      = "dead"
)

func TestWebhookInboxDeadResolutionMigrationPreservesRowsAndReapplies(t *testing.T) {
	t.Parallel()

	db := setupBeforeDeadResolutionMigration(t)
	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload, status, attempts, completed_at, last_error)
		VALUES ('migration-dead', 'room', '{}', 'dead', 6, now() - interval '2 days', 'permanent'),
		       ('migration-retry', 'room', '{"synthetic":true}', 'retry', 2, NULL, 'retry')`); err != nil {
		t.Fatal(err)
	}

	var before, after string

	if err := db.QueryRow(t.Context(), `SELECT jsonb_agg(to_jsonb(inbox) ORDER BY id)::text FROM webhook_inbox AS inbox`).Scan(&before); err != nil {
		t.Fatal(err)
	}

	raw, readErr := migrations.FS.ReadFile(deadResolutionMigration)
	if readErr != nil {
		t.Fatal(readErr)
	}

	for range 2 {
		if _, err := db.Exec(t.Context(), string(raw)); err != nil {
			t.Fatalf("apply/reapply resolution migration: %v", err)
		}
	}

	if _, err := db.Exec(t.Context(), readMigrationSQL(t, "0039_question_reply_notice_kind.sql")); err != nil {
		t.Fatalf("apply following notice migration: %v", err)
	}

	if _, err := db.Exec(t.Context(), readMigrationSQL(t, "0040_admin_ai_observations.sql")); err != nil {
		t.Fatalf("apply following analytics migration: %v", err)
	}

	if err := db.QueryRow(t.Context(), `SELECT jsonb_agg(
		to_jsonb(inbox) - ARRAY['resolved_at', 'resolved_by', 'resolution_disposition'] ORDER BY id
	)::text FROM webhook_inbox AS inbox`).Scan(&after); err != nil {
		t.Fatal(err)
	}

	if before != after {
		t.Fatal("migration changed existing inbox data")
	}

	var metadataRows int

	if err := db.QueryRow(t.Context(), `SELECT count(*) FROM webhook_inbox
		WHERE resolved_at IS NOT NULL OR resolved_by IS NOT NULL OR resolution_disposition IS NOT NULL`).Scan(&metadataRows); err != nil {
		t.Fatal(err)
	}

	if metadataRows != 0 {
		t.Fatalf("migration resolved %d existing rows without an operation", metadataRows)
	}

	if err := dbmigrate.VerifyRequiredSchema(t.Context(), db); err == nil {
		t.Fatal("pre-cutover schema unexpectedly satisfies the pgstore runtime")
	}
}

func setupBeforeDeadResolutionMigration(t *testing.T) *pgxpool.Pool {
	t.Helper()

	db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())

	names, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatal(err)
	}

	for _, name := range names {
		if name == deadResolutionMigration {
			break
		}

		raw, readErr := migrations.FS.ReadFile(name)
		if readErr != nil {
			t.Fatal(readErr)
		}

		if _, execErr := db.Exec(t.Context(), string(raw)); execErr != nil {
			t.Fatalf("apply %s: %v", name, execErr)
		}
	}

	return db
}

func TestWebhookInboxDeadResolutionConstraintRejectsPartialMetadata(t *testing.T) {
	db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatal(err)
	}

	for mask := range 8 {
		t.Run(fmt.Sprintf("null-mask-%d", mask), func(t *testing.T) {
			var resolvedAt, operator, disposition any

			if mask&1 != 0 {
				resolvedAt = time.Now()
			}

			if mask&2 != 0 {
				operator = testResolutionOperator
			}

			if mask&4 != 0 {
				disposition = testResolutionDisposition
			}

			err := insertResolutionMetadata(t, db, testResolutionStatus, resolvedAt, operator, disposition)
			assertResolutionConstraintResult(t, err, mask == 0 || mask == 7)
		})
	}

	for _, test := range []struct {
		name, status, operator, disposition string
		valid                               bool
	}{
		{name: testInboxPending, status: testInboxPending, operator: testResolutionOperator, disposition: testResolutionDisposition},
		{name: testInboxProcessing, status: testInboxProcessing, operator: testResolutionOperator, disposition: testResolutionDisposition},
		{name: "retry", status: "retry", operator: testResolutionOperator, disposition: testResolutionDisposition},
		{name: "succeeded", status: "succeeded", operator: testResolutionOperator, disposition: testResolutionDisposition},
		{name: "stale", status: "stale", operator: testResolutionOperator, disposition: testResolutionDisposition},
		{name: "empty operator", status: testResolutionStatus, disposition: testResolutionDisposition},
		{name: "blank operator", status: testResolutionStatus, operator: " \t\n", disposition: testResolutionDisposition},
		{name: "untrimmed operator", status: testResolutionStatus, operator: " kapu ", disposition: testResolutionDisposition},
		{name: "long operator", status: testResolutionStatus, operator: strings.Repeat("k", 129), disposition: testResolutionDisposition},
		{name: "boundary operator", status: testResolutionStatus, operator: strings.Repeat("k", 128), disposition: testResolutionDisposition, valid: true},
		{name: "other disposition", status: testResolutionStatus, operator: testResolutionOperator, disposition: "replayed"},
	} {
		t.Run(test.name, func(t *testing.T) {
			err := insertResolutionMetadata(t, db, test.status, time.Now(), test.operator, test.disposition)
			assertResolutionConstraintResult(t, err, test.valid)
		})
	}
}

func assertResolutionConstraintResult(t *testing.T, err error, valid bool) {
	t.Helper()

	if valid {
		if err != nil {
			t.Fatalf("valid resolution rejected: %v", err)
		}

		return
	}

	pgErr, ok := errors.AsType[*pgconn.PgError](err)
	if !ok || pgErr.Code != "23514" || pgErr.ConstraintName != "chatbot_inbox_resolution_consistent" {
		t.Fatalf("invalid resolution error = %v, want resolution check violation", err)
	}
}

func insertResolutionMetadata(t *testing.T, db *pgxpool.Pool, status string, resolvedAt, operator, disposition any) error {
	t.Helper()

	_, err := db.Exec(t.Context(), `WITH inserted AS (
 INSERT INTO iris_webhook_inbox (scope,message_id,ordering_key,payload,status,terminal_at,terminal_reason,claim_token,lease_until)
 VALUES ('chatbotgo',$1,'room','{}',
 CASE WHEN $2 IN ('pending','retry') THEN 'pending' WHEN $2 = 'processing' THEN 'processing'
 WHEN $2 = 'dead' THEN 'manual_review' ELSE 'completed' END,
 CASE WHEN $2 IN ('succeeded','dead','stale') THEN now() ELSE NULL END,
 CASE WHEN $2 = 'dead' THEN 'fixture failure' ELSE NULL END,
 CASE WHEN $2 = 'processing' THEN 'token' ELSE NULL END,
 CASE WHEN $2 = 'processing' THEN now()+interval '1 minute' ELSE NULL END) RETURNING id
 ) INSERT INTO chatbot_webhook_inbox_metadata (inbox_id,resolved_at,resolved_by,resolution_disposition)
 SELECT id,$3,$4,$5 FROM inserted`, t.Name(), status, resolvedAt, operator, disposition)

	return err
}
