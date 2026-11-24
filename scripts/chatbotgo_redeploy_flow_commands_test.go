package scripts

const chatbotgoFlowFakePython = `#!/usr/bin/env bash
set -euo pipefail
s="$FAKE_STATE"
if [[ $* == '-I -S - /opt/iris-stack/valkey-ha/stage.py' ]]; then
  cat >/dev/null
  printf 'stage-tool-trusted\n' >>"$s/events"
  [[ ${FAKE_IMPORT_RESULT:-ok} != stage-untrusted ]]
  exit
fi
if [[ $* == '-I /opt/iris-stack/valkey-ha/stage.py --contract' ]]; then
  printf 'stage-tool-contract\n' >>"$s/events"
  case ${FAKE_IMPORT_RESULT:-ok} in
    stage-old) printf 'stage.py: error: unrecognized arguments: --contract\n' >&2; exit 2 ;;
    stage-other-contract) printf 'record-source-confirmed-commit-0\n' ;;
    stage-previous-contract) printf 'record-source-confirmed-commit-1\n' ;;
    *) printf 'record-source-confirmed-commit-2\n' ;;
  esac
  exit
fi
if [[ ${1:-} == -I && ${2:-} == /opt/iris-stack/valkey-ha/stage.py ]]; then
  if [[ ${FAKE_IMPORT_RESULT:-ok} =~ ^stage-(swapped|previous-contract)$ && $* == *--require-contract=* ]]; then
    printf 'stage.py: error: unrecognized arguments: %s\n' "${*: -1}" >&2
    exit 2
  fi
  [[ $3 == record-source && $4 == chatbotgo && $5 == --source-run-id=* && $6 == --target-id=11111111-1111-4111-8111-111111111111 ]]
  [[ ${FAKE_IMPORT_RESULT:-ok} == stage-swapped || ($# == 7 && $7 == --require-contract=record-source-confirmed-commit-2) ]]
  [[ $(<"$s/cutover-receipt") == pending_legacy && -e $s/bot-masked && ! -e $s/bot-active ]]
  printf 'record-source %s\n' "${5#--source-run-id=}" >>"$s/events"
  [[ ${FAKE_IMPORT_RESULT:-ok} != record-refused ]]
  exit
fi
exec /usr/bin/python3 "$@"
`

const chatbotgoFlowFakeSystemctl = `#!/usr/bin/env bash
set -euo pipefail
s="$FAKE_STATE"
state() { sed -n "s/^$1=//p" "$FAKE_STATE_FILE" 2>/dev/null | tail -n 1; }
record() { printf '%s\n' "$*" >>"$s/events"; }
unit="${*: -1}"
gate="$s/manager-config/systemd/system/chatbotgo-bot.service.d/90-chatbotgo-installed-app.conf"
case "$1" in
  daemon-reload) record "systemctl daemon-reload" ;;
  list-jobs) exit 0 ;;
  show)
    if [[ -n ${FAKE_INSTALLED_ROOT:-} ]]; then
      case "$3" in
        NeedDaemonReload) echo no; exit ;;
        DropInPaths) if [[ $unit == chatbotgo-bot.service && -e $gate ]]; then echo "$gate"; fi; exit ;;
        Restart) if [[ -e $gate ]]; then echo no; else echo always; fi; exit ;;
        RestartForceExitStatus) exit ;;
        SourcePath)
          if [[ $unit == chatbotgo-network.service ]]; then echo "$FAKE_QUADLET_DIR/chatbotgo.network"; else echo "$FAKE_QUADLET_DIR/${unit%.service}.container"; fi; exit ;;
        FragmentPath) echo "$s/loaded/$unit"; exit ;;
        NRestarts) echo 0; exit ;;
        InvocationID)
          if [[ $unit == chatbotgo-bot.service ]]; then cut -c8-39 "$s/bot-image"; else printf '%032d\n' 1; fi; exit ;;
      esac
    fi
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
      chatbotgo-bot.service) [[ -e "$s/bot-active" ]] ;;
      admin-dashboard-ingress-firewall.service) [[ -e "$s/postgres-active" ]] ;;
      chatbotgo-network.service) [[ -e "$s/postgres-active" ]] ;;
      *) exit 1 ;;
    esac ;;
  stop)
    if [[ "$unit" == chatbotgo-postgres.service ]]; then
      record "systemctl stop $unit"
      if [[ -n "${FAKE_FAIL_POSTGRES_STOP:-}" ]]; then exit 1; fi
      rm -f "$s/postgres-active"
      exit 0
    fi
    [[ "$unit" == chatbotgo-pgbouncer.service ]] || exit 99
    [[ ! -e "$s/bot-active" ]] || exit 94
    record "systemctl stop $unit"
    touch "$s/pgbouncer-stop-requested"
    if [[ -z "${FAKE_KEEP_POOLER:-}" ]]; then rm -f "$s/pgbouncer-active"; fi ;;
  mask)
    record "systemctl $* deployed=$(state CHATBOTGO_IMAGE)"
    if [[ -n "${FAKE_FAIL_ACTIVE_BOT_STOP:-}" && -e "$s/bot-active" ]]; then exit 24; fi
    touch "$s/bot-masked"
    if [[ "$2" == --now ]]; then
      rm -f "$s/bot-active" "$s/runtime-proof"
      if [[ -n "${FAKE_TARGET_APPEARS_AT_WRITER_STOP:-}" ]]; then touch "$s/postgres-volume"; fi
    fi ;;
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
      chatbotgo-bot.service)
        [[ -e "$s/runtime-proof" ]] || exit 94
        if [[ -e "$s/bot-masked" ]]; then
          echo "Failed to start $unit: Unit $unit is masked." >&2
          exit 1
        fi
        printf '%s\n' "${FAKE_RUNNING_BOT_IMAGE:-$(state CHATBOTGO_IMAGE)}" >"$s/bot-image"
        touch "$s/bot-active"
        record "systemctl $1 $unit image=$(state CHATBOTGO_IMAGE)"
        if [[ $* == *'--show-transaction'* ]]; then
          id=$(state CHATBOTGO_IMAGE); cid=${id#sha256:}; invocation=${cid:0:32}
          claim_dir=$(sed -n 's|^ConditionPathIsDirectory=\(.*\)/permit$|\1|p' "$gate")
          claim_lease=$(stat -Lc '%d:%i' "$claim_dir/lease")
          for fd in /proc/$$/fd/*; do
            number=${fd##*/}
            if [[ $number =~ ^[0-9]+$ && -f $fd && $(stat -Lc '%d:%i' "$fd") == "$claim_lease" ]]; then exec {number}>&-; fi
          done
          read -r -a claim <<<"$(sed -n 's/^ExecCondition=//p' "$gate")"
          INVOCATION_ID=$invocation "${claim[@]}"
          echo 'Enqueued anchor job 314 chatbotgo-bot.service/start.' >&2
          if [[ ${FAKE_START_RECEIPT:-} == missing ]]; then exit 23; fi
          printf 'BOOT=current _PID=1 UNIT=chatbotgo-bot.service JOB_TYPE=start JOB_ID=314 JOB_RESULT=done MESSAGE_ID=39f53479d3a045ac8e11786248231fbf INVOCATION_ID=%s\n' "$invocation" >>"$s/journal"
          printf 'BOOT=current _UID=0 _COMM=podman _SYSTEMD_UNIT=chatbotgo-bot.service _SYSTEMD_INVOCATION_ID=%s PODMAN_EVENT=start PODMAN_NAME=chatbotgo-bot PODMAN_IMAGE=%s PODMAN_ID=%s\n' "$invocation" "$id" "$cid" >>"$s/journal"
          if [[ ${FAKE_START_RECEIPT:-} == foreign ]]; then printf 'sha256:%064d\n' 9 >"$s/bot-image"; exit 23; fi
        fi
        if [[ "$unit" == "${FAKE_FAIL_UNIT:-}" ]]; then exit 23; fi ;;
      *)
        record "systemctl $1 $unit candidate=$(state CHATBOTGO_CANDIDATE_IMAGE) deployed=$(state CHATBOTGO_IMAGE)"
        if [[ "$unit" == chatbotgo-db-migrate.service ]]; then
          [[ -e "$s/runtime-proof" && ! -e "$s/bot-active" ]] || exit 94
          [[ -e "$s/bot-masked" ]] || exit 94
          if [[ ! -e $s/cutover-receipt ]]; then printf '%s\n' "${FAKE_INITIAL_RECEIPT:-pending_fresh}" >"$s/cutover-receipt"; fi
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
      "sha256:${FAKE_INCUMBENT_ID:-}") id="$FAKE_INCUMBENT_ID" ;;
      "sha256:${FAKE_MIGRATED_ID:-}") id="$FAKE_MIGRATED_ID" ;;
      *) exit 125 ;;
    esac
    case "$4" in
      '{{.Id}}') printf '%s\n' "$id" ;;
      '{{.Os}}/{{.Architecture}}') printf '%s\n' "$FAKE_PLATFORM" ;;
      *org.opencontainers.image.revision*) printf '%s\n' 5e9b9b1f8bccd56da16b0b762439da37d678ec56 ;;
      *io.hololive.gosu.toolchain*) printf '%s\n' go1.27.4 ;;
      *org.opencontainers.image.source*) printf '%s\n' https://github.com/park285/hololive-bot ;;
      *) exit 98 ;;
    esac ;;
  inspect)
    if [[ $3 == *'.NetworkSettings.Networks'* ]]; then
      id=6; [[ ! -e $s/network-drift || ${FAKE_NETWORK_DRIFT:-} != attachment || $4 != chatbotgo-postgres ]] || id=9
      printf '1 chat-bot-go-kakao_default %064d\n' "$id"; exit
    fi
    case "$3|$4" in
      '{{.Id}}|chatbotgo-bot') cut -c8- "$s/bot-image" ;;
      '{{.Id}}|'*) printf '%064d\n' 1 ;;
      '{{.Config.User}}|chatbotgo-bot') echo "$CHATBOTGO_UID:$CHATBOTGO_GID" ;;
      '{{.ProcessLabel}}|'*) printf 'system_u:system_r:container_t:s0:c902,c903\n' ;;
      '{{.State.Pid}}|'*) echo 123 ;;
      *'.Mounts'*)
        target=${3#*Destination \"}; target=${target%%\"*}
        awk -F'|' -v t="$target" '$1==t {print $2}' "$s/mounts" ;;
      *io.iris.config-digest*) cat "$s/postgres-label" 2>/dev/null || true ;;
      '{{.Image}}|chatbotgo-postgres') sed 's/^sha256://' "$s/postgres-image" ;;
      '{{.Image}}|chatbotgo-bot') sed 's/^sha256://' "$s/bot-image" ;;
      "{{.Image}}|$FAKE_BOT_ID") cut -c8- "$s/bot-image" ;;
      '{{.State.StartedAt}}|chatbotgo-bot') date -u --iso-8601=ns ;;
      '{{.State.Status}}|'*) printf 'running\n' ;;
      *.State.Health*'|chatbotgo-bot') printf '%s\n' "${FAKE_BOT_HEALTH:-healthy}" ;;
      *.State.Health*'|chatbotgo-postgres') printf '%s\n' "${FAKE_POSTGRES_HEALTH:-healthy}" ;;
      *org.opencontainers.image.version*) printf '%s\n' "$VERSION" ;;
      *org.opencontainers.image.revision*)
        if [[ -n ${FAKE_INCUMBENT_ID:-} && ( $4 == "sha256:$FAKE_INCUMBENT_ID" || ( $4 == chatbotgo-bot && $(<"$s/bot-image") == "sha256:$FAKE_INCUMBENT_ID" ) ) ]]; then
          cat "$FAKE_INSTALLED_ROOT/.git/HEAD"; exit
        fi
        if [[ "$4" == "sha256:${FAKE_MIGRATED_ID:-}" ]]; then printf '%s\n' dddddddddddddddddddddddddddddddddddddddd
        else printf '%s\n' "$REVISION"; fi ;;
      *org.opencontainers.image.created*) printf '%s\n' "$CREATED" ;;
      *) exit 97 ;;
    esac ;;
  container)
    if [[ "$3" == chatbotgo-pgbouncer && -e "$s/pgbouncer-stop-requested" && -n "${FAKE_POOLER_STOP_LOOKUP_ERROR:-}" ]]; then exit 125; fi
    case "$3" in
      chatbotgo-postgres)
        if [[ ! -e "$s/postgres-active" && -n "${FAKE_STOPPED_POSTGRES_EXISTS_STATUS:-}" ]]; then exit "$FAKE_STOPPED_POSTGRES_EXISTS_STATUS"; fi
        [[ -e "$s/postgres-active" ]] ;;
      chatbotgo-pgbouncer) [[ -e "$s/pgbouncer-active" ]] ;;
      chatbotgo-bot) if [[ -n "${FAKE_BOT_EXISTS_STATUS:-}" ]]; then exit "$FAKE_BOT_EXISTS_STATUS"; fi; [[ -e "$s/bot-active" ]] ;;
      *) exit 1 ;;
    esac ;;
  network)
    [[ $2 == inspect && ${*: -1} == chat-bot-go-kakao_default ]]
    id=6; iface=pm-cbgk
    if [[ -e $s/network-drift ]]; then
      case "${FAKE_NETWORK_DRIFT:-}" in id) id=7 ;; interface) iface=wrong-bridge ;; esac
    fi
    if [[ $4 == '{{.ID}}' ]]; then printf '%064d\n' "$id"
    else printf '%064d chat-bot-go-kakao_default bridge %s 1 172.24.0.0/16 172.24.0.1 false\n' "$id" "$iface"; fi ;;
  volume) [[ "$3" == chat-bot-go-kakao_pgdata19 && -e "$s/postgres-volume" ]] ;;
  secret)
    if [[ $2 == inspect ]]; then
      if [[ ${*: -1} == chatbotgo-valkey-import-password ]]; then echo abcdef0123456789012345679; else echo abcdef0123456789012345678; fi
    else cat >"$s/secret-$4"; fi ;;
  run)
    [[ $* == *"--pull=never"* && $* == *"--network $(printf '%064d' 6)"* && $* == *"--security-opt label=level:s0:c902,c903"* ]]
    if [[ $* != *"sha256:$FAKE_BOT_ID"* ]]; then
      [[ ${FAKE_INCUMBENT_ID:-} && ${*: -2:1} == "sha256:$FAKE_INCUMBENT_ID" && ${*: -1} == --verify ]]
    fi
    case "${*: -1}" in
      --fresh-install|--source-run-id=*)
        [[ $* == *" --target-id=11111111-1111-4111-8111-111111111111 "* ]]
        if [[ $* == *" --verify-valkey-source "* ]]; then
          [[ -e $s/bot-masked && ! -e $s/bot-active && $* == *"--env VALKEY_USERNAME=chatbotgo-import "* ]]
          if [[ -e $s/source-checked ]]; then
            printf 'source checked after\n' >>"$s/events"
            [[ ${FAKE_IMPORT_RESULT:-ok} != source-drift ]]
          else
            printf 'source checked before\n' >>"$s/events"
            touch "$s/source-checked"
            [[ ${FAKE_IMPORT_RESULT:-ok} != old-actor ]]
          fi
          exit $?
        fi
        [[ $* == *"--entrypoint /app/chat-bot sha256:$FAKE_BOT_ID --import-valkey-state "* && $* == *"--user $CHATBOTGO_UID:$CHATBOTGO_GID "* ]]
        [[ $* != *"target=DATABASE_MIGRATION_URL"* && -e $s/runtime-proof && -e $s/bot-masked && ! -e $s/bot-active ]]
        arg=${*: -1}
        printf 'import %s\n' "$arg" >>"$s/events"
        if [[ $arg == --fresh-install ]]; then
          [[ $(<"$s/cutover-receipt") == pending_fresh ]]
          [[ $* != *"--secret "* ]]
          receipt=fresh
        else
          [[ -e $s/source-checked && $(<"$s/cutover-receipt") == pending_legacy && $* == *"--env VALKEY_USERNAME=chatbotgo-import "* && $* == *"VALKEY_PASSWORD_FILE=/run/secrets/valkey-import-password "* ]]
          [[ $* == *"--secret abcdef0123456789012345679,type=mount,target=/run/secrets/valkey-import-password,uid=$CHATBOTGO_UID,gid=$CHATBOTGO_GID,mode=0400 "* ]]
          receipt="imported:${arg#*=}"
        fi
        case "${FAKE_IMPORT_RESULT:-ok}" in
          failed) exit 1 ;;
          missing-receipt) exit 0 ;;
          unknown) printf '%s\n' "$receipt" >"$s/cutover-receipt"; exit 125 ;;
          source-drift|target-drift|ok) printf '%s\n' "$receipt" >"$s/cutover-receipt" ;;
          writer-returned) printf '%s\n' "$receipt" >"$s/cutover-receipt"; touch "$s/bot-active" ;;
          *) exit 95 ;;
        esac ;;
      "sha256:$FAKE_BOT_ID")
        [[ $* == *'--env DB_MIGRATE_VERIFY_INSTALLED=0 '* && $* == *'--entrypoint /app/db-migrate '* && -e $s/bot-masked && ! -e $s/bot-active ]]
        [[ $* == *"--secret abcdef0123456789012345678,type=env,target=DATABASE_MIGRATION_URL"* && -e $s/runtime-proof && ! -e $s/cutover-receipt ]]
        printf 'apply held schema\n' >>"$s/events"
        printf 'pending_legacy\n' >"$s/cutover-receipt" ;;
      --verify)
        [[ $* == *"--secret abcdef0123456789012345678,type=env,target=DATABASE_MIGRATION_URL"* && $* == *"--entrypoint /app/db-migrate"* ]]
        cmp -s - "$s/secret-chatbotgo-migration-url"
        if [[ -e "$s/bot-active" ]]; then stage=pre; else stage=post; fi
        printf 'head %s\n' "$stage" >>"$s/events"
        if [[ "$stage" == "${FAKE_REFUSE_HEAD:-}" ]]; then echo 'database idle_in_transaction_session_timeout' >&2; exit 1; fi
        rows=52; [[ ${FAKE_LINEAGE:-legacy} != baseline ]] || rows=1
        digest=1; [[ $stage != post || -z ${FAKE_CHANGED_RECEIPT:-} ]] || digest=2
        printf 'verified schema lineage: %s receipt=%d:%064d\n' "${FAKE_LINEAGE:-legacy}" "$rows" "$digest" ;;
      --verify-installed-runtime) [[ -e $s/bot-active || ( -e $s/bot-masked && -e $s/runtime-proof ) ]] ;;
      --check-ai-providers) [[ -e "$s/bot-active" ]]; if [[ -n ${FAKE_NETWORK_DRIFT:-} ]]; then touch "$s/network-drift"; fi ;;
      *) exit 95 ;;
    esac ;;
  exec)
    if [[ $* == *'/app/healthcheck '* && $(<"$s/bot-image") == "sha256:$FAKE_BOT_ID" && ${FAKE_REJECT_READY:-} == 1 && $* == */ready ]]; then exit 23; fi
    if [[ "$*" == *01-init-chatbot-roles.sh* ]]; then
      [[ ! -e "$s/bot-active" && ! -e "$s/pgbouncer-active" && -e "$s/postgres-active" && -e "$s/runtime-logins-held" ]] || exit 94
      rm -f "$s/runtime-logins-held"
      touch "$s/roles-reconciled"
    fi
    if [[ "$*" == *chatbotgo-postgres-runtime-check.sh* ]]; then
      [[ -e "$s/postgres-active" && ! -e "$s/pgbouncer-active" && ! -e "$s/bot-active" ]] || exit 94
      touch "$s/runtime-proof"
    fi
    if [[ "$2" == -i ]]; then
      sql="$(cat)"
      if [[ "$*" == *" pg_restore "* && -n "${FAKE_RESTORE_FAIL:-}" ]]; then exit 1; fi
      if [[ $sql == *"SELECT target_id::text || '|' || disposition"* ]]; then
        if [[ -e $s/cutover-receipt ]]; then
          target=11111111-1111-4111-8111-111111111111
          if [[ ${FAKE_IMPORT_RESULT:-ok} == target-drift && $(<"$s/cutover-receipt") == imported:* ]]; then target=22222222-2222-4222-8222-222222222222; fi
          printf '%s|' "$target"; cat "$s/cutover-receipt"
        else printf 'absent\n'; fi
      fi
      if [[ "$sql" == *server_version_num* ]]; then printf '%s\n' "${FAKE_SERVER_VERSION_NUM:-190000}"; fi
      if [[ "$sql" == *pg_database_size* ]]; then printf '1000\n'; fi
      if [[ "$sql" == *'ALTER ROLE chatbot_runtime NOLOGIN'* ]]; then
        [[ ! -e "$s/bot-active" && -e "$s/postgres-active" ]] || exit 94
        touch "$s/runtime-logins-held"
        if [[ -n "${FAKE_RUNTIME_SESSIONS:-}" ]]; then printf 'f\n'; else printf 't\n'; fi
      fi
      if [[ "$sql" == *pg_catalog.pg_sequences* ]]; then
        if [[ -n "${FAKE_FINGERPRINT_DRIFT:-}" && -e "$s/fingerprint-seen" ]]; then printf 'drift\n'; fi
        touch "$s/fingerprint-seen"
      fi
      if [[ "$*" == 'exec -i chatbotgo-postgres /bin/sh -s' ]]; then
        [[ -e "$s/postgres-active" && ! -e "$s/pgbouncer-active" && ! -e "$s/bot-active" && $sql == *PGSSLMODE=verify-full* ]]
        touch "$s/runtime-proof"
      fi
      if [[ "${sql,,}" == *'from public.schema_migrations'* ]]; then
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
printf 'fixture: go1.27.4\n\tbuild\t-pgo=default.pgo\n'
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
