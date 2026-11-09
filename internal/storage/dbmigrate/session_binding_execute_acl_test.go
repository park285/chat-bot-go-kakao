package dbmigrate_test

import (
	"context"
	"errors"
	"slices"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const sessionBindingExecuteMigration = "0042_revoke_public_session_binding_execute.sql"

const insufficientPrivilegeSQLState = "42501"

// publicGrantee는 aclexplode가 PUBLIC 항목의 grantee로 돌려주는 OID 0을 읽기 쉬운 이름으로 표시한다.
const publicGrantee = "PUBLIC"

var sessionBindingFunctions = []struct {
	name      string
	signature string
	call      string
}{
	{
		name:      "bind_explicit_session_thread",
		signature: "public.bind_explicit_session_thread(text,text,text,text)",
		call:      "SELECT public.bind_explicit_session_thread($1, $2, $3, $4)",
	},
	{
		name:      "bind_session_thread",
		signature: "public.bind_session_thread(text,text,text,text)",
		call:      "SELECT public.bind_session_thread($1, $2, $3, $4)",
	},
	{
		name:      "bind_session_thread_internal",
		signature: "public.bind_session_thread_internal(text,text,text,text,boolean,timestamptz)",
		call:      "SELECT public.bind_session_thread_internal($1, $2, $3, $4, true, now())",
	},
}

type sessionBindingACLRoles struct {
	migrator string
	runtime  string
	monitor  string
}

// TestSessionBindingExecuteMigrationRevokesOnlyPublic는 0042가 운영 catalog와 같은 소유·grant 상태에서
// PUBLIC EXECUTE만 회수해 비앱 role 호출을 막고, 소유자와 runtime의 명시 EXECUTE로 앱 쓰기 경로를 유지하는지 고정한다.
func TestSessionBindingExecuteMigrationRevokesOnlyPublic(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)
	ctx := t.Context()

	before, after := splitManifestAt(t, sessionBindingExecuteMigration)

	if err := dbmigrate.Apply(ctx, pool, before...); err != nil {
		t.Fatalf("Apply() before %s error = %v", sessionBindingExecuteMigration, err)
	}

	roles := createSessionBindingACLRoles(t, db)
	grantLiveSessionBindingACL(t, db, roles)

	// 회수 전 ACL이 운영 관측값(PUBLIC·소유자·runtime)과 같아야 아래 거부 검증이 의미를 가진다.
	for _, fn := range sessionBindingFunctions {
		assertExecuteGrantees(t, db, fn.signature, publicGrantee, roles.migrator, roles.runtime)
	}

	// 운영처럼 superuser가 아닌 함수 소유 migrator가 정상 ledger 경로로 0042를 적용한다.
	if err := runAsRole(t, pool, roles.migrator, func(tx pgx.Tx) error {
		return dbmigrate.Apply(ctx, tx, sessionBindingExecuteMigration)
	}); err != nil {
		t.Fatalf("Apply() %s as migrator error = %v", sessionBindingExecuteMigration, err)
	}

	// ledger 기록과 무관하게 원문을 다시 실행해도 같은 ACL로 수렴해야 한다.
	if err := runAsRole(t, pool, roles.migrator, func(tx pgx.Tx) error {
		_, err := tx.Exec(ctx, readMigrationSQL(t, sessionBindingExecuteMigration))
		return err
	}); err != nil {
		t.Fatalf("reapply %s as migrator error = %v", sessionBindingExecuteMigration, err)
	}

	for _, fn := range sessionBindingFunctions {
		assertExecuteGrantees(t, db, fn.signature, roles.migrator, roles.runtime)

		err := runAsRole(t, pool, roles.monitor, func(tx pgx.Tx) error {
			_, execErr := tx.Exec(ctx, fn.call, "room-acl", "user-acl", "thread-monitor", "session-acl")
			return execErr
		})

		pgErr, ok := errors.AsType[*pgconn.PgError](err)
		if !ok || pgErr.Code != insufficientPrivilegeSQLState {
			t.Fatalf("%s as monitor error = %v, want SQLSTATE %s permission denied for function %s",
				fn.name, err, insufficientPrivilegeSQLState, fn.name)
		}
	}

	assertRuntimeSessionBinding(t, db, pool, roles)

	// 후속 migration이 bind_session_thread_internal을 다시 만들어도(0051) PUBLIC EXECUTE를 되살리지 않아야 한다.
	if err := dbmigrate.Apply(ctx, pool, after...); err != nil {
		t.Fatalf("Apply() after %s error = %v", sessionBindingExecuteMigration, err)
	}

	err := runAsRole(t, pool, roles.monitor, func(tx pgx.Tx) error {
		_, execErr := tx.Exec(ctx, "SELECT public.bind_session_thread_internal($1, $2, $3, $4, now())",
			"room-acl", "user-acl", "thread-monitor", "session-acl")

		return execErr
	})

	pgErr, ok := errors.AsType[*pgconn.PgError](err)
	if !ok || pgErr.Code != insufficientPrivilegeSQLState {
		t.Fatalf("recreated bind_session_thread_internal as monitor error = %v, want SQLSTATE %s", err, insufficientPrivilegeSQLState)
	}
}

func assertRuntimeSessionBinding(t *testing.T, db, pool *pgxpool.Pool, roles sessionBindingACLRoles) {
	t.Helper()

	ctx := t.Context()
	if _, err := db.Exec(ctx, `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ('session-acl', 'room-acl', 'user-acl', 1)
	`); err != nil {
		t.Fatalf("seed runtime session: %v", err)
	}

	// 앱 쿼리(bind_thread.sql)와 같은 진입점이 SECURITY INVOKER로 나머지 두 함수를 runtime 권한으로 호출한다.
	var created bool

	if err := runAsRole(t, pool, roles.runtime, func(tx pgx.Tx) error {
		return tx.QueryRow(ctx, sessionBindingFunctions[0].call,
			"room-acl", "user-acl", "thread-runtime", "session-acl",
		).Scan(&created)
	}); err != nil {
		t.Fatalf("bind_explicit_session_thread as runtime error = %v", err)
	}

	if !created {
		t.Fatal("bind_explicit_session_thread() as runtime = false, want true for a new binding")
	}

	var sessionID, bindingKind string

	if err := db.QueryRow(ctx, `
		SELECT session_id, binding_kind
		FROM session_thread_bindings
		WHERE room_id = 'room-acl'
		  AND user_id = 'user-acl'
		  AND thread_id = 'thread-runtime'
	`).Scan(&sessionID, &bindingKind); err != nil {
		t.Fatalf("read runtime binding: %v", err)
	}

	if sessionID != "session-acl" || bindingKind != "explicit_load" {
		t.Fatalf("runtime binding = session:%q kind:%q, want session-acl/explicit_load", sessionID, bindingKind)
	}
}

func splitManifestAt(t *testing.T, name string) (before, after []string) {
	t.Helper()

	names, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatalf("Manifest() error = %v", err)
	}

	index := slices.Index(names, name)
	if index < 0 {
		t.Fatalf("%s missing from manifest", name)
	}

	return names[:index], names[index+1:]
}

// createSessionBindingACLRoles는 ephemeral 서버에만 실행별 NOLOGIN role을 만들고 테스트 종료 시 제거한다.
// Role은 cluster 전역이므로 임시 DB를 지우기 전에 소유 객체와 권한을 먼저 정리한다.
func createSessionBindingACLRoles(t *testing.T, db *pgxpool.Pool) sessionBindingACLRoles {
	t.Helper()

	roles := sessionBindingACLRoles{
		migrator: dbtest.UniqueDatabaseName(t, "acl_migrator"),
		runtime:  dbtest.UniqueDatabaseName(t, "acl_runtime"),
		monitor:  dbtest.UniqueDatabaseName(t, "acl_monitor"),
	}

	roleNames := [...]string{roles.migrator, roles.runtime, roles.monitor}
	created := make([]string, 0, len(roleNames))

	t.Cleanup(func() {
		if len(created) == 0 {
			return
		}

		ctx := context.WithoutCancel(t.Context())
		quoted := quoteRoleList(created)

		for _, statement := range []string{
			"REASSIGN OWNED BY " + quoted + " TO CURRENT_USER",
			"DROP OWNED BY " + quoted,
			"DROP ROLE " + quoted,
		} {
			if _, err := db.Exec(ctx, statement); err != nil {
				t.Errorf("cleanup session binding ACL roles with %q: %v", statement, err)

				return
			}
		}
	})

	for _, role := range roleNames {
		if _, err := db.Exec(t.Context(),
			"CREATE ROLE "+pgx.Identifier{role}.Sanitize()+" NOLOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOBYPASSRLS",
		); err != nil {
			t.Fatalf("create isolated role %s: %v", role, err)
		}

		created = append(created, role)
	}

	return roles
}

// grantLiveSessionBindingACL은 운영에서 관측한 소유·권한 형태를 재현한다. 함수는 migrator가 소유하고
// runtime은 명시 EXECUTE와 앱 테이블 DML을, 모니터형 role은 schema USAGE와 pg_monitor만 가진다.
func grantLiveSessionBindingACL(t *testing.T, db *pgxpool.Pool, roles sessionBindingACLRoles) {
	t.Helper()

	migrator := pgx.Identifier{roles.migrator}.Sanitize()
	runtime := pgx.Identifier{roles.runtime}.Sanitize()
	monitor := pgx.Identifier{roles.monitor}.Sanitize()

	statements := make([]string, 0, 7+2*len(sessionBindingFunctions))

	statements = append(statements,
		"GRANT USAGE, CREATE ON SCHEMA public TO "+migrator,
		"GRANT SELECT, INSERT ON TABLE public.schema_migrations TO "+migrator,
		"GRANT USAGE ON SCHEMA public TO "+runtime,
		"GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA public TO "+runtime,
		"GRANT USAGE, SELECT, UPDATE ON ALL SEQUENCES IN SCHEMA public TO "+runtime,
		"GRANT USAGE ON SCHEMA public TO "+monitor,
		"GRANT pg_monitor TO "+monitor,
	)

	for _, fn := range sessionBindingFunctions {
		statements = append(statements,
			"ALTER FUNCTION "+fn.signature+" OWNER TO "+migrator,
			"GRANT EXECUTE ON FUNCTION "+fn.signature+" TO "+runtime,
		)
	}

	for _, statement := range statements {
		if _, err := db.Exec(t.Context(), statement); err != nil {
			t.Fatalf("seed live session binding ACL with %q: %v", statement, err)
		}
	}
}

// runAsRole은 transaction 범위 SET LOCAL ROLE로 fn을 실행해 pool 연결에 role이 남지 않게 한다.
func runAsRole(t *testing.T, pool *pgxpool.Pool, role string, fn func(pgx.Tx) error) error {
	t.Helper()

	ctx := t.Context()

	tx, err := pool.Begin(ctx)
	if err != nil {
		t.Fatalf("begin transaction as %s: %v", role, err)
	}

	defer func() {
		if rollbackErr := pgxdb.Rollback(ctx, tx); rollbackErr != nil {
			t.Errorf("rollback transaction as %s: %v", role, rollbackErr)
		}
	}()

	if _, err := tx.Exec(ctx, "SET LOCAL ROLE "+pgx.Identifier{role}.Sanitize()); err != nil {
		t.Fatalf("set local role %s: %v", role, err)
	}

	if err := fn(tx); err != nil {
		return err
	}

	return tx.Commit(ctx)
}

func assertExecuteGrantees(t *testing.T, db *pgxpool.Pool, signature string, want ...string) {
	t.Helper()

	var got []string

	if err := db.QueryRow(t.Context(), `
		SELECT coalesce(array_agg(grantee), '{}')
		FROM (
			SELECT CASE WHEN acl.grantee = 0::oid THEN $2::text ELSE acl.grantee::regrole::text END AS grantee
			FROM pg_proc AS proc
			CROSS JOIN LATERAL aclexplode(coalesce(proc.proacl, acldefault('f', proc.proowner))) AS acl
			WHERE proc.oid = $1::regprocedure
			  AND acl.privilege_type = 'EXECUTE'
		) AS grants
	`, signature, publicGrantee).Scan(&got); err != nil {
		t.Fatalf("read EXECUTE grantees for %s: %v", signature, err)
	}

	want = slices.Sorted(slices.Values(want))
	got = slices.Sorted(slices.Values(got))

	if !slices.Equal(got, want) {
		t.Fatalf("EXECUTE grantees for %s = %v, want %v", signature, got, want)
	}
}

func quoteRoleList(roles []string) string {
	quoted := make([]string, 0, len(roles))
	for _, role := range roles {
		quoted = append(quoted, pgx.Identifier{role}.Sanitize())
	}

	return strings.Join(quoted, ", ")
}
