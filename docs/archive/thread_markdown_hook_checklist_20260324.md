# Kakao `thread + markdown` 후킹 체크리스트

> 개인정보 보호: 아래 room/user/thread/log 식별자는 합성 값이며, 같은 값의 참조 관계와 JSON 값 형식만 보존합니다.

## 1. 우선순위

1. `Yq.j.u / h / w / v`로 세션 파괴 원인 확정
2. `AbstractC0671k.b(Intent)`로 parser 분기 확정
3. `C0637A.v(...)`로 markdown baseline 확보
4. `C0674n` / `q.t().f(...)`로 thread baseline 확보
5. `ChatSendingLogRequest.f.u(...)`에서 same-builder evidence 확인
6. `chatlog.c.Companion.x(...)`에서 DB 반영 확인
7. 마지막에만 `C0637A` 기준 graft 시도

---

## 2. 후킹 대상

### A. 세션/저장소
- `Yq.j.u()`
- `Yq.j.h(CorruptionException)`
- `Yq.j.w()`
- `Yq.j.v()`
- `Yq.a.e()`
- `Yq.a.f()`
- `Yq.a.i()`
- `ry0.C2878c.o(key, value)`
- `ry0.C2878c.p(key, transform)`
- `ry0.C2878c.g(key, cont)`

### B. parser / sender
- `AbstractC0671k.Companion.b(Intent)`
- `C0637A.<init>`
- `C0637A.v(...)`
- `C0673m.<init>`
- `C0673m.a/b/f(...)`
- `C0674n.<init>`
- `C0674n.t(...)`
- `C0674n.v(...)`
- `q.t().f(...)`
- `ChatSendingLogRequest.f.u(...)`
- `com.kakao.talk.db.model.chatlog.c.Companion.x(...)`

### C. transport 확인
- `Jo.d` upload send path
- `com.kakao.talk.core.loco.d.W1(...)`
- `com.kakao.talk.core.loco.d.g1(...)`

---

## 3. 로그 포맷

### 공통 JSONL 포맷

```json
{
  "ts": 1711212345678,
  "phase": "submit",
  "pid": 1234,
  "tid": 88,
  "cls": "ry0.C0637A",
  "method": "v",
  "caller": "ry0.C0637A.v",
  "chatId": 9000037,
  "messageType": "Text",
  "message": "**MARKER**",
  "attachment": {"callingPkg":"com.kakao.talk","markdown":true},
  "scope": 0,
  "threadId": null,
  "builderId": "0x71a2",
  "stackTop": ["...", "..."]
}
```

### auth 계열 추가 필드

```json
{
  "phase":"auth",
  "cls":"Yq.j",
  "method":"u",
  "localUser":{"sizeBefore":280,"sizeAfter":56,"shaBefore":"...","shaAfter":"..."},
  "encryptedApp":{"sizeBefore":180,"sizeAfter":86,"shaBefore":"...","shaAfter":"..."},
  "stackTop":["...","..."]
}
```

---

## 4. 단계별 기대 결과

### 단계 1. `Yq.j` 계열

#### 기대 결과
- `u()`가 뜨면 full reset
- `h()`가 뜨면 corruption recovery
- `w()`만 뜨면 부분 auth reset

#### 실패 의미
- live account에서 `u()`/`h()` 재발 = 해당 문맥 금지

---

### 단계 2. parser

#### 기대 결과
- markdown baseline → `C0637A`
- `ACTION_SEND_CHAT_MESSAGE` → `C0673m`
- pure thread share → `C0674n`

#### 실패 의미
- `ACTION_SEND_CHAT_MESSAGE + EXTRA_COMMUNITY_THREAD_INFO`가 계속 `C0673m`로 가면 parser-level 결합 기대 금지

---

### 단계 3. markdown baseline (`C0637A`)

#### 기대 결과
- `attachment.markdown=true`
- `message=text`
- `scope` 기본값
- `threadId=null`

#### 실패 의미
- markdown-safe baseline 자체가 불안정하면 graft 시도 중단

---

### 단계 4. thread baseline (`C0674n` / `q.t().f`)

#### 기대 결과
- `threadId` / `referrer` 존재
- 일반 text builder 흔적은 없을 가능성 큼

#### 실패 의미
- thread path가 share/forward 성격이면 `C0674n` 직접 확장 우선순위 하락

---

### 단계 5. `ChatSendingLogRequest.f.u(...)`

#### 기대 결과
- markdown-only: `markdown=true`, `threadId=null`
- thread-only: `threadId!=null`, `markdown=false`
- hybrid candidate: `markdown=true` + `scope=2` + `threadId!=null`

#### 가장 중요한 판정
아래가 같은 object에서 한 번이라도 보이는가:

```json
{"attachment":{"markdown":true},"message":"**...**","scope":2,"threadId":9000014}
```

#### 실패 의미
- 끝까지 안 보이면 same-builder evidence 없음

---

### 단계 6. `chatlog.c.Companion.x(...)`

#### 기대 결과
- submit 값이 DB 모델에도 그대로 반영

#### 실패 의미
- submit에만 있고 persist에서 빠지면 무의미

---

### 단계 7. graft

#### 시도 위치 우선순위
1. `C0637A.v(...)` builder 단계
2. `ChatSendingLogRequest.f.u(...)` 직전

#### 성공 기준
- `attachment.markdown=true`
- `scope=2`
- `threadId=<root>`
- 실제 UI에서 thread 내부 렌더
- 세션 유지
- `LocalUser_DataStore.pref` 불변

#### 즉시 중단 조건
- `Yq.j.u/h` 발동
- 파일 급감
- 로그아웃
- same-builder evidence 없이 더 아래 mutation만 필요해짐
