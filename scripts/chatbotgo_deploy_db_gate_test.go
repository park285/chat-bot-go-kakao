package scripts

import (
	"net/url"
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
)

const allMemoryRecallIndexesReady = `idx_memories_body_expr_trgm|t|t|t
idx_memories_search_document_expr_trgm|t|t|t
idx_memories_summary_expr_trgm|t|t|t
idx_memories_title_expr_trgm|t|t|t
idx_memories_updated_at_id|t|t|t
`

func TestChatbotgoRedeployChecksRecallMaintenanceIndexesAfterMigration(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)
	required := []string{
		`log_step "checking memory recall maintenance indexes"`,
		`PSQL_DOCKER_COMPOSE_FILE="$INFRA_COMPOSE_FILE"`,
		`PSQL_COMPOSE_ENV_FILE="$CHATBOTGO_COMMON_ENV_FILE"`,
		`scripts/db/check-memory-recall-indexes.sh`,
		`compose run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo`,
	}

	for _, fragment := range required {
		if !strings.Contains(content, fragment) {
			t.Fatalf("chatbotgo-redeploy.sh missing recall maintenance index deploy gate %q", fragment)
		}
	}

	if strings.Index(content, `compose run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo`) >
		strings.Index(content, `scripts/db/check-memory-recall-indexes.sh`) {
		t.Fatal("recall maintenance index check must run after db-migrate creates the base schema")
	}
}

func TestMemoryRecallIndexCheckScriptReportsInvalidIndexGuidance(t *testing.T) {
	output, err := runMemoryRecallIndexCheckScript(t, `idx_memories_body_expr_trgm|t|t|t
idx_memories_search_document_expr_trgm|t|t|t
idx_memories_summary_expr_trgm|t|f|t
idx_memories_title_expr_trgm|t|t|t
idx_memories_updated_at_id|t|t|t
`)
	if err == nil {
		t.Fatalf("expected invalid index check to fail, output:\n%s", output)
	}

	for _, want := range []string{
		"idx_memories_summary_expr_trgm ready=t valid=f",
		"idx_memories_updated_at_id",
		"DROP INDEX CONCURRENTLY IF EXISTS",
		"docker compose --env-file",
		`PGDATABASE="$DATABASE_URL" psql`,
		"scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql",
		"scripts/db/maintenance/pg18-final-query-optimization-indexes.sql",
		"exec -T postgres psql -U postgres -d chatbot -f - < scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql",
		"exec -T postgres psql -U postgres -d chatbot -f - < scripts/db/maintenance/pg18-final-query-optimization-indexes.sql",
	} {
		if !strings.Contains(output, want) {
			t.Fatalf("index check output missing %q:\n%s", want, output)
		}
	}
}

func TestMemoryRecallIndexCheckScriptRejectsWrongDefinitionWithExpectedName(t *testing.T) {
	output, err := runMemoryRecallIndexCheckScript(t, `idx_memories_body_expr_trgm|t|t|t
idx_memories_search_document_expr_trgm|t|t|t
idx_memories_summary_expr_trgm|t|t|t
idx_memories_title_expr_trgm|t|t|f
idx_memories_updated_at_id|t|t|t
`)
	if err == nil {
		t.Fatalf("expected wrong index definition to fail, output:\n%s", output)
	}

	for _, want := range []string{
		"idx_memories_title_expr_trgm ready=t valid=t definition_ok=f",
		"memory hot-path indexes are missing, invalid, not ready, or structurally incorrect",
	} {
		if !strings.Contains(output, want) {
			t.Fatalf("wrong-definition output missing %q:\n%s", want, output)
		}
	}
}

func TestMemoryRecallIndexCheckScriptQueriesCatalogStructure(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "db", "check-memory-recall-indexes.sh"))
	if err != nil {
		t.Fatalf("ReadFile check-memory-recall-indexes.sh error = %v", err)
	}

	content := string(data)

	for _, fragment := range []string{
		"pg_get_indexdef",
		"pg_opclass",
		"indnkeyatts",
		"indnatts",
		"indpred IS NULL",
		"gin_trgm_ops",
		"timestamptz_ops",
		"definition_ok",
	} {
		if !strings.Contains(content, fragment) {
			t.Fatalf("index check script missing structural catalog check %q", fragment)
		}
	}
}

func TestMemoryRecallMaintenanceRunbookStreamsHostSQLIntoComposePostgres(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "db", "maintenance", "README.md"))
	if err != nil {
		t.Fatalf("ReadFile maintenance README error = %v", err)
	}

	content := string(data)

	for _, path := range []string{
		"scripts/db/maintenance/pg18-memory-recall-expression-trgm-indexes.sql",
		"scripts/db/maintenance/pg18-final-query-optimization-indexes.sql",
	} {
		want := "exec -T postgres psql -U postgres -d chatbot -f - \\\n  < " + path
		if !strings.Contains(content, want) {
			t.Fatalf("maintenance runbook missing host-stdin compose command %q", want)
		}

		unsafe := "exec -T postgres psql -U postgres -d chatbot -f " + path
		if strings.Contains(content, unsafe) {
			t.Fatalf("maintenance runbook references host-only SQL path inside postgres container: %q", unsafe)
		}
	}
}

func TestMemoryRecallIndexCheckScriptCanUseComposePostgres(t *testing.T) {
	dir := t.TempDir()
	fakeDocker := filepath.Join(dir, "docker")

	fakeDockerScript := "#!/usr/bin/env bash\nset -euo pipefail\nprintf '%s\\n' \"$*\" > " + shellQuote(filepath.Join(dir, "argv")) + "\nprintf '%s' " + shellQuote(allMemoryRecallIndexesReady) + "\n"
	if err := os.WriteFile(fakeDocker, []byte(fakeDockerScript), 0o700); err != nil { //nolint:gosec // 테스트에서 실행 가능한 fake docker fixture가 필요합니다.
		t.Fatalf("WriteFile fake docker error = %v", err)
	}

	script := filepath.Join(repoRoot(t), "scripts", "db", "check-memory-recall-indexes.sh")
	cmd := exec.CommandContext(t.Context(), "bash", script) //nolint:gosec // 테스트용 고정 스크립트 경로입니다.

	cmd.Env = append(os.Environ(),
		"PATH="+dir+":"+os.Getenv("PATH"),
		"PSQL_DOCKER_COMPOSE_FILE=/tmp/infra.yml",
		"PSQL_COMPOSE_ENV_FILE=/tmp/common.env",
	)

	output, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("compose-mode index check failed: %v output:\n%s", err, output)
	}

	if !strings.Contains(string(output), "ready: 5/5") {
		t.Fatalf("compose-mode output missing ready summary:\n%s", output)
	}

	argv, err := os.ReadFile(filepath.Join(dir, "argv")) //nolint:gosec // t.TempDir 내부의 고정 fixture 경로입니다.
	if err != nil {
		t.Fatalf("read fake docker argv: %v", err)
	}

	for _, want := range []string{
		"compose --env-file /tmp/common.env -f /tmp/infra.yml exec -T postgres psql -U postgres -d chatbot",
	} {
		if !strings.Contains(string(argv), want) {
			t.Fatalf("fake docker argv missing %q:\n%s", want, argv)
		}
	}
}

func TestMemoryRecallIndexCheckScriptPassesWhenAllIndexesReady(t *testing.T) {
	output, err := runMemoryRecallIndexCheckScript(t, allMemoryRecallIndexesReady)
	if err != nil {
		t.Fatalf("expected index check to pass, err=%v output:\n%s", err, output)
	}

	if !strings.Contains(output, "memory hot-path indexes ready: 5/5") {
		t.Fatalf("index check success output missing ready summary:\n%s", output)
	}
}

func TestMemoryRecallIndexCheckScriptPassesDatabaseURLViaEnvironment(t *testing.T) {
	dir := t.TempDir()
	fakePSQL := filepath.Join(dir, "psql")

	fakePSQLScript := "#!/usr/bin/env bash\nset -euo pipefail\nprintf '%s\\n' \"$*\" > " + shellQuote(filepath.Join(dir, "argv")) + "\nprintf '%s\\n' \"$PGDATABASE\" > " + shellQuote(filepath.Join(dir, "pgdatabase")) + "\nprintf '%s' " + shellQuote(allMemoryRecallIndexesReady) + "\n"
	if err := os.WriteFile(fakePSQL, []byte(fakePSQLScript), 0o700); err != nil { //nolint:gosec // 테스트에서 실행 가능한 fake psql fixture가 필요합니다.
		t.Fatalf("WriteFile fake psql error = %v", err)
	}

	script := filepath.Join(repoRoot(t), "scripts", "db", "check-memory-recall-indexes.sh")
	cmd := exec.CommandContext(t.Context(), "bash", script) //nolint:gosec // 테스트용 고정 스크립트 경로입니다.
	dsnURL := &url.URL{
		Scheme: "postgres",
		User:   url.UserPassword("user", t.Name()),
		Host:   "example.invalid",
		Path:   "/chatbot",
	}
	dsn := dsnURL.String()

	cmd.Env = append(os.Environ(),
		"PATH="+dir+":"+os.Getenv("PATH"),
		"DATABASE_URL="+dsn,
	)

	output, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("DATABASE_URL-mode index check failed: %v output:\n%s", err, output)
	}

	argv, err := os.ReadFile(filepath.Join(dir, "argv")) //nolint:gosec // t.TempDir 내부의 고정 fixture 경로입니다.
	if err != nil {
		t.Fatalf("read fake psql argv: %v", err)
	}

	if strings.Contains(string(argv), dsn) || strings.Contains(string(argv), t.Name()) {
		t.Fatalf("psql argv leaked DATABASE_URL: %s", argv)
	}

	gotDSN, err := os.ReadFile(filepath.Join(dir, "pgdatabase")) //nolint:gosec // t.TempDir 내부의 고정 fixture 경로입니다.
	if err != nil {
		t.Fatalf("read fake psql PGDATABASE: %v", err)
	}

	if strings.TrimSpace(string(gotDSN)) != dsn {
		t.Fatalf("PGDATABASE = %q, want DATABASE_URL", strings.TrimSpace(string(gotDSN)))
	}
}

func runMemoryRecallIndexCheckScript(t *testing.T, psqlOutput string) (string, error) {
	t.Helper()

	dir := t.TempDir()
	fakePSQL := filepath.Join(dir, "psql")

	if err := os.WriteFile(fakePSQL, []byte("#!/usr/bin/env bash\nset -euo pipefail\nprintf '%s' "+shellQuote(psqlOutput)+"\n"), 0o700); err != nil { //nolint:gosec // 테스트에서 실행 가능한 fake psql fixture가 필요합니다.
		t.Fatalf("WriteFile fake psql error = %v", err)
	}

	script := filepath.Join(repoRoot(t), "scripts", "db", "check-memory-recall-indexes.sh")
	cmd := exec.CommandContext(t.Context(), "bash", script) //nolint:gosec // 테스트용 고정 스크립트 경로입니다.

	cmd.Env = append(os.Environ(),
		"PATH="+dir+":"+os.Getenv("PATH"),
		"DATABASE_URL=postgres://fixture.invalid/chatbot",
	)

	output, err := cmd.CombinedOutput()

	return string(output), err
}
