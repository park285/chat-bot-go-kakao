# Postmortem: 스레드 방 이미지 응답 실패

- **발생일**: 2026-03-21
- **해결 커밋**: `105e9b9` fix(bot): match pending images by room+user, ignoring threadID
- **원인 커밋**: `1b70c89` fix(bot): scope pending images by thread
- **영향 범위**: 스레드가 존재하는 방(오픈채팅 포함)에서 `!이미지` 명령 후 사진 전송 시 응답 없음
- **심각도**: 기능 장애 (에러 없이 silent failure)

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
_id=37209 type=1 thread_id=""                  user=7138889... (명령)
_id=37210 type=1 thread_id="3801242668783149058" user=433971580  (봇 답장 → 스레드 생성)
_id=37213 type=2 thread_id="3801242668783149058" user=7138889... (이미지 → 봇 스레드)
```

명령의 threadID(`""`)와 이미지의 threadID(`3801242668783149058`)가 구조적으로 불일치.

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
| `105e9b9` (현재) | `room:user` | 정상 동작 |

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
이미지 메시지는 DB의 thread_id 컬럼에서 직접 threadID를 받기 때문에
변환 실패 여부와 무관하게 항상 threadID가 설정됨.

이 비대칭이 `pendingImageKey`의 필터링 로직과 결합되어
키 길이 불일치 → 매칭 실패를 일으킴.

## 미해결 과제

### threadID 스코핑 복원 가능성

카카오톡 스레드 모델: threadID = 첫 메시지의 chatLogID(서버 할당 message ID).
현재 `messageContextFromIncoming`이 이 변환을 수행:

```go
if meta.threadID == "" && meta.chatLogID != "" && isOpenChat(meta) {
    meta.threadID = meta.chatLogID
}
```

이론적으로 threadID 기반 매칭이 동작해야 하나, 실증에서 실패.
복원하려면 다음을 먼저 해결:

1. Iris DEBUG + chatbotgo payload 동시 로깅으로 런타임 불일치 원인 특정
2. `isOpenChat()` 판정 경계 케이스 검증 (roomType 미전달 등)
3. chatLogID → threadID 변환이 모든 메시지 타입에서 일관되게 작동하는지 확인

### 이미지 경로 로깅 강화

현재 DEBUG 로그 1건 추가됨. 추가 검토 대상:
- `extractImageURL()` 실패 시 로그
- `validWebhookRequest` 이미지 메시지 거부 시 로그 (iris-client-go 영역)
- `handleIncomingImage` userID 빈 문자열 시 로그
- `pendingImages.Store()`/`Take()` 시 키 값 로깅 (런타임 불일치 추적용)
