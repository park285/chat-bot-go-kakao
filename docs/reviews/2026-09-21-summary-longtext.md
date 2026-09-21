# 요약 응답과 장문 질문 조사

## 수정한 문제

ChatBotGo `8d90be8e7`을 기준으로 조사했고, 작업 브랜치는
`fix/summary-delivery-chat-context-20260921`이다. 운영 source revision과 기준 revision은
조사 당시 일치했다. 이 문서는 본문·첨부 capability 경로·방/사용자 식별자를 보존하지 않는다.

2026-09-21 17:31:14, 17:34:00, 17:34:13, 17:34:30 KST에
`send_chat_summary_final_failed`와 `DeliveryConflict`가 기록됐다.
`summary_handler.go`의 진행 안내와 결과가 모두 기본 `reply` phase를 사용했다.
9월 18일 `26e1f84e5`가 본문 hash를 ID에서 제거하고 phase를 도입하면서 요약 caller의
phase 구분이 누락됐다. `summary-progress`를 부여한 뒤 동일 ID의 다른 본문을 거절하는
테스트 전송기로 성공·빈 결과·생성 실패 안내가 모두 전달됨을 검증했다.

`summary_loader.go`는 afterId 조회가 1,000건으로 꽉 차면 그 페이지를 버리고 최신
1,000건을 조회했다. 이제 최초 미요약 페이지를 사용한다. cursor=10, 미요약 1,500건의
fixture에서 11~1010 이후 1011~1510으로 이어짐을 확인했다. 최근 7일·1,000건·건당
1,024자 제한은 별개인 기존 요약 계약으로 유지한다.

## 장문 원문 증거

2026-09-21 02:45:33 KST의 요청은 수신 로그에서 3,999자, command를 뺀 질문은
3,995자였다. input-token preflight는 10,189 tokens, 생성 성공은 02:45:53,
reply_sent는 02:45:54였다. 같은 메시지의 signed Iris query도 3,999자를 반환했다.

동일 source row의 room-event attachment에는 `sd=true`, `path`, `k`, `s=48945`가
있었다. 이는 장문을 별도 첨부로 두고 미리보기만 기본 text에 넣은 경우다.
외부 자료는 [node-kakao의 LongTextAttachment 정의](https://github.com/storycraft/node-kakao/blob/stable/src/chat/attachment/media.ts#L156)로 의미만 교차 확인했으며,
현행 계약은 실제 Iris/Kakao 관측과 저장소 코드를 근거로 판단했다.

수정한 `longtext.Resolver`를 실제 event metadata와 기존 CDN HTTP client에 연결해
읽기 전용으로 실행한 결과:

```text
status=200
candidate=true preview_runes=3999 full_runes=38305 full_bytes=48945
```

전체 본문은 미리보기 prefix와 일치하고 MIME은 `longtext/plain`, Content-Length와
첨부 s는 모두 48,945 bytes였다. 초기 jq raw-string 필터가 낸 38,308자/48,955 bytes는
wire 바이트 수가 아니므로 최종 근거에서 제외한다. 진단 helper는 삭제했으며 원문 파일을
만들거나 LLM 호출·메시지 발송을 하지 않았다.

장문 후보(type=1, UTF-16 3,999 units 이상)는 기존 signed 사용자별 events API로
정확한 row 하나를 조회한다. room/user/generation/raw/durable/chatLogID/text를 대조하고
sd=true인 경우에만 CDN으로 읽는다. 전체 15초, 256 KiB, 고정 HTTPS host, 정규 상대 txt
경로, redirect 금지, MIME·크기·UTF-8·prefix를 검사한다. 오류는 capability URL이나
본문을 포함하지 않는 분류로 반환하고 모델을 호출하지 않는다. 이미 저장된 답변이 있거나
그 조회가 불명확하면 기존 복구를 유지하며 새로운 실패 안내로 덮어쓰지 않는다.
신규 실패 안내는 사용자 스레드 답장 설정을 따른다. 복원한 본문은 기존
guard와 token preflight에 들어간다. 기존 `image.DownloadMediaWithClient`와
`WithDownloadByteLimit`를 사용하며 별도의 HTTP 다운로드 구현은 두지 않는다.
`DEC-20260902-chatbotgo-bot-tree-canonicalization`의 image 다운로드 소유권을 유지한다.
ASVS 1.5.2, 2.2.1/3, 13.2.4, 14.2.6, 16.5.1/3의
경계를 적용했다.

## 다른 기능의 유사 충돌

아래는 코드 경로로 확인한 미수정 문제다. 조회 가능한 최근 72시간 로그에서 이 항목들의
운영 실패는 확인하지 못했으며, 요약 4건과 같은 실제 운영 발생 건수로 세지 않는다.

| 기능·조건 | 충돌하는 발화 | 근거·영향 |
| --- | --- | --- |
| 일반 질문의 지연·실패 | 첫 progress → progress_extended 또는 생성 실패·blocked 안내 | `answer/progress/notifier.go:maybeSend`와 `service_runtime_common.go:SendReplyWithLog`가 기본 reply ID를 공유한다. 정상 최종 answer phase는 별개지만, 두 번째 진행/오류 안내가 거절될 수 있다. |
| `!누구` 다중 멘션 | 첫 대상 이력 → 두 번째 대상 이력 | `profile/who.go:HandleWhoCommand` 루프가 같은 meta로 SendReplyWithLog를 호출하고 ordinal을 주지 않는다. 첫 사람 이후 발송이 중단된다. |
| 시뮬레이션 자동 압축 실패 | compacting.wait → compacting.failed | `sim/compaction.go:maybeAutoCheckpointBeforeTurn`과 `sim_adapter.go:SendSimReply`의 기본 reply ID가 겹친다. 압축 성공 후 answer는 별개지만 압축 실패 안내가 거절될 수 있다. |
| 대기열 포화 후 동일 inbox 재처리 | queue_full → progress 또는 일반 실패 안내 | `queue_full_notice.go:notifyQueueFull`이 기본 reply ID를 점유한다. 재처리의 정상 answer는 별개지만 이후 일반 안내가 충돌한다. |

그림은 `draw-accepted`·이미지 ID·`draw-quota`를 구분하고, 질문 도움말은
`question-help-<part>`를, 답변 멘션은 `mention`을 사용한다. 세션·한강·일반 프로필
명령은 조사한 분기에서 단일 텍스트 발화를 사용했다. 따라서 모든 명령이 같은
진행/결과 충돌을 가진다고 일반화하지 않는다.

요약을 포함한 비질문 생성 경로에는 여전히 완성된 본문을 durable outbox에 저장하지
않는 경로가 있다. 최종 전송 미확정 후 재생성·자동 재전송을 추가하지 않았으며, 이 문제는
phase 분리와 별개다. `DEC-20260719-chatbotgo-non-ask-duplicate-send-window`의 기존
at-least-once 수용 범위를 유지하고 outbox 확대는 하지 않는다. 긴 답장 인용(type=26), 요약용 개별
로그 1,024자, 그림 후속 문맥 제한은 이번 type=1 질문 본문 복원과 다르다.

Fallback delta: none. 기존 source cursor 회귀 복구만 유지하며 새로운 대체 provider·
미리보기 fallback·자동 재시도를 도입하지 않았다.

## 검증과 인계

완료: 관련 5개 패키지(bot/chatstats/longtext/image/irisreply) 테스트 및 race 테스트,
pre-commit 검사와 변경 패키지 lint, 스택 retry 계약 검사.
요약 수정 전에는 성공·빈 결과·생성 실패 테스트가 모두 ID 충돌로 실패했고 수정 후 통과했다.
장문은 테스트 본문의 마지막 문장까지 모델 입력과 session 저장에 보존되며, 조회 실패·
미리보기만 반환·다른 본문은 모델 호출 0회다. 기존 pending answer가 있으면 실패 안내를
발송하지 않고 원래 본문과 복구 경로를 유지한다. URL 탈출·redirect·MIME·크기·UTF-8·
출처 mismatch·취소를 검사했다. 사전 검사에서 staged patch lint는 미스테이징 상태라
건너뛰었고 별도의 `golangci-lint run --new-from-rev=HEAD --whole-files`로 변경 패키지를 검사했다.
스택 retry 검사기의 ChatBotGo anchor 두 파일은 작업 트리와 meta-repo checkout에서
byte-identical임을 `cmp`로 확인한 뒤 `check-stack-retry-contract.sh`를 실행해 통과했다.

최종 `BUILD_OUTPUT_DIR=.tmp/build-verified bash scripts/build-go-binaries.sh`는 성공했다.
구조·현대 Go 문법·go fix·포맷 검사, session/simstate race 검사, 전체 lint(0 issues),
bot/db-migrate/healthcheck 세 바이너리 빌드가 완료됐다. 기존 구조 advisory와
crosscutting warning은 남아 있지만 차단 오류는 없다. 최종 diff 검사도 통과했다.

작업 종료 전 운영 ChatBotGo의 `/health`, `/ready`를 다시 확인해 둘 다 성공했다.
최초 인계 당시 운영 변경은 없었다. 후속 사용자 요청으로 리뷰·커밋·원격 main 푸시와
kt032 ChatBotGo 배포가 승인됐다. 재리뷰에서는 phase와 cursor, 출처 대조, 고정 CDN과
응답 제한, 기존 pending answer 보존 경로 및 회귀 테스트를 확인했다. 추가 차단 결함은
발견하지 못했다. 릴리스 규칙에 따라 VERSION을 3.0.1로 올린다. 전체 pre-push gate와
정확한 revision의 이미지·라이브 health/readiness 확인은 실제 실행 결과로 별도 보고한다.
작업 트리는 `/home/kapu/work/chatbotgo-summary-20260921`이며 기준 revision은
`8d90be8e76b777d347414113232bfd7f31bddbe5`다. DB/schema·dependency 변경은 없다.
