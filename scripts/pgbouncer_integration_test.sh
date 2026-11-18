#!/usr/bin/env bash
set -euo pipefail
set +x
umask 077

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
if [[ -n "${CONTAINER_HOST:-}${CONTAINER_CONNECTION:-}${TEST_DATABASE_URL:-}${CHATBOTGO_DB_TEST_CONTAINER:-}" ]] ||
  [[ "$(podman --remote=false info --format '{{.Host.Security.Rootless}}')" != true ]]; then
  echo 'Refusing non-local/non-rootless Podman or an externally supplied database.' >&2
  exit 1
fi
pool_image="${PGBOUNCER_TEST_IMAGE:?set PGBOUNCER_TEST_IMAGE to the locally built native test image}"
pg_image="${DB_TEST_IMAGE:-docker.io/library/postgres:18.6-alpine@sha256:77f585114c32fbca283dc835b0596f4e52b51b4c6662d7810b2f4084f60a1873}"
case "$(uname -m)" in
  x86_64) architecture=amd64 ;;
  aarch64) architecture=arm64 ;;
  *) echo 'Unsupported native test architecture.' >&2; exit 1 ;;
esac
for image in "$pool_image" "$pg_image"; do
  if [[ "$(podman --remote=false image inspect --format '{{.Os}}/{{.Architecture}}' "$image")" != "linux/$architecture" ]]; then
    echo 'Required local image is absent or has the wrong native architecture; no pull is performed.' >&2
    exit 1
  fi
done
# 독립 fixture는 revision=unknown도 허용한다. 운영 bind_verified_pgbouncer_candidate는 호출·변경하지 않는다.
if [[ "$(podman --remote=false image inspect --format '{{index .Labels "org.opencontainers.image.version"}}' "$pool_image")" != 1.26.1-guc1 ]] ||
  [[ "$(podman --remote=false image inspect --format '{{index .Labels "org.opencontainers.image.title"}}' "$pool_image")" != iris-stack-pgbouncer ]] ||
  [[ "$(podman --remote=false image inspect --format '{{index .Labels "org.opencontainers.image.source"}}' "$pool_image")" != https://github.com/park285/hololive-bot ]]; then
  echo 'Native shared PgBouncer test image identity mismatch.' >&2
  exit 1
fi
pool_image="$(podman --remote=false image inspect --format '{{.Id}}' "$pool_image")"
pg_image="$(podman --remote=false image inspect --format '{{.Id}}' "$pg_image")"
fixture="$(mktemp -d -t chatbotgo-pgbouncer.XXXXXXXX)"
diagnostics="$(mktemp -d -t chatbotgo-pgbouncer-diagnostics.XXXXXXXX)"
id="chat-pgb-${fixture##*.}"
network="${id}-network"
server="${id}-postgres"
pooler="${id}-pooler"
socket="${id}-socket"
containers=()
network_created=false
socket_created=false
drain_pid=''
phase=prepare
cleanup() {
  local status=$? container
  trap - EXIT INT TERM
  set +e
  if (( status != 0 )); then
    printf 'Failed phase: %s\n' "$phase" >>"$diagnostics/result.log"
    for container in "${containers[@]}"; do
      podman --remote=false inspect --format '{{.Name}} status={{.State.Status}} exit={{.State.ExitCode}}' "$container" \
        >>"$diagnostics/result.log" 2>/dev/null
    done
  fi
  for container in "${containers[@]}"; do
    if ! podman --remote=false rm -f --ignore --time 1 "$container" >/dev/null 2>&1; then
      printf 'Container cleanup failed: %s\n' "$container" >>"$diagnostics/result.log"
      status=1
    fi
  done
  if [[ -n "$drain_pid" ]]; then wait "$drain_pid" 2>/dev/null; fi
  if [[ "$socket_created" == true ]] && ! podman --remote=false volume rm -f "$socket" >/dev/null 2>&1; then
    printf 'Socket volume cleanup failed: %s\n' "$socket" >>"$diagnostics/result.log"
    status=1
  fi
  if [[ "$network_created" == true ]] && ! podman --remote=false network rm "$network" >/dev/null 2>&1; then
    printf 'Network cleanup failed: %s\n' "$network" >>"$diagnostics/result.log"
    status=1
  fi
  # 하위 UID 소유 키까지 회수하되 이 호출이 만든 디렉터리 외에는 건드리지 않는다.
  if ! podman --remote=false unshare rm -rf -- "$fixture"; then
    printf 'Private fixture cleanup failed: %s\n' "$fixture" >>"$diagnostics/result.log"
    status=1
  fi
  if (( status == 0 )); then
    rm -rf -- "$diagnostics"
  else
    printf 'Non-secret failure diagnostics: %s\n' "$diagnostics" >&2
  fi
  exit "$status"
}
trap cleanup EXIT
trap 'exit 130' INT
trap 'exit 143' TERM
(
  cd "$ROOT_DIR"
  GOWORK=off GOPROXY=off GOSUMDB=off GOTOOLCHAIN=local CGO_ENABLED=0 \
    go build -mod=readonly -o "$fixture/probe" ./scripts/fixtures/pgbouncer
)
"$fixture/probe" prepare "$fixture"
chmod 0755 "$fixture/pg-tls" "$fixture/pooler-tls"
chmod 0644 "$fixture/ca.crt" "$fixture/pg-tls/server.crt" "$fixture/pooler-tls/server.crt" "$fixture/pooler-tls/backend-client.crt"

phase=network-boundary
: >"$fixture/subnets"
podman --remote=false network ls --format '{{.Name}}' >"$fixture/networks"
while IFS= read -r existing; do
  [[ -n "$existing" ]] || continue
  podman --remote=false network inspect "$existing" | jq -r '.[].subnets[].subnet' >>"$fixture/subnets"
done <"$fixture/networks"
ip -o -4 route show table all | awk '
  {
    prefix = ($1 == "local" || $1 == "broadcast" || $1 == "unreachable" || $1 == "blackhole") ? $2 : $1
    if (prefix ~ /^[0-9]+\.[0-9]+\.[0-9]+\.[0-9]+$/) prefix = prefix "/32"
    if (prefix ~ /^[0-9]+\.[0-9]+\.[0-9]+\.[0-9]+\/[0-9]+$/ && prefix != "0.0.0.0/0") print prefix
  }' >>"$fixture/subnets"
"$fixture/probe" network-check <"$fixture/subnets" 2>&1 | tee -a "$diagnostics/result.log"
# 실제 정책의 고정 source 주소를 사용하며 충돌 시 subnet/HBA 우회 없이 종료한다.
podman --remote=false network create --internal --subnet 172.24.0.0/16 "$network" >/dev/null
network_created=true
podman --remote=false volume create --driver local --opt type=tmpfs --opt device=tmpfs --opt o=size=16m,mode=3775 "$socket" >/dev/null
socket_created=true

CHATBOTGO_STATE_DIR="$fixture/state"
CHATBOTGO_BOT_ENV_FILE="$fixture/bot.env"
printf 'DATABASE_MAX_OPEN_CONNS=8\nDATABASE_QUOTA_MAX_OPEN_CONNS=4\n' >"$CHATBOTGO_BOT_ENV_FILE"
source "$ROOT_DIR/scripts/lib/chatbotgo-runtime-env.sh"
source "$ROOT_DIR/scripts/lib/chatbotgo-pgbouncer.sh"
render_chatbotgo_pgbouncer_config
printf '%s\n' "$CHATBOTGO_PGBOUNCER_CONFIG" >"$fixture/pgbouncer.ini"
chmod 0644 "$fixture/pgbouncer.ini"

phase=postgres-start
containers+=("$server")
podman --remote=false run -d --name "$server" --pull=never --platform="linux/$architecture" --security-opt label=disable \
  --network "$network:ip=172.24.255.253,alias=postgres" --memory=1g --pids-limit=128 \
  --tmpfs /var/lib/postgresql:rw,size=512m \
  --mount "type=volume,src=$socket,dst=/var/run/postgresql" \
  --mount "type=bind,src=$fixture,dst=/fixture,readonly" \
  --mount "type=bind,src=$fixture/ca.crt,dst=/run/chatbotgo/certs/iris-ca.pem,readonly" \
  --mount "type=bind,src=$ROOT_DIR/deploy/postgres/pg_hba.conf,dst=/policy/pg_hba.conf,readonly" \
  -e POSTGRES_USER=postgres -e POSTGRES_DB=chatbot -e POSTGRES_PASSWORD_FILE=/fixture/admin-password \
  -e PGDATA=/var/lib/postgresql/pgdata --entrypoint /bin/sh "$pg_image" -ec '
    cp /fixture/pg-tls/server.crt /var/lib/postgresql/server.crt
    cp /fixture/pg-tls/server.key /var/lib/postgresql/server.key
    cp /fixture/ca.crt /var/lib/postgresql/ca.crt
    chown postgres:postgres /var/lib/postgresql/server.crt /var/lib/postgresql/server.key
    chmod 0600 /var/lib/postgresql/server.key
    chmod 0644 /var/lib/postgresql/server.crt /var/lib/postgresql/ca.crt
    exec docker-entrypoint.sh postgres -c ssl=on -c ssl_cert_file=/var/lib/postgresql/server.crt \
      -c ssl_key_file=/var/lib/postgresql/server.key -c ssl_ca_file=/var/lib/postgresql/ca.crt \
      -c hba_file=/policy/pg_hba.conf -c max_connections=40 -c shared_preload_libraries=pg_stat_statements \
      -c log_statement=none -c log_min_error_statement=panic -c log_parameter_max_length_on_error=0
  ' >/dev/null
ready=false
for _ in {1..60}; do
  if podman --remote=false exec "$server" pg_isready -U postgres -d chatbot >/dev/null 2>&1; then ready=true; break; fi
  sleep 1
done
[[ "$ready" == true ]] || { echo 'Disposable PostgreSQL startup failed.' >&2; exit 1; }
bootstrap() {
  podman --remote=false exec -i --env-file "$fixture/$1.env" "$server" sh \
    <"$ROOT_DIR/scripts/init-db/01-init-chatbot-roles.sh" >"$fixture/bootstrap.log" 2>&1 || {
      echo 'Actual role bootstrap failed; raw secret-bearing SQL output is not retained.' >&2; return 1;
    }
}
phase=initial-bootstrap
bootstrap initial
podman --remote=false exec "$server" psql -X -q -v ON_ERROR_STOP=1 -U postgres -d chatbot \
  -c 'CREATE EXTENSION pg_stat_statements' \
  -c "ALTER DATABASE chatbot SET idle_in_transaction_session_timeout = '5min'" >/dev/null

run_client() {
  local name="$1" address="$2" mode="$3"
  local client_network="$network:ip=$address"
  if [[ "$mode" == auth ]]; then client_network="container:$pooler"; fi
  podman --remote=false run --rm --name "$name" --pull=never --platform="linux/$architecture" \
    --security-opt label=disable --security-opt no-new-privileges --stop-signal=SIGTERM \
    --network "$client_network" --read-only --memory=256m --pids-limit=64 \
    --mount "type=bind,src=$fixture,dst=/fixture" \
    --mount "type=volume,src=$socket,dst=/var/run/postgresql" \
    --entrypoint /fixture/probe "$pg_image" "$mode"
}
client_number=0
client() {
  local name="${id}-client-$((++client_number))"
  containers+=("$name")
  run_client "$name" "$1" "$2" 2>&1 | tee -a "$diagnostics/result.log"
}
podman --remote=false unshare chown 10001:10001 "$fixture/pooler-tls/server.key" "$fixture/pooler-tls/backend-client.key"

start_pooler() {
  podman --remote=false run -d --name "$pooler" --pull=never --platform="linux/$architecture" --security-opt label=disable \
    --network "$network:ip=172.24.255.254,alias=chatbotgo-pgbouncer" \
    --read-only --read-only-tmpfs=false --tmpfs /tmp:rw,size=16m,mode=1777,noexec,nosuid,nodev \
    --cap-drop=all --security-opt no-new-privileges --memory=128m --pids-limit=64 --ulimit nofile=1024:1024 \
    --mount "type=bind,src=$fixture/pgbouncer.ini,dst=/etc/pgbouncer/pgbouncer.ini,readonly" \
    --mount "type=bind,src=$ROOT_DIR/deploy/pgbouncer/pg_hba.conf,dst=/etc/pgbouncer/pg_hba.conf,readonly" \
    --mount "type=bind,src=$ROOT_DIR/deploy/pgbouncer/stats-users.txt,dst=/etc/pgbouncer/stats-users.txt,readonly" \
    --mount "type=bind,src=$fixture/pooler-tls,dst=/run/chatbotgo/pgbouncer,readonly" \
    --mount "type=bind,src=$fixture/ca.crt,dst=/run/chatbotgo/certs/iris-ca.pem,readonly" \
    "$pool_image" >/dev/null
  local healthy=false
  for _ in {1..30}; do
    if podman --remote=false exec "$pooler" /usr/local/bin/pgbouncer-startup-health chatbotgo-pgbouncer postgres >"$fixture/health.log" 2>&1; then healthy=true; break; fi
    sleep 1
  done
  [[ "$healthy" == true ]] || { cat "$fixture/health.log" >&2; echo 'Native PgBouncer startup health failed.' >&2; return 1; }
}
runtime_check() {
  podman --remote=false exec -i --env-file "$fixture/$1.env" "$server" sh \
    <"$ROOT_DIR/deploy/postgres/chatbotgo-postgres-runtime-check.sh" >"$fixture/runtime-check.log" 2>&1 || {
      tee -a "$diagnostics/result.log" <"$fixture/runtime-check.log" >&2
      if ! podman --remote=false exec "$server" ip neigh show 172.24.255.254 >>"$diagnostics/result.log" 2>&1; then
        echo 'Client neighbor diagnostic unavailable.' >>"$diagnostics/result.log"
      fi
      if ! podman --remote=false inspect --format 'pooler_mac={{range .NetworkSettings.Networks}}{{.MacAddress}}{{end}}' "$pooler" >>"$diagnostics/result.log" 2>&1; then
        echo 'Pooler interface diagnostic unavailable.' >>"$diagnostics/result.log"
      fi
      if ! podman --remote=false exec "$server" getent hosts chatbotgo-pgbouncer >>"$diagnostics/result.log" 2>&1; then
        echo 'Pooler DNS diagnostic unavailable.' >>"$diagnostics/result.log"
      fi
      echo 'Actual pooled verify-full runtime-check failed.' >&2; return 1;
    }
  echo 'PASS actual pooled runtime-check' | tee -a "$diagnostics/result.log"
}
check_startup_dns_readiness() {
  local pooler_pid
  pooler_pid="$(podman --remote=false inspect --format '{{.State.Pid}}' "$pooler")"
  [[ "$pooler_pid" =~ ^[1-9][0-9]*$ ]] || { echo 'Pooler network namespace is unavailable.' >&2; return 1; }
  # fixture의 pooler netns만 막으므로 실패 시에도 container 정리가 이 규칙을 회수한다.
  podman --remote=false unshare nsenter -t "$pooler_pid" -n nft -f - <<'NFT'
table inet pgbouncer_startup_dns_test {
  chain output {
    type filter hook output priority -300; policy accept;
    udp dport 53 reject
    tcp dport 53 reject with tcp reset
  }
}
NFT
  podman --remote=false exec "$pooler" psql -X -w -h /tmp -p 6432 -U pgbouncer -d pgbouncer -Atc 'SHOW VERSION' >/dev/null
  if podman --remote=false exec "$pooler" /usr/local/bin/pgbouncer-startup-health chatbotgo-pgbouncer postgres >"$fixture/dns-health.log" 2>&1; then
    echo 'Startup health accepted an unavailable DNS path.' >&2; return 1
  fi
  podman --remote=false unshare nsenter -t "$pooler_pid" -n nft delete table inet pgbouncer_startup_dns_test
  podman --remote=false exec "$pooler" /usr/local/bin/pgbouncer-startup-health chatbotgo-pgbouncer postgres >/dev/null
  echo 'PASS startup health rejects unavailable DNS while peer liveness remains ready' | tee -a "$diagnostics/result.log"
}
containers+=("$pooler")
phase=pooler-start
start_pooler
phase=dns-startup-readiness
check_startup_dns_readiness
phase=certificate-boundaries
client 172.24.255.254 auth
client 172.24.10.11 wrong-source
phase=pooled-runtime-check
runtime_check initial
phase=frontend-boundaries
client 172.24.10.10 identity
phase=prepared-timeouts-control
client 172.24.10.10 behavior

redeploy() {
  local generation="$1" name="${id}-drain-$1"
  phase="drain-$generation"
  rm -f "$fixture/frontend-ready" "$fixture/frontend-drained" "$fixture/drain"
  containers+=("$name")
  run_client "$name" 172.24.10.12 drain >"$diagnostics/drain-$generation.log" 2>&1 &
  drain_pid=$!
  local ready=false
  for _ in {1..100}; do
    if [[ -f "$fixture/frontend-ready" ]]; then ready=true; break; fi
    sleep 0.1
  done
  [[ "$ready" == true ]] || { echo 'Existing frontend did not become ready for drain.' >&2; return 1; }
  touch "$fixture/drain"
  wait "$drain_pid"
  drain_pid=''
  [[ -f "$fixture/frontend-drained" ]] || { echo 'Frontend was not closed before pooler stop.' >&2; return 1; }
  podman --remote=false stop --time 5 "$pooler" >/dev/null
  podman --remote=false rm "$pooler" >/dev/null
  phase="bootstrap-$generation"
  bootstrap "$generation"
  phase="restart-$generation"
  start_pooler
  runtime_check "$generation"
  client 172.24.10.10 "login-$generation"
}
client 172.24.10.10 reject-rotated
redeploy initial
redeploy rotated
phase=rotation-rejection
client 172.24.10.10 reject-initial
client 172.24.10.10 login-rotated
printf 'PASS: isolated native ChatBotGo PgBouncer protocol, capacity and drained bootstrap/rotation fixture\n'
