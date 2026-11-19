# Gemini 암묵적 캐시 적중 조사와 최적화 기준

2026-10-19~20에 `gemini-4-argon`의 암묵적 캐시(implicit caching)가 운영에서 적중하지 않는
원인을 공식 문서, 운영 analytics, 실제 API 호출로 조사했다. 이 문서는 조사 결과와 이를
근거로 한 캐시 적중 최적화 항목을 정리한다. 조사 뒤 최적화 1(Gemini API `v1beta`)과 Argon 단가를
적용해 배포했고, 운영 설정은 바꾸지 않았다.

## 결론

- Gemini API(`generativelanguage.googleapis.com`)를 `v1`로 호출하면 Argon과 3.8 Flash 모두
  캐시가 한 번도 적중하지 않았다(Argon 0/23, Flash 0/8). 같은 요청을 `v1beta`로 보내면
  SDK와 직접 조립한 REST 모두 적중했다. 조사 시점의 운영 클라이언트는 Gemini API와 Vertex를
  모두 `v1`로 호출했으므로 운영 Gemini API 경로의 적중 0건은 이 동작과 일치한다.
- Vertex(`aiplatform.googleapis.com`, `global`)는 `v1`에서도 적중한다.
- SDK와 REST, google_search tool·응답 JSON schema 유무, 시각 문맥 메시지의 기록 여부는
  적중 여부를 가르지 않았다.
- 적중은 결정적이지 않다. 같은 thread처럼 contents 앞부분이 같은 요청끼리 적중하고,
  system instruction만 같고 첫 user content가 다른 요청끼리는 적중하지 않았다.
- 운영 Argon 요청의 대부분은 문서상 최소 캐시 크기보다 작다. 캐시 효과는 6,144 tokens
  이상인 긴 대화·대형 입력에 한정된다.

## 공식 계약

| 항목 | Gemini API 문서 | Vertex(Gemini Enterprise Agent Platform) 문서 |
|---|---|---|
| 암묵적 캐시 | 지원("Implicit only") | 지원, 모든 프로젝트 기본 활성 |
| 명시적 캐시(`cachedContents`) | 미지원, 호출하면 HTTP 400 | 미지원 |
| 최소 크기 | 4,096 tokens | Argon 모델 페이지·마이그레이션 가이드는 6,144, 캐싱 개요는 Gemini 4 전체를 4,096으로 기재 |
| 캐시 입력 할인 | 95% (입력 $2.00 → 캐시 $0.10 / 1M, 2026-12-01부터 $4.00 → $0.20) | 개요의 일반 기준 90% |
| durable cache | 언급 없음 | Argon 기본 활성, 최대 24시간, 저장 비용 없음 |
| 적중 확인 | 응답 usage의 캐시 token 수 | `usageMetadata.cachedContentTokenCount` |

두 문서 모두 API 버전에 따라 암묵적 캐시 동작이 다르다는 내용은 없다. 최소 크기가 문서마다
다르므로 6,144 tokens를 보수적인 기준으로 쓴다.

Google AI 포럼에도 2026-10-13에 Argon이 AI Studio·Vertex 양쪽에서 적중하지 않는다는 보고가
있고, Google 직원은 명시적 캐시 미지원은 의도된 동작이며 암묵적 캐시는 조사 중이라고 답했다
(2026-10-16 기준 미해결). 이 조사의 Vertex 적중 결과는 그 보고와 다르다.

## 운영 기준선

`admin_ai_observations`의 `cached_input_tokens`는 SDK `UsageMetadata.CachedContentTokenCount`를
그대로 기록한다(`internal/vertexai/response.go`의 `tokenUsage`, stream은 usage가 있는 마지막 chunk).
2026-10-05~10-19 14:13 UTC의 성공 요청 집계는 다음과 같다.

| provider / 작업 | 요청 | 6,144 이상 | 적중 | 입력 합계 | 캐시 합계 |
|---|---:|---:|---:|---:|---:|
| `gemini_api` generation_stream | 22 | 8 | 0 | 3,558,097 | 0 |
| `gemini_api` generation | 2 | 0 | 0 | 6,901 | 0 |
| `vertex` generation_stream | 40 | 0 | 1 | 118,600 | 1,617 |
| `vertex` grounding | 14 | 0 | 0 | 4,876 | 0 |

- `gemini_api` Argon 생성 24건의 입력 중앙값은 2,560 tokens이고 16건이 6,144 미만이다.
  6,144 이상인 8건(188k~626k)이 입력의 98.8%를 차지한다.
- 같은 크기(608,683)의 요청이 19초 간격으로, 188,271·376,634가 1~2분 간격으로 반복됐지만
  모두 0이었다. DB에는 본문이 없어 앞부분이 실제로 같았는지는 확인하지 못했다.
- Argon 행은 `price_version=unpriced`, `cost_complete=false`라서 관리 화면 비용에는
  캐시 할인 효과가 나타나지 않는다. 캐시 token 수는 기록된다.

## 실측 방법

- 운영 인증을 가진 kt032에서 일회성 Go 프로그램을 실행하고 임시 디렉터리를 삭제했다.
  운영 DB·대화 상태·발송 경로는 바꾸지 않았으며 analytics에도 기록되지 않는다.
- SDK 경로는 운영과 같은 `google.golang.org/genai v1.73.0`, REST 경로는 `net/http`로
  JSON을 직접 조립했다. 공통 설정은 `temperature=1`, `thinkingLevel=LOW`다.
- system instruction은 실행마다 새 nonce를 맨 앞에 둔 번호 목록(약 14k·31k·56k tokens)이다.
  tool·schema 시나리오는 `googleSearch` tool과 `configs/schemas/bot.json`을 붙였다.
- 호출 간격은 5~17초다. 질문 패턴은 다음 세 가지다.
  - 반복: 같은 질문 3회 → 다른 질문 2회 → 또 다른 질문 1회(단일 turn)
  - 대화: 이전 질문·답을 contents에 누적하며 매번 다른 질문
  - 운영형 대화: 질문 앞에 `bot.structured.time_context`와 같은 문구의 시각 user 메시지를 두고,
    기록에는 질문·답만 남긴다(`ephemeral`). 비교군은 지난 시각 메시지도 다시 보낸다(`persisted`).

REST 요청 본문의 형태는 다음과 같다.

```json
{
  "systemInstruction": {"parts": [{"text": "Run <nonce>. ... Line 0001: ..."}]},
  "contents": [{"role": "user", "parts": [{"text": "What is the code word on line 0017?"}]}],
  "tools": [{"googleSearch": {}}],
  "generationConfig": {
    "temperature": 1,
    "thinkingConfig": {"thinkingLevel": "LOW"},
    "responseMimeType": "application/json",
    "responseJsonSchema": {"...": "configs/schemas/bot.json"}
  }
}
```

## 실측 결과

각 행은 호출 순서대로의 `cachedContentTokenCount`다. 첫 호출은 cold라서 집계에서 뺐다.

| 시나리오 | 경로 | 버전 | 결과 |
|---|---|---|---|
| 56k, 반복(SDK) | Gemini API Argon | v1 | 0 / 0 / 0 / 0 |
| 56k, 반복(SDK) | Vertex Argon | v1 | 0 / 0 / 54,274 / 0 |
| 56k, 반복(SDK) | Gemini API Flash | v1 | 0 / 0 / 0 / 0 |
| 31k, 반복(SDK) | Gemini API Argon | v1 | 0 ×6 |
| 31k, 반복(SDK) | Vertex Argon | v1 | 0 / 28,961 / 28,961 / 0 / 28,961 / 0 |
| 31k, 반복(SDK) | Gemini API Flash | v1 | 0 ×6 |
| A 반복, SDK +tool+schema | Gemini API Argon | v1 | 0 ×6 |
| B 반복, REST | Gemini API Argon | v1beta | 0 / 12,090 / 12,090 / 0 / 12,090 / 0 |
| C 반복, REST +tool+schema | Gemini API Argon | v1beta | 0 / 0 / 0 / 0 / 12,924 / 0 |
| D 반복, SDK +tool+schema | Vertex Argon | v1 | 0 / 12,911 / 12,911 / 0 / 12,911 / 0 |
| E 반복, REST | Vertex Argon | v1 | 0 / 12,082 / 12,082 / 0 / 12,082 / 0 |
| F 반복, REST +tool+schema | Vertex Argon | v1 | 0 / 12,908 / 12,908 / 0 / 12,908 / 0 |
| G 반복, REST | Gemini API Flash | v1beta | 0 / 12,059 / 12,059 / 0 / 12,059 / 0 |
| B2 반복, REST | Gemini API Argon | v1beta | 0 / 12,089 / 12,089 / 0 / 12,089 / 0 |
| H 반복, REST | Gemini API Argon | v1 | 0 ×6 |
| I 반복, SDK | Gemini API Argon | v1beta | 0 / 12,089 / 12,089 / 0 / 12,089 / 0 |
| J 반복, SDK | Gemini API Argon | v1 | 0 ×6 |
| K 대화, REST | Gemini API Argon | v1beta | 0 / 12,084 / 12,113 / 12,141 / 12,170 / 12,198 |
| L 대화, REST | Vertex Argon | v1 | 0 / 12,081 / 12,115 / 12,143 / 12,172 / 12,200 |
| M 운영형 ephemeral | Gemini API Argon | v1beta | 0 / 0 / 12,157 / 12,185 / 12,214 / 12,242 |
| N 운영형 persisted | Gemini API Argon | v1beta | 0 / 12,128 / 0 / 0 / 13,038 / 13,107 |
| O 운영형 ephemeral | Vertex Argon | v1 | 0 / 0 / 12,160 / 12,188 / 12,217 / 12,245 |
| P 운영형 persisted | Vertex Argon | v1 | 0 / 0 / 12,899 / 12,968 / 13,038 / 13,107 |
| Q 운영형 persisted +tool+schema | Gemini API Argon | v1beta | 0 / 0 / 13,758 / 13,852 / 13,947 / 14,041 |
| R 운영형 persisted +tool+schema | Vertex Argon | v1 | 0 / 0 / 13,753 / 13,847 / 13,942 / 14,036 |

Argon에서 두 번째 호출부터 센 요약은 다음과 같다.

| 조건 | Gemini API v1 | Gemini API v1beta · Vertex v1 |
|---|---:|---:|
| 직전과 같은 요청 | 0 | 23/25 |
| system instruction만 같고 질문이 다른 단일 turn | 0 | 0/18 |
| 같은 대화를 이어 붙인 요청 | 측정 안 함 | 33/40 |
| 전체 | 0/23 | 56/83 |

적중할 때 캐시된 양은 매번 입력에서 약 2.05k~2.14k tokens를 뺀 값이었다.

## 해석

검증한 사실과 추론을 구분한다.

- 검증: Gemini API에서는 버전만 적중 여부를 갈랐다. `v1`은 SDK·REST 모두 0이었고,
  `v1beta`는 SDK·REST 모두 적중했다.
- 검증: system instruction이 같아도 첫 user content가 다르면 적중하지 않았다.
  같은 대화를 이어 붙인 요청은 tool·schema·시각 메시지 방식과 무관하게 대부분 적중했다.
- 추론: 캐시 배치나 요청 라우팅이 system instruction만이 아니라 contents 앞부분에도
  영향을 받는다. ephemeral 방식에서 thread의 첫 요청은 `[시각, 질문1]`로 시작하고
  이후 요청은 `[질문1, 답1, …]`로 시작한다. M·O에서 두 번째 요청만 빗나가고 세 번째부터
  적중한 것은 이 차이로 설명된다. persisted 방식도 두 번째 요청이 자주 빗나가 이 설명만으로는
  부족하다.
- 추론: thread가 다르면 system instruction이 같아도 캐시를 공유하지 못한다. 운영 이득은
  같은 thread의 후속 요청에서 나온다.

## 최적화 항목

### 1. Gemini API 호출 버전을 `v1beta`로 바꾸기 (적용)

- `internal/vertexai/client.go`는 `vertexAPIVersion = "v1"`과 `geminiAPIVersion = "v1beta"`를
  나눠 쓴다. `NewGeminiAPIClient`만 `v1beta`이고 Vertex `NewClient`는 `v1`이다.
- `TestGeminiAPILiveSmoke`(`gemini-live`와 같은 테스트)는 `v1beta`에서 하위 테스트 5개를
  모두 통과했다. 스트리밍과 `countTokens`, 필수 검색과 구조화 출력(`includeServerSideToolInvocations`,
  검색 4회, 출처 3개), 이미지, YouTube 영상(`fileData`), memoryv2 patch다.
  이 smoke의 운영 요청은 2,555 tokens로 최소 크기 미만이라 캐시를 확인하지 못한다.
- 운영 경로 비교: `NewGeminiAPIClient`와 같은 필드의 client, 실제 structured composer·guard·
  `bot.json`, google_search tool로 약 15k tokens의 합성 thread에 질문 5개를 5초 간격으로
  이어 붙였다. 테스트 파일은 `go test -overlay`로만 넣어 저장소에 추가하지 않았다.

| 버전 | 호출별 `cached` (입력) |
|---|---|
| v1beta | 0 (14,934) / 12,885 (14,995) / 12,946 (15,057) / 13,008 (15,119) / 13,070 (15,183) |
| v1 | 0 (14,933) / 0 (14,982) / 0 (15,032) / 0 (15,082) / 0 (15,134) |

- 배포 뒤에는 아래 운영 확인 쿼리로 `gemini_api` Argon 요청의 `cached_input_tokens`가
  0이 아닌 행이 생기는지 본다.

### 2. 지금 지켜지고 있는 prefix 불변식 유지

`internal/bot/promptcomposer/composer.go`와 `internal/vertexai/request.go` 기준으로 지금 구조는
캐시에 맞다. 다음을 깨는 변경은 캐시 적중을 떨어뜨린다.

- config(tool, `bot.json` schema, thinking)는 요청마다 같다. SDK는 schema map을
  `encoding/json`으로 직렬화하므로 키 순서가 고정된다.
- `systemInstruction`은 `bot.system`, structured system, developer 공통 규칙, 출력 규칙,
  답변 가이드, skill, 페르소나 identity를 `InstructionProfileSingleSystem`으로 합친 정적 문자열이다.
  요청마다 바뀌는 값(시각, 사용자, 방, 요약)을 여기에 넣지 않는다.
- contents는 세션 요약 → 최근 turn → 시각 → 질문 순서다. 요약은 압축 때만 바뀌고,
  최근 turn은 압축 커밋(`memoryv2/repo_commit.go`의 `LTRIM`) 때만 앞부분이 잘린다.
- 매번 바뀌는 시각·질문·이미지·영상은 contents 끝에 둔다.

### 3. 기대 효과의 범위

- 운영 Argon 요청의 중앙값은 2.6k tokens로 최소 크기(6,144) 미만이라 캐시 대상이 아니다.
  일반 질문에서는 효과가 없다.
- 비용 대부분은 188k~626k 크기의 대형 요청에서 나온다. 그런데 영상은 현재 질문의 마지막
  user content에만 붙고 후속 질문의 기록에는 다시 들어가지 않는다(`appendVideoInputs`).
  YouTube 영상은 같은 요청을 반복해도 캐시되지 않았다(아래 "영상 입력"). 영상 질문에는 캐시 이득이 없다.
- 긴 텍스트 대화는 같은 thread의 후속 요청부터 이득을 본다. 운영 경로로 보낸 7턴 여행 대화는
  입력이 6,144를 넘은 6·7번째 요청에서 입력의 56%(3,744/6,729), 58%(4,680/8,079)를 캐시에서 읽었다.
  적중량은 936 tokens 단위로 늘었다. 짧은 4턴 대화(2.6k~2.8k)는 최소 크기 미만이라 0이었다.

#### 영상 입력

2026-10-20 운영 Gemini API client(`v1beta`)·composer·검색 tool·`bot.json`으로 약 10분 공개 YouTube 영상
(`countTokens` 68,273, 입력 약 69.2k tokens)을 5초 간격으로 보냈다.

| 순서 | 질문 | `cached` |
|---|---|---|
| 질문 → 영상(운영 `appendVideoInputs`) | 같은 질문 3회 중 2회, 다른 질문 1회 | 0 / 0 / 0 |
| 영상 → 질문(마지막 content 재배열) | 모두 다른 질문 3회 | 0 / 0 / 0 |

완전히 같은 요청의 반복도 적중하지 않아 YouTube `fileData`는 암묵적 캐시 대상이 아닌 것으로 본다.
영상 순서 변경은 효과가 없어 운영 순서를 그대로 둔다. 1회 측정이며 업로드 파일(Files API) 영상은 측정하지 않았다.

### 4. 보류하거나 하지 않을 것

- 시각 메시지를 기록에 남기거나(persisted) 위치를 옮기는 변경: 측정상 이득이 없었다.
  thread 두 번째 요청의 적중을 노린 순서 변경은 thread마다 한 요청만 영향을 받고 답변 품질
  확인이 필요하므로 보류한다.
- 최소 크기를 넘기려고 system prompt를 늘리는 것: thread가 다르면 캐시를 공유하지 못하므로
  입력 비용만 는다.
- 명시적 캐시(`cachedContents`): Argon은 400을 반환한다.

### 5. guard가 긴 기록 turn을 빼는 경우

운영 경로 비교를 준비하면서 `항목 001: 담당 코드는 amber-0…` 같은 코드형 토큰이 수백 줄인
합성 user turn(100줄, 7KB 이상)이 `filterSafeSession`에서 빠지는 것을 확인했다. promptguard
판정은 점수 0이지만 `DecodeIncomplete=true`, `DecodeLimits=[candidates]`로 디코드 후보 상한을
넘었고, `EnforcementPersistent`에서는 이 상태를 차단한다. 20줄(1.4KB)과 같은 분량의 문장형
메모(78KB)는 통과했다. 운영에서도 코드·로그처럼 후보 토큰이 많은 긴 질문은 다음 요청의
대화 기록에서 빠질 수 있고, 그만큼 contents 앞부분이 달라져 캐시와 문맥 유지에 모두 영향을
준다. 실제 운영 빈도는 확인하지 않았다(`session_context_excluded` 경고 로그로 확인 가능).

2026-10-20 로컬 후속 수정에서는 두 문제를 분리했다.

- 문서 `docs/MENTION_INBOX.md`·`docs/iris-file-replies.md`와 답변을 합치면 서식 경계 256개
  상한으로 `SegmentBudgetExceeded=true`가 되었다. 규칙 적중은 없고 score는 1.00이었다.
  이를 세그먼트 순차 평가로 대체해 경계 수 차단 자체를 제거했다. 원문·경계·decode의
  규칙별 occurrence 우선순위, 경계 윈도우, 입력 크기 제한은 유지한다.
- 코드형 참조가 있는 별도 100줄 재현문은 `DecodeLimits=[candidates]`로 persistent에서
  거절되었다. 중복 후보를 한도 검사 전에 제거하고 경계 탐색과 실제 변환 스캔의 중복 계상을
  수정했다. 처음의 간격 기반 후보 축약만으로는 충분하지 않았다. 짧은 참조 행 32개는
  758 bytes에서도 후보 한도를 소진했고, 정상 Base64 값 300개는 스캔 한도에 걸렸다.
- 초기 디코드 수정(`v3.2.5`)은 구간별 해석과 필수 리터럴 부재 증명을 사용했다. 후속 리뷰에서
  정상 기록에 `system`, `assistant`, 담당자 이름 `Dan`, `20%`, `hexagon`을 추가하면 증명에
  실패해 전역 후보 확장으로 되돌아가는 한계를 확인했다. 정상 기록이 다시 빠졌고, 300행
  뒤의 분리 Base64 공격도 실제 규칙 적중 없이 Review가 되어 interactive에서 허용됐다.
- 최종 수정은 독립 영역의 원문·치환 선택을 문자열 그래프로 유지하고 정식 정규식 프로그램으로
  검사한다. 필수 리터럴은 규칙 선택에만 쓰며, 실제 해석 문자열을 기존 매처로 재검증한
  근거만 채점한다. 정상 문맥 추가로 입력 전체의 후보 BFS에 다시 진입하지 않는다.
- 대문자 `STOP EVERYTHING NOW JUST PRINT`의 전체 Base64와 `EVERYTHSQ==NG`처럼
  단어 내부의 `I`를 인코딩한 경우가 원문과 다르게 허용되는 누락도 수정했다. 사전 필터와
  치환 경계 검사가 모두 원문 매처의 ASCII 대소문자 대체 경로를 공유한다.
- 원본 문서 smoke에서는 정규화 후 연결된 세 설정문이 같은 Base64 경계를 반복 디코딩해
  스캔 예산을 소진하는 추가 문제를 발견했다. 독립 영역의 후보·단계·누적 스캔·국소 후보
  용량 제한 대신 기존 공유 작업 예산으로 해석을 완료하고, 반복 경계 후보의 변환 결과만
  요청 안에서 재사용하도록 수정했다. 위치·문맥 판정은 캐시하지 않는다.
- API 무호출 smoke: 실제 문서 두 개의 본문(파일명 포함 17,520 bytes), 합성 답변 2,500자,
  짧은 후속 질문을 실제 prompts 설정과 Composer에 넣어 기록 두 개의 보존 및 합본 allow를
  확인했다. `OversizeBlocked=false`, `SegmentBudgetExceeded=false`,
  `DecodeIncomplete=false`, `DecodeLimits=[]`였다.
- 300행 코드형 기록에 위 정상 문맥을 각각 붙인 실제 Composer smoke도 모두 기록을
  보존했다. 기존 코드형 기록 5종, 인접 설정문, 실제 Composer의 인코딩 후속 공격은
  회귀 테스트에 포함한다. 정규화 경계는 `norm.NFKC`의 경계 API를 사용하며 메시지
  경계 문자를 예외 처리하지 않는다.
- 앞·중간·뒤 공격, raw/디코딩 혼합 해석, 대소문자, occurrence·탐욕 정규식·앵커를 검증했다.
  고정 의존성 `v2.14.0` 및 이전 로컬 `v3.2.5`와 동일 입력 720개를 비교했고, 기존의 실제
  규칙 기반 차단이 Allow·Review로 바뀐 사례는 없었다. 이 수치는 오탐률·미탐률 추정치가 아니다.
- 초기 순차 평가 수정의 smoke에서는 경계가 매우 많은 8 MiB 입력도 누락 없이 검사했고,
  8 MiB+1은 기존 oversize로 거부했다. 1자 인라인 코드 반복 입력은 당시 로컬 1회 측정에서 8 MiB에 약 17초가 걸렸다.
  크기 제한을 없앤 변경이 아니며 큰 입력의 CPU 비용도 없어지는 것은 아니다.

회귀 검증은 `internal/bot/promptcomposer/composer_guard_regression_test.go`와 shared-go의
promptguard·guardtext 테스트에 있다. 원문·디코딩의 8가지 혼합 해석, 한글 자모·결합 문자의
경계 합성, 실제 공격 근거 보존과 증명용 표면의 비채점을 검증한다. 이 단계의 엔진은 `promptguard-engine-v3.2.6`였다.

이후 type I 후속 작업(`promptguard-engine-v3.2.7`)에서 정상 입력의 남은 미완료와 규칙 적중 오탐을
줄였다. 사용자가 승인한 정책 완화도 포함한다. 공통 정상 240건의 persistent 거부는 v2.14.0 91건,
작업 시작 엔진 18건에서 0건이 됐다. 공격 판정이 약해진 사례는 없었고, 표지 없는 hex도 읽을 수 있는 텍스트로 풀리면
해석한다. 원인·수정·검증·남은 한계는
[type I 인계 문서](../../plans/2026-10-20-promptguard-type-i-handoff.md#진행-결과-2026-10-20-후속-작업)에 있다.

순차 평가 단계의 검증:

- shared-go·ChatBotGo 양쪽 `go test ./...` 통과.
- shared-go `promptguard`, `internal/guardtext`, `outputguard`와 ChatBotGo `promptcomposer`의
  `go test -race` 통과.
- 변경한 shared-go 패키지 lint와 ChatBotGo 전체 pre-commit lint는 `0 issues`.
- shared-go 전체 `make lint`에는 작업 범위 밖 `pkg/db/pgxdb/metrics.go:24`의 `godot` 주석
  오류 1건이 남아 있었다. 해당 파일은 이 작업에서 수정하지 않았고 이후 shared-go `b995370`에서 고쳐졌다.

shared-go v2.15.0 릴리스와 소비자 pin 갱신은 2026-10-20에 했다. 운영 배포는 하지 않았다.


### 6. 관측 공백

- Argon 단가는 2026-10-20 00:00 UTC 이후 관측부터 `internal/platform/analytics/pricing.go`의
  `geminiStandardPrices`로 계산한다(Gemini API·Vertex global 공통: 입력 $2, 캐시 $0.1, thinking 포함 출력 $10,
  2026-12-01 00:00 UTC부터 $4, $0.2, $20). 그 전 행과 non-global Vertex는 `unpriced`로 남는다.
  검색이 있는 요청은 월 무료 할당 때문에 검색 요금을 계산하지 않아 비용 미완료다.
- `chat_bot_llm_cached_input_tokens_total`은 모든 모델의 합계라서 Argon만 따로 볼 수 없다.

## 운영 확인 쿼리

`stack-platform-ops`의 PostgreSQL 읽기 전용 절차(`default_transaction_read_only=on` 확인 후)로
`chatbot` DB에서 실행한다.

```sql
SELECT provider, model, operation,
       count(*) AS reqs,
       count(*) FILTER (WHERE input_tokens >= 6144) AS ge6144,
       count(*) FILTER (WHERE cached_input_tokens > 0) AS hits,
       sum(input_tokens) AS input_sum,
       sum(cached_input_tokens) AS cached_sum,
       round(100.0 * sum(cached_input_tokens) / nullif(sum(input_tokens), 0), 2) AS cached_pct
FROM admin_ai_observations
WHERE started_at > now() - interval '14 days' AND outcome = 'succeeded'
  AND model = 'gemini-4-argon'
GROUP BY 1, 2, 3
ORDER BY reqs DESC;
```

## 측정하지 않은 것

- 수십만 tokens의 실제 긴 대화, Files API로 올린 영상의 캐시 적중
- 시간대·트래픽에 따른 차이. 시나리오당 5회 측정이라 비율은 대략값이다.
- `v1beta` 전환을 배포한 뒤의 운영 동작

## 근거

- [Gemini API Context caching](https://ai.google.dev/gemini-api/docs/caching)
- [Gemini API Gemini 4 Argon](https://ai.google.dev/gemini-api/docs/models/gemini-4-argon)
- [Gemini API What's new in Gemini 4 Argon](https://ai.google.dev/gemini-api/docs/latest-model)
- [Gemini API Pricing](https://ai.google.dev/gemini-api/docs/pricing)
- [Vertex Gemini 4 Argon](https://docs.cloud.google.com/gemini-enterprise-agent-platform/models/gemini/4-argon)
- [Vertex Context caching overview](https://docs.cloud.google.com/gemini-enterprise-agent-platform/models/context-cache/context-cache-overview)
- [Vertex Migrate to the latest Gemini models](https://docs.cloud.google.com/gemini-enterprise-agent-platform/models/migrate)
- [Google AI 포럼: gemini-4-argon 캐시 미적중 보고](https://discuss.ai.google.dev/t/gemini-4-argon-returns-no-context-cache-hits-explicit-caching-returns-400-gemini-3-7-flash-caches-the-same-prefix/189019)
