package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"
	sharedmigrate "github.com/park285/shared-go/v2/pkg/dbmigrate"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

const retiredInboxDropMigration = "0043_drop_retired_webhook_inbox.sql"

// readyRetiredInbox는 구 receipt 보존 기간이 지난 전환 결과를 만든다.
func readyRetiredInbox(t *testing.T) *pgxpool.Pool {
	t.Helper()

	db := setupBeforeInboxCutover(t)

	if _, err := db.Exec(t.Context(), `INSERT INTO public.webhook_inbox
        (id, message_id, ordering_key, payload, status, created_at, completed_at)
        VALUES (51, 'old-success', 'order', '{}', 'succeeded', now()-interval '9 days', now()-interval '8 days'),
               (52, 'old-dead', 'order', '{}', 'dead', now()-interval '9 days', now()-interval '8 days')`); err != nil {
		t.Fatal(err)
	}

	if err := applyInboxCutover(t, db); err != nil {
		t.Fatal(err)
	}

	if _, err := db.Exec(t.Context(), `UPDATE public.schema_migrations
        SET applied_at = now()-interval '8 days' WHERE filename = $1`, inboxCutoverMigration); err != nil {
		t.Fatal(err)
	}

	return db
}

// 구 테이블 제거 뒤에도 새 inbox의 이관 receipt는 유지한다.
func TestRetiredInboxDropRemovesOnlyOldTableAndGuard(t *testing.T) {
	t.Parallel()

	db := readyRetiredInbox(t)

	if err := dbmigrate.Apply(t.Context(), db, sharedmigrate.WithOnly(retiredInboxDropMigration)); err != nil {
		t.Fatal(err)
	}

	var oldTable, guardFunction, dropReceipt bool

	var receipts int

	if err := db.QueryRow(t.Context(), `SELECT to_regclass('public.webhook_inbox') IS NOT NULL,
        to_regprocedure('public.reject_retired_webhook_inbox_write()') IS NOT NULL,
        EXISTS (SELECT 1 FROM public.schema_migrations WHERE filename = $1),
        (SELECT count(*) FROM public.iris_webhook_inbox WHERE id IN (51, 52))`, retiredInboxDropMigration).
		Scan(&oldTable, &guardFunction, &dropReceipt, &receipts); err != nil {
		t.Fatal(err)
	}

	if oldTable || guardFunction || !dropReceipt || receipts != 2 {
		t.Fatalf("old table=%v guard=%v receipt=%v migrated rows=%d, want false false true 2",
			oldTable, guardFunction, dropReceipt, receipts)
	}

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("apply subsequent migrations before current schema validation: %v", err)
	}

	if err := dbmigrate.VerifyRequiredSchema(t.Context(), db); err != nil {
		t.Fatalf("schema after old table drop: %v", err)
	}

	raw, err := migrations.FS.ReadFile(retiredInboxDropMigration)
	if err != nil {
		t.Fatal(err)
	}

	if _, err := db.Exec(t.Context(), string(raw)); err != nil {
		t.Fatalf("repeat migration with receipt: %v", err)
	}
}

// 0041 적용 시각과 구 행 종단 시각은 각각 기존 7일 보존 조건을 만족해야 한다.
func TestRetiredInboxDropRefusesRetentionWindow(t *testing.T) {
	for _, tc := range []struct {
		name  string
		query string
	}{
		{"cutover recent", `UPDATE public.schema_migrations SET applied_at = now() WHERE filename = '0041_irisdurable_inbox.sql'`},
		{"terminal recent", `ALTER TABLE public.webhook_inbox DISABLE TRIGGER webhook_inbox_retired_write_guard;
            UPDATE public.webhook_inbox SET completed_at = now()-interval '6 days' WHERE id = 51;
            ALTER TABLE public.webhook_inbox ENABLE TRIGGER webhook_inbox_retired_write_guard`},
	} {
		t.Run(tc.name, func(t *testing.T) {
			db := readyRetiredInbox(t)

			if _, err := db.Exec(t.Context(), tc.query); err != nil {
				t.Fatal(err)
			}

			if err := dbmigrate.Apply(t.Context(), db, sharedmigrate.WithOnly(retiredInboxDropMigration)); err == nil || !strings.Contains(err.Error(), "7-day receipt retention") {
				t.Fatalf("drop error = %v, want retention refusal", err)
			}

			assertRetiredInboxStillGuarded(t, db)
		})
	}
}

// 옛 상태가 다시 활성화되었으면 삭제 대신 실패한다.
func TestRetiredInboxDropRefusesActiveRow(t *testing.T) {
	t.Parallel()

	db := readyRetiredInbox(t)

	if _, err := db.Exec(t.Context(), `ALTER TABLE public.webhook_inbox DISABLE TRIGGER webhook_inbox_retired_write_guard;
        UPDATE public.webhook_inbox SET status = 'retry', completed_at = NULL WHERE id = 51;
        ALTER TABLE public.webhook_inbox ENABLE TRIGGER webhook_inbox_retired_write_guard`); err != nil {
		t.Fatal(err)
	}

	if err := dbmigrate.Apply(t.Context(), db, sharedmigrate.WithOnly(retiredInboxDropMigration)); err == nil || !strings.Contains(err.Error(), "all rows terminal and scrubbed") {
		t.Fatalf("drop error = %v, want active-row refusal", err)
	}

	assertRetiredInboxStillGuarded(t, db)
}

// 종단 행이라도 본문이 남아 있으면 삭제하지 않는다.
func TestRetiredInboxDropRefusesUnscrubbedPayload(t *testing.T) {
	t.Parallel()

	db := readyRetiredInbox(t)

	if _, err := db.Exec(t.Context(), `ALTER TABLE public.webhook_inbox DISABLE TRIGGER webhook_inbox_retired_write_guard;
        UPDATE public.webhook_inbox SET payload = '{"test":"body"}'::jsonb WHERE id = 51;
        ALTER TABLE public.webhook_inbox ENABLE TRIGGER webhook_inbox_retired_write_guard`); err != nil {
		t.Fatal(err)
	}

	if err := dbmigrate.Apply(t.Context(), db, sharedmigrate.WithOnly(retiredInboxDropMigration)); err == nil || !strings.Contains(err.Error(), "all rows terminal and scrubbed") {
		t.Fatalf("drop error = %v, want unscrubbed-payload refusal", err)
	}

	assertRetiredInboxStillGuarded(t, db)
}

// 외부 DB 객체가 구 테이블에 의존하면 CASCADE 없이 전체 DDL을 되돌린다.
func TestRetiredInboxDropRefusesDependentView(t *testing.T) {
	t.Parallel()

	db := readyRetiredInbox(t)

	if _, err := db.Exec(t.Context(), `CREATE VIEW public.retired_inbox_dependency AS
        SELECT id FROM public.webhook_inbox`); err != nil {
		t.Fatal(err)
	}

	if err := dbmigrate.Apply(t.Context(), db, sharedmigrate.WithOnly(retiredInboxDropMigration)); err == nil || !strings.Contains(err.Error(), "depend on it") {
		t.Fatalf("drop error = %v, want dependency refusal", err)
	}

	assertRetiredInboxStillGuarded(t, db)
}

// 테이블 DROP 뒤 함수 DROP이 실패해도 단일 DO transaction이 테이블과 guard를 복구한다.
func TestRetiredInboxDropRollsBackOnGuardFunctionDependency(t *testing.T) {
	t.Parallel()

	db := readyRetiredInbox(t)

	if _, err := db.Exec(t.Context(), `CREATE TABLE public.retired_guard_dependency (id bigint);
        CREATE TRIGGER retired_guard_dependency BEFORE INSERT ON public.retired_guard_dependency
        FOR EACH STATEMENT EXECUTE FUNCTION public.reject_retired_webhook_inbox_write()`); err != nil {
		t.Fatal(err)
	}

	if err := dbmigrate.Apply(t.Context(), db, sharedmigrate.WithOnly(retiredInboxDropMigration)); err == nil || !strings.Contains(err.Error(), "depend on it") {
		t.Fatalf("drop error = %v, want guard-function dependency refusal", err)
	}

	assertRetiredInboxStillGuarded(t, db)
}

// 구 테이블·guard를 수동 제거했지만 migration receipt가 없으면 드리프트로 거절한다.
func TestRetiredInboxDropRefusesMissingTableWithoutReceipt(t *testing.T) {
	t.Parallel()

	db := readyRetiredInbox(t)

	if _, err := db.Exec(t.Context(), `DROP TABLE public.webhook_inbox;
        DROP FUNCTION public.reject_retired_webhook_inbox_write()`); err != nil {
		t.Fatal(err)
	}

	if err := dbmigrate.Apply(t.Context(), db, sharedmigrate.WithOnly(retiredInboxDropMigration)); err == nil || !strings.Contains(err.Error(), "missing without the 0043 drop receipt") {
		t.Fatalf("drop error = %v, want missing-receipt refusal", err)
	}

	var dropReceipt bool

	if err := db.QueryRow(t.Context(), `SELECT EXISTS (SELECT 1 FROM public.schema_migrations WHERE filename = $1)`, retiredInboxDropMigration).
		Scan(&dropReceipt); err != nil {
		t.Fatal(err)
	}

	if dropReceipt {
		t.Fatal("unreceipted drift was recorded as successful drop")
	}
}

func assertRetiredInboxStillGuarded(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	var oldTable, guardFunction, dropReceipt bool

	if err := db.QueryRow(t.Context(), `SELECT to_regclass('public.webhook_inbox') IS NOT NULL,
        to_regprocedure('public.reject_retired_webhook_inbox_write()') IS NOT NULL,
        EXISTS (SELECT 1 FROM public.schema_migrations WHERE filename = $1)`, retiredInboxDropMigration).
		Scan(&oldTable, &guardFunction, &dropReceipt); err != nil {
		t.Fatal(err)
	}

	if !oldTable || !guardFunction || dropReceipt {
		t.Fatalf("refused drop old table=%v guard=%v receipt=%v, want true true false",
			oldTable, guardFunction, dropReceipt)
	}

	if _, err := db.Exec(t.Context(), `UPDATE public.webhook_inbox SET updated_at = now()`); err == nil || !strings.Contains(err.Error(), "retired") {
		t.Fatalf("old writer not fenced after refused drop: %v", err)
	}
}
