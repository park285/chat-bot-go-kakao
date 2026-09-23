package scripts

import (
	"io/fs"
	"os"
	"path/filepath"
	"regexp"
	"runtime"
	"strconv"
	"strings"
	"testing"
)

func pg18RuntimeContractRepoRoot(t *testing.T) string {
	t.Helper()

	_, thisFile, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("runtime.Caller failed")
	}

	return filepath.Clean(filepath.Join(filepath.Dir(thisFile), ".."))
}

func readPG18ContractFile(t *testing.T, root string, parts ...string) string {
	t.Helper()

	relativePath := filepath.Join(parts...)

	content, err := fs.ReadFile(os.DirFS(root), relativePath)
	if err != nil {
		t.Fatalf("read %s: %v", relativePath, err)
	}

	return string(content)
}

func TestPostgres18LayoutRequiresDeliberateMajorUpgrade(t *testing.T) {
	t.Parallel()

	root := pg18RuntimeContractRepoRoot(t)
	compose := readPG18ContractFile(t, root, "deploy", "compose", "infra.yml")

	imagePattern := regexp.MustCompile(`(?m)^[ \t]*image:[ \t]*\$\{POSTGRES_IMAGE:-iris-stack-postgres:18\.([0-9]+)-gosu-6e8ac4133fbffec72abc8ad547af0dec677bc560\}[ \t]*$`)
	imageMatches := imagePattern.FindAllStringSubmatch(compose, -1)

	if len(imageMatches) != 1 {
		t.Fatalf("expected exactly one source-pinned PostgreSQL 18 image default, got %d", len(imageMatches))
	}

	minor, err := strconv.Atoi(imageMatches[0][1])
	if err != nil {
		t.Fatalf("parse PostgreSQL 18 image patch version: %v", err)
	}

	if minor < 6 {
		t.Fatalf("PostgreSQL image default must be 18.6 or newer, got 18.%d", minor)
	}

	if !strings.Contains(compose, "pull_policy: never") {
		t.Fatal("source-built PostgreSQL image must not be pulled by Compose")
	}

	pgdataPattern := regexp.MustCompile(`(?m)^[ \t]*PGDATA:[ \t]*/var/lib/postgresql/pgdata[ \t]*$`)
	if matches := pgdataPattern.FindAllString(compose, -1); len(matches) != 1 {
		t.Fatalf("expected exactly one compatibility PGDATA contract, got %d", len(matches))
	}

	parentMountPattern := regexp.MustCompile(`(?m)^[ \t]*-[ \t]*["']?[^"'\n]+:/var/lib/postgresql["']?[ \t]*$`)
	if !parentMountPattern.MatchString(compose) {
		t.Fatal("PostgreSQL 18 volume must mount the /var/lib/postgresql parent directory")
	}

	childMountPattern := regexp.MustCompile(`(?m)^[ \t]*-[ \t]*["']?[^"'\n]+:/var/lib/postgresql/(data|pgdata)(:[^"'\n]+)?["']?[ \t]*$`)
	if childMountPattern.MatchString(compose) {
		t.Fatal("direct child data-directory mounts defeat the PostgreSQL 18 parent-volume upgrade contract")
	}

	if !strings.Contains(compose, "--locale-provider=builtin") || !strings.Contains(compose, "--builtin-locale=C.UTF-8") {
		t.Fatal("PostgreSQL volume must be initialized with the builtin C.UTF-8 locale provider")
	}

	if !strings.Contains(compose, "--data-checksums") {
		t.Fatal("fresh PostgreSQL volumes must enable data checksums")
	}
}

func TestPostgres18RuntimeContractAssets(t *testing.T) {
	t.Parallel()

	root := pg18RuntimeContractRepoRoot(t)
	bootstrapContract := readPG18ContractFile(t, root, "scripts", "init-db", "00-assert-pg18-runtime.sql")
	extensionBootstrap := readPG18ContractFile(t, root, "scripts", "init-db", "05-create-pg-stat-statements.sql")
	runtimeAudit := readPG18ContractFile(t, root, "scripts", "db", "maintenance", "pg18-runtime-contract.sql")

	for _, required := range []string{
		"server_version_num",
		"180006",
		"datlocprovider",
		"data_checksums",
		"data_directory",
		"/var/lib/postgresql/pgdata",
		"io_method",
		"track_io_timing",
		"track_wal_io_timing",
		"compute_query_id",
		"shared_preload_libraries",
	} {
		if !strings.Contains(bootstrapContract, required) {
			t.Errorf("first bootstrap contract is missing %q", required)
		}
	}

	if !strings.Contains(extensionBootstrap, "CREATE EXTENSION IF NOT EXISTS pg_stat_statements") {
		t.Error("application database bootstrap must create pg_stat_statements after the contract assertion")
	}

	for _, required := range []string{
		"server_version_num",
		"180006",
		"datlocprovider",
		"data_checksums",
		"data_directory",
		"io_method",
		"pg_stat_statements",
		"FROM pg_stat_io",
		"FROM pg_aios",
	} {
		if !strings.Contains(runtimeAudit, required) {
			t.Errorf("runtime audit is missing %q", required)
		}
	}
}

func TestRedeployRunsPostgres18RuntimeContractBeforeMigrating(t *testing.T) {
	t.Parallel()

	root := pg18RuntimeContractRepoRoot(t)
	redeploy := readPG18ContractFile(t, root, "scripts", "chatbotgo-redeploy.sh")

	if !strings.Contains(redeploy, "scripts/db/maintenance/pg18-runtime-contract.sql") {
		t.Fatal("redeploy must execute the checked-in PostgreSQL 18 runtime contract; the init-db mount only runs on a fresh volume")
	}

	if !strings.Contains(redeploy, `--dbname "$POSTGRES_DB"`) {
		t.Error("contract must run against the application database; pg_extension checks are database-scoped")
	}

	contractCall := strings.Index(redeploy, "\nrun_postgres18_runtime_contract\n")
	if contractCall < 0 {
		t.Fatal("redeploy never calls run_postgres18_runtime_contract")
	}

	postgresUp := strings.Index(redeploy, "infra_compose up -d valkey postgres")
	migrate := strings.Index(redeploy, "log_step \"running schema migration\"")

	if postgresUp < 0 || migrate < 0 {
		t.Fatalf("redeploy postgres stage anchors moved: up=%d migrate=%d", postgresUp, migrate)
	}

	if contractCall < postgresUp || contractCall > migrate {
		t.Errorf("contract call at %d must sit between postgres start (%d) and schema migration (%d)", contractCall, postgresUp, migrate)
	}
}
