# 메시지 수신과 중복 처리

Iris가 수신 성공을 받는 시점과 사용자가 답장을 받는 시점은 다르다.

## 하위 기능

- 웹훅 서명·메시지 ID 확인, 본문과 메타데이터의 원자적 수락, 재전송 중복 판정.
- 방·스레드·사용자·실행 종류별 순서와 처리권, 재기동 후 대기 작업 회수, 재시도와 수동 검토.

## 사용자 경로

Iris가 `POST /webhook/iris`로 HMAC v3 서명 본문과 `X-Iris-Message-Id`를 전송한다. `chatbotgo` 및 빈 route는 주 경로, `chatbotgo-observer`는 멘션·이미지 관찰 경로다. `kakao_feed`는 주 경로에서 별도 관측하며 명령으로 다시 실행하지 않는다. [등록](../../internal/app/app_iris_webhook.go) · [분기](../../internal/bot/iris_handler.go) · [피드](../../internal/bot/feed_handler.go).

## verify 스크립트로 구동

```bash
run=$(scripts/verify/chatbotgo-runtime.sh preference)
cat "$run/step-1/webhook.json" "$run/step-1/admission.txt" "$run/step-1/inbox.txt"
```

200 뒤 같은 ID의 inbox가 `completed|1|{}|`인지 확인한다. 첫 200만으로는 처리 성공을 알 수 없다.

## 함정

[WebhookInbox 모델](../../verification/tla/WebhookInbox/COVERAGE.md)은 두 메시지의 영속 수락과 응답을 검사한다. `shared-go/postgres v1.0.3`의 수락 순번을 기준으로 DB 시각이 역행해도 같은 파티션에 두 처리권이 겹치지 않는지 기본 설정에서 함께 검사한다. 위 구동 스크립트는 중복 재전송·프로세스 소실·시계 역행을 주입하지 않는다. 수동 검토 행은 임의 재생하지 않는다([운영 절차](../current/runbooks/webhook-inbox.md)).
