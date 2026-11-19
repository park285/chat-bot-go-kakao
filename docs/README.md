# docs/ 배치 규칙

`docs/` 트리의 소유·배치 계약. 기계 경계는 저장소 `.gitignore`의 `docs/` 규칙과 함께 동작한다.

## 디렉터리

| 경로 | 용도 |
|---|---|
| `current/` | 현행 운영 SSOT — `architecture/`, `runbooks/` 하위로 목적별 배치 |
| `incidents/` | 장애 원인과 복구 기록 |
| `agent-workflows/`, `superpowers/` | 에이전트 작업 산출물. Git 추적에서 제외하고 로컬에서만 사용한다. |

## docs/ 최상위 느슨한 파일

현행 계약·기능 문서·운영 지침만 허용한다(예: `RELEASE_VERSIONING.md`, `MENTION_INBOX.md`, `native-web-search.md`, `iris-file-replies.md`, `current/runbooks/designated-user-names.md`). 폐기한 문서는 Git 이력에서 확인한다.

## 이동 시 규칙

1. 이동과 참조 수정(`docs/` 내부 상대 링크 포함)은 같은 커밋으로 묶는다.
2. Git 추적에서 제외한 경로를 옮길 때는 `git mv` 대신 `mv`를 사용하고 `.gitignore`의 대응 패턴도 갱신한다.

`docs/agent-workflows/`와 `docs/superpowers/`에는 새 파일이나 디렉터리를 추적하기 위한 예외를 추가하지 않는다.
