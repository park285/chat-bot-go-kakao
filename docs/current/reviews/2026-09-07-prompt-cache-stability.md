# ChatBotGo 구조화 응답의 캐시 안정성 검증

## 원인과 수정

`CompleteStream`은 `buildStreamRequestBody`에서 `map[string]any` 요청을
`encoding/json/v2.Marshal`의 기본 옵션으로 직렬화했다. 같은 `bot.json`을 사용해도
중첩 `properties`를 포함한 스키마의 객체 키 순서가 요청마다 달라졌다.
`text.format`은 OpenAI가 렌더링하는 캐시 prefix에 영향을 주므로, 지침과 캐시 키가
같아도 스키마 순서 변화로 공통 prefix를 재사용하지 못했다.

2026-09-07 로컬 재현에서는 동일 요청 100회의 스키마 전송 바이트가 모두 달랐다.
결정적 직렬화 비교군은 100회 모두 동일했다. 실제 API에서도 변경 전 연속 요청의
캐시 미스를 재현하고 변경 후 공통 prefix 재사용을 확인했다.

수정은 `internal/cliproxy/response_payload.go`의 생성·토큰 사전 계산 직렬화 두 곳에
`jsonv2.Deterministic(true)`를 적용하는 것이다. 중첩 객체 키 순서를 고정하며,
메시지·도구·`required`·`enum` 같은 배열 순서는 바꾸지 않는다. 프롬프트, 모델,
캐시 키, breakpoint, 재시도 및 공급자 선택은 변경하지 않는다.

코드 주석에 비결정적 map 순서, `text.format`의 캐시 영향, 생성·사전 계산의
동일한 직렬화 요구사항을 남겼다.

Fallback delta: none.

## 실제 API 비교

사용자가 이 세션에서 승인한 기존 ChatBotGo OpenAI 인증을 파일 참조로 사용했다.
운영 DB에 질문을 넣거나 카카오톡 메시지를 발송하지 않았다. 프롬프트는 합성 입력이며,
스키마는 저장소의 `configs/schemas/bot.json`을 사용했다. 출력은 `answer_body=OK`인
짧은 구조화 응답이다. 첫 요청과 두 번째 요청의 방·사용자·페르소나를 다르게 하고
공통 prefix와 캐시 키는 같게 유지했다. 각 실행은 새로운 합성 prefix로 시작했다.

| 검증 | 모델 | 첫 입력 / 읽기 / 쓰기 | 두 번째 입력 / 읽기 / 쓰기 |
|---|---|---:|---:|
| 수정 전, 스키마+stream | gpt-5.6-terra | 5941 / 0 / 5913 | 5941 / 0 / 5913 |
| 수정 후, 스키마+stream | gpt-5.6-terra | 5944 / 0 / 5916 | 5944 / 5903 / 13 |
| 수정 후, 웹 검색 도구 포함 | gpt-5.6-terra | 10380 / 0 / 10287 | 10380 / 10274 / 13 |
| 수정 후, 웹 검색 도구 포함 | gpt-5.6-sol | 10380 / 0 / 10287 | 10380 / 10274 / 13 |
| 운영 기준 버전+수정, 최종 테스트 | gpt-5.6-terra | 10380 / 0 / 10287 | 10380 / 10274 / 13 |

웹 검색 도구를 포함한 두 모델 모두 두 번째 요청의 입력 토큰 중 약 99.0%를
재사용했다. 두 번째 쓰기 13토큰은 달라진 페르소나 부분에 해당한다.
이 수치는 통제된 연속 요청의 결과이며 운영 전체의 24시간 적중률 예측이 아니다.

## 회귀 방지

- `TestResponsePayloadKeepsSchemaOrderingStable`: 운영 스키마를 사용해 동일 요청의
  전송 바이트가 반복 호출에서 동일한지, 사전 계산과 생성의 스키마 바이트가 같은지
  검증한다. 변경 전 두 경로에서 실패하는 것을 확인했다. JSON을 map으로 다시 읽어
  의미만 비교하면 객체 키 순서 변화가 사라지므로 그런 비교만으로 대체하지 않는다.
- `TestPromptCacheIntegrationReusesPrefixAcrossConversations`: 기존 SDK `Complete`
  단독 검증을 운영 `CompleteStream` 경로로 바꾸고 실제 출력 스키마, `medium` 추론,
  웹 검색 도구를 포함했다. 출력 JSON 내용과 두 번째 요청의 캐시 적중을 검사한다.
  `RUN_LLM_PROMPT_CACHE_SMOKE=true`를 명시한 경우에만 유료 API를 호출한다.
- 웹 검색 도구가 포함되면 테스트의 짧은 공통 지침도 캐시될 수 있다. 후속 실행에서
  첫 요청에 4,655토큰 적중이 발생해 기존 cold-start 가정이 실패한 것을 확인했다.
  실행별 식별자를 합성 system 지침 맨 앞에 놓아 이전 실행과 prefix를 분리했다.
  이 변경 후 운영 기준 버전의 최종 API 테스트도 첫 쓰기와 두 번째 재사용을 통과했다.

## 검증 범위와 배포

관련 cliproxy·promptcomposer·response·bot 패키지 테스트와 cliproxy race 검사를 통과했다.
`CHATBOTGO_HOOK_LINT_MODE=full bash scripts/pre-commit-go-checks.sh`도 통과했다.
이 검사는 구조·modern Go·포맷·go fix drift·전체 go vet·로그 속성 privacy·전체 lint를
포함하며 최종 lint 결과는 `0 issues`였다. 새 테스트에 대한 초기 lint 지적을 수정하고
전체 게이트를 다시 통과했다. 운영 기준 버전에서도 관련 네 패키지 테스트를 통과했다.

운영 기준 버전에서도 `scripts/build-go-binaries.sh`를 통과했다. session·simstate
race 검사, 전체 lint(`0 issues`), amd64 bot·db-migrate·healthcheck 빌드를 완료했다.
첫 build 시도는 다른 lint 실행과의 전역 잠금 충돌로 중단됐고, 병렬 lint가 끝난 뒤
canonical build 전체를 다시 실행해 성공했다. 구조·crosscutting 검사에는 수정 대상
밖의 기존 advisory/warning이 있었으며 hard failure는 없었다.

로컬 배포 준비물은 `/var/tmp/chatbotgo-cache-release.eRiQbk/`에 있다.
`bot/`은 운영 기준 commit에 이번 코드·테스트만 적용한 격리 checkout이며,
`bin/`은 canonical build 결과, `cache-fix.patch`는 소스 패치다.
커밋이나 운영 배포는 수행하지 않았다. 배포 helper는 깨끗한 commit과 그 revision을
요구하므로 커밋·배포 승인 뒤 정확한 commit으로 이미지를 만들어야 한다.

운영 관찰 기준 버전은 `d3af602c94869008270c8e759fd00ffd676d71cb`였다.
운영 배포·재시작은 API 검증과 별개이며 이 검증 기록 자체가 배포 승인을 제공하지 않는다.
배포 직전 실제 운영 revision과 Git writer를 다시 확인해야 한다.

일반 트래픽에는 긴 호출 공백과 가변 문맥이 있어 콜드 미스가 남을 수 있다.
24시간 집계 경보는 이전 미스가 창에서 빠질 때까지 낮게 보일 수 있다.

## LaTeX 반영 이후 기준 재검증

후속 통합 작업에서 원격 `main`과 로컬 HEAD가 모두
`764d9374b896928dd4a018b67b718521bc0770e1`임을 확인했다. 이 revision에는
LaTeX·Markdown 수정과 shared-go v2.6.0 채택이 포함된다. 위 `d3af602c` 기준의
격리 바이너리는 이 최신 소스의 배포 산출물로 사용하지 않는다.

현재 작업 트리의 캐시 변경에 `GOWORK=off`와 `RUN_LLM_PROMPT_CACHE_SMOKE=false`를
명시하여 다음 검사를 새로 실행했고 모두 exit 0이었다.

- `go test -count=1 ./internal/cliproxy ./internal/bot/promptcomposer ./internal/bot/response ./internal/bot`
- `go test -race -count=1 ./internal/cliproxy`
- `CHATBOTGO_HOOK_LINT_MODE=full uv run --offline --no-sync bash scripts/pre-commit-go-checks.sh`
- `git diff --check`

정적 검사는 structure·modern Go·fmt·go-fix drift·전체 vet·privacy test·전체 lint를
포함했고 lint는 0 issues였다. 기존 structure advisory 9건은 hard failure가 아니다.
새 API 호출, 전체 `go test ./...`, canonical build와 운영 반영은 이 후속 검증에서
수행하지 않았다. 따라서 앞선 API 실험 수치를 이번 revision에서 재측정한 것으로
해석하지 않는다. 커밋·PR 발행·배포 준비에는 확정된 source revision과 해당 단계의
필수 gate를 사용한다.

## 외부 계약 근거

- [OpenAI Prompt caching](https://developers.openai.com/api/docs/guides/prompt-caching):
  `text.format` 스키마와 설정이 렌더링된 prefix에 영향을 주며 prefix 일치가 필요하다.
- [OpenAI Structured Outputs](https://developers.openai.com/api/docs/guides/structured-outputs#key-ordering):
  스키마 키 순서가 구조화 출력 순서에 반영된다.
- Go 1.27.1의 `go doc encoding/json/v2.Deterministic`: 동일 입력의 결정적 직렬화와
  map 키 정렬을 제공한다.
