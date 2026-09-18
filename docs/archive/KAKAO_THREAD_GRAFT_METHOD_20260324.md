# Kakao Thread Graft — Frida Hook 방식 검증 완료

> 개인정보 보호: 아래 room/user/thread/log 식별자는 합성 값이며, 같은 값의 참조 관계와 JSON 값 형식만 보존합니다.

작성일: 2026-03-24

## 요약

Kakao 클라이언트는 markdown 경로와 thread 경로를 parser 단계에서 분리하므로, 정상 경로로는 thread 내부에 markdown 텍스트나 이미지를 전송할 수 없다. Frida hook으로 Kakao 프로세스 내부의 submit 직전 단계에서 `ChatSendingLog`의 scope/threadId 필드를 주입하면, 기존 intent 발송 경로를 그대로 사용하면서 thread 내부 전송이 가능하다.

## 원리

```
Iris → 기존 intent 경로로 메시지 발송 (텍스트: /reply/text-share, 이미지: /reply)
  ↓
Kakao 프로세스 내부에서 ChatSendingLog 객체 생성
  ↓
Frida hook이 submit 함수 진입 시점에 필드 2개 덮어쓰기:
  - Z (int) = scope → 2 (thread)
  - V0 (Long) = threadId → 대상 thread ID
  ↓
Kakao 정상 전송 경로 실행 → 서버 수용 → thread 내부 렌더링
```

intent 자체를 변형하는 것이 아니라, intent가 Kakao 내부에서 처리되는 마지막 단계에서 필드만 바꾸는 방식이다.

## Hook 지점

### 텍스트 (markdown)

- 클래스: `com.kakao.talk.manager.send.ChatSendingLogRequest$a`
- 메서드: `u()` (overload 1개, 파라미터 5개)
- 트리거: 메시지에 `FRIDA_GRAFT` marker 포함 시 주입
- 스크립트: `frida/thread-markdown-graft.js`

### 이미지 (Photo)

- 클래스: `Jo.d` (JADX 디컴파일 이름)
- 메서드: `p(sendingLog, chatRoom)` — 이미지 업로드 진입점
- 트리거: chatRoomId가 target room과 일치 시 주입
- 스크립트: `frida/image-thread-graft.js`

## ChatSendingLog 필드 매핑

| 필드 | 타입 | 용도 |
|------|------|------|
| `Z` | int | scope (1=root, 2=thread) |
| `V0` | java.lang.Long | threadId (null=root) |
| `F` | String | message |
| `G` | ChatSendingLog$a | attachment JSON |
| `E` | long | chatRoomId |

접근: `sendingLog.getClass().getDeclaredField("Z")` → `setAccessible(true)` → `setInt/set`

읽기: `sendingLog.m0()` = scope, `sendingLog.r0()` = threadId

## 검증 결과

| 구분 | DB 증거 | 결과 |
|------|---------|------|
| 텍스트 (markdown) | chat_logs _id=9000003, scope=2, type=1 | thread 내부 렌더링 확인 |
| 이미지 (Photo) | chat_logs _id=9000035, scope=2, type=2 | thread 내부 렌더링 확인 |
| DataStore 안전성 | LocalUser_DataStore.pref 2107B, sha256 불변 | 세션 파괴 없음 |
| 서버 수용 | thread + markdown 조합 거부 없음 | 정상 처리 |

## 실패한 접근 (기록용)

| 방법 | 실패 원인 |
|------|-----------|
| intent extras에 scope/threadId 추가 | C0637A parser가 무시 |
| EXTRA_COMMUNITY_THREAD_INFO에 Bundle | CommunityThreadShareInfo Parcelable cast 실패 |
| root process reflection | WebView 제한 (우회 가능), Loco InvalidUser (우회 불가) |
| app UID(10087) reflection | 세션 저장소 파괴 |
| DB pending 재전송 | Kakao send manager가 외부 row 무시 |

## JS 주의사항

- threadId는 2^53 초과 → JS Number 정밀도 손실 발생
- 반드시 문자열로 처리: `Java.use("java.lang.Long").valueOf("9000027")`
- chatRoomId 비교도 동일: `Java.use("java.lang.String").valueOf(sendingLog.getChatRoomId())`

## 환경

- frida-server: 17.8.2 (arm64), 경로 `/data/local/tmp/frida-server`
- frida-tools: 17.8.2 (KR host pip3)
- 스크립트 위치: `/home/kapu/gemini/Iris/frida/`
- KR host: `100.100.1.4` (Tailscale)
- 디바이스: redroid (`emulator-5554`)

## 패킷 비교 결과 (2026-03-24)

정상 thread 이미지 전송 vs graft 전송의 ChatSendingLog 전체 필드(43개)를 비교한 결과:

| 필드 | 정상 | graft | 서버 영향 |
|------|------|-------|----------|
| G (attachment) | `{"cmt":""}` | `{"callingPkg":"com.android.shell"}` | **위험** — 외부 intent 발송 흔적 |
| B1, y1 (URI/경로) | content:// | file:// | 로컬 전용, 서버 미전송 |
| I, J, N (timestamp) | 다름 | 다름 | 매번 변하는 값 |
| X1 (크기) | 다름 | 다름 | 이미지 크기 차이 (동일 이미지 사용 시 동일) |
| 나머지 35개 | **동일** | **동일** | 구조적 차이 없음 |

**결론**: `callingPkg` 필드만 제거하면 서버 관점에서 정상 발송과 구별 불가.

## 운영 설계 (확정)

### 아키텍처

```
bot (chat-bot-go-kakao)
  ├─ webhook 수신 시 threadId/threadScope 파싱 (이미 구현)
  ├─ reply 시 WithThreadID()/WithThreadScope() 전달 (이미 구현)
  └─ Iris /reply (type=image, threadId, threadScope)
        ↓
Iris (ReplyService)
  ├─ /data/local/tmp/iris-thread-hint.json 기록
  └─ ACTION_SEND_MULTIPLE intent로 이미지 전송
        ↓
Kakao 프로세스 (Frida hook)
  ├─ u() hook에서 Photo 감지
  ├─ iris-thread-hint.json 읽기 (일회용, 읽은 즉시 삭제)
  ├─ Z=threadScope, V0=threadId 주입
  └─ G 필드에서 callingPkg 제거
```

### 스크립트

- 운영용: `frida/thread-image-graft.js` — hint 파일 기반 범용 graft + callingPkg 제거
- 실험용: `frida/thread-markdown-graft.js`, `frida/image-thread-graft.js` — 하드코딩 marker/room 기반

### Thread hint 파일 형식

```json
{"room":9000037,"threadId":9000027,"threadScope":2}
```

경로: `/data/local/tmp/iris-thread-hint.json`
생명주기: Iris가 이미지 전송 직전에 기록, Frida hook이 읽은 즉시 삭제

### 판단 기준

- markdown: 서버에 정식 경로 없음 → **보류**
- 이미지: 정식 thread 경로 존재 + 패킷 차이 `callingPkg`만 → **적용 가능**
