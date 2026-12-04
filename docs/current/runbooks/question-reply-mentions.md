# 질문 답변의 멘션과 전송 실패 진단

## 멘션 계약

`!질문`의 텍스트 답변은 `chatbot/src/bot/service/mention.rs`에서 canonical 사용자 ID와
닉네임을 조회하고, 렌더링된 답변 앞에 `@닉네임`과 빈 줄을 붙인다.
닉네임의 bidi 제어 문자는 제거하고 줄바꿈이 있는 닉네임은 기존 정책에 따라
멘션을 붙이지 않는다. 본문은 기존 답변 렌더러가 소유한다.

오픈채팅의 새 답변은 `type="richtext"`이며 Iris가 Markdown을 변환한 **최종 본문**에서
`@nickname`을 찾는다. 전송 직전에 선두 멘션의 ASCII Markdown 구두점을
이스케이프하고 metadata에는 원래 닉네임을 넣으므로, 변환 후에는 원문과 일치한다.
`at`은 문자 offset이 아니라 `@`의 1부터 시작하는 순번이고 `len`은 닉네임의
UTF-16 code unit 수다. 닉네임의 원래 역슬래시도 보존한다. API의 접수·handoff
상태만으로 카카오톡 최종 화면 표시를 보장하지는 않는다.

일반채팅과 방 유형 미확인 방은 RichText 서식을 표시하지 않으므로 `type="text"`로
보낸다. 이때는 멘션 줄을 원문으로 두고 본문만 평문으로 렌더링한다.

## 2026-09-06에 확인한 원인

기존 코드는 본문에 `@사용자\(운영\)`을 넣고, 전송 metadata에는 역변환한
`사용자(운영)`을 넣었다. Iris의 `mention_ordinals`는 원래 문자열을 찾지 못해
`MentionTargetNotFound`를 반환하고 `/reply`는 `400`으로 접수를 거절한다.

답변 생성과 `question_reply_outbox` staging은 이 검사 전에 완료된다. 따라서
LLM 생성 성공 로그와 저장된 답변이 있어도 사용자에게 전달되지 않을 수 있다.
당시 실패한 세 요청은 outbox가 `staged`인 채 inbox에서 6회 처리 후 `dead`가
됐고, Iris에는 해당 요청의 admission 기록이 없었다. 비교 대상으로 확인한
정상 응답은 같은 방의 다른 사용자의 요청이었다.

기존 단위 테스트는 봇 내부의 이스케이프와 역변환이 서로 맞는지만 확인했다.
실제 JSON 본문과 Iris의 멘션 검사까지 연결하지 않아 잘못된 계약도 통과했다.
또한 staged 전송 경로가 오류를 실패 metric과 bool로 축약하면서 일반 전송
경로의 `send_answer_failed` 로그를 거치지 않아, 운영 기록에 상세 원인이 없었다.

## 현재 구현과 확인 지점

- 멘션 접두사는 staging까지 닉네임 원문을 유지한다. 오픈채팅 RichText 전송만 선두 멘션을
  이스케이프하며 metadata와 최종 본문은 같은 닉네임을 쓴다.
- exact-reply outbox와 mention digest는 본문·형식·thread·`ClientRequestID`를 함께 고정한다.
  migration `0048` 이전 행은 `rich_text=false`로 평문 렌더링을 사용한다. 새 저장 요청은
  오픈채팅이면 `true`, 일반채팅·방 유형 미확인이면 `false`로 기록한다. 중복 staging이나
  재시작은 이 값을 재해석하지 않는다.
- `send_answer_failed`는 공통 전송 경로에서 한 번 기록하며 `client_request_id`,
  `delivery_outcome`, `http_status`, `iris_error_code`를 남긴다. HTTP 오류 본문과
  닉네임·질문·답변 본문은 기록하지 않는다. `http_status=0`은 HTTP 상태를 얻지
  못했다는 뜻이며, 성공을 뜻하지 않는다.
- `generation_succeeded`와 `reply_sent`를 구별한다. 후자가 없으면 봇 로그와
  outbox/inbox 상태, Iris admission 기록을 읽기 전용으로 대조한다.

수정은 새 질문의 잘못된 멘션을 방지한다. 기존 `dead` 요청을 자동으로 되살리거나
저장된 본문을 고치지 않는다. 운영 반영 전에 구 버전의 진행 중 작업이 없는지
확인한다. 저장된 답변의 재전송은 본문과 멘션을 포함한 기존 요청의 의미가
바뀔 수 있으므로 개별 admission 결과와 `ClientRequestID`를 확인한 뒤 별도로
승인받아야 한다. 기존 `outcome_unknown`·중복 방지·재시도 계약을 그대로 지킨다.

## 회귀 검증

- `chatbot/src/bot/irisreply/tests/reply.rs`의 `rich_markdown_escapes_only_the_leading_mention`,
  `literal_mention_keeps_non_ascii_names_intact`: 선두 멘션만 이스케이프하고 비ASCII 닉네임을 보존.
- `chatbot/src/bot/service/tests/handlers.rs`의 `only_the_first_answer_part_carries_the_mention`과
  `chatbot/src/bot/service/tests/replies.rs`의 `mention_reply_targets_sender_with_mention_identity`:
  멘션 대상과 분할 답변의 멘션 위치 확인.
- `chatbot/src/bot/service/tests/replies.rs`의 `failed_part_stops_delivery_and_counts_one_failure`:
  실패가 성공으로 바뀌지 않고 `send_answer_failed`를 한 번 기록하는지 확인.
- 기존 Rust `markdown_mentions_require_literal_nickname_in_wire_data`는 구형 Markdown
  계약을 계속 검증한다. 새 RichText 경로는 SDK의 실제 요청을 Rust 렌더러와
  `prepare_mentions_payload_with_text_ping`에 연결하여 특수문자·이모지 닉네임의 최종
  본문 및 UTF-16 `len` 일치를 별도로 확인했다.

Fallback delta: none.
