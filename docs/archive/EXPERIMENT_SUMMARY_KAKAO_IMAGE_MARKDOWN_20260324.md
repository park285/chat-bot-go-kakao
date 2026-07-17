# 최근 이미지/카카오 Markdown 실험 정리

- 작성일: 2026-03-24
- 기준 브랜치: `feat/memory-improvements`
- 브랜치 상태: `main`과 같은 커밋(`a998ad4`) 위에 있고, 최근 조사 문서 3개는 아직 작업트리에만 존재
- 목적: 최근 테스트성 문서와 실험 내용을 한 번에 훑고, 다음 세션에서 무엇을 믿고 무엇을 조심해야 하는지 빠르게 파악하기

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

## 실험별 결론

### 1. 이미지 스레드 매칭

무엇을 확인했나:

- 스레드 방에서 `!이미지` 후 사진을 보냈을 때 응답이 사라지는 문제를 재현했다.
- 문제의 핵심은 명령 시점의 thread 정보와 후속 이미지 시점의 thread 정보가 다를 수 있다는 점이었다.

무엇이 결론인가:

- `pendingImageKey`에 thread 값을 직접 넣으면 Store 시점과 Take 시점의 키가 어긋날 수 있다.
- "관측된 incoming thread 의미"와 "reply target을 만들기 위한 편의값"을 섞으면 안 된다.

지금 남은 리스크:

- room type, client version, edge case 전반으로 일반화됐다고 보긴 아직 이르다.
- 따라서 postmortem은 incident 당시 상황과 현재 저장소 메모를 분리해서 읽어야 한다.

### 2. Kakao markdown 텍스트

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

### 3. `thread + markdown` 런타임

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

## 배경 설계 문서를 읽는 방법

이번에 같이 묶은 plan/spec 문서는 대부분 "실험 결과"가 아니라 "구현 방향" 문서입니다.
따라서 아래처럼 읽는 편이 맞습니다.

- `image-thread-recovery`: 관측 thread 메타데이터를 끝까지 보존하려는 복구 방향
- `bot-image-pipeline-simplify`: 이미지 처리 흐름을 더 단순하게 만드는 정리 계획
- `image-gemini-integration`: `!이미지` 기능을 Gemini vision에 연결하는 설계
- `gemini-retry`: Gemini 일시 장애를 자동 재시도로 흡수하는 설계
- `image-generator-interface-symmetry-design`: 이미지 생성 인터페이스를 일반 생성 인터페이스와 맞추는 설계

## 현재 저장소에 이미 보이는 반영 흔적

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

## 다음 세션 권장 읽기 순서

짧게 따라가려면 아래 순서가 가장 효율적입니다.

1. `docs/archive/KAKAO_MARKDOWN_REPLY_GUIDE_20260323.md`
2. `docs/archive/INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md`
3. `docs/archive/INVESTIGATION_KAKAO_THREAD_MARKDOWN_RUNTIME_20260324.md`
4. `docs/archive/POSTMORTEM_IMAGE_THREAD_MISMATCH_20260321.md`
5. 필요한 경우에만 관련 plan/spec 재확인

## 지금 기준 권장 방향

- markdown 텍스트는 `/reply`와 섞지 말고 `text-share` 전용 경로로만 취급
- 이미지 follow-up은 synthetic thread 보정보다 observed thread 의미를 우선
- `thread + markdown`는 운영 기능으로 간주하지 말고, 위험 실험으로 분리
- 다음 작업자는 plan/spec를 바로 실행 지침으로 쓰지 말고, 최신 조사 문서를 먼저 읽을 것

## 압축 포함 목록

이번 정리와 함께 아래 파일들을 압축 대상으로 묶습니다.

- `docs/archive/EXPERIMENT_SUMMARY_KAKAO_IMAGE_MARKDOWN_20260324.md`
- `docs/archive/POSTMORTEM_IMAGE_THREAD_MISMATCH_20260321.md`
- `docs/archive/KAKAO_MARKDOWN_REPLY_GUIDE_20260323.md`
- `docs/archive/INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md`
- `docs/archive/INVESTIGATION_KAKAO_THREAD_MARKDOWN_RUNTIME_20260324.md`
- `docs/superpowers/plans/2026-03-21-image-thread-recovery.md`
- `docs/superpowers/plans/2026-03-21-bot-image-pipeline-simplify.md`
- `docs/superpowers/plans/2026-03-21-image-gemini-integration.md`
- `docs/superpowers/plans/2026-03-21-gemini-retry.md`
- `docs/superpowers/specs/2026-03-21-image-gemini-integration-design.md`
- `docs/superpowers/specs/2026-03-21-gemini-retry-design.md`
- `docs/superpowers/specs/2026-03-21-image-generator-interface-symmetry-design.md`
