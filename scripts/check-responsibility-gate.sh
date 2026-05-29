#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT_DIR"

python3 - <<'PY'
from __future__ import annotations

from pathlib import Path
import re
import sys
from collections import Counter, defaultdict

ROOT = Path('.')
PROD_FILE_MAX = int(__import__('os').environ.get('GO_RESPONSIBILITY_FILE_LIMIT', '400'))
TEST_FILE_MAX = int(__import__('os').environ.get('GO_RESPONSIBILITY_TEST_FILE_LIMIT', '400'))
FUNC_FILE_MAX = int(__import__('os').environ.get('GO_RESPONSIBILITY_FUNCS_PER_FILE_LIMIT', '40'))
METHOD_MAX = int(__import__('os').environ.get('GO_RESPONSIBILITY_METHODS_PER_TYPE_LIMIT', '40'))
STRUCT_FIELD_MAX = int(__import__('os').environ.get('GO_RESPONSIBILITY_STRUCT_FIELDS_LIMIT', '45'))
FUNC_LINES_MAX = int(__import__('os').environ.get('GO_RESPONSIBILITY_FUNC_LINES_LIMIT', '180'))

# Intentional aggregate data/config boundaries. They are owned by composition or config
# validation code and are not behavior-owning god objects.
STRUCT_FIELD_ALLOWLIST = {
    ('internal/config/config.go', 'Config'),
    ('internal/bot/service_options.go', 'Options'),
}

SKIP_PARTS = {'.git', '.claude', 'vendor', 'bin', 'artifacts', 'logs', '.tmp'}
TOP_DECL_RE = re.compile(r'^(func|type|const|var)\b')
FUNC_RE = re.compile(r'^func\s+')
METHOD_RE = re.compile(r'^func\s+\(([^)]*)\)\s+([A-Za-z_][A-Za-z0-9_]*)')
STRUCT_RE = re.compile(r'^type\s+([A-Za-z_][A-Za-z0-9_]*)\s+struct\s*{')
PACKAGE_RE = re.compile(r'^package\s+(\w+)')

failures: list[str] = []
method_counts: Counter[tuple[str, str]] = Counter()
method_files: defaultdict[tuple[str, str], list[str]] = defaultdict(list)


def is_go_file(path: Path) -> bool:
    if path.suffix != '.go':
        return False
    return not any(part in SKIP_PARTS for part in path.parts)


def rel(path: Path) -> str:
    return path.as_posix()


def package_name(lines: list[str]) -> str:
    for line in lines:
        match = PACKAGE_RE.match(line)
        if match:
            return match.group(1)
    return ''


def receiver_type(receiver: str) -> str:
    fields = receiver.strip().split()
    if not fields:
        return ''

    raw_type = fields[-1].lstrip('*')
    match = re.match(r'([A-Za-z_][A-Za-z0-9_]*)(?:\[[^\]]+\])?$', raw_type)

    return match.group(1) if match else raw_type


def top_level_chunks(lines: list[str]) -> list[tuple[int, int]]:
    starts = [idx for idx, line in enumerate(lines) if TOP_DECL_RE.match(line)]
    return [(start, starts[i + 1] if i + 1 < len(starts) else len(lines)) for i, start in enumerate(starts)]


for path in sorted(p for p in ROOT.rglob('*.go') if is_go_file(p)):
    text = path.read_text(encoding='utf-8')
    lines = text.splitlines()
    path_s = rel(path)
    line_limit = TEST_FILE_MAX if path.name.endswith('_test.go') else PROD_FILE_MAX
    if len(lines) > line_limit:
        failures.append(f'{path_s}: {len(lines)} lines exceeds {line_limit}')

    if path.name.endswith('_test.go'):
        continue

    pkg = package_name(lines)
    func_count = sum(1 for line in lines if FUNC_RE.match(line))
    if func_count > FUNC_FILE_MAX:
        failures.append(f'{path_s}: {func_count} funcs exceeds {FUNC_FILE_MAX}')

    for idx, line in enumerate(lines, 1):
        method = METHOD_RE.match(line)
        if method:
            recv = receiver_type(method.group(1))
            key = (pkg, recv)
            method_counts[key] += 1
            method_files[key].append(f'{path_s}:{idx}')

    for start, end in top_level_chunks(lines):
        first = lines[start]
        if FUNC_RE.match(first) and (end - start) > FUNC_LINES_MAX:
            failures.append(f'{path_s}:{start + 1}: function spans {end - start} lines exceeds {FUNC_LINES_MAX}: {first.strip()}')

    for idx, line in enumerate(lines):
        struct = STRUCT_RE.match(line)
        if not struct:
            continue
        name = struct.group(1)
        if '}' in line[line.find('{') + 1:]:
            fields = 0
        else:
            fields = 0
            j = idx + 1
            while j < len(lines):
                current = lines[j].strip()
                if current.startswith('}'):
                    break
                if current and not current.startswith('//'):
                    fields += 1
                j += 1
        if fields > STRUCT_FIELD_MAX and (path_s, name) not in STRUCT_FIELD_ALLOWLIST:
            failures.append(f'{path_s}: struct {name} has {fields} fields exceeds {STRUCT_FIELD_MAX}')

for (pkg, recv), count in sorted(method_counts.items(), key=lambda item: item[1], reverse=True):
    if count > METHOD_MAX:
        locations = ', '.join(method_files[(pkg, recv)][:5])
        failures.append(f'{pkg}.{recv}: {count} methods exceeds {METHOD_MAX}; first locations: {locations}')

if failures:
    print('[responsibility-gate] failed', file=sys.stderr)
    for failure in failures:
        print(f'- {failure}', file=sys.stderr)
    sys.exit(1)

print('[responsibility-gate] passed')
print(f'  production file lines <= {PROD_FILE_MAX}')
print(f'  test file lines <= {TEST_FILE_MAX}')
print(f'  funcs per production file <= {FUNC_FILE_MAX}')
print(f'  methods per receiver type <= {METHOD_MAX}')
print(f'  struct fields <= {STRUCT_FIELD_MAX} except documented data/config aggregates')
print(f'  function spans <= {FUNC_LINES_MAX} lines')
PY
