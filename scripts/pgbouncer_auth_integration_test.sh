#!/usr/bin/env bash
set -euo pipefail
set +x

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
source "${ROOT_DIR}/scripts/ci/lib/ephemeral-postgres.sh"

# 고정 auth DB·role을 검증하므로 외부 서버나 다른 테스트의 클러스터는 재사용하지 않는다.
if [[ -n "${TEST_DATABASE_URL:-}" || -n "${CHATBOTGO_DB_TEST_CONTAINER:-}" ]]; then
  echo 'Run this test without an inherited database target.' >&2
  exit 1
fi
start_ephemeral_postgres \
  "${DB_TEST_IMAGE:-docker.io/library/postgres:18.6-alpine@sha256:77f585114c32fbca283dc835b0596f4e52b51b4c6662d7810b2f4084f60a1873}" \
  chatbotgo-pooler-auth-test chatbot "${DB_TEST_READY_TIMEOUT:-60}"

CHATBOT_DB_PASSWORD="$(openssl rand -hex 32)"
CHATBOT_DB_MIGRATOR_PASSWORD="$(openssl rand -hex 32)"
POSTGRES_EXPORTER_PASSWORD="$(openssl rand -hex 32)"
export CHATBOT_DB_PASSWORD CHATBOT_DB_MIGRATOR_PASSWORD POSTGRES_EXPORTER_PASSWORD

bootstrap() {
  podman exec -i -e CHATBOT_DB_PASSWORD -e CHATBOT_DB_MIGRATOR_PASSWORD \
    -e POSTGRES_EXPORTER_PASSWORD "${DB_TEST_CONTAINER}" sh \
    <"${ROOT_DIR}/scripts/init-db/01-init-chatbot-roles.sh" >/dev/null
}

sql() {
  podman exec -i "${DB_TEST_CONTAINER}" psql -X -qAt -v ON_ERROR_STOP=1 \
    -v VERBOSITY=sqlstate -U postgres -d "$1"
}

assert_sql() {
  local name="$1" database="$2" statement="$3"
  if [[ "$(sql "${database}" <<<"${statement}")" != t ]]; then
    echo "FAIL: ${name}" >&2
    exit 1
  fi
}

reject_bootstrap() {
  if bootstrap 2>/dev/null; then
    echo "FAIL: bootstrap accepted $1" >&2
    exit 1
  fi
}

bootstrap
assert_sql 'admin owns authentication objects' chatbot_auth "SELECT
  (SELECT datdba = 'postgres'::regrole FROM pg_database WHERE datname = current_database())
  AND (SELECT nspowner = 'postgres'::regrole FROM pg_namespace WHERE nspname = 'chatbot_pooler_auth')
  AND (SELECT proowner = 'postgres'::regrole AND prosecdef
    AND proconfig = ARRAY['search_path=pg_catalog, pg_temp']
    FROM pg_proc WHERE oid = 'chatbot_pooler_auth.lookup(text)'::regprocedure)"
assert_sql 'certificate-only role attributes' chatbot_auth "SELECT
  rolcanlogin AND NOT rolsuper AND NOT rolcreatedb AND NOT rolcreaterole AND NOT rolinherit
  AND NOT rolreplication AND NOT rolbypassrls AND rolconnlimit = 1 AND rolpassword IS NULL
  AND NOT EXISTS (SELECT FROM pg_auth_members WHERE member = r.oid OR roleid = r.oid)
  FROM pg_authid r WHERE rolname = 'chatbot_pgbouncer_auth'"
assert_sql 'least privilege' chatbot_auth "SELECT
  has_database_privilege('chatbot_pgbouncer_auth', current_database(), 'CONNECT')
  AND NOT has_database_privilege('chatbot_pgbouncer_auth', current_database(), 'CREATE')
  AND NOT has_database_privilege('chatbot_pgbouncer_auth', current_database(), 'TEMP')
  AND NOT has_schema_privilege('chatbot_pgbouncer_auth', 'public', 'USAGE')
  AND NOT has_schema_privilege('chatbot_pgbouncer_auth', 'chatbot_pooler_auth', 'CREATE')
  AND NOT has_table_privilege('chatbot_pgbouncer_auth', 'pg_authid', 'SELECT')
  AND has_function_privilege('chatbot_pgbouncer_auth', 'chatbot_pooler_auth.lookup(text)', 'EXECUTE')
  AND NOT has_function_privilege('chatbot_runtime', 'chatbot_pooler_auth.lookup(text)', 'EXECUTE')
  AND NOT has_function_privilege('chatbot_migrator', 'chatbot_pooler_auth.lookup(text)', 'EXECUTE')
  AND NOT has_database_privilege('chatbot_runtime', current_database(), 'CONNECT')"
assert_sql 'application privileges preserved' chatbot "SELECT
  (SELECT datdba = 'chatbot_migrator'::regrole FROM pg_database WHERE datname = current_database())
  AND has_database_privilege('chatbot_runtime', current_database(), 'TEMP')
  AND has_schema_privilege('chatbot_runtime', 'public', 'USAGE')"

sql chatbot_auth <<'SQL'
SET ROLE chatbot_pgbouncer_auth;
DO $test$
BEGIN
  IF (SELECT count(*) FROM chatbot_pooler_auth.lookup('chatbot_runtime')) <> 1
    OR EXISTS (SELECT FROM chatbot_pooler_auth.lookup('postgres'))
    OR EXISTS (SELECT FROM chatbot_pooler_auth.lookup('chatbot_migrator'))
    OR EXISTS (SELECT FROM chatbot_pooler_auth.lookup('chatbot_pgbouncer_auth'))
    OR EXISTS (SELECT FROM chatbot_pooler_auth.lookup('chatbot_runtime'' OR true --'))
    OR EXISTS (SELECT FROM chatbot_pooler_auth.lookup(NULL)) THEN
    RAISE EXCEPTION 'lookup allowlist failed';
  END IF;
  BEGIN
    PERFORM rolpassword FROM pg_catalog.pg_authid;
    RAISE EXCEPTION 'direct verifier read allowed';
  EXCEPTION WHEN insufficient_privilege THEN NULL;
  END;
  BEGIN
    CREATE TEMP TABLE forbidden_temp(id int);
    RAISE EXCEPTION 'temporary table creation allowed';
  EXCEPTION WHEN insufficient_privilege THEN NULL;
  END;
  BEGIN
    CREATE TABLE public.forbidden_table(id int);
    RAISE EXCEPTION 'public table creation allowed';
  EXCEPTION WHEN insufficient_privilege THEN NULL;
  END;
  BEGIN
    CREATE TABLE chatbot_pooler_auth.forbidden_table(id int);
    RAISE EXCEPTION 'private schema creation allowed';
  EXCEPTION WHEN insufficient_privilege THEN NULL;
  END;
END
$test$;
RESET ROLE;
CREATE TEMP TABLE pg_authid(rolname text, rolpassword text);
INSERT INTO pg_authid VALUES ('chatbot_runtime', 'shadow');
SET ROLE chatbot_pgbouncer_auth;
DO $test$
BEGIN
  IF NOT EXISTS (SELECT FROM chatbot_pooler_auth.lookup('chatbot_runtime')
    WHERE username = 'chatbot_runtime' AND password LIKE 'SCRAM-SHA-256$%') THEN
    RAISE EXCEPTION 'lookup search_path was shadowed';
  END IF;
END
$test$;
SQL

assert_current_verifier() {
  assert_sql 'current verifier lookup' chatbot_auth "SELECT
    (SELECT password FROM chatbot_pooler_auth.lookup('chatbot_runtime')) =
    (SELECT rolpassword FROM pg_authid WHERE rolname = 'chatbot_runtime')"
}
assert_current_verifier
previous_verifier="$(sql chatbot_auth <<<"SELECT md5(password) FROM chatbot_pooler_auth.lookup('chatbot_runtime')")"
bootstrap
assert_current_verifier
if [[ "$(sql chatbot_auth <<<"SELECT md5(password) FROM chatbot_pooler_auth.lookup('chatbot_runtime')")" == "${previous_verifier}" ]]; then
  echo 'FAIL: same-password bootstrap did not refresh the SCRAM verifier' >&2
  exit 1
fi
CHATBOT_DB_PASSWORD="$(openssl rand -hex 32)"
bootstrap
assert_current_verifier

for attributes in 'NOLOGIN' "VALID UNTIL '-infinity'" 'SUPERUSER' 'CREATEDB' 'CREATEROLE' 'REPLICATION' 'BYPASSRLS' 'PASSWORD NULL'; do
  sql chatbot <<<"ALTER ROLE chatbot_runtime ${attributes}" >/dev/null
  assert_sql "lookup refuses ${attributes}" chatbot_auth \
    "SELECT NOT EXISTS (SELECT FROM chatbot_pooler_auth.lookup('chatbot_runtime'))"
  sql chatbot <<'SQL'
ALTER ROLE chatbot_runtime LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION NOBYPASSRLS VALID UNTIL 'infinity';
SQL
  bootstrap
 done
sql chatbot <<'SQL'
SET password_encryption = 'md5';
ALTER ROLE chatbot_runtime PASSWORD 'pooler-test-legacy';
SQL
assert_sql 'lookup refuses non-SCRAM verifier' chatbot_auth \
  "SELECT NOT EXISTS (SELECT FROM chatbot_pooler_auth.lookup('chatbot_runtime'))"
bootstrap
sql chatbot <<'SQL'
GRANT pg_read_all_data TO chatbot_runtime;
SQL
assert_sql 'lookup refuses inherited privilege' chatbot_auth \
  "SELECT NOT EXISTS (SELECT FROM chatbot_pooler_auth.lookup('chatbot_runtime'))"
sql chatbot <<'SQL'
REVOKE pg_read_all_data FROM chatbot_runtime;
SQL
assert_current_verifier

sql chatbot_auth <<'SQL'
CREATE TABLE public.unrelated_data(value text);
INSERT INTO public.unrelated_data VALUES ('preserve-me');
SQL
reject_bootstrap 'unrelated auth database data'
assert_sql 'unrelated data retained on rejection' chatbot_auth \
  "SELECT value = 'preserve-me' FROM public.unrelated_data"
sql chatbot_auth <<'SQL'
DROP TABLE public.unrelated_data;
ALTER SCHEMA chatbot_pooler_auth OWNER TO chatbot_migrator;
SQL
reject_bootstrap 'foreign schema owner'
assert_sql 'foreign schema owner retained' chatbot_auth \
  "SELECT nspowner = 'chatbot_migrator'::regrole FROM pg_namespace WHERE nspname = 'chatbot_pooler_auth'"
sql chatbot_auth <<'SQL'
ALTER SCHEMA chatbot_pooler_auth OWNER TO postgres;
GRANT EXECUTE ON FUNCTION chatbot_pooler_auth.lookup(text) TO PUBLIC;
SQL
reject_bootstrap 'public verifier grant'
assert_sql 'unexpected function grant retained' chatbot_auth \
  "SELECT has_function_privilege('chatbot_runtime', 'chatbot_pooler_auth.lookup(text)', 'EXECUTE')"
sql chatbot_auth <<'SQL'
REVOKE EXECUTE ON FUNCTION chatbot_pooler_auth.lookup(text) FROM PUBLIC;
ALTER FUNCTION chatbot_pooler_auth.lookup(text) OWNER TO chatbot_migrator;
SQL
reject_bootstrap 'foreign function owner'
sql chatbot_auth <<'SQL'
ALTER FUNCTION chatbot_pooler_auth.lookup(text) OWNER TO postgres;
GRANT TEMP ON DATABASE chatbot_auth TO chatbot_pgbouncer_auth;
SQL
reject_bootstrap 'extra auth database privilege'
assert_sql 'extra privilege retained on rejection' chatbot_auth \
  "SELECT has_database_privilege('chatbot_pgbouncer_auth', current_database(), 'TEMP')"
sql chatbot_auth <<'SQL'
REVOKE TEMP ON DATABASE chatbot_auth FROM chatbot_pgbouncer_auth;
ALTER DATABASE chatbot_auth OWNER TO chatbot_migrator;
SQL
reject_bootstrap 'foreign database owner'
sql chatbot <<'SQL'
ALTER DATABASE chatbot_auth OWNER TO postgres;
GRANT pg_read_all_data TO chatbot_pgbouncer_auth;
SQL
reject_bootstrap 'auth role membership'
sql chatbot <<'SQL'
REVOKE pg_read_all_data FROM chatbot_pgbouncer_auth;
GRANT CONNECT ON DATABASE chatbot TO chatbot_pgbouncer_auth;
SQL
reject_bootstrap 'auth role grant in application database'
sql chatbot <<'SQL'
REVOKE CONNECT ON DATABASE chatbot FROM chatbot_pgbouncer_auth;
SQL
bootstrap

# 알 수 없는 동일 이름 DB는 비어 있어도 소유권 표식 없이 인수하지 않는다.
sql postgres <<'SQL'
DROP DATABASE chatbot_auth;
CREATE DATABASE chatbot_auth;
SQL
reject_bootstrap 'unrecognized preexisting authentication database'
assert_sql 'unrecognized database left unchanged' postgres \
  "SELECT shobj_description(oid, 'pg_database') IS NULL FROM pg_database WHERE datname = 'chatbot_auth'"
echo 'PASS: disposable PgBouncer auth bootstrap, ownership, verifier and least-privilege checks'
