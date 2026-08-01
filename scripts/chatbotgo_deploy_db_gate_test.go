package scripts

import (
	"net/url"
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
)

func TestChatbotgoRedeployOrdersRetirementMigrationSafely(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)
	if !strings.HasPrefix(content, "#!/usr/bin/env bash\nset -euo pipefail\n") {
		t.Fatal("redeploy must exit before infra mutation when stopping the old bot fails")
	}

	infraGuard := `guard_postgres_image_transition`
	stop := `compose stop bot-chatbotgo`
	infraUp := `infra_compose up -d valkey postgres`
	valkeyHealthy := `wait_for_infra_service_healthy valkey`
	postgresHealthy := `wait_for_infra_service_healthy postgres`
	migration := `compose run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo`
	check := `scripts/db/check-retired-long-term-memory-schema.sh`
	start := `compose up -d --force-recreate bot-chatbotgo`

	for _, fragment := range []string{
		infraGuard,
		stop,
		infraUp,
		valkeyHealthy,
		postgresHealthy,
		migration,
		`PSQL_DOCKER_COMPOSE_FILE="$INFRA_COMPOSE_FILE"`,
		`PSQL_COMPOSE_ENV_FILE="$CHATBOTGO_COMMON_ENV_FILE"`,
		check,
		start,
	} {
		if !strings.Contains(content, fragment) {
			t.Fatalf("chatbotgo-redeploy.sh missing retired-memory schema gate %q", fragment)
		}
	}

	infraGuardIndex := strings.LastIndex(content, infraGuard)
	stopIndex := strings.Index(content, stop)
	infraUpIndex := strings.Index(content, infraUp)
	valkeyHealthyIndex := strings.Index(content, valkeyHealthy)
	postgresHealthyIndex := strings.Index(content, postgresHealthy)
	migrationIndex := strings.Index(content, migration)
	checkIndex := strings.Index(content, check)
	startIndex := strings.Index(content, start)

	if infraGuardIndex >= stopIndex ||
		stopIndex >= infraUpIndex ||
		infraUpIndex >= valkeyHealthyIndex ||
		valkeyHealthyIndex >= postgresHealthyIndex ||
		postgresHealthyIndex >= migrationIndex ||
		migrationIndex >= checkIndex ||
		checkIndex >= startIndex {
		t.Fatal("redeploy must preflight the infra transition, stop the old bot before infra mutation, wait for infra, migrate, verify retired schema, then start the new bot")
	}
}

func TestChatbotgoRedeployPreflightsSecretFilesBeforeStoppingBot(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)
	preflight := "\nrequire_runtime_secret_files "
	stop := "compose stop bot-chatbotgo"
	build := "compose build bot-chatbotgo"

	preflightIndex := strings.Index(content, preflight)
	if preflightIndex < 0 {
		t.Fatal("chatbotgo-redeploy.sh must run require_runtime_secret_files before mutating the stack")
	}

	stopIndex := strings.Index(content, stop)
	buildIndex := strings.Index(content, build)

	if preflightIndex >= stopIndex || preflightIndex >= buildIndex {
		t.Fatal("secret file preflight must run before the bot is stopped and before images are built, so a missing OpenBao render cannot strand the bot")
	}
}

func TestLongTermMemorySchemaCheckReportsEveryRemainingObject(t *testing.T) {
	psqlOutput := `column question_reply_outbox.capture_thread_id
column question_reply_outbox.memory_enabled
column user_preferences.memory_enabled
extension pg_trgm
table memories
table memory_capture_runs
`

	output, err := runLongTermMemorySchemaCheckScript(t, psqlOutput)
	if err == nil {
		t.Fatalf("expected retired schema check to fail, output:\n%s", output)
	}

	for _, want := range []string{
		"retired schema is still present",
		"column question_reply_outbox.capture_thread_id",
		"column question_reply_outbox.memory_enabled",
		"column user_preferences.memory_enabled",
		"extension pg_trgm",
		"table memories",
		"table memory_capture_runs",
		"0029_drop_long_term_memory.sql",
	} {
		if !strings.Contains(output, want) {
			t.Fatalf("schema check output missing %q:\n%s", want, output)
		}
	}
}

func TestLongTermMemorySchemaCheckQueriesOnlyRetiredObjects(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "db", "check-retired-long-term-memory-schema.sh"))
	if err != nil {
		t.Fatalf("ReadFile check-retired-long-term-memory-schema.sh error = %v", err)
	}

	content := string(data)

	for _, fragment := range []string{
		"to_regclass('public.memories')",
		"to_regclass('public.memory_capture_runs')",
		"information_schema.columns",
		"pg_extension",
		"capture_thread_id",
		"memory_enabled",
	} {
		if !strings.Contains(content, fragment) {
			t.Fatalf("schema check script missing retirement query %q", fragment)
		}
	}

	for _, forbidden := range []string{
		"pg_get_indexdef",
		"gin_trgm_ops",
		"idx_memories_",
		"CREATE INDEX",
	} {
		if strings.Contains(content, forbidden) {
			t.Fatalf("schema check script still contains active memory-index contract %q", forbidden)
		}
	}
}

func TestLongTermMemorySchemaCheckCanUseComposePostgres(t *testing.T) {
	dir := t.TempDir()
	fakeDocker := filepath.Join(dir, "docker")

	fakeDockerScript := "#!/usr/bin/env bash\nset -euo pipefail\nprintf '%s\\n' \"$*\" > " + shellQuote(filepath.Join(dir, "argv")) + "\n"
	if err := os.WriteFile(fakeDocker, []byte(fakeDockerScript), 0o700); err != nil { //nolint:gosec // 테스트용 fake docker fixture입니다.
		t.Fatalf("WriteFile fake docker error = %v", err)
	}

	script := filepath.Join(repoRoot(t), "scripts", "db", "check-retired-long-term-memory-schema.sh")
	cmd := exec.CommandContext(t.Context(), "bash", script) //nolint:gosec // 테스트용 고정 스크립트 경로입니다.

	cmd.Env = append(os.Environ(),
		"PATH="+dir+":"+os.Getenv("PATH"),
		"PSQL_DOCKER_COMPOSE_FILE=/tmp/infra.yml",
		"PSQL_COMPOSE_ENV_FILE=/tmp/common.env",
		"PSQL_COMPOSE_SERVICE=postgres-test",
		"PSQL_USER=chatbot-user",
		"PSQL_DB=chatbot-db",
	)

	output, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("compose-mode schema check failed: %v output:\n%s", err, output)
	}

	if !strings.Contains(string(output), "retired schema absent") {
		t.Fatalf("compose-mode output missing success summary:\n%s", output)
	}

	argv, err := os.ReadFile(filepath.Join(dir, "argv")) //nolint:gosec // t.TempDir 내부 fixture입니다.
	if err != nil {
		t.Fatalf("read fake docker argv: %v", err)
	}

	want := "compose --env-file /tmp/common.env -f /tmp/infra.yml exec -T postgres-test psql -U chatbot-user -d chatbot-db -X -qAt -v ON_ERROR_STOP=1"
	if !strings.Contains(string(argv), want) {
		t.Fatalf("fake docker argv missing %q:\n%s", want, argv)
	}
}

func TestLongTermMemorySchemaCheckPassesDatabaseURLViaEnvironment(t *testing.T) {
	dir := t.TempDir()
	fakePSQL := filepath.Join(dir, "psql")

	fakePSQLScript := "#!/usr/bin/env bash\nset -euo pipefail\nprintf '%s\\n' \"$*\" > " + shellQuote(filepath.Join(dir, "argv")) + "\nprintf '%s\\n' \"$PGDATABASE\" > " + shellQuote(filepath.Join(dir, "pgdatabase")) + "\n"
	if err := os.WriteFile(fakePSQL, []byte(fakePSQLScript), 0o700); err != nil { //nolint:gosec // 테스트용 fake psql fixture입니다.
		t.Fatalf("WriteFile fake psql error = %v", err)
	}

	script := filepath.Join(repoRoot(t), "scripts", "db", "check-retired-long-term-memory-schema.sh")
	cmd := exec.CommandContext(t.Context(), "bash", script) //nolint:gosec // 테스트용 고정 스크립트 경로입니다.
	dsnURL := &url.URL{
		Scheme: "postgres",
		User:   url.UserPassword("user", t.Name()),
		Host:   "example.invalid",
		Path:   "/chatbot",
	}
	dsn := dsnURL.String()

	cmd.Env = append(os.Environ(), "PATH="+dir+":"+os.Getenv("PATH"), "DATABASE_URL="+dsn)

	output, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("DATABASE_URL-mode schema check failed: %v output:\n%s", err, output)
	}

	argv, err := os.ReadFile(filepath.Join(dir, "argv")) //nolint:gosec // t.TempDir 내부 fixture입니다.
	if err != nil {
		t.Fatalf("read fake psql argv: %v", err)
	}

	if strings.Contains(string(argv), dsn) || strings.Contains(string(argv), t.Name()) {
		t.Fatalf("psql argv leaked DATABASE_URL: %s", argv)
	}

	gotDSN, err := os.ReadFile(filepath.Join(dir, "pgdatabase")) //nolint:gosec // t.TempDir 내부 fixture입니다.
	if err != nil {
		t.Fatalf("read fake psql PGDATABASE: %v", err)
	}

	if strings.TrimSpace(string(gotDSN)) != dsn {
		t.Fatalf("PGDATABASE = %q, want DATABASE_URL", strings.TrimSpace(string(gotDSN)))
	}
}

func TestLongTermMemorySchemaCheckPassesWhenRetiredObjectsAreAbsent(t *testing.T) {
	output, err := runLongTermMemorySchemaCheckScript(t, "")
	if err != nil {
		t.Fatalf("expected schema check to pass, err=%v output:\n%s", err, output)
	}

	if !strings.Contains(output, "retired schema absent") {
		t.Fatalf("schema check success output missing summary:\n%s", output)
	}
}

func runLongTermMemorySchemaCheckScript(t *testing.T, psqlOutput string) (string, error) {
	t.Helper()

	dir := t.TempDir()
	fakePSQL := filepath.Join(dir, "psql")
	fixture := "#!/usr/bin/env bash\nset -euo pipefail\nprintf '%s' " + shellQuote(psqlOutput) + "\n"

	if err := os.WriteFile(fakePSQL, []byte(fixture), 0o700); err != nil { //nolint:gosec // 테스트용 fake psql fixture입니다.
		t.Fatalf("WriteFile fake psql error = %v", err)
	}

	script := filepath.Join(repoRoot(t), "scripts", "db", "check-retired-long-term-memory-schema.sh")
	cmd := exec.CommandContext(t.Context(), "bash", script) //nolint:gosec // 테스트용 고정 스크립트 경로입니다.

	cmd.Env = append(os.Environ(), "PATH="+dir+":"+os.Getenv("PATH"), "DATABASE_URL=postgres://fixture.invalid/chatbot")

	output, err := cmd.CombinedOutput()

	return string(output), err
}
