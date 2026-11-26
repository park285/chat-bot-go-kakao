# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **Gemini 4 Neon 전환과 검색 출처 복구:** Vertex `gemini-4-neon`이 운영 답변에 검색 출처(`groundingChunks`)를 주지 않던 원인은 developer 지시의 "manual citation markers" 금지 구절이었습니다. 그 구절만 지워 Neon도 공급자 grounding 출처를 표시합니다. 원시 URL·Markdown 출처 링크·검색 상태 문구·출처 목록 금지는 유지합니다. Vertex 기본 모델과 재배포 helper의 `CHATBOTGO_CHAT_MODEL` 기본값을 `gemini-4-argon`에서 `gemini-4-neon`으로 바꾸고 운영 모델도 Neon으로 전환합니다. Argon 단가 표는 과거 관측 비용 계산을 위해 남깁니다. Fallback delta: none.

## r1.0.9 - 2026-11-26

- **RichText 앞의 중복 Markdown 변환 퇴역:** `!변환`도 일반 답변처럼 수식만 먼저 변환하고 나머지 Markdown은 Iris에 전달합니다. 제목·목록·인용·표·코드 상자를 다시 쓰거나 강조 경계에 보이지 않는 문자를 삽입하고 취소선 결합 문자를 만들던 로컬 `RenderMarkdown`·`RenderKakao`를 제거했습니다. 수식과 코드·링크 목적지 보호는 유지합니다. 오픈채팅은 RichText, 일반채팅과 확인되지 않은 방은 `shared-go` v2.26.1의 평문 렌더러를 사용합니다. 이 버전은 강조·제목·코드 상자의 Unicode 장식 없이 원래 문자를 출력합니다. 저장 스키마와 ID 규칙은 유지하며, 재생 가능한 기존 작업을 구버전으로 drain한 뒤 적용합니다. 전환·롤백 조건은 [webhook inbox runbook](docs/current/runbooks/webhook-inbox.md#markdown-renderer-retirement)에 명시했습니다. Fallback delta: none.

## r1.0.8 - 2026-11-26

- **KakaoTalk이 막는 확장자의 첨부 파일:** KakaoTalk은 `.py`·`.sh`·`.js` 파일 전송을 거부합니다. 그래서 Python·Bash·JavaScript 코드를 파일로 보낸 응답이 실패했습니다(2026-11-26 02:34Z 운영 실패는 `.py` 파일이었습니다). 테스트 오픈채팅방에서 스레드 안팎, 500 B와 24 KB, MIME `text/x-python`과 `text/plain`을 바꿔 가며 보냈습니다. 결과는 확장자로만 갈렸습니다. 거부 응답은 `onFailed(-999999)`입니다. ChatBotGo가 만드는 나머지 확장자(`.c`·`.cpp`·`.cs`·`.go`·`.java`·`.json`·`.md`·`.rs`·`.sql`·`.ts`·`.yaml`·`.html`·`.csv`·`.txt`)와 `.py.txt`는 전송됐습니다. 이제 전송할 때 세 확장자 뒤에 `.txt`를 붙이고(`main.py` → `main.py.txt`) 형식을 `text/plain`으로 보냅니다. 저장된 artifact와 요청 ID는 바꾸지 않습니다. Fallback delta: none.

## r1.0.7 - 2026-11-26

- **긴 답변 분할 전송:** Iris는 메시지 한 건을 16,000자(Unicode scalar)로 제한하고(`MAX_MESSAGE_CHARS`), 넘으면 `MessageTooLong`으로 거절합니다. ChatBotGo는 이 길이를 확인하지 않아서 그보다 긴 답변은 전달되지 못했습니다. 이제 답변과 첨부 파일 응답의 본문이 8,000자를 넘으면 줄 경계에서 나누어 차례로 보냅니다. 한 줄이 8,000자를 넘으면 그 줄은 글자 단위로 자릅니다. 코드 블록이 경계에 걸리면 앞 조각에서 닫고 다음 조각에서 같은 여는 줄로 다시 엽니다. Iris rich text 렌더링에서 표 구분자(`|` → ` | `)처럼 글자 수가 늘어나는 경우를 감안해 한도의 절반을 씁니다. 각 조각은 `answer-part`와 순번으로 만든 요청 ID를 쓰고, 앞 조각의 전달이 확인된 뒤에만 다음 조각을 보냅니다. 멘션은 첫 조각에만 붙습니다. 재시도하면 이미 나간 조각은 Iris가 중복으로 처리하고, 남은 조각만 나갑니다. 결과는 한 조각이라도 새로 나갔으면 fresh, 모두 중복이면 duplicate입니다. 8,000자 이하 답변은 지금처럼 한 건으로, 기존 요청 ID로 나갑니다. 전달 뒤 결과를 알 수 없게 된 조각이 있으면 그 뒤 조각은 보내지 않고, 응답은 지금과 같이 실패로 남습니다. 표나 spoiler가 경계에 걸리면 다음 조각에서는 원문 그대로 보입니다. 재시도 중에 분할 규칙이 바뀌면 같은 요청 ID가 다른 조각을 가리키므로, 분할 한도를 바꿀 때는 미전달 outbox가 없는지 먼저 확인합니다. Fallback delta: none.
