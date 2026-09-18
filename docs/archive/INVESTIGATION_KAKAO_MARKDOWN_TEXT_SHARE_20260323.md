# Investigation: Kakao Markdown Text Share Path

> 개인정보 보호: 아래 room/user/thread/log 식별자는 합성 값이며, 같은 값의 참조 관계와 JSON 값 형식만 보존합니다.

- 발생일: 2026-03-23
- 조사 범위: `chat-bot-go-kakao`, `iris-client-go`, `Iris`, Kakao APK decompile, live `/query` 검증
- 현재 상태: 원인 경로 확인, Iris 실험 엔드포인트 구현 완료, production bot 배선은 미반영

## 한 줄 결론

카카오 markdown 적용 여부는 단순히 `**` 문자를 보내는 문제가 아니었습니다.
기존 `Iris /reply` 경로는 markdown 메타데이터를 만들지 못했고,
실험용 `Iris /reply/text-share` 경로에서만 `attachment.markdown=true`를 안정적으로 만들 수 있었습니다.

다만 테스트 중 일부 문자열이 `** 고슴도치귀여워 **`처럼 문법상 애매한 형태여서,
"메타데이터가 맞는데도 렌더가 안 된다"와 "문법이 틀렸다"가 한동안 섞여 있었습니다.

## 최종 정리

### 1. 기존 `/reply` 경로는 markdown용 경로가 아니다

기존 텍스트 응답은 `NotificationActionService`의 `REPLY_MESSAGE`로 전송됩니다.
이 경로는 사람 메시지에서 보인 `attachment.markdown=true`를 만들지 못했습니다.

초기 실험 row 예시:

- `_id=9000034`, `_id=9000030`, `_id=9000012`
- `origin=WRITE`
- `attachment={"callingPkg":"com.kakao.talk"}` 또는 `{}`
- `markdown` 없음

### 2. Kakao share 경로는 `EXTRA_CHAT_ATTACHMENT.markdown`을 읽는다

decompile 결과 `ConnectionOsText` 경로가 `EXTRA_CHAT_ATTACHMENT` JSON을 읽고,
거기 있는 `markdown` 값을 실제 attachment JSON으로 복사하는 것을 확인했습니다.

핵심 근거:

- `ry0/C0637A.java`
  - `EXTRA_PACKAGE` -> `callingPkg`
  - `EXTRA_CHAT_ATTACHMENT.markdown` -> attachment `markdown`

즉 사람이 보낸 markdown 메시지와 같은 방향으로 가려면
`/reply`가 아니라 Kakao share intent 계열을 타야 했습니다.

### 3. 실제로는 `/reply/text-share` 경로에서만 markdown row가 안정적으로 생겼다

Iris 실험 경로:

- `RecentExcludeIntentFilterActivity`
- `EXTRA_PACKAGE=com.kakao.talk`
- `EXTRA_CHAT_ATTACHMENT={"markdown":true}`
- caller package override `com.kakao.talk`

이 조합으로 safe room `9000008`에 보낸 최신 검증 row:

- `_id=9000029`
  - message: `MD_VALID_20260323_194800 **고슴도치귀여워**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`
  - v.origin: `WRITE`
- `_id=9000028`
  - message: `**안녕!**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`
  - v.origin: `WRITE`

즉 "유효 문법 + markdown attachment"를 동시에 만족하는 bot row 생성까지는 성공했습니다.

### 4. `f:true`와 `callingPkg`는 핵심 조건이 아닐 가능성이 크다

사람 메시지 중에는 다음처럼 `markdown`만 있는 row도 있었습니다.

- `_id=9000016`
- `_id=9000006`
- attachment: `{"markdown":true}`
- `origin=MSG`

반대로 `callingPkg`만 맞춘 bot row는 렌더 후보가 아니었습니다.

따라서 현재까지의 근거로는:

- 핵심: `attachment.markdown=true`
- 비핵심일 가능성 큼: `f:true`, `callingPkg`

로 보는 편이 맞습니다.

## 조사 중 헷갈렸던 포인트

### 1. 잘못된 테스트 문자열

한동안 대표 성공 row로 본 `_id=9000002`의 본문은:

`NESTED_CHATMSG_TEST_20260323_181000 ** 고슴도치귀여워 **`

였습니다.

이건 별표 안쪽 공백 때문에 정상 굵게 문법으로 보기 어렵습니다.
즉 이 row는 `attachment.markdown=true` 검증에는 유효했지만,
실제 렌더 확인용 샘플로는 좋지 않았습니다.

### 2. `origin=MSG`와 `origin=WRITE` 차이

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

## 현재 저장소 상태

### Iris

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

### chat-bot-go-kakao / iris-client-go

정식 production 배선은 아직 없습니다.

현재 bot 응답은 여전히 `iris-client-go -> /reply` 경로를 기준으로 작성되어 있습니다.
즉 실제 서비스에 markdown 전송을 붙이려면 다음 배선이 추가로 필요합니다.

- `iris-client-go`에 `/reply/text-share` 호출 지원
- `chat-bot-go-kakao`에서 조건부로 text-share 사용
- 프롬프트의 markdown 금지 규칙 완화 여부 결정

## 남은 미확정 사항

### 1. self-message UI 렌더

DB와 decompile 기준으로는 거의 다 맞췄지만,
safe room에서 bot 자신이 보낸 `origin=WRITE` 메시지가 실제로 굵게 보이는지는
사용자 UI 재확인이 더 필요합니다.

### 2. production 적용 범위

현재는 실험 경로만 확인된 상태입니다.
production bot 전체에 켜기 전에 다음을 정해야 합니다.

- 어떤 응답만 markdown 허용할지
- thread reply와 같이 쓸지
- fallback을 `/reply`로 둘지

## 운영 메모

- `/query` 최대 응답 행 수는 `500`입니다.
- markdown row 검색은 단순 `LIKE`보다 최근 row를 가져와 attachment JSON을 후처리하는 편이 안정적이었습니다.
- `RecentExcludeIntentFilterActivity`는 자동 전송까지 갔고,
  `MemoChatConnectActivity`는 화면 진입은 되지만 자동 전송 경로로는 확인되지 않았습니다.

## 추천 후속 작업

1. safe room에서 `_id=9000028` 같은 유효 문법 row의 실제 UI 렌더를 다시 확인한다.
2. 렌더가 확인되면 `iris-client-go`와 `chat-bot-go-kakao`를 `/reply/text-share`로 배선한다.
3. 그 뒤에만 bot 프롬프트의 markdown 금지 규칙을 선택적으로 완화한다.
