#!/usr/bin/env bash
set -euo pipefail

# 스크립트는 docs/chatbot_tree_refactor_plan/scripts/ 아래 3단계 깊이에 있으므로
# repo 루트까지 3단계 상위로 이동한다.
ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/../../.." && pwd)"
cd "$ROOT_DIR"

required_files=(
  "internal/bot/service_utils.go"
  "internal/bot/service_userlock.go"
  "internal/bot/command_dispatch.go"
  "internal/bot/service_adapters.go"
  "internal/bot/service_runtime_adapters.go"
  "internal/bot/service_session_adapters.go"
  "internal/bot/userlock/userlock.go"
  "internal/bot/userlock/memory.go"
  "internal/bot/userlock/valkey.go"
)

for f in "${required_files[@]}"; do
  if [[ ! -f "$f" ]]; then
    echo "[verify-bot-tree] required file missing: $f" >&2
    exit 1
  fi
done

forbidden_files=(
  "internal/bot/contextutil.go"
  "internal/bot/error_reply.go"
  "internal/bot/capture_queue.go"
  "internal/bot/transport_contract.go"
  "internal/bot/command_router.go"
  "internal/bot/command_jobs.go"
  "internal/bot/command_lock.go"
  "internal/bot/user_lock.go"
  "internal/bot/user_lock_memory.go"
  "internal/bot/user_lock_valkey.go"
  "internal/bot/service_user_lock.go"
  "internal/bot/controllers.go"
  "internal/bot/profile_runtime_adapter.go"
  "internal/bot/session_runtime_adapter.go"
  "internal/bot/sim_runtime_adapter.go"
  "internal/bot/answer_runtime_adapter.go"
  "internal/bot/adminchat_adapter.go"
  "internal/bot/hangang_handler.go"
  "internal/bot/convert_handler.go"
  "internal/bot/member_identity_handler.go"
)

for f in "${forbidden_files[@]}"; do
  if [[ -f "$f" ]]; then
    echo "[verify-bot-tree] forbidden file still exists: $f" >&2
    exit 1
  fi
done

if rg -n "newInMemoryUserLocker|NewValkeyUserLocker|ValkeyUserLocker" internal >/tmp/verify-bot-tree-wrapper-rg.txt; then
  echo "[verify-bot-tree] bot root userlock wrapper references remain:" >&2
  cat /tmp/verify-bot-tree-wrapper-rg.txt >&2
  exit 1
fi

if rg -n "handleMemoryToggle|handleMemoryOnCommand|handleMemoryOffCommand" internal/bot/service_runtime.go >/tmp/verify-bot-tree-runtime-memory.txt; then
  echo "[verify-bot-tree] memory command handlers remain in service_runtime.go:" >&2
  cat /tmp/verify-bot-tree-runtime-memory.txt >&2
  exit 1
fi

if rg -n "func \(s \*Service\) acquireUserLock|func \(s \*Service\) rejectUserLockFailure" internal/bot/service_runtime.go >/tmp/verify-bot-tree-runtime-lock.txt; then
  echo "[verify-bot-tree] userlock implementation remains in service_runtime.go:" >&2
  cat /tmp/verify-bot-tree-runtime-lock.txt >&2
  exit 1
fi

# 헬퍼 정의(func/const/var)만 잡는다. service_runtime.go 의 ask flow 는
# command_dispatch.go 의 enqueueCommandJob 을 호출하는 것이 정상이므로 호출은 허용한다.
if rg -n "^func (commandLockTimeout|maxCommandJobTimeout|enqueueCommandJob)\b|^(const|var) +(commandLockTimeout|maxCommandJobTimeout)\b" internal/bot/service_runtime.go >/tmp/verify-bot-tree-runtime-command.txt; then
  echo "[verify-bot-tree] command dispatch helper definitions remain in service_runtime.go:" >&2
  cat /tmp/verify-bot-tree-runtime-command.txt >&2
  exit 1
fi

adapter_lines=$(wc -l < internal/bot/service_adapters.go)
runtime_adapter_lines=$(wc -l < internal/bot/service_runtime_adapters.go)
session_adapter_lines=$(wc -l < internal/bot/service_session_adapters.go)
if (( adapter_lines > 400 )); then
  echo "[verify-bot-tree] service_adapters.go exceeds 400 lines: ${adapter_lines}" >&2
  exit 1
fi
if (( runtime_adapter_lines > 400 )); then
  echo "[verify-bot-tree] service_runtime_adapters.go exceeds 400 lines: ${runtime_adapter_lines}" >&2
  exit 1
fi
if (( session_adapter_lines > 400 )); then
  echo "[verify-bot-tree] service_session_adapters.go exceeds 400 lines: ${session_adapter_lines}" >&2
  exit 1
fi

# 어댑터 2→3파일 분할 검증: profile/session 런타임 어댑터는 service_session_adapters.go,
# answer/sim 런타임 어댑터는 service_runtime_adapters.go 에 위치해야 한다.
if ! rg -q "type serviceProfileRuntime struct" internal/bot/service_session_adapters.go \
  || ! rg -q "type serviceSessionRuntime struct" internal/bot/service_session_adapters.go; then
  echo "[verify-bot-tree] profile/session runtime adapters not in service_session_adapters.go" >&2
  exit 1
fi
if rg -qn "type serviceProfileRuntime struct|type serviceSessionRuntime struct" internal/bot/service_runtime_adapters.go; then
  echo "[verify-bot-tree] profile/session runtime adapters must not remain in service_runtime_adapters.go" >&2
  exit 1
fi
if ! rg -q "type serviceAnswerRuntime struct" internal/bot/service_runtime_adapters.go \
  || ! rg -q "type serviceSimRuntime struct" internal/bot/service_runtime_adapters.go; then
  echo "[verify-bot-tree] answer/sim runtime adapters not in service_runtime_adapters.go" >&2
  exit 1
fi

unformatted=$(gofmt -l internal/bot internal/app)
if [[ -n "$unformatted" ]]; then
  echo "[verify-bot-tree] gofmt required:" >&2
  echo "$unformatted" >&2
  exit 1
fi

go test ./internal/bot/...
go test ./internal/app/...
go test ./...
go vet ./...

if [[ -x scripts/check-responsibility-gate.sh ]]; then
  scripts/check-responsibility-gate.sh
fi

echo "[verify-bot-tree] passed"
