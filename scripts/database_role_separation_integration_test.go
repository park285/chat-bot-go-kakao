package scripts

import (
	"context"
	"errors"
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
	runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential)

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

	runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential)
	assertDatabaseRoleOwnership(t, admin, migratorRole)
	assertDatabaseRolePermissions(t, tempDSN, runtimeRole, migratorRole, credential)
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

	runtimePool := openRolePool(t, tempDSN, runtimeRole, credential)

	if _, err := runtimePool.Exec(t.Context(), "INSERT INTO "+tableName+" (value) VALUES ('ok')"); err != nil {
		t.Fatalf("runtime DML: %v", err)
	}

	if _, err := runtimePool.Exec(t.Context(), "UPDATE "+tableName+" SET value = 'updated'"); err != nil {
		t.Fatalf("runtime update: %v", err)
	}

	forbiddenTable := pgx.Identifier{"public", "runtime_forbidden"}.Sanitize()
	_, err := runtimePool.Exec(t.Context(), "CREATE TABLE "+forbiddenTable+" (id bigint)")
	pgError, ok := errors.AsType[*pgconn.PgError](err)

	if !ok || pgError.Code != "42501" {
		t.Fatalf("runtime DDL error = %v, want insufficient_privilege", err)
	}
}

func runDatabaseRoleInitScript(t *testing.T, dsn, runtimeRole, migratorRole, exporterRole, password string) {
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

	if output, err := command.CombinedOutput(); err != nil {
		t.Fatalf("apply database role init script: %v\n%s", err, output)
	}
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

	command := exec.CommandContext(t.Context(), "docker", args...) //nolint:gosec // disposable test container와 고정된 실행 파일만 사용합니다.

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
