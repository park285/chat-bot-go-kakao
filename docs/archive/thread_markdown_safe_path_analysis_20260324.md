# Kakao `thread + markdown` 안전 경로 분석 및 실행 계획 (디컴파일 기반 상세 문서)

> 개인정보 보호: 아래 room/user/thread/log 식별자는 합성 값이며, 같은 값의 참조 관계와 JSON 값 형식만 보존합니다.

- 작성일: 2026-03-24
- 대상 문제: **카카오 자기 프로세스 안에서 thread 내부에 markdown text를 안전하게 보내는 경로 확보**
- 비대상:
  - `thread` 밖 markdown 전송
  - 제품적 타협안 (`thread plain text`, `markdown text-share`, 2-message degrade)
  - 외부 `uid 10087` 런타임을 운영 경로로 살리는 것
- 분석 입력:
  - 업로드된 디컴파일 소스 아카이브 `kakao-decompile-sources.tar.gz`
  - 기존 실험/조사 통합 문서
  - 저장소/런타임 관찰 결과

---

## 0. 이 문서의 결론

### 한 줄 결론

지금 문제는 `thread + markdown` 조합 자체가 없는 게 아니라, **지금까지 성공시킨 경로가 카카오 자기 프로세스 밖에서 돌아가면서 `LocalUser_DataStore.pref`를 건드려 세션을 날리는 것**이다.

### 따라서 앞으로의 목표는

1. **왜 `LocalUser_DataStore.pref`가 비워지는지 확정**한다.
2. **카카오 자기 프로세스 안에서** markdown-safe sender와 thread 필드가 같은 outgoing object에 실릴 수 있는지 확인한다.
3. 가능하면 **`C0637A` 기준 minimal graft**로 해결한다.
4. 끝까지 same-builder evidence가 안 나오면 **현재 클라이언트 빌드에는 안전한 공통 path가 없다고 결론**낸다.

---

## 1. 판단 레벨 표기

이 문서에서는 근거 강도를 아래처럼 나눈다.

- **[확정]**: 디컴파일 가시 코드에서 직접 확인됨
- **[강추정]**: 디컴파일 + 런타임 관찰을 합치면 가장 자연스러운 설명
- **[미확정]**: 후킹/실험으로만 확정 가능

오버클레임을 피하기 위해, `u()/v()/w()`처럼 decompile stub 상태인 메서드는 **보이는 부분만 근거**로 쓰고, 보이지 않는 부분은 추정으로 분리한다.

---

## 2. 지금까지 확정된 핵심 판단

### 2-1. 세션 파괴의 중심은 `LocalUser_DataStore.pref`

- **[확정]** `Yq.j`의 static init에서 DataStore 이름이 `LocalUser_DataStore.pref`로 잡힌다.
- **[확정]** 같은 클래스에서 corruption handler가 붙어 있고, 손상 시 `emptyPreferences`를 생성한다는 로그 문자열이 있다.
- **[확정]** `protectedKeySet`는 `install_referrer`, `authentication_at_install`, `old_user_id` 축으로 구성된다.
- **[강추정]** 네가 본 “토큰 대부분 소실 + 최소 키만 잔존” 상태는 `removeAllPreferences` 또는 corruption recovery와 가장 잘 맞는다.

### 2-2. parser 단계에서 이미 경로가 갈라진다

- **[확정]** `ACTION_SEND_CHAT_MESSAGE`는 먼저 `C0673m`/`C0650K`로 간다.
- **[확정]** `EXTRA_COMMUNITY_THREAD_INFO`는 그 다음 분기에서 `C0674n`로 간다.
- **[강추정]** 따라서 `ACTION_SEND_CHAT_MESSAGE + EXTRA_COMMUNITY_THREAD_INFO`를 같이 넣는다고 해서 thread-aware message path로 자연스럽게 합쳐지지 않을 가능성이 높다.

### 2-3. markdown-safe baseline은 `C0637A`

- **[확정]** `C0637A`는 `android.intent.extra.TEXT` 기반 text sender다.
- **[확정]** `EXTRA_CHAT_ATTACHMENT` 내부의 `markdown`을 attachment JSON에 복사한다.
- **[확정]** 최종 send는 `ChatSendingLog.b(...).c(attachment).j(text)...b()` 형태다.
- **[강추정]** 네가 이미 성공시킨 `text-share` 경로는 이 계열과 매우 가깝다.

### 2-4. thread-aware path인 `C0674n`은 일반 text markdown sender와 성격이 다르다

- **[확정]** `C0674n`은 `EXTRA_COMMUNITY_THREAD_INFO`를 받아 `CommunityThreadShareInfo`를 사용한다.
- **[확정]** visible code 기준 핵심 동작은 `q.t().f(sourceChatId, sourceThreadId, targetChatId, referrer, ...)`이다.
- **[강추정]** 이 경로는 “임의 text + markdown attachment sender”라기보다 **community thread share/forward**에 더 가깝다.

### 2-5. 아래 transport/DB 모델은 `scope + threadId`를 수용한다

- **[확정]** `chatlog.c.Companion.x(...)`는 `sendingLog.m0()`와 `sendingLog.r0()`를 받아 DB chat log를 만든다.
- **[확정]** `core.loco.d.W1(...)`와 `g1(...)` 시그니처에 `int scope, Long threadId`가 있다.
- **[확정]** 업로드 send path `Jo.d`도 `sendingLog.m0()`와 `sendingLog.r0()`를 업로드 호출에 전달한다.
- **[결론]** 문제는 transport capability 부족이 아니라 **안전한 construction path 부족**이다.

---

## 3. 디컴파일 근거 상세

## 3-1. `LocalUser_DataStore.pref` 축

### 3-1-1. DataStore 이름과 corruption handler

파일: `jadx-classes8/sources/Yq/j.java`

핵심 관찰:

- line 426: `LocalUser_DataStore.pref` DataStore 생성
- line 465-468: corruption 시 `emptyPreferences` 생성 로그
- line 433: `protectedKeySet` 생성

의미:

- 이 클래스는 단순 래퍼가 아니라 **메인 사용자 preference storage 진입점**이다.
- 손상 처리 로직이 붙어 있으므로, 잘못된 문맥에서 접근하면 **“리셋처럼 보이는 복구”**가 일어날 수 있다.

### 3-1-2. `removeAllPreferences` 후보 `u()`

파일: `Yq/j.java`, line 546-599

visible decompile 기준:

- line 584: `protectedKeySet` 사용
- line 586: `t(protectedKeySet, ...)` 호출
- line 590-593: 후처리성 호출 존재 (`Rq.b.f(...)`)

해석:

- **[확정]** `u()`는 `protectedKeySet`를 기준으로 동작한다.
- **[강추정]** 즉 “보호 키만 남기고 나머지를 정리”하는 full reset 성격이다.
- 네가 관찰한 파일 축소/키 잔존 패턴과 가장 잘 맞는다.

### 3-1-3. 중간 수준 정리 후보 `v()`

파일: `Yq/j.java`, line 604-606

visible decompile 기준:

- `v()`는 `t(l(), ...)`를 호출한다.
- `l()`은 `protectedKeySet`에 여러 auth/account/profile 관련 키를 더한 집합이다.

해석:

- **[확정]** `v()`는 `u()`보다 넓은 집합을 다루지 않는다. 오히려 `protectedKeySet`를 포함한 특정 key set 기준 정리다.
- **[미확정]** 정확히 어떤 사용 시나리오에서 불리는지는 호출 스택이 필요하다.

### 3-1-4. 부분 auth reset 후보 `w()`

파일:
- `Yq/j.java`, line 618-694
- `Yq/a.java`, line 253-270
- `Yq/j.java`, line 299-308, 367-368

visible decompile 기준:

- `w()`는 순서대로 `j().e()`, `j().i()`, `j().f()`를 다룬다.
- `Yq.a.e()` → `j.a.a.q()` → `encrypted_auth_token`
- `Yq.a.i()` → `j.a.a.z()` → `hashedRefreshToken`
- `Yq.a.f()` → `j.a.a.r()` → `encrypted_auth_token_v2`

해석:

- **[확정]** `w()`는 최소한 아래 3개를 정리한다.
  - `encrypted_auth_token`
  - `hashedRefreshToken`
  - `encrypted_auth_token_v2`
- **[강추정]** 파일이 극단적으로 축소되고 보호 키만 남은 상태는 `w()` 단독보다는 `u()` 또는 `h()`에 더 가깝다.

### 3-1-5. 핵심 계정 키 자체

파일: `Yq/j.java` 내부 key 정의

직접 확인 가능한 핵심 키:

- `kakaoAccountAccessToken`
- `encrypted_auth_token`
- `encrypted_auth_token_v2`
- `old_encrypted_auth_token`
- `hashedRefreshToken`
- `old_user_id`
- `authentication_at_install`

이 때문에 `LocalUser_DataStore.pref`는 **핵심 세션 저장소**로 취급해야 한다.

---

## 3-2. `encrypted_app`는 별도 저장소다

파일:
- `f90/a.java`, line 17-18
- `s90/c.java`, line 49-56
- `ry0/C2888i.java`, line 73-76, 106-107, 150-156, 197-200
- `ry0/C2878c.java`, line 620-665, 685-805

핵심 관찰:

- `encrypted_app`라는 별도 DataStore가 있다.
- 이쪽 key는 대체로:
  - `pay_token`
  - `me_hash`
  - `app_uuid`
  - `client_user_id`
  - `login_type`
  - `kakao_token`
- `client_user_id`와 `app_uuid`는 없으면 새 값 생성 가능
  - `C2888i.a()` → `lockDelegate.l("client_user_id", generator)`
  - `C2888i.m()` → `lockDelegate.l("app_uuid", generator)`
  - generator는 `UUID.randomUUID()` 기반 (`C2888i.s()`, line 197-200)

해석:

- **[확정]** `encrypted_app.preferences_pb`에 `client_user_id`가 남아 있거나 새로 생긴 것은 **세션 보존 증거가 아니다**.
- **[확정]** `C2878c`는 `o(key, null)`나 `p(key, transform)`에서 `null/blank`면 실제 삭제를 수행한다.
- **[강추정]** 이 파일은 보조 저장소이며, 이번 로그아웃 판정의 핵심 증거는 아니다.

---

## 3-3. parser 분기 구조

파일: `ry0/AbstractC0671k.java`

### 3-3-1. 액션 기반 우선 분기

line 116-117:

- `ACTION_SEND_CHAT_MESSAGE`면 먼저 `C0673m` 또는 `C0650K`

line 131-132:

- 그 다음에야 `EXTRA_COMMUNITY_THREAD_INFO`를 보고 `C0674n`

의미:

- **[확정]** parser 우선순위상 일반 message path가 community thread path보다 먼저다.
- **[강추정]** `ACTION_SEND_CHAT_MESSAGE + EXTRA_COMMUNITY_THREAD_INFO`는 일반 message parser가 먼저 먹을 가능성이 높다.

### 3-3-2. 일반 text SEND에서 `C0637A` 선택

line 231-242:

- type이 text이고
- `android.intent.extra.STREAM`이 없으면
- `C0637A`

의미:

- **[확정]** `C0637A`는 일반 text share / text send path다.
- 네가 이미 성공한 thread 밖 markdown path의 기준선으로 쓰기 좋다.

---

## 3-4. markdown-safe path `C0637A`

파일: `ry0/C0637A.java`

### 3-4-1. attachment 조립

line 267-305:

- `EXTRA_PACKAGE`를 `callingPkg`로 넣음
- `EXTRA_CHAT_ATTACHMENT` JSON을 읽음
- 거기 `markdown`이 있으면 최종 attachment에 `markdown` 복사
- `spoilers`, `emojis`도 같은 방식으로 처리

의미:

- **[확정]** markdown은 본문 문법만이 아니라 **attachment flag**로도 들어간다.
- **[확정]** 이 경로는 `attachment.markdown=true`를 만들어 줄 수 있다.

### 3-4-2. 최종 submit 형태

line 405-408:

- `ChatSendingLog.b(chatRoomId, Text, 0, null, false, ...)`
- `.c(r())` → attachment
- `.m(reason)`
- `.f(getForwardExtra())`
- `.j(textMessage)`
- `.l(getClass(), tag)`
- `.b()`
- `ChatSendingLogRequest.f.u(...)`

의미:

- **[확정]** `C0637A`는 이미 **정상적인 markdown-safe outgoing builder**를 갖고 있다.
- **[강추정]** `scope/threadId`만 같은 builder에 넣을 수 있다면 가장 좋은 graft 기준점이다.

---

## 3-5. 일반 message path `C0673m`

파일: `ry0/C0673m.java`

### 3-5-1. 입력

line 46-48:

- `EXTRA_CHAT_MESSAGE`
- `EXTRA_CHAT_ATTACHMENT`
- `EXTRA_CHAT_MESSAGE_TYPE_VALUE`

### 3-5-2. submit

line 67, 75, 110:

- `ChatSendingLog.b(...).c(attachment).j(message).l(...).b()`
- 역시 `ChatSendingLogRequest.f.u(...)`

의미:

- **[확정]** 이 경로도 message + attachment는 다룬다.
- **[확정]** visible code 기준으로는 `scope/threadId` setter가 보이지 않는다.
- **[강추정]** 일반 message path는 markdown은 실을 수 있어도 thread-aware text sender로는 덜 유력하다.

---

## 3-6. community thread path `C0674n`

파일: `ry0/C0674n.java`

### 3-6-1. 입력

line 387-390:

- `EXTRA_COMMUNITY_THREAD_INFO`를 `CommunityThreadShareInfo`로 받음

### 3-6-2. 실제 동작

line 453-463:

- `t(chatRoom, listener)`에서 coroutine 실행
- 최종적으로 `q.t().f(sourceChatId, sourceThreadId, targetChatId, referrer, ...)`

의미:

- **[확정]** 이 경로는 thread-aware다.
- **[강추정]** 하지만 visible code 기준으로는 일반 text builder + attachment builder를 직접 조립하는 sender가 아니다.
- **[강추정]** 따라서 `C0674n`을 직접 확장해서 markdown text를 보내는 전략은 우선순위가 낮다.

---

## 3-7. submit 이후 DB/transport는 thread를 충분히 받는다

### 3-7-1. DB 매핑

파일: `com/kakao/talk/db/model/chatlog/c.java`, line 678-682

`Companion.x(writeResponse, sendingLog, originType)`에서:

- `sendingLog.m0()` → scope
- `sendingLog.r0()` → threadId
- `sendingLog.t()` → attachment
- `sendingLog.f0()` → message

의미:

- **[확정]** `ChatSendingLog`에만 값이 들어 있으면 DB chat log는 thread를 받을 수 있다.

### 3-7-2. 업로드 path

파일: `Jo/d.java`, line 466

- media upload path에서 `sendingLog.m0()`와 `sendingLog.r0()`를 업로드 호출에 넘긴다.

의미:

- **[확정]** file/media 쪽도 scope/threadId를 존중한다.

### 3-7-3. LOCO 텍스트/업로드 시그니처

파일: `com/kakao/talk/core/loco/d.java`

- line 14614-14617: `W1(..., int scope, Long threadId, ...)`
- line 175464: `g1(..., int scope, Long threadId, ...)`

의미:

- **[확정]** transport 자체는 `scope/threadId`를 받는다.
- **[결론]** 막힌 지점은 LOCO가 아니라 **위 sender/parser/builder 층**이다.

---

## 4. 현재 가장 그럴듯한 설명

## 4-1. 로그아웃 원인

### 최유력 시나리오

- 외부 `uid 10087` 런타임 또는 그에 준하는 비정상 문맥에서 카카오 내부 코드가 실행됨
- 그 과정에서 `LocalUser_DataStore.pref`에 대해
  - `Yq.j.u()` (full reset), 또는
  - `Yq.j.h(CorruptionException)` (emptyPreferences recovery)
  가 일어남
- 결과적으로 토큰류가 사라지고 카카오 세션이 풀림

### 왜 이렇게 보는가

- 파일 축소 패턴이 `protectedKeySet` 잔존 모델과 잘 맞음
- corruption handler가 실제로 존재함
- DataStore는 멀티프로세스/비정상 접근에 취약한 구조임
- `encrypted_app`의 `client_user_id`는 재생성될 수 있어 안전 근거가 아님

### 아직 미확정인 것

- 실제로 `u()`가 먼저 불렸는지
- `h()`가 먼저 불렸는지
- `u()`와 `h()`가 연쇄적으로 불렸는지

이건 후킹으로만 확정 가능하다.

---

## 4-2. `thread + markdown` 자체는 가능한가

### 현재 판단

- **[강추정]** 기능 자체는 가능하다.
- **[확정]** 아래 transport/DB는 `scope/threadId`를 수용한다.
- **[확정]** `C0637A` 계열은 `attachment.markdown=true`를 만들 수 있다.
- **[미확정]** 현재 빌드에 `markdown + thread`를 자연스럽게 합치는 공통 parser path가 있는지는 아직 모른다.
- **[강추정]** parser 단계에서는 이미 갈라져 있을 가능성이 높다.

따라서 지금 탐색 목표는

> **카카오 자기 프로세스 안에서, `C0637A`가 만든 markdown-safe outgoing object에 `scope/threadId`를 최소 주입할 수 있는지 확인하는 것**

이다.

---

## 5. 전략

## 5-1. 버릴 것

### 버릴 것 1 — 외부 `uid 10087` 런타임을 발송 경로로 되살리기

이유:

- 세션 저장소 파괴 정황이 이미 충분히 강하다.
- 다시 실험할수록 계정/저장소 손상 위험만 커진다.

### 버릴 것 2 — `ACTION_SEND_CHAT_MESSAGE + EXTRA_COMMUNITY_THREAD_INFO` 조합에 대한 기대

이유:

- parser 우선순위상 일반 message path가 먼저 잡을 가능성이 높다.

### 버릴 것 3 — root `app_process`를 최종 send 경로로 쓰기

이유:

- 이미 WebView/privileged 제한에 막힌 바 있고, 최종 send 문맥으로는 부적합하다.

### 버릴 것 4 — `C0674n`을 1순위 타깃으로 삼기

이유:

- visible code 기준 이건 text markdown sender보다 thread share/forward path에 가깝다.

---

## 5-2. 남는 유력 경로

### 경로 A — 숨겨진 공통 builder path 찾기

가장 이상적이다.

필요 조건:

- 카카오 자기 프로세스 안
- outgoing object 하나에
  - `attachment.markdown=true`
  - `message=text`
  - `scope=2`
  - `threadId=<root>`
  가 동시에 존재

### 경로 B — `C0637A` 기준 minimal graft

현재 가장 유력하다.

아이디어:

- `C0637A`가 이미 안전한 markdown builder를 만든다.
- 그 builder에 **send 직전** `scope/threadId`만 붙인다.

장점:

- text/attachment 쪽 baseline이 이미 검증됨
- 새 parser를 뚫을 필요가 상대적으로 적음
- transport는 이미 thread를 받을 수 있음

---

## 6. 실제 실행 계획

여기부터는 실무용이다.

---

## 단계 1. 세션 파괴 원인부터 확정

### 목적

`u()`인지 `h()`인지 `w()`인지, 혹은 그 외 writeback인지 먼저 못 박는다.

### 후킹 대상

#### 1순위
- `Yq.j.u()`
- `Yq.j.h(CorruptionException)`
- `Yq.j.w()`
- 가능하면 `Yq.j.v()`

#### 2순위
- `Yq.a.e()/f()/i()`
- `ry0.C2878c.o(key, value)`
- `ry0.C2878c.p(key, transform)`
- `ry0.C2878c.g(key, cont)`

### 함께 감시할 파일

- `/data/user/0/com.kakao.talk/files/datastore/LocalUser_DataStore.pref.preferences_pb`
- `/data/user/0/com.kakao.talk/files/datastore/encrypted_app.preferences_pb`
- `/data/user/0/com.kakao.talk/shared_prefs/KakaoTalk.hw.perferences.xml`

### 각 단계 전후에 저장할 것

- file size
- mtime
- sha256
- 가능하면 protobuf dump/text dump
- 호출된 함수명
- 상위 stack 10~20프레임

### 실험 단계 분리

1. 카카오 앱 정상 구동만
2. 관찰 코드/후킹만 로드
3. markdown builder 생성까지만
4. final send commit
5. 종료/정리

### 기대 결과와 해석

#### 경우 A: `u()`가 뜬다
- 의미: full reset 성격
- 조치: 그 실험 문맥은 즉시 폐기

#### 경우 B: `h()`가 먼저 뜬다
- 의미: corruption recovery
- 조치: DataStore 접근 문맥 자체가 문제, 외부 런타임 금지

#### 경우 C: `w()`만 뜬다
- 의미: 부분 auth invalidation
- 조치: auth cleanup 경로 추적

#### 경우 D: 파일은 바뀌는데 `u/h/w`가 안 뜬다
- 의미: migration/writeback/cascade cleanup
- 조치: 더 아래 저장 루틴 추적

### 이 단계의 성공 기준

- **live account 기준으로 파괴 원인이 함수 단위까지 식별**됨

### 이 단계의 중단 조건

- `u()`/`h()`가 다시 live account에서 발생
- `LocalUser_DataStore.pref` 크기 급감 재발

---

## 단계 2. parser 라우팅 확정

### 목적

어떤 intent가 어떤 parser 클래스로 가는지 확정한다.

### 후킹 대상

- `AbstractC0671k.Companion.b(Intent)`

### 로그 필드

- `action`
- `type`
- `messageTypeValue`
- `hasExtra(EXTRA_CHAT_ATTACHMENT)`
- `hasExtra(EXTRA_COMMUNITY_THREAD_INFO)`
- `hasExtra(android.intent.extra.STREAM)`
- 반환 클래스명

### 권장 로그 포맷

```json
{"phase":"parse","action":"android.intent.action.SEND","type":"text/plain","hasChatAttachment":true,"hasCommunityThreadInfo":false,"hasStream":false,"resolved":"ry0.C0637A"}
```

```json
{"phase":"parse","action":"com.kakao.talk.action.ACTION_SEND_CHAT_MESSAGE","type":"text/plain","hasChatAttachment":true,"hasCommunityThreadInfo":true,"messageTypeValue":1,"resolved":"ry0.C0673m"}
```

### 기대 결과

- markdown baseline → `C0637A`
- `ACTION_SEND_CHAT_MESSAGE` → `C0673m` 또는 `C0650K`
- pure thread share → `C0674n`

### 의미

- 여기서 `C0673m`가 계속 잡히면 **intent extra 조합은 답이 아니다**.

---

## 단계 3. markdown baseline 확보

### 목적

`C0637A`가 실제로 만드는 outgoing object를 정확히 본다.

### 후킹 대상

- `C0637A.<init>`
- `C0637A.v(...)`
- 가능하면 `C0637A.r()`

### 로그 필드

- `text`
- `attachment raw`
- `attachment.markdown`
- `callingPkg`
- `reason`
- `forwardExtra`
- builder identity/hash
- final `scope`
- final `threadId`

### 권장 로그 포맷

```json
{"phase":"md-build","cls":"C0637A","text":"**안녕!**","attachment":{"callingPkg":"com.kakao.talk","markdown":true},"builderId":"0x71a2","scope":0,"threadId":null}
```

### 기대 결과

- `attachment.markdown=true`
- `text` 존재
- `scope` 기본값
- `threadId=null`

### 의미

- 이것이 **graft 기준선**이다.

---

## 단계 4. thread baseline 확보

### 목적

thread-aware path가 실제로 뭘 submit하는지 분리해서 본다.

### 후킹 대상

- `C0674n.<init>`
- `C0674n.t(...)`
- `C0674n.v(...)`
- `q.t().f(...)`

### 로그 필드

- `shareInfo.chatId`
- `shareInfo.threadId`
- `shareInfo.referrer`
- `targetChatId`
- submit 전 object 종류

### 권장 로그 포맷

```json
{"phase":"thread-share","cls":"C0674n","sourceChatId":1847,"sourceThreadId":3802,"targetChatId":1847,"referrer":"..."}
```

### 기대 결과

- thread id는 분명히 보인다.
- 하지만 text builder + markdown attachment 조합은 안 보일 가능성이 높다.

### 의미

- 이 단계는 `C0674n`을 주 타깃으로 쓸지 버릴지 결정한다.
- 내 현재 판단으로는 **버리는 쪽**이 맞다.

---

## 단계 5. 최종 공통 관찰점 확보

### 목적

submit 직전 outgoing object를 한 군데에서 비교한다.

### 후킹 대상

- `ChatSendingLogRequest.f.u(...)`

### 로그 필드

- caller class/method
- chatRoomId
- log type
- `message`
- `attachment raw`
- `attachment.markdown`
- `reason`
- `forwardExtra`
- `scope`
- `threadId`
- object identity/hash

### 권장 로그 포맷

```json
{"phase":"submit","caller":"ry0.C0637A.v","chatId":1847,"type":"Text","message":"**안녕!**","attachment":{"callingPkg":"com.kakao.talk","markdown":true},"scope":0,"threadId":null,"logId":"0x55ab"}
```

```json
{"phase":"submit","caller":"thread-path","chatId":1847,"type":"Text","message":"...","attachment":{},"scope":2,"threadId":9000014,"logId":"0x93ce"}
```

### 가장 중요한 판정 기준

아래 값들이 **같은 outgoing object**에서 동시에 한 번이라도 보이는가:

```json
{
  "attachment":{"markdown":true},
  "message":"**...**",
  "scope":2,
  "threadId":9000014
}
```

### 해석

- 보이면: **same-builder evidence 확보**
- 끝까지 안 보이면: parser/serializer split 가능성이 매우 높음

---

## 단계 6. DB 매핑 확인

### 목적

submit에서 보인 값이 실제 chat log로 내려가는지 확인한다.

### 후킹 대상

- `com.kakao.talk.db.model.chatlog.c.Companion.x(...)`

### 로그 필드

- `sendingLog.m0()`
- `sendingLog.r0()`
- `sendingLog.t()`
- `sendingLog.f0()`
- `writeResponse.logId`
- `writeResponse.chatId`

### 권장 로그 포맷

```json
{"phase":"persist","scope":2,"threadId":9000014,"attachment":{"markdown":true},"message":"**안녕!**","writeResponseId":123456}
```

### 기대 결과

- submit에서 보인 값이 여기서도 그대로 유지되어야 한다.

### 의미

- submit에 있어도 persist에서 빠지면 무의미하다.

---

## 단계 7. 마지막에만 graft 실험

이 단계는 앞 단계가 전부 통과했을 때만 한다.

### 선행 조건

1. `Yq.j.u/h` 재발 없음
2. markdown baseline 안정
3. `ChatSendingLogRequest.f.u(...)`에서 outgoing object 구조를 읽을 수 있음
4. DB/transport가 thread를 정상 수용함을 확인

### 가장 유력한 graft 위치

#### 후보 A — `C0637A.v(...)` 내부 builder 단계

아이디어:

- `ChatSendingLog.b(...).c(...).j(...).f(...).m(...).l(...).b()` 사이 또는 직전에
- `scope=2`, `threadId=<root>`를 추가

장점:

- builder 상태라 가장 자연스럽다
- markdown-safe baseline을 그대로 활용 가능

#### 후보 B — `ChatSendingLogRequest.f.u(...)` 직전

아이디어:

- 이미 완성된 `ChatSendingLog`를 submit 직전에 복제/변형

단점:

- immutable/clone 문제 가능
- 버전 의존성이 더 큼
- 후보 A보다 불안정

### 내가 보는 우선순위

- **1순위: 후보 A (`C0637A.v`)**
- **2순위: 후보 B (`ChatSendingLogRequest.f.u`)**
- `C0674n` 확장은 비권장

### graft 시 성공 기준

- `attachment.markdown=true`
- `scope=2`
- `threadId=<root>`
- 실제 UI에서 thread 내부 렌더
- 전송 후 세션 유지
- `LocalUser_DataStore.pref` 변화 없음
- 2회 이상 재현

### 즉시 중단 조건

- `Yq.j.u/h` 발동
- 파일 크기 급감
- 로그아웃 발생
- same-builder evidence 없이 더 아래 mutation만 필요해짐

---

## 7. 권장 후킹 목록

아래 함수들을 우선순위별로 그대로 후킹하면 된다.

### A. 세션 파괴 추적

1. `Yq.j.u()`
2. `Yq.j.h(CorruptionException)`
3. `Yq.j.w()`
4. `Yq.j.v()`
5. `Yq.a.e()` / `Yq.a.f()` / `Yq.a.i()`
6. `ry0.C2878c.o(key, value)`
7. `ry0.C2878c.p(key, transform)`
8. `ry0.C2878c.g(key, cont)`

### B. parser / sender 추적

1. `AbstractC0671k.Companion.b(Intent)`
2. `C0637A.<init>`
3. `C0637A.v(...)`
4. `C0673m.<init>`
5. `C0673m.a/b/f(...)`
6. `C0674n.<init>`
7. `C0674n.t(...)`
8. `C0674n.v(...)`
9. `q.t().f(...)`
10. `ChatSendingLogRequest.f.u(...)`
11. `chatlog.c.Companion.x(...)`

### C. transport 확인용

1. `Jo.d.p(...)` 또는 send path 공통 부분
2. `com.kakao.talk.core.loco.d.W1(...)`
3. `com.kakao.talk.core.loco.d.g1(...)`

---

## 8. 권장 JSONL 로그 포맷

각 훅에서 같은 포맷으로 찍으면 비교가 쉽다.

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
  "stackTop": [
    "ry0.C0637A.v",
    "com.kakao.talk.manager.send.ChatSendingLogRequest$f.u",
    "..."
  ]
}
```

### auth 계열은 파일 메타도 같이 붙이는 것이 좋다

```json
{
  "ts": 1711212345999,
  "phase": "auth",
  "cls": "Yq.j",
  "method": "u",
  "localUser": {
    "sizeBefore": 280,
    "sizeAfter": 56,
    "shaBefore": "...",
    "shaAfter": "..."
  },
  "encryptedApp": {
    "sizeBefore": 180,
    "sizeAfter": 86,
    "shaBefore": "...",
    "shaAfter": "..."
  },
  "stackTop": [
    "Yq.j.u",
    "..."
  ]
}
```

---

## 9. 판정 트리

## 경우 1. `u()`가 다시 뜬다

### 결론
- 현재 실험 문맥은 **발송 경로로 금지**

### 조치
- 그 문맥 폐기
- `u()` 상위 caller 추적만 남김

## 경우 2. `h(CorruptionException)`가 먼저 뜬다

### 결론
- DataStore corruption/recovery

### 조치
- same file touching 문맥 제거
- 외부 runtime 전면 중단

## 경우 3. parser가 끝까지 `C0637A`와 `C0674n`을 분리한다

### 결론
- parser-level 공통 path 없음

### 조치
- builder/submit 지점에서만 해결 가능성 검토

## 경우 4. `ChatSendingLogRequest.f.u(...)`에서 same-builder evidence가 보인다

### 결론
- 현재 빌드에도 실제 해결 공간이 있음

### 조치
- 카카오 자기 프로세스 안에서 minimal graft 시도

## 경우 5. same-builder evidence가 끝까지 안 나온다

### 결론
- 현재 빌드에서 안전한 공통 sender/builder path가 없을 가능성이 큼

### 조치
- 더 낮은 mutation은 연구용으로만 간주
- 안정 경로로는 보지 않음

---

## 10. 내가 보는 최우선 실행 순서

### 1단계
`Yq.j.u / h / w / v` + 파일 해시 감시부터 먼저

목표:
- 로그아웃 트리거를 함수 단위로 확정

### 2단계
`AbstractC0671k.b(Intent)`로 parser 분기 확정

목표:
- extra 조합 삽질 종료

### 3단계
`C0637A.v(...)`와 `ChatSendingLogRequest.f.u(...)`에서 markdown baseline 확보

목표:
- 안전한 builder 기준선 확보

### 4단계
thread-only path에서 `scope/threadId` 공급 경로 확인

목표:
- thread field가 실제 어디서 들어오는지 파악

### 5단계
카카오 자기 프로세스 안에서만 `C0637A` 기준 minimal graft 시도

조건:
- 세션 저장소 변형 0

---

## 11. 최종 권고

### 지금 당장 해야 하는 것

- **발송용 외부 `uid 10087` 런타임 중단**
- **세션 파괴 원인(`u` vs `h`) 먼저 확정**
- **parser 분기와 submit object를 같은 로그 포맷으로 비교**
- **`C0637A`를 기준선으로 삼고 same-builder evidence를 찾기**

### 지금 하지 말아야 하는 것

- extra 조합을 계속 바꿔 보며 endpoint guessing 반복
- `C0674n`을 바로 text markdown sender처럼 다루기
- `client_user_id`를 세션 안전 신호로 해석하기
- same-builder evidence 없이 더 낮은 mutation부터 시도하기

---

## 12. 부록: 증거 맵

### 세션/저장소
- `jadx-classes8/sources/Yq/j.java`
  - static init: 423-454
  - corruption handler: 465-468
  - `u()`: 546-599
  - `v()`: 604-606
  - `w()`: 618-694
- `jadx-classes8/sources/Yq/a.java`
  - `e()/f()/i()`: 253-270
- `jadx-classes8/sources/Yq/j.java`
  - key mapping `q()/r()/z()`: 299-308, 367-368
- `jadx-classes8/sources/f90/a.java`
  - `encrypted_app`: 17-18
- `jadx-classes8/sources/s90/c.java`
  - pay/oauth key mapping: 49-56
- `jadx-classes8/sources/ry0/C2888i.java`
  - `client_user_id`: 73-76
  - `client_user_id` clear: 106-107
  - `app_uuid` clear/generate: 150-156
  - UUID generator: 197-200
- `jadx-classes8/sources/ry0/C2878c.java`
  - load/read path: 620-665
  - lazy-generate path: 685-739
  - write/delete path: 750-805

### parser / sender
- `jadx-classes8/sources/ry0/AbstractC0671k.java`
  - parser priority: 110-135
  - `C0637A` selection in general text SEND: 231-242
- `jadx-classes8/sources/ry0/C0637A.java`
  - attachment/markdown copy: 267-305
  - submit: 405-408
- `jadx-classes8/sources/ry0/C0673m.java`
  - parse message/attachment: 46-48
  - submit: 67, 75, 110
- `jadx-classes8/sources/ry0/C0674n.java`
  - `CommunityThreadShareInfo` parse: 387-390
  - thread share call: 453-463

### submit / DB / transport
- `jadx-classes8/sources/com/kakao/talk/db/model/chatlog/c.java`
  - `sendingLog.m0()/r0()` DB 반영: 678-682
- `jadx-classes8/sources/Jo/d.java`
  - upload path에 `sendingLog.m0()/r0()` 전달: 466
- `jadx-classes8/sources/com/kakao/talk/core/loco/d.java`
  - text send `W1(..., scope, threadId, ...)`: 14614-14617
  - upload send `g1(..., scope, threadId, ...)`: 175464

---

## 13. 마지막 메모

이 문서의 핵심은 한 가지다.

> **더 깊게 위장해서 보내는 게 해법이 아니라, `LocalUser_DataStore.pref`를 누가 비우는지 먼저 확정하고, 카카오 자기 프로세스 안에서 `C0637A` 계열 markdown-safe builder에 thread 필드를 최소 주입할 수 있는지 증명하는 것**

이 순서를 건너뛰면, 또 한 번 “보내는 데는 성공했지만 계정이 풀리는” 파괴 경로로 돌아갈 가능성이 높다.
