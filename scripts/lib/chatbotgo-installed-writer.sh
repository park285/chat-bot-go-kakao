#!/usr/bin/env bash

claim_installed_writer_start() {
  local dir=$1 boot=$2 fd rc=0
  [[ $(</proc/sys/kernel/random/boot_id) == "$boot" && ${INVOCATION_ID:-} =~ ^[0-9a-f]{32}$ ]]
  [[ -d $dir/permit && -f $dir/lease && ! -e $dir/invocation ]]
  exec {fd}<"$dir/lease"
  flock -n -E 73 "$fd" || rc=$?
  [[ $rc == 73 ]]
  rmdir -- "$dir/permit"
  (set -o noclobber; printf '%s\n' "$INVOCATION_ID" >"$dir/invocation")
}

if [[ ${BASH_SOURCE[0]} == "$0" ]]; then
  set -euo pipefail
  [[ $# == 3 && $1 == claim ]]
  claim_installed_writer_start "$2" "$3"
  exit 0
fi

prepare_installed_writer_gate() {
  local config runtime
  config=$(systemd-path system-configuration)
  runtime=$(systemd-path system-runtime)
  gate_parent="$config/systemd/system/chatbotgo-bot.service.d"
  writer_gate="$gate_parent/90-chatbotgo-installed-app.conf"
  [[ ! -e $writer_gate && ! -L $writer_gate && ! -L $gate_parent ]]
  [[ $(realpath -e -- "${gate_parent%/*}") == "${gate_parent%/*}" && $(realpath -e -- "$runtime") == "$runtime" ]]
  [[ $(systemctl show -p Restart --value chatbotgo-bot.service) == always ]]
  [[ -z $(systemctl show -p DropInPaths --value chatbotgo-bot.service) ]]
  gate_runtime=$(mktemp -d "$runtime/chatbotgo-installed.XXXXXXXX")
  [[ $gate_runtime =~ ^/[a-zA-Z0-9_./-]+$ && $ROOT_DIR =~ ^/[a-zA-Z0-9_./-]+$ ]]
  exec {gate_lease}>"$gate_runtime/lease"
  flock -n "$gate_lease"
  {
    printf '[Unit]\nConditionPathIsDirectory=%s/permit\n' "$gate_runtime"
    printf '[Service]\nRestart=no\nRestartForceExitStatus=\n'
    printf 'ExecCondition=/usr/bin/bash -p %s/scripts/lib/chatbotgo-installed-writer.sh claim %s %s\n' "$ROOT_DIR" "$gate_runtime" "$(</proc/sys/kernel/random/boot_id)"
  } >"${attempt:?installed attempt directory required}/writer-policy.conf"
}

publish_installed_writer_gate() {
  local tmp
  gate_created_parent=0
  if [[ ! -d $gate_parent ]]; then mkdir -m 0755 -- "$gate_parent"; gate_created_parent=1; fi
  [[ $(stat -c '%u:%a' "$gate_parent") == "$EUID:755" ]]
  tmp=$(mktemp "$gate_parent/.chatbotgo-installed.XXXXXXXX")
  install -Z -m 0644 -- "$attempt/writer-policy.conf" "$tmp"
  stat -c '%d:%i:%u:%a' "$tmp" >"$attempt/writer-policy.identity"
  ln -T -- "$tmp" "$writer_gate"
  rm -- "$tmp"
  sync -f "$gate_parent"
  systemctl daemon-reload
  check_installed_writer_gate
}

check_installed_writer_gate() {
  local forced
  [[ -f $writer_gate && ! -L $writer_gate && $(stat -c '%d:%i:%u:%a:%h' "$writer_gate") == "$(<"$attempt/writer-policy.identity"):1" ]] || return 1
  cmp -s "$writer_gate" "$attempt/writer-policy.conf" || return 1
  [[ $(systemctl show -p DropInPaths --value chatbotgo-bot.service) == "$writer_gate" ]] || return 1
  [[ $(systemctl show -p NeedDaemonReload --value chatbotgo-bot.service) == no && $(systemctl show -p Restart --value chatbotgo-bot.service) == no ]] || return 1
  forced=$(systemctl show -p RestartForceExitStatus --value chatbotgo-bot.service) || return 1
  [[ -z $forced ]]
}

release_accepted_writer_gate() {
  local dropins
  check_installed_writer_gate
  rm -- "$writer_gate"
  if (( gate_created_parent )); then rmdir -- "$gate_parent"; fi
  sync -f "${gate_parent%/*}"
  systemctl daemon-reload
  dropins=$(systemctl show -p DropInPaths --value chatbotgo-bot.service)
  [[ -z $dropins && $(systemctl show -p Restart --value chatbotgo-bot.service) == always ]]
}
