# Simulation Mode Design

`Singulari-Tea Codex_v5_260312.txt`의 규칙을 현재 봇에 `!시뮬` 전용 모드로 편입하는 설계.

## Goal

- 일반 `!질문`과 분리된 상태형 월드 시뮬레이션 모드 제공
- 기존 봇 인프라와 보안 레이어는 최대한 재사용
- 새 세션으로 옮겨갈 수 있는 저장/불러오기 지원
- 일반 Q&A, 장기 메모리, 웹 검색이 시뮬 세계를 오염시키지 않도록 분리

## Commands

| 입력 | CommandKind | 동작 |
|---|---|---|
| `!시뮬` | `CommandSim` | 활성 상태가 있으면 재개, 없으면 새 시뮬레이션 시작 |
| `!시뮬 <행동>` | `CommandSim` | 현재 시뮬 상태를 기준으로 다음 턴 진행 |
| `!시뮬 저장` | `CommandSimSave` | 휴대 가능한 세이브 데이터 export |
| `!시뮬 불러오기 <세이브데이터>` | `CommandSimLoad` | 새 세션에서도 붙여넣어 복원 |
| `!시뮬 리셋` | `CommandSimReset` | 시뮬 전용 상태와 시뮬 전용 세션 초기화 |

기본 UX 원칙:

- `!시뮬` 단독이 시작과 재개를 동시에 담당
- 별도 `!시뮬 로드`는 두지 않음
- 세이브 데이터는 카카오 환경 제약을 고려해 기본적으로 코드블록 형태로 반환
- 파일 다운로드 경로는 1차 구현 범위에서 제외

## Architecture

### Separation Strategy

`!시뮬`은 전용 파이프라인으로 처리한다. 다만 아래 인프라는 재사용한다.

- 기존 webhook 수신/명령 파싱 진입 구조
- 기존 user lock
- 기존 Iris reply 전송
- 기존 `prompt.Store`
- 기존 `security.Guard`
- 기존 Valkey 클라이언트와 세션 저장 패턴

반대로 아래 요소는 시뮬 전용으로 분리한다.

- 시뮬 명령 분기
- 시뮬 프롬프트 키 (`sim.*`)
- 시뮬 상태 저장소
- 시뮬 세션 네임스페이스
- 시뮬 state-update 단계

### Service Shape

`internal/bot/service.go`에 전용 흐름을 추가한다.

- `handleSimCommand`
- `handleSimSaveCommand`
- `handleSimLoadCommand`
- `handleSimResetCommand`
- `runSimulationPipeline`

이 경로는 기존 `runAnswerPipeline`과 보안 처리 패턴은 공유하지만, 일반 `bot.system` 조립 흐름은 재사용하지 않는다. 이유는 일반 Q&A 규칙과 Singulari-Tea 출력 규칙이 충돌하기 때문이다.

## Security Reuse

보안 레이어는 새로 만들지 않고 기존 경로를 전면 재사용한다.

### Reused Guard Points

- 사용자 입력: `user_prompt` 검사
- 저장 상태를 프롬프트에 넣기 전: 상태 블록 검사
- 최종 프롬프트 번들: bundle 검사
- 생성 결과: 기존 출력 검증 경로 재사용
- 불러오기 payload: 서버 측 스키마 검증 후, 프롬프트로 전달되는 값은 다시 guard 검사

### Security Rules

- `!시뮬`도 guard 실패 시 기존 실패 응답 정책을 그대로 따른다
- 세이브 데이터는 LLM에 곧바로 넘기지 않는다
- 불러오기는 먼저 서버에서 파싱/검증/정규화한 뒤 저장한다
- state-update용 JSON도 신뢰하지 않고 파싱 실패 시 버린다

## Prompt Model

시뮬 전용 프롬프트 네임스페이스를 추가한다.

```yaml
sim:
  system: ...
  final_output_rules: ...
  time_context: ...
  state:
    header: ...
    item: ...
  save:
    system: ...
    user: ...
  state_update:
    system: ...
    user: ...
```

핵심 원칙:

- `bot.*`와 `sim.*`는 완전히 분리
- Singulari-Tea 원문 규칙은 `sim.system`과 `sim.final_output_rules`에 반영
- 상태 블록은 `sim.state.*`로 별도 렌더링
- 저장 export와 state-update는 각각 JSON 전용 프롬프트를 둔다

### Prompt Composition Order

시뮬 턴의 메시지 조립 순서는 아래와 같이 고정한다.

1. `sim.system`
2. `sim.final_output_rules`
3. `sim.time_context`
4. 시뮬 상태 블록
5. 시뮬 대화 이력
6. 현재 사용자 입력

### Prompt/Message Loading

`internal/app/app.go`의 `loadBotStores()` 단계에서 기존 `bot.*` 요구사항과 함께 시뮬 키도 검증한다.

- static: `sim.system`, `sim.final_output_rules`
- dynamic: `sim.time_context`, `sim.state.header`, `sim.state.item`, `sim.save.system`, `sim.save.user`, `sim.state_update.system`, `sim.state_update.user`

메시지 템플릿도 `configs/messages.ko.yml`에서 `bot.sim.*` 키를 `msgProvider.Require(...)` 대상으로 추가한다.

## Data Model

시뮬은 일반 세션 텍스트만으로 복원하지 않고, 별도 상태 스냅샷을 함께 저장한다.

### Session History

기존 Valkey list 패턴을 재사용한다.

- 키 예시: `chatbot:sim:session:{room:thread:user}`
- 값 구조: 기존 `session.Turn`과 유사한 user/assistant turn pair

용도:

- 최근 시뮬 대화 문맥 유지
- 프롬프트 continuity 제공

### State Snapshot

별도 JSON blob을 저장한다.

- 키 예시: `chatbot:sim:state:{room:thread:user}`

초기 버전 DTO 예시:

```go
type SimState struct {
    Version int `json:"version"`

    Session struct {
        Turn       int       `json:"turn"`
        StartedAt  time.Time `json:"startedAt"`
        UpdatedAt  time.Time `json:"updatedAt"`
        Terminal   bool      `json:"terminal"`
        SaveHintAt int       `json:"saveHintAt"`
    } `json:"session"`

    Protagonist struct {
        Name           string `json:"name"`
        Age            string `json:"age"`
        NativeLanguage string `json:"nativeLanguage"`
        Class          string `json:"class"`
        Livelihood     string `json:"livelihood"`
        Skills         string `json:"skills"`
        Limits         string `json:"limits"`
    } `json:"protagonist"`

    World struct {
        LocationName string  `json:"locationName"`
        Latitude     float64 `json:"latitude"`
        Longitude    float64 `json:"longitude"`
        TimeText     string  `json:"timeText"`
        Weather      string  `json:"weather"`
        MoonPhase    string  `json:"moonPhase"`
        Temperature  string  `json:"temperature"`
        EventName    string  `json:"eventName"`
        Progress     string  `json:"progress"`
    } `json:"world"`

    Narrative struct {
        Summary        []string          `json:"summary"`
        Inventory      []string          `json:"inventory"`
        OpenThreads    []string          `json:"openThreads"`
        Flags          map[string]string `json:"flags"`
        Hope           string            `json:"hope"`
        CriticalState  string            `json:"criticalState"`
        LanguageMode   string            `json:"languageMode"`
        AbsoluteLawShown bool            `json:"absoluteLawShown"`
    } `json:"narrative"`
}
```

핵심 원칙:

- 텍스트 전체가 아니라 복원에 필요한 권위 있는 상태만 저장
- 중요하지 않은 디테일은 세이브 데이터에서 제외
- 세이브 포맷 버전 필드를 포함해 후속 호환성 확보

## Save / Load

새 세션 이동 지원을 위해 export/import를 제공한다.

### Save Output

`!시뮬 저장`은 현재 `SimState`를 압축/정규화한 portable payload를 반환한다.

- 기본 형식: 코드블록 안 JSON
- 포함 정보: 복원에 필요한 핵심 상태만
- 제외 정보: 전체 대화 전문, 사소한 묘사, 중복 정보

예시 형태:

```json
{
  "type": "chatbotgo.sim.save",
  "version": 1,
  "savedAt": "2026-03-27T10:00:00Z",
  "state": { "... condensed sim state ..." }
}
```

### Load Input

`!시뮬 불러오기 <세이브데이터>`는 아래 순서로 처리한다.

1. 코드블록 또는 원문에서 payload 추출
2. 최대 길이 제한 확인
3. JSON 파싱
4. `type`, `version`, 필수 필드 검증
5. 서버 측 정규화
6. guard 검사
7. 시뮬 상태 저장
8. 복원 성공 메시지 + 현재 상태 요약 반환

### Save Recommendation

20턴마다 저장 권장 힌트를 노출한다.

- 사용자가 보는 본문 포맷을 깨지 않도록 시뮬 UI 내부 상태행이나 짧은 안내로 표시
- 강제 중단이 아닌 권장만 제공

## LLM Flow

시뮬 한 턴은 두 단계로 처리한다.

### Step 1: Narrative Generation

입력:

- 현재 `SimState`
- 최근 시뮬 세션 이력
- 현재 사용자 입력

출력:

- Singulari-Tea 규칙을 만족하는 사용자 대면 본문

정책:

- `AllowWebSearch`는 `false`
- 일반 `memory-service` 검색은 사용하지 않음
- 일반 memory capture도 사용하지 않음

### Step 2: State Update

입력:

- 이전 `SimState`
- 현재 사용자 입력
- Step 1에서 생성된 본문

출력:

- 엄격한 JSON 형태의 새 `SimState`

이유:

- 본문 생성 품질과 구조화 상태 저장을 분리해야 안정적이다
- 한 번의 자유 텍스트 생성으로 두 책임을 동시에 처리하면 장기적으로 상태 누락이 커진다

## Failure Handling

| 상황 | 동작 |
|---|---|
| 본문 생성 실패 | 기존 generation failure 응답 재사용 |
| state-update JSON 파싱 실패 | 새 상태 폐기, 이전 상태 유지, warn 로그 |
| state 저장 실패 | 사용자 응답은 유지, 저장만 실패 로그 |
| 불러오기 payload invalid | 복원 거부 + 형식 오류 메시지 |
| terminal 상태 이후 일반 입력 | 종료 상태만 반환, 일반 선택지 UI 미출력 |

핵심 원칙:

- 사용자 응답 가용성과 상태 정합성을 분리
- 상태 저장 실패가 곧바로 사용자 응답 실패가 되지 않게 함

## Memory and Search Isolation

시뮬 모드에서는 일반 장기 메모리와 웹 검색을 기본 차단한다.

이유:

- 실제 사용자 장기 메모리가 세계 상태를 오염시킬 수 있음
- 웹 검색은 세계 내 정보가 발견을 통해 드러나야 한다는 규칙과 충돌

적용 방식:

- `s.memory.LoadContext(...)` 호출 생략
- `memoryCapture.Enqueue(...)` 생략
- generator 요청에서 `AllowWebSearch: false`

단, 입력/상태/결과에 대한 guard 검사 자체는 유지한다.

## Reset Behavior

`!시뮬 리셋`은 아래를 함께 지운다.

- 시뮬 상태 스냅샷
- 시뮬 전용 세션 이력

일반 `!질문` 세션과 일반 장기 메모리는 건드리지 않는다.

## Implementation Layers

### Parser

`internal/bot/parser.go`

- `CommandSim`
- `CommandSimSave`
- `CommandSimLoad`
- `CommandSimReset`

하위 명령 파싱:

- `!시뮬`
- `!시뮬 저장`
- `!시뮬 불러오기 ...`
- `!시뮬 리셋`
- 나머지 텍스트는 `CommandSim`의 prompt로 전달

주의:

- `!시뮬 불러오기`는 나머지 raw text를 그대로 payload로 보존해야 하므로, 서비스 단에서 첫 토큰만 명령으로 분리하고 이후 텍스트와 개행은 유지하는 파싱이 필요하다.

### Service

`internal/bot/service.go`

- 신규 command handler 등록
- 시뮬 전용 저장소 의존성 추가
- 시뮬 전용 pipeline 추가

### App Wiring

`internal/app/app.go`

- Valkey 기반 시뮬 상태 저장소 생성
- `bot.NewService(...)` 호출 시 시뮬 저장소 의존성 주입
- 기존 guard, prompt store, message provider는 그대로 재사용

### State Store

신규 패키지 예시: `internal/simstate`

- `Load`
- `Save`
- `Reset`
- `Export`
- `Import`

Valkey 기반 JSON blob 저장을 우선 사용

### Prompt Composer

시뮬 전용 composer 추가 또는 기존 composer 확장

권장:

- 일반 Q&A와 강하게 분리하기 위해 `simPromptComposer` 별도 구현

### Messages

`configs/messages.ko.yml`

추가 메시지 예시:

- `bot.sim.reset.done`
- `bot.sim.save.empty`
- `bot.sim.save.done`
- `bot.sim.load.done`
- `bot.sim.load.invalid`
- `bot.sim.errors.state_update_failed`

## Test Plan

| 대상 | 테스트 |
|---|---|
| `parser.go` | `!시뮬`, `!시뮬 저장`, `!시뮬 불러오기`, `!시뮬 리셋` 파싱 |
| 시뮬 저장소 | state/session 키 분리, load/save/reset, export/import round-trip |
| `service.go` | 신규 시작, 기존 재개, 저장, 불러오기, 리셋, terminal 상태 |
| prompt composer | `sim.*` 조립 순서, 상태 블록 포함, 일반 `bot.*`와 분리 |
| security | 입력/상태/bundle/결과가 기존 guard 경로를 모두 타는지 |
| state update | JSON parse 실패 시 이전 상태 유지 |
| search/memory isolation | 시뮬 경로에서 `AllowWebSearch=false`, memory load/capture skip |

## Non-Goals

1차 구현 범위에서 제외:

- 파일 첨부 기반 세이브 다운로드
- 세이브 중요도 옵션 커스터마이징
- 복수 세이브 슬롯 관리
- 시뮬 상태의 PostgreSQL 영속화
- 일반 `!질문`과의 상호 변환
