#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

cd "$ROOT_DIR"

git config core.hooksPath .githooks

chmod +x \
  .githooks/pre-commit \
  .githooks/commit-msg \
  .githooks/pre-push \
  scripts/build-go-binaries.sh \
  scripts/pre-commit-go-checks.sh \
  scripts/check-modern-go.sh \
  scripts/install-githooks.sh \
  scripts/chatbotgo-redeploy.sh

echo "[hooks] installed repo-managed git hooks"
echo "[hooks] core.hooksPath=$(git config --get core.hooksPath)"
echo "[hooks] pre-commit -> scripts/pre-commit-go-checks.sh"
echo "[hooks] commit-msg -> ~/.git-hooks/commit-msg (attribution policy)"
echo "[hooks] pre-push   -> ~/.git-hooks/pre-push (attribution policy)"
