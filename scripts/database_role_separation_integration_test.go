package scripts

import (
	"context"
	"errors"
	"fmt"
	"net/url"
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestDatabaseRolesSeparateMigrationDDLFromRuntimeDML(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	migratorRole := dbtest.UniqueDatabaseName(t, "chatbot_migrator_test")
	runtimeRole := dbtest.UniqueDatabaseName(t, "chatbot_runtime_test")
	exporterRole := dbtest.UniqueDatabaseName(t, "chatbot_exporter_test")
	credential := dbtest.UniqueDatabaseName(t, "chatbot_role_credential")

	t.Cleanup(func() {
		cleanupDatabaseRoles(t, dsn, []string{runtimeRole, migratorRole, exporterRole})
	})

	admin, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())
	ctx := t.Context()

	if output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential); err != nil {
		t.Fatalf("apply database role init script: %v\n%s", err, output)
	}

	migratorPool := openRolePool(t, tempDSN, migratorRole, credential)
	if err := dbmigrate.Apply(ctx, migratorPool, runtimeRole); err != nil {
		t.Fatalf("bootstrap as database owner: %v", err)
	}

	legacyTable := pgx.Identifier{"public", "legacy_runtime_owned"}.Sanitize()
	if _, err := admin.Exec(ctx, "CREATE TABLE "+legacyTable+" (id bigint PRIMARY KEY)"); err != nil {
		t.Fatalf("create legacy table: %v", err)
	}

	if _, err := admin.Exec(ctx, "ALTER TABLE "+legacyTable+" OWNER TO "+pgx.Identifier{runtimeRole}.Sanitize()); err != nil {
		t.Fatalf("assign legacy runtime owner: %v", err)
	}

	if _, err := admin.Exec(ctx, "GRANT CREATE ON SCHEMA public TO "+pgx.Identifier{runtimeRole}.Sanitize()); err != nil {
		t.Fatalf("grant legacy runtime schema creation: %v", err)
	}

	if _, err := admin.Exec(ctx, "GRANT CREATE ON DATABASE "+pgx.Identifier{admin.Config().ConnConfig.Database}.Sanitize()+" TO "+pgx.Identifier{runtimeRole}.Sanitize()); err != nil {
		t.Fatalf("grant legacy runtime database creation: %v", err)
	}

	if output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential); err != nil {
		t.Fatalf("reapply database role init script: %v\n%s", err, output)
	}

	assertDatabaseRoleOwnership(t, admin, migratorRole)
	assertDatabaseRolePermissions(t, tempDSN, runtimeRole, migratorRole, credential)
}

func TestDatabaseRoleInitRejectsInheritedDDLAuthority(t *testing.T) {
	for name, inherit := range map[string]bool{"inherited": true, "set_only": false} {
		t.Run(name, func(t *testing.T) {
			dsn := dbtest.RequireDSN(t)
			migratorRole := dbtest.UniqueDatabaseName(t, "chatbot_migrator_test")
			runtimeRole := dbtest.UniqueDatabaseName(t, "chatbot_runtime_test")
			exporterRole := dbtest.UniqueDatabaseName(t, "chatbot_exporter_test")
			credential := dbtest.UniqueDatabaseName(t, "chatbot_role_credential")

			t.Cleanup(func() {
				cleanupDatabaseRoles(t, dsn, []string{runtimeRole, migratorRole, exporterRole})
			})

			admin, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())
			if output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential); err != nil {
				t.Fatalf("apply database role init script: %v\n%s", err, output)
			}

			grant := fmt.Sprintf("GRANT %s TO %s WITH INHERIT %t, SET TRUE", pgx.Identifier{migratorRole}.Sanitize(), pgx.Identifier{runtimeRole}.Sanitize(), inherit)
			if _, err := admin.Exec(t.Context(), grant); err != nil {
				t.Fatalf("grant migrator authority: %v", err)
			}

			output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential)
			exitError, ok := errors.AsType[*exec.ExitError](err)

			if !ok || exitError.ExitCode() != 3 {
				t.Fatalf("migrator authority init = %v\n%s, want rejected DDL authority", err, output)
			}

			var membership, setRole, databaseCreate, schemaCreate bool

			if err := admin.QueryRow(t.Context(), `SELECT
				pg_has_role($1, $2, 'MEMBER'), pg_has_role($1, $2, 'SET'),
				has_database_privilege($1, current_database(), 'CREATE'),
				has_schema_privilege($1, 'public', 'CREATE')`, runtimeRole, migratorRole).Scan(&membership, &setRole, &databaseCreate, &schemaCreate); err != nil {
				t.Fatalf("query retained role membership: %v", err)
			}

			if !membership || !setRole || databaseCreate != inherit || schemaCreate != inherit {
				t.Fatalf("retained membership=%t SET=%t database CREATE=%t schema CREATE=%t, want membership/SET preserved and CREATE=%t", membership, setRole, databaseCreate, schemaCreate, inherit)
			}
		})
	}
}

func TestDatabaseRoleInitClearsRuntimeBypassRLS(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	migratorRole := dbtest.UniqueDatabaseName(t, "chatbot_migrator_test")
	runtimeRole := dbtest.UniqueDatabaseName(t, "chatbot_runtime_test")
	exporterRole := dbtest.UniqueDatabaseName(t, "chatbot_exporter_test")
	credential := dbtest.UniqueDatabaseName(t, "chatbot_role_credential")

	t.Cleanup(func() {
		cleanupDatabaseRoles(t, dsn, []string{runtimeRole, migratorRole, exporterRole})
	})

	admin, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())
	if output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential); err != nil {
		t.Fatalf("apply database role init script: %v\n%s", err, output)
	}

	if _, err := admin.Exec(t.Context(), "ALTER ROLE "+pgx.Identifier{runtimeRole}.Sanitize()+" BYPASSRLS"); err != nil {
		t.Fatalf("grant legacy runtime BYPASSRLS: %v", err)
	}

	if output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential); err != nil {
		t.Fatalf("reapply database role init script: %v\n%s", err, output)
	}

	var bypassRLS bool

	if err := admin.QueryRow(t.Context(), "SELECT rolbypassrls FROM pg_roles WHERE rolname = $1", runtimeRole).Scan(&bypassRLS); err != nil {
		t.Fatalf("query runtime BYPASSRLS: %v", err)
	}

	if bypassRLS {
		t.Fatal("runtime role kept BYPASSRLS after role init")
	}
}

func TestDatabaseRoleInitRejectsRuntimeMembership(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	migratorRole := dbtest.UniqueDatabaseName(t, "chatbot_migrator_test")
	runtimeRole := dbtest.UniqueDatabaseName(t, "chatbot_runtime_test")
	exporterRole := dbtest.UniqueDatabaseName(t, "chatbot_exporter_test")
	credential := dbtest.UniqueDatabaseName(t, "chatbot_role_credential")

	t.Cleanup(func() {
		cleanupDatabaseRoles(t, dsn, []string{runtimeRole, migratorRole, exporterRole})
	})

	admin, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())
	if output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential); err != nil {
		t.Fatalf("apply database role init script: %v\n%s", err, output)
	}

	if !runtimeRoleCanLogin(t, admin, runtimeRole) {
		t.Fatal("accepted role init left the runtime role without LOGIN")
	}

	if _, err := admin.Exec(t.Context(), "GRANT pg_monitor TO "+pgx.Identifier{runtimeRole}.Sanitize()+" WITH INHERIT FALSE, SET FALSE"); err != nil {
		t.Fatalf("grant runtime membership: %v", err)
	}

	output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential)
	exitError, ok := errors.AsType[*exec.ExitError](err)

	if !ok || exitError.ExitCode() != 3 {
		t.Fatalf("runtime membership init = %v\n%s, want rejected membership", err, output)
	}

	var member bool

	if err := admin.QueryRow(t.Context(), "SELECT pg_has_role($1, 'pg_monitor', 'MEMBER')", runtimeRole).Scan(&member); err != nil {
		t.Fatalf("query retained runtime membership: %v", err)
	}

	if !member {
		t.Fatal("role init removed the runtime membership instead of rejecting it")
	}

	if runtimeRoleCanLogin(t, admin, runtimeRole) {
		t.Fatal("rejected role init left the runtime role able to log in")
	}
}

func runtimeRoleCanLogin(t *testing.T, admin *pgxpool.Pool, role string) bool {
	t.Helper()

	var canLogin bool

	if err := admin.QueryRow(t.Context(), "SELECT rolcanlogin FROM pg_roles WHERE rolname = $1", role).Scan(&canLogin); err != nil {
		t.Fatalf("query runtime LOGIN attribute: %v", err)
	}

	return canLogin
}

func TestDatabaseRoleCleanupHandlesPartialSetup(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	createdRole := dbtest.UniqueDatabaseName(t, "chatbot_partial_role")
	missingRole := dbtest.UniqueDatabaseName(t, "chatbot_missing_role")
	roles := []string{missingRole, createdRole}

	t.Cleanup(func() { cleanupDatabaseRoles(t, dsn, roles) })

	admin, err := pgx.Connect(t.Context(), dsn)
	if err != nil {
		t.Fatalf("connect for partial role setup: %v", err)
	}

	t.Cleanup(func() {
		ctx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), 10*time.Second)
		defer cancel()

		if err := admin.Close(ctx); err != nil {
			t.Errorf("close partial setup connection: %v", err)
		}
	})

	if _, err := admin.Exec(t.Context(), "CREATE ROLE "+pgx.Identifier{createdRole}.Sanitize()); err != nil {
		t.Fatalf("create partial fixture role: %v", err)
	}

	cleanupDatabaseRoles(t, dsn, roles)

	var remaining int

	if err := admin.QueryRow(t.Context(), "SELECT count(*) FROM pg_roles WHERE rolname = ANY($1)", roles).Scan(&remaining); err != nil {
		t.Fatalf("inspect partial fixture cleanup: %v", err)
	}

	if remaining != 0 {
		t.Fatalf("partial setup cleanup left %d roles", remaining)
	}
}

func cleanupDatabaseRoles(t *testing.T, dsn string, roles []string) {
	t.Helper()

	cleanupCtx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), 10*time.Second)
	defer cancel()

	cleanup, err := pgx.Connect(cleanupCtx, dsn)
	if err != nil {
		t.Logf("open role cleanup connection: %v", err)

		return
	}

	for _, role := range roles {
		var exists bool

		if err := cleanup.QueryRow(cleanupCtx, "SELECT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = $1)", role).Scan(&exists); err != nil {
			t.Errorf("inspect role %s before cleanup: %v", role, err)

			continue
		}

		if !exists {
			continue
		}

		identifier := pgx.Identifier{role}.Sanitize()

		if _, dropOwnedErr := cleanup.Exec(cleanupCtx, "DROP OWNED BY "+identifier); dropOwnedErr != nil {
			t.Logf("drop objects owned by %s: %v", role, dropOwnedErr)
		}

		if _, dropRoleErr := cleanup.Exec(cleanupCtx, "DROP ROLE IF EXISTS "+identifier); dropRoleErr != nil {
			t.Logf("drop role %s: %v", role, dropRoleErr)
		}
	}

	if closeErr := cleanup.Close(cleanupCtx); closeErr != nil {
		t.Logf("close role cleanup connection: %v", closeErr)
	}
}

func assertDatabaseRoleOwnership(t *testing.T, admin *pgxpool.Pool, migratorRole string) {
	t.Helper()

	for label, query := range map[string]string{
		"database": "SELECT pg_get_userbyid(datdba) FROM pg_database WHERE datname = current_database()",
		"schema":   "SELECT pg_get_userbyid(nspowner) FROM pg_namespace WHERE nspname = 'public'",
		"legacy":   "SELECT pg_get_userbyid(relowner) FROM pg_class WHERE oid = 'public.legacy_runtime_owned'::regclass",
	} {
		var owner string

		if err := admin.QueryRow(t.Context(), query).Scan(&owner); err != nil {
			t.Fatalf("query %s owner: %v", label, err)
		}

		if owner != migratorRole {
			t.Fatalf("%s owner = %q, want %q", label, owner, migratorRole)
		}
	}
}

func assertDatabaseRolePermissions(t *testing.T, tempDSN, runtimeRole, migratorRole, credential string) {
	t.Helper()

	migratorPool := openRolePool(t, tempDSN, migratorRole, credential)

	tableName := pgx.Identifier{"public", "role_probe"}.Sanitize()
	if _, err := migratorPool.Exec(t.Context(), "CREATE TABLE "+tableName+" (id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY, value text NOT NULL)"); err != nil {
		t.Fatalf("migrator DDL: %v", err)
	}

	if err := dbmigrate.Apply(t.Context(), migratorPool, runtimeRole); err != nil {
		t.Fatalf("migrate as database owner: %v", err)
	}

	for _, role := range []string{migratorRole, runtimeRole} {
		fresh := openRolePool(t, tempDSN, role, credential)

		var timeout string

		if err := fresh.QueryRow(t.Context(), "SHOW idle_in_transaction_session_timeout").Scan(&timeout); err != nil || timeout != "5min" {
			t.Fatalf("fresh role %s idle-in-transaction timeout = %q, %v", role, timeout, err)
		}
	}

	runtimePool := openRolePool(t, tempDSN, runtimeRole, credential)

	var connect, temporary, usage bool

	if err := runtimePool.QueryRow(t.Context(), `SELECT
		has_database_privilege(current_user, current_database(), 'CONNECT'),
		has_database_privilege(current_user, current_database(), 'TEMP'),
		has_schema_privilege(current_user, 'public', 'USAGE')`).Scan(&connect, &temporary, &usage); err != nil {
		t.Fatalf("query runtime connection privileges: %v", err)
	}

	if !connect || !temporary || !usage {
		t.Fatalf("runtime privileges CONNECT=%t TEMP=%t USAGE=%t, want retained privileges", connect, temporary, usage)
	}

	if _, err := runtimePool.Exec(t.Context(), "INSERT INTO "+tableName+" (value) VALUES ('ok')"); err != nil {
		t.Fatalf("runtime DML: %v", err)
	}

	if _, err := runtimePool.Exec(t.Context(), "UPDATE "+tableName+" SET value = 'updated'"); err != nil {
		t.Fatalf("runtime update: %v", err)
	}

	for label, query := range map[string]string{
		"public table":     "CREATE TABLE public.runtime_forbidden (id bigint)",
		"new schema":       "CREATE SCHEMA runtime_forbidden",
		"database setting": "ALTER DATABASE " + pgx.Identifier{runtimePool.Config().ConnConfig.Database}.Sanitize() + " SET idle_in_transaction_session_timeout = '0'",
		"migrator role":    "SET ROLE " + pgx.Identifier{migratorRole}.Sanitize(),
	} {
		_, err := runtimePool.Exec(t.Context(), query)
		pgError, ok := errors.AsType[*pgconn.PgError](err)

		if !ok || pgError.Code != "42501" {
			t.Fatalf("runtime %s DDL error = %v, want insufficient_privilege", label, err)
		}
	}
}

func runDatabaseRoleInitScript(t *testing.T, dsn, runtimeRole, migratorRole, exporterRole, password string) ([]byte, error) {
	t.Helper()

	parsed, err := url.Parse(dsn)
	if err != nil {
		t.Fatalf("parse init script DSN: %v", err)
	}

	adminPassword, _ := parsed.User.Password()
	port := parsed.Port()

	if port == "" {
		port = "5432"
	}

	scriptPath := filepath.Join(repoRoot(t), "scripts", "init-db", "01-init-chatbot-roles.sh")
	baseEnv := []string{
		"POSTGRES_USER=" + parsed.User.Username(),
		"POSTGRES_DB=" + strings.TrimPrefix(parsed.Path, "/"),
		"CHATBOT_DB_USER=" + runtimeRole,
		"CHATBOT_DB_MIGRATOR_USER=" + migratorRole,
		"CHATBOT_EXPORTER_USER=" + exporterRole,
		"CHATBOT_DB_PASSWORD=" + password,
		"CHATBOT_DB_MIGRATOR_PASSWORD=" + password,
		"POSTGRES_EXPORTER_PASSWORD=" + password,
	}

	command := databaseRoleInitCommand(t, parsed, scriptPath, baseEnv, port, adminPassword)

	output, err := command.CombinedOutput()
	if err != nil {
		return output, fmt.Errorf("execute database role init script: %w", err)
	}

	return output, nil
}

func databaseRoleInitCommand(
	t *testing.T,
	parsed *url.URL,
	scriptPath string,
	baseEnv []string,
	port string,
	adminPassword string,
) *exec.Cmd {
	t.Helper()

	if container := strings.TrimSpace(os.Getenv("CHATBOTGO_DB_TEST_CONTAINER")); container != "" {
		return containerDatabaseRoleInitCommand(t, container, scriptPath, baseEnv)
	}

	return localDatabaseRoleInitCommand(t, parsed, scriptPath, baseEnv, port, adminPassword)
}

func containerDatabaseRoleInitCommand(t *testing.T, container, scriptPath string, baseEnv []string) *exec.Cmd {
	t.Helper()

	script, err := os.Open(scriptPath) //nolint:gosec // 고정된 repository script만 읽습니다.
	if err != nil {
		t.Fatalf("open database role init script: %v", err)
	}

	t.Cleanup(func() {
		if closeErr := script.Close(); closeErr != nil {
			t.Errorf("close database role init script: %v", closeErr)
		}
	})

	args := make([]string, 0, 2+2*len(baseEnv)+2)

	args = append(args, "exec", "-i")

	for _, value := range baseEnv {
		args = append(args, "-e", value)
	}

	args = append(args, container, "sh")

	command := exec.CommandContext(t.Context(), "podman", args...) //nolint:gosec // pre-push gate가 띄운 rootless podman 일회용 컨테이너와 고정된 실행 파일만 사용합니다.

	command.Stdin = script

	return command
}

func localDatabaseRoleInitCommand(
	t *testing.T,
	parsed *url.URL,
	scriptPath string,
	baseEnv []string,
	port string,
	adminPassword string,
) *exec.Cmd {
	t.Helper()

	if _, err := exec.LookPath("psql"); err != nil {
		t.Fatalf("database role integration requires psql or CHATBOTGO_DB_TEST_CONTAINER: %v", err)
	}

	command := exec.CommandContext(t.Context(), "sh", scriptPath) //nolint:gosec // 고정된 repository script만 실행합니다.

	command.Env = append(os.Environ(), baseEnv...)
	command.Env = append(command.Env,
		"PGHOST="+parsed.Hostname(),
		"PGPORT="+port,
		"PGPASSWORD="+adminPassword,
	)

	if sslMode := parsed.Query().Get("sslmode"); sslMode != "" {
		command.Env = append(command.Env, "PGSSLMODE="+sslMode)
	}

	return command
}

func openRolePool(t *testing.T, dsn, role, password string) *pgxpool.Pool {
	t.Helper()

	parsed, err := url.Parse(dsn)
	if err != nil {
		t.Fatalf("parse role DSN: %v", err)
	}

	parsed.User = url.UserPassword(role, password)

	pool, err := pgxpool.New(t.Context(), parsed.String())
	if err != nil {
		t.Fatalf("open role pool %s: %v", role, err)
	}

	t.Cleanup(pool.Close)

	return pool
}
