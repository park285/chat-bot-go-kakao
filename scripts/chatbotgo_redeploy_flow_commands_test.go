package scripts

const chatbotgoFlowFakeSystemctl = `#!/usr/bin/env bash
set -euo pipefail
s="$FAKE_STATE"
state() { sed -n "s/^$1=//p" "$FAKE_STATE_FILE" 2>/dev/null | tail -n 1; }
record() { printf '%s\n' "$*" >>"$s/events"; }
unit="${*: -1}"
case "$1" in
  daemon-reload) record "systemctl daemon-reload" ;;
  show)
    if [[ "$unit" == chatbotgo-bot.service ]]; then
      case "$*" in
        *UnitFileState*) if [[ -e "$s/bot-masked" ]]; then echo "${FAKE_UNIT_FILE_STATE:-masked}"; else echo generated; fi; exit 0 ;;
        *ActiveState*) if [[ -e "$s/bot-active" ]]; then echo active; else echo "${FAKE_ACTIVE_STATE:-failed}"; fi; exit 0 ;;
      esac
    fi
    # mask된 bot은 실제 systemd처럼 masked로 보이고, 나머지는 설치 디렉터리에 원본 unit이 있어야 생성기가 만든 것으로 본다.
    if [[ "$unit" == chatbotgo-bot.service && -e "$s/bot-masked" ]]; then echo masked
    elif [[ -f "$FAKE_QUADLET_DIR/${unit%.service}.container" ]]; then echo loaded
    else echo not-found; fi ;;
  is-active)
    case "$unit" in
      chatbotgo-postgres.service) [[ -e "$s/postgres-active" ]] ;;
      chatbotgo-pgbouncer.service) [[ -e "$s/pgbouncer-active" ]] ;;
      *) exit 1 ;;
    esac ;;
  stop)
    [[ "$unit" == chatbotgo-pgbouncer.service ]] || exit 99
    [[ ! -e "$s/bot-active" ]] || exit 94
    record "systemctl stop $unit"
    touch "$s/pgbouncer-stop-requested"
    rm -f "$s/runtime-proof"
    if [[ -z "${FAKE_KEEP_POOLER:-}" ]]; then rm -f "$s/pgbouncer-active"; fi ;;
  mask)
    record "systemctl $* deployed=$(state CHATBOTGO_IMAGE)"
    if [[ -n "${FAKE_FAIL_ACTIVE_BOT_STOP:-}" && -e "$s/bot-active" ]]; then exit 24; fi
    touch "$s/bot-masked"
    if [[ "$2" == --now ]]; then rm -f "$s/bot-active" "$s/runtime-proof"; fi ;;
  unmask)
    record "systemctl $*"
    rm -f "$s/bot-masked"
    if [[ -n "${FAKE_FAIL_UNMASK:-}" ]]; then exit 23; fi ;;
  start|restart)
    case "$unit" in
      chatbotgo-postgres.service)
        if [[ "$1" == start && -e "$s/postgres-active" ]]; then
          record "systemctl start $unit (already active)"
          exit 0
        fi
        state CHATBOTGO_POSTGRES_CONFIG_DIGEST >"$s/postgres-label"
        state POSTGRES_IMAGE >"$s/postgres-image"
        touch "$s/postgres-active" "$s/postgres-volume"
        record "systemctl $1 $unit" ;;
      chatbotgo-pgbouncer.service)
        [[ -e "$s/roles-reconciled" && ! -e "$s/bot-active" ]] || exit 94
        [[ "$unit" != "${FAKE_FAIL_UNIT:-}" ]] || exit 1
        state CHATBOTGO_PGBOUNCER_CONFIG_DIGEST >"$s/pgbouncer-label"
        state PGBOUNCER_IMAGE >"$s/pgbouncer-image"
        cp "$(dirname "$FAKE_STATE_FILE")/pgbouncer/pgbouncer.ini" "$s/running-pgbouncer.ini"
        touch "$s/pgbouncer-active"
        rm -f "$s/pgbouncer-stop-requested"
        record "systemctl $1 $unit" ;;
      chatbotgo-bot.service)
        [[ -e "$s/runtime-proof" ]] || exit 94
        if [[ -e "$s/bot-masked" ]]; then
          echo "Failed to start $unit: Unit $unit is masked." >&2
          exit 1
        fi
        printf '%s\n' "${FAKE_RUNNING_BOT_IMAGE:-$(state CHATBOTGO_IMAGE)}" >"$s/bot-image"
        touch "$s/bot-active"
        record "systemctl $1 $unit image=$(state CHATBOTGO_IMAGE)"
        if [[ "$unit" == "${FAKE_FAIL_UNIT:-}" ]]; then exit 23; fi ;;
      *)
        record "systemctl $1 $unit candidate=$(state CHATBOTGO_CANDIDATE_IMAGE) deployed=$(state CHATBOTGO_IMAGE)"
        if [[ "$unit" == chatbotgo-db-migrate.service ]]; then
          [[ -e "$s/runtime-proof" && ! -e "$s/bot-active" ]] || exit 94
        fi
        if [[ "$unit" == chatbotgo-bot-preflight.service ]]; then
          # 사전 검사 중 실행 중 bot이 재시작하면 읽는 파일과, 사전 검사가 읽는 후보 파일을 그 시점 그대로 남긴다.
          env_dir="$(dirname "$FAKE_STATE_FILE")"
          cat "$env_dir/bot-interpolated.env" >"$s/live-env-at-preflight" 2>/dev/null || :
          cat "$env_dir/bot-interpolated.env.candidate" >"$s/candidate-env-at-preflight" 2>/dev/null || :
        fi
        if [[ "$unit" == "${FAKE_FAIL_UNIT:-}" ]]; then
          echo "Job for $unit failed because a timeout was exceeded." >&2
          exit 1
        fi ;;
    esac ;;
  *) record "systemctl unexpected $*"; exit 99 ;;
esac
`

const chatbotgoFlowFakePodman = `#!/usr/bin/env bash
set -euo pipefail
s="$FAKE_STATE"
printf 'podman %s\n' "$*" >>"$s/events"
if env | grep -Fqf "$s/canaries"; then printf 'podman environment exposed a secret\n' >>"$s/events"; fi
case "$1" in
  info) printf '%s\n' "$FAKE_PLATFORM" ;;
  image)
    case "$5" in
      localhost/chat-bot-go-kakao-chatbotgo-bot:local|"sha256:$FAKE_BOT_ID") id="$FAKE_BOT_ID" ;;
      localhost/iris-stack-postgres:*|"sha256:$FAKE_PG_ID") id="$FAKE_PG_ID" ;;
      localhost/iris-stack-pgbouncer:1.26.1-guc1|"sha256:$FAKE_POOLER_ID") id="$FAKE_POOLER_ID" ;;
      "sha256:${FAKE_MIGRATED_ID:-}") id="$FAKE_MIGRATED_ID" ;;
      *) exit 125 ;;
    esac
    case "$4" in
      '{{.Id}}') printf '%s\n' "$id" ;;
      '{{.Os}}/{{.Architecture}}')
        if [[ "$id" == "$FAKE_POOLER_ID" ]]; then printf '%s\n' "${FAKE_POOLER_PLATFORM:-$FAKE_PLATFORM}"
        else printf '%s\n' "$FAKE_PLATFORM"; fi ;;
      *org.opencontainers.image.revision*) printf '%s\n' 4a64b7bc340e17e828288d2dcefb7f6dd0ffdc8b ;;
      *io.hololive.gosu.toolchain*) printf '%s\n' go1.27.3 ;;
      *org.opencontainers.image.source*) printf '%s\n' https://github.com/park285/hololive-bot ;;
      *org.opencontainers.image.title*) printf '%s\n' "${FAKE_POOLER_TITLE:-iris-stack-pgbouncer}" ;;
      *org.opencontainers.image.version*) printf '%s\n' 1.26.1-guc1 ;;
      *) exit 98 ;;
    esac ;;
  inspect)
    case "$3|$4" in
      *io.iris.config-digest*'|chatbotgo-pgbouncer') cat "$s/pgbouncer-label" 2>/dev/null || true ;;
      *io.iris.config-digest*) cat "$s/postgres-label" 2>/dev/null || true ;;
      '{{.Image}}|chatbotgo-postgres') sed 's/^sha256://' "$s/postgres-image" ;;
      '{{.Image}}|chatbotgo-bot') sed 's/^sha256://' "$s/bot-image" ;;
      '{{.Image}}|chatbotgo-pgbouncer') sed 's/^sha256://' "$s/pgbouncer-image" ;;
      '{{.State.Status}}|'*) printf 'running\n' ;;
      *.State.Health*'|chatbotgo-pgbouncer') [[ -e "$s/pgbouncer-active" ]] && printf 'healthy\n' || printf 'stopped\n' ;;
      *.State.Health*'|chatbotgo-bot') printf '%s\n' "${FAKE_BOT_HEALTH:-healthy}" ;;
      *.State.Health*'|chatbotgo-postgres') printf '%s\n' "${FAKE_POSTGRES_HEALTH:-healthy}" ;;
      *org.opencontainers.image.version*) printf '%s\n' "$VERSION" ;;
      *org.opencontainers.image.revision*)
        if [[ "$4" == "sha256:${FAKE_MIGRATED_ID:-}" ]]; then printf '%s\n' dddddddddddddddddddddddddddddddddddddddd
        else printf '%s\n' "$REVISION"; fi ;;
      *org.opencontainers.image.created*) printf '%s\n' "$CREATED" ;;
      *) exit 97 ;;
    esac ;;
  container)
    if [[ "$3" == chatbotgo-pgbouncer && -e "$s/pgbouncer-stop-requested" && -n "${FAKE_POOLER_STOP_LOOKUP_ERROR:-}" ]]; then exit 125; fi
    case "$3" in
      chatbotgo-postgres) [[ -e "$s/postgres-active" ]] ;;
      chatbotgo-pgbouncer) [[ -e "$s/pgbouncer-active" ]] ;;
      chatbotgo-bot) if [[ -n "${FAKE_BOT_EXISTS_STATUS:-}" ]]; then exit "$FAKE_BOT_EXISTS_STATUS"; fi; [[ -e "$s/bot-active" ]] ;;
      *) exit 1 ;;
    esac ;;
  volume) [[ "$3" == chat-bot-go-kakao_pgdata18 && -e "$s/postgres-volume" ]] ;;
  secret) cat >"$s/secret-$4" ;;
  exec)
    if [[ "$*" == *01-init-chatbot-roles.sh* ]]; then
      [[ ! -e "$s/bot-active" && ! -e "$s/pgbouncer-active" && -e "$s/postgres-active" ]] || exit 94
      touch "$s/roles-reconciled"
    fi
    if [[ "$*" == *chatbotgo-postgres-runtime-check.sh* ]]; then
      [[ -e "$s/pgbouncer-active" && ! -e "$s/bot-active" ]] || exit 94
      touch "$s/runtime-proof"
    fi
    if [[ "$2" == -i ]]; then
      sql="$(cat)"
      if [[ "${sql,,}" == *'select filename from public.schema_migrations'* ]]; then
        [[ "$*" == *'--dbname "$POSTGRES_DB"'* && "$*" == *ON_ERROR_STOP=1* ]] || exit 96
        cat "$s/ledger"
        [[ -z "${FAKE_LEDGER_FAIL:-}" ]] || exit 3
      fi
    fi
    [[ -z "${FAKE_FAIL_EXEC:-}" || "$*" != *"$FAKE_FAIL_EXEC"* ]] ;;
  cp) [[ "$3" == *:* ]] || printf 'fixture binary\n' >"$3" ;;
  *) exit 95 ;;
esac
`

const chatbotgoFlowFakeJournalctl = `#!/usr/bin/env bash
printf 'journalctl %s\n' "$*" >>"$FAKE_STATE/events"
if [[ "$*" != *--output-fields=* ]]; then printf 'fixture journal\n'; exit 0; fi
filters=()
last=0
for arg do
  case "$arg" in
    -b) filters+=(BOOT=current) ;;
    -n1) last=1 ;;
    --output-fields=*) field="${arg#*=}" ;;
    [A-Z_]*=*) filters+=("$arg") ;;
  esac
done
awk -v filters="${filters[*]}" -v field="$field" -v last="$last" '
  BEGIN { n = split(filters, wanted, " ") }
  {
    row = " " $0 " "
    for (i = 1; i <= n; i++) if (!index(row, " " wanted[i] " ")) next
    for (i = 1; i <= NF; i++) if (index($i, field "=") == 1) {
      value = substr($i, length(field) + 2)
      if (!last) print value
      break
    }
  }
  END { if (last && value != "") print value }
' "$FAKE_STATE/journal"
`

const chatbotgoFlowFakeQuadlet = `#!/usr/bin/env bash
set -euo pipefail
printf 'quadlet %s\n' "$*" >>"$FAKE_STATE/events"
staging="${QUADLET_UNIT_DIRS%%:*}"
[[ "$1" == -dryrun && -f "$staging/chatbotgo-bot.container" && ! -L "$staging/chatbotgo-bot.container.d/10-runtime.conf" ]] || exit 2
if [[ -n "${FAKE_QUADLET_FAIL:-}" ]]; then
  echo "quadlet: fixture rejected the staged units" >&2
  exit 1
fi
`

const chatbotgoFlowFakeID = `#!/bin/sh
if [ "$#" -eq 1 ] && [ "$1" = -u ]; then echo 0; exit 0; fi
exec /usr/bin/id "$@"
`

const chatbotgoFlowFakeGo = `#!/bin/sh
printf 'fixture go build metadata\n'
`

const chatbotgoFlowBuildMetadataStub = `#!/usr/bin/env bash
configure_chatbotgo_build_metadata() {
  VERSION=1.2.3
  REVISION=cccccccccccccccccccccccccccccccccccccccc
  CREATED=2026-11-04T00:00:00Z
  export VERSION REVISION CREATED
}
chatbotgo_source_git() {
  if [[ "$2" == diff && -n "${FAKE_MIGRATED_ID:-}" ]]; then
    [[ "$4" == dddddddddddddddddddddddddddddddddddddddd && "$5" == "$REVISION" && -z "${FAKE_SCHEMA_CHANGED:-}" ]]
  fi
}
require_matching_revision() { [[ "$2" == "$3" ]]; }
verify_go_build_metadata_entries() { :; }
verify_production_module_metadata() { :; }
`
