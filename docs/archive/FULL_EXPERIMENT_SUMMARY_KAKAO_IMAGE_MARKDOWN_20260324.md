# 이미지/카카오 Markdown 실험 전체 정리 (통합본)

- 작성일: 2026-03-24
- 기준 브랜치: `feat/memory-improvements`
- 브랜치 상태: `main`과 같은 커밋(`a998ad4`) 위에 있고, 최근 조사 문서 3개는 아직 작업트리에만 존재
- 목적: 최근 테스트성 문서와 실험 내용을 한 번에 훑고, 다음 세션에서 무엇을 믿고 무엇을 조심해야 하는지 빠르게 파악하기
- 비고: 이 문서는 모든 참조 문서의 내용을 인라인으로 포함한 자기완결형(self-contained) 통합본이다

## 한 줄 요약

최근 실험의 핵심 결론은 아래 3가지입니다.

1. 이미지 follow-up은 "관측된 thread 정보" 기준으로 맞춰야 하고, 임의 보정된 thread 값에 기대면 깨진다.
2. Kakao markdown 텍스트는 기존 `/reply`가 아니라 `Iris /reply/text-share` 같은 전용 경로로 분리해야 한다.
3. `thread + markdown`는 내부 원리는 많이 확인됐지만, 아직 안전한 운영 경로로 볼 수 없다.

## 이번 정리의 범위

이번 문서는 아래 11개 파일만 묶어 정리합니다.

### 핵심 조사 문서

- `docs/archive/POSTMORTEM_IMAGE_THREAD_MISMATCH_20260321.md`
- `docs/archive/KAKAO_MARKDOWN_REPLY_GUIDE_20260323.md`
- `docs/archive/INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md`
- `docs/archive/INVESTIGATION_KAKAO_THREAD_MARKDOWN_RUNTIME_20260324.md`

### 배경 설계 문서

- `docs/superpowers/plans/2026-03-21-image-thread-recovery.md`
- `docs/superpowers/plans/2026-03-21-bot-image-pipeline-simplify.md`
- `docs/superpowers/plans/2026-03-21-image-gemini-integration.md`
- `docs/superpowers/plans/2026-03-21-gemini-retry.md`
- `docs/superpowers/specs/2026-03-21-image-gemini-integration-design.md`
- `docs/superpowers/specs/2026-03-21-gemini-retry-design.md`
- `docs/superpowers/specs/2026-03-21-image-generator-interface-symmetry-design.md`

정리에서 제외한 것:

- 메모리 개선, 코드베이스 감사, 보안 감사, 일반 구현 문서
- 이번 실험 흐름과 직접 연결되지 않는 장기 계획 문서

## 시간순 흐름

### 2026-03-21 오전~오후: 설계와 구현 방향 정리

- 이미지 Gemini 연동 설계/spec가 먼저 작성됨
- `ImageGenerator` 인터페이스 정리, Gemini retry 설계, 이미지 파이프라인 단순화 계획이 같은 날 이어서 작성됨
- 즉 이 시점 문서들은 "실험 결과 보고"보다는 "어떻게 구현하고 검증할지"를 잡는 성격이 강함

### 2026-03-21 저녁: 이미지 스레드 장애 복기

- `POSTMORTEM_IMAGE_THREAD_MISMATCH_20260321.md`가 작성됨
- 여기서 `pendingImageKey`에 `threadID`를 넣은 변경이 silent failure를 만든 점이 정리됨
- 이후 메모에서는 단순 `room:user` 긴급 복구를 넘어서, conversation scope 기준으로 다시 구조를 잡는 방향이 기록됨

### 2026-03-23: Kakao markdown text-share 조사

- `INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md`에서 markdown이 살아나는 실제 전송 경로를 조사함
- 결론은 기존 `/reply`가 아니라 `Iris /reply/text-share`에서 `attachment.markdown=true`를 안정적으로 만들 수 있다는 점이었음
- 같은 내용을 작업자 관점에서 간단히 쓴 문서가 `KAKAO_MARKDOWN_REPLY_GUIDE_20260323.md`

### 2026-03-24 새벽: thread + markdown 런타임 조사

- `INVESTIGATION_KAKAO_THREAD_MARKDOWN_RUNTIME_20260324.md`에서 `thread + markdown`를 끝까지 보내려는 런타임 실험을 기록함
- 내부 send path 진입과 일부 성공은 있었지만, root privileged 경로와 app UID 경로 모두 운영용으로는 위험하다는 결론으로 정리됨

## 문서별 역할

| 문서 | 역할 | 지금 읽을 때의 포인트 |
|------|------|------------------------|
| `POSTMORTEM_IMAGE_THREAD_MISMATCH_20260321.md` | 장애 복기 | 왜 이미지 질문-사진 매칭이 깨졌는지 이해하는 기준 문서 |
| `KAKAO_MARKDOWN_REPLY_GUIDE_20260323.md` | 짧은 운영 가이드 | markdown 텍스트를 어떤 경로로 보내야 하는지 빠르게 확인할 때 적합 |
| `INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md` | 상세 조사 | `/reply`와 `/reply/text-share` 차이를 근거와 함께 확인할 때 필요 |
| `INVESTIGATION_KAKAO_THREAD_MARKDOWN_RUNTIME_20260324.md` | 런타임 실험 로그 | `thread + markdown`가 왜 아직 위험한지 확인할 때 필요 |
| 나머지 7개 plan/spec | 배경 설계 | 구현 의도와 검증 계획을 보는 참고 문서 |

---

# Part 1: 핵심 조사 문서

---

## 1-1. Postmortem: 스레드 방 이미지 응답 실패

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

### 증상

- 스레드 방에서 `!이미지 질문` 입력 후 사진을 보내도 봇이 응답하지 않음
- 비스레드 방(1:1 채팅 등)에서는 정상 동작
- chatbotgo 로그에 에러/경고 없음 -- 완전한 silent failure

### 타임라인

| 시각 | 이벤트 |
|------|--------|
| 16:52 | 사용자 A가 스레드 방에서 `!이미지` 시도, 응답 없음 |
| 17:02 | 사용자 B가 동일 방에서 `!이미지` 8회 연타, 응답 없음 |
| 17:25 | 조사 시작 -- chatbotgo 로그에 `image_download_attempt` 없음 확인 |
| 17:33 | Iris DEBUG 로그 + 비스레드 방 테스트 -> 정상 동작 확인 |
| 17:35 | KakaoTalk DB 조회로 threadID 불일치 확인, 근본 원인 특정 |
| 17:45 | 수정 커밋 + 테스트 통과 |
| 17:56 | 배포 후 스레드 방에서 이미지 처리 성공 확인 |

### 근본 원인

#### pendingImageKey의 threadID 포함

`1b70c89`에서 `pendingImageKey`를 `userID` -> `room:threadID:userID`로 변경.
이 변경은 스레드별로 pending image를 격리하려는 의도였으나,
카카오톡의 스레드 생성 타이밍과 충돌함.

#### 카카오톡 스레드 생성 메커니즘

```
1. 사용자: "!이미지 질문" 전송
   -> threadID 없음 (standalone 메시지) 또는 기존 스레드
   -> pendingImages.Store() 키: room::userID 또는 room:threadA:userID

2. 봇: "이미지를 보내주세요" 답장
   -> 오픈채팅에서는 chatLogID를 threadID로 사용하여 스레드 생성
   -> 새로운 threadID 부여됨

3. 사용자: 사진 전송 (봇 답장 스레드에서)
   -> threadID = 봇이 생성한 스레드 ID (2단계의 threadID)
   -> pendingImages.Take() 키: room:threadB:userID

결과: Store 키 != Take 키 -> 매칭 실패 -> silent return
```

#### DB 증거

```
_id=37209 type=1 thread_id=""                  user=7138889... (명령)
_id=37210 type=1 thread_id="3801242668783149058" user=433971580  (봇 답장 -> 스레드 생성)
_id=37213 type=2 thread_id="3801242668783149058" user=7138889... (이미지 -> 봇 스레드)
```

명령의 threadID(`""`)와 이미지의 threadID(`3801242668783149058`)가 구조적으로 불일치.

### 후속 구조 메모

#### 저장소 현재 코드 기준

- `Iris`는 이미지 메시지에서도 direct DB `thread_id`가 있으면 webhook payload의 `threadId`로 전달한다.
- `iris-client-go`는 webhook `ThreadID`를 더 이상 `ChatLogID`로 합성하지 않는다.
- `chat-bot-go-kakao`는 pending image를 `room:user` 대신 conversation scope 기준으로 묶는다.
  - `thread:<observedThreadID>`: 관측된 스레드가 있는 경우
  - `anchor:<chatLogID>`: 오픈채팅 루트 명령에서 아직 observed thread가 없을 때
  - `room-root`: 그 외 fallback

#### 추가 실기기 검증 (2026-03-21 19:57 KST)

오픈채팅 루트에서 다음 흐름을 재현했다.

```
[카푸치노] !이미지 테스트
[kapu봇] 이미지를 보내주세요. (30초 이내)
[카푸치노] 사진
```

해당 방 `chat_id = 18477992485199234`의 `chat_logs`를 `/query`로 조회한 결과:

```
_id=37625 id=3801326889178873858 type=1 user=6881229111782686823 thread_id=null
_id=37626 id=3801326891732740098 type=1 user=433971580          thread_id=3801326889178873858
_id=37628 id=3801326967928870912 type=2 user=6881229111782686823 thread_id=3801326889178873858
_id=37629 id=3801327043834980353 type=1 user=433971580          thread_id=3801326889178873858
```

이 캡처는 다음을 보여준다.

1. 루트 명령의 `chatLogId` = `3801326889178873858`
2. 봇 대기 응답의 `thread_id` = `3801326889178873858`
3. 후속 이미지의 observed `thread_id` = `3801326889178873858`
4. 최종 봇 응답도 같은 `thread_id`에 붙음

즉 이번 검증 케이스에서는 `anchor:<sourceChatLogId>`가 실제 observed thread root와 일치했다.

### 수정 내용

#### 변경 파일

| 파일 | 변경 |
|------|------|
| `pending_image.go` | `pendingImageKey`에서 threadID 제거 -> `room:userID` |
| `image_handler.go` | `pendingImages.Take()` 실패 시 `image_no_pending_question` DEBUG 로그 추가 |
| `pending_image_test.go` | threadID 무시 매칭 테스트 + room/user 불일치 거부 테스트 추가 |
| `image_handler_test.go` | 통합 테스트를 새 동작에 맞게 수정 |

#### 키 변경 이력

| 시점 | 키 구성 | 문제 |
|------|---------|------|
| `1b70c89` 이전 | `userID` | 방 구분 없음 |
| `1b70c89` | `room:thread:user` | 스레드 불일치로 매칭 불가 |
| `105e9b9` (긴급 복구) | `room:user` | 즉시 복구됐지만 다른 스레드/루트 이미지 오매칭 가능 |
| 저장소 현재 코드 기준 | `room:conversation:user` | conversation=`thread:<observedThreadID>` 또는 `anchor:<chatLogID>` 또는 `room-root` |

### 발견 과정에서의 교훈

#### 1. Silent failure 안티패턴

이미지 처리 경로의 모든 early return이 로그 없이 무시됨:
- `pendingImages.Take()` 실패 -> 로그 없음
- `extractImageURL()` 빈 반환 -> 로그 없음
- `validWebhookRequest` 거부 (400) -> 로그 없음

**원칙**: 사용자 의도가 있는 흐름의 실패는 반드시 로깅할 것.

#### 2. 초기 가설 오류

처음에는 "KakaoTalk 이미지 메시지의 `text`가 빈 문자열 -> webhook 400 거부"로 추정.
DB 실사 결과 `text`는 `사진`(2글자)으로 비어있지 않았음.
가설을 실증 없이 확정하면 잘못된 수정으로 이어질 수 있음.

#### 3. 멀티 컴포넌트 디버깅

KakaoDB -> Iris -> webhook -> chatbotgo -> pendingImages의 5단계 경로에서
실패 지점을 특정하려면 각 경계에서의 데이터를 확인해야 함.
Iris DEBUG 로그 활성화가 결정적이었음.

#### 4. DB 정적 분석과 런타임 실증의 괴리

사후 DB 조회에서는 `!이미지` 명령과 후속 이미지의 threadID가 일치하는 것으로 보였음.
그러나 실제로 threadID를 키에서 제거하니 즉시 정상 동작.

```
배포 직후 (17:56):
17:56:41 ask_image -> 17:56:46 image_download_success
17:59:02 ask_image -> 17:59:14 image_download_success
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
Store (명령 -- threadID 빈 문자열 -> 필터링됨):
  key = "room:user"           (2 segments)

Take  (이미지 -- threadID가 DB thread_id에서 직접 설정됨):
  key = "room:thread:user"    (3 segments, 절대 불일치)
```

명령 메시지는 threadID="" + chatLogID 변환에 의존하지만,
incident 당시에는 이미지 쪽이 이후 단계에서 populated `threadID`를 갖는 반면,
명령 메시지는 chatLogID 보정 실패 시 빈 `threadID`로 남을 수 있다는 비대칭이 있었다.
현재 저장소 기준으로는 webhook `ThreadID`는 observed 값으로만 해석해야 한다.

이 비대칭이 `pendingImageKey`의 필터링 로직과 결합되어
키 길이 불일치 -> 매칭 실패를 일으킴.

### 미해결 과제

#### open chat 첫 스레드 생성 검증

현재 구조의 핵심 검증 포인트는 "오픈채팅 루트 명령의 `chatLogId`가
후속 이미지의 observed `thread_id`와 같은가"였다.

2026-03-21 19:57 KST의 실기기 검증에서는 이 값이 같음을 확인했다.
다만 다른 room type / client version / edge case까지 모두 일반화하려면
추가 샘플은 더 필요하다.

#### media thread reply 미지원

현재 `Iris /reply`는 `threadId`를 text reply에만 허용한다.
즉 현재 복구 범위는 "이미지 입력 -> 같은 스레드의 텍스트 답변"까지이고,
"봇이 이미지/media 자체를 스레드에 업로드"하는 기능은 별도 검증 대상이다.

#### 로컬 통합 검증 메모

- `chat-bot-go-kakao/go.work`는 로컬 `iris-client-go` 작업본을 함께 검증하기 위한
  개발용 workspace 파일이다.
- 배포 기준으로는 `iris-client-go` 정식 버전 반영 후 `go.mod`를 올리고,
  그 시점에 `go.work` 유지/제거 여부를 다시 결정해야 한다.

#### 이미지 경로 로깅 강화

현재 DEBUG 로그 1건 추가됨. 추가 검토 대상:
- `extractImageURL()` 실패 시 로그
- `validWebhookRequest` 이미지 메시지 거부 시 로그 (iris-client-go 영역)
- `handleIncomingImage` userID 빈 문자열 시 로그
- `pendingImages.Store()`/`Take()` 시 키 값 로깅 (런타임 불일치 추적용)

---

## 1-2. Kakao Markdown Reply Guide

- 작성일: 2026-03-23
- 대상: `chat-bot-go-kakao`, `iris-client-go`, `Iris`
- 목적: 봇 텍스트 응답에 Kakao markdown 강조를 붙이는 방법 정리

### 요약

카카오 markdown 강조는 기존 `Iris /reply` 경로로는 붙지 않습니다.
현재 확인된 동작 경로는 `Iris /reply/text-share`입니다.

즉 봇이 markdown 텍스트를 보내려면:

1. `**강조**` 같은 유효한 본문 문법을 만들고
2. 전송 경로를 `/reply`가 아니라 `/reply/text-share`로 태워야 합니다.

### 현재 확인된 사실

#### 1. 기존 `/reply`는 markdown 경로가 아니다

기존 `/reply`는 `NotificationActionService` 기반 답장 경로입니다.
이 경로에서는 사람 메시지에서 보이던 `attachment.markdown=true`가 만들어지지 않았습니다.

#### 2. `/reply/text-share`는 markdown attachment를 만든다

현재 Iris 실험 엔드포인트:

- `POST /reply/text-share`
- text only
- thread metadata 미지원

이 경로로 보낸 bot 메시지는 실제 DB에 다음 형태로 저장됐습니다.

- `_id=43265`
  - message: `MD_VALID_20260323_194800 **고슴도치귀여워**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`
- `_id=43268`
  - message: `**안녕!**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`
- `_id=43376`
  - room: `18219201472247343`
  - message: `**나 배고파**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`

즉 현재 기준으로는 bot row에 `markdown:true`를 안정적으로 남길 수 있습니다.

#### 3. 본문 문법이 중요하다

다음처럼 보내야 합니다.

- `**안녕!**`
- `**고슴도치귀여워**`
- `**나 배고파**`

다음 형태는 테스트를 헷갈리게 만들었습니다.

- `** 안녕! **`
- `** 고슴도치귀여워 **`

별표 안쪽 공백이 있으면 기대한 강조 문법으로 보기 어렵습니다.

#### 4. `f:true`는 핵심 조건이 아닐 가능성이 크다

사람 메시지 중에는 `attachment={"markdown":true}`만 있는 row도 있었습니다.
따라서 현재까지의 근거로는 핵심 조건을 `attachment.markdown=true`로 보는 편이 맞습니다.

### 적용 방법

#### 권장 구조

- 기본 텍스트 답장: 기존 `/reply`
- markdown 텍스트 답장만: `/reply/text-share`

이렇게 분리하는 것이 가장 안전합니다.

#### 실제 반영 순서

1. `iris-client-go`에 `/reply/text-share` 호출 추가
2. `chat-bot-go-kakao`에서 조건부로 text-share 사용
3. prompt에서 markdown 금지 규칙을 필요한 범위만 완화
4. 실패 시 기존 `/reply` fallback 유지

### 적용 조건

다음 조건에서만 text-share 경로를 타는 것을 권장합니다.

- text 응답
- markdown 문법이 실제로 필요한 경우
- thread reply가 아닌 경우
- image / image_multiple가 아닌 경우

다음은 계속 `/reply`를 쓰는 것이 안전합니다.

- 일반 텍스트
- 스레드 답장
- 이미지 응답
- markdown 실험 비활성 상태

### 현재 제약

- `/reply/text-share`는 text only입니다.
- `threadId`, `threadScope`를 지원하지 않습니다.
- production 기본 경로로 바로 바꾸기보다 선택 적용이 안전합니다.

### 아직 남은 확인

DB 기준으로는 `markdown:true`가 정상 저장됩니다.
다만 self-message(`origin=WRITE`, `isMine=true`)가 실제 카카오 UI에서 항상 굵게 보이는지는
사용자 화면 기준 재확인이 더 필요합니다.

즉 현재 상태는:

- 전송 경로 재현: 확인됨
- DB attachment 재현: 확인됨
- production 배선: 미반영
- self-message UI 렌더 최종 확인: 추가 확인 필요

---

## 1-3. Investigation: Kakao Markdown Text Share Path

- 발생일: 2026-03-23
- 조사 범위: `chat-bot-go-kakao`, `iris-client-go`, `Iris`, Kakao APK decompile, live `/query` 검증
- 현재 상태: 원인 경로 확인, Iris 실험 엔드포인트 구현 완료, production bot 배선은 미반영

### 한 줄 결론

카카오 markdown 적용 여부는 단순히 `**` 문자를 보내는 문제가 아니었습니다.
기존 `Iris /reply` 경로는 markdown 메타데이터를 만들지 못했고,
실험용 `Iris /reply/text-share` 경로에서만 `attachment.markdown=true`를 안정적으로 만들 수 있었습니다.

다만 테스트 중 일부 문자열이 `** 고슴도치귀여워 **`처럼 문법상 애매한 형태여서,
"메타데이터가 맞는데도 렌더가 안 된다"와 "문법이 틀렸다"가 한동안 섞여 있었습니다.

### 최종 정리

#### 1. 기존 `/reply` 경로는 markdown용 경로가 아니다

기존 텍스트 응답은 `NotificationActionService`의 `REPLY_MESSAGE`로 전송됩니다.
이 경로는 사람 메시지에서 보인 `attachment.markdown=true`를 만들지 못했습니다.

초기 실험 row 예시:

- `_id=43043`, `_id=43057`, `_id=43067`
- `origin=WRITE`
- `attachment={"callingPkg":"com.kakao.talk"}` 또는 `{}`
- `markdown` 없음

#### 2. Kakao share 경로는 `EXTRA_CHAT_ATTACHMENT.markdown`을 읽는다

decompile 결과 `ConnectionOsText` 경로가 `EXTRA_CHAT_ATTACHMENT` JSON을 읽고,
거기 있는 `markdown` 값을 실제 attachment JSON으로 복사하는 것을 확인했습니다.

핵심 근거:

- `ry0/C0637A.java`
  - `EXTRA_PACKAGE` -> `callingPkg`
  - `EXTRA_CHAT_ATTACHMENT.markdown` -> attachment `markdown`

즉 사람이 보낸 markdown 메시지와 같은 방향으로 가려면
`/reply`가 아니라 Kakao share intent 계열을 타야 했습니다.

#### 3. 실제로는 `/reply/text-share` 경로에서만 markdown row가 안정적으로 생겼다

Iris 실험 경로:

- `RecentExcludeIntentFilterActivity`
- `EXTRA_PACKAGE=com.kakao.talk`
- `EXTRA_CHAT_ATTACHMENT={"markdown":true}`
- caller package override `com.kakao.talk`

이 조합으로 safe room `18476130232878491`에 보낸 최신 검증 row:

- `_id=43265`
  - message: `MD_VALID_20260323_194800 **고슴도치귀여워**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`
  - v.origin: `WRITE`
- `_id=43268`
  - message: `**안녕!**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`
  - v.origin: `WRITE`

즉 "유효 문법 + markdown attachment"를 동시에 만족하는 bot row 생성까지는 성공했습니다.

#### 4. `f:true`와 `callingPkg`는 핵심 조건이 아닐 가능성이 크다

사람 메시지 중에는 다음처럼 `markdown`만 있는 row도 있었습니다.

- `_id=42806`
- `_id=42812`
- attachment: `{"markdown":true}`
- `origin=MSG`

반대로 `callingPkg`만 맞춘 bot row는 렌더 후보가 아니었습니다.

따라서 현재까지의 근거로는:

- 핵심: `attachment.markdown=true`
- 비핵심일 가능성 큼: `f:true`, `callingPkg`

로 보는 편이 맞습니다.

### 조사 중 헷갈렸던 포인트

#### 1. 잘못된 테스트 문자열

한동안 대표 성공 row로 본 `_id=43159`의 본문은:

`NESTED_CHATMSG_TEST_20260323_181000 ** 고슴도치귀여워 **`

였습니다.

이건 별표 안쪽 공백 때문에 정상 굵게 문법으로 보기 어렵습니다.
즉 이 row는 `attachment.markdown=true` 검증에는 유효했지만,
실제 렌더 확인용 샘플로는 좋지 않았습니다.

#### 2. `origin=MSG`와 `origin=WRITE` 차이

사람이 보낸 markdown row는 전부:

- `origin=MSG`
- `isMine=false`

였습니다.

우리가 만든 row는:

- `origin=WRITE`
- `isMine=true`

였습니다.

즉 DB 기준으로는 조건이 맞아도,
카카오 클라이언트 UI가 self-message(`WRITE`)를 다른 규칙으로 렌더할 가능성은 아직 남아 있습니다.
이 부분은 DB와 decompile만으로는 확정할 수 없습니다.

### 현재 저장소 상태

#### Iris

실험용 엔드포인트가 추가된 상태입니다.

- `POST /reply/text-share`
- text only
- thread metadata 미지원
- Kakao share intent 기반

관련 파일:

- `app/src/main/java/party/qwer/iris/IrisServer.kt`
- `app/src/main/java/party/qwer/iris/ReplyService.kt`
- `app/src/main/java/party/qwer/iris/TextShareIntent.kt`
- `app/src/main/java/party/qwer/iris/AndroidHiddenApi.kt`

#### chat-bot-go-kakao / iris-client-go

정식 production 배선은 아직 없습니다.

현재 bot 응답은 여전히 `iris-client-go -> /reply` 경로를 기준으로 작성되어 있습니다.
즉 실제 서비스에 markdown 전송을 붙이려면 다음 배선이 추가로 필요합니다.

- `iris-client-go`에 `/reply/text-share` 호출 지원
- `chat-bot-go-kakao`에서 조건부로 text-share 사용
- 프롬프트의 markdown 금지 규칙 완화 여부 결정

### 남은 미확정 사항

#### 1. self-message UI 렌더

DB와 decompile 기준으로는 거의 다 맞췄지만,
safe room에서 bot 자신이 보낸 `origin=WRITE` 메시지가 실제로 굵게 보이는지는
사용자 UI 재확인이 더 필요합니다.

#### 2. production 적용 범위

현재는 실험 경로만 확인된 상태입니다.
production bot 전체에 켜기 전에 다음을 정해야 합니다.

- 어떤 응답만 markdown 허용할지
- thread reply와 같이 쓸지
- fallback을 `/reply`로 둘지

### 운영 메모

- `/query` 최대 응답 행 수는 `500`입니다.
- markdown row 검색은 단순 `LIKE`보다 최근 row를 가져와 attachment JSON을 후처리하는 편이 안정적이었습니다.
- `RecentExcludeIntentFilterActivity`는 자동 전송까지 갔고,
  `MemoChatConnectActivity`는 화면 진입은 되지만 자동 전송 경로로는 확인되지 않았습니다.

### 추천 후속 작업

1. safe room에서 `_id=43268` 같은 유효 문법 row의 실제 UI 렌더를 다시 확인한다.
2. 렌더가 확인되면 `iris-client-go`와 `chat-bot-go-kakao`를 `/reply/text-share`로 배선한다.
3. 그 뒤에만 bot 프롬프트의 markdown 금지 규칙을 선택적으로 완화한다.

---

## 1-4. Investigation: Kakao Thread Markdown Runtime Path

- 작성일: 2026-03-24
- 조사 범위: `/home/kapu/gemini/Iris`, remote host `root@100.100.1.4`, device `127.0.0.1:5555`, Kakao runtime/decompile, live `/reply/thread-markdown` 재현
- 목적: `thread + markdown`를 카카오에서 재현하려다 어디까지 성공했고, 무엇이 실패했고, 어떤 실험이 위험했는지 다음 세션에서 그대로 이어갈 수 있게 정리

### 요약

현재까지 확인된 결론은 아래와 같습니다.

1. `root markdown`는 안전한 실험 경로로 재현 가능하다.
   - `Iris /reply/text-share`
   - DB `attachment.markdown=true` 확인

2. `thread + markdown`는 Kakao 내부 send path까지는 상당 부분 내려갔다.
   - `ChatSendingLog`
   - `scope=2`
   - `threadId=<thread root>`
   - `ChatSendingLogRequest`
   - `Loco` / `TalkX` / OAuth runtime

3. 하지만 현재 방식으로는 아직 안전한 운영 경로가 아니다.
   - `root privileged app_process`는 WebView/privileged 제약에 막힘
   - `com.kakao.talk` app UID(`10087`)로 직접 띄운 실험은 Kakao 계정 저장소를 다시 써서 로그인 상태를 풀 가능성이 높다

즉 현재 상태는:

- `thread + markdown`의 내부 원리는 많이 확보
- 운영 경로는 아직 미확정

### 실험 환경

#### 로컬 기준 경로

- canonical source/build workspace:
  - `/home/kapu/gemini/Iris`
- docs/adapter workspace:
  - `/home/kapu/gemini/chat-bot-go-kakao`

#### 원격 기준 경로

- host:
  - `root@100.100.1.4`
- remote staging:
  - `/root/work/Iris`
- watchdog/runtime scripts:
  - `/root/work/arm-iris-runtime/scripts/iris-watchdog.sh`
  - `/root/work/arm-iris-runtime/scripts/iris-init.sh`

#### device / room / thread

- adb serial:
  - `127.0.0.1:5555`
- test room:
  - `18478615493603057`
- test thread root:
  - `3802867075122876418`

#### 핵심 로그 파일

- root/runtime debug:
  - `/data/local/tmp/iris-thread-markdown-debug.txt`
- root/runtime app log:
  - `/data/local/tmp/iris.log`
- app uid runtime app log:
  - `/data/local/tmp/iris-appuid.log`

#### 민감 저장소

실험 중 직접/간접으로 영향을 준 Kakao 계정 저장소:

- `/data/user/0/com.kakao.talk/files/datastore/LocalUser_DataStore.pref.preferences_pb`
- `/data/user/0/com.kakao.talk/files/datastore/encrypted_app.preferences_pb`
- `/data/user/0/com.kakao.talk/shared_prefs/KakaoTalk.hw.perferences.xml`

### 관련 소스

주 실험 코드는 아래 파일에 들어 있습니다.

- `ThreadMarkdownReflection.kt` (`/home/kapu/gemini/Iris/app/src/main/java/party/qwer/iris/`)
- `ReplyService.kt` (동일 경로)
- `IrisServer.kt` (동일 경로)
- `ThreadMarkdownReplyTest.kt` (`/home/kapu/gemini/Iris/app/src/test/java/party/qwer/iris/`)

### 이미 성공한 것

#### 1. 일반 markdown text-share

이건 안전한 경로로 성공했습니다.

- 경로:
  - `POST /reply/text-share`
- 결과:
  - bot row에 `attachment={"callingPkg":"com.kakao.talk","markdown":true}` 저장

#### 2. thread markdown용 sending log 생성

reflection 경로에서 아래까지는 성공했습니다.

- `ChatSendingLog.b(...)`
- `builder.n(threadScope)`
- `builder.p(threadId)`
- `builder.c(markdown attachment)`
- `builder.j(text)`
- `ChatSendingLogRequest companion u(...)`
- `requestLookup -> s() -> v() -> a0()`

즉 "thread metadata + markdown metadata를 가진 send request 객체를 만드는 것" 자체는 성공했습니다.

#### 3. shared Loco / TalkX 진입

최신 실험 기준 다음까지는 성공했습니다.

- `O40.f` TalkX context 채움
- `yP.d / yP.g / yP.a / ar.b` OAuth bypass 진입
- `LocalUser_DataStore.pref.preferences_pb` fallback으로 encrypted auth token 확보
- `decryptedPrefsTokenLength=197`
- `accessTokenLength=65`
- `Xp.d` singleton 진입
- explicit `d0(...).e(...)` 호출

즉 OAuth blank 문제와 TalkX context null 문제는 해소했습니다.

### 부분 성공

#### 1. 사용자가 UI에서 thread markdown 성공을 봤다고 보고한 케이스

사용자 보고:

- marker:
  - `READY_SINGLETON_THREAD_MD_20260324_011500`
- 사용자 설명:
  - "마크다운형태로 쓰레드에 들어갔어"

이건 중요한 관찰입니다.

다만 주의:

- 같은 marker를 `chat_logs` exact/LIKE 쿼리로 다시 잡았을 때는 확인되지 않았습니다.
- 따라서 현재 문서에서는 이를
  - `사용자 관찰상 성공`
  - `DB 재확인 미완료`
로 분리해서 기록합니다.

즉 "성공 가능성이 높다"는 강한 단서이지만, 아직 DB 증거까지 붙여 확정하지는 못했습니다.

#### 2. explicit shared ready 이후 `Connected`까지 간 케이스

일부 root runtime 실험에서 debug상:

- `sharedLocoReady.onConnected response=eq.V0`
- `sharedLocoReady.afterExplicit connected=true state=Connected`

까지 간 케이스가 있었습니다.

하지만 그 이후 final send는 여전히 실패했습니다.

즉 `Loco connect` 일부 성공과 `final chatlog write 성공`은 아직 분리된 상태입니다.

### 실패한 것

#### 1. root privileged app_process 경로의 최종 실패

가장 큰 failure는 이것입니다.

증상:

- `ChatSendingLogRequest.a0()` 내부에서 `ChatLogCreationException`
- root privileged process라 WebView가 막힘

핵심 stack:

- `com.kakao.talk.util.i.<clinit>`
- `DefaultWebViewCookieJar`
- `UnsupportedOperationException: For security reasons, WebView is not allowed in privileged processes`

의미:

- root `app_process`로 Kakao 내부 send path를 끝까지 타면
- WebView 기반 lazy init에 걸리며 최종 chatlog 생성이 실패

즉 root privileged process는 `thread + markdown` 최종 send 경로에 부적합합니다.

#### 2. app UID(`10087`) + writable APK 경로의 실패

가장 먼저 걸린 건 이것입니다.

- `Writable dex file '/data/local/tmp/Iris.apk' is not allowed.`

즉 app UID로 띄우려면 APK가 writable이면 안 됩니다.

그래서 이후 실험은:

- `/data/local/tmp/Iris-ro.apk`
- `chmod 444`
- `chown 10087:10087`

로 바꿔 진행했습니다.

#### 3. app UID runtime의 network package identity 실패

`uid 10087` + read-only APK에서 다음 실패를 확인했습니다.

- `SecurityException: Package android does not belong to 10087`
- 위치:
  - `ConnectivityManager.getNetworkCapabilities`
  - `h50.b.c(NetworkUtils.kt:11)`
  - `com.kakao.talk.core.loco.d.G1`

즉 단순히 app uid로 띄운다고 끝나는 게 아니라,
runtime context의 package/op package identity까지 `com.kakao.talk`로 정규화되어야 합니다.

이걸 위해 `ContextImpl`의 package 관련 필드를 강제로 맞추는 실험을 추가했습니다.

### 가장 위험했던 실험

#### app UID(`10087`)로 Iris를 직접 실행한 실험

이 실험이 로그인 상태를 풀리게 했을 가능성이 가장 높습니다.

강한 근거:

- 실험 전:
  - `LocalUser_DataStore.pref.preferences_pb`에
    - `encrypted_auth_token`
    - `encrypted_auth_token_v2`
    - `old_encrypted_auth_token`
    - `kakaoAccountAccessToken`
  - 값 길이 `280` 확인

- 실험 후:
  - `LocalUser_DataStore.pref.preferences_pb` 크기: `56B`
  - `encrypted_app.preferences_pb` 크기: `86B`
  - 수정 시각:
    - `2026-03-23 16:23 UTC`
  - 남은 문자열:
    - `old_user_id`
    - `authentication_at_install`
    - `client_user_id`
  - 토큰 계열은 사실상 사라짐

즉 app uid runtime이 Kakao datastore를 다시 써버렸고,
그 결과 로그인이 풀린 정황이 매우 강합니다.

해당 로그인이 풀린 원인을 반드시 찾아야함.
해결해야 사용가능해짐.

### 현재 안전 상태

문서 작성 시점 기준 안전 상태는 아래입니다.

- watchdog:
  - `iris-watchdog.service` 다시 `active`
- root runtime:
  - watchdog가 띄우는 기본 경로 사용

다음 세션에서는 시작 전에 반드시 아래를 확인:

1. `systemctl is-active iris-watchdog.service`
2. `adb -s 127.0.0.1:5555 shell ps -ef | grep party.qwer.iris.Main | grep -v grep`
3. KakaoTalk가 로그인된 상태인지 육안 확인

### 재현 절차

#### A. 안전한 기준선 확인

1. watchdog 상태 확인
2. 현재 Iris pid 확인
3. KakaoTalk 로그인 상태 확인
4. auth datastore 크기 확인

권장 명령:

```bash
ssh -i /home/kapu/gemini/hololive-bot/KR.key root@100.100.1.4 \
  'systemctl is-active iris-watchdog.service; \
   adb -s 127.0.0.1:5555 shell ps -ef | grep party.qwer.iris.Main | grep -v grep || true; \
   adb -s 127.0.0.1:5555 shell pidof com.kakao.talk || true'
```

```bash
ssh -i /home/kapu/gemini/hololive-bot/KR.key root@100.100.1.4 \
  'adb -s 127.0.0.1:5555 shell "su 0 sh -c \
   \"stat /data/user/0/com.kakao.talk/files/datastore/LocalUser_DataStore.pref.preferences_pb \
          /data/user/0/com.kakao.talk/files/datastore/encrypted_app.preferences_pb 2>/dev/null\""'
```

#### B. 최신 APK 배포

중요:
- `Iris.apk`에 직접 `adb push`하지 말고
- unique filename으로 push 후 device 내부 `cp`로 교체

예시:

```bash
scp -i /home/kapu/gemini/hololive-bot/KR.key \
  /home/kapu/gemini/Iris/output/Iris-release.apk \
  root@100.100.1.4:/root/work/Iris/output/Iris-release.apk
```

```bash
ssh -i /home/kapu/gemini/hololive-bot/KR.key root@100.100.1.4 '
  adb -s 127.0.0.1:5555 shell rm -f /data/local/tmp/Iris-<tag>.apk
  adb -s 127.0.0.1:5555 push /root/work/Iris/output/Iris-release.apk /data/local/tmp/Iris-<tag>.apk >/dev/null
  adb -s 127.0.0.1:5555 shell "su 0 sh -c \"cp /data/local/tmp/Iris-<tag>.apk /data/local/tmp/Iris.apk && chmod 666 /data/local/tmp/Iris.apk\""
  adb -s 127.0.0.1:5555 pull /data/local/tmp/Iris.apk /tmp/device-Iris-<tag>.apk >/dev/null
  sha256sum /root/work/Iris/output/Iris-release.apk /tmp/device-Iris-<tag>.apk
'
```

해시가 같아야 다음 단계로 넘어갑니다.

#### C. root runtime 재기동

```bash
ssh -i /home/kapu/gemini/hololive-bot/KR.key root@100.100.1.4 '
  pid=$(adb -s 127.0.0.1:5555 shell ps -ef | grep party.qwer.iris.Main | grep -v grep | awk "{print \$2}" | head -n1 | tr -d "\r")
  if [ -n "$pid" ]; then
    adb -s 127.0.0.1:5555 shell "su 0 sh -c \"kill -TERM $pid\""
  fi
  sleep 4
  adb -s 127.0.0.1:5555 shell "su 0 sh -c \"rm -f /data/local/tmp/iris.log; IRIS_CONFIG_PATH=/data/local/tmp/config.json IRIS_WEBHOOK_TOKEN=<from env> IRIS_BOT_TOKEN=<from env> IRIS_LOG_LEVEL=DEBUG CLASSPATH=/data/local/tmp/Iris.apk app_process / party.qwer.iris.Main > /data/local/tmp/iris.log 2>&1 &\""
  sleep 3
  curl -fsS http://127.0.0.1:3400/health
'
```

#### D. thread-markdown 실사

room/thread는 고정:

- room: `18478615493603057`
- thread root: `3802867075122876418`

요청 예시:

```bash
curl -sS -D - \
  -H "X-Bot-Token: <IRIS_BOT_TOKEN>" \
  -H "Content-Type: application/json" \
  --data-binary '{"type":"text","room":"18478615493603057","data":"**MARKER**","threadId":"3802867075122876418","threadScope":2}' \
  http://127.0.0.1:3400/reply/thread-markdown
```

#### E. 확인해야 할 로그

```bash
adb -s 127.0.0.1:5555 shell "su 0 sh -c 'tail -n 220 /data/local/tmp/iris.log'"
```

```bash
adb -s 127.0.0.1:5555 shell "su 0 sh -c 'tail -n 220 /data/local/tmp/iris-thread-markdown-debug.txt'"
```

#### F. DB 확인

```sql
SELECT _id, id, thread_id, scope, message, attachment
FROM chat_logs
WHERE chat_id = 18478615493603057
  AND message LIKE '%MARKER%'
ORDER BY _id DESC
LIMIT 10;

SELECT _id, id, thread_id, scope, message, attachment
FROM chat_sending_logs
WHERE chat_id = 18478615493603057
  AND message LIKE '%MARKER%'
ORDER BY _id DESC
LIMIT 10;
```

### 현재까지의 최신 root cause 체인

#### root privileged runtime

1. `thread + markdown` reflection send 진입
2. `sharedLocoReady` explicit connect 성공 가능
3. final `ChatSendingLogRequest.a0()`
4. `ChatLogCreationException`
5. 내부 원인:
   - `com.kakao.talk.util.i`
   - `WebViewFactory`
   - `UnsupportedOperationException: WebView is not allowed in privileged processes`

#### app uid runtime

1. writable APK면 실행 자체가 거부
   - `Writable dex file ... is not allowed`
2. read-only APK면 실행은 됨
3. 하지만 그 경로는 Kakao 계정 datastore를 다시 쓰는 위험이 있음
4. 그리고 auth/network package identity가 맞지 않으면
   - `Package android does not belong to 10087`
   같은 SecurityException으로 실패

### 다음 세션에서 하지 말 것

1. live account 상태에서 `uid 10087` runtime을 장시간 다시 돌리지 말 것
2. `/data/local/tmp/Iris.apk`에 직접 `adb push`하지 말 것
3. watchdog를 켠 상태에서 app uid runtime을 중복 실행하지 말 것

### 다음 세션 추천 시작점

다음 세션에서는 이 순서로 시작하면 됩니다.

1. 현재 auth datastore 크기와 로그인 상태 확인
2. watchdog active / root runtime 정상 여부 확인
3. `thread-markdown`는 root runtime 기준으로만 재현

---

# Part 2: 배경 설계 문서

---

## 2-1. Image Thread Recovery Implementation Plan

**Goal:** Restore correct thread-aware image follow-up behavior by preserving observed thread metadata end-to-end and removing synthetic webhook thread fallback.

**Architecture:** `Iris` becomes the sole source of observed Kakao thread metadata for incoming events. `iris-client-go` stops rewriting webhook `ThreadID` and treats reply-target derivation as a separate concern. `chat-bot-go-kakao` keeps pending image matching aligned with observed incoming semantics instead of relying on transport-layer synthetic thread IDs.

**Tech Stack:** Kotlin/JVM Android app (`Iris`), Go webhook/client library (`iris-client-go`), Go bot service (`chat-bot-go-kakao`), Gradle test task, Go test.

### Task 1: Fix Iris observed thread extraction for image messages

**Files:**
- Modify: `Iris/app/src/main/java/party/qwer/iris/ObservedThreadMetadata.kt`
- Modify: `Iris/app/src/test/java/party/qwer/iris/ObservedThreadMetadataTest.kt`
- Verify context: `Iris/app/src/main/java/party/qwer/iris/ObserverHelper.kt`

내용: 비텍스트 메시지(이미지 등)에서도 direct DB `thread_id`가 있으면 observed thread metadata를 반환하도록 수정. 기존에는 non-text 메시지에서 `null`을 반환했음.

핵심 변경:
```kotlin
internal fun resolveObservedThreadMetadata(
    logEntry: KakaoDB.ChatLogEntry,
    enc: Int,
): ObservedThreadMetadata? {
    val directThreadId = logEntry.threadId?.trim()?.takeIf { it.isNotEmpty() }
    val supplementThreadId =
        if (logEntry.messageType == "1") {
            THREAD_ID_PATTERN.find(supplement.orEmpty())?.groupValues?.getOrNull(1)?.trim()?.takeIf { it.isNotEmpty() }
        } else {
            null
        }
    val resolvedThreadId = directThreadId ?: supplementThreadId ?: return null
    ...
}
```

### Task 2: Stop synthetic webhook ThreadID fallback in iris-client-go

**Files:**
- Modify: `iris-client-go/webhook/thread.go`
- Modify: `iris-client-go/webhook/handler.go`
- Modify: `iris-client-go/webhook/thread_test.go`
- Modify: `iris-client-go/webhook/handler_test.go`

내용: `ResolveThreadID`에서 open-chat fallback(`ChatLogID` -> `ThreadID`) 제거. observed 값만 반환.

핵심 변경:
```go
func ResolveThreadID(req *WebhookRequest) string {
    if req == nil {
        return ""
    }
    return strings.TrimSpace(req.ThreadID)
}
```

### Task 3: Update chat-bot-go-kakao pending image behavior for observed-only thread semantics

**Files:**
- Modify: `internal/bot/service.go`
- Modify: `internal/bot/pending_image.go`
- Modify: `internal/bot/image_handler.go`
- Modify: 관련 테스트 파일들

내용: pending image key에 observed thread만 사용. synthetic `ChatLogID -> threadID` fallback을 `messageContextFromIncoming()`에서 제거. 다른 observed thread를 가진 이미지는 매칭하지 않음.

핵심 변경:
```go
func pendingImageKey(meta *messageContext) string {
    room := strings.TrimSpace(meta.roomID)
    user := strings.TrimSpace(meta.userID)
    thread := strings.TrimSpace(meta.threadID)
    if room == "" || user == "" || thread == "" {
        return ""
    }
    return room + ":" + thread + ":" + user
}
```

### Task 4: Verify end-to-end behavior and document remaining limits

- image input -> text reply in existing observed thread is supported
- synthetic first-thread creation from `ChatLogID` is no longer relied on for incoming matching
- media reply in thread is still unsupported by Iris `/reply`

---

## 2-2. Bot Image Pipeline Simplify

**Goal:** `/simplify` 리뷰에서 발견된 10개 이슈를 모두 수정하여 이미지 파이프라인 및 bot 패키지 품질을 개선한다.

**Architecture:** 답변 오케스트레이션 공통 파이프라인 추출(guard -> compose -> generate -> validate -> send -> finalize), 이미지 다운로드 전 사전 검증 이동, 비전 이중 타임아웃 제거, 부수적 품질 개선 9건.

**Tech Stack:** Go 1.26.x, testify 미사용 (stdlib testing), golangci-lint v2

### Task 요약

| Task | Issue(s) | Risk | LOC delta (est.) |
|------|----------|------|------------------|
| 1 | #1 vision redundant timeout | Low | -3 |
| 2 | #2 + #4 pre-download checks | Low | +15 (impl) +40 (test) |
| 3 | #3 pipeline dedup | Medium | +45 (pipeline) -90 (dedup) |
| 4 | #7 image metrics | Low | +2 |
| 5 | #5 pending TTL sweep | Low | +8 (impl) +20 (test) |
| 6 | #6 ban check dedup | Low | +8 (helper) -12 (dedup) |
| 7 | #8 HTTP client | Low | +5 (impl) +15 (test) |
| 8 | #9 admin wrappers | Low | -17 |
| 9 | #10 interface | N/A | 0 (skip) |

#### Task 1: vision.go 이중 타임아웃 제거

`CompleteWithImage`가 `context.WithTimeout(ctx, 2*time.Minute)`를 하드코딩하지만, 호출자(`bot.Service`)가 이미 `newGenerationContext`로 타임아웃을 설정한 컨텍스트를 전달한다. Go 컨텍스트에서 부모 deadline이 더 짧으면 자식의 timeout은 무시되므로, 현재 기본 설정(generation timeout 45s)에서 이 2분은 사실상 무효 코드다. 자체 timeout을 제거하고, 호출자 컨텍스트에 위임한다.

#### Task 2: 이미지 다운로드 전 사전 검증

`imageGen` nil 체크와 `guard.Check`가 다운로드 후 실행되고 있었음. 비전 비활성 또는 unsafe prompt 시 불필요한 네트워크 I/O 발생. 다운로드 전으로 이동.

#### Task 3: 답변 파이프라인 공통화

`handleImageAnswer`+`generateImageAnswer`가 `handleAsk` 오케스트레이션(guard -> load -> compose -> generate -> validate -> send -> finalize)을 거의 그대로 복제. `runAnswerPipeline` + `generateFunc` 타입을 추출하여 텍스트/이미지 경로를 통합.

```go
type generateFunc func(ctx context.Context, messages []cliproxy.Message) (string, error)

func (s *Service) runAnswerPipeline(ctx context.Context, meta *messageContext, promptText string, generate generateFunc) {
    // guard -> loadPromptInputs -> compose -> generate -> validate -> send -> finalize
}
```

#### Task 4: 이미지 질문 메트릭 보정

이미지 질문에 `ObserveBotAskAccepted()` 메트릭이 누락되어 지표가 왜곡. `handleAskImageCommand`에 메트릭 추가.

#### Task 5: pending image store TTL sweep

`pendingImageStore`에 TTL sweep이 없어 이미지 미전송 시 엔트리가 무기한 잔류. `Store` 시 opportunistic sweep 추가.

#### Task 6: ban check 공통화

`handleAskCommand`, `handleAskUsageCommand`, `handleAskImageCommand`에 동일한 ban 체크 보일러플레이트가 반복. `rejectIfBanned` 헬퍼 추출.

#### Task 7: 전용 이미지 다운로드 HTTP 클라이언트

`downloadImage`가 `http.DefaultClient`를 사용하여 전용 timeout 제어가 불가. 15초 timeout의 전용 클라이언트로 교체.

#### Task 8: admin 래퍼 계층 축소

`runOperatorIDAction` -> `handleOperatorMemoryAction` -> `handleNamedOperatorMemoryAction` 3단 래퍼. 중간 래퍼 2개 삭제.

#### Task 9: ImageGenerator 인터페이스 개선 (SKIP)

`ImageGenerator`가 `[]cliproxy.Message`를 직접 노출하여 provider 세부사항이 bot 레이어에 누출. 근본적 개선은 `generator` 인터페이스도 함께 변경해야 하므로 범위가 큼. import cycle 문제도 있어 현재 상태 유지, 향후 provider 추상화 리팩터링 시 함께 처리.

---

## 2-3. Image-Gemini Integration Implementation Plan

**Goal:** `!이미지` 명령으로 수신한 이미지를 Gemini 3.1 Pro (`gemini-3.1-pro-preview`)에 전송하여 멀티모달 답변을 생성하는 기능 구현

**Architecture:** 기존 `handleIncomingImage`의 TODO를 Gemini vision 호출로 교체. `promptComposer`로 동일한 system/session/memory 프롬프트를 구성한 뒤, `cliproxy.Message` -> `genai.Content` 변환을 거쳐 이미지 InlineData와 함께 Gemini API 호출. exported `ImageGenerator` consumer-side interface로 bot 패키지와 gemini 패키지를 분리.

**Tech Stack:** Go 1.26, `google.golang.org/genai` SDK, stdlib testing (기존 패턴)

**Model:** `gemini-3.1-pro-preview` (Google AI Studio, 2026-02-19 preview)

### 핵심 설계 결정

- `ImageGenerator` interface는 **exported** (app.go DI에서 cross-package 사용)
- `GEMINI_VISION_MODEL` 기본값은 `"gemini-3.1-pro-preview"` (GeminiAPIKey 있으면 자동 활성화)
- `promptComposer.Compose()`는 항상 마지막 메시지가 `{Role: "user"}` (prompt_composer.go:112)이므로 이미지 part를 마지막 user content에 안전하게 결합 가능
- `bot.image.download_success`는 vision 파이프라인에서 더 이상 사용하지 않으므로 required 목록에서 제거 (YAML은 유지)

### File Structure

| File | Action | Responsibility |
|------|--------|----------------|
| `internal/config/config.go` | Modify | `GeminiVisionModel` 필드 추가 |
| `internal/config/load_sections.go` | Modify | `GEMINI_VISION_MODEL` env 로드 (기본값 `gemini-3.1-pro-preview`) |
| `internal/gemini/client.go` | Modify | `visionModel` 필드, `NewClient` 시그니처 확장, `VisionModel()` accessor |
| `internal/gemini/vision.go` | Create | `CompleteWithImage` 메서드 + `buildVisionRequest` (message -> genai.Content 변환) |
| `internal/gemini/vision_test.go` | Create | `CompleteWithImage` 테스트 (fakeModelAPI 재사용) |
| `internal/bot/service.go` | Modify | exported `ImageGenerator` interface, `imageGen` 필드, `Options.ImageGen` |
| `internal/bot/image_handler.go` | Modify | TODO 교체 -> vision 파이프라인 (guard -> prompt -> generate -> validate -> send -> finalize) |
| `internal/bot/image_handler_test.go` | Create | 이미지 핸들러 통합 테스트 (성공/nil/에러/user lock 경합) |
| `internal/app/app.go` | Modify | Gemini vision client DI + message require 수정 |
| `configs/messages.ko.yml` | Modify | `bot.image.vision_unavailable` 추가 |

### Task 요약

1. **Config** - `GeminiVisionModel` 필드 추가
2. **Gemini Client** - `visionModel` 필드 추가 및 `NewClient` 확장
3. **Gemini Vision** - `CompleteWithImage` 구현 (message -> genai.Content 변환 + 이미지 InlineData)
4. **Bot Service** - exported `ImageGenerator` interface 및 DI 추가
5. **Image Handler** - Gemini Vision 파이프라인 구현 (TODO 교체)
6. **App DI** - Gemini Vision Client 와이어링
7. **회귀 테스트 및 최종 검증**

### genai SDK 사용법

```go
// System instruction
config := &genai.GenerateContentConfig{
    SystemInstruction: &genai.Content{
        Parts: []*genai.Part{{Text: systemPrompt}},
    },
    Temperature: &temperature,
}

// Multimodal user message
parts := []*genai.Part{
    {Text: "질문 텍스트"},
    {InlineData: &genai.Blob{Data: imageBytes, MIMEType: "image/png"}},
}
contents := []*genai.Content{{Parts: parts, Role: "user"}}

result, err := client.Models.GenerateContent(ctx, "gemini-3.1-pro-preview", contents, config)
```

### Notes

- `InlineData`만 사용 (HTTP URL 직접 전달 불가, `FileData`는 GCS URI 전용)
- genai SDK role 매핑: `"system"` -> `SystemInstruction`, `"user"` -> `"user"`, `"assistant"` -> `"model"`
- temperature 1.0 (Gemini 3 계열 공식 권장값 -- 낮추면 looping/성능 저하 가능)
- 기존 CLIProxy 경로(`!질문`) 변경 없음
- `GeminiAPIKey` 미설정 시 imageGen = nil -> `bot.image.vision_unavailable` graceful fallback

---

## 2-4. Gemini GenerateContent Retry Implementation Plan

**Goal:** `modelAPI.GenerateContent` 호출에 transient error 재시도를 추가하여 일시적인 Gemini API 장애(429, 5xx)를 자동 복구한다.

**Architecture:** `modelAPI` 인터페이스를 감싸는 `retryingModelAPI` 데코레이터 패턴. `GenerateContent`에만 재시도 적용, `EmbedContent`는 패스스루. `newModelAPI` 팩토리에서 데코레이터를 적용하여 모든 호출자에 투명하게 동작한다.

**Tech Stack:** Go 1.26, `google.golang.org/genai` v1.50.0, `log/slog`, testify 미사용(기존 패턴 따라 stdlib testing)

### Task 요약

1. **`isRetryable` 헬퍼 함수** - `genai.APIError` 값 타입의 `Code` 필드로 transient error 판별 (429, 500, 502, 503, 504)
2. **`retryDelay` 헬퍼 함수** - attempt 기반 exponential backoff with jitter (base 1s, max 4s, 50-100% jitter)
3. **`retryingModelAPI` 데코레이터** - `GenerateContent`에 자동 재시도 적용, `EmbedContent` 패스스루. context deadline 잔여시간 기반 재시도 스킵
4. **`newModelAPI`에 데코레이터 적용** - `genaiModelAdapter`를 `retryingModelAPI`로 감싸 모든 호출자에 투명하게 동작
5. **전체 검증**

### Retry Policy

| Parameter | Value | Rationale |
|-----------|-------|-----------|
| Max retries | 2 (총 3회 시도) | SDK 업로드 재시도와 동일 |
| Base delay | 1s | Google API 권장 초기 지연 |
| Max delay | 4s | Vision 응답 대기 시간 대비 짧은 backoff |
| Backoff | Exponential (1s, 2s) + jitter | Thundering herd 방지 |
| Jitter | 50-100% of base | 균등 분산 |

### Retryable Errors

| Code | Meaning | Retry? |
|------|---------|--------|
| 429 | Rate limited | Yes |
| 500 | Internal server error | Yes |
| 502 | Bad gateway | Yes |
| 503 | Service unavailable | Yes |
| 504 | Gateway timeout | Yes |
| Others | Client error / non-transient | No |

### Context Deadline Guard

재시도 전 `ctx.Deadline()` 잔여시간이 backoff delay보다 짧으면 즉시 반환한다.
이로써 `generationTimeout=1m30s`에서 Gemini 서버 504가 90초 후 반환되는 경우,
잔여시간 부족으로 불필요한 재시도를 자동 스킵한다.

---

## 2-5. 이미지 메시지 처리 - Gemini 3.1 Pro 연동 설계 (Spec)

### 배경

카카오톡 사용자가 `!이미지 <질문>` 명령 후 이미지를 전송하면, Gemini 3.1 Pro (`gemini-3.1-pro-preview`)가 이미지를 직접 보고 답변을 생성하는 기능.

### 완료된 작업 (2026-03-21)

#### chatbot-go-kakao (커밋 b1f7f5a)

- `!이미지` 커맨드 파서 (`CommandAskImage`, `CommandAskImageTip`)
- pending image store (30초 TTL, in-memory sync.Mutex)
- attachment JSON 파싱 (`Type "2"` + `url` 필드 이중 조건)
- 이미지 다운로드 헬퍼 (`downloadImage` -- HTTP GET, 20MB 상한)
- `HandleIncoming` 이미지 메시지 인터셉트
- 테스트: `extractImageURL` 테이블 드리븐, `pendingImageStore` TTL/overwrite 등
- 메시지 템플릿: `bot.image.usage/waiting/download_failed/download_success`
- `app.go` 메시지 require 등록

#### Iris (커밋 6cf2048, 3f83de8)

- `WebhookRouter.kt`: `!이미지` 프리픽스 -> chatbotgo, `resolveImageRoute(Type "2")` -> chatbotgo
- `H2cDispatcher.kt`: 텍스트 라우팅 실패 시 `resolveImageRoute` fallback
- `ObserverHelper.kt`: 이미지 메시지(Type "2") 라우팅 허용, **attachment 복호화** 추가
- 테스트: `!이미지` 라우팅, `resolveImageRoute` 케이스

#### CDN 다운로드 검증 결과

- 카카오 CDN (`talk.kakaocdn.net`) HTTP GET 다운로드 **성공 확인**
- URL에 `credential`, `expires`, `signature` 파라미터 포함 (시간 제한 있음)
- 테스트 이미지: 124,896 bytes, image/png

### 아키텍처

```
!이미지 + 텍스트만  -->  pending 저장 + "이미지를 보내주세요" 응답
이미지 수신 (30초내)  -->  이미지 다운로드 --> promptComposer (기존 공유) --> Gemini 3.1 Pro --> 응답
텍스트 전용 (!질문)   -->  promptComposer --> CLIProxy (기존 경로, 변경 없음)
```

### 파일 변경 요약

| 파일 | 변경 내용 |
|------|-----------|
| `internal/config/config.go` | `GeminiVisionModel` 필드 추가 |
| `internal/config/load_sections.go` | `GEMINI_VISION_MODEL` env 로드 |
| `internal/gemini/client.go` | `visionModel` 필드, `CompleteWithImage` 메서드 |
| `internal/bot/service.go` | `imageGenerator` 인터페이스, `imageGen` 필드, `NewService` 파라미터 |
| `internal/bot/image_handler.go` | TODO 교체 -> Gemini 호출 + 응답 파이프라인 |
| `internal/app/app.go` | Gemini 클라이언트 DI, `bot.NewService` 호출 수정 |
| docker-compose 환경변수 | `GEMINI_VISION_MODEL` 추가 |

### 주의사항

- genai Go SDK 공식 문서 참고 필수 (Context7: `/googleapis/go-genai`)
- `InlineData`만 사용 (HTTP URL 직접 전달 불가, `FileData`는 GCS URI 전용)
- 카카오 CDN URL에 `expires` 파라미터 있음 -> 다운로드는 pending 30초 내 즉시 수행 (현재 구현 OK)
- `cliproxy.Message` -> `genai.Content` 변환 시 role 매핑: "system" -> SystemInstruction, "user" -> "user", "assistant" -> "model"
- promptComposer 출력 공유: 동일한 system prompt, session, memory context 사용
- 기존 CLIProxy 경로 변경 없음

---

## 2-6. Gemini GenerateContent Retry Design (Spec)

### Problem

`google.golang.org/genai` SDK v1.50.0의 `GenerateContent` 호출에 내장 재시도가 없다.
업로드(`maxRetryCount = 3`)에만 재시도가 구현되어 있고, `sendRequest` -> `doRequest` 경로는 단일 시도 후 에러를 반환한다.

프로덕션에서 Gemini Vision API가 504 DEADLINE_EXCEEDED를 반환하며 사용자에게 "답변을 생성하지 못했습니다" 에러가 노출되었다.

```
ERR generation_failed error="gemini vision generate: generate gemini content:
    Error 504, Message: Deadline expired before operation could complete.,
    Status: DEADLINE_EXCEEDED" generation_timeout=1m30s
```

### Scope

#### In Scope

- `GenerateContent` 호출의 transient error 재시도
- Exponential backoff with jitter
- Context deadline 잔여시간 기반 재시도 스킵
- 재시도 로그 (`slog.Warn`)

#### Out of Scope

- `EmbedContent` 재시도: 비동기 큐 소비자에서 DLQ 기반 메시지 단위 재시도가 이미 존재
- HTTP timeout 조정: 별도 이슈
- 서버 측 timeout (`x-server-timeout`) 제어: SDK가 미지원

### Design

#### Retrying Decorator

`modelAPI` 인터페이스를 감싸는 `retryingModelAPI` 구조체를 도입한다.

```go
type retryingModelAPI struct {
    inner  modelAPI
    logger *slog.Logger
}
```

- `GenerateContent`: 재시도 로직 적용
- `EmbedContent`: 패스스루 (inner 직접 위임)

#### Integration Point

`client.go`의 `newModelAPI` 함수에서 `genaiModelAdapter`를 `retryingModelAPI`로 감싼다.

```go
var newModelAPI = func(ctx context.Context, apiKey string, timeout time.Duration, logger *slog.Logger) (modelAPI, error) {
    // ... genai.NewClient ...
    return &retryingModelAPI{
        inner:  genaiModelAdapter{client: client},
        logger: logger,
    }, nil
}
```

#### Logging

재시도 발생 시 `slog.Warn`으로 기록한다.

```
WRN gemini_retry attempt=1 error="Error 504, ..." model=gemini-2.0-flash-001
```

### Files Changed

| File | Change |
|------|--------|
| `internal/gemini/retry.go` | 신규: `retryingModelAPI`, `isRetryable`, `retryDelay` |
| `internal/gemini/retry_test.go` | 신규: 재시도 동작 테스트 (성공/스킵/최대 초과/context 만료) |
| `internal/gemini/client.go` | `newModelAPI` 시그니처에 `logger` 추가, 데코레이터 적용 |
| `internal/gemini/client_test.go` | 기존 테스트 호환성 확인 (mock이 `modelAPI` 직접 구현) |

### Testing Strategy

Table-driven 테스트로 다음 시나리오를 커버한다:

1. **첫 시도 성공**: 재시도 없이 즉시 반환
2. **Retryable error 후 성공**: 1회 실패 -> 재시도 성공
3. **Non-retryable error**: 재시도 없이 즉시 반환
4. **Max retries 초과**: 3회 모두 실패 -> 마지막 에러 반환
5. **Context cancelled**: 재시도 전 context 취소 -> 원래 에러 반환
6. **EmbedContent 패스스루**: 재시도 없이 inner 직접 위임 확인

---

## 2-7. ImageGenerator Interface Symmetry Refactoring (Spec)

### Problem

`generator`와 `ImageGenerator` 인터페이스 시그니처가 비대칭:

```go
// generator -- request struct 사용
type generator interface {
    Complete(ctx context.Context, req cliproxy.CompletionRequest) (string, error)
}

// ImageGenerator -- 개별 파라미터 나열
type ImageGenerator interface {
    CompleteWithImage(ctx context.Context, messages []cliproxy.Message, imageData []byte, mimeType string) (string, error)
}
```

### Goal

`ImageGenerator`에 request struct를 도입하여 `generator`와 동일한 패턴으로 통일.
Provider 교체나 `cliproxy.Message` 의존 제거는 범위 밖.

### Design

#### Request struct (`cliproxy/client.go`)

```go
type ImageCompletionRequest struct {
    Messages  []Message
    ImageData []byte
    MIMEType  string
}
```

`CompletionRequest`와 나란히 `cliproxy` 패키지에 배치.
초기 설계에서는 consumer 측(bot)에 두려 했으나,
`bot` -> `admin` -> `memory` -> `gemini` 전이 경로로 인해
`gemini`가 `bot`을 import하면 cycle 발생. 두 패키지 모두 이미 `cliproxy`를 import하므로
import 그래프 변경 없이 해결.

#### Interface change (`bot/service.go`)

```go
type ImageGenerator interface {
    CompleteWithImage(ctx context.Context, req cliproxy.ImageCompletionRequest) (string, error)
}
```

#### Import graph

```
Before: gemini -> cliproxy <- bot
After:  gemini -> cliproxy <- bot  (변경 없음)
```

### Affected files

| File | Change |
|------|--------|
| `internal/cliproxy/client.go` | `ImageCompletionRequest` struct 추가 |
| `internal/bot/service.go` | interface 시그니처 변경 |
| `internal/bot/image_handler.go` | 호출부 struct literal 전환 |
| `internal/gemini/vision.go` | 메서드 시그니처 + 필드 참조 |
| `internal/bot/image_handler_test.go` | stub 시그니처 + 호출부 |
| `internal/gemini/vision_test.go` | 호출부 struct literal 전환 |

### Out of scope

- `cliproxy.Message` 의존 제거 (option C)
- Provider 교체 대비 추상화 (option A)
- `generator` + `ImageGenerator` 인터페이스 합치기

---

# Part 3: 실험별 결론

---

## 1. 이미지 스레드 매칭

무엇을 확인했나:

- 스레드 방에서 `!이미지` 후 사진을 보냈을 때 응답이 사라지는 문제를 재현했다.
- 문제의 핵심은 명령 시점의 thread 정보와 후속 이미지 시점의 thread 정보가 다를 수 있다는 점이었다.

무엇이 결론인가:

- `pendingImageKey`에 thread 값을 직접 넣으면 Store 시점과 Take 시점의 키가 어긋날 수 있다.
- "관측된 incoming thread 의미"와 "reply target을 만들기 위한 편의값"을 섞으면 안 된다.

지금 남은 리스크:

- room type, client version, edge case 전반으로 일반화됐다고 보긴 아직 이르다.
- 따라서 postmortem은 incident 당시 상황과 현재 저장소 메모를 분리해서 읽어야 한다.

## 2. Kakao markdown 텍스트

무엇을 확인했나:

- `**강조**` 문자열만 보내는 것으로는 충분하지 않았다.
- 실제로는 `attachment.markdown=true`가 붙는 전송 경로가 필요했다.

무엇이 결론인가:

- 현재 확인된 성공 경로는 `Iris /reply/text-share`다.
- 기존 `/reply`는 markdown용 경로가 아니다.
- `** 안녕 **`처럼 별표 안쪽 공백이 있는 문법은 실험을 헷갈리게 만들었다.

지금 남은 리스크:

- `text-share`는 text only다.
- thread metadata를 지원하지 않는다.
- DB상 성공과 실제 self-message UI 렌더 성공은 아직 완전히 같은 말이 아니다.

## 3. `thread + markdown` 런타임

무엇을 확인했나:

- 일반 markdown text-share는 성공했다.
- `thread + markdown`도 내부 send path, `ChatSendingLog`, OAuth/TalkX 진입 같은 중간 단계는 상당 부분 내려갔다.

무엇이 결론인가:

- root privileged `app_process` 경로는 WebView 제한 때문에 최종 send가 막힌다.
- app UID(`10087`)로 직접 돌리는 실험은 Kakao 로그인 저장소를 다시 써버릴 위험이 크다.
- 즉 내부 구조는 많이 밝혀졌지만, 지금 바로 운영 경로로 채택할 단계는 아니다.

지금 남은 리스크:

- live account 보호가 최우선이다.
- 다음 세션도 root runtime 기준 재현만 제한적으로 보는 편이 안전하다.

---

# Part 4: 현재 저장소 반영 흔적

아래 항목은 이번 정리 과정에서 코드 심볼로 직접 확인한 내용입니다.

- `internal/config/config.go`
  - `GeminiVisionModel` 필드 존재
- `internal/cliproxy/client.go`
  - `ImageCompletionRequest` 구조체 존재
- `internal/bot/service.go`
  - `ImageGenerator` 인터페이스 존재
- `internal/bot/image_handler.go`
  - `CompleteWithImage(...)` 호출 연결 존재
- `internal/gemini/vision.go`
  - 이미지 멀티모달 호출 진입점 존재
- `internal/gemini/retry.go`
  - `retryingModelAPI`, `isRetryable`, retry 로직 존재
- `internal/bot/pending_image.go`
  - 현재 pending image key 로직 존재

주의:

- 일부 설계 문서는 현재 코드보다 더 옛 상태를 설명할 수 있다.
- 예를 들어 retry 설계 문서는 `GenerateContent` 중심 설명인데, 현재 `internal/gemini/retry.go`에는 `EmbedContent` 재시도도 같이 들어 있다.
- 따라서 실행 기준 판단은 조사 문서 + 현재 코드 둘 다 보고 하는 편이 안전하다.

---

# Part 5: 배경 설계 문서를 읽는 방법

이번에 같이 묶은 plan/spec 문서는 대부분 "실험 결과"가 아니라 "구현 방향" 문서입니다.
따라서 아래처럼 읽는 편이 맞습니다.

- `image-thread-recovery`: 관측 thread 메타데이터를 끝까지 보존하려는 복구 방향
- `bot-image-pipeline-simplify`: 이미지 처리 흐름을 더 단순하게 만드는 정리 계획
- `image-gemini-integration`: `!이미지` 기능을 Gemini vision에 연결하는 설계
- `gemini-retry`: Gemini 일시 장애를 자동 재시도로 흡수하는 설계
- `image-generator-interface-symmetry-design`: 이미지 생성 인터페이스를 일반 생성 인터페이스와 맞추는 설계

---

# Part 6: 다음 세션 권장 읽기 순서

짧게 따라가려면 이 통합 문서 하나로 충분합니다.

원본을 별도로 읽어야 하는 경우 아래 순서가 가장 효율적입니다.

1. `docs/archive/KAKAO_MARKDOWN_REPLY_GUIDE_20260323.md`
2. `docs/archive/INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md`
3. `docs/archive/INVESTIGATION_KAKAO_THREAD_MARKDOWN_RUNTIME_20260324.md`
4. `docs/archive/POSTMORTEM_IMAGE_THREAD_MISMATCH_20260321.md`
5. 필요한 경우에만 관련 plan/spec 재확인

---

# Part 7: 지금 기준 권장 방향

- markdown 텍스트는 `/reply`와 섞지 말고 `text-share` 전용 경로로만 취급
- 이미지 follow-up은 synthetic thread 보정보다 observed thread 의미를 우선
- `thread + markdown`는 운영 기능으로 간주하지 말고, 위험 실험으로 분리
- 다음 작업자는 plan/spec를 바로 실행 지침으로 쓰지 말고, 최신 조사 문서를 먼저 읽을 것
