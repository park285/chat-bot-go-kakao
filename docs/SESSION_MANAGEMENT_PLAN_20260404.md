# 사용자 세션 관리 + 자동 압축 구현 플랜

- **작성일**: 2026-04-04
- **상태**: 최종 확정 — 3라운드 리뷰 완료, 33건 전건 해결
- **선행 작업**: SSE 스트리밍 + 진행 알림 구현 완료
- **리뷰 이력**:
  - GPT 1차: 11건 (CRITICAL 1, HIGH 5, MEDIUM 4, INFO 1) — 전건 해결
  - Claude 1차: 16건 (CRITICAL 3, HIGH 5, MEDIUM 6, LOW 3, INFO 4) — 전건 해결
  - GPT 2차: 6건 (CRITICAL 1, HIGH 3, MEDIUM 2) — 전건 해결

---

## 1. 목표

### 1.1 세션 관리

1. **`!세션`** 명령으로 사용자가 자신의 세션 목록을 조회
2. **`!세션 [번호]`** 로 다른 세션의 대화 컨텍스트를 로드하여 이어가기
3. **`!세션 삭제 [번호...]`** 로 세션 삭제
4. **`!세션 핀 [번호]`** 으로 세션 TTL 면제 (무기한 보존)
5. **`!세션 새로`** 로 새 빈 세션 시작
6. **NoSQL + SQL 복합 인덱스** — Valkey(빠른 조회) + PostgreSQL(메타데이터 영속)

### 1.2 자동 압축 (Claude 스타일)

7. 모든 `!질문`에서 턴 수가 임계치를 넘으면 **자동으로** 오래된 턴을 요약 압축
8. **SessionMaxTurns** 12 → 30 증가 (압축 실효성 확보)
9. 동기 압축 + 사용자 알림 ("대화 맥락을 정리하고 있습니다...")
10. Background pre-computation으로 반복 압축 지연 방지

### 1.3 세션별 모델 선택

11. 사용자가 세션마다 **모델 + temperature** 선택 가능
12. 허용 모델 allowlist (관리자 env), temperature 범위 제한
13. 압축은 시스템 기본 모델 고정 (별도 설정 없음)

---

## 2. 현재 구조 분석

### 2.1 세션 저장 (Valkey)

```
키:     chatbot:session:{room[:thread[:user]]}
타입:   List (JSON-encoded Turn 원소)
TTL:    SessionTTL (config, 기본 24h)
최대:   SessionMaxTurns × 2 원소 (LTRIM)
```

- `AppendTurnPair` — user turn + assistant turn을 LPUSH → LTRIM → EXPIRE
- `Load` — LRANGE로 최신부터 읽고 역순 정렬 (오래된→최신)
- `Reset` — DEL

### 2.2 세션 스코프

모든 세션 연산은 `(roomID, threadID, userID)` 3-tuple로 분리됨.
카카오 user_id는 방마다 다르므로, `room+user` 스코프가 자연 개인화 단위.

### 2.3 부재 기능

- 유저별 세션 열거 인덱스 없음
- 세션 간 전환(로드) 메커니즘 없음
- 세션 메타데이터(미리보기, 핀 여부, 생성 시각) 없음
- 일반 사용자용 세션 명령 없음 (`!관리자 세션`만 존재)
- 긴 대화의 자동 압축 없음
- 세션별 모델/temperature 선택 없음

---

## 3. 설계

### 3.1 session_id 아키텍처 [G1-1 해결]

`threadID`를 세션 식별자로 재사용하면 `!세션 새로`가 구조적으로 불가.
**명시적 `session_id` (ULID)** 를 도입한다.

```
기존:  chatbot:session:{room:thread:user}     ← threadID가 세션 식별자
변경:  chatbot:session:{session_id}            ← ULID가 세션 식별자

session_id = ULID (time-sortable, globally unique, 26자, crypto/rand entropy)
seq        = per-(room,user) 단조증가 정수 (유저 대면용, 불변, metadata 저장)
```

ULID collision 시 unique constraint violation → retry with new ULID. [C1-L2]

### 3.2 Valkey 키 체계

| 키 | 타입 | TTL | 용도 |
|----|------|-----|------|
| `chatbot:session:{session_id}` | List | SessionTTL (pinned→없음) | 대화 턴 이력 |
| `chatbot:session-index:{room}:{user}` | Sorted Set | 없음 | 유저별 세션 목록 (member=session_id, score=last_activity) |
| `chatbot:active-session:{room}:{user}` | String | SessionTTL | 활성 세션 포인터 (value=session_id) |
| `chatbot:session-pinned:{session_id}` | String | 없음 | 핀 상태 ("1") |
| `chatbot:session-summary:{session_id}` | String | SessionTTL | 압축 요약 캐시 |
| `chatbot:session-rev:{session_id}` | String (integer) | SessionTTL (pinned→없음) | 세션 revision (background compressor CAS용) [G2-2] |
| `chatbot:session-compressing:{session_id}` | String | 30s (NX) | 압축 중 lock (동시 압축 방지) [C1-M6] |

**Ghost entry 관리** [G1-8, C1-H4]:
- `session-index` ZSET은 영구 키이나, 세션 만료 시 ghost entry가 남을 수 있음
- **세션 존재 판정 = PostgreSQL metadata row 기준** [G2-4]
- Background prune goroutine (`SESSION_INDEX_PRUNE_INTERVAL`, 기본 1h)이 ZSET member 중 metadata row 없는 것을 ZREM
- Per-user 상한: `SESSION_MAX_COUNT=50`. 생성 시 초과하면 가장 오래된 unpinned 세션 자동 prune [G1-8]
- Pinned 별도 상한: `SESSION_MAX_PINNED=10`. 초과 시 "핀 해제 후 시도하세요" 안내 [C1-M4]
- Valkey 인덱스 유실 시 PostgreSQL metadata에서 인덱스만 재구축 가능 (대화 본문 복구는 불가) [G1-10, C1-M10]

### 3.3 PostgreSQL session_metadata

```sql
CREATE TABLE IF NOT EXISTS session_metadata (
    session_id  TEXT        PRIMARY KEY,
    room_id     TEXT        NOT NULL,
    user_id     TEXT        NOT NULL,
    thread_id   TEXT        NOT NULL DEFAULT '',   -- 생성 시점의 origin thread
    seq         INT         NOT NULL,              -- per-(room,user) 단조증가 [G1-6, C1-L3]
    preview     TEXT,                               -- 첫 user 메시지 40자
    summary     TEXT,                               -- 압축 요약 (영속 사본)
    turn_count  INT         NOT NULL DEFAULT 0,
    pinned      BOOLEAN     NOT NULL DEFAULT false,
    model       TEXT        NOT NULL DEFAULT '',    -- 세션별 모델 (빈 = 기본값)
    temperature DOUBLE PRECISION,                   -- 세션별 temperature (NULL = 기본값)
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (room_id, user_id, seq)
);

CREATE INDEX IF NOT EXISTS idx_session_meta_user
    ON session_metadata (room_id, user_id, updated_at DESC);

CREATE INDEX IF NOT EXISTS idx_session_meta_pinned
    ON session_metadata (room_id, user_id) WHERE pinned = true;
```

**세션 관리 기능 활성화 시 metadata repo 필수** [G2-6]. 배포 순서:
1. DDL 선반영
2. 코드 배포
3. Feature enable

metadata write 실패는 사용자 명령 실패로 surface.

### 3.4 인터페이스 분리 [G1-7]

```go
// 기존 — sessionID 기반으로 시그니처 변경 [C1-H3]
type sessionStore interface {
    Load(ctx context.Context, sessionID string) (session.Session, error)
    AppendTurnPair(ctx context.Context, sessionID, prompt, answer string) error
    Reset(ctx context.Context, sessionID string) error
}

// 신규: 세션 카탈로그 (인덱스 + 활성 포인터 + 생성/삭제)
type sessionCatalog interface {
    CreateSession(ctx context.Context, roomID, userID, threadID string) (sessionRef, error)
    DeleteSession(ctx context.Context, roomID, userID, sessionID string) error
    ListSessions(ctx context.Context, roomID, userID string, limit int) ([]sessionRef, error)
    GetActiveSession(ctx context.Context, roomID, userID string) (string, error)
    SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error
    ClearActiveSession(ctx context.Context, roomID, userID string) error
    MigrateLegacySession(ctx context.Context, roomID, threadID, userID string) (sessionRef, error)
}

// 신규: 핀
type sessionPinner interface {
    Pin(ctx context.Context, sessionID string) error
    Unpin(ctx context.Context, sessionID string, ttl time.Duration) error
}

// 신규: 메타데이터 (PostgreSQL)
type sessionMetadataRepo interface {
    Upsert(ctx context.Context, meta SessionMetadata) error
    GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]SessionMetadata, error)  // [G1-11]
    Delete(ctx context.Context, sessionID string) error
    SetPinned(ctx context.Context, sessionID string, pinned bool) error
    NextSeq(ctx context.Context, roomID, userID string) (int, error)
    UpdateModel(ctx context.Context, sessionID, model string) error
    UpdateTemperature(ctx context.Context, sessionID string, temperature *float64) error
}
```

`sessionStore` 시그니처 변경 영향: `appSessionManager` interface, admin handler `SessionManager`, 전 test stub. [C1-H3]

### 3.5 락 체계 [G1-2, G1-3, G2-1]

```
기존 스코프:
  userLockScopeAsk   = "ask"    → bot:lock:ask:{room}:{session_id}:{user}   ← 변경됨
  userLockScopeImage = "image"  → bot:lock:image:{room}:{thread}:{user}
  userLockScopeSim   = "sim"    → bot:lock:sim:{room}:{thread}:{user}
  userLockScopeDraw  = "draw"   → bot:lock:draw:{user}

신규 스코프:
  userLockScopeSession = "session" → bot:lock:session:{room}:{user}
```

**ask 락 키를 resolved `session_id` 기준으로 변경** [G2-1]:
- `resolveActiveSession` 이후 session_id가 확정된 뒤 ask 락 획득
- 같은 세션에 대한 질문은 thread가 달라도 직렬화
- 기존 session override 없는 경로(legacy)에서는 session_id = thread 기반 fallback

**세션 변경 명령 이중 락** [C1-C3]:
```
!세션 [번호]/삭제/핀/새로:
  1. acquire userLockScopeSession (room:user)   ← 세션 변경 직렬화
  2. acquire userLockScopeAsk (room:session_id:user) ← 진행 중인 질문 완료 대기
  3. 세션 변경 수행
  4. release ask lock
  5. release session lock
```

### 3.6 messageContext 확장

```go
type messageContext struct {
    roomID                 string
    threadID               string    // 원래 webhook thread (reply용)
    activeSessionID        string    // 세션 연산용 (session_id)
    activeThreadID         string    // 세션의 origin thread (메모리 연속성)
    threadScope            int
    observedThreadID       string
    chatLogID              string
    roomType               string
    roomLinkID             string
    userID                 string
    memoryEnabled          bool
    compressionNotified    bool      // 압축 알림 전송 여부 [C1-M2]
    sessionModel           string    // 세션별 모델 (빈 → 기본)
    sessionTemperature     *float64  // 세션별 temperature (nil → 기본)
}
```

**오버라이드 영향 범위:**

| 연산 | 사용 값 | 근거 |
|------|---------|------|
| 세션 Load/Append | `activeSessionID` | 세션 식별 |
| ask 락 | `activeSessionID` | 동일 세션 직렬화 [G2-1] |
| 메모리 캐처 | `activeThreadID` | 대화 연속성 |
| 프롬프트 캐시 키 | `activeSessionID` + `sessionModel` + `sessionTemperature` | 세션+모델 단위 캐시 [G2-3] |
| Iris reply | `threadID` (원래) | 사용자가 있는 스레드로 응답 |
| 세션 변경 락 | `room:user` | 세션 전환 직렬화 |
| 로그/메트릭 | 양쪽 기록 | 디버깅 |

### 3.7 자동 압축 (Claude 스타일)

모든 `!질문`에서 세션 관리와 **독립적으로** 동작. 세션 키 형식 무관.

#### 3.7.1 설정

| 환경변수 | SessionConfig 필드 | 기본값 | 설명 |
|---------|-------------------|--------|------|
| `SESSION_MAX_TURNS` | `MaxTurns` | `30` ← (12→30) | 세션당 최대 Q/A 쌍 수 |
| `SESSION_COMPRESS_THRESHOLD` | `CompressThreshold` | `8` | 이 쌍 수 초과 시 압축 |
| `SESSION_COMPRESS_RECENT_TURNS` | `CompressRecentTurns` | `5` | 전체 유지할 최근 쌍 수 |
| `SESSION_COMPRESS_TIMEOUT` | `CompressTimeout` | `15s` | 압축 LLM 타임아웃 |

압축 모델: 시스템 기본 모델 고정 (CHAT_MODEL / CLIPROXY_TEMPERATURE / CLIPROXY_REASONING_EFFORT).
별도 `SESSION_COMPRESS_MODEL` 등의 env 없음.

#### 3.7.2 압축 흐름

```
!질문 수신 → handleAsk → runAnswerPipeline → composeAnswerMessages

loadPromptInputs(ctx, meta, promptText):
  ├─ goroutine A (세션 + 압축, 순차) [C1-I4]:
  │   ├─ session.Load(activeSessionID) → turns (최대 30쌍)
  │   ├─ [turns > compressThreshold × 2?]
  │   │   ├─ YES:
  │   │   │   ├─ GET chatbot:session-summary:{sessionID}
  │   │   │   ├─ HIT  → Session{Summary: cached, Turns: recent 5쌍}
  │   │   │   └─ MISS:
  │   │   │       ├─ SET NX chatbot:session-compressing:{sessionID} EX 30  [C1-M6]
  │   │   │       ├─ NX 실패 → 전체 turns fallback
  │   │   │       ├─ NX 성공:
  │   │   │       │   ├─ sendReply("bot.session.compressing")
  │   │   │       │   ├─ meta.compressionNotified = true
  │   │   │       │   ├─ GET chatbot:session-rev:{sessionID} → startRevision
  │   │   │       │   ├─ generator.Complete(ctx, compressionPrompt, olderTurns)
  │   │   │       │   ├─ [summary 길이 < 20자?] → 불량 → 전체 turns fallback [C1-H2]
  │   │   │       │   ├─ GET chatbot:session-rev:{sessionID} → currentRevision
  │   │   │       │   ├─ [startRevision == currentRevision?]
  │   │   │       │   │   ├─ YES → SET summary cache
  │   │   │       │   │   └─ NO → 결과 폐기 (revision mismatch) [G2-2]
  │   │   │       │   └─ Session{Summary: summary, Turns: recent 5쌍}
  │   │   │       └─ LLM 실패/타임아웃 → 전체 turns fallback [C1-H2]
  │   │   └─ NO → Session{Turns: all turns}
  │   └─ return sessionState
  │
  └─ goroutine B (메모리 — 병렬):
      └─ memory.LoadContext(...)

  wait both → compose prompt
```

#### 3.7.3 프롬프트 구성 [C1-H5]

Summary는 **session turns 직전, memory block 이후**에 배치:

```
[system] bot.system
[system] bot.final_output_rules
[system] bot.time_context
[system] memory blocks...
[system] "[이전 대화 요약]\n" + sess.Summary   ← (있을 때만)
[user/assistant] recent session turns
[user] current prompt
```

Guard 검증에서 summary는 source=`"session_summary"`로 분류. [C1-H5]

#### 3.7.4 Session 구조체 확장

```go
type Session struct {
    Summary string // 빈 문자열이면 요약 없음
    Turns   []Turn
}
```

#### 3.7.5 압축 프롬프트 (prompts.ko.yml 추가)

```yaml
session:
  compress: |
    다음은 사용자와 AI 어시스턴트 사이의 대화 기록입니다.
    이 대화의 핵심 맥락을 500자 이내로 요약해주세요.

    포함할 내용:
    - 주요 주제와 사용자의 의도
    - 논의된 결정사항과 합의점
    - 아직 미해결인 질문이나 과제
    - 사용자가 언급한 중요한 수치, 이름, 기술 용어

    요약만 출력하세요. 다른 설명은 불필요합니다.

    [대화 기록]
    {conversation}
```

#### 3.7.6 Streaming notify 연동 [C1-M2]

`compressionNotified` 플래그가 true면 `runStreamNotifiers`에서 **1차 알림 스킵**:

```go
func (s *Service) runStreamNotifiers(ctx context.Context, meta *messageContext, doneCh <-chan struct{}) {
    if !meta.compressionNotified {
        // 1차 알림 (기존 로직)
    }
    // 2차 알림 (기존 로직)
}
```

#### 3.7.7 Background pre-computation [C1-H1, G2-2, G2-5]

`finalizeAnswer` 이후 턴 수가 임계치 초과 시, **별도 `summaryTaskQueue`** 에 background 요약 생성 작업 enqueue:

```
finalizeAnswer
  ├─ AppendTurnPair Lua (summary cache DEL + revision INCR 포함)
  └─ [turns > compressThreshold?]
      └─ YES → summaryTaskQueue.Submit(func() {
              startRev := GET session-rev
              summary := generator.Complete(compressionPrompt, ...)
              currentRev := GET session-rev
              if startRev == currentRev {
                  SET session-summary cache
              }
          })
```

`summaryTaskQueue`는 `captureTaskQueue`와 **별도 pool** (workers=2, queueSize=64). [G2-5]
Memory capture와 리소스 경합 없음.

#### 3.7.8 압축 예시 (30쌍 세션)

```
전체 로드:   30쌍 = 60 turns → 프롬프트에 전부 주입
압축 로드:   25쌍 요약(~500자) + 5쌍 전체 → 요약 1개 + 10 turns
토큰 절감:   ~80% (25쌍 분량을 500자로 축약)
```

### 3.8 명령어 체계

```
!세션                      → 세션 목록 (CommandSessionList)
!세션 [번호]               → 세션 로드 (CommandSessionLoad)
!세션 삭제 [번호...]       → 세션 삭제 (CommandSessionDelete)
!세션 핀 [번호]            → 세션 핀   (CommandSessionPin)
!세션 핀해제 [번호]        → 세션 핀해제 (CommandSessionUnpin)
!세션 새로                 → 새 세션 시작 (CommandSessionNew)  [C1-M1]
!세션 모델                 → 현재 모델 표시 (CommandSessionModel)
!세션 모델 [이름]          → 모델 변경 (CommandSessionModelSet)
!세션 모델 리셋            → 모델 기본값 복원 (CommandSessionModelReset)
!세션 온도 [0.0-1.5]      → temperature 변경 (CommandSessionTempSet)
!세션 온도 리셋            → temperature 기본값 복원 (CommandSessionTempReset)
```

**파서 분기:**

```
!세션
 ├─ (rest 없음)         → CommandSessionList
 ├─ 삭제 [번호...]       → CommandSessionDelete
 ├─ 핀 [번호]           → CommandSessionPin
 ├─ 핀해제 [번호]        → CommandSessionUnpin
 ├─ 새로                 → CommandSessionNew
 ├─ 모델                 → CommandSessionModel
 ├─ 모델 리셋            → CommandSessionModelReset
 ├─ 모델 [이름]          → CommandSessionModelSet
 ├─ 온도 리셋            → CommandSessionTempReset
 ├─ 온도 [값]            → CommandSessionTempSet
 └─ [번호]              → CommandSessionLoad
```

### 3.9 출력 포맷

```
📂 【세션 목록】

[3] api 키를 지금 3개를 돌아가면서 ... (02-16 05:17) ← 현재
[2] 안녕 (02-16 03:31)
[1] 📌 중요한 대화 (02-15 20:00)

사용법: !세션 [번호] / !세션 삭제 [번호...] / !세션 핀 [번호]
```

- 번호: **안정 `seq`** (metadata 저장, 불변, 삭제 시 gap 허용) [G1-6, C1-L3]
- `← 현재`: 활성 세션 표시
- `📌`: 핀 된 세션 표시
- 날짜: `MM-DD HH:mm` 형식 (올해면 연도 생략)
- 미리보기: 첫 사용자 메시지 40자 + `...`
- 핀 세션 삭제 시 결과에 📌 안내 포함 [C1-L1]

### 3.10 핀 메커니즘 [G1-4]

핀 상태는 Valkey `chatbot:session-pinned:{session_id}` + PostgreSQL `metadata.pinned`.
AppendTurnPair Lua script에서 pinned 키를 확인하여 **조건부 EXPIRE 생략**.

```
!세션 핀 3
  ├─ Valkey: SET chatbot:session-pinned:{session_id} "1"
  ├─ Valkey: PERSIST chatbot:session:{session_id}      (TTL 제거)
  ├─ Valkey: PERSIST chatbot:session-rev:{session_id}   (revision도 영속)
  ├─ PostgreSQL: SET pinned=true
  └─ 응답: "세션 [3]을 고정했습니다. (자동 만료 없음)"

!세션 핀해제 3
  ├─ Valkey: DEL chatbot:session-pinned:{session_id}
  ├─ Valkey: EXPIRE chatbot:session:{session_id} SessionTTL
  ├─ Valkey: EXPIRE chatbot:session-rev:{session_id} SessionTTL
  ├─ PostgreSQL: SET pinned=false
  └─ 응답: "세션 [3] 고정을 해제했습니다."
```

### 3.11 인덱스 라이프사이클

| 이벤트 | Valkey ZSET | Valkey 세션 키 | PostgreSQL metadata | 비고 |
|--------|------------|---------------|---------------------|------|
| `AppendTurnPair` | Lua: `ZADD` | Lua: LPUSH+LTRIM+조건부 EXPIRE | best-effort UPSERT | Lua로 원자화 [G1-5] |
| `!리셋` | score 갱신 | DEL (turns만) | `turn_count=0` 갱신 (row 유지) | 빈 세션은 인덱스에 남음 [G2-4, C1-I3] |
| `!세션 삭제` | `ZREM` | DEL | DELETE row | 완전 제거 |
| `!세션 핀` | — | PERSIST | `pinned=true` | + pinned 키 SET |
| `!세션 핀해제` | — | EXPIRE | `pinned=false` | + pinned 키 DEL |
| `!세션 새로` | ZADD (새 session_id) | — | INSERT (새 row) | 새 ULID 생성 [C1-M1] |
| `!세션 [번호]` | — | — | — | active-session SET만 |
| Valkey 재시작 | ZSET 유실 | turns 유실 | 유지 | 인덱스만 복구 가능, 본문 복구 불가 [G1-10, C1-M10] |
| Ghost prune | ZREM (metadata 없는 member) | — | — | Background, 1시간 주기 [C1-H4] |

### 3.12 레거시 세션 마이그레이션 [C1-C2]

첫 `!질문` 시 active pointer 없고 레거시 키 존재 시:

```
resolveActiveSession(room, user, threadID)
  ├─ GET chatbot:active-session:{room}:{user}
  ├─ 존재 → session_id 반환
  └─ 없음:
      ├─ Legacy Lua script 실행 (EXISTS + RENAME + ZADD 원자화)
      ├─ Lua 성공 → metadata INSERT (best-effort, 실패해도 ZADD로 목록 표시) [C1-C2]
      ├─ Lua 실패 (레거시 키 없음) → CreateSession (새 세션 자동 생성)
      └─ active-session SET → session_id 반환
```

### 3.13 세션별 모델 선택

**환경변수:**

| 환경변수 | 기본값 | 설명 |
|---------|--------|------|
| `SESSION_ALLOWED_MODELS` | `""` (선택 비활성화) | 쉼표 구분 허용 모델 목록 |
| `SESSION_TEMPERATURE_MIN` | `0.0` | 사용자 temperature 하한 |
| `SESSION_TEMPERATURE_MAX` | `1.5` | 사용자 temperature 상한 |

**`CompletionRequest` 확장:**

```go
type CompletionRequest struct {
    Messages        []Message
    CacheKey        string
    AllowWebSearch  bool
    ReasoningEffort string   // 기존 (시스템 레벨)
    Model           string   // 신규: 요청별 모델 오버라이드
    Temperature     *float64 // 신규: 요청별 temperature 오버라이드
}
```

`buildResponseParams` 에서 non-empty `Model` / non-nil `Temperature` 시 클라이언트 기본값 대신 사용.
기존 호출부는 빈값이므로 하위 호환.

**질답 호출 시:**

```go
req := cliproxy.CompletionRequest{
    Messages:       messages,
    CacheKey:       promptCacheKey(meta),  // session_id + model + temperature 포함 [G2-3]
    AllowWebSearch: true,
    Model:          meta.sessionModel,       // 빈 → 기본
    Temperature:    meta.sessionTemperature,  // nil → 기본
}
```

**압축 호출 시:** Model/Temperature/ReasoningEffort 전부 빈값 → 시스템 기본값.

**`promptCacheKey` 변경** [G2-3]:

```go
func promptCacheKey(meta *messageContext) string {
    parts := []string{meta.activeSessionID}
    if meta.sessionModel != "" {
        parts = append(parts, meta.sessionModel)
    }
    if meta.sessionTemperature != nil {
        parts = append(parts, fmt.Sprintf("%.2f", *meta.sessionTemperature))
    }
    return "kakao:" + truncatedHash(strings.Join(parts, ":"))
}
```

**검증:**

| 검증 | 조건 | 에러 메시지 |
|------|------|-------------|
| 모델 허용 | `SESSION_ALLOWED_MODELS` 비어있으면 선택 불가 | "모델 선택 기능이 비활성화되어 있습니다." |
| 모델 allowlist | 선택한 모델이 목록에 없음 | "사용할 수 없는 모델입니다. 사용 가능: ..." |
| temperature 범위 | min ≤ value ≤ max | "온도는 {Min}~{Max} 범위여야 합니다." |

---

## 4. Lua Scripts

### 4.1 AppendTurnPair (원자적) [G1-4, G1-5, G1-9, C1-C1, G2-2]

```lua
-- KEYS[1] = chatbot:session:{session_id}
-- KEYS[2] = chatbot:session-index:{room}:{user}
-- KEYS[3] = chatbot:session-pinned:{session_id}
-- KEYS[4] = chatbot:active-session:{room}:{user}
-- KEYS[5] = chatbot:session-summary:{session_id}
-- KEYS[6] = chatbot:session-rev:{session_id}
-- ARGV[1] = assistant turn JSON  (LPUSH 순서: 나중 것 먼저)
-- ARGV[2] = user turn JSON
-- ARGV[3] = session_id (ZSET member)
-- ARGV[4] = now (Unix epoch seconds)
-- ARGV[5] = max_elements (maxRecent * 2 - 1)
-- ARGV[6] = ttl_seconds

-- 턴 추가 + trim
redis.call('LPUSH', KEYS[1], ARGV[1], ARGV[2])
redis.call('LTRIM', KEYS[1], 0, tonumber(ARGV[5]))

-- 핀 상태 확인 → 조건부 EXPIRE [G1-4]
local pinned = redis.call('EXISTS', KEYS[3])
if pinned == 0 then
    redis.call('EXPIRE', KEYS[1], tonumber(ARGV[6]))
end

-- 인덱스 갱신 [G1-5]
redis.call('ZADD', KEYS[2], ARGV[4], ARGV[3])

-- active pointer TTL 갱신 (존재하고 현재 세션이면) [G1-9]
if redis.call('GET', KEYS[4]) == ARGV[3] then
    redis.call('EXPIRE', KEYS[4], tonumber(ARGV[6]))
end

-- summary 캐시 무효화 (stale 방지) [C1-C1]
redis.call('DEL', KEYS[5])

-- 세션 revision 증가 (background compressor CAS용) [G2-2]
redis.call('INCR', KEYS[6])
if pinned == 0 then
    redis.call('EXPIRE', KEYS[6], tonumber(ARGV[6]))
end

return redis.call('LLEN', KEYS[1])
```

### 4.2 Legacy Migration (원자적) [C1-C2]

```lua
-- KEYS[1] = chatbot:session:{room:thread:user}  (레거시)
-- KEYS[2] = chatbot:session:{session_id}          (신규)
-- KEYS[3] = chatbot:session-index:{room}:{user}
-- ARGV[1] = session_id
-- ARGV[2] = now (Unix epoch seconds)

if redis.call('EXISTS', KEYS[1]) == 0 then
    return 0
end

local ttl = redis.call('TTL', KEYS[1])
redis.call('RENAME', KEYS[1], KEYS[2])

if ttl > 0 then
    redis.call('EXPIRE', KEYS[2], ttl)
end

redis.call('ZADD', KEYS[3], ARGV[2], ARGV[1])

return 1
```

---

## 5. 시퀀스 다이어그램

### 5.1 세션 목록 (`!세션`)

```
User → Webhook → ParseCommand("!세션") → CommandSessionList
  ↓
acquire userLockScopeSession(room, user)
handleSessionList(ctx, meta)
  ├─ catalog.ListSessions(room, user, maxListSize)  → ZREVRANGE → [{session_id, score}...]
  ├─ metadata.GetBySessionIDs(sessionIDs)            → SELECT → [{preview, pinned, seq, model, ...}...]
  ├─ catalog.GetActiveSession(room, user)             → GET → activeSessionID or ""
  ├─ ghost entry 정리: metadata row 없는 ZSET member ZREM [G2-4]
  ├─ 렌더링 (seq/미리보기/날짜/핀/현재/모델 표시)
  └─ sendReply → Iris
release session lock
```

### 5.2 세션 로드 (`!세션 3`)

```
User → Webhook → ParseCommand("!세션 3") → CommandSessionLoad (Prompt="3")
  ↓
acquire userLockScopeSession(room, user)        [C1-C3]
acquire userLockScopeAsk(room, session_id, user) [C1-C3]

handleSessionLoad(ctx, meta, seq=3)
  ├─ metadata.GetBySeq(room, user, 3)  → session_id
  ├─ catalog.SetActiveSession(room, user, session_id)
  ├─ metadata에서 model/temperature 로드 → meta에 설정
  └─ sendReply("세션 [3]을 로드했습니다.")

release ask lock
release session lock
```

### 5.3 질문 파이프라인 (`!질문`)

```
User → Webhook → ParseCommand("!질문 ...") → CommandAsk
  ↓
resolveActiveSession(room, user, threadID)
  ├─ GET active-session → session_id (또는 legacy 마이그레이션 / 새 세션 생성)
  ├─ metadata에서 model/temperature 로드 → meta에 설정
  └─ meta.activeSessionID = session_id

acquire userLockScopeAsk(room, session_id, user) [G2-1]
handleAsk
  ├─ loadPromptInputs (세션 로드 + 압축 + 메모리, 병렬)
  ├─ composeAnswerMessages (summary 주입 포함)
  ├─ generateAnswer (streaming + notify, compressionNotified 반영)
  ├─ sendAnswer
  └─ finalizeAnswer
      ├─ AppendTurnPair Lua (summary DEL + revision INCR)
      ├─ metadata UPSERT (best-effort)
      └─ [threshold 초과?] → summaryTaskQueue.Submit (background pre-compute) [C1-H1]
release ask lock
```

### 5.4 레거시 마이그레이션

```
resolveActiveSession
  ├─ active pointer 없음 + 레거시 키 존재:
  │   ├─ Legacy Migration Lua 실행 (RENAME + ZADD 원자적) [C1-C2]
  │   ├─ metadata INSERT (best-effort)
  │   │   └─ 실패해도 ZADD 성공이면 목록 표시. metadata는 lazy repair [C1-C2]
  │   └─ active-session SET
  └─ active pointer 없음 + 레거시 키 없음:
      └─ CreateSession (새 ULID + ZADD + metadata INSERT)
```

---

## 6. 엣지 케이스

| 케이스 | 처리 | 참조 |
|--------|------|------|
| 세션이 0개 | "등록된 세션이 없습니다." | — |
| 존재하지 않는 번호 | "해당 번호의 세션을 찾을 수 없습니다." | — |
| 이미 현재 세션 로드 | "이미 해당 세션을 사용 중입니다." | — |
| 활성 세션 삭제 | active-session DEL 후 삭제 진행 | — |
| 핀 세션 삭제 | 허용, 결과에 📌 안내 포함 | C1-L1 |
| Valkey 인덱스 유실 | metadata에서 인덱스만 재구축 (본문 복구 불가) | G1-10, C1-M10 |
| 오버라이드 세션 TTL 만료 | resolve 시 대상 세션 존재 확인 → 없으면 pointer 정리 + 안내 | G1-9 |
| `!세션 3` → `!질문` 연속 전송 | 이중 락으로 순서 보장 | C1-C3, G2-1 |
| 빈/불량 summary | 최소 20자 검증, 불량 시 전체 turns fallback | C1-H2 |
| Background summary stale overwrite | revision CAS로 방지 | G2-2 |
| 동시 compression (같은 세션) | SET NX lock, 이미 진행 중이면 전체 turns fallback | C1-M6 |
| 핀 세션 + AppendTurnPair | Lua에서 pinned 확인 → EXPIRE 생략 | G1-4 |
| pinned 45/50개 + 새 세션 생성 | unpinned 5개 중 가장 오래된 것 prune. 전부 pinned면 안내 | C1-M4 |
| seq 삭제 시 gap | 허용 — seq는 불변, 재번호 하지 않음 | G1-6 |
| 모델 변경 후 캐시 키 | session_id + model + temperature로 cache key 변경 | G2-3 |
| noop repo 기간 세션 | ZSET에 있지만 metadata 없는 세션 → 첫 turn 읽어 preview auto-fill | C1-M3 |
| `!리셋` vs `!세션 삭제` | `!리셋` = turns만 DEL (빈 세션 유지). `!세션 삭제` = 전체 삭제 | C1-I3, G2-4 |

---

## 7. 설정 (SessionConfig sub-struct) [C1-M5]

```go
type SessionConfig struct {
    TTL                 time.Duration // SESSION_TTL (24h)
    MaxTurns            int           // SESSION_MAX_TURNS (30)
    MaxCount            int           // SESSION_MAX_COUNT (50)
    MaxPinned           int           // SESSION_MAX_PINNED (10)
    MaxListSize         int           // SESSION_MAX_LIST_SIZE (20)
    CompressThreshold   int           // SESSION_COMPRESS_THRESHOLD (8)
    CompressRecentTurns int           // SESSION_COMPRESS_RECENT_TURNS (5)
    CompressTimeout     time.Duration // SESSION_COMPRESS_TIMEOUT (15s)
    IndexPruneInterval  time.Duration // SESSION_INDEX_PRUNE_INTERVAL (1h)
    AllowedModels       []string      // SESSION_ALLOWED_MODELS ("")
    TemperatureMin      float64       // SESSION_TEMPERATURE_MIN (0.0)
    TemperatureMax      float64       // SESSION_TEMPERATURE_MAX (1.5)
}
```

기존 `Config.SessionTTL`, `Config.SessionMaxTurns` → `Config.Session.TTL`, `Config.Session.MaxTurns`로 이동.
환경변수 이름은 유지.

---

## 8. 메시지 (messages.ko.yml 추가)

```yaml
bot:
  session:
    compressing: "대화 맥락을 정리하고 있습니다. 잠시만 기다려주세요."
    list_header: "📂 【세션 목록】"
    list_empty: "등록된 세션이 없습니다."
    list_usage: "사용법: !세션 [번호] / !세션 삭제 [번호...] / !세션 핀 [번호]"
    loaded: "세션 [{Seq}]을 로드했습니다."
    load_already_active: "이미 해당 세션을 사용 중입니다."
    not_found: "해당 번호의 세션을 찾을 수 없습니다."
    load_failed: "세션을 로드하지 못했습니다. 잠시 후 다시 시도해주세요."
    load_expired: "로드한 세션이 만료되었습니다. 새 세션으로 전환합니다."
    deleted: "{Count}개 세션을 삭제했습니다."
    deleted_pinned: "고정된 세션 [{Seq}]을 삭제했습니다."
    delete_failed: "세션 삭제에 실패했습니다. 잠시 후 다시 시도해주세요."
    pinned: "세션 [{Seq}]을 고정했습니다. (자동 만료 없음)"
    unpinned: "세션 [{Seq}] 고정을 해제했습니다."
    pin_failed: "세션 고정을 변경하지 못했습니다."
    pin_limit: "고정 가능한 세션 수({Max}개)를 초과했습니다. 기존 고정을 해제한 후 시도해주세요."
    new_started: "새 세션을 시작했습니다."
    count_limit: "세션 수 한도({Max}개)에 도달했습니다. 기존 세션을 삭제한 후 시도해주세요."
    model_current: "현재 세션 모델: {Model}"
    model_available: "사용 가능 모델: {Models}"
    model_set: "세션 모델을 {Model}(으)로 변경했습니다."
    model_reset: "세션 모델을 기본값으로 복원했습니다."
    model_disabled: "모델 선택 기능이 비활성화되어 있습니다."
    model_not_allowed: "사용할 수 없는 모델입니다. 사용 가능: {Models}"
    temp_set: "세션 온도를 {Temperature}(으)로 변경했습니다."
    temp_reset: "세션 온도를 기본값으로 복원했습니다."
    temp_invalid: "온도는 {Min}~{Max} 범위여야 합니다."
```

---

## 9. 구현 Phase

| Phase | 내용 | 주요 산출물 |
|-------|------|-------------|
| **0** | 인프라: ULID dep, Lua scripts 2개, DDL, 4개 인터페이스, metadata repo, `Session.Summary` 필드, `SessionConfig` sub-struct, `CompletionRequest.Model`/`Temperature`, config/env, **플랜 문서** (본 문서) | `session/index.go`, `session/metadata_repo.go`, `session/lua_scripts.go`, `session/compress.go`, `cliproxy/client.go` 수정, config 수정 |
| **1** | 자동 압축: `compressSession`, compression lock, summary validation, 프롬프트, 캐시, 알림, fallback, background pre-computation, streaming notify 스킵 연동, revision CAS, 별도 summaryTaskQueue | `bot/session_compress.go`, `bot/session_compress_test.go`, `prompts.ko.yml` 확장 |
| **2** | `!세션` 목록 + legacy 마이그레이션(Lua) + `resolveActiveSession` + ghost prune goroutine | `bot/session_handler.go`, `bot/session_handler_test.go`, parser 확장 |
| **3** | `!세션 [번호]` 로드 + `activeSessionID` 오버라이드 + 이중 lock (session+ask) + promptCacheKey/finalizeAnswer/memoryCapture 전파 + ask lock session_id 기반 전환 | `service.go`, `user_lock.go` 수정 |
| **4** | `!세션 새로`(새 ULID) + `!세션 삭제`(배치, pinned 경고) + `!리셋` 확장(turns DEL만, metadata turn_count=0) | handler 확장 |
| **5** | `!세션 핀/핀해제` + Lua conditional EXPIRE + pinned/revision PERSIST + pinned cap(10) | handler + Lua 확장 |
| **6** | `!세션 모델`/`!세션 온도` + allowlist 검증 + metadata model/temperature + CompletionRequest 오버라이드 | handler, cliproxy, metadata 확장 |
| **7** | 통합 와이어링: AppendTurnPair Lua 전환, SessionMaxTurns 30, `requiredBotMessageKeys`, `commandHandlers` 등록, admin handler 시그니처 수정, `appSessionManager` 수정, metadata repo 필수화 | `app.go`, `bot_builder.go`, `.env.example`, `messages.ko.yml` |
| **8** | 검증 게이트: `go test ./...` + `golangci-lint run` + `build-go-binaries.sh` + Claude/GPT 리뷰 + finding 전건 반영 | — |

---

## 10. 파일 변경 예상

### 신규 파일 (~12개)

| 파일 | 역할 |
|------|------|
| `internal/session/index.go` | Valkey ZSET 인덱스 + active session + compression lock |
| `internal/session/index_test.go` | 인덱스 단위 테스트 |
| `internal/session/lua_scripts.go` | Lua script 상수 (append, migrate) |
| `internal/session/metadata_repo.go` | PostgreSQL CRUD + DDL |
| `internal/session/metadata_repo_test.go` | repo 테스트 |
| `internal/session/compress.go` | 압축 로직 + validation + background pre-compute + revision CAS |
| `internal/session/compress_test.go` | 압축 테스트 |
| `internal/bot/session_handler.go` | !세션 명령 핸들러 전체 (list/load/delete/pin/new/model/temp) |
| `internal/bot/session_handler_test.go` | 핸들러 테스트 |
| `internal/bot/summary_queue.go` | summaryTaskQueue (별도 pool) |
| `internal/bot/summary_queue_test.go` | queue 테스트 |

### 수정 파일 (~20개)

| 파일 | 변경 |
|------|------|
| `internal/session/store.go` | `Session.Summary`, sessionID 기반 키, Lua script 호출 |
| `internal/session/store_test.go` | 시그니처 변경 반영 |
| `internal/cliproxy/client.go` | `CompletionRequest.Model`, `Temperature` + `buildResponseParams` 오버라이드 |
| `internal/cliproxy/client_test.go` | per-request model/temperature 테스트 |
| `internal/bot/service.go` | `messageContext` 확장, `resolveActiveSession`, 핸들러 등록, ask lock session_id 전환 |
| `internal/bot/service_test.go` | stub 전수 수정 |
| `internal/bot/parser.go` | `CommandSession*` 11개 + `parseSessionSubcommand` |
| `internal/bot/parser_test.go` | 세션 파서 테스트 |
| `internal/bot/prompt_composer.go` | summary 주입 (session turns 직전), guard source 분류 |
| `internal/bot/user_lock.go` | `userLockScopeSession` 추가, ask lock session_id 기반 |
| `internal/config/config.go` | `SessionConfig` sub-struct |
| `internal/config/config_test.go` | 기본값/오버라이드/검증 테스트 |
| `internal/config/load_sections.go` | env 로딩 (SessionConfig 매핑) |
| `internal/config/validate.go` | 검증 (threshold < maxTurns, recentTurns < threshold, tempMin < tempMax 등) |
| `internal/app/app.go` | metadata repo 생성, session store 확장, `appSessionManager` 시그니처 |
| `internal/app/app_test.go` | fixture 수정 |
| `internal/app/bot_builder.go` | Options 확장 (catalog, pinner, metadata, compress, summaryQueue, allowedModels) |
| `internal/admin/handler.go` | `SessionManager` interface sessionID 기반 전환 |
| `configs/messages.ko.yml` | `bot.session.*` ~25개 메시지 키 |
| `configs/prompts.ko.yml` | `session.compress` 프롬프트 |
| `.env.example` | ~10개 환경변수 추가/변경 |

---

## 11. 리뷰 Finding 해결 추적

### GPT 1차 (11건)

| # | Severity | Finding | 해결 | 참조 |
|---|----------|---------|------|------|
| G1-1 | CRITICAL | threadID를 session ID로 재사용 | session_id (ULID) 도입 | §3.1 |
| G1-2 | HIGH | active-session scope vs ask lock | userLockScopeSession (room:user) | §3.5 |
| G1-3 | HIGH | 세션 변경 명령 동시성 제어 없음 | 이중 락 (session+ask) | §3.5 |
| G1-4 | HIGH | 핀 PERSIST vs AppendTurnPair EXPIRE 충돌 | Lua conditional EXPIRE | §4.1 |
| G1-5 | HIGH | ZADD + metadata UPSERT 비원자적 | Lua 원자화 + metadata best-effort | §4.1 |
| G1-6 | HIGH | [번호] ZSET 순서 불안정 | 안정 seq (metadata, 불변) | §3.9 |
| G1-7 | MEDIUM | 인터페이스 비대화 | 4개 인터페이스 분리 + fail-open | §3.4 |
| G1-8 | MEDIUM | ZSET 무한 성장 | per-user cap 50 + prune | §3.2 |
| G1-9 | MEDIUM | active-session pointer TTL 비동기화 | Lua에서 pointer TTL 갱신 | §4.1 |
| G1-10 | MEDIUM | Valkey 복구 과대 서술 | "인덱스만 복구, 본문 불가" 명시 | §3.2 |
| G1-11 | INFO | GetByUser → GetBySessionIDs | 범위 제한 조회 | §3.4 |

### Claude 1차 (16건)

| # | Severity | Finding | 해결 | 참조 |
|---|----------|---------|------|------|
| C1-C1 | CRITICAL | Lua에 summary DEL 누락 | KEYS[5] summary 키 DEL 추가 | §4.1 |
| C1-C2 | CRITICAL | Legacy RENAME 후 metadata 실패 시 고아 | RENAME+ZADD Lua 원자화, metadata lazy repair | §3.12, §4.2 |
| C1-C3 | CRITICAL | !세션 3 → !질문 race | 이중 락 (session+ask) | §3.5 |
| C1-H1 | HIGH | 매 append마다 재압축 | Background pre-computation | §3.7.7 |
| C1-H2 | HIGH | 빈/불량 summary fallback 없음 | 최소 20자 검증 + 전체 turns fallback | §3.7.2 |
| C1-H3 | HIGH | sessionStore 시그니처 변경 영향 | 변경 범위 명시 (admin, appSessionManager, stubs) | §3.4 |
| C1-H4 | HIGH | ZSET ghost entry 영구 누적 | Background prune goroutine (1h) | §3.2 |
| C1-H5 | HIGH | Summary prompt 구조 충돌 | session turns 직전 배치 + guard source 분류 | §3.7.3 |
| C1-M1 | MEDIUM | !세션 새로가 override 해제만 | 새 ULID 생성 → 진정한 새 세션 | §3.8 |
| C1-M2 | MEDIUM | 압축 알림 + streaming notify 충돌 | compressionNotified 플래그 → 1차 알림 스킵 | §3.7.6 |
| C1-M3 | MEDIUM | noop repo 기간 metadata 누락 | ZSET에 있지만 metadata 없으면 auto-fill | §6 |
| C1-M4 | MEDIUM | pinned cap 문제 | pinned 별도 cap 10 | §3.2 |
| C1-M5 | MEDIUM | Config 구조화 | SessionConfig sub-struct | §7 |
| C1-M6 | MEDIUM | 동시 compression | SET NX lock | §3.7.2 |
| C1-L1 | LOW | 핀 세션 삭제 경고 없음 | 결과에 📌 안내 | §3.9 |
| C1-L2 | LOW | ULID collision | crypto/rand + retry | §3.1 |
| C1-L3 | LOW | stable seq 미명시 | metadata seq 컬럼 monotonic | §3.1, §3.9 |
| C1-I1 | INFO | 테스트 난이도 높은 영역 | Lua integration, migration state, timing | — |
| C1-I2 | INFO | 플랜 문서 미갱신 | 본 문서로 전체 재작성 | 본 문서 |
| C1-I3 | INFO | !리셋 vs !세션 삭제 구분 | !리셋=turns DEL만, !세션 삭제=전체 | §3.11 |
| C1-I4 | INFO | 압축과 메모리 로딩 순서 | 순차(세션+압축) + 병렬(메모리) | §3.7.2 |

### GPT 2차 (6건)

| # | Severity | Finding | 해결 | 참조 |
|---|----------|---------|------|------|
| G2-1 | CRITICAL | ask 락 room:thread:user → 동일 세션 비직렬화 | ask 락 키 session_id 기반 | §3.5 |
| G2-2 | HIGH | Background summary stale overwrite | 세션 revision + CAS | §3.7.7, §4.1 |
| G2-3 | HIGH | promptCacheKey에 model/temperature 미포함 | session_id + model + temp 포함 | §3.13 |
| G2-4 | HIGH | 빈 세션 vs ghost 구분 불가 | 존재 판정 = metadata row 기준 | §3.11 |
| G2-5 | MEDIUM | Summary queue가 capture queue 공유 | 별도 summaryTaskQueue | §3.7.7 |
| G2-6 | MEDIUM | fail-open noop에서 사용자 기능 무음 실패 | 기능 활성 시 metadata repo 필수 | §3.3 |

---

## 12. 향후 확장

1. **세션 이름 지정**: `!세션 이름 [번호] [이름]` — metadata.title 컬럼 추가
2. **세션 내보내기**: `!세션 내보내기 [번호]` — JSON/텍스트 대화 이력 출력
3. **세션 검색**: `!세션 검색 [키워드]` — preview/content 기반 검색
4. **Valkey 인덱스 복구 CLI**: PostgreSQL → Valkey 인덱스 재구축 도구
5. **압축 delta update**: 기존 summary + 새 턴만으로 incremental 요약 갱신
6. **세션 본문 영속화**: PostgreSQL에 turn 본문 저장 → Valkey 유실 시 완전 복구
