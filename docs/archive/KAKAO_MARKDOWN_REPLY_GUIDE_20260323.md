# Kakao Markdown Reply Guide

> 개인정보 보호: 아래 room/user/thread/log 식별자는 합성 값이며, 같은 값의 참조 관계와 JSON 값 형식만 보존합니다.

- 작성일: 2026-03-23
- 대상: `chat-bot-go-kakao`, `iris-client-go`, `Iris`
- 목적: 봇 텍스트 응답에 Kakao markdown 강조를 붙이는 방법 정리

## 요약

카카오 markdown 강조는 기존 `Iris /reply` 경로로는 붙지 않습니다.
현재 확인된 동작 경로는 `Iris /reply/text-share`입니다.

즉 봇이 markdown 텍스트를 보내려면:

1. `**강조**` 같은 유효한 본문 문법을 만들고
2. 전송 경로를 `/reply`가 아니라 `/reply/text-share`로 태워야 합니다.

## 현재 확인된 사실

### 1. 기존 `/reply`는 markdown 경로가 아니다

기존 `/reply`는 `NotificationActionService` 기반 답장 경로입니다.
이 경로에서는 사람 메시지에서 보이던 `attachment.markdown=true`가 만들어지지 않았습니다.

### 2. `/reply/text-share`는 markdown attachment를 만든다

현재 Iris 실험 엔드포인트:

- `POST /reply/text-share`
- text only
- thread metadata 미지원

이 경로로 보낸 bot 메시지는 실제 DB에 다음 형태로 저장됐습니다.

- `_id=9000029`
  - message: `MD_VALID_20260323_194800 **고슴도치귀여워**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`
- `_id=9000028`
  - message: `**안녕!**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`
- `_id=9000023`
  - room: `9000020`
  - message: `**나 배고파**`
  - attachment: `{"callingPkg":"com.kakao.talk","markdown":true}`

즉 현재 기준으로는 bot row에 `markdown:true`를 안정적으로 남길 수 있습니다.

### 3. 본문 문법이 중요하다

다음처럼 보내야 합니다.

- `**안녕!**`
- `**고슴도치귀여워**`
- `**나 배고파**`

다음 형태는 테스트를 헷갈리게 만들었습니다.

- `** 안녕! **`
- `** 고슴도치귀여워 **`

별표 안쪽 공백이 있으면 기대한 강조 문법으로 보기 어렵습니다.

### 4. `f:true`는 핵심 조건이 아닐 가능성이 크다

사람 메시지 중에는 `attachment={"markdown":true}`만 있는 row도 있었습니다.
따라서 현재까지의 근거로는 핵심 조건을 `attachment.markdown=true`로 보는 편이 맞습니다.

## 적용 방법

### 권장 구조

- 기본 텍스트 답장: 기존 `/reply`
- markdown 텍스트 답장만: `/reply/text-share`

이렇게 분리하는 것이 가장 안전합니다.

### 실제 반영 순서

1. `iris-client-go`에 `/reply/text-share` 호출 추가
2. `chat-bot-go-kakao`에서 조건부로 text-share 사용
3. prompt에서 markdown 금지 규칙을 필요한 범위만 완화
4. 실패 시 기존 `/reply` fallback 유지

## 적용 조건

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

## 현재 제약

- `/reply/text-share`는 text only입니다.
- `threadId`, `threadScope`를 지원하지 않습니다.
- production 기본 경로로 바로 바꾸기보다 선택 적용이 안전합니다.

## 아직 남은 확인

DB 기준으로는 `markdown:true`가 정상 저장됩니다.
다만 self-message(`origin=WRITE`, `isMine=true`)가 실제 카카오 UI에서 항상 굵게 보이는지는
사용자 화면 기준 재확인이 더 필요합니다.

즉 현재 상태는:

- 전송 경로 재현: 확인됨
- DB attachment 재현: 확인됨
- production 배선: 미반영
- self-message UI 렌더 최종 확인: 추가 확인 필요

## 관련 문서

근거와 decompile 세부 내용은 아래 문서에 정리했습니다.

- `docs/archive/INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md`
- `docs/archive/INVESTIGATION_KAKAO_THREAD_MARKDOWN_RUNTIME_20260324.md`
