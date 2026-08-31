# docs/ 배치 규칙

`docs/` 트리의 소유·배치 계약. 기계 경계는 저장소 `.gitignore`의 `docs/` 규칙과 함께 동작한다.

## 디렉터리

| 경로 | 용도 |
|---|---|
| `current/` | 현행 운영 SSOT — `architecture/`, `runbooks/` 하위로 목적별 배치 |
| `archive/` | 종료·역사 문서. 완결된 감사/계획/사건 기록은 여기로 이동하고 historical body는 보존한다. 현재 owner를 가리키는 짧은 archived status header는 허용 |
| `agent-workflows/`, `superpowers/` | LLM 산출물 — 기본적으로 gitignored 로컬 전용. 과거에 게시된 exact evidence 예외만 `tracked-local-docs.allowlist`가 열거 |
| `chatbot_tree_refactor_plan/`, `http3_migration_plan_pages/` | 종료된 계획 번들 — 역사 보존용, 신규 문서 추가 금지 |

## docs/ 최상위 느슨한 파일

live 계약·기능 문서·runbook만 허용한다(예: `RELEASE_VERSIONING.md`, `MENTION_INBOX.md`, `native-web-search.md`, `iris-file-replies.md`, `current/runbooks/designated-user-names.md`). 문서가 종료 상태(`Status: archived`, 완료된 마이그레이션 산출물 등)가 되면 `archive/`로 이동하고, gitignored 문서라면 `.gitignore`의 대응 glob도 새 경로로 함께 갱신한다.

## 이동 시 규칙

1. 이동과 참조 수정(`docs/` 내부 상대 링크 포함)은 같은 커밋으로 묶는다.
2. `archive/` 내부 문서의 historical body와 옛 경로 참조는 보존한다. 현재 owner를 가리키는 archived status header와 이번 이동으로 새로 깨지는 링크만 갱신한다.
3. gitignored 경로 이동 시 `git mv`가 아니라 plain `mv` + glob 갱신을 사용한다.

## ignored tree의 게시 예외

`docs/agent-workflows/`와 `docs/superpowers/`는 신규 파일을 계속 ignore합니다. 이미 게시되어 durable
증거로 남은 파일만 `tracked-local-docs.allowlist`에 exact path로 기록합니다. 새 glob이나 디렉터리 단위
예외를 추가하지 않으며, `scripts/docs_tree_contract_test.sh`가 tracked set과 allowlist의 동등성을 검사합니다.
