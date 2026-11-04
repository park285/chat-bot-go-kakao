# 릴리즈 버전 관리

ChatBotGo의 현재 릴리즈 버전 단일 기준은 저장소 루트의 `VERSION`입니다. 값은 `v` 접두사
없는 안정 SemVer `MAJOR.MINOR.PATCH` 형식으로 관리하며 Git tag에는 `v` 접두사를 붙입니다.
배포 build metadata와 container image label도 이 값을 사용합니다.

## 버전 변경 기준

- `MAJOR`: 호환되지 않는 webhook, 설정, 저장소 또는 운영 계약 변경
- `MINOR`: 하위 호환 기능 추가
- `PATCH`: 하위 호환 수정과 보안·운영 안정화
- 문서만 바뀌고 배포 artifact가 달라지지 않으면 버전을 올리지 않습니다.

## 릴리즈 절차

1. `VERSION`을 변경합니다.
2. `CHANGELOG.md`의 `미출시` 항목을 `## v<version> - YYYY-MM-DD` 구간으로 옮깁니다.
3. 저장소의 pre-push gate를 통과시킵니다. 릴리즈 버전·CHANGELOG 검사는 항상 실행하며,
   정확한 push 범위가 `VERSION`·Markdown뿐이면 전체 Go 검증을 반복하지 않습니다.
4. 검증된 릴리즈 commit을 `main`에 반영합니다.
5. 해당 commit에 annotated tag `v<version>`을 만들고 같은 이름의 tag가 이미 없는지 확인한
   뒤 별도 승인된 publish 절차로 push합니다.

버전 관리 도입 전 이력은 `CHANGELOG.md`의 실제 날짜·commit SHA 기준점을 유지합니다.
과거 기준점에 추정 SemVer나 새 tag를 소급해서 붙이지 않습니다.

## CI 검증 범위

- `BASE_SHA`·`HEAD_SHA`는 활성 Git hook이 실제 push 범위로 전달합니다. 코드·설정·스크립트,
  `go.mod`·`go.sum` 변경이 함께 있으면 전체 게이트를 실행합니다. `docs/` 안의 실행 파일도 같습니다.
- 범위가 없으면 전체 게이트를 실행하고, 잘못된 범위는 실패시킵니다. `FULL_PRE_PUSH=true`는
  경량 분류보다 우선합니다. 활성 stack hook의 tag 발행·ref 삭제 전체 검증 정책은 유지합니다.
- 전체 게이트는 NilAway, lint, 배포 바이너리 빌드, 일반·race 테스트, 일회용 PostgreSQL 통합
  테스트, 모듈 정합성과 취약점 검사를 수행합니다. DB 테스트는 테스트마다 임시 데이터베이스를
  만들어 격리하므로 다른 패키지와 병렬로 실행하고, race 대상 패키지를 일반 테스트에서 다시
  실행하지 않습니다.
  모듈 정합성은 DB 기동·전체 분석 전에, 빌드 lint는 session race 전에 실행해 실패를 일찍
  드러냅니다. 빌드 검증 시작 전 기존 바이너리를 제거하는 계약은 유지합니다.
- golangci-lint는 자체 기본 분석 캐시를 사용합니다. 저장소별 캐시 경로·디렉터리 생성 코드는
  두지 않으며, 명시한 `GOLANGCI_LINT_CACHE`는 도구가 그대로 적용합니다.
- GitHub Actions의 `ci`는 `main` 대상 PR과 수동 실행에서 돌며, 그 `fast-gate`가 `main` ruleset의 required check입니다.
  `security`는 수동 실행 전용입니다. `ci`는 shell 구문·gofmt만 검사하므로 Go 의존성
  캐시를 복원·저장하지 않습니다. shell 구문을 먼저 검사해 오류가 있으면 Go 준비 전에
  중단합니다. `security`는 Go만 준비해 govulncheck를 실행합니다.
- SQL 검사는 `go run ./scripts/check-sql.go` 한 경로에서 migration 번호·위험한 `SET NOT NULL`,
  runtime SQL의 DDL·공유 inbox 직접 쓰기를 확인합니다. SQL 자산은 하위 디렉터리와
  `.sql.tpl`까지 순회하고, 인라인 Go 문자열·리터럴 연결은 표준 `go/parser`·`strconv.Unquote`로
  읽습니다. SQL 식별자·문자열·중첩 주석을 구분하며 migration의 dollar 본문만 내부를 검사합니다.
  동적으로 조립되는 SQL 전체를 증명하는 검사기는 아니며, 실제 DB 계약 테스트는 유지합니다.
  DB 초기화·운영 maintenance SQL과 테스트 fixture는 runtime 검사에서 제외합니다.
- Quadlet unit은 실제 생성기(`quadlet -dryrun`)로 설치 가능성과 bot·migrator·postgres의 자격 분리를 검사합니다.
  렌더링한 bot env의 보간 의미, podman env-file 호환성, 이미지 ID·platform 바인딩은 helper 함수 실행으로 확인합니다.
  재배포 순서(dry-run 뒤 설치, 사전 검사 → writer mask → migration → 이미지 교체 → unmask)와 비밀 비노출은
  가짜 podman·systemctl·quadlet으로 `chatbotgo-redeploy.sh` 전체를 실행해 확인합니다.
  역할 외 DB 자격 증명은 값과 `_FILE` 형태 모두 거부합니다. 원문 문자열·내부 배열 복사·
  SQL 작성 위치·퇴역 이름 재등장 검사는 두지 않습니다.
- 검사 추가는 기존 lint·테스트가 놓치는 제품 결함을 근거로 합니다. 문서·구현 형태 고정 검사,
  검사기 자체 테스트, 게이트 결과 캐시·증명 파일을 추가하지 않습니다. 문서의 민감 식별자
  유출 검사와 릴리즈 버전 정합성 검사는 경량 경로에서도 유지합니다.

