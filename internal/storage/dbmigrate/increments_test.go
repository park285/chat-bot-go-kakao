package dbmigrate_test

import (
	"context"
	"fmt"
	"io/fs"
	"strings"
	"sync"
	"testing"
	"testing/fstest"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	"github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

const (
	freshOrigin    = "fresh"
	baselineOrigin = "baseline"
	legacyOrigin   = "legacy"

	firstIncrement  = "0056_preferences_seed.sql"
	secondIncrement = "0057_preferences_change.sql"
	seedIncrement   = `ALTER TABLE user_preferences ADD COLUMN required_delivery_mode text NOT NULL DEFAULT 'thread';
CREATE TABLE incremental_preferences (id int PRIMARY KEY, value text NOT NULL);
INSERT INTO incremental_preferences VALUES (42, '$chatbotgo_step$ and $chatbotgo_sql$');`
	changeIncrement = `UPDATE incremental_preferences SET value = value || '!' WHERE id = 42;`
)

func incrementFiles(t *testing.T, steps ...string) fstest.MapFS {
	t.Helper()

	baseline, err := migrations.FS.ReadFile(migrations.BaselineName)
	if err != nil {
		t.Fatal(err)
	}

	files := fstest.MapFS{migrations.BaselineName: {Data: baseline}}

	var manifest strings.Builder

	fmt.Fprintln(&manifest, "0055", migrations.BaselineName)

	for i, sql := range steps {
		name := []string{firstIncrement, secondIncrement}[i]

		files[name] = &fstest.MapFile{Data: []byte(sql)}
		fmt.Fprintln(&manifest, name[:4], name)
	}

	files["manifest.txt"] = &fstest.MapFile{Data: []byte(manifest.String())}

	return files
}

func incrementRequirements() fstest.MapFS {
	return fstest.MapFS{"queries/after_" + firstIncrement: {Data: []byte(`SELECT 'user_preferences.required_delivery_mode'
		WHERE NOT EXISTS (SELECT FROM pg_attribute WHERE attrelid = 'public.user_preferences'::regclass
		AND attname = 'required_delivery_mode' AND attnotnull AND atttypid = 'text'::regtype AND NOT attisdropped)`)}}
}

func candidate(t *testing.T, steps ...string) (func(context.Context, dbmigrate.DB) error, func(context.Context, dbmigrate.DB) (string, error)) {
	t.Helper()

	requirements := incrementRequirements()

	if len(steps) == 0 {
		requirements = fstest.MapFS{"queries": {Mode: fs.ModeDir}}
	}

	apply, verify, err := dbmigrate.ReleaseForTest(incrementFiles(t, steps...), requirements, "postgres")
	if err != nil {
		t.Fatal(err)
	}

	return apply, verify
}

func originReceipts(t *testing.T, db *pgxpool.Pool) string {
	t.Helper()

	var original string

	if err := db.QueryRow(t.Context(), `SELECT jsonb_agg(to_jsonb(r) ORDER BY filename)::text
		FROM public.schema_migrations r WHERE filename COLLATE "C" < $1`, firstIncrement).Scan(&original); err != nil {
		t.Fatal(err)
	}

	return original
}

type incrementFixture struct {
	db       *pgxpool.Pool
	origin   string
	original string
	apply    func(context.Context, dbmigrate.DB) error
	verify   func(context.Context, dbmigrate.DB) (string, error)
}

func TestOrderedIncrements(t *testing.T) {
	t.Parallel()

	for _, origin := range []string{freshOrigin, baselineOrigin, legacyOrigin} {
		t.Run(origin, func(t *testing.T) {
			t.Parallel()

			fixture := newIncrementFixture(t, origin)
			if origin != freshOrigin {
				fixture.assertNextStepNotStarted(t)
			}

			fixture.assertRollback(t)
			fixture.advance(t)
			fixture.assertStableHead(t)
			fixture.assertCorruptionRejected(t)
		})
	}
}

func newIncrementFixture(t *testing.T, origin string) incrementFixture {
	t.Helper()

	ctx := t.Context()
	db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	baselineOnly, _ := candidate(t)

	var original string

	switch origin {
	case legacyOrigin:
		if err := applyReleased(t, db); err != nil {
			t.Fatal(err)
		}

		original = originReceipts(t, db)
	case baselineOrigin:
		if err := baselineOnly(ctx, db); err != nil {
			t.Fatal(err)
		}

		original = originReceipts(t, db)
	}

	if origin != freshOrigin {
		createRoleShadow(t, db)
	}

	apply, verify := candidate(t, seedIncrement, changeIncrement)
	if _, err := verify(ctx, db); err == nil || (origin != freshOrigin && !strings.Contains(err.Error(), firstIncrement)) {
		t.Fatalf("verify before upgrade = %v", err)
	}

	return incrementFixture{db: db, origin: origin, original: original, apply: apply, verify: verify}
}

func createRoleShadow(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	ctx := t.Context()

	var role string

	if err := db.QueryRow(ctx, "SELECT current_user").Scan(&role); err != nil {
		t.Fatal(err)
	}

	shadow := pgx.Identifier{role}.Sanitize()
	if _, err := db.Exec(ctx, "CREATE SCHEMA "+shadow+"; CREATE TABLE "+shadow+".schema_migrations (filename text); CREATE TABLE "+shadow+".user_preferences (id text)"); err != nil {
		t.Fatal(err)
	}

	var visible string

	if err := db.QueryRow(ctx, "SELECT current_schema()").Scan(&visible); err != nil || visible != role {
		t.Fatalf("shadow is not first on search path: got %q, want %q, %v", visible, role, err)
	}
}

func (f incrementFixture) assertNextStepNotStarted(t *testing.T) {
	t.Helper()

	ctx := t.Context()
	if _, err := f.db.Exec(ctx, `CREATE SEQUENCE public.next_step_probe`); err != nil {
		t.Fatal(err)
	}

	for _, change := range []string{
		`UPDATE public.schema_migrations SET applied_at = applied_at - interval '1 second';`,
		`CREATE TABLE public.step_parent (id int PRIMARY KEY);
CREATE TABLE public.step_child (id int REFERENCES public.step_parent DEFERRABLE INITIALLY DEFERRED);
INSERT INTO public.step_child VALUES (1);`,
	} {
		apply, _ := candidate(t, seedIncrement+change, `SELECT nextval('public.next_step_probe');`)
		if err := apply(ctx, f.db); err == nil || !strings.Contains(err.Error(), firstIncrement) {
			t.Fatalf("invalid intermediate state not rejected at %s: %v", firstIncrement, err)
		}
	}

	var called bool

	if err := f.db.QueryRow(ctx, `SELECT is_called FROM public.next_step_probe`).Scan(&called); err != nil || called {
		t.Fatalf("next increment ran before receipt validation: called=%t err=%v", called, err)
	}

	if installationReceipts(t, f.db) != f.original {
		t.Fatal("rejected increment changed original receipts")
	}
}

func (f incrementFixture) assertRollback(t *testing.T) {
	t.Helper()

	ctx, db := t.Context(), f.db

	for _, sql := range []string{
		`UPDATE incremental_preferences SET value = 'changed'; SELECT 1/0;`,
		`UPDATE incremental_preferences SET value = 'changed'; COMMIT;`,
		`CREATE FUNCTION public.invalid_body() RETURNS int LANGUAGE sql AS 'SELECT absent_column FROM absent_table'`,
		`UPDATE public.schema_migrations SET applied_at = now() - interval '90 days'`,
		`DELETE FROM public.schema_migrations WHERE filename = (SELECT min(filename) FROM public.schema_migrations)`,
		`DROP INDEX public.idx_iris_webhook_inbox_head_by_id;`,
		`ALTER TABLE public.user_preferences DROP COLUMN required_delivery_mode;`,
	} {
		broken, _ := candidate(t, seedIncrement, sql)
		if err := broken(ctx, db); err == nil {
			t.Fatalf("uncommittable suffix accepted: %s", sql)
		}

		var probe, ledger, requiredColumn bool

		if err := db.QueryRow(ctx, `SELECT to_regclass('public.incremental_preferences') IS NOT NULL,
			to_regclass('public.schema_migrations') IS NOT NULL,
			EXISTS (SELECT FROM pg_attribute WHERE attrelid = to_regclass('public.user_preferences')
			AND attname = 'required_delivery_mode' AND NOT attisdropped)`).Scan(&probe, &ledger, &requiredColumn); err != nil || probe || requiredColumn || ledger != (f.origin != freshOrigin) {
			t.Fatalf("partial installation: probe=%t ledger=%t column=%t err=%v", probe, ledger, requiredColumn, err)
		}

		if ledger && installationReceipts(t, db) != f.original {
			t.Fatal("failed suffix changed original receipts")
		}
	}
}

func (f incrementFixture) advance(t *testing.T) {
	t.Helper()

	ctx, db := t.Context(), f.db

	if f.origin != freshOrigin {
		oneStep, _ := candidate(t, seedIncrement)
		if err := oneStep(ctx, db); err != nil {
			t.Fatal(err)
		}

		if _, err := f.verify(ctx, db); err == nil || !strings.Contains(err.Error(), secondIncrement) {
			t.Fatalf("verify partial suffix = %v", err)
		}
	}

	if err := f.apply(ctx, db); err != nil {
		t.Fatal(err)
	}
}

func (f incrementFixture) assertStableHead(t *testing.T) {
	t.Helper()

	ctx, db := t.Context(), f.db

	want := baselineOrigin

	if f.origin == legacyOrigin {
		want = legacyOrigin
	}

	if got, err := f.verify(ctx, db); got != want || err != nil {
		t.Fatalf("head = %q, %v; want %q", got, err, want)
	}

	before := installationReceipts(t, db)
	if err := f.apply(ctx, db); err != nil || installationReceipts(t, db) != before {
		t.Fatalf("reapply changed receipts: %v", err)
	}

	if f.original != "" && originReceipts(t, db) != f.original {
		t.Fatal("upgrade changed original filenames or timestamps")
	}

	var value string

	if err := db.QueryRow(ctx, "SELECT value FROM public.incremental_preferences WHERE id = 42").Scan(&value); err != nil || value != "$chatbotgo_step$ and $chatbotgo_sql$!" {
		t.Fatalf("increment effects = %q, %v", value, err)
	}
}

func (f incrementFixture) assertCorruptionRejected(t *testing.T) {
	t.Helper()

	ctx, db := t.Context(), f.db

	baselineOnly, _ := candidate(t)
	before := installationReceipts(t, db)

	if err := baselineOnly(ctx, db); err == nil || !strings.Contains(err.Error(), "unknown, mixed or gapped") {
		t.Fatalf("pre-increment release accepted newer receipts: %v", err)
	}

	if _, err := db.Exec(ctx, "ALTER TABLE public.user_preferences ALTER COLUMN required_delivery_mode DROP NOT NULL"); err != nil {
		t.Fatal(err)
	}

	if _, err := f.verify(ctx, db); err == nil || !strings.Contains(err.Error(), "user_preferences.required_delivery_mode") {
		t.Fatalf("verify accepted missing required column contract: %v", err)
	}

	if err := f.apply(ctx, db); err == nil || !strings.Contains(err.Error(), "user_preferences.required_delivery_mode") || installationReceipts(t, db) != before {
		t.Fatalf("apply repaired or accepted corrupt head: %v", err)
	}

	if _, err := db.Exec(ctx, "DELETE FROM public.schema_migrations WHERE filename=$1", firstIncrement); err != nil {
		t.Fatal(err)
	}

	gapped := installationReceipts(t, db)
	if err := f.apply(ctx, db); err == nil || !strings.Contains(err.Error(), "gapped") || installationReceipts(t, db) != gapped {
		t.Fatalf("gap accepted or changed: %v", err)
	}
}

func TestIncrementWritersShareAdvisoryLock(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	baselineOnly, _ := candidate(t)

	if err := baselineOnly(ctx, db); err != nil {
		t.Fatal(err)
	}

	apply, verify := candidate(t, seedIncrement, changeIncrement)

	holder, err := db.Acquire(ctx)
	if err != nil {
		t.Fatal(err)
	}
	defer holder.Release()

	if _, err := holder.Exec(ctx, "SELECT pg_advisory_lock($1)", dbmigrate.AdvisoryLockKey); err != nil {
		t.Fatal(err)
	}

	if err := apply(ctx, db); err == nil || !strings.Contains(err.Error(), "advisory lock") {
		t.Fatalf("locked increment: %v", err)
	}

	if _, err := holder.Exec(ctx, "SELECT pg_advisory_unlock($1)", dbmigrate.AdvisoryLockKey); err != nil {
		t.Fatal(err)
	}

	start := make(chan struct{})

	var group sync.WaitGroup

	for range 2 {
		group.Go(func() {
			<-start

			if err := apply(ctx, db); err != nil && !strings.Contains(err.Error(), "advisory lock") {
				t.Errorf("concurrent writer: %v", err)
			}
		})
	}

	close(start)
	group.Wait()

	if got, err := verify(ctx, db); err != nil || got != baselineOrigin {
		t.Fatalf("concurrent writers left head %q: %v", got, err)
	}
}

func TestIncrementInputRejectsMissingGappedAndUnsafeFiles(t *testing.T) {
	for _, change := range []func(fstest.MapFS){
		func(f fstest.MapFS) { delete(f, firstIncrement) },
		func(f fstest.MapFS) { f["manifest.txt"].Mode = fs.ModeSymlink },
		func(f fstest.MapFS) { f[firstIncrement].Mode = fs.ModeSymlink },
		func(f fstest.MapFS) { f["0058_not_listed.sql"] = &fstest.MapFile{} },
		func(f fstest.MapFS) {
			f["manifest.txt"].Data = []byte("0055 " + migrations.BaselineName + "\n0056 ../outside.sql\n")
		},
		func(f fstest.MapFS) {
			delete(f, firstIncrement)

			f["manifest.txt"].Data = []byte("0055 " + migrations.BaselineName + "\n0057 " + secondIncrement + "\n")
		},
	} {
		files := incrementFiles(t, seedIncrement, changeIncrement)
		change(files)

		if _, _, err := dbmigrate.ReleaseForTest(files, incrementRequirements(), "postgres"); err == nil {
			t.Fatal("invalid migration input accepted")
		}
	}
}

func TestBillingContractsOnBothLineages(t *testing.T) {
	t.Parallel()

	for _, origin := range []string{baselineOrigin, legacyOrigin} {
		t.Run(origin, func(t *testing.T) {
			t.Parallel()

			fixture := newIncrementFixture(t, origin)

			for _, change := range []string{
				"DROP COLUMN billing",
				"ALTER COLUMN billing DROP DEFAULT",
				"ALTER COLUMN billing DROP NOT NULL",
				"DROP CONSTRAINT admin_ai_observations_billing_check",
				"ALTER COLUMN billing TYPE json USING billing::json",
			} {
				t.Run(change, func(t *testing.T) {
					assertBillingDrift(t, fixture.db, change)
				})
			}
		})
	}
}

func assertBillingDrift(t *testing.T, db *pgxpool.Pool, change string) {
	t.Helper()

	ctx := t.Context()

	tx, err := db.Begin(ctx)
	if err != nil {
		t.Fatal(err)
	}

	defer func() {
		if rollbackErr := tx.Rollback(ctx); rollbackErr != nil {
			t.Error(rollbackErr)
		}
	}()

	if strings.Contains(change, "TYPE json") {
		if _, err = tx.Exec(ctx, "ALTER TABLE public.admin_ai_observations DROP CONSTRAINT admin_ai_observations_billing_check"); err != nil {
			t.Fatal(err)
		}
	}

	if _, err = tx.Exec(ctx, "ALTER TABLE public.admin_ai_observations "+change); err != nil {
		t.Fatal(err)
	}

	if err = dbmigrate.VerifyBaselineSchemaForTest(ctx, tx); err == nil || !strings.Contains(err.Error(), "admin_ai_observations.billing") {
		t.Fatalf("billing drift undetected: %v", err)
	}
}
