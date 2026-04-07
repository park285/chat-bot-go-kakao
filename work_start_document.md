# 작업 시작 문서
## 구조화 출력(Structured Outputs) 기반 응답 아키텍처 전환 및 다국어 렌더링 정비

문서 버전: v1.0  
작성일: 2026-04-05  
문서 성격: 착수용 기준 문서 / 구현팀 공유용

---

## 1. 문서 목적

이 문서는 현재 카푸봇 응답 파이프라인을 **평문 중심 출력**에서 **구조화 출력(JSON Schema) 중심 출력**으로 전환하고,  
사용자에게 보이는 최종 메시지를 **모델이 직접 조립하는 방식**에서 **Go 렌더러가 locale 기반으로 조립하는 방식**으로 바꾸기 위한 착수 기준을 정의한다.

본 문서는 업로드된 기준 설계안을 바탕으로 하되, 아래 방향으로 보강한다.

- 모델 출력과 사용자 가시 라벨을 완전히 분리한다.
- 시스템 프롬프트의 책임을 축소하고, 출력 계약을 스키마로 강제한다.
- `bot / law / sim` 경로를 같은 구조 원칙으로 정렬하되, 실제 스키마는 에이전트별로 분리한다.
- 관련 개념, 출처 제목, 검색 상태 태그 같은 래퍼 텍스트는 모델이 만들지 않고 런타임이 locale별로 조립한다.
- 초기 도입 리스크를 줄이기 위해 feature flag, 파서 fallback, 단계적 cutover를 함께 설계한다.

참고 기준 문서는 업로드된 작업안이며, 본 문서는 그 안의 방향을 유지하면서 시작 문서 형태로 재정리하고 일부 구조 결정을 더 선명하게 한 것이다. fileciteturn1file0

---

## 2. 배경과 문제 정의

현재 구조에는 다음 문제가 있다.

### 2.1 응답 언어와 가시 라벨의 분리 실패
사용자 입력 언어에 따라 본문 언어는 달라질 수 있지만,  
`알아두면 좋은 연관 개념`, `검증된 출처`, 검색 상태 태그 같은 라벨은 한국어 고정으로 남아 있다.  
이 때문에 영어·일본어·중국어 입력에서도 한국어 헤더가 섞일 수 있다.

### 2.2 시스템 프롬프트의 책임 과다
현재 프롬프트는 역할, 말투, 검색 정책, 시간 표시 규칙, 출처 표기 형식, 관련 개념 헤더까지 한 블록에서 다룬다.  
이 구조는 모델이 “좋은 답변 생성”보다 “규칙 체크리스트 수행” 쪽으로 기울게 만들 수 있다.

### 2.3 출력 형식이 자연어 규칙에 과도하게 의존
지금은 “이렇게 써라, 저렇게 쓰지 마라” 식 규칙이 많지만,  
형식 보장은 결국 모델의 순응성에 기대고 있다.  
이 방식은 drift가 생기기 쉽고, bot/law/sim 간 일관성 유지도 어렵다.

### 2.4 bot / law / sim 경로의 공통 원칙 부족
각 경로가 독자 composer를 갖고 있어 확장 자체는 가능하지만,  
응답 반환 규약과 렌더링 규약이 통일돼 있지 않아 향후 유지보수 비용이 커질 가능성이 있다.

---

## 3. 목표

이번 작업의 최종 목표는 다음과 같다.

### 3.1 모델 출력 계약 고정
모델은 항상 **assistant_response JSON 스키마**만 반환한다.  
평문으로 헤더, 태그, 출처 제목, 관련 개념 제목을 직접 출력하지 않는다.

### 3.2 렌더링 책임의 런타임 이관
최종 Kakao 메시지 문자열은 Go 렌더러가 만든다.  
렌더러는 사용자 입력 언어 또는 앱 locale을 기준으로 라벨을 붙인다.

### 3.3 프롬프트 책임의 재배치
시스템 프롬프트에는 역할, 우선순위, 검색 기준, 완료 기준만 남긴다.  
작업별 세부 입력은 `standard / long_context` user 템플릿으로 분리한다.

### 3.4 에이전트 간 구조 통일
`bot / law / sim`은 같은 블록 구조를 공유한다.

- identity
- mission
- priority_order
- language_policy
- style_policy
- grounding_policy
- context_policy
- response_contract
- completion_contract

다만 실제 제약은 에이전트별로 다르게 둔다.

### 3.5 단계적 전환
기존 평문 경로를 한 번에 없애지 않고,  
feature flag + parser fallback + 단계별 rollout으로 안전하게 전환한다.

---

## 4. 이번 문서에서 확정하는 핵심 수정사항

업로드된 기준안의 큰 방향은 유지하되, 아래 사항은 이번 시작 문서에서 **명시적으로 확정**한다. fileciteturn1file0

### 4.1 공용 스키마에서 출발하되, 파일은 처음부터 에이전트별로 분리한다
기준안에서는 bot/law/sim 공용으로 시작한 뒤 필요 시 변형을 추가하는 방향이었는데,  
이번 문서에서는 **파일 단위는 처음부터 분리**하는 쪽으로 간다.

권장 경로:

- `configs/schemas/bot.json`
- `configs/schemas/law.json`
- `configs/schemas/sim.json`

이유는 간단하다.  
처음에는 거의 같아 보여도, 실제로는 `law`의 sources 의미와 `sim`의 고정 제약이 다르다.  
공용 스키마 하나에 조건문을 늘리면 나중에 더 복잡해진다.

### 4.2 모든 사용자 가시 라벨은 런타임 locale 사전으로 이동한다
모델 출력에는 다음이 절대 들어가지 않는다.

- 검색 상태 태그
- 관련 개념 블록 제목
- 출처 블록 제목
- 타임스탬프 라인

이 요소는 전부 `ui_labels.yml`과 renderer가 책임진다.

### 4.3 `answer_body`는 “본문만” 담는다
`answer_body`에는 아래 요소를 넣지 않는다.

- `[KST ...]`
- `[웹 검색 적용]` 같은 상태 태그
- `검증된 출처` 같은 제목
- `알아두면 좋은 연관 개념` 같은 제목
- XML 태그
- 코드펜스
- “아래는 JSON입니다” 같은 래퍼 설명

### 4.4 related_concepts는 제목 없는 데이터 배열로만 다룬다
모델은 related_concepts에 개념 항목만 넣는다.  
제목은 렌더러가 locale별로 붙인다.

### 4.5 few-shot은 system이 아니라 task 레이어에서 관리한다
스타일 예시는 시스템 프롬프트에 박아 넣지 않는다.  
drift가 생기는 특정 작업군에만 user 쪽 examples 블록으로 넣는다.

### 4.6 렌더러는 “문장 생성”이 아니라 “표시 조립”만 한다
렌더러는 텍스트를 다시 고치지 않는다.  
순서는 조립하되, 의미 생성은 모델이, 표시 조립은 렌더러가 맡는다.

---

## 5. 비범위(이번 1차 작업에서 하지 않는 것)

다음 항목은 이번 구조 전환의 핵심 범위에서 제외한다.

- memory.extract JSON 구조 변경
- 고급 언어 감지 모델 도입
- 복수 메시지 bubble 분할 로직 개편
- sources 항목의 법률용 citation 세부 포맷 고도화
- renderer 설정의 완전한 데이터 구동화
- related_concepts 품질 개선용 별도 평가지표 도입

이 항목들은 후속 단계로 미룬다.

---

## 6. 대상 아키텍처

### 6.1 모델 반환 형식
모든 응답은 `assistant_response` JSON 객체로 반환한다.

공통 필드:

- `response_mode`
- `answer_body`
- `search_status`
- `related_concepts`
- `sources`

### 6.2 렌더링 책임
렌더러는 아래 순서로 최종 문자열을 만든다.

1. `[KST {currentTime}]`
2. 검색 상태 태그(필요 시)
3. `answer_body`
4. related concepts 블록(배열 비어 있지 않을 때만)
5. sources 블록(배열 비어 있지 않을 때만)

### 6.3 라벨 결정
라벨은 다음 우선순위로 locale을 결정한다.

1. 최신 사용자 메시지 언어
2. 앱 locale
3. `fallback_locale = en`

### 6.4 long-context 처리
긴 문서나 여러 문서가 있으면 일반 템플릿 대신 `long_context.tmpl`을 사용한다.  
이때 문서 블록이 먼저 오고, 질문은 그 아래에 온다.

---

## 7. 파일 구조

### 7.1 신규 파일

- `configs/schemas/bot.json`
- `configs/schemas/law.json`
- `configs/schemas/sim.json`
- `configs/ui_labels.yml`
- `configs/response_renderer.yml`
- `configs/user_templates/standard.tmpl`
- `configs/user_templates/long_context.tmpl`
- `internal/bot/response/model.go`
- `internal/bot/response/parser.go`
- `internal/bot/response/labels.go`
- `internal/bot/response/locale.go`
- `internal/bot/response/renderer.go`

### 7.2 수정 파일

- `configs/prompts.ko.yml`
- `configs/prompts.law.yml`
- `configs/prompts.sim.yml` 또는 sim 관련 설정 파일
- `internal/prompt/store.go`
- `internal/config/config.go`
- `internal/config/validate.go`
- `internal/cliproxy/client.go`
- `internal/bot/prompt_composer.go`
- `internal/bot/sim_prompt_composer.go`
- `internal/bot/law_handler.go`
- `internal/bot/service.go`
- 관련 테스트 파일

---

## 8. 에이전트별 스키마 정책

### 8.1 bot
- `response_mode`: `answer | clarification | refusal`
- `search_status`: 전체 enum 허용
- `related_concepts`: 필요 시 1~3개
- `sources`: 검색 사용 시 최대 4개

### 8.2 law
- `response_mode`: `answer | clarification | refusal`
- `search_status`: 기본적으로 `not_applicable`
- `sources`: 외부 웹 출처가 아니라 제공 자료 citation로 재해석 가능
- `grounding_policy`: “제공된 자료 우선”을 최상위로 둔다

### 8.3 sim
- `response_mode`: `answer`만 허용
- `search_status`: 항상 `not_applicable`
- `related_concepts`: 항상 빈 배열
- `sources`: 항상 빈 배열
- 시뮬레이션 세계 밖 언급 금지

---

## 9. 프롬프트 개편 원칙

### 9.1 system 프롬프트
시스템 프롬프트는 아래만 책임진다.

- 역할
- 미션
- 우선순위
- 언어 정책
- 스타일 정책
- 검색/근거 정책
- 문맥 사용 정책
- 응답 계약
- 완료 기준
- 비공개 규칙

### 9.2 user 템플릿
실제 작업별 데이터는 user 템플릿에서 들어간다.

표준 템플릿:

- `<task>`
- `<context>`
- `<constraints>`
- `<desired_output>`

긴 문서 템플릿:

- `<documents>`
- `<task>`
- `<constraints>`
- `<desired_output>`

### 9.3 삭제 대상
기존 프롬프트 안에 있던 아래 요소는 제거한다.

- `[KST HH:MM:SS]` 같은 출력 라인 규칙
- `[웹 검색 적용]` 같은 한국어 태그
- `검증된 출처` 같은 헤더 문구
- `알아두면 좋은 연관 개념` 같은 한국어 고정 제목

---

## 10. Go 코드 작업 상세

### 10.1 스키마 로딩
`internal/prompt/store.go` 또는 `internal/config`에 스키마 로더를 추가한다.

필수 요구사항:

- 파일명 기반 스키마 선택 가능
- JSON을 `map[string]any` 또는 구조체로 파싱
- Responses API 요청에 바로 실을 수 있어야 함

### 10.2 Structured Outputs 연동
`cliproxy.CompletionRequest`에 `ResponseFormat` 필드를 추가한다.

필수 요구사항:

- name
- strict
- schema

`client.buildResponseParams`에서 schema가 있으면 Responses API의 `text.format.json_schema`를 세팅한다.

### 10.3 파서
새 패키지 `internal/bot/response`에 파서를 둔다.

필수 동작:

- raw 문자열에서 앞뒤 잡음 제거
- JSON 파싱
- 파싱 실패 시 fallback 허용
- fallback 시 로그/메트릭 남김

### 10.4 locale 감지
초기 버전은 단순 휴리스틱으로 충분하다.

권장 순서:

- 한글
- 일본어 가나
- 한자 기반 중국어 간이 감지
- 라틴 문자 기반 영어
- fallback = en

정밀 감지는 후속으로 분리한다.

### 10.5 렌더러
`Render(resp, ctx)`는 아래를 보장해야 한다.

- `answer_body`에 라벨 주입 금지
- 빈 related_concepts면 블록 생략
- 빈 sources면 블록 생략
- locale 정확 매칭 → 언어만 매칭 → en fallback
- KST는 고정 토큰으로 유지

### 10.6 서비스 연결
`runAnswerPipeline` 흐름을 아래처럼 바꾼다.

1. 모델 호출
2. raw JSON 수신
3. Parse
4. locale resolve
5. Render
6. sendReply

law/sim도 같은 흐름으로 맞춘다.

---

## 11. 마이그레이션 전략

### 11.1 기능 플래그
`PROMPTS_STRUCTURED_OUTPUTS=1`

- off: 기존 평문 경로
- on: 신규 schema + parse + render 경로

### 11.2 fallback 유지
초기 cutover 기간에는 파서 fallback을 유지한다.  
단, fallback 사용 시 반드시 로그와 메트릭을 남긴다.

### 11.3 순차 롤아웃
권장 순서:

1. bot
2. law
3. sim

이유는 bot이 가장 일반적인 케이스를 많이 포함하고 있어 안정성 검증에 유리하기 때문이다.

---

## 12. 검증 기준

### 12.1 빌드 및 정적 검사
- `./scripts/build-go-binaries.sh`
- `./scripts/pre-commit-go-checks.sh`
- `golangci-lint run`

### 12.2 테스트
- `go test ./internal/bot/...`
- `go test ./internal/cliproxy/...`
- `go test ./internal/prompt/...`

### 12.3 렌더링 골든 테스트
최소 케이스:

- ko / en / ja 각 1개 이상
- search_status 4가지 전부
- related_concepts 유/무
- sources 유/무

### 12.4 통합 확인
- 검색 불필요 케이스
- 검색 필요 케이스
- 검색 실패 케이스
- 긴 문서 입력 케이스
- law 자료 기반 질의
- sim 고정 제약 질의

---

## 13. 완료 정의

이번 작업은 아래 조건을 모두 만족할 때 완료로 본다.

1. 모델이 구조화 출력(JSON)만 반환한다.
2. 최종 메시지 라벨이 사용자 입력 언어에 맞게 출력된다.
3. `answer_body` 안에 라벨, 태그, 헤더가 섞이지 않는다.
4. bot 경로가 feature flag on 상태에서 안정적으로 동작한다.
5. law / sim 전환 계획이 코드 구조상 수용 가능하게 정리된다.
6. 테스트와 live 검증이 통과한다.

---

## 14. 위험요소와 대응

### 14.1 모델이 스키마를 어길 위험
대응:
- Structured Outputs 사용
- strict schema
- parser fallback
- 메트릭/로그 수집

### 14.2 locale 감지 오판
대응:
- exact locale 우선
- language-only fallback
- en 최종 fallback

### 14.3 law citation 의미 충돌
대응:
- 초기에는 동일 스키마를 쓰되, sources 의미를 제공 자료 citation으로 재해석
- 필요 시 law 전용 schema로 분리

### 14.4 기존 프롬프트와의 혼선
대응:
- 프롬프트 파일에서 라벨성 문구 완전 제거
- output shell은 renderer만 책임지도록 고정

---

## 15. 1차 구현 순서

### Phase 1. 기반 파일 추가
- schemas
- ui_labels
- renderer spec
- user templates

### Phase 2. Structured Outputs 연동
- cliproxy request format
- config loading
- schema loading

### Phase 3. parser / locale / renderer 구현
- response package
- golden tests

### Phase 4. bot 경로 전환
- prompt composer
- service pipeline
- live check

### Phase 5. law / sim 정렬
- composer 정리
- schema 적용
- 제약 검증

### Phase 6. cutover 및 정리
- flag on
- 로그 관찰
- fallback 제거 시점 판단

---

## 16. 실무용 메모

- 이번 작업의 본질은 “프롬프트를 더 세게 쓰는 것”이 아니다.
- 핵심은 **모델이 의미를 만들고, 시스템이 형식과 라벨을 책임지는 구조로 바꾸는 것**이다.
- 가장 먼저 막아야 할 문제는 “답변 언어는 영어인데 헤더가 한국어로 뜨는 상황”이다.
- 가장 늦게 다뤄도 되는 문제는 “locale 감지의 고급화”다.
- 설계 우선순위는 **정확한 구조화 출력 → 안정적인 렌더링 → 프롬프트 정교화** 순서로 둔다.

---

## 17. 착수 결론

이 작업은 단순 프롬프트 수정이 아니라,  
**응답 생성과 응답 표시를 분리하는 아키텍처 전환**이다.

이번 1차 착수에서는 다음을 최우선으로 잡는다.

- bot 경로에 structured outputs 도입
- renderer 기반 다국어 라벨 조립
- 프롬프트의 라벨/출력 껍데기 제거
- feature flag 기반 안전한 전환

이 기준을 먼저 안정화한 뒤, law와 sim을 같은 규약으로 맞춘다.
