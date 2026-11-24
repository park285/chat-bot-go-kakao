#!/usr/bin/env bash

load_chatbotgo_protected_root() {
  set +x +a
  export -n CHATBOTGO_VALIDATED_MIGRATION_URL
  shopt -s inherit_errexit
  umask 077
  [[ -f "$CHATBOTGO_STATE_FILE" && ! -L "$CHATBOTGO_STATE_FILE" && $(stat -c '%u:%a' "$CHATBOTGO_STATE_FILE") == "$EUID:600" ]]
  PROTECTED_ROOT=$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_ROOT)
  chatbotgo_state_value_is_plain "$PROTECTED_ROOT"
  [[ $(realpath -e -- "$PROTECTED_ROOT") == "$PROTECTED_ROOT" && $(realpath -e -- "$ROOT_DIR") == "$ROOT_DIR" && ! "$PROTECTED_ROOT" -ef "$ROOT_DIR" ]]
}

installed_source_head() {
  local dir=$1 revision
  [[ $(realpath -e -- "$dir") == "$dir" && -d $dir/.git && ! -L $dir/.git && -f $dir/.git/HEAD && ! -L $dir/.git/HEAD ]] || return 1
  [[ $(stat -c %s "$dir/.git/HEAD") == 41 ]] || return 1
  revision=$(head -c 42 -- "$dir/.git/HEAD") || return 1
  [[ $revision =~ ^[a-f0-9]{40}$ ]] || return 1
  cmp -s "$dir/.git/HEAD" <(printf '%s\n' "$revision") || return 1
  printf '%s\n' "$revision"
}

installed_app_stage() {
  printf '%s %s\n' "$(date -u +%FT%TZ)" "$1" >>"$attempt/stages"
  sync -f "$attempt"
  log_step "installed-app: $1"
}

installed_start_generation() {
  local job invocation cid live_cid live_image jobs
  local -a journal=(journalctl -b --no-pager -q -o cat)
  [[ -s $attempt/start.job ]] || return 1
  job=$(<"$attempt/start.job")
  [[ $job =~ ^[1-9][0-9]*$ ]] || return 1
  invocation=$("${journal[@]}" --output-fields=INVOCATION_ID _PID=1 UNIT=chatbotgo-bot.service JOB_TYPE=start "JOB_ID=$job" \
    JOB_RESULT=done MESSAGE_ID=39f53479d3a045ac8e11786248231fbf) || return 1
  [[ $invocation =~ ^[a-f0-9]{32}$ && $invocation != "${old_generation#* }" ]] || return 1
  [[ -f $gate_runtime/invocation && $(<"$gate_runtime/invocation") == "$invocation" ]] || return 1
  cid=$("${journal[@]}" --output-fields=PODMAN_ID _SYSTEMD_UNIT=chatbotgo-bot.service "_SYSTEMD_INVOCATION_ID=$invocation" \
    _UID=0 _COMM=podman PODMAN_EVENT=start PODMAN_NAME=chatbotgo-bot "PODMAN_IMAGE=$CHATBOTGO_CANDIDATE_IMAGE_ID") || return 1
  [[ $cid =~ ^[a-f0-9]{64}$ && $cid != "${old_generation% *}" ]] || return 1
  jobs=$(systemctl list-jobs --no-legend --no-pager chatbotgo-bot.service) || return 1
  [[ -z $jobs && $(systemctl show -p NRestarts --value chatbotgo-bot.service) == 0 ]] || return 1
  live_cid=$(podman inspect --format '{{.Id}}' chatbotgo-bot) || return 1
  live_image=$(podman inspect --format '{{.Image}}' "$cid") || return 1
  [[ $live_cid == "$cid" && "sha256:${live_image#sha256:}" == "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]] || return 1
  [[ $(systemctl show -p InvocationID --value chatbotgo-bot.service) == "$invocation" ]] || return 1
  printf '%s %s\n' "$cid" "$invocation"
}

installed_app_failure() {
  local rc=$? present=0 job invocation
  exec >&"$activation_log_fd" 2>&1
  trap - EXIT
  set +e
  if (( rc != 0 )); then
    installed_app_stage "failed-at-$stage-exit-$rc"
    {
      systemctl show -p UnitFileState -p ActiveState -p SubState -p Result -p InvocationID -p NRestarts chatbotgo-bot.service
      printf 'unit_lookup_exit=%s\n' "$?"
      podman container exists chatbotgo-bot || present=$?
      printf 'container_lookup_exit=%s\n' "$present"
      if (( present == 0 )); then
        podman inspect --format '{{.Id}} {{.Image}} {{.State.Status}}' chatbotgo-bot
        printf 'identity_lookup_exit=%s\n' "$?"
      fi
    } >"$attempt/failure-state" 2>/dev/null
    if [[ $activation_started == 1 ]]; then
      if [[ -s $attempt/start.job ]]; then
        job=$(<"$attempt/start.job")
        if [[ $job =~ ^[1-9][0-9]*$ ]]; then
          journalctl -b --no-pager -q -o json --output-fields=JOB_ID,JOB_TYPE,JOB_RESULT,INVOCATION_ID _PID=1 UNIT=chatbotgo-bot.service "JOB_ID=$job" >"$attempt/start-job.events"
        fi
      fi
      if [[ -s $gate_runtime/invocation ]]; then
        invocation=$(<"$gate_runtime/invocation")
        if [[ $invocation =~ ^[0-9a-f]{32}$ ]]; then
          journalctl -b --no-pager -q -o json --output-fields=PODMAN_ID,PODMAN_IMAGE,PODMAN_EVENT,_SYSTEMD_INVOCATION_ID \
            _SYSTEMD_UNIT=chatbotgo-bot.service "_SYSTEMD_INVOCATION_ID=$invocation" PODMAN_NAME=chatbotgo-bot >"$attempt/start-container.events"
        fi
      fi
      installed_app_stage activation-outcome_unknown-no-further-action
    elif [[ -L $pending ]]; then
      if require_chatbotgo_writer_absent; then
        installed_app_stage failed-writer-held
      else
        installed_app_stage stop-outcome_unknown-no-further-action
      fi
    fi
  fi
  exit "$rc"
}

installed_unit_generation() {
  local name=$1 id invocation
  systemctl is-active --quiet "$name.service"
  id=$(podman inspect --format '{{.Id}}' "$name")
  invocation=$(systemctl show -p InvocationID --value "$name.service")
  [[ $id =~ ^[a-f0-9]{64}$ && $invocation =~ ^[a-f0-9]{32}$ && $(chatbotgo_container_health "$name") == healthy ]]
  printf '%s %s\n' "$id" "$invocation"
}

installed_mount_identity() {
  local container=$1 target=$2 expected=$3 source pid host mounted
  source=$(podman inspect --format "{{range .Mounts}}{{if eq .Destination \"$target\"}}{{.Source}}{{end}}{{end}}" "$container")
  [[ $source == "$expected" && $(realpath -e -- "$source") == "$source" ]]
  pid=$(podman inspect --format '{{.State.Pid}}' "$container")
  [[ $pid =~ ^[1-9][0-9]*$ ]]
  host=$(stat -Lc '%d:%i' "$source")
  mounted=$(stat -Lc '%d:%i' "/proc/$pid/root$target")
  [[ $host == "$mounted" ]]
  printf '%s %s\n' "$target" "$host"
}

verify_installed_archive_blobs() {
  local entry mode blob file actual
  while IFS= read -r -d '' entry; do
    read -r mode _ blob <<<"${entry%%$'\t'*}"
    file="$attempt/protected/${entry#*$'\t'}"
    case "$mode" in
      100644|100755)
        [[ -f $file && ! -L $file ]]
        actual=$(chatbotgo_source_git "$CHATBOTGO_SOURCE_ROOT" hash-object --no-filters --stdin <"$file") ;;
      120000)
        [[ -L $file && $(realpath -e -- "$file") == "$attempt/protected/"* ]]
        actual=$(readlink -n -- "$file" | chatbotgo_source_git "$CHATBOTGO_SOURCE_ROOT" hash-object --no-filters --stdin) ;;
      *) return 1 ;;
    esac
    [[ $actual == "$blob" ]]
  done <"$attempt/protected-tree"
}

installed_blob_inputs() {
  local rel path mode entry permissions
  for path in deploy/quadlet deploy/postgres scripts/init-db; do
    diff -qr --no-dereference -- "$attempt/protected/$path" "$PROTECTED_ROOT/$path" >/dev/null
  done
  while IFS= read -r -d '' entry; do
    rel=${entry#*$'\t'}
    read -r mode _ <<<"${entry%%$'\t'*}"
    path="$PROTECTED_ROOT/$rel"
    case "$mode" in
      100644|100755)
        [[ -f $path && ! -L $path ]]
        permissions=$(stat -c '%a' "$path")
        (( (8#$permissions & 07102) == (8#${mode#100} & 0100) )) ;;
      120000) [[ -L $path && $(readlink -- "$path") == "$(readlink -- "$attempt/protected/$rel")" ]] ;;
      *) return 1 ;;
    esac
  done <"$attempt/protected-tree"
  [[ -z $(find "$CHATBOTGO_QUADLET_DIR" \( ! -uid "$EUID" -o \( -type f ! -perm 0644 \) -o \( -type d ! -perm 0755 \) -o \( ! -type f ! -type d \) \) -print -quit) ]]
  diff -qr -- "$attempt/protected/deploy/quadlet/chat-bot-go-kakao" "$CHATBOTGO_QUADLET_DIR" >/dev/null
  find "$CHATBOTGO_QUADLET_DIR" "$PROTECTED_ROOT/deploy/postgres" "$PROTECTED_ROOT/scripts/init-db" \
    -printf '%p:%D:%i:%U:%G:%m:%C@\0' | LC_ALL=C sort -z | sha256sum
}

installed_service_matches() {
  local name=$1 source=${2:-$1.container} fragment dropins
  [[ $(systemctl show -p NeedDaemonReload --value "$name.service") == no ]] || return 1
  dropins=$(systemctl show -p DropInPaths --value "$name.service") || return 1
  if [[ $name == chatbotgo-bot && $writer_gate_active == 1 ]]; then
    [[ $dropins == "$writer_gate" ]] || return 1
    check_installed_writer_gate || return 1
  else
    [[ -z $dropins ]] || return 1
  fi
  [[ $(systemctl show -p SourcePath --value "$name.service") == "$CHATBOTGO_QUADLET_DIR/$source" ]] || return 1
  fragment=$(systemctl show -p FragmentPath --value "$name.service") || return 1
  [[ -s $fragment && -s $attempt/generated/$name.service ]] || return 1
  if ! installed_fragments_match "$fragment" "$attempt/generated/$name.service"; then
    printf '[chatbotgo-redeploy] loaded Quadlet fragment disagrees with installed contract: %s\n' "$name" >&2
    return 1
  fi
}

installed_network_attachment() {
  local actual pid peer
  actual=$(podman inspect --format '{{len .NetworkSettings.Networks}} {{range $name,$endpoint := .NetworkSettings.Networks}}{{$name}} {{$endpoint.NetworkID}}{{end}}' "$1")
  [[ $actual == "1 $network $network_id" ]]
  pid=$(podman inspect --format '{{.State.Pid}}' "$1")
  [[ $pid =~ ^[1-9][0-9]*$ ]]
  peer=$(nsenter --net="/proc/$pid/ns/net" -- ip -o link show type veth |
    awk '$2 ~ /@if[0-9]+:$/ {sub(/^.*@if/,"",$2); sub(/:$/,"",$2); peer=$2; n++} END {if(n!=1) exit 1; print peer}')
  ip -o link show master "$network_interface" type veth | awk -v peer="$peer:" '$1==peer {n++} END {if(n!=1) exit 1}'
  printf '%s %s peer-ifindex=%s\n' "$1" "$actual" "$peer"
}

installed_network_snapshot() {
  local spec link invocation
  installed_service_matches chatbotgo-network chatbotgo.network
  systemctl is-active --quiet chatbotgo-network.service
  invocation=$(systemctl show -p InvocationID --value chatbotgo-network.service)
  [[ $invocation =~ ^[0-9a-f]{32}$ ]]
  spec=$(podman network inspect --format '{{.ID}} {{.Name}} {{.Driver}} {{.NetworkInterface}} {{len .Subnets}} {{range .Subnets}}{{.Subnet}} {{.Gateway}}{{end}} {{index .Options "isolate"}}' "$network")
  if [[ $spec != "$network_id $network bridge $network_interface 1 $network_subnet $network_gateway false" ]]; then
    echo '[chatbotgo-redeploy] network contract failed: Podman bridge identity' >&2
    return 1
  fi
  link=$(ip -o link show dev "$network_interface" type bridge | awk -v iface="$network_interface:" '$2==iface {sub(/:$/, "", $1); print $1}')
  if [[ ! $link =~ ^[1-9][0-9]*$ ]]; then
    echo '[chatbotgo-redeploy] network contract failed: kernel bridge identity' >&2
    return 1
  fi
  if ! ip -o -4 addr show dev "$network_interface" | awk -v cidr="$network_gateway/${network_subnet#*/}" '$4==cidr {n++} END {if(n!=1) exit 1}'; then
    echo '[chatbotgo-redeploy] network contract failed: bridge gateway address' >&2
    return 1
  fi
  printf 'network=%s ifindex=%s invocation=%s\n' "$spec" "$link" "$invocation"
}

installed_infra_snapshot() (
  set -e
  local ROOT_DIR=$PROTECTED_ROOT CHATBOTGO_QUADLET_SOURCE_DIR="$PROTECTED_ROOT/deploy/quadlet/chat-bot-go-kakao"
  local file secret_id firewall approved=$CHATBOTGO_VALIDATED_MIGRATION_URL
  [[ $(installed_source_head "$PROTECTED_ROOT") == "$protected_rev" ]]
  require_migration_database_endpoint "$CHATBOTGO_MIGRATOR_ENV_FILE"
  [[ $approved == "$CHATBOTGO_VALIDATED_MIGRATION_URL" ]]
  installed_blob_inputs
  installed_network_snapshot
  installed_service_mcs "$attempt" chatbotgo-postgres
  installed_unit_generation chatbotgo-postgres
  installed_network_attachment chatbotgo-postgres
  systemctl is-active --quiet admin-dashboard-ingress-firewall.service
  firewall=$(systemctl show -p InvocationID --value admin-dashboard-ingress-firewall.service)
  [[ $firewall =~ ^[0-9a-f]{32}$ ]]
  printf 'firewall=%s\n' "$firewall"
  require_unchanged_chatbotgo_infra
  [[ $POSTGRES_IMAGE_ID =~ ^sha256:[a-f0-9]{64}$ && $(podman inspect --format '{{.Image}}' chatbotgo-postgres) == "${POSTGRES_IMAGE_ID#sha256:}" ]]
  [[ $CHATBOTGO_POSTGRES_CONFIG_DIGEST == "$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_POSTGRES_CONFIG_DIGEST)" ]]
  installed_mount_identity chatbotgo-postgres /docker-entrypoint-initdb.d "$ROOT_DIR/scripts/init-db"
  installed_mount_identity chatbotgo-postgres /opt/chatbotgo-postgres "$ROOT_DIR/deploy/postgres"
  installed_mount_identity chatbotgo-postgres /etc/postgresql/pg_hba.conf "$ROOT_DIR/deploy/postgres/pg_hba.conf"
  installed_mount_identity chatbotgo-postgres /run/chatbotgo/certs/iris-ca.pem "$CHATBOTGO_HOST_CERTS_DIR/iris-ca.pem"
  secret_id=$(podman secret inspect --format '{{.ID}}' "$CHATBOTGO_MIGRATION_URL_SECRET")
  [[ $secret_id =~ ^[a-zA-Z0-9]{20,64}$ ]]
  printf 'migration-secret-id=%s\n' "$secret_id"
  for file in "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE" "$CHATBOTGO_MIGRATOR_ENV_FILE" "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" "$profile"; do
    stat -Lc '%d:%i:%u:%g:%a:%s:%y:%z' "$file"
  done
  find "${protected_credentials[@]}" -printf '%p:%D:%i:%m:%U:%G:%C@\0' | LC_ALL=C sort -z | sha256sum
  printf '%s\n' "$CHATBOTGO_POSTGRES_CONFIG_DIGEST"
)

installed_worker_profile() {
  local token_file url=http://127.0.0.1:31091/metrics
  token_file=$(resolve_host_secret_file_path "$(resolve_metrics_auth_token_file "$CHATBOTGO_COMMON_ENV_FILE")")
  [[ $(curl --disable --noproxy '*' --max-time 8 -so /dev/null -w '%{http_code}' "$url") == 401 ]]
  { printf 'Authorization: Bearer '; tr -d '\r\n' <"$token_file"; printf '\n'; } |
    curl --disable --noproxy '*' --max-time 8 -fsS --header @- "$url" |
    awk -v hash="$profile_hash" '
      /^iris_stack_worker_profile_info\{/ && index($0,"profile_hash=\""hash"\"") && $NF == 1 {info++}
      /^iris_stack_worker_profile_file_match\{/ && $NF == 1 {matched++}
      /^iris_stack_worker_running_workers\{/ {print; workers++}
      END {if (info != 1 || matched != 1 || !workers) exit 1}' | LC_ALL=C sort
}

installed_writer_snapshot() {
  local source target options
  installed_unit_generation chatbotgo-bot
  installed_service_mcs "$attempt" chatbotgo-bot
  installed_network_attachment chatbotgo-bot
  [[ $(podman inspect --format '{{.Config.User}}' chatbotgo-bot) == "$CHATBOTGO_UID:$CHATBOTGO_GID" ]]
  while IFS=: read -r source target options; do
    source=${source//'${CHATBOTGO_ROOT}'/$PROTECTED_ROOT}
    [[ $options == ro,idmap || ( $target == /app/logs && $options == idmap ) ]]
    installed_mount_identity chatbotgo-bot "$target" "$source"
  done < <(sed -n 's/^Volume=//p' "$CHATBOTGO_QUADLET_DIR/chatbotgo-runtime.conf")
}

installed_app_health() {
  local endpoint
  for endpoint in health ready; do
    podman exec chatbotgo-bot /app/healthcheck "https://127.0.0.1:31001/$endpoint" >/dev/null 2>&1
  done
}

deploy_chatbotgo_installed_app() (
  attempt="$CHATBOTGO_STATE_DIR/installed-app-$REVISION" stage=preflight activation_started=0
  local old_image old_rev protected_rev old_source old_candidate secret_id network profile profile_hash head old_generation new_generation
  local started_at changed promoted_digest source post_head head_probe=migration receipt
  local network_id network_interface network_subnet network_gateway writer_gate gate_parent gate_runtime gate_lease gate_created_parent writer_gate_active=0
  local -a protected_credentials=()
  local pending="$CHATBOTGO_STATE_DIR/installed-app.pending" transition="$CHATBOTGO_STATE_DIR/installed-app.transition"
  . "$ROOT_DIR/scripts/lib/chatbotgo-installed-writer.sh"
  require_command curl
  require_command nsenter
  require_command systemd-path
  [[ $(chatbotgo_source_git "$ROOT_DIR" rev-parse "r$VERSION^{commit}") == "$REVISION" ]]
  [[ $(installed_source_head "$ROOT_DIR") == "$REVISION" ]]
  old_image=$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_IMAGE)
  old_candidate=$(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_CANDIDATE_IMAGE)
  [[ $old_image =~ ^sha256:[a-f0-9]{64}$ && $old_candidate =~ ^sha256:[a-f0-9]{64}$ && $old_image != "$CHATBOTGO_CANDIDATE_IMAGE_ID" ]]
  [[ $(podman inspect --format '{{.Image}}' chatbotgo-bot) == "${old_image#sha256:}" && $(chatbotgo_image_id "$old_image") == "$old_image" ]]
  old_rev=$(container_image_label "$old_image" org.opencontainers.image.revision)
  protected_rev=$(installed_source_head "$PROTECTED_ROOT")
  [[ $old_rev =~ ^[a-f0-9]{40}$ && $old_rev != "$REVISION" ]]
  chatbotgo_source_git "$ROOT_DIR" merge-base --is-ancestor "$protected_rev" "$old_rev"
  chatbotgo_source_git "$ROOT_DIR" merge-base --is-ancestor "$old_rev" "$REVISION"
  old_source=$PROTECTED_ROOT
  if [[ $protected_rev != "$old_rev" ]]; then
    local prior="$CHATBOTGO_STATE_DIR/installed-app-$old_rev"
    [[ $(tail -n1 "$prior/stages") == *' accepted' && $(<"$prior/candidate-image") == "$old_image" ]]
    old_source=$(<"$prior/candidate-source")
    [[ $(installed_source_head "$old_source") == "$old_rev" ]]
  fi
  (
    REVISION=$old_rev
    VERSION=$(chatbotgo_source_git "$ROOT_DIR" cat-file blob "$old_rev:VERSION")
    [[ $VERSION =~ ^[0-9]+\.[0-9]+\.[0-9]+$ ]]
    CREATED=$(date -u -d "@$(chatbotgo_source_git "$ROOT_DIR" show -s --format=%ct "$old_rev")" +%Y-%m-%dT%H:%M:%SZ)
    export CREATED
    verify_container_image_provenance "$old_image"
    verify_container_image_provenance chatbotgo-bot
  )
  [[ $(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_UID) == "$CHATBOTGO_UID" && $(read_env_assignment "$CHATBOTGO_STATE_FILE" CHATBOTGO_GID) == "$CHATBOTGO_GID" ]]
  [[ $(read_env_assignment "$CHATBOTGO_STATE_FILE" TAILSCALE_BIND_IP) == "$TAILSCALE_BIND_IP" && $(read_env_assignment "$CHATBOTGO_STATE_FILE" IRIS_PEER_IPV4) == "$IRIS_PEER_IPV4" ]]
  render_chatbotgo_bot_interpolated_env
  cmp -s "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" <(printf '%s\n' "${CHATBOTGO_BOT_INTERPOLATED_LINES[@]}")
  if ! mkdir -m 0700 -- "$attempt"; then
    echo '[chatbotgo-redeploy] this release has an existing attempt; inspect its receipt, do not retry' >&2
    return 1
  fi
  exec {activation_log_fd}>&2
  trap installed_app_failure EXIT
  installed_app_stage "$stage"
  mkdir -- "$attempt/protected" "$attempt/generated"
  chatbotgo_source_git "$ROOT_DIR" archive "$protected_rev" deploy/quadlet deploy/postgres scripts/init-db | tar -x -C "$attempt/protected"
  chatbotgo_source_git "$ROOT_DIR" ls-tree -rz "$protected_rev" deploy/quadlet deploy/postgres scripts/init-db >"$attempt/protected-tree"
  verify_installed_archive_blobs
  installed_generate_units "$attempt"
  chatbotgo_source_git "$ROOT_DIR" diff --quiet "$protected_rev" "$REVISION" -- deploy/quadlet ':!deploy/quadlet/chat-bot-go-kakao/chatbotgo-migrator.conf'
  diff -u <(grep -v '^Environment=DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime$' "$CHATBOTGO_QUADLET_SOURCE_DIR/chatbotgo-migrator.conf") \
    <(grep -v '^Environment=DB_MIGRATE_RUNTIME_ROLE=chatbot_runtime$' "$CHATBOTGO_QUADLET_DIR/chatbotgo-migrator.conf") >/dev/null
  network=$(sed -n 's/^NetworkName=//p' "$CHATBOTGO_QUADLET_DIR/chatbotgo.network")
  [[ $network =~ ^[a-zA-Z0-9_-]+$ ]]
  network_id=$(podman network inspect --format '{{.ID}}' "$network")
  network_interface=$(sed -n 's/^InterfaceName=//p' "$CHATBOTGO_QUADLET_DIR/chatbotgo.network")
  network_subnet=$(sed -n 's/^Subnet=//p' "$CHATBOTGO_QUADLET_DIR/chatbotgo.network")
  network_gateway=$(sed -n 's/^Gateway=//p' "$CHATBOTGO_QUADLET_DIR/chatbotgo.network")
  [[ $network_id =~ ^[0-9a-f]{64}$ && $network_interface =~ ^[a-zA-Z0-9_-]{1,15}$ && -n $network_subnet && -n $network_gateway ]]
  while IFS= read -r source; do protected_credentials+=("$source"); done < <(
    sed -n 's|^Volume=\(/[^:]*\):[^:]*:ro,idmap$|\1|p' "$CHATBOTGO_QUADLET_DIR"/chatbotgo-{runtime,migrator}.conf | LC_ALL=C sort -u
  )
  started_at=$(podman inspect --format '{{.State.StartedAt}}' chatbotgo-bot)
  read_chatbotgo_valkey_receipt
  receipt=$CUTOVER_RECEIPT
  if [[ $receipt == absent && $CUTOVER_SOURCE =~ ^[0-9a-f]{40}$ ]]; then
    # shellcheck disable=SC2034
    CUTOVER_SECRET_ID=$(chatbotgo_import_secret_id)
    head_probe=incumbent-head
  else
    [[ -z $CUTOVER_SOURCE ]] && chatbotgo_cutover_receipt_matches "$receipt" || {
      echo '[chatbotgo-redeploy] 설치 전환에는 승인한 source run_id 또는 일치하는 완료 영수증이 필요합니다.' >&2
      return 1
    }
  fi
  [[ -n $started_at && ${#protected_credentials[@]} -gt 0 ]]
  changed=$(find "${protected_credentials[@]}" "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE" "$CHATBOTGO_BOT_INTERPOLATED_ENV_FILE" "$CHATBOTGO_MIGRATOR_ENV_FILE" \
    \( -type l -o -newerct "$started_at" \) -print -quit)
  [[ -z $changed ]]
  profile="$(sed -n 's|^Volume=\([^:]*\):/run/chatbotgo/worker-profile:ro,idmap$|\1|p' "$CHATBOTGO_QUADLET_DIR/chatbotgo-runtime.conf")/stack-worker-profile.json"
  [[ $profile != /stack-worker-profile.json && -f $profile && ! -L $profile ]]
  cp -- "$profile" "$attempt/incumbent-profile.json"
  profile_hash=$(sha256sum <"$attempt/incumbent-profile.json"); profile_hash=${profile_hash%% *}
  cp -p -- "$CHATBOTGO_STATE_FILE" "$attempt/incumbent.env"
  awk -v image="$CHATBOTGO_CANDIDATE_IMAGE_ID" -v incumbent="$old_image" '/^CHATBOTGO_IMAGE=/{a++; print "CHATBOTGO_IMAGE=" image; next} /^CHATBOTGO_CANDIDATE_IMAGE=/{b++; if ($0 == "CHATBOTGO_CANDIDATE_IMAGE=" incumbent) $0="CHATBOTGO_CANDIDATE_IMAGE=" image} {print} END{if(a!=1 || b!=1) exit 1}' \
    "$attempt/incumbent.env" >"$attempt/promoted.env"
  promoted_digest=$(sha256sum <"$attempt/promoted.env")
  printf '%s\n' "$old_source" "$old_rev" "$old_image" "$profile_hash" >"$attempt/incumbent"
  printf '%s\n' "$ROOT_DIR" >"$attempt/candidate-source"
  printf '%s\n' "$CHATBOTGO_CANDIDATE_IMAGE_ID" >"$attempt/candidate-image"
  installed_infra_snapshot >"$attempt/infra.before"
  secret_id=$(sed -n 's/^migration-secret-id=//p' "$attempt/infra.before")
  installed_writer_snapshot >"$attempt/writer.before"
  old_generation=$(head -n1 "$attempt/writer.before")
  installed_app_health
  installed_worker_profile >"$attempt/workers.before"
  stage=pre-stop-head
  head=$(installed_head "$attempt" "$network_id" "$secret_id" "$stage" "$head_probe")
  stage=provider-and-transport-preflight
  installed_app_stage "head-before-stop-$head"
  installed_app_probe "$attempt" "$network_id" runtime-db >/dev/null 2>&1
  installed_app_probe "$attempt" "$network_id" providers >/dev/null 2>&1
  installed_infra_snapshot >"$attempt/infra.pre-stop"
  cmp -s "$attempt/infra.before" "$attempt/infra.pre-stop"
  installed_writer_snapshot >"$attempt/writer.pre-stop"
  cmp -s "$attempt/writer.before" "$attempt/writer.pre-stop"
  cmp -s "$attempt/incumbent.env" "$CHATBOTGO_STATE_FILE"
  cmp -s "$profile" "$attempt/incumbent-profile.json"
  stage=preparing-writer-policy
  prepare_installed_writer_gate
  ln -sT -- "${attempt##*/}" "$transition"
  installed_app_stage "$stage"
  publish_installed_writer_gate
  writer_gate_active=1
  installed_infra_snapshot >"$attempt/infra.before-stop"
  cmp -s "$attempt/infra.before" "$attempt/infra.before-stop"
  installed_writer_snapshot >"$attempt/writer.before-stop"
  cmp -s "$attempt/writer.before" "$attempt/writer.before-stop"
  stage=stop-requested
  mv -T -- "$transition" "$pending"
  installed_app_stage "$stage"
  [[ $(installed_unit_generation chatbotgo-bot) == "$old_generation" && $(podman inspect --format '{{.Image}}' chatbotgo-bot) == "${old_image#sha256:}" ]]
  stop_chatbotgo_writer
  require_chatbotgo_writer_absent
  stage=writer-held
  installed_app_stage "$stage"
  installed_infra_snapshot >"$attempt/infra.held"
  cmp -s "$attempt/infra.before" "$attempt/infra.held"
  stage=post-stop-head
  post_head=$(installed_head "$attempt" "$network_id" "$secret_id" "$stage" "$head_probe")
  [[ $post_head == "$head" ]]
  installed_app_stage "head-after-stop-$head"
  verify_postgres_runtime_role <"$attempt/protected/deploy/postgres/chatbotgo-postgres-runtime-check.sh"
  installed_infra_snapshot >"$attempt/infra.post-stop"
  cmp -s "$attempt/infra.before" "$attempt/infra.post-stop"
  cmp -s "$profile" "$attempt/incumbent-profile.json"
  cmp -s "$attempt/incumbent.env" "$CHATBOTGO_STATE_FILE"
  require_chatbotgo_writer_absent
  [[ $(clean_git_source_revision "$ROOT_DIR" 'candidate app') == "$REVISION" ]]
  if [[ $head_probe == incumbent-head ]]; then
    stage=migration
    installed_app_stage "$stage"
    installed_app_probe "$attempt" "$network_id" apply "$secret_id" </dev/null >/dev/null 2>&1
    stage=verify-migrated-head
    post_head=$(installed_head "$attempt" "$network_id" "$secret_id" "$stage")
    [[ ${post_head%%:*} == "${head%%:*}" ]]
    installed_app_stage "head-after-migration-$post_head"
    stage=valkey-import
    installed_app_stage "$stage"
    complete_chatbotgo_valkey_cutover
    installed_infra_snapshot >"$attempt/infra.imported"
    cmp -s "$attempt/infra.before" "$attempt/infra.imported"
  fi
  require_chatbotgo_writer_absent
  require_chatbotgo_cutover_receipt
  installed_app_stage cutover-receipt-verified
  stage=publishing-image
  installed_app_stage "$stage"
  mv -T -- "$attempt/promoted.env" "$CHATBOTGO_STATE_FILE"
  sync -f "$CHATBOTGO_STATE_FILE"
  activation_started=1
  stage=unmask
  systemctl unmask chatbotgo-bot.service
  local slot_status=0 active jobs
  podman container exists chatbotgo-bot || slot_status=$?
  active=$(systemctl show -p ActiveState --value chatbotgo-bot.service)
  jobs=$(systemctl list-jobs --no-legend --no-pager chatbotgo-bot.service)
  [[ $slot_status == 1 && ( $active == inactive || $active == failed ) && -z $jobs ]]
  check_installed_writer_gate
  stage='start-job'
  installed_app_stage "$stage"
  mkdir -m 0700 -- "$gate_runtime/permit"
  LC_ALL=C SYSTEMD_COLORS=0 SYSTEMD_LOG_LEVEL=info systemctl start --show-transaction --job-mode=fail chatbotgo-bot.service 2>&1 |
    awk '$1=="Enqueued" && $2=="anchor" && $3=="job" && $5=="chatbotgo-bot.service/start." {print $4; fflush()}' >"$attempt/start.job"
  installed_start_generation >"$attempt/start.generation"
  new_generation=$(<"$attempt/start.generation")
  stage=candidate-metadata
  verify_chatbotgo_candidate_container >/dev/null 2>&1
  stage=readiness
  installed_app_health
  stage=loaded-profile
  installed_worker_profile >"$attempt/workers.after"
  cmp -s "$attempt/workers.before" "$attempt/workers.after"
  stage=final-generation
  installed_writer_snapshot >"$attempt/writer.after"
  [[ $(head -n1 "$attempt/writer.after") == "$new_generation" ]]
  installed_infra_snapshot >"$attempt/infra.after"
  cmp -s "$attempt/infra.before" "$attempt/infra.after"
  cmp -s "$profile" "$attempt/incumbent-profile.json"
  [[ $(sha256sum <"$CHATBOTGO_STATE_FILE") == "$promoted_digest" ]]
  [[ $(chatbotgo_image_id "$old_image") == "$old_image" && $(installed_source_head "$old_source") == "$old_rev" ]]
  [[ $(installed_start_generation) == "$new_generation" ]]
  installed_app_stage acceptance-proven
  mv -T -- "$pending" "$transition"
  sync -f "$attempt"
  release_accepted_writer_gate
  writer_gate_active=0
  [[ $(installed_start_generation) == "$new_generation" ]]
  installed_writer_snapshot >"$attempt/writer.restored-policy"
  cmp -s "$attempt/writer.after" "$attempt/writer.restored-policy"
  installed_infra_snapshot >"$attempt/infra.restored-policy"
  cmp -s "$attempt/infra.before" "$attempt/infra.restored-policy"
  cp -- "$gate_runtime/invocation" "$attempt/start.permit-invocation"
  exec {gate_lease}>&-
  rm -- "$gate_runtime/invocation" "$gate_runtime/lease"
  rmdir -- "$gate_runtime"
  installed_app_stage accepted
  trap - EXIT
  rm -- "$transition"
  sync -f "$attempt"
)
