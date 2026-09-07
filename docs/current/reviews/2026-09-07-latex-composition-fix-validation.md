# LaTeX 의미·변환 경계 수정 검증

`DEC-20260907-latex-markdown-semantic-preservation`, `PLN-20260907-latex-composition-fix-deploy`의 구현·검증 기록입니다. 입력과 원인 근거는 [상세 조사](2026-09-07-latex-markdown-followup-audit.md) 및 [조합·저장 경로 조사](2026-09-07-latex-markdown-composition-audit.md)에 있습니다.

## 구현 결과

- `RenderMath`는 원문 위치를 기준으로 코드·링크 목적지·참조 링크·URL과 수식을 구분합니다. 수식 내부에 임시 표식을 넣지 않아 글꼴 변환이 NUL을 생성하던 경로를 제거했습니다. NUL이 이미 있는 입력은 렌더러에서 원문을 유지하고, 답변의 표시·저장 텍스트 검증은 이를 outbox 이전에 거부합니다. 첨부 파일의 바이너리 내용에는 PostgreSQL 문자열 제약을 적용하지 않습니다.
- `RenderMathMarkdown`은 실제 답변 준비 단계와 `RenderKakao`에 연결했습니다. 변환된 수식만 Markdown 이스케이프를 적용하여 링크·표·강조로 다시 해석되지 않도록 합니다. 세션 저장 원문은 바꾸지 않습니다.
- shared-go `kakaoformat.CodeRanges`를 코드 구간 인식의 공통 구현으로 사용합니다. 인용·목록 내부 fence, 닫히지 않은 fence, 들여쓰기 코드, 여러 줄·여러 backtick code span을 보호합니다. URL 안 backtick은 코드로 바꾸지 않으며 Markdown 이스케이프는 후속 서식 처리 동안 보호한 뒤 복원합니다.
- 분수 경계, 중첩 근호 차수, 복합 장식, 노름의 이중 세로선, 행렬의 행·열·빈 셀과 중첩 환경, 텍스트 첨자의 공백, 숫자 글꼴, 합·곱 연산자, LaTeX 주석을 수정했습니다. `to`, `lim`, `implies`, `iff`, `lvert/rvert`, `lVert/rVert`, `colon`, `mathrm`를 지원합니다.
- 불완전한 `left/right`, 빈 지수 뒤의 중복 지수, 미지원 명령이 있는 근호, 실패한 느슨한 수식 블록은 원문으로 남깁니다. 설명문의 식별자는 수식으로 바꾸지 않습니다. 금액 다음 수식과 마침표·숫자 앞 수식의 변환 누락도 수정했습니다.

대표 출력은 다음과 같습니다.

| 입력 | 수정 후 평문 |
|---|---|
| `\frac12\frac34` | `1/2 · 3/4` |
| `2\frac34` | `2 3/4` |
| `\sqrt[2]{9}=3` | `√(9) = 3` |
| `\sqrt[n+1]{x}` | `root[n + 1](x)` |
| `\overline{a+b}` | `overline(a + b)` |
| `\mathbf{\$5}` | `$𝟓` |
| `x^{\text{a b}}` | `x^(a b)` |

행렬은 `( (a, b); (c, d) )`처럼 행과 셀을 구분합니다. `\boxed`의 대괄호 표현은 유지합니다. 지원 범위를 벗어난 식을 임의의 성공 결과로 대체하지 않습니다.

## 회귀와 검사

| 검사 | 관측 결과 |
|---|---|
| 기존 및 추가 plaintext/latex 회귀 | 통과 |
| 일반채팅·오픈채팅 전송 payload, 세션 원문 저장 회귀 | 통과 |
| `validation.Outputs`의 표시·저장 NUL 거부 및 정상 수식 수용 | 통과 |
| bot 변환기·출력 검증 race | 통과 |
| shared-go formatter race | 통과 |
| bot plaintext/app/bot/validation 패키지 lint | 0 issues |
| shared-go 전체 release gate | 통과 |
| 최종 소스의 격리 pre-commit·정본 빌드 | 모두 통과, amd64 바이너리 3개 생성 |
| 결정 카탈로그 및 최종 diff 검사 | 통과, 미분류 제목 0개 |

주요 명령:

```sh
# chat-bot-go-kakao
go test ./internal/platform/plaintext/... ./internal/bot/answer/validation -count=1 -timeout=60s
go test ./internal/app ./internal/bot -run 'TestAnswerMath|TestRoomAware|TestServiceRendersMath|TestServicePreservesStoredMath' -count=1 -timeout=60s
go test -race ./internal/platform/plaintext/... ./internal/bot/answer/validation -count=1 -timeout=60s
golangci-lint run ./internal/platform/plaintext/... ./internal/bot/answer/validation ./internal/app ./internal/bot

# shared-go
env -u TEST_DATABASE_URL GOWORK=off uv run --offline --no-sync bash scripts/ci/release-gate.sh
```

shared-go release gate는 SQL ownership, 구조, release provenance, 전체 lint·test·race, govulncheck, tidy diff, 생성 Unicode 테이블 검사를 실행했습니다. 호출 코드에 영향을 주는 취약점은 0개이며 호출하지 않는 모듈 수준 항목 1개가 보고됐습니다. 외부 DB URL을 제거했으므로 DB 연결을 요구하는 테스트는 실제 DB 통합 검증의 근거가 아닙니다.

퍼징은 각 10초, worker 2개로 수행했습니다.

- `FuzzRenderLaTeX`: 통과.
- `FuzzRenderMathCodePreservation`: 통과.
- `FuzzMathMarkdownMarkers`: 입력당 종료 시간과 NUL 미생성을 함께 확인했습니다. 마지막 측정은 176,060회 실행 후 통과했습니다. 이후 환경 뒤 첨자 추출에 대한 수정은 별도 회귀로 확인했습니다.

새 구간 처리에서 빈 링크 목적지와 반복된 미완성 숫자 수식의 진행 문제가 발견돼 수정했습니다. `[x]()`의 무한 루프와 `$1{` 100,000회 반복의 접미사 재검색은 각각 1초 제한에서 수정 전 실패를 재현했고, 고친 뒤 회귀 검사가 통과했습니다. 최종 구현은 빈 보호 구간을 만들지 않고 미완성 중괄호 식을 같은 접미사에서 재검색하지 않습니다.

## 정식 릴리스 검증

후속 승인으로 shared-go `716beb6f7c51c70b118411ba3aba13b1c6978472`와 `v2.6.0`을 발행했습니다. [릴리스 작업](https://github.com/park285/shared-go/actions/runs/34086837399), CI, security가 모두 성공했습니다. 다운로드한 자산의 SHA256SUMS, 모든 자산의 provenance, source archive의 SPDX 및 `gh release verify v2.6.0` 검증이 통과한 뒤 bot 의존성을 갱신했습니다. 검사에서 repository·workflow·tag·source commit과 GitHub-hosted runner를 고정했습니다.

정식 모듈을 사용하는 bot push 검사와 실제 배포 결과는 iris-stack의 `docs/agent-workflows/evidence/2026-09-07-latex-composition-release-deploy.md`에 기록합니다. 아래 격리 빌드는 정식 릴리스 이전의 구현 검증 기록입니다.

## 격리 빌드

검증 복사본은 `/var/tmp/chatbotgo-latex-validation.28RaUc`에 있습니다. Git이 추적하는 파일과 이번 비추적 소스를 복사했으며, bot 복사본의 `go.mod`에서만 shared-go를 동일 스냅샷의 절대 경로로 치환했습니다. 원본 저장소의 `go.mod/go.sum`과 Git refs는 변경하지 않았습니다. 검사 도구 캐시를 위해 복사본에 빈 Git 저장소를 만들었고 커밋은 만들지 않았습니다.

```sh
uv run --offline --no-sync bash scripts/pre-commit-go-checks.sh
BUILD_OUTPUT_DIR=/var/tmp/chatbotgo-latex-validation.28RaUc/bin \
  uv run --offline --no-sync bash scripts/build-go-binaries.sh
```

pre-commit은 구조·modern Go·formatter diff·go fix drift·전체 vet·로그 개인정보 검사를 수행합니다. 스테이징된 파일이 없어 patch lint는 생략되며, 변경 패키지 lint와 정본 빌드의 전체 lint로 확인합니다. 정본 빌드는 추가로 session/simstate race 검사와 bot·db-migrate·healthcheck의 amd64/timetzdata 빌드를 수행하며 bot PGO 스탬프를 확인합니다. 기존 구조·crosscutting advisory는 경고로 남고 hard gate는 통과해야 합니다.

이 치환 빌드는 동일 소스의 검증용입니다. 운영에 전달할 이미지나 정식 모듈 릴리스를 대신하지 않습니다.

최종 빌드의 bot metadata에서 `GOOS=linux`, `GOARCH=amd64`, `CGO_ENABLED=0`, `-tags=timetzdata`, `-pgo=default.pgo`를 확인했습니다. iris-client-go는 정식 `v2.5.0`을 유지하고 shared-go만 위 스냅샷으로 치환됩니다. 원본과 복사본의 bot `internal`·`cmd` 소스는 동일합니다. shared-go의 파일 입력도 스냅샷과 동일하며 별도로 존재하는 빈 디렉터리는 빌드 입력이 아닙니다.

| 검증용 바이너리 | SHA-256 |
|---|---|
| `bot` | `62aae3a064a4374a894698d6e3c86169e032f4e34a042e96e92970330c02f58d` |
| `db-migrate` | `5fb9b7b067271719de0abdc189ff0ff5c0b77c93f5b8ee2f1fc16a9f3323bff6` |
| `healthcheck` | `cd92a99f065882400ffb5f2072bf6f6da7f937795ce644491fdeffeed97ce778` |

## 배포 준비와 남은 경계

운영 변경은 아직 실행하지 않았습니다. 확인한 대상은 kt032의 `/opt/iris-stack/cbgk/chat-bot-go-kakao`, 서비스 `bot-chatbotgo`이며 기존 컨테이너 이미지 ID는 `sha256:f3011b3c1aaaa856a197f87a1e7348ef1fa3c89ecabf60f34ab9be1c3446694a`였습니다.

`scripts/lib/chatbotgo-build-metadata.sh:142`의 검사는 shared-go 및 iris-client-go의 정식 버전·checksum을 확인합니다. 따라서 workspace 치환 이미지는 공식 운영 helper의 검사를 충족하지 않습니다. 또한 source commit provenance가 필요합니다.

배포를 위한 다음 Git 범위를 준비했습니다.

1. `park285/shared-go`: 현재 `main`/`v2.5.2`의 커밋 `88a361f3d88197aa4b0facaff58d85f500f742d0` 위에 formatter 수정 커밋, `main` 및 신규 `v2.6.0` 태그 발행. 조회 시 해당 신규 태그는 없었습니다.
2. shared-go의 immutable release와 provenance·SPDX·release attestation 검증. 이 검증이 끝난 뒤에만 소비 버전을 올립니다.
3. `park285/chat-bot-go-kakao`: 현재 `main`의 `d3af602c94869008270c8e759fd00ffd676d71cb` 위에 이번 수정 및 shared-go 의존성 반영 커밋. 정식 모듈을 사용하는 production 이미지 빌드 후 승인된 kt032 배포를 진행합니다.

사용자는 구현·ChatBotGo 배포에 이어 위 Git 범위를 묻는 확인에 “마무리할것”으로 답해 shared-go main 커밋·push 및 v2.6.0 발행과 bot main 수정·의존성 반영 커밋·push를 승인했습니다. 이 승인으로 B01을 해소하고 정식 릴리스 검증부터 진행합니다. secret 조회·실제 채팅 발송·다른 서비스 변경은 포함하지 않습니다.

실제 KakaoTalk 앱 화면과 운영 DB 저장은 미검증입니다. 이번 확인은 로컬 변환·전송 payload·저장 원문·출력 검증 및 빌드 범위입니다.

Fallback delta: none. 새 재시도·대체 provider·운영 fallback을 추가하지 않았으며 NUL은 기존 답변 검증 실패 경로로 거부합니다.
