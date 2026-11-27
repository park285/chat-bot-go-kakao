# 개인 답장 위치와 페르소나

사용자별로 답장 위치와 질문에 적용할 말투를 저장한다.

## 하위 기능

스레드 답장 켜기/끄기, 페르소나 선택지 조회·변경, 알 수 없는 이름 거절.

## 사용자 경로

`!질문 쓰레드 켜기|끄기`에서 `스레드`, `인쓰레드`도 받는다. `!질문 페르소나`로 목록을 보고 `!질문 페르소나 미쿠`처럼 지정한다. [명령 및 별칭](../../internal/bot/parse/question.go) · [변경](../../internal/bot/service_question_status.go) · [페르소나](../../internal/bot/service_persona.go).

## 질문 프롬프트의 책임 경계

[기본 프롬프트](../../configs/prompts.ko.yml)의 `bot.structured.developer`에서 `[[developer_shared]]` 앞은 기본 카푸봇의 정체성과 문체 전용이다. 다른 페르소나는 이 부분만 [자신의 앵커](../../configs/personas.yml)로 교체한다. 호칭·높임·말투·유머·장식은 선택된 앵커가 소유하며, 각 페르소나 앵커는 한국어 말투·높임 기준과 현실·권한 경계를 함께 정의한다. `bot.final_output_rules`와 공유 Developer 지침에는 특정 페르소나의 문체를 넣지 않고 답변 내 어조 일관성·정확성·권한·보안·스키마와 요청 결과물의 형식 보존만 공통 적용한다. [Composer](../../internal/bot/promptcomposer/composer.go)의 공통 메시지와 캐시 경계는 그대로 유지된다.

## verify 스크립트로 구동

```bash
run=$(scripts/verify/chatbotgo-runtime.sh preference)
cat "$run/step-1/webhook.json" "$run/step-1/replies.jsonl" "$run/preferences.txt" "$run/exit-codes.txt"
```

초기 빈 DB에서 42가 끄기를 요청한다. 루트 전송 안내와 별도로 PostgreSQL에서 읽은 유일한 행 `42|f`가 필요하다. 페르소나 조회는 다음과 같다.

```bash
scripts/verify/chatbotgo-runtime.sh message '!질문 페르소나' '고를 수 있는 페르소나'
```

## 함정

스레드 끄기는 outbound 위치만 바꾼다. inbound 스레드의 세션 및 이미지 참조를 없애지 않는다. 이 실행은 카카오 클라이언트의 실제 표시를 보증하지 않는다.

검출력 확인(2026-11-18): 저장소 밖 사본에서만 `internal/storage/userprefs/queries/set_thread_replies_enabled.sql`의 `VALUES ($1, $2, …)`를 `VALUES ($1, NOT $2, …)`로 바꿔 봇을 다시 빌드했다. 같은 명령에서 정상 빌드와 변이 빌드 모두 HTTP 200, `completed|1|{}|`, 같은 루트 전송 안내를 냈다. 정상은 `42|f`로 종료 0, 변이는 `Expected preferences 42|f, observed 42|t`로 종료 1이었다. 양쪽 모두 `cleanup=0` 뒤 증거를 다시 읽었다. 이는 답장만 검사하면 놓칠 수 있는 저장 오류의 예이며 제품 결함 보고가 아니다.
