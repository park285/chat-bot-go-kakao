package scripts

import (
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

	path := filepath.Join(append([]string{root}, parts...)...)
	content, err := os.ReadFile(path) //nolint:gosec // fixed repository-owned paths only.
	if err != nil {
		t.Fatalf("read %s: %v", path, err)
	}
	return string(content)
}

func TestPostgres18LayoutRequiresDeliberateMajorUpgrade(t *testing.T) {
	t.Parallel()

	root := pg18RuntimeContractRepoRoot(t)
	compose := readPG18ContractFile(t, root, "deploy", "compose", "infra.yml")

	imagePattern := regexp.MustCompile(`(?m)^[ \t]*image:[ \t]*\$\{POSTGRES_IMAGE:-postgres:18\.([0-9]+)(-[A-Za-z0-9._-]+)?@sha256:[0-9a-f]{64}\}[ \t]*$`)
	imageMatches := imagePattern.FindAllStringSubmatch(compose, -1)
	if len(imageMatches) != 1 {
		t.Fatalf("expected exactly one digest-pinned PostgreSQL 18 image default, got %d", len(imageMatches))
	}
	minor, err := strconv.Atoi(imageMatches[0][1])
	if err != nil {
		t.Fatalf("parse PostgreSQL 18 image patch version: %v", err)
	}
	if minor < 4 {
		t.Fatalf("PostgreSQL image default must be 18.4 or newer, got 18.%d", minor)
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
}

func TestPostgres18RuntimeContractAssets(t *testing.T) {
	t.Parallel()

	root := pg18RuntimeContractRepoRoot(t)
	bootstrapContract := readPG18ContractFile(t, root, "scripts", "init-db", "00-assert-pg18-runtime.sql")
	extensionBootstrap := readPG18ContractFile(t, root, "scripts", "init-db", "05-create-pg-stat-statements.sql")
	runtimeAudit := readPG18ContractFile(t, root, "scripts", "db", "maintenance", "pg18-runtime-contract.sql")

	for _, required := range []string{
		"server_version_num",
		"180004",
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
		"180004",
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
