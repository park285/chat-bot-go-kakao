# 릴리즈 버전 관리

ChatBotGo의 현재 릴리즈 버전 단일 기준은 저장소 루트의 `VERSION`입니다. 값은 `v` 접두사
없는 안정 SemVer `MAJOR.MINOR.PATCH` 형식으로 관리하며 Git tag에는 `r` 접두사를 붙입니다(`r<version>`).
배포 build metadata와 container image label도 이 값을 사용합니다.

## 번호 재시작

스택 전체 결정으로 앱 버전 번호를 1.0.0부터 다시 시작합니다. 다음 릴리즈가 `VERSION` 1.0.0이고 tag는 `r1.0.0`입니다.
그때까지 `VERSION`은 직전 릴리즈 값을 그대로 둡니다. 기존 `v<version>` tag와 `CHANGELOG.md`의 `## v<version>` 절은
이전 번호 체계의 기록으로 남기고, 새 tag를 `v` 접두사로 만들지 않습니다. 두 체계의 번호는 겹치므로 버전 숫자만으로
신구를 비교하지 않고 tag 접두사나 Git 계보로 구분합니다.

## 릴리즈 시점

- 버전과 tag는 실제로 배포하거나 게시할 artifact를 만들 때만 올립니다. PR을 병합할 때마다 올리지 않습니다.
- 병합한 변경은 `CHANGELOG.md`의 `미출시`에 누적하고, 배포할 때 직전 릴리즈 이후의 변경 전체를 한 버전으로 묶습니다.
- 같은 배포에서 버전을 연달아 만들지 않습니다. tag 전 검증에서 찾은 결함은 같은 버전 안에서 고칩니다.
- 배포 artifact가 달라지지 않는 변경(문서, 시험, CI, 개발 도구)은 버전을 올리지 않습니다.

## 버전 변경 기준

- `MAJOR`: 스택 밖 사용자나 운영자가 직접 조치해야 하는 비호환 변경에만 씁니다. 운영 설정 형식의 단절과 되돌릴 수 없는 저장소 migration이 해당합니다. Iris가 보내는 webhook 계약 변경은 Iris와 배포 순서로 맞추므로 `MINOR`입니다.
- `MINOR`: 기능 추가, 그리고 배포 순서로 맞출 수 있는 스택 내부 계약 변경입니다.
- `PATCH`: 하위 호환 수정, 보안·운영 안정화, 의존성 갱신입니다.
- 단계 판단이 갈리면 낮은 단계를 고릅니다.

## 릴리즈 절차

1. `VERSION`을 변경합니다.
2. `CHANGELOG.md`의 `미출시` 항목을 `## r<version> - YYYY-MM-DD` 구간으로 옮기고, 이 버전과 tag가
   붙은 최근 두 버전까지 남기고 그보다 오래된 구간은 지웁니다. 그 사이에 tag 없이 준비만 된 구간은 세지 않고 남깁니다.
3. 저장소의 pre-push gate를 `FULL_PRE_PUSH=true`로 통과시킵니다. 릴리즈 commit은 `VERSION`·Markdown만 바꾸므로
   이 값이 없으면 문서 전용 경로로 끝납니다. 릴리즈 버전·CHANGELOG는 변경 검토에서 확인합니다.
4. 검증된 릴리즈 commit을 `main`에 반영하고 반영된 `main` commit의 SHA를 기록합니다. squash 병합은 SHA가
   달라지므로 그 commit의 tree가 검증한 tree와 같은지 확인하고, 다르면 그 commit에서 2단계부터 다시 진행합니다.
5. tag를 만들기 전에 그 commit의 깨끗한 checkout에서 `scripts/chatbotgo-redeploy.sh`의 `build_chatbotgo_candidate_image`와
   같은 인자(`podman build --platform <대상 호스트 플랫폼> -f deploy/docker/Dockerfile --target bot`과 `VERSION`, 전체 commit SHA인
   `REVISION`, `git show -s --format=%ct`를 UTC `%Y-%m-%dT%H:%M:%SZ`로 바꾼 `CREATED` build-arg)로 운영 이미지를 빌드합니다.
   `podman create`로 만든 컨테이너에서 `/app/chat-bot`을 꺼내 `go version -m`으로 읽고 `deploy/README.md`의 일곱 게시 모듈
   버전·checksum과 일치하는지 확인합니다. 실패하면 같은 `VERSION`에서 고친 뒤 2단계부터 다시 진행합니다.
6. tag 생성·push 승인을 받고 같은 이름의 tag가 로컬과 원격에 없는지 확인한 뒤, 4단계에서 기록한 `main`
   commit에 annotated tag `r<version>`을 만들어 승인된 publish 절차로 push합니다. 배포는 `r<VERSION>` tag가 가리키는 commit의 깨끗한 checkout에서만 합니다. 릴리즈 사이의 `main`은 직전 릴리즈의 `VERSION`을 그대로 가지므로 tag 없는 commit을 그 이름으로 배포하지 않습니다.

지운 구간은 `CHANGELOG.md`의 Git 이력과 tag에 남습니다. tag가 없는 과거 버전에 추정 SemVer나 새 tag를 소급해서 붙이지 않습니다.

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
- 공용 lint 매트릭스는 빌드 구성별로 `GOCACHE` 아래에 Go 빌드 캐시와 golangci-lint 분석 캐시를 분리합니다.
- GitHub Actions의 `ci`는 `main` 대상 PR과 수동 실행에서 돌며, 그 `fast-gate`가 `main` ruleset의 required check입니다.
  `security`는 수동 실행 전용입니다. `ci`는 shell 구문·gofmt만 검사하므로 Go 의존성
  캐시를 복원·저장하지 않습니다. shell 구문을 먼저 검사해 오류가 있으면 Go 준비 전에
  중단합니다. `security`는 Go와 Python을 준비하고 로컬 pre-push와 같은 경로로 govulncheck를 실행합니다.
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
  검사기 자체 테스트, 게이트 결과 캐시·증명 파일을 추가하지 않습니다. 릴리즈 문서 정합성과
  문서 식별자 재등장 검사는 게이트에서 제외합니다.

