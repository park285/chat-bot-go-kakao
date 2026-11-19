package dbmigrate_test

import (
	"fmt"
	"slices"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgstore"
	"github.com/park285/shared-go/v2/pkg/irisdurable"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const (
	testInboxPending    = "pending"
	testInboxProcessing = "processing"
)

const inboxCutoverMigration = "0041_irisdurable_inbox.sql"

func applyInboxCutover(t *testing.T, db *pgxpool.Pool) error {
	t.Helper()

	if err := applyReleased(t, db, inboxCutoverMigration); err != nil {
		return fmt.Errorf("apply %s: %w", inboxCutoverMigration, err)
	}

	return nil
}

func setupBeforeInboxCutover(t *testing.T) *pgxpool.Pool {
	t.Helper()

	db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())

	names, err := releasedManifest(t)
	if err != nil {
		t.Fatal(err)
	}

	cutover := slices.Index(names, inboxCutoverMigration)
	if cutover < 1 {
		t.Fatal("released manifest lacks cutover")
	}

	if err := applyReleased(t, db, names[:cutover]...); err != nil {
		t.Fatal(err)
	}

	return db
}

func TestInboxCutoverRetainsTerminalReceiptsAndIsAtomicWithLedger(t *testing.T) {
	t.Parallel()

	db := setupBeforeInboxCutover(t)

	_, err := db.Exec(t.Context(), `INSERT INTO webhook_inbox
        (id, message_id, ordering_key, payload, status, created_at, completed_at, last_error, resolved_at, resolved_by, resolution_disposition)
        VALUES
        (41, 'success', 'order', '{}', 'succeeded', now()-interval '4 days', now()-interval '3 days', '', NULL, NULL, NULL),
        (42, 'dead', 'order', '{}', 'dead', now()-interval '3 days', now()-interval '2 days', 'permanent_failure', now()-interval '1 day', 'operator', 'closed_without_replay'),
        (43, 'stale', 'order', '{}', 'stale', now()-interval '2 days', now()-interval '1 day', 'inbox age exceeded', NULL, NULL, NULL)`)
	if err != nil {
		t.Fatal(err)
	}

	if err = applyInboxCutover(t, db); err != nil {
		t.Fatal(err)
	}

	var mismatches int

	err = db.QueryRow(t.Context(), `SELECT count(*) FROM webhook_inbox old
        FULL JOIN iris_webhook_inbox inbox ON inbox.id = old.id
        LEFT JOIN chatbot_webhook_inbox_metadata metadata ON metadata.inbox_id = inbox.id
        WHERE old.id IS NULL OR inbox.id IS NULL OR metadata.inbox_id IS NULL
           OR inbox.message_id IS DISTINCT FROM old.message_id
           OR inbox.created_at IS DISTINCT FROM old.created_at OR inbox.terminal_at IS DISTINCT FROM old.completed_at
           OR inbox.status IS DISTINCT FROM CASE WHEN old.status = 'dead' THEN 'manual_review' ELSE 'completed' END
           OR metadata.last_error IS DISTINCT FROM old.last_error
           OR metadata.resolved_at IS DISTINCT FROM old.resolved_at
           OR metadata.resolved_by IS DISTINCT FROM old.resolved_by
           OR metadata.resolution_disposition IS DISTINCT FROM old.resolution_disposition`).Scan(&mismatches)

	if err != nil || mismatches != 0 {
		t.Fatalf("receipt mismatches=%d err=%v", mismatches, err)
	}

	raw, err := readReleasedMigration(t, inboxCutoverMigration)
	if err != nil {
		t.Fatal(err)
	}

	if _, err = db.Exec(t.Context(), string(raw)); err != nil {
		t.Fatalf("repeat cutover SQL: %v", err)
	}

	var nextID int64

	err = db.QueryRow(t.Context(), `INSERT INTO iris_webhook_inbox (scope,message_id,ordering_key,payload)
        VALUES ('chatbotgo','next','order','{}') RETURNING id`).Scan(&nextID)

	if err != nil || nextID <= 43 {
		t.Fatalf("sequence next=%d err=%v", nextID, err)
	}

	if _, err := db.Exec(t.Context(), `UPDATE webhook_inbox SET updated_at = now()`); err == nil || !strings.Contains(err.Error(), "retired") {
		t.Fatalf("old writer not fenced: %v", err)
	}
}

func TestInboxCutoverRejectsActiveAndMalformedTerminal(t *testing.T) {
	for _, fixture := range []struct{ name, state, payload, completion string }{
		{testInboxPending, testInboxPending, "{}", "NULL"},
		{testInboxProcessing, testInboxProcessing, "{}", "NULL"},
		{"retry", "retry", "{}", "NULL"},
		{"retained-body", "dead", `{"private":"body"}`, "now()"},
		{"missing-terminal-time", "succeeded", "{}", "NULL"},
	} {
		t.Run(fixture.name, func(t *testing.T) {
			db := setupBeforeInboxCutover(t)

			_, err := db.Exec(t.Context(), `INSERT INTO webhook_inbox (message_id,ordering_key,payload,status,completed_at)
                VALUES ('one','one',$1::jsonb,$2,`+fixture.completion+`)`, fixture.payload, fixture.state)
			if err != nil {
				t.Fatal(err)
			}

			if err = applyInboxCutover(t, db); err == nil {
				t.Fatal("invalid cutover succeeded")
			}

			var destination, receipt bool

			err = db.QueryRow(t.Context(), `SELECT to_regclass('public.iris_webhook_inbox') IS NOT NULL,
                EXISTS (SELECT 1 FROM schema_migrations WHERE filename = $1)`, inboxCutoverMigration).Scan(&destination, &receipt)

			if err != nil || destination || receipt {
				t.Fatalf("partial cutover destination=%v receipt=%v err=%v", destination, receipt, err)
			}
		})
	}
}

func TestInboxCutoverPreservesDuplicateAdmission(t *testing.T) {
	t.Parallel()

	db := setupBeforeInboxCutover(t)

	_, err := db.Exec(t.Context(), `INSERT INTO webhook_inbox
        (message_id,ordering_key,payload,status,completed_at)
        VALUES ('message:old','room','{}','succeeded',now()-interval '1 day')`)
	if err != nil {
		t.Fatal(err)
	}

	if err = applyInboxCutover(t, db); err != nil {
		t.Fatal(err)
	}

	store, err := pgstore.New(db, pgstore.Options{Scope: "chatbotgo"})
	if err != nil {
		t.Fatal(err)
	}

	result, err := store.Admit(t.Context(), irisdurable.AdmissionInput{
		MessageID: "message:old", OrderingKey: "room:partition", Payload: []byte(`{"msg":"redelivery"}`),
	})
	if err != nil || result != workercontract.AdmissionDuplicate {
		t.Fatalf("old receipt admission = %s, %v", result, err)
	}
}

func TestInboxCutoverRollsBackDestinationAfterMetadataFailure(t *testing.T) {
	t.Parallel()

	db := setupBeforeInboxCutover(t)

	_, err := db.Exec(t.Context(), `ALTER TABLE webhook_inbox DROP CONSTRAINT webhook_inbox_resolution_consistent;
        INSERT INTO webhook_inbox (message_id,ordering_key,payload,status,completed_at,resolved_at)
        VALUES ('bad-resolution','room','{}','dead',now(),now())`)
	if err != nil {
		t.Fatal(err)
	}

	if err = applyInboxCutover(t, db); err == nil {
		t.Fatal("malformed metadata copied")
	}

	var destination, receipt bool

	err = db.QueryRow(t.Context(), `SELECT to_regclass('public.iris_webhook_inbox') IS NOT NULL,
        EXISTS (SELECT 1 FROM schema_migrations WHERE filename = $1)`, inboxCutoverMigration).Scan(&destination, &receipt)

	if err != nil || destination || receipt {
		t.Fatalf("late failure left destination=%v receipt=%v err=%v", destination, receipt, err)
	}

	if _, err = db.Exec(t.Context(), `UPDATE webhook_inbox SET resolved_at = NULL WHERE message_id = 'bad-resolution'`); err != nil {
		t.Fatal(err)
	}

	if err = applyInboxCutover(t, db); err != nil {
		t.Fatalf("corrected metadata could not cut over: %v", err)
	}
}
