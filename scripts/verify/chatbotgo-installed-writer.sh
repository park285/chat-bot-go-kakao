#!/usr/bin/env bash
set -Eeuo pipefail
umask 077
export LC_ALL=C
script=$(realpath -- "${BASH_SOURCE[0]}")
if [[ $# == 0 ]]; then
  [[ $EUID != 0 && $(hostname -s) == kapu ]]
  evidence=$(mktemp -d -- "${TMPDIR:-/tmp}/chatbotgo-writer-evidence.XXXXXXXX")
  evidence=$(realpath -- "$evidence")
  name="chatbotgo-writer-test-$(</proc/sys/kernel/random/uuid)"
  printf 'unit=%s.service\nevidence=%s\n' "$name" "$evidence"
  rc=0
  {
    sudo -n systemd-run --quiet --wait --collect --unit="$name.service" -p "User=$(id -un)" \
      -p "RuntimeDirectory=$name" -p RuntimeDirectoryMode=0700 -p Delegate=yes -p DelegateSubgroup=driver \
      -p RuntimeMaxSec=90s -p TimeoutStopSec=4s -p KillMode=control-group -p NoNewPrivileges=yes -p PrivateTmp=yes \
      -p "BindPaths=$evidence" -p StandardOutput=journal -p StandardError=journal \
      /usr/bin/bash "$script" --private "$name" "$evidence"
  } >"$evidence/launcher.stdout" 2>"$evidence/launcher.stderr" || rc=$?
  { sudo -n journalctl --boot --no-pager -q -o cat -u "$name.service"; } >"$evidence/fixture.journal"
  printf '%d\n' "$rc" >"$evidence/exit-code"
  awk '/^fixture |^PASS: /' "$evidence/fixture.journal"
  printf 'fixture exit=%s evidence=%s\n' "$rc" "$evidence"
  exit "$rc"
fi
[[ $# == 3 && $1 == --private && $EUID != 0 && $2 =~ ^chatbotgo-writer-test-[0-9a-f-]{36}$ ]]
name=$2 evidence=$3 step=delegation scenario_name=bootstrap
[[ -d $evidence && $(realpath -e -- "$evidence") == "$evidence" && $(stat -c '%u:%a' -- "$evidence") == "$EUID:700" ]]
fixture_failure() {
  local rc=$1 line=$2
  printf 'fixture failure: scenario=%s stage=%s line=%s exit=%s\n' "$scenario_name" "$step" "$line" "$rc" >>"$evidence/stages"
  printf 'fixture failure: scenario=%s stage=%s line=%s exit=%s\n' "$scenario_name" "$step" "$line" "$rc" >&2
  return "$rc"
}
trap 'fixture_failure "$?" "$LINENO"' ERR
[[ ${RUNTIME_DIRECTORY:-} == "/run/$name" && $(stat -c '%u:%a' "$RUNTIME_DIRECTORY") == "$EUID:700" ]]
scope=$(awk -F: '$1=="0" && $2=="" {print $3}' /proc/self/cgroup)
[[ $scope == */"$name.service/driver" ]]
delegation="/sys/fs/cgroup${scope%/driver}"
[[ -w $delegation && -w $delegation/cgroup.procs && -w $delegation/cgroup.subtree_control ]]
printf 'scope=%s\nruntime_mode=%s\ncontrollers=%s\n' "$scope" "$(stat -c '%u:%a' "$RUNTIME_DIRECTORY")" "$(<"$delegation/cgroup.controllers")" >"$evidence/delegation"
ROOT_DIR=$(realpath -- "${script%/*}/../..")
. "$ROOT_DIR/scripts/lib/chatbotgo-installed-writer.sh"
unset NOTIFY_SOCKET INVOCATION_ID
systemd-path() {
  case "$1" in system-configuration) printf '%s/etc\n' "$r" ;; system-runtime) printf '%s/run\n' "$r" ;; *) return 1 ;; esac
}
systemctl() {
  DBUS_SESSION_BUS_ADDRESS="unix:path=$XDG_RUNTIME_DIR/systemd/private" command systemctl --user "$@"
}
close_manager() {
  if [[ -n $manager ]]; then
    kill -KILL "$manager" 2>/dev/null || :
    wait "$manager" 2>/dev/null || :
    manager=''
  fi
}
new_manager() {
  local epoch=$1 cg="$delegation/$scenario_name-$1" deadline=$((SECONDS+6)) paths cg_seen
  step="manager-$epoch-cgroup"
  mkdir -m 0700 "$cg"
  export XDG_RUNTIME_DIR="$r/$epoch" DBUS_SESSION_BUS_ADDRESS="unix:path=$r/$epoch/bus"
  mkdir -m 0700 "$XDG_RUNTIME_DIR"
  [[ $(stat -c '%u:%a' "$XDG_RUNTIME_DIR") == "$EUID:700" && ${#XDG_RUNTIME_DIR} -lt 65 ]]
  printf 'fixture manager: scenario=%s epoch=%s runtime_bytes=%d cgroup=%s\n' "$scenario_name" "$epoch" "${#XDG_RUNTIME_DIR}" "${cg##*/}" >>"$evidence/stages"
  step="manager-$epoch-exec"
  (
    printf '%s\n' "$BASHPID" >"$cg/cgroup.procs"
    exec /usr/lib/systemd/systemd --user --unit=empty.target --log-target=console --log-level=info
  ) >"$evidence/$scenario_name.$epoch.manager.log" 2>&1 & manager=$!
  step="manager-$epoch-private-socket"
  until [[ -S $XDG_RUNTIME_DIR/systemd/private ]]; do
    (( SECONDS < deadline ))
    kill -0 "$manager"
    sleep .05
  done
  step="manager-$epoch-path-and-scope"
  paths=$(systemctl show -p UnitPath --value)
  cg_seen=$(awk -F: '$1=="0" && $2=="" {print $3}' "/proc/$manager/cgroup")
  [[ " $paths " == *" $r/etc/systemd/system "* && " $paths " == *" $r/units "* && $cg_seen == "${cg#/sys/fs/cgroup}/init.scope" ]]
  printf 'unit_path=%s\nmanager_cgroup=%s\n' "$paths" "$cg_seen" >"$evidence/$scenario_name.$epoch.manager"
}
prop() { systemctl show -p "$1" --value chatbotgo-bot.service; }
await_prop() {
  local deadline=$((SECONDS+8))
  until [[ $(prop "$1") == "$2" ]]; do (( SECONDS < deadline )); sleep .05; done
}
await_count() {
  local deadline=$((SECONDS+8))
  until [[ $(wc -l <"$r/starts") == "$1" ]]; do (( SECONDS < deadline )); sleep .05; done
}
enqueue() {
  LC_ALL=C SYSTEMD_COLORS=0 systemctl start --no-block --show-transaction --job-mode=fail chatbotgo-bot.service 2>&1 |
    tee -a "$evidence/$scenario_name.start-jobs" |
    awk '$1=="Enqueued" && $2=="anchor" && $3=="job" && $5=="chatbotgo-bot.service/start." {print $4}'
}
finish_scenario() {
  local rc=$1
  trap - ERR EXIT
  set +e
  if [[ -n $manager && -S ${XDG_RUNTIME_DIR:-}/systemd/private ]]; then
    systemctl show -p ActiveState -p SubState -p Result -p ConditionResult -p InvocationID -p NRestarts chatbotgo-bot.service >"$evidence/$scenario_name.final-unit"
  fi
  close_manager
  if [[ -f $r/starts ]]; then cp -- "$r/starts" "$evidence/$scenario_name.invocations"; fi
  printf 'fixture scenario=%s stage=%s exit=%s\n' "$scenario_name" "$step" "$rc" | tee -a "$evidence/stages"
  exit "$rc"
}

scenario() (
  local r attempt gate_parent gate_runtime gate_lease gate_created_parent writer_gate manager='' first second current
  scenario_name=$1 step=workspace
  r=$(mktemp -d /tmp/cw.XXXXXXXX)
  attempt=$r/attempt
  export HOME="$r/home" SYSTEMD_UNIT_PATH="$r/etc/systemd/system:$r/units" SYSTEMD_GENERATOR_PATH=/dev/null SYSTEMD_ENVIRONMENT_GENERATOR_PATH=/dev/null
  mkdir -p "$r/etc/systemd/system" "$r/run" "$r/units" "$attempt" "$HOME"
  exec 2> >(tee -a "$evidence/$scenario_name.driver.stderr" >&2)
  trap 'finish_scenario "$?"' EXIT
  printf '[Unit]\nDefaultDependencies=no\n' >"$r/units/empty.target"
  printf '[Unit]\nDefaultDependencies=no\nWants=chatbotgo-bot.service\nAfter=chatbotgo-bot.service\n' >"$r/units/boot.target"
  cat >"$r/worker.py" <<'PY'
import os
from pathlib import Path
import signal
import socket
import sys
import time
root = Path(sys.argv[1])
signal.signal(signal.SIGUSR1, lambda *_: os._exit(23))
with (root / 'starts').open('a') as record:
    print(os.environ['INVOCATION_ID'], file=record)
while (root / 'delay').exists():
    time.sleep(.03)
with socket.socket(socket.AF_UNIX, socket.SOCK_DGRAM) as notify:
    notify.sendto(b'READY=1', os.environ['NOTIFY_SOCKET'].replace('@', '\0', 1))
while True:
    signal.pause()
PY
  printf '[Unit]\nDefaultDependencies=no\n[Service]\nType=notify\nRestart=always\nRestartSec=100ms\nRestartForceExitStatus=23\nExecStart=/usr/bin/python3 -I -B %s/worker.py %s\n' "$r" "$r" >"$r/units/chatbotgo-bot.service"
  new_manager first
  step=incumbent-start
  systemctl start chatbotgo-bot.service
  step=writer-gate
  prepare_installed_writer_gate
  publish_installed_writer_gate
  systemctl stop chatbotgo-bot.service
  step=dependency-guard
  systemctl start boot.target
  [[ $(prop ConditionResult) == no && $(wc -l <"$r/starts") == 1 ]]
  mkdir "$gate_runtime/permit"
  if [[ $1 == abandoned ]]; then
    exec {gate_lease}>&-
    close_manager
    new_manager abandoned
    step=abandoned-restart
    systemctl start boot.target
    [[ $(prop ActiveState) == inactive && $(wc -l <"$r/starts") == 1 && ! -e $gate_runtime/invocation ]]
    mv "$gate_runtime" "$r/preboot-permit"
    close_manager
    new_manager reboot
    step=reboot-dependency
    systemctl start boot.target
    [[ $(prop ConditionResult) == no && $(wc -l <"$r/starts") == 1 ]]
    printf 'PASS: abandoned permit and fresh-manager dependency activation denied\n'
    exit 0
  fi
  touch "$r/delay"
  step='first-job'
  first=$(enqueue)
  [[ $first =~ ^[1-9][0-9]*$ ]]
  await_count 2
  step='merged-job'
  second=$(enqueue)
  [[ $second == "$first" ]]
  rm "$r/delay"
  step=invocation
  await_prop ActiveState active
  current=$(prop InvocationID)
  [[ $(<"$gate_runtime/invocation") == "$current" && $(tail -n1 "$r/starts") == "$current" && ! -e $gate_runtime/permit ]]
  printf 'PASS: two callers merged into job %s; one admitted invocation %s, no exclusive-caller claim\n' "$first" "$current"
  if [[ $1 == rejected ]]; then
    step=rejected-exit
    systemctl kill --kill-whom=main --signal=USR1 chatbotgo-bot.service
    await_prop ActiveState failed
    [[ $(prop Restart) == no && -z $(prop RestartForceExitStatus) && $(prop NRestarts) == 0 ]]
    systemctl start chatbotgo-bot.service
    [[ $(prop ConditionResult) == no && $(wc -l <"$r/starts") == 2 ]]
    printf 'PASS: failed candidate not restarted, spent permit rejects another start\n'
  else
    step=accepted-restore
    release_accepted_writer_gate
    [[ $(prop InvocationID) == "$current" && $(prop Restart) == always ]]
    systemctl kill --kill-whom=main --signal=USR1 chatbotgo-bot.service
    await_count 3
    await_prop ActiveState active
    [[ $(prop InvocationID) != "$current" && $(prop NRestarts) == 1 ]]
    systemctl stop chatbotgo-bot.service
    printf 'PASS: accepted writer kept its invocation until deliberately exited, original restart restored\n'
  fi
)
scenario abandoned
scenario rejected
scenario accepted
