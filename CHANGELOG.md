# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **RichText 앞의 중복 Markdown 변환 퇴역:** `!변환`도 일반 답변처럼 수식만 먼저 변환하고 나머지 Markdown은 Iris에 전달합니다. 제목·목록·인용·표·코드 상자를 다시 쓰거나 강조 경계에 보이지 않는 문자를 삽입하고 취소선 결합 문자를 만들던 로컬 `RenderMarkdown`·`RenderKakao`를 제거했습니다. 수식과 코드·링크 목적지 보호는 유지합니다. 오픈채팅은 RichText, 일반채팅과 확인되지 않은 방은 고정한 `shared-go` 버전의 평문 렌더러를 사용합니다. 저장 스키마와 ID 규칙은 유지하며, 재생 가능한 기존 작업을 구버전으로 drain한 뒤 적용합니다. 전환·롤백 조건은 [webhook inbox runbook](docs/current/runbooks/webhook-inbox.md#markdown-renderer-retirement)에 명시했습니다. Fallback delta: none.

## r1.0.8 - 2026-11-26

- **KakaoTalk이 막는 확장자의 첨부 파일:** KakaoTalk은 `.py`·`.sh`·`.js` 파일 전송을 거부합니다. 그래서 Python·Bash·JavaScript 코드를 파일로 보낸 응답이 실패했습니다(2026-11-26 02:34Z 운영 실패는 `.py` 파일이었습니다). 테스트 오픈채팅방에서 스레드 안팎, 500 B와 24 KB, MIME `text/x-python`과 `text/plain`을 바꿔 가며 보냈습니다. 결과는 확장자로만 갈렸습니다. 거부 응답은 `onFailed(-999999)`입니다. ChatBotGo가 만드는 나머지 확장자(`.c`·`.cpp`·`.cs`·`.go`·`.java`·`.json`·`.md`·`.rs`·`.sql`·`.ts`·`.yaml`·`.html`·`.csv`·`.txt`)와 `.py.txt`는 전송됐습니다. 이제 전송할 때 세 확장자 뒤에 `.txt`를 붙이고(`main.py` → `main.py.txt`) 형식을 `text/plain`으로 보냅니다. 저장된 artifact와 요청 ID는 바꾸지 않습니다. Fallback delta: none.

## r1.0.7 - 2026-11-26

- **긴 답변 분할 전송:** Iris는 메시지 한 건을 16,000자(Unicode scalar)로 제한하고(`MAX_MESSAGE_CHARS`), 넘으면 `MessageTooLong`으로 거절합니다. ChatBotGo는 이 길이를 확인하지 않아서 그보다 긴 답변은 전달되지 못했습니다. 이제 답변과 첨부 파일 응답의 본문이 8,000자를 넘으면 줄 경계에서 나누어 차례로 보냅니다. 한 줄이 8,000자를 넘으면 그 줄은 글자 단위로 자릅니다. 코드 블록이 경계에 걸리면 앞 조각에서 닫고 다음 조각에서 같은 여는 줄로 다시 엽니다. Iris rich text 렌더링에서 표 구분자(`|` → ` | `)처럼 글자 수가 늘어나는 경우를 감안해 한도의 절반을 씁니다. 각 조각은 `answer-part`와 순번으로 만든 요청 ID를 쓰고, 앞 조각의 전달이 확인된 뒤에만 다음 조각을 보냅니다. 멘션은 첫 조각에만 붙습니다. 재시도하면 이미 나간 조각은 Iris가 중복으로 처리하고, 남은 조각만 나갑니다. 결과는 한 조각이라도 새로 나갔으면 fresh, 모두 중복이면 duplicate입니다. 8,000자 이하 답변은 지금처럼 한 건으로, 기존 요청 ID로 나갑니다. 전달 뒤 결과를 알 수 없게 된 조각이 있으면 그 뒤 조각은 보내지 않고, 응답은 지금과 같이 실패로 남습니다. 표나 spoiler가 경계에 걸리면 다음 조각에서는 원문 그대로 보입니다. 재시도 중에 분할 규칙이 바뀌면 같은 요청 ID가 다른 조각을 가리키므로, 분할 한도를 바꿀 때는 미전달 outbox가 없는지 먼저 확인합니다. Fallback delta: none.

## r1.0.6 - 2026-11-26

- **이미지 생성 거절 분류:** Responses 이미지 생성 스트림이 `response.failed`의 `response.error.code`로 `image_content_policy_violation`(또는 `moderation_blocked`)을 보내면 스트림 실패가 아니라 `ErrImageGenerationRefused`로 끝납니다. 사용자 입력 때문에 거절된 요청이 circuit breaker 실패로 세어지지 않고, 사용자에게는 거절 안내가 갑니다. 이미지 편집 스트림도 같은 두 code를 거절로 봅니다. 거절 code는 `image_generation_refused`·`image_edit_refused` 경고 로그에 남습니다(HTTP 400 거절의 `image_edit_moderation_blocked` 로그는 그대로이며 `code`가 더해집니다). 스트림 실패 설명에도 `response.error.code`가 들어갑니다. grounding 스트림의 텍스트 delta는 블록마다 `strings.Builder`로 모읍니다. Fallback delta: none.
- **첨부 파일 응답 실패 시 본문 전달:** 모델이 첨부 파일 응답을 고르면 파일을 먼저 보내고 본문은 파일 전송이 확인된 뒤에만 보냈습니다. 그래서 KakaoTalk이 파일 전송을 실패로 끝내면(2026-11-26 `ChatSendingLogRequest file send failed terminal=exception`) 사용자는 멘션만 받고 답을 받지 못했습니다. 이제 파일 전송이 실패해도 본문을 `artifact-summary` 요청 ID로 보냅니다. 응답 결과는 그대로 파일의 실패이므로 inbox 재시도와 dead 처리, 경고는 바뀌지 않습니다. 재시도에서 본문은 같은 요청 ID라 Iris가 중복으로 처리해 다시 나가지 않습니다. Fallback delta: none.
- **pre-push 셸 구문 검사 중복 제거:** 스택 pre-push hook은 저장소 gate를 부르기 전에 모든 `*.sh`에 ShellCheck를 돌리고, ShellCheck는 구문 오류를 error로 막습니다. 그래서 hook으로 push할 때 같은 파일을 다시 읽던 `bash -n` 순회를 gate에서 지웠습니다. hook 없이 gate를 직접 실행하면 셸 구문 검사는 돌지 않습니다. ShellCheck가 없는 GitHub CI의 `bash -n` 단계는 그대로 둡니다.
- **LLM 호출 SSE 통일:** 남아 있던 비스트리밍 생성 호출 두 곳을 SSE로 바꿨습니다. `/v1/images/edits`는 `stream=true`로 호출하고 `image_edit.completed` 이벤트의 이미지와 사용량을 씁니다. 완료 이벤트 없이 끝나면 `ErrIncompleteImageStream`, `error` 이벤트면 `ErrStreamFailed`입니다. 스트림 안의 `moderation_blocked` 오류는 HTTP 400과 같이 `ErrImageGenerationRefused`로, 10 MiB를 넘는 이벤트는 이전 본문 상한과 같이 `ErrResponseOutputTooLarge`로 끝나 circuit breaker 판정이 바뀌지 않습니다. `WEB_SEARCH_MODE=anthropic_messages` grounding은 `stream: true`로 보내고 `message_stop`까지 블록을 모으며, 사용량은 마지막 `message_delta.usage`로 정합니다. 이벤트 하나는 1 MiB, SSE 이벤트 틀(`event:`·`data:` 줄, ping)을 포함한 스트림 전체는 2 MiB로 제한합니다. 출력 2048 token을 token마다 delta로 받아도 이벤트 틀은 약 230 KB이므로, 이전 1 MiB 본문 상한보다 내용 여유가 줄지 않습니다. 사용량은 `message_delta`를 받은 뒤에만 보고된 값으로 기록하고, 그 전에 실패하면 미보고로 남깁니다. 두 경로 모두 2xx 응답이 `text/event-stream`이 아니면 `ErrMalformedProviderEnvelope`로 끝납니다. 이미지 편집은 `image_edit.completed`를 받은 뒤 스트림이 깨져도 사용량 영수증을 오류와 함께 돌려주고, 스트림 안의 거절도 HTTP 거절처럼 `code`·`moderation_stage`·`categories`를 로그에 남깁니다. `type` 없이 `error` 객체만 있는 프레임은 OpenAI 스트림 전체에서 형식 오류가 아니라 `ErrStreamFailed`이고, 이미지 편집에서는 `moderation_blocked`나 `image_content_policy_violation`이면 거절(`ErrImageGenerationRefused`)입니다. OpenAI Responses·이미지 생성 스트림과 두 경로의 SSE 프레임 해석은 shared-go `pkg/sse`로 옮겼고, 이벤트 크기·줄 수 상한과 `[DONE]`·종료 순서 규칙은 바뀌지 않습니다. shared-go v2 루트를 v2.26.0으로 올렸습니다. Fallback delta: none.
