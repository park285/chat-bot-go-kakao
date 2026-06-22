# Postmortem: 스레드 방 이미지 응답 실패

Status: archived
Source of truth: historical
Last verified against code: 2026-04-02

- **발생일**: 2026-03-21
- **해결 커밋**: `105e9b9` fix(bot): match pending images by room+user, ignoring threadID
- **원인 커밋**: `1b70c89` fix(bot): scope pending images by thread
- **영향 범위**: 스레드가 존재하는 방(오픈채팅 포함)에서 `!이미지` 명령 후 사진 전송 시 응답 없음
- **심각도**: 기능 장애 (에러 없이 silent failure)

> **후속 메모 (저장소 현재 코드 + 2026-03-21 19:57 KST 실기기 검증 기준)**
> 이 문서는 incident 당시 배포 스택을 설명한다. 이후 저장소 기준으로는 다음이 달라졌다.
> - `Iris`: 이미지(`type=2`)에서도 direct DB `thread_id`가 있으면 webhook payload에 포함되도록 수정됨
> - `iris-client-go`: webhook 수신 시 `ChatLogID -> ThreadID` synthetic fallback 제거
> - `chat-bot-go-kakao`: pending image 키를 단순 `room:user`가 아니라 conversation scope 기반으로 재정리
> - 실기기 재검증에서, 오픈채팅 루트 명령의 `chatLogId`와 후속 이미지의 observed `thread_id`가 같은 케이스를 확인함

## 증상

- 스레드 방에서 `!이미지 질문` 입력 후 사진을 보내도 봇이 응답하지 않음
- 비스레드 방(1:1 채팅 등)에서는 정상 동작
- chatbotgo 로그에 에러/경고 없음 — 완전한 silent failure

## 타임라인

| 시각 | 이벤트 |
|------|--------|
| 16:52 | 사용자 A가 스레드 방에서 `!이미지` 시도, 응답 없음 |
| 17:02 | 사용자 B가 동일 방에서 `!이미지` 8회 연타, 응답 없음 |
| 17:25 | 조사 시작 — chatbotgo 로그에 `image_download_attempt` 없음 확인 |
| 17:33 | Iris DEBUG 로그 + 비스레드 방 테스트 → 정상 동작 확인 |
| 17:35 | KakaoTalk DB 조회로 threadID 불일치 확인, 근본 원인 특정 |
| 17:45 | 수정 커밋 + 테스트 통과 |
| 17:56 | 배포 후 스레드 방에서 이미지 처리 성공 확인 |

## 근본 원인

### pendingImageKey의 threadID 포함

`1b70c89`에서 `pendingImageKey`를 `userID` → `room:threadID:userID`로 변경.
이 변경은 스레드별로 pending image를 격리하려는 의도였으나,
카카오톡의 스레드 생성 타이밍과 충돌함.

### 카카오톡 스레드 생성 메커니즘

```
1. 사용자: "!이미지 질문" 전송
   → threadID 없음 (standalone 메시지) 또는 기존 스레드
   → pendingImages.Store() 키: room::userID 또는 room:threadA:userID

2. 봇: "이미지를 보내주세요" 답장
   → 오픈채팅에서는 chatLogID를 threadID로 사용하여 스레드 생성
   → 새로운 threadID 부여됨

3. 사용자: 사진 전송 (봇 답장 스레드에서)
   → threadID = 봇이 생성한 스레드 ID (2단계의 threadID)
   → pendingImages.Take() 키: room:threadB:userID

결과: Store 키 ≠ Take 키 → 매칭 실패 → silent return
```

### DB 증거

```
_id=<row-command> type=1 thread_id="" user=<user-command> (명령)
_id=<row-bot-wait> type=1 thread_id="<thread-bot-wait>" user=<user-bot> (봇 답장 → 스레드 생성)
_id=<row-image> type=2 thread_id="<thread-bot-wait>" user=<user-command> (이미지 → 봇 스레드)
```

명령의 threadID(`""`)와 이미지의 threadID(`<thread-bot-wait>`)가 구조적으로 불일치.

## 후속 구조 메모

### 저장소 현재 코드 기준

- `Iris`는 이미지 메시지에서도 direct DB `thread_id`가 있으면 webhook payload의 `threadId`로 전달한다.
- `iris-client-go`는 webhook `ThreadID`를 더 이상 `ChatLogID`로 합성하지 않는다.
- `chat-bot-go-kakao`는 pending image를 `room:user` 대신 conversation scope 기준으로 묶는다.
  - `thread:<observedThreadID>`: 관측된 스레드가 있는 경우
  - `anchor:<chatLogID>`: 오픈채팅 루트 명령에서 아직 observed thread가 없을 때
  - `room-root`: 그 외 fallback

### 추가 실기기 검증 (2026-03-21 19:57 KST)

오픈채팅 루트에서 다음 흐름을 재현했다.

```
[카푸치노] !이미지 테스트
[kapu봇] 이미지를 보내주세요. (30초 이내)
[카푸치노] 사진
```

해당 방 `chat_id = <room-id>`의 `chat_logs`를 `/query`로 조회한 결과:

```
_id=<row-command> id=<chat-log-command> type=1 user=<user-command> thread_id=null
_id=<row-bot-wait> id=<chat-log-bot-wait> type=1 user=<user-bot> thread_id=<chat-log-command>
_id=<row-image> id=<chat-log-image> type=2 user=<user-command> thread_id=<chat-log-command>
_id=<row-final-reply> id=<chat-log-final-reply> type=1 user=<user-bot> thread_id=<chat-log-command>
```

이 캡처는 다음을 보여준다.

1. 루트 명령의 `chatLogId` = `<chat-log-command>`
2. 봇 대기 응답의 `thread_id` = `<chat-log-command>`
3. 후속 이미지의 observed `thread_id` = `<chat-log-command>`
4. 최종 봇 응답도 같은 `thread_id`에 붙음

즉 이번 검증 케이스에서는 `anchor:<sourceChatLogId>`가 실제 observed thread root와 일치했다.

## 수정 내용

### 변경 파일

| 파일 | 변경 |
|------|------|
| `pending_image.go` | `pendingImageKey`에서 threadID 제거 → `room:userID` |
| `image_handler.go` | `pendingImages.Take()` 실패 시 `image_no_pending_question` DEBUG 로그 추가 |
| `pending_image_test.go` | threadID 무시 매칭 테스트 + room/user 불일치 거부 테스트 추가 |
| `image_handler_test.go` | 통합 테스트를 새 동작에 맞게 수정 |

### 키 변경 이력

| 시점 | 키 구성 | 문제 |
|------|---------|------|
| `1b70c89` 이전 | `userID` | 방 구분 없음 |
| `1b70c89` | `room:thread:user` | 스레드 불일치로 매칭 불가 |
| `105e9b9` (긴급 복구) | `room:user` | 즉시 복구됐지만 다른 스레드/루트 이미지 오매칭 가능 |
| 저장소 현재 코드 기준 | `room:conversation:user` | conversation=`thread:<observedThreadID>` 또는 `anchor:<chatLogID>` 또는 `room-root` |

## 발견 과정에서의 교훈

### 1. Silent failure 안티패턴

이미지 처리 경로의 모든 early return이 로그 없이 무시됨:
- `pendingImages.Take()` 실패 → 로그 없음
- `extractImageURL()` 빈 반환 → 로그 없음
- `validWebhookRequest` 거부 (400) → 로그 없음

**원칙**: 사용자 의도가 있는 흐름의 실패는 반드시 로깅할 것.

### 2. 초기 가설 오류

처음에는 "KakaoTalk 이미지 메시지의 `text`가 빈 문자열 → webhook 400 거부"로 추정.
DB 실사 결과 `text`는 `사진`(2글자)으로 비어있지 않았음.
가설을 실증 없이 확정하면 잘못된 수정으로 이어질 수 있음.

### 3. 멀티 컴포넌트 디버깅

KakaoDB → Iris → webhook → chatbotgo → pendingImages의 5단계 경로에서
실패 지점을 특정하려면 각 경계에서의 데이터를 확인해야 함.
Iris DEBUG 로그 활성화가 결정적이었음.

### 4. DB 정적 분석과 런타임 실증의 괴리

사후 DB 조회에서는 `!이미지` 명령과 후속 이미지의 threadID가 일치하는 것으로 보였음.
그러나 실제로 threadID를 키에서 제거하니 즉시 정상 동작.

```
배포 직후 (17:56):
17:56:41 ask_image → 17:56:46 image_download_success
17:59:02 ask_image → 17:59:14 image_download_success
```

`1b70c89`의 `pendingImageKey`는 빈 값을 필터링하여 키를 구성했음:

```go
// 빈 threadID가 제거되어 키 길이가 달라짐
filtered = append(filtered, part) // part != "" 인 경우만
return strings.Join(filtered, ":")
```

`messageContextFromIncoming`은 오픈채팅(`isOpenChat`)일 때만
chatLogID를 threadID로 채워줌. **roomType 누락 등으로 `isOpenChat`이
실패하면 threadID가 빈 채로 남음**.

이 경우 Store/Take 키 구조가 달라져서 매칭 불가:

```
Store (명령 — threadID 빈 문자열 → 필터링됨):
  key = "room:user"           (2 segments)

Take  (이미지 — threadID가 DB thread_id에서 직접 설정됨):
  key = "room:thread:user"    (3 segments, 절대 불일치)
```

명령 메시지는 threadID="" + chatLogID 변환에 의존하지만,
incident 당시에는 이미지 쪽이 이후 단계에서 populated `threadID`를 갖는 반면,
명령 메시지는 chatLogID 보정 실패 시 빈 `threadID`로 남을 수 있다는 비대칭이 있었다.
현재 저장소 기준으로는 webhook `ThreadID`는 observed 값으로만 해석해야 한다.

이 비대칭이 `pendingImageKey`의 필터링 로직과 결합되어
키 길이 불일치 → 매칭 실패를 일으킴.

## 미해결 과제

### open chat 첫 스레드 생성 검증

현재 구조의 핵심 검증 포인트는 “오픈채팅 루트 명령의 `chatLogId`가
후속 이미지의 observed `thread_id`와 같은가”였다.

2026-03-21 19:57 KST의 실기기 검증에서는 이 값이 같음을 확인했다.
다만 다른 room type / client version / edge case까지 모두 일반화하려면
추가 샘플은 더 필요하다.

### media thread reply 미지원

현재 `Iris /reply`는 `threadId`를 text reply에만 허용한다.
즉 현재 복구 범위는 “이미지 입력 → 같은 스레드의 텍스트 답변”까지이고,
“봇이 이미지/media 자체를 스레드에 업로드”하는 기능은 별도 검증 대상이다.

### 로컬 통합 검증 메모

- `chat-bot-go-kakao/go.work`는 로컬 `iris-client-go` 작업본을 함께 검증하기 위한
  개발용 workspace 파일이다.
- 배포 기준으로는 `iris-client-go` 정식 버전 반영 후 `go.mod`를 올리고,
  그 시점에 `go.work` 유지/제거 여부를 다시 결정해야 한다.

### 이미지 경로 로깅 강화

현재 DEBUG 로그 1건 추가됨. 추가 검토 대상:
- `extractImageURL()` 실패 시 로그
- `validWebhookRequest` 이미지 메시지 거부 시 로그 (iris-client-go 영역)
- `handleIncomingImage` userID 빈 문자열 시 로그
- `pendingImages.Store()`/`Take()` 시 키 값 로깅 (런타임 불일치 추적용)
