# 요약 응답과 장문 질문 복원

**Decisions:** `DEC-20260902-chatbotgo-bot-tree-canonicalization` (governing), `DEC-20260719-chatbotgo-non-ask-duplicate-send-window` (constraint).

두 결정은 이 저장소의 `docs/decisions/records/`에서 모두 accepted/verified다.
다운로드 core는 image 패키지에 유지하고 비-ask outbox 확대는 이번 작업에 포함하지 않는다.

## Execution capsule

**Goal:** 요약 응답의 ID 충돌과 Kakao 장문 질문의 미리보기 처리를 수정하고 유사 응답 충돌을 조사한다.
**Context:** ChatBotGo `8d90be8e7` 기준, `fix/summary-delivery-chat-context-20260921`, `/home/kapu/work/chatbotgo-summary-20260921`에서 작업한다.
**Constraints:** 기존 SDK·HTTP 클라이언트·본문 제한 도구를 재사용한다. 후속 사용자 승인에 따라 리뷰·커밋·원격 main 푸시·kt032 ChatBotGo 배포를 수행한다. 신규 DB/schema·dependency 변경과 임의 운영 메시지 발송은 제외한다. 원문·첨부 경로·방/사용자 식별자를 증거에 저장하지 않는다.
**Evidence:** 2026-09-21 02:45:33 KST 질문은 webhook/query 3,999자, `sd=true`, Go 복원 코드 기준 CDN 원문 38,305자/48,945 bytes이며 원문 prefix와 선언 크기가 일치했다. 17:31~17:34 요약 최종 발송 4건은 conflict다.
**Success:** 요약 진행/결과/실패 안내가 충돌하지 않고, 장문 전체가 guard·모델 입력에 도달하며 조회·다운로드 검증 실패 시 미리보기로 생성하지 않는다.
**Output:** 소스·회귀 테스트·본문 없는 조사 기록, 전체 푸시 검증, 정확한 revision의 배포와 health/readiness 확인.

## 작업과 순서

### T01 요약 응답을 분리한다

소유자: ChatBotGo chatstats. 진행 안내에 별도 phase를 부여하고 결과·빈 결과·오류 안내와의 충돌을 실제 서비스 어댑터를 통해 검증한다. 최대 1,000건이라는 기존 계약을 유지하면서 커서 이후 첫 페이지를 버리지 않는다.

### T02 장문 질문을 복원한다

소유자: ChatBotGo 수신 경로. type=1의 장문 크기(UTF-16 3,999 units 이상)와 명령 prefix를 조회 후보로만 사용한다. 기존 signed room events API에서 정확한 room/user/source generation/raw ID/durable ID/chatLogID/text를 대조한 뒤 `sd=true` 첨부만 복원한다. 후보 길이는 첨부 존재의 증거가 아니다.

첨부의 절대 URL·임의 호스트·경로 이탈을 거절하고 고정 `https://dn-m.talk.kakao.com` 상대 `.txt` 경로만 사용한다. 기존 image 다운로드 core와 바이트 상한을 재사용한다. 한 번의 조회·한 번의 GET, 전체 15초, 256 KiB 상한, `longtext/plain`, 선언 크기 `s`와 실제 바이트 수의 일치, 유효 UTF-8 및 원문 prefix 일치를 요구한다. 신규 요청의 복원 실패는 일반 실패 안내와 종단 처리로 끝내며 잘린 입력으로 진행하지 않는다. 기존 staged answer가 있거나 outbox 조회가 불명확하면 기존 질문 복구 경로를 유지하고 새 안내로 덮어쓰지 않는다. 전체 본문에는 기존 prompt guard와 token preflight를 그대로 적용한다.

### T03 다른 기능의 유사 충돌을 조사한다

소유자: ChatBotGo 기능별 caller. `!누구` 다중 출력, 시뮬레이션 압축 안내, queue-full 이후 재처리, 그림·질문·세션·프로필의 응답 phase를 조사한다. 발견한 별도 기능 수정은 이번 조사 범위에 자동 포함하지 않는다.

## 수용 기준

### AC01 요약 결과와 cursor를 보존한다

진행 안내 후 성공·빈 결과·생성 실패 안내가 각각 도달한다. 결과 실패 시 cursor는 이동하지 않는다. 누적 1,000건 초과 시 과거 미요약 구간을 건너뛰지 않는다.

### AC02 장문 입력의 완전성과 출처를 검증한다

긴 질문의 마지막 문장도 모델에 전달된다. 잘못된 출처·경로·응답·UTF-8·prefix·크기·timeout은 모델 호출 전에 실패한다. 원문과 첨부 경로가 로그에 노출되지 않는다.

### AC03 조사 결과를 근거와 함께 남긴다

확인된 코드 경로와 운영에서 실제 관찰한 실패를 구분한다. 정적 가설만으로 다른 기능의 운영 장애를 단정하지 않는다.

## 검증

### V01 집중 회귀 테스트

`go test -race ./internal/bot ./internal/bot/chatstats ./internal/bot/longtext ./internal/bot/image ./internal/bot/irisreply -count=1`. 외부 서비스 대신 fake Iris/CDN 사용. 실제 첨부의 읽기 검증에서는 LLM/전송을 호출하지 않는다.

### V02 저장소 검사

`scripts/pre-commit-go-checks.sh`, 변경 패키지 lint, `scripts/build-go-binaries.sh`, 최종 diff. 통과 이후 관련 없는 검사를 확대하지 않는다.

## 인계

운영 반영은 후속 사용자 승인 범위다. 전체 푸시 gate를 통과한 3.0.1 revision의 amd64 이미지를 kapu에서 빌드하고 kt032에서 no-build helper로 반영한다. 기존 이미지와 runtime source를 롤백 기준으로 보존한다. 장문 원문 복원은 네트워크 또는 출처 검증 실패를 숨기지 않는다. 요약·다중 응답의 durable staging 확대는 이번 phase 충돌 수정과 구분해 조사에 남긴다.

## 실행 근거

T01/AC01: `internal/bot/summary_delivery_test.go`, `internal/bot/chatstats/summary_incremental_test.go`.
성공·빈 결과·생성 실패 안내 전달, 최종 전송 미확정 시 cursor 유지, 순차 페이지를 검사한다.

T02/AC02: `internal/bot/longtext/*_test.go`, `internal/bot/service_longtext_test.go`.
완전한 모델 입력과 session 저장, 출처/첨부 검증 실패, 기존 pending answer 보존을 검사한다.

T03/AC03: `docs/reviews/2026-09-21-summary-longtext.md`의 네 유사 충돌 경로와 운영 관측 구분.

V01/V02: 같은 조사 기록의 검증 절을 따른다. DEC delivery 상태를 이 계획의 작업 완료로
덮어쓰지 않으며, 미커밋 작업과 배포 여부를 분리해 인계한다.
