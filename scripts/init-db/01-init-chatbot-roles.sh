#!/bin/sh
set -eu
set +x

# 서버의 느린 쿼리·오류 로깅과 psql 시작·출력 설정에 자격 증명 SQL이 노출되지 않도록 한다.
PGOPTIONS="${PGOPTIONS:+$PGOPTIONS }-c log_statement=none -c log_min_duration_statement=-1 \
-c log_min_duration_sample=-1 -c log_transaction_sample_rate=0 \
-c log_min_error_statement=panic -c log_min_messages=panic \
-c log_parameter_max_length=0 -c log_parameter_max_length_on_error=0 \
-c debug_print_parse=off -c debug_print_rewritten=off -c debug_print_plan=off \
-c auto_explain.log_min_duration=-1 -c pg_stat_statements.track=none \
-c track_activities=off -c password_encryption=scram-sha-256 -c client_encoding=UTF8"
export PGOPTIONS
export PGAPPNAME=chatbotgo-role-bootstrap

CHATBOT_DB_NAME="${POSTGRES_DB:-chatbot}"
CHATBOT_DB_USER="${CHATBOT_DB_USER:-chatbot_runtime}"
CHATBOT_DB_MIGRATOR_USER="${CHATBOT_DB_MIGRATOR_USER:-chatbot_migrator}"
CHATBOT_EXPORTER_USER="${CHATBOT_EXPORTER_USER:-postgres_exporter}"

if [ -z "${CHATBOT_DB_PASSWORD:-}" ]; then
  echo "CHATBOT_DB_PASSWORD is empty. The runtime role cannot be created." >&2
  exit 1
fi
if [ -z "${CHATBOT_DB_MIGRATOR_PASSWORD:-}" ]; then
  echo "CHATBOT_DB_MIGRATOR_PASSWORD is empty. The migration role cannot be created." >&2
  exit 1
fi
if [ -z "${POSTGRES_EXPORTER_PASSWORD:-}" ]; then
  echo "POSTGRES_EXPORTER_PASSWORD is empty. The exporter role cannot be created." >&2
  exit 1
fi
export CHATBOT_DB_PASSWORD CHATBOT_DB_MIGRATOR_PASSWORD POSTGRES_EXPORTER_PASSWORD

# 앱 DB의 기존 PUBLIC 권한은 건드리지 않고 인증 조회만 별도 DB에 격리한다.
psql -X -v ON_ERROR_STOP=1 -v ECHO=none -v ECHO_HIDDEN=off -v VERBOSITY=sqlstate \
  --username "${POSTGRES_USER}" --dbname postgres <<'EOSQL'
SELECT EXISTS (SELECT FROM pg_database WHERE datname = 'chatbot_auth') AS auth_exists \gset
DO $policy$
DECLARE
  owner_id oid := (SELECT oid FROM pg_roles WHERE rolname = current_user AND rolsuper);
  auth_id oid := (SELECT oid FROM pg_roles WHERE rolname = 'chatbot_pgbouncer_auth');
  db_id oid := (SELECT oid FROM pg_database WHERE datname = 'chatbot_auth');
BEGIN
  IF owner_id IS NULL THEN
    RAISE EXCEPTION 'pooler auth bootstrap requires the privileged owner';
  END IF;
  IF db_id IS NOT NULL AND EXISTS (
    SELECT FROM pg_database d WHERE d.oid = db_id AND (
      d.datdba <> owner_id OR d.datistemplate OR NOT d.datallowconn
      OR shobj_description(d.oid, 'pg_database') IS DISTINCT FROM 'chatbotgo-pooler-auth-v1'
      OR EXISTS (
        SELECT FROM aclexplode(coalesce(d.datacl, acldefault('d', d.datdba))) a
        WHERE a.grantor <> owner_id OR
          (a.grantee <> owner_id AND
            (a.grantee IS DISTINCT FROM auth_id OR a.privilege_type <> 'CONNECT' OR a.is_grantable))
      )
    )
  ) THEN
    RAISE EXCEPTION 'unrecognized auth database owner, state or grants';
  END IF;
  IF auth_id IS NOT NULL AND (
    EXISTS (SELECT FROM pg_authid WHERE oid = auth_id AND (
      NOT rolcanlogin OR rolsuper OR rolcreatedb OR rolcreaterole OR rolinherit
      OR rolreplication OR rolbypassrls OR rolconnlimit <> 1 OR rolpassword IS NOT NULL
      OR rolvaliduntil IS NOT NULL))
    OR EXISTS (SELECT FROM pg_auth_members WHERE member = auth_id OR roleid = auth_id)
    OR EXISTS (SELECT FROM pg_db_role_setting WHERE setrole = auth_id)
    OR EXISTS (
      SELECT FROM pg_shdepend WHERE refclassid = 'pg_authid'::regclass AND refobjid = auth_id
      AND NOT (
        db_id IS NOT NULL AND deptype = 'a' AND (
          (dbid = 0 AND classid = 'pg_database'::regclass AND objid = db_id)
          OR (dbid = db_id AND classid IN ('pg_namespace'::regclass, 'pg_proc'::regclass))
        )
      )
    )
  ) THEN
    RAISE EXCEPTION 'unrecognized pooler auth role attributes, memberships or grants';
  END IF;
END
$policy$;
SELECT 'CREATE ROLE chatbot_pgbouncer_auth LOGIN PASSWORD NULL NOSUPERUSER NOCREATEDB NOCREATEROLE NOINHERIT NOREPLICATION NOBYPASSRLS CONNECTION LIMIT 1'
WHERE NOT EXISTS (SELECT FROM pg_roles WHERE rolname = 'chatbot_pgbouncer_auth') \gexec
\if :auth_exists
\else
CREATE DATABASE chatbot_auth TEMPLATE template0 ALLOW_CONNECTIONS false;
REVOKE ALL ON DATABASE chatbot_auth FROM PUBLIC;
COMMENT ON DATABASE chatbot_auth IS 'chatbotgo-pooler-auth-v1';
ALTER DATABASE chatbot_auth ALLOW_CONNECTIONS true;
\endif
\connect chatbot_auth
BEGIN;
SELECT set_config('chatbotgo.auth_existing', :'auth_exists', true) \gset
DO $policy$
DECLARE
  owner_id oid := (SELECT oid FROM pg_roles WHERE rolname = current_user);
  auth_id oid := (SELECT oid FROM pg_roles WHERE rolname = 'chatbot_pgbouncer_auth');
  existing boolean := current_setting('chatbotgo.auth_existing')::boolean;
BEGIN
  IF EXISTS (
    SELECT FROM pg_namespace n
    WHERE n.nspname !~ '^pg_' AND n.nspname <> 'information_schema'
    AND (
      n.nspname NOT IN ('public', 'chatbot_pooler_auth')
      OR (n.nspowner <> owner_id AND (existing OR n.nspname <> 'public'
        OR n.nspowner <> 'pg_database_owner'::regrole))
      OR (existing AND EXISTS (
        SELECT FROM aclexplode(coalesce(n.nspacl, acldefault('n', n.nspowner))) a
        WHERE a.grantor <> owner_id OR
          (a.grantee <> owner_id AND (n.nspname <> 'chatbot_pooler_auth'
            OR a.grantee <> auth_id OR a.privilege_type <> 'USAGE' OR a.is_grantable))
      ))
    )
  ) OR EXISTS (
    SELECT FROM pg_proc p JOIN pg_namespace n ON n.oid = p.pronamespace
    WHERE n.nspname !~ '^pg_' AND n.nspname <> 'information_schema'
    AND (
      n.nspname <> 'chatbot_pooler_auth' OR p.proname <> 'lookup'
      OR p.proargtypes <> '25'::oidvector OR p.proowner <> owner_id
      OR NOT p.prosecdef OR NOT p.proretset OR p.prorettype <> 'record'::regtype
      OR p.proconfig IS DISTINCT FROM ARRAY['search_path=pg_catalog, pg_temp']
      OR EXISTS (
        SELECT FROM aclexplode(coalesce(p.proacl, acldefault('f', p.proowner))) a
        WHERE a.grantor <> owner_id OR
          (a.grantee <> owner_id AND
            (a.grantee <> auth_id OR a.privilege_type <> 'EXECUTE' OR a.is_grantable))
      )
    )
  ) OR EXISTS (
    SELECT FROM pg_class c JOIN pg_namespace n ON n.oid = c.relnamespace
    WHERE n.nspname !~ '^pg_' AND n.nspname <> 'information_schema'
  ) OR EXISTS (
    SELECT FROM pg_type t JOIN pg_namespace n ON n.oid = t.typnamespace
    WHERE n.nspname !~ '^pg_' AND n.nspname <> 'information_schema'
  ) OR EXISTS (
    SELECT FROM pg_extension WHERE extname <> 'plpgsql' OR extowner <> owner_id
  ) OR EXISTS (SELECT FROM pg_default_acl)
    OR EXISTS (SELECT FROM pg_foreign_server)
    OR EXISTS (SELECT FROM pg_foreign_data_wrapper)
    OR EXISTS (SELECT FROM pg_event_trigger)
    OR EXISTS (SELECT FROM pg_language WHERE lanname NOT IN ('internal', 'c', 'sql', 'plpgsql'))
    OR EXISTS (SELECT FROM pg_transform)
    OR EXISTS (SELECT FROM pg_publication)
    OR EXISTS (SELECT FROM pg_subscription WHERE subdbid = (SELECT oid FROM pg_database WHERE datname = current_database()))
    OR EXISTS (SELECT FROM pg_largeobject_metadata)
    OR EXISTS (SELECT FROM pg_db_role_setting WHERE setdatabase = (SELECT oid FROM pg_database WHERE datname = current_database()))
  THEN
    RAISE EXCEPTION 'unrecognized auth database contents, owners or grants';
  END IF;
  IF EXISTS (
    SELECT FROM pg_depend d JOIN pg_namespace n ON d.refobjid = n.oid
    WHERE d.refclassid = 'pg_namespace'::regclass
      AND n.nspname !~ '^pg_' AND n.nspname <> 'information_schema'
      AND NOT (d.classid = 'pg_proc'::regclass AND d.objid =
        coalesce(to_regprocedure('chatbot_pooler_auth.lookup(text)')::oid, 0))
  ) THEN
    RAISE EXCEPTION 'unrecognized auth database schema objects';
  END IF;
END
$policy$;
REVOKE ALL ON DATABASE chatbot_auth FROM PUBLIC;
GRANT CONNECT ON DATABASE chatbot_auth TO chatbot_pgbouncer_auth;
ALTER SCHEMA public OWNER TO CURRENT_USER;
REVOKE ALL ON SCHEMA public FROM PUBLIC;
CREATE SCHEMA IF NOT EXISTS chatbot_pooler_auth AUTHORIZATION CURRENT_USER;
REVOKE ALL ON SCHEMA chatbot_pooler_auth FROM PUBLIC;
GRANT USAGE ON SCHEMA chatbot_pooler_auth TO chatbot_pgbouncer_auth;
CREATE OR REPLACE FUNCTION chatbot_pooler_auth.lookup(requested_user text)
RETURNS TABLE(username text, password text)
LANGUAGE sql STABLE SECURITY DEFINER
SET search_path = pg_catalog, pg_temp
AS $lookup$
  SELECT r.rolname::text, r.rolpassword::text
  FROM pg_catalog.pg_authid r
  WHERE requested_user = 'chatbot_runtime' AND r.rolname = 'chatbot_runtime'
    AND r.rolcanlogin AND NOT r.rolsuper AND NOT r.rolcreatedb AND NOT r.rolcreaterole
    AND NOT r.rolreplication AND NOT r.rolbypassrls
    AND (r.rolvaliduntil IS NULL OR r.rolvaliduntil > pg_catalog.statement_timestamp())
    AND r.rolpassword ~ '^SCRAM-SHA-256\$[1-9][0-9]*:[A-Za-z0-9+/]+={0,2}\$[A-Za-z0-9+/]{43}=:[A-Za-z0-9+/]{43}=$'
    AND NOT EXISTS (SELECT FROM pg_catalog.pg_auth_members m WHERE m.member = r.oid)
$lookup$;
REVOKE ALL ON FUNCTION chatbot_pooler_auth.lookup(text) FROM PUBLIC;
GRANT EXECUTE ON FUNCTION chatbot_pooler_auth.lookup(text) TO chatbot_pgbouncer_auth;
COMMIT;
EOSQL

psql -X -v ON_ERROR_STOP=1 -v ECHO=none -v ECHO_HIDDEN=off -v VERBOSITY=sqlstate \
  --username "${POSTGRES_USER}" \
  --dbname "postgres" \
  --set=chatbot_db="${CHATBOT_DB_NAME}" \
  --set=chatbot_user="${CHATBOT_DB_USER}" \
  --set=chatbot_migrator_user="${CHATBOT_DB_MIGRATOR_USER}" \
  --set=exporter_user="${CHATBOT_EXPORTER_USER}" <<'EOSQL'
\getenv chatbot_user_password CHATBOT_DB_PASSWORD
\getenv chatbot_migrator_password CHATBOT_DB_MIGRATOR_PASSWORD
\getenv exporter_user_password POSTGRES_EXPORTER_PASSWORD

SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'chatbot_user', :'chatbot_user_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'chatbot_user') \gexec

SELECT format(
  'ALTER ROLE %I WITH LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION INHERIT PASSWORD %L',
  :'chatbot_user', :'chatbot_user_password'
) \gexec

SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'chatbot_migrator_user', :'chatbot_migrator_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'chatbot_migrator_user') \gexec

SELECT format(
  'ALTER ROLE %I WITH LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION INHERIT PASSWORD %L',
  :'chatbot_migrator_user', :'chatbot_migrator_password'
) \gexec

SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'exporter_user', :'exporter_user_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'exporter_user') \gexec

SELECT format(
  'ALTER ROLE %I WITH LOGIN NOSUPERUSER NOCREATEDB NOCREATEROLE NOREPLICATION INHERIT PASSWORD %L',
  :'exporter_user', :'exporter_user_password'
) \gexec

SELECT format('GRANT pg_monitor TO %I', :'exporter_user') \gexec

-- 런타임 role에는 DDL 소유권을 주지 않고 migration role만 database owner로 둔다.
SELECT format('ALTER DATABASE %I OWNER TO %I', :'chatbot_db', :'chatbot_migrator_user') \gexec
EOSQL

psql -X -v ON_ERROR_STOP=1 -v ECHO=none -v ECHO_HIDDEN=off -v VERBOSITY=sqlstate \
  --username "${POSTGRES_USER}" \
  --dbname "${CHATBOT_DB_NAME}" \
  --set=chatbot_user="${CHATBOT_DB_USER}" \
  --set=chatbot_migrator_user="${CHATBOT_DB_MIGRATOR_USER}" <<'EOSQL'
SELECT format('REASSIGN OWNED BY %I TO %I', :'chatbot_user', :'chatbot_migrator_user') \gexec
SELECT format('ALTER SCHEMA public OWNER TO %I', :'chatbot_migrator_user') \gexec
REVOKE CREATE ON SCHEMA public FROM PUBLIC;
SELECT format('REVOKE CREATE ON SCHEMA public FROM %I', :'chatbot_user') \gexec
SELECT format('REVOKE CREATE ON DATABASE %I FROM %I', current_database(), :'chatbot_user') \gexec

-- 기존 membership/PUBLIC 권한은 임의로 회수하지 않고, 남은 DDL 권한이 있으면 배포를 거부한다.
SELECT set_config('chatbotgo.runtime_role', :'chatbot_user', false);
SELECT set_config('chatbotgo.migrator_role', :'chatbot_migrator_user', false);
DO $policy$
BEGIN
  IF has_database_privilege(current_setting('chatbotgo.runtime_role'), current_database(), 'CREATE')
    OR has_schema_privilege(current_setting('chatbotgo.runtime_role'), 'public', 'CREATE')
    OR pg_has_role(current_setting('chatbotgo.runtime_role'), current_setting('chatbotgo.migrator_role'), 'SET') THEN
    RAISE EXCEPTION 'runtime role retains CREATE or migrator SET ROLE authority; review inherited or PUBLIC grants';
  END IF;
END
$policy$;

SELECT format('GRANT CONNECT ON DATABASE %I TO %I', current_database(), :'chatbot_user') \gexec
SELECT format('GRANT USAGE ON SCHEMA public TO %I', :'chatbot_user') \gexec
SELECT format('GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA public TO %I', :'chatbot_user') \gexec
SELECT format('GRANT USAGE, SELECT, UPDATE ON ALL SEQUENCES IN SCHEMA public TO %I', :'chatbot_user') \gexec
SELECT format('GRANT EXECUTE ON ALL FUNCTIONS IN SCHEMA public TO %I', :'chatbot_user') \gexec
SELECT format('ALTER DEFAULT PRIVILEGES FOR ROLE %I IN SCHEMA public GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO %I', :'chatbot_migrator_user', :'chatbot_user') \gexec
SELECT format('ALTER DEFAULT PRIVILEGES FOR ROLE %I IN SCHEMA public GRANT USAGE, SELECT, UPDATE ON SEQUENCES TO %I', :'chatbot_migrator_user', :'chatbot_user') \gexec
SELECT format('ALTER DEFAULT PRIVILEGES FOR ROLE %I IN SCHEMA public GRANT EXECUTE ON FUNCTIONS TO %I', :'chatbot_migrator_user', :'chatbot_user') \gexec
EOSQL
