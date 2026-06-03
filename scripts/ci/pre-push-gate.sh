#!/usr/bin/env bash
# pre-push-gate: push 전 로컬 전용 풀 품질 게이트.
# 위임 체인: .githooks/pre-push → ~/.git-hooks/pre-push → (이 스크립트).
# GitHub CI 는 fast gate(lint + build + test, race 제외)만 담당하고,
# race 테스트·canonical build(바이너리)·responsibility/go-fix-drift 게이트 등 풀검증은 여기서 실행한다.
set -euo pipefail

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
ROOT_DIR="$(cd "${SCRIPT_DIR}/../.." && pwd)"
cd "${ROOT_DIR}"

if git rev-parse --verify origin/main >/dev/null 2>&1; then
  changed_files="$(git diff --name-only origin/main...HEAD 2>/dev/null || true)"
else
  changed_files="$(git diff --name-only HEAD~1..HEAD 2>/dev/null || true)"
fi

# docs/markdown 만 바뀐 push 는 Go 풀검증을 건너뛴다 (변경분만 검증하는 라우팅 원칙).
if [[ -n "${changed_files}" ]] && ! printf '%s\n' "${changed_files}" | grep -qvE '^(docs/|.*\.md$)'; then
  echo "[pre-push] docs-only change detected; skipping Go full gate"
  exit 0
fi

echo "════════════════════════════════════════"
echo "  chatbotgo pre-push full gate"
echo "════════════════════════════════════════"

# canonical build gate: responsibility/go-fix-drift/vet/modern-go/fmt/race(bot,session,simstate)/golangci-lint + 바이너리 빌드.
./scripts/build-go-binaries.sh

# 전체 유닛 테스트 (race 비포함 본 스위트).
echo "[pre-push] go test -count=1 ./..."
go test -count=1 ./...

echo "════════════════════════════════════════"
echo "  chatbotgo pre-push full gate passed"
echo "════════════════════════════════════════"
