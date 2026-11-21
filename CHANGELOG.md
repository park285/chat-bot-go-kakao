# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 다음 릴리즈부터 번호를 1.0.0으로 다시 시작하며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- 새 기준선의 스키마 스냅샷 golden(`internal/storage/dbmigrate/testdata/schema_snapshot.golden.sql`)과 그 비교 시험을 제거했습니다. 스냅샷 SQL은 유지하며 계보 검증은 legacy를 고정 commit의 golden과, 같은 실행의 다른 DB를 fresh 스냅샷과 비교합니다. 운영 catalog 대조의 기준은 운영과 같은 major에서 새로 만든 DB의 스냅샷입니다. 적용 SQL 원문 고정(`applied_migrations.sha256`)은 그대로입니다.
- **PostgreSQL 19:** 시험·검증 이미지를 `postgres:19.0-alpine`(digest 고정)으로 올리고, Quadlet의 `io_workers`(PG 19에서 제거)를 `io_min_workers=3`·`io_max_workers=8`로 바꿉니다. 데이터 볼륨은 새 `chat-bot-go-kakao_pgdata19`(`chatbotgo-pgdata19.volume`)이고 계약 SQL은 `00-assert-pg19-runtime.sql`·`pg19-runtime-contract.sql`입니다. 18 데이터는 재배포 스크립트의 `--pg-major-upgrade`가 dump/restore로 옮기며, 역할·설정·권한·스키마·행 지문이 원본과 같아야 설치를 확정합니다. 기존 볼륨과 dump는 롤백용으로 남깁니다. 기존 배포에 새 볼륨이 없으면 일반 재배포는 `ALLOW_PG_IMAGE_SWAP=1`이어도 writer 정지 전에 거부합니다. installed-app 교체의 runtime·migration 수납 검사는 PostgreSQL major 19를 요구합니다. 정본 PostgreSQL은 Hololive `bb353a73` recipe 빌드(`iris-stack-postgres:19.0-gosu-bb353a736…`, gosu `go1.27.4`)이며 provenance 검사도 이 revision을 요구합니다. inbox 백로그 스냅샷 계획 시험은 PG 19 플래너가 고르는 `idx_iris_webhook_inbox_pending_age` 부분 인덱스도 종료 행을 읽지 않는 계획으로 받아들입니다.
- 버전 번호를 다음 릴리즈부터 1.0.0으로 다시 시작하고 tag를 `r<version>`으로 씁니다. 재배포와 installed-app 교체는 `r<VERSION>` annotated tag가 HEAD를 가리킬 때만 진행합니다.
- 빌드, 수동 pre-commit 검사, 전체 pre-push, 수동 보안 워크플로에서 스택 공용 resolver로 golangci-lint와 govulncheck를 준비합니다. 두 도구의 버전은 pre-push 게이트에 고정하고 실행 파일을 바꾸는 환경 변수는 거부합니다.
- 공용 lint 매트릭스는 빌드 제약에서 도출한 구성마다 모듈 전체(`./...`)와 해당 독립 도구를 검사하고, 추적 중인 수기 Go 파일이 검사 범위에서 빠지면 실패합니다. 수동 pre-commit 검사의 `patch` 모드는 스테이징된 트리를 독립 Git 저장소에 복원합니다. 두 모드 모두 외부 `GOFLAGS`의 테스트 필터를 배제하고 privacylog 테스트를 실행하며, 매트릭스 실행 전에 호출자의 Git 인증 설정으로 의존성을 받습니다.
- 공용 lint 설정이 `unsafe` import를 거부합니다(depguard). 이 저장소에는 현재 `unsafe` 사용이 없습니다.

## v13.0.1 - 2026-11-19

- `--no-build --installed-app-only`를 추가했습니다. 릴리스 checkout·후보 OCI는 교체하되 기존 PostgreSQL·PgBouncer·Quadlet·로그의 소스와 마운트는 옮기지 않습니다. v12.1.0의 52개 완료 원장 또는 실제 신규 기준선 head만 writer 정지 전후에 같은 자격과 후보의 `db-migrate --verify`로 수용합니다. migration 실행, 비밀 재발급, role 정합, 인프라 재기동은 없습니다.
- 앱 전환은 동일 bridge·네트워크 서비스와 실제 컨테이너 연결을 확인합니다. 수용 전에는 writer 전용 systemd 정책이 재부팅 기동·자동 restart를 막고, 해당 부팅에서 살아 있는 배포자의 일회용 허가로만 후보를 시작합니다. 이전 이미지·checkout·프로필과 시도 영수증을 보존합니다. 병합될 수 있는 start job을 단독 소유 증거로 해석하지 않으며 결과 불명 시 보상 정지·재시도·롤백을 하지 않습니다. `--app-only`와 `--resume-activation`의 범위는 그대로입니다.

## v13.0.0 - 2026-11-19

- 새 PostgreSQL 설치는 `0055_chatbotgo_baseline.sql` 하나만 실행합니다. 0054까지 완료한 DB는 52개의 기존 영수증과 실제 스키마를 읽기 전용으로 검증하고 데이터와 적용 시각을 유지합니다. `db-migrate --verify`는 빈 DB·부분 적용·혼합 이력·손상된 스키마를 거부합니다.
- 옛 SQL은 이전 릴리스에 보존하고 현재 이미지와 주석 검사 예외에서 제거합니다. 부분 적용 DB는 해당 시점의 데이터와 선행 조건을 확인한 뒤 기존 릴리스로 마저 적용합니다. 새 기준선 DB에 구 migrator를 실행하지 않습니다.

## v12.1.0 - 2026-11-19

- **Iris 웹훅:** Valkey nonce 저장소를 독립 모듈 `github.com/park285/iris-client-go/adapters/valkeydedup v1.0.0`에서 가져옵니다. 루트 SDK는 `v5.2.1`을 유지합니다. 운영 바이너리의 버전·checksum 대조에 어댑터를 포함하며, 개발용 이미지에서만 sibling 소스로 대체합니다. 웹훅 서명과 nonce 중복 거부 동작은 바뀌지 않습니다.
- **Go 의존성:** OpenAI SDK v3.100.0 → v3.103.0, Google GenAI v1.77.0 → v1.79.1, Valkey 클라이언트 v1.0.79 → v1.0.80, `golang.org/x/net` v0.62.0 → v0.63.0으로 갱신합니다. GenAI의 Gemini API 기본 버전이 바뀌어도 앱은 `v1beta`를 명시하고, Vertex는 기존처럼 일반 요청에 `v1`, agentic 영상 요청에 `v1beta1`을 지정합니다. Go 1.27.4·컨테이너 베이스 이미지·DB 스키마는 그대로입니다. 의존성 변경의 Fallback delta: none.
- **CI:** PR 검사와 수동 보안 검사의 `actions/setup-go`를 v7.0.0 → v7.1.0의 전체 커밋 SHA로 갱신합니다. 두 워크플로는 계속 `go.mod`에서 Go 버전을 읽습니다.
- **agentic 영상 모델 목록 제거·거절 시 static 재생성:** 5분 이상 영상은 모델 목록(`SupportsAgenticVideo`) 없이 먼저 agentic으로 보냅니다. 공급자가 출력 전에 `400 INVALID_ARGUMENT`(`Agentic video processing is not enabled`)로 거절하면 모든 영상을 static·프레임 상한으로 바꾸고 입력 예산을 다시 맞춘 뒤 한 번만 다시 생성합니다. context window가 해석되는 모델(등록 모델, `gemini-3.*`, `AI_MODEL_CONTEXT_WINDOWS` 지정)은 agentic 목록 등록 없이 agentic을 씁니다. context window가 없는 새 모델(예: `gemini-4-hydrogen`)의 영상 질문은 여전히 context window 등록이나 지정이 필요합니다. Fallback delta: 예외 1건. trigger는 agentic 영상 요청이 사용량·본문 없이 받은 위 거절, 제한은 질문당 static 재생성 1회와 원래 deadline, 종단은 두 번째 실패의 기존 영상 실패 처리, telemetry는 `video_agentic_rejected_switched_to_static`, 근거는 2026-11-19 Vertex 실측(미지원 4개 모델 거절, 같은 영상 static 성공)입니다. Gemini API 거절 문구는 확인하지 못했으며, 예전에 static으로 처리하던 Gemini API 3.7 Flash의 5분 이상 영상은 문구가 다르면 이제 실패합니다.
- **Gemini 4 Neon 등록·temperature 제거:** `gemini-4-neon`을 Gemini 4 모델 표에 등록합니다. 대화 압축 기준은 272,000 tokens, 입력 허용 한도는 Carbon과 같은 983,040 tokens(통합 1,048,576 − 동기 출력 65,536)입니다. 비용은 2026-11-18 UTC부터 Gemini API·Vertex global 공통 Standard 단가(입력 $3, 캐시 $0.15, thinking 포함 출력 $15 / 1M tokens)로 계산합니다. Vertex·Gemini API 생성·`CountTokens` 요청은 temperature를 더 보내지 않고 모델 기본값을 씁니다. 운영 `CHAT_MODEL`은 바꾸지 않습니다. Vertex Neon은 2026-11-19 실측에서 운영 시스템 지시가 붙은 요청에 검색 출처(`groundingChunks`)를 붙이지 않아, 출처가 structured output `sources` fallback으로만 표시됩니다. Fallback delta: none.
