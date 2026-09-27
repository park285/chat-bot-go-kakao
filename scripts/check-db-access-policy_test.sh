#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
GATE="${ROOT_DIR}/scripts/check-db-access-policy.sh"
TMP_ROOT="$(mktemp -d)"
trap 'rm -rf "${TMP_ROOT}"' EXIT

failures=0
record_fail() { echo "[FAIL] $*" >&2; failures=$((failures + 1)); }
pass() { echo "[PASS] $*"; }
safe_name() { printf '%s' "$1" | tr -c 'A-Za-z0-9' '_'; }

write_lines() {
  local file="$1"
  shift
  mkdir -p "$(dirname "${file}")"
  printf '%s\n' "$@" >"${file}"
}

scaffold_ok() {
  local dir="$1"
  mkdir -p "${dir}/scripts/migrations" "${dir}/internal/x/queries"
  write_lines "${dir}/go.mod" 'module fixture' '' 'go 1.26'
  write_lines "${dir}/x.go" 'package x' '' '// internal pattern lantern intern' 'func f() {}'
  write_lines "${dir}/scripts/migrations/0001_init.sql" \
    'CREATE TABLE IF NOT EXISTS t (id TEXT PRIMARY KEY);'
  write_lines "${dir}/internal/x/queries/get.sql" 'SELECT id FROM t WHERE id = $1;'
}

expect_red() {
  local label="$1" root="$2" needle="$3"
  local err
  err="${TMP_ROOT}/$(safe_name "${label}").err"
  if bash "${GATE}" --root "${root}" >/dev/null 2>"${err}"; then
    cat "${err}" >&2
    record_fail "${label}: expected gate failure but it passed"
    return
  fi
  if ! grep -Fq "${needle}" "${err}"; then
    cat "${err}" >&2
    record_fail "${label}: expected '${needle}' in stderr"
    return
  fi
  pass "${label}"
}

expect_green() {
  local label="$1" root="$2"
  local err
  err="${TMP_ROOT}/$(safe_name "${label}").err"
  if ! bash "${GATE}" --root "${root}" >/dev/null 2>"${err}"; then
    cat "${err}" >&2
    record_fail "${label}: expected gate pass but it failed"
    return
  fi
  pass "${label}"
}

if bash "${GATE}" >/dev/null 2>"${TMP_ROOT}/real.err"; then
  pass "current tree passes db access policy gate"
else
  cat "${TMP_ROOT}/real.err" >&2
  record_fail "current tree must pass db access policy gate"
fi

ok="${TMP_ROOT}/ok"
scaffold_ok "${ok}"
expect_green "clean fixture passes (no false positive on 'internal'/'pattern')" "${ok}"

orm="${TMP_ROOT}/orm"
scaffold_ok "${orm}"
write_lines "${orm}/go.mod" 'module fixture' '' 'go 1.26' '' 'require gorm.io/gorm v1.25.0'
expect_red "ORM dependency detected" "${orm}" 'gorm\.io'

gormopen="${TMP_ROOT}/gormopen"
scaffold_ok "${gormopen}"
write_lines "${gormopen}/db.go" 'package x' '' 'func open() { _, _ = gorm.Open(nil, nil) }'
expect_red "gorm.Open usage detected (meta-parity pattern)" "${gormopen}" 'gorm\.Open'

automigrate="${TMP_ROOT}/automigrate"
scaffold_ok "${automigrate}"
write_lines "${automigrate}/db.go" 'package x' '' 'func mig(db anyDB) { _ = db.AutoMigrate(nil) }'
expect_red "AutoMigrate call detected" "${automigrate}" 'AutoMigrate'

goose="${TMP_ROOT}/goose"
scaffold_ok "${goose}"
write_lines "${goose}/migrate.go" 'package x' '' 'import _ "github.com/pressly/goose/v3"'
expect_red "goose migration framework detected" "${goose}" 'github\.com/pressly/goose'

gomigrate="${TMP_ROOT}/gomigrate"
scaffold_ok "${gomigrate}"
write_lines "${gomigrate}/migrate.go" 'package x' '' 'import _ "github.com/golang-migrate/migrate/v4"'
expect_red "golang-migrate framework detected" "${gomigrate}" 'github\.com/golang-migrate/migrate'

atlas="${TMP_ROOT}/atlas"
scaffold_ok "${atlas}"
write_lines "${atlas}/go.mod" 'module fixture' '' 'go 1.26' '' 'require ariga.io/atlas v0.14.0'
expect_red "atlas dependency detected" "${atlas}" 'ariga\.io/atlas'

tern="${TMP_ROOT}/tern"
scaffold_ok "${tern}"
write_lines "${tern}/migrate.go" 'package x' '' 'import _ "github.com/jackc/tern/v2/migrate"'
expect_red "tern migration framework detected (precise path, not 'internal' substring)" "${tern}" 'github\.com/jackc/tern'

dbsql="${TMP_ROOT}/dbsql"
scaffold_ok "${dbsql}"
write_lines "${dbsql}/db.go" 'package x' '' 'import "database/sql"' '' 'var _ *sql.DB'
expect_red "database/sql import detected (pgx-only policy)" "${dbsql}" '"database/sql'

stdlibdrv="${TMP_ROOT}/stdlibdrv"
scaffold_ok "${stdlibdrv}"
write_lines "${stdlibdrv}/db.go" 'package x' '' 'import _ "github.com/jackc/pgx/v5/stdlib"'
expect_red "pgx stdlib driver import detected (pgx-only policy)" "${stdlibdrv}" 'jackc/pgx/v5/stdlib'

sqldbpkg="${TMP_ROOT}/sqldbpkg"
scaffold_ok "${sqldbpkg}"
write_lines "${sqldbpkg}/db.go" 'package x' '' 'import "github.com/park285/shared-go/v2/pkg/db/sqldb"'
expect_red "shared-go sqldb package import detected (pgx-only policy)" "${sqldbpkg}" 'shared-go/v2/pkg/db/sqldb'

dup="${TMP_ROOT}/dup"
scaffold_ok "${dup}"
write_lines "${dup}/scripts/migrations/0001_dup.sql" 'CREATE INDEX IF NOT EXISTS i ON t (id);'
expect_red "duplicate migration number detected" "${dup}" "duplicate migration number"

nonidem="${TMP_ROOT}/nonidem"
scaffold_ok "${nonidem}"
write_lines "${nonidem}/scripts/migrations/0002_nonidem.sql" \
  'CREATE TABLE t2 (id TEXT PRIMARY KEY);'
expect_red "non-idempotent migration detected" "${nonidem}" "idempotency-convention token"

revoke_only="${TMP_ROOT}/revoke-only"
scaffold_ok "${revoke_only}"
write_lines "${revoke_only}/scripts/migrations/0002_revoke.sql" \
  '-- Repeated privilege revocation does not change the result.' \
  'REVOKE EXECUTE ON FUNCTION public.bind_session_thread(text, text, text, text) FROM PUBLIC;' \
  'revoke execute on function public.bind_explicit_session_thread(text, text, text, text) from public;'
expect_green "revoke-only migration is intrinsically idempotent" "${revoke_only}"

revoke_mixed="${TMP_ROOT}/revoke-mixed"
scaffold_ok "${revoke_mixed}"
write_lines "${revoke_mixed}/scripts/migrations/0002_revoke.sql" \
  'REVOKE EXECUTE ON FUNCTION public.bind_session_thread(text, text, text, text) FROM PUBLIC;' \
  'CREATE TABLE t2 (id TEXT PRIMARY KEY);'
expect_red "REVOKE does not exempt mixed non-idempotent DDL" "${revoke_mixed}" "idempotency-convention token"

notvalid="${TMP_ROOT}/notvalid"
scaffold_ok "${notvalid}"
write_lines "${notvalid}/scripts/migrations/0002_notvalid.sql" \
  "ALTER TABLE t ADD CONSTRAINT t_chk CHECK (id <> '') NOT VALID;"
expect_red "bare ADD CONSTRAINT ... NOT VALID no longer counts as idempotency hint (F3)" \
  "${notvalid}" "idempotency-convention token"

setnn="${TMP_ROOT}/setnn"
scaffold_ok "${setnn}"
write_lines "${setnn}/scripts/migrations/0002_setnn.sql" \
  'ALTER TABLE t ADD COLUMN IF NOT EXISTS c TEXT;' \
  'ALTER TABLE t ALTER COLUMN c SET NOT NULL;'
expect_red "unguarded SET NOT NULL detected" "${setnn}" "unguarded SET NOT NULL"

unrelated="${TMP_ROOT}/unrelated"
scaffold_ok "${unrelated}"
write_lines "${unrelated}/scripts/migrations/0002_unrelated.sql" \
  'ALTER TABLE other VALIDATE CONSTRAINT other_chk;' \
  'ALTER TABLE t ALTER COLUMN c SET NOT NULL;'
expect_red "unrelated-table preceding VALIDATE does not guard SET NOT NULL (F1)" \
  "${unrelated}" "unguarded SET NOT NULL"

crossfile="${TMP_ROOT}/crossfile"
scaffold_ok "${crossfile}"
write_lines "${crossfile}/scripts/migrations/0002_validate.sql" \
  'ALTER TABLE t VALIDATE CONSTRAINT t_c_chk;'
write_lines "${crossfile}/scripts/migrations/0003_setnn.sql" \
  'ALTER TABLE t ADD COLUMN IF NOT EXISTS c TEXT;' \
  'ALTER TABLE t ALTER COLUMN c SET NOT NULL;'
expect_red "same-table VALIDATE in an earlier file does not guard SET NOT NULL (F1 same-file rule)" \
  "${crossfile}" "unguarded SET NOT NULL"

guard="${TMP_ROOT}/guard"
scaffold_ok "${guard}"
write_lines "${guard}/scripts/migrations/0002_guard.sql" \
  'ALTER TABLE t VALIDATE CONSTRAINT t_c_chk;' \
  'ALTER TABLE t ALTER COLUMN c SET NOT NULL;'
expect_green "same-file same-table VALIDATE then SET NOT NULL passes" "${guard}"

docomment="${TMP_ROOT}/docomment"
scaffold_ok "${docomment}"
write_lines "${docomment}/scripts/migrations/0002_docomment.sql" \
  'DO $$' \
  'BEGIN' \
  '    -- ALTER TABLE t ALTER COLUMN c SET NOT NULL (주석 토큰은 무시되어야 함)' \
  "    IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname = 'c') THEN" \
  "        RAISE NOTICE 'noop';" \
  '    END IF;' \
  'END $$;'
expect_green "comment tokens inside DO body are masked (F4)" "${docomment}"

dolive="${TMP_ROOT}/dolive"
scaffold_ok "${dolive}"
write_lines "${dolive}/scripts/migrations/0002_dolive.sql" \
  'DO $$' \
  'BEGIN' \
  "    IF NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname = 'c') THEN" \
  '        ALTER TABLE t ALTER COLUMN c SET NOT NULL;' \
  '    END IF;' \
  'END $$;'
expect_red "live unguarded SET NOT NULL inside DO body still detected (F4)" \
  "${dolive}" "unguarded SET NOT NULL"

ddl="${TMP_ROOT}/ddl"
scaffold_ok "${ddl}"
write_lines "${ddl}/internal/x/queries/evil.sql" 'CREATE TABLE evil (id TEXT);'
expect_red "DDL in runtime query asset detected" "${ddl}" "runtime query asset contains DDL"

ddlfunc="${TMP_ROOT}/ddlfunc"
scaffold_ok "${ddlfunc}"
write_lines "${ddlfunc}/internal/x/queries/fn.sql" \
  'CREATE OR REPLACE FUNCTION f() RETURNS void AS $$' \
  'BEGIN' \
  'END' \
  '$$ LANGUAGE plpgsql;'
expect_red "CREATE FUNCTION in runtime query asset detected (F2)" \
  "${ddlfunc}" "runtime query asset contains DDL"

ddlpolicy="${TMP_ROOT}/ddlpolicy"
scaffold_ok "${ddlpolicy}"
write_lines "${ddlpolicy}/internal/x/queries/pol.sql" \
  'CREATE POLICY p ON t USING (true);'
expect_red "CREATE POLICY in runtime query asset detected (F2)" \
  "${ddlpolicy}" "runtime query asset contains DDL"

ddlalteridx="${TMP_ROOT}/ddlalteridx"
scaffold_ok "${ddlalteridx}"
write_lines "${ddlalteridx}/internal/x/queries/idx.sql" \
  'ALTER INDEX i RENAME TO j;'
expect_red "ALTER INDEX in runtime query asset detected (F2)" \
  "${ddlalteridx}" "runtime query asset contains DDL"

ddldo="${TMP_ROOT}/ddldo"
scaffold_ok "${ddldo}"
write_lines "${ddldo}/internal/x/queries/do.sql" \
  'DO $$' \
  'BEGIN' \
  '    CREATE TABLE hidden_ddl (id TEXT);' \
  'END $$;'
expect_red "DO block in runtime query asset detected" \
  "${ddldo}" "runtime query asset contains DDL token: DO"

if (( failures > 0 )); then
  echo "[FAIL] db access policy guard tests failed: ${failures}" >&2
  exit 1
fi

echo "ok: db access policy guard tests passed"
