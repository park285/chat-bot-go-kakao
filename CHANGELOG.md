# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **관찰 이미지 저장의 writer 점유:** 관찰 이미지를 저장할 때마다 같은 쓰기 transaction에서 `trim_observed_sources.sql`이 살아 있는 행을 모두 훑어 상한(10,000개)을 넘은 행을 찾았습니다. 살아 있는 행이 상한에 이르면 저장 1건마다 이 정리가 writer를 약 7.3ms 점유했습니다. 이제 만료 index로 살아 있는 행을 센 뒤 넘친 개수만큼만 `observed_image_context_age`를 오래된 순으로 읽어 지우므로, 같은 조건에서 약 0.66ms입니다. 운영(2026-12-01) 규모인 살아 있는 행 297개에서는 약 0.28ms에서 0.10ms로 줄었습니다. 같은 시각에 저장된 행은 이전처럼 key가 작은 행부터 지우고, 만료된 행은 상한 계산에 넣지 않습니다. 두 동작을 확인하는 시험을 더했습니다. Fallback delta: none.
- **세션 문맥의 ordinal 조회:** `read_append_window.sql`·`trim_segments.sql`·`verify_compaction_prefix.sql`은 `recent`·`segments` 항목의 처음과 끝 `ordinal`을 찾을 때 `ordinal IS NOT NULL` 조건이 없어 부분 index `session_context_item_order`를 쓰지 못하고 세션의 항목을 모두 읽어 정렬했습니다. 두 part의 `ordinal`은 CHECK 제약으로 항상 값이 있으므로 조건을 더해도 결과는 같고, 이제 index에서 바로 찾습니다. 세션당 항목이 300개(`recent` 비상 상한 400)일 때 대화 반영 창 조회는 1회 약 320µs에서 167µs로, 압축 확인 조회는 약 281µs에서 108µs로, segment 자르기는 약 475µs에서 318µs로 줄었습니다. 운영(2026-12-01) 세션은 `recent` 항목이 최대 6개인데, 이 규모에서는 대화 반영 창 조회가 약 143µs에서 154µs로 오히려 11µs가량 느려지고 나머지 두 쿼리는 측정 오차 안입니다. 세션이 길어질 때 세션 항목 전체를 정렬하던 비용을 없애기 위한 변경입니다. 세 쿼리가 이 index를 쓰는지 확인하는 계획 시험을 더했습니다. Fallback delta: none.
- **PGO 끄기:** `bot` 운영 build가 `cmd/bot/default.pgo`를 요구하던 것을 없애고, hololive 운영 build와 같이 `-pgo=off`로 빌드합니다. 그 profile은 2026-06-12에 `parse.test` 벤치마크를 2.5초 돌려 만든 것이라 운영 workload를 대표하지 않았습니다. 운영 r1.0.19에서 600초 동안 받은 CPU profile은 webhook 10건만 처리한 거의 유휴 구간이었고(CPU 0.077%, LLM 요청 0건) PGO의 성능 이득이 측정되지 않았습니다. `default.pgo`와 metadata, `scripts/build-go-binaries.sh`의 `GO_PGO_FILE`·PGO 필수 검사, Dockerfile의 `-pgo=` 검사를 지웠습니다. arm64 `bot` binary는 이전 profile로 빌드할 때보다 65,246 bytes 작아집니다. 다음 release build부터 적용됩니다. Fallback delta: none.

## r1.0.19 - 2026-11-30

- **CI 수동 실행 전용:** `ci`의 `fast-gate`를 `main` 대상 PR에서 실행하지 않고 `workflow_dispatch`에서만 실행합니다. `main` ruleset의 required check도 없앴습니다. 병합 전 검증은 로컬 pre-push가 맡습니다.

- **의존성 갱신:** 간접 의존성 `gorilla/websocket`을 v1.5.3의 GO-2026-6278(WebSocket mask key를 약한 난수로 만듦)이 고쳐진 커밋 `v1.5.4-0.20240701034025-d67f41855da4`로 고정했습니다. 정식 수정 tag는 아직 없고, `google.golang.org/genai`를 거쳐 들어오며 코드가 취약 함수를 호출하지는 않습니다. Fallback delta: none.

## r1.0.18 - 2026-11-29

- **`!요약` 최신 대화 우선:** 이전 요약 이후 새 메시지가 1,000건을 넘으면 cursor 바로 뒤의 오래된 1,000건을 요약했습니다. Iris `/query/recent-messages`는 `afterId`를 주면 오래된 순으로 반환하기 때문입니다. 이제 `afterId` 없이 최신 1,000건을 한 번 조회하고 cursor 이후 메시지만 남기므로, 항상 가장 최근 대화를 요약합니다. 그보다 오래된 미요약 메시지는 건너뜁니다. 소스 DB가 재생성되어 최신 메시지 ID가 cursor보다 작으면 같은 조회 결과로 cursor를 다시 맞추며, 이를 위한 추가 조회는 없어졌습니다.
- **Valkey 9.2.1 시험 이미지:** pre-push gate와 verify 드라이버가 쓰는 Valkey 이미지를 `valkey:9.2.1-alpine3.24`(`3ad5a213…`)로 올렸습니다. 운영 ChatBotGo는 hololive-seoul의 플랫폼 Valkey `valkey-ha-chatbotgo`(`100.100.1.8:16380`)에 접속하며, 이 저장소의 Valkey 배포는 없습니다. 그 컨테이너는 2026-11-29에 같은 9.2.1 image로 교체했습니다.

## r1.0.17 - 2026-11-29

- **세션 삭제의 outbox 검색:** 세션 삭제 확정은 쓰기 transaction 안에서 `question_reply_outbox`를 `active_session_id`로 찾는데, 이 열에 index가 없어 보존 중인 답변 전체를 훑었습니다. `0002_question_reply_outbox_active_session.sql`이 세션이 있는 행만 담는 partial index를 만들고, `cancel_session_replies.sql`은 index 조건 `active_session_id <> ''`를 함께 적어 index로 검색합니다. 빈 세션 ID는 호출 전에 거절되므로 결과는 같습니다. 이 index를 쓰는지 확인하는 계획 시험을 더했습니다. 마이그레이션은 bot 기동 때 적용되며, 기존 행 수에 비례하는 index 생성 시간이 한 번 듭니다. 적용 뒤에는 `0002`를 모르는 이전 binary가 `database has migrations this binary does not know`로 기동을 거절하므로, 이전 release로 되돌리려면 적용 전 상태 파일을 함께 되돌리거나 검증된 새 revision으로 forward-fix합니다. Fallback delta: none.
- **답변 outbox 정리의 writer 점유 상한:** `prune_replies_before.sql`은 만료된 진행 중 답변과 종료 답변을 모두 모은 뒤 정렬하고 batch만큼 지웠습니다. 쓰기 transaction 안의 정렬 비용이 만료 backlog에 비례했고, 통계상 종료 답변 대부분이 만료되면 planner가 종료 retention index 대신 표 전체 SCAN을 골랐습니다. 이제 두 상태를 각자의 retention index 순서로 읽으면서 처리 중인 inbox에 묶인 답변을 건너뛰고 batch만큼만 모아 합치므로, 정렬 입력이 batch의 두 배를 넘지 않습니다. 지우는 행과 순서는 같고, 처리 중인 inbox에 묶인 오래된 답변이 batch를 차지해 다른 만료 답변의 정리를 막지 않습니다. 만료 답변이 대부분인 경우의 계획 시험과 두 상태에 걸친 정리 순서 시험을 더했습니다. Fallback delta: none.
- **적체 중 inbox claim 계획 고정:** `shared-go/sqlite`를 v1.0.3(`8839a27`)으로 올렸습니다. v1.0.2의 통계를 pending 행이 없을 때 만들면 `claim_candidates.sql`과 `inbox_ready_snapshot.sql`이 head마다 `idx_iris_webhook_inbox_pending_age`를 다시 훑는 계획을 골랐습니다. 운영 통계를 옮긴 fixture에서 pending 5,000건(ordering key 300개)의 claim 후보 조회가 5.6초 걸렸고, 이 조회는 writer transaction 안에서 실행되어 그동안 다른 쓰기가 멈춥니다. 운영 r1.0.16의 통계도 같은 계획을 골랐으며 배포 시점의 pending은 0건이었습니다. v1.0.3은 두 쿼리가 head마다 rowid로 찾도록 조인 순서와 접근 경로를 고정해 같은 조건에서 1.6ms입니다. 결과 행과 순서는 같습니다. Fallback delta: none.
