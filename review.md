1. Executive Summary

현재 리비전은 전반적으로 중상 수준의 운영형 Go 서비스에 가깝습니다. 특히 이번 변경은 겉모양 정리보다 coordination 계약을 명시적으로 만들고, 메트릭 의미를 바로잡고, 검색 옵션을 value-based로 정리한 점이 좋습니다. internal/bot/pending_image*.go, internal/bot/user_lock*.go, internal/bot/service.go, internal/memory/store_search*.go에서 실제 의미 경계가 분명해졌고, 이 부분은 유지할 가치가 큽니다.

다만 이번 패킷을 “완전히 닫힌(closeout complete) 리비전”으로 승인하기에는 아직 이릅니다. 가장 큰 미해결 리스크는 기능 자체보다 배포 안전성과 증적 재현성입니다. 구체적으로는 pending-image의 혼합 버전 롤아웃이 여전히 비대칭이고, 이미지 quota 백엔드가 부팅/헬스/마이그레이션 관점에서 아직 production-safe 하지 않으며, closeout packet 자체가 dirty working tree 기반이라 독립 재현이 성립하지 않습니다.

중요한 전제도 하나 있습니다. 이 패킷은 전체 저장소가 아니라 부분 스냅샷입니다. 실제로 패킷 내부 source/에서 go test ./... -count=1를 재실행하면 모듈 루트가 없어 바로 실패합니다. 따라서 artifacts/test-results/verification-summary.md의 PASS 결과는 제공된 증거로는 볼 수 있지만, 이 패킷만으로 독립 검증된 결과로 보기는 어렵습니다. 이 점은 코드 품질보다 closeout 품질 문제에 가깝습니다.

2. Final Verdict
Idiomatic / ecosystem fit: 전반적으로 좋습니다. Go답게 sentinel error, 명시적 반환, 작은 계약 단위, database/sql 기반 원자적 quota reserve, Valkey compare-and-delete unlock이 잘 맞습니다.
AI-smell assessment: 낮음~중간입니다. 이번 변경은 단순 helper 분리보다 실제 의미 정리가 많습니다. 다만 internal/bot/sim_handler.go의 1298라인 핫스팟, 많은 nolint, 그리고 closeout 문서의 과한 자신감은 아직 정리 잔재가 남아 있습니다.
Maintainability assessment: 중상입니다. coordination 계층과 검색 경계는 좋아졌지만, simulation과 quota 초기화 경로는 여전히 변경 비용이 큽니다.
Operational reliability assessment: 현재는 보통 이하입니다. 코드 자체보다 배포/롤아웃/헬스 신호가 약합니다.
Test trustworthiness assessment: 중상입니다. 계약 테스트는 꽤 좋습니다. 다만 혼합 버전 배포, 헬스/준비 상태, closeout 재현성은 충분히 보호되지 않습니다.
3. What Is Actually Good
coordination failure를 더 이상 정상처럼 숨기지 않습니다.
ErrPendingImageCoordinationKey, ErrUserLockKeyUnavailable, ErrUserLockBackendUnavailable를 도입해 malformed metadata와 backend unavailable을 “pending 없음”과 분리한 것은 매우 좋습니다. 이건 실제 운영 사고에서 가장 값진 종류의 수정입니다. pending_image_contract_test.go, user_lock_memory_test.go, user_lock_valkey_test.go도 이 계약을 제대로 지키고 있습니다. 이 방향은 반드시 유지해야 합니다.
accepted 메트릭 의미를 lock admission 기준으로 되돌린 점이 좋습니다.
handleAskCommand, handleDrawImageCommand, handleSim* 경로에서 ObserveBotAskAccepted()를 락 획득 이후로 옮긴 것은 운영 지표 품질을 실질적으로 올립니다. already_processing으로 거절된 요청이 accepted로 잡히지 않게 된 점은 대시보드 해석에 직접 도움이 됩니다.
검색 옵션 value semantics 정리는 잘 됐습니다.
SearchOptions를 포인터 nil 문화에서 value-based로 고정한 것은 Go 코드답고, 내부 search pipeline의 계약을 깔끔하게 했습니다. internal/memory/store_search.go와 store_search_scoring.go는 지금 형태가 더 읽기 쉽고, 더 안전합니다. 이건 유지해야 합니다.
quota reserve 자체는 DB 수준에서 원자적으로 설계되어 있습니다.
PostgresQuotaRepo.Reserve()의 INSERT ... ON CONFLICT ... WHERE usage_count < $3 RETURNING는 동시성 하에서 괜찮은 선택입니다. quota_repo_postgres_test.go의 atomicity 테스트도 이 계약을 잘 검증합니다. 또한 날짜 경계를 서버 로컬 타임존이 아니라 KST로 고정한 점도 운영적으로 좋습니다.
simulation 파이프라인은 실제로 한 단계 좋아졌습니다.
simulationTurnState, simulationTurnResult, loadSimulationTurnState(), commitSimulationTurn()로 경계를 끊은 것은 cosmetic refactor가 아닙니다. runSimulationPipeline()가 이전보다 orchestration처럼 읽히고, rollback과 append 위치도 더 보입니다. 아직 더 나아갈 여지는 있지만, 이번 단계 개선은 실제입니다.
4. Core Problems
4.1 pending-image rollout이 여전히 혼합 버전 배포에 안전하지 않습니다
issue
pending-image는 현재 새 키 형식으로만 저장하고, 읽을 때만 새 키 + legacy 키를 함께 봅니다.
impact
rolling deploy / canary / blue-green에서 신버전 writer → 구버전 reader 조합이 깨질 수 있습니다.
failure mode
신버전 노드가 질문을 받아 pendingImageStoreKey()로 새 키에 저장한 뒤, 이미지 업로드 이벤트를 구버전 노드가 처리하면 legacy 키만 찾다가 miss 날 가능성이 큽니다. 결과적으로 사용자는 답을 못 받고 pending record는 TTL까지 남거나 유실됩니다.
supporting evidence
internal/bot/pending_image.go에서 pendingImageStoreKey()는 pendingImageNewLookupScopes()의 첫 번째 값만 사용합니다. 반면 pendingImageTakeScopes()는 pendingImageNewLookupScopes()와 pendingImageLegacyLookupScopes()를 합칩니다.
테스트도 TestValkeyPendingImageStore_ReadsLegacyPendingKeyDuringRollout는 legacy → new reader만 검증하고, TestHandleIncomingImage_CrossServicePendingWorks는 양쪽 다 신버전 store인 경우만 검증합니다. 혼합 버전 전체 행렬을 보호하지 않습니다.
remediation path
이건 “read fallback 추가” 수준으로 닫으면 안 됩니다. 원자적 multi-key claim/delete가 가능한 rollout alias 모델로 가거나, 그게 어렵다면 혼합 버전 라우팅 금지를 명시해야 합니다.
code-level change direction
internal/bot/pending_image.go에 pendingImageAliasKeys(meta) 같은 개념을 두고,
저장 시 migration window 동안 새 키와 legacy alias를 함께 관리하되
Take()는 한 키만 getdel하지 말고 모든 alias를 원자적으로 claim+delete해야 합니다.
In-memory는 mutex 안에서 전체 alias 삭제가 가능하고, Valkey는 Lua script로 GET + DEL all aliases를 한 번에 처리하는 쪽이 맞습니다.
4.2 이미지 quota 백엔드 계약이 아직 production-safe 하지 않습니다
issue
quota repo 생성자에서 startup DDL을 수행하고, 초기화 실패 시 앱은 계속 뜨지만 quota는 unavailable enforcer로 degrade 됩니다. 동시에 readiness는 quota 백엔드를 보지 않습니다.
impact
배포가 녹색으로 보이는데 실제 !그림은 죽어 있거나, 반대로 fail-open이면 quota가 사실상 무력화될 수 있습니다.
failure mode
IMAGE_QUOTA_DAILY > 0 상태에서 DB ping 또는 DDL 권한이 실패하면
openQuotaDB()는 nil 반환
혹은 NewPostgresQuotaRepo()가 CREATE TABLE IF NOT EXISTS image_quota_usage에서 실패
buildQuotaEnforcer()는 NewUnavailableQuotaEnforcer(...)로 대체
그런데 dependencyStatus()는 quota DB를 보지 않아 /ready는 정상처럼 보일 수 있습니다.
게다가 이 enforcer는 startup 시점에 고정되므로 DB가 나중에 살아나도 재시작 전까지 회복되지 않습니다.
supporting evidence
internal/bot/quota_repo_postgres.go의 NewPostgresQuotaRepo()는 생성자에서 DDL을 실행합니다.
internal/app/bot_builder_image.go의 buildQuotaEnforcer()는 실패 시 unavailable enforcer로 대체합니다.
internal/app/app.go의 dependencyStatus()는 Valkey, memory-service, iris만 체크하고 quota DB나 image dependency를 체크하지 않습니다.
remediation path
quota는 “설정 계약”만 고친 것으로 끝나면 안 됩니다. 초기화 정책, readiness 정책, migration 정책까지 하나의 운영 계약으로 묶어야 합니다.
code-level change direction
NewPostgresQuotaRepo()에서 DDL을 제거하고 MigrateQuota() 같은 명시적 migration 경로로 분리
buildQuotaEnforcer()를 (*bot.QuotaEnforcer, error) 형태로 바꾸고, IMAGE_QUOTA_DAILY > 0 && !IMAGE_QUOTA_FAIL_OPEN이면 startup 실패 또는 readiness degraded 처리
dependencyStatus()에 quota DB를 조건부 dependency로 추가
image generation dependency도 최소한 “configured but unavailable” 상태를 readiness/admin dependency에 반영
4.3 quota DB 관련 config가 실제 런타임 source of truth가 아닙니다
issue
config는 DATABASE_MAX_OPEN_CONNS, DATABASE_MAX_IDLE_CONNS, DATABASE_CONN_MAX_LIFETIME, DATABASE_CONN_MAX_IDLE_TIME를 정의하고 검증하지만, quota DB 오픈 경로는 이 값을 쓰지 않습니다.
impact
운영자가 설정했다고 믿는 DB pool 정책이 quota 경로에는 적용되지 않습니다. connection burst, idle 정책, lifetime 정책이 기본값에 맡겨집니다.
failure mode
memory store는 configureSQLDB()를 통해 pool을 조정하지만, quota DB는 sql.Open + PingContext만 합니다. 결과적으로 같은 DATABASE_URL을 쓰더라도 경로별 DB 동작이 달라질 수 있습니다.
supporting evidence
internal/config/load_sections.go, internal/config/validate.go에는 관련 값이 있습니다.
internal/app/app.go의 openQuotaDB()는 그 값을 전혀 사용하지 않습니다.
반면 internal/memory/store.go는 configureSQLDB()를 통해 동일한 종류의 값을 적용합니다.
remediation path
DB factory를 공통화해야 합니다. “config는 있는데 runtime은 무시” 상태는 운영자 입장에서 가장 나쁜 종류의 불일치입니다.
code-level change direction
openQuotaDB()를 공용 openConfiguredSQLDB()로 대체하고, memory에서 쓰는 pool 설정 로직을 공유하십시오. 그 다음 app_test.go에 quota DB에도 pool config가 반영되는지 확인하는 테스트를 추가하는 게 맞습니다.
4.4 closeout 산출물은 아직 재현 가능하다고 보기 어렵습니다
issue
이번 packet은 clean tree 산출물이 아니고, 패킷 안에 있는 export 스크립트가 현재 패킷 레이아웃을 재현하지도 않습니다.
impact
“이 revision은 닫혔다”는 결론을 제3자가 독립적으로 확인할 수 없습니다. 이는 코드 이슈와 별개로 closeout 자체를 약하게 만듭니다.
failure mode
리뷰어는 README의 Merge Recommendation: accept와 Closed 8을 보지만, 실제로는
revision.txt에 dirty files 48
README에 HEAD plus uncommitted changes
패킷 내부 source/에서는 go test ./... 재실행 불가
scripts/export-closeout-packet.sh는 현재 패킷에 있는 docs/, reference/, artifacts/test-results/ 레이아웃을 만들지 않음
상태입니다.
supporting evidence
artifacts/metadata/revision.txt, 상위 README.md, source/scripts/export-closeout-packet.sh를 함께 보면 바로 드러납니다. 제가 패킷 내부 source/에서 go test ./... -count=1를 재실행했을 때도 모듈 루트 부재로 실패했습니다.
remediation path
이건 문서 수정으로 덮으면 안 되고, 산출물을 다시 만드는 문제입니다.
code-level change direction
변경분을 commit/clean tree로 정리
export script가 실제 산출물 레이아웃과 1:1로 맞도록 수정
packet에 전체 module root(go.mod, go.sum, 필요한 package 전체) 포함
CI에 “clean clone → export packet → exported source에서 go test 재실행” smoke test 추가
4.5 첨부 이미지 다운로드 trust boundary가 코드에 명시되어 있지 않습니다
issue
downloadImageWithClient()는 attachment JSON에서 나온 URL을 그대로 GET 합니다. scheme/host allowlist, redirect 제한, image/* 강제 검증이 없습니다.
impact
upstream webhook/auth boundary가 조금만 약해져도 SSRF 또는 임의 fetch 경로가 됩니다.
failure mode
현재 코드만 보면 외부 URL 신뢰를 attachment 값에 위임하고 있습니다. 패킷에는 internal/iris나 webhook signature 검증 경계가 완전히 들어 있지 않아 end-to-end로는 확인할 수 없지만, 다운로드 함수 자체는 방어가 없습니다.
supporting evidence
internal/bot/attachment.go의 downloadImageWithClient()는 http.NewRequestWithContext 후 그대로 client.Do(req)를 호출하고, 크기 제한 외의 출처 제한이 없습니다.
remediation path
이건 저우선순위가 맞지만, “trust는 upstream이 해준다”면 그 가정을 코드나 설정으로 고정해야 합니다.
code-level change direction
https만 허용
허용 host allowlist 또는 signed CDN host만 허용
redirect는 same-host 또는 allowlist 내부만 허용
응답 Content-Type이 image/가 아니면 거부
관련 테스트 추가
5. Closeout Status Against Prior Issues
Image quota config contract — mostly fixed
기본값 0, DATABASE_URL 강제, 정책 로그 강화는 잘 됐습니다. 다만 runtime 초기화 실패 시 degrade, readiness 미반영, DB pool 설정 미적용까지 보면 운영 계약은 아직 완전히 닫히지 않았습니다.
Fail loud on pending-image and user-lock coordination errors — fully fixed
silent no-op가 explicit error와 로그로 바뀐 점은 충분히 닫혔다고 봅니다.
Legacy pending-image key rollout read-path — partially fixed
“신버전이 legacy를 읽는다”는 좁은 요구는 구현됐습니다. 하지만 production 관점의 mixed-version safety는 아직 아닙니다.
Memory search options value-based end-to-end — fully fixed
이번 수정은 구조 정리 의도와 실제 결과가 잘 맞습니다.
Simulation turn staging refactor — mostly fixed
staging 분리는 실제 효과가 있습니다. 다만 sim_handler.go는 여전히 큰 핫스팟이라 “완전히 정리됐다” 수준은 아닙니다.
Ask accepted metrics only after lock admission — fully fixed
PR 범위로 정의된 ask/draw/sim generation 경로는 제대로 정리됐습니다.
Draw quota remaining after post-reserve failures — fully fixed
사용자 UX 계약과 테스트가 잘 맞습니다.
Clean-tree closeout reproducibility — partially fixed
스크립트 방향은 좋아졌지만, 이번에 제출된 실제 packet은 그 기준을 만족하지 못합니다. closeout deliverable 기준으로는 아직 열려 있습니다.
6. Test Review
잘 검증된 부분
pending_image_contract_test.go: coordination contract가 구현체별로 유지되는지 잘 봅니다.
user_lock_*_test.go: key/backend unavailable 의미가 분리됐는지 잘 봅니다.
service_test.go, draw_handler_test.go, sim_service_test.go: accepted/admission 의미를 꽤 정확히 보호합니다.
quota_repo_postgres_test.go: quota reserve의 동시성 계약은 좋은 통합 테스트입니다.
internal/memory의 search 관련 테스트: value semantics 회귀 방지에 도움이 됩니다.
약하게 보호된 부분
mixed-version pending-image rollout 전체 행렬
quota DB readiness / startup degrade / restart recovery
quota DB pool config 적용 여부
export packet 재현성
attachment download trust boundary
진짜 contract test에 가까운 것
pending_image_contract_test.go
quota_repo_postgres_test.go
already-processing 계열 메트릭 테스트
구현 모양을 더 많이 고정하는 테스트
sim_prompt_composer_test.go
일부 prompt_composer_test.go
이 테스트들은 가치가 없다는 뜻이 아니라, “행동 계약”보다 “메시지 조립 형태”를 더 강하게 고정합니다.
다음에 꼭 추가할 테스트
new writer → old reader / old writer → new reader / alias 삭제 포함 rollout matrix
quota enabled + strict mode에서 quota DB down 시 /ready degraded 또는 startup failure
quota DB pool config 적용 확인
export-closeout-packet.sh smoke test
attachment allowlist / redirect / MIME 검증 테스트
MEMORY_HNSW_ITERATIVE_SCAN=off config validation 테스트
7. Config, Runtime, and Deployment Review
config source of truth
quota DB 관련 pool config는 config에 있지만 quota runtime에는 적용되지 않습니다. 이건 source of truth 분리입니다.
runtime policy clarity
IMAGE_QUOTA_FAIL_OPEN 자체는 명시적이라 좋습니다. 다만 reserve 시점 DB 오류는 사용자에게 quota_unavailable가 아니라 일반 draw failure로 보일 수 있어 정책 의미가 완전히 투명하진 않습니다.
fail-open / fail-closed posture
정의는 있으나, 현재는 startup degrade + readiness green 조합 때문에 운영자 입장에서 surprise가 큽니다.
multi-instance safety
user lock 자체는 Valkey compare-and-delete release까지 포함해 괜찮습니다. 반면 pending-image rollout은 혼합 버전 안전성이 부족합니다.
restart safety
Valkey 기반 coordination은 restart 친화적입니다. 반대로 quota enforcer unavailable 상태는 startup 시점에 고정되어, backend가 살아나도 재시작 전까지 회복되지 않습니다.
rollout / migration safety
quota DDL을 repo constructor에 두는 것은 rollout-safe 하지 않습니다. DDL 권한/지연/잠금 정책이 앱 시작 경로로 들어오면 배포가 예측 불가능해집니다.
observability / logging quality
이 부분은 분명히 좋아졌습니다. 이벤트명과 필드가 실제 운영에 도움이 됩니다. 다만 /ready가 실제 dependency surface를 충분히 반영하지 못해 관측 가능성이 절반만 연결돼 있습니다.
operational surprise points
/ready는 green인데 draw가 unusable일 수 있음
fail-open이면 quota가 사실상 우회될 수 있음
closeout packet 문서는 “accept”라고 하지만 독립 재현은 안 됨
8. Code-Level Fix Plan
pending-image rollout safety
대상: internal/bot/pending_image.go, pending_image_memory.go, pending_image_valkey.go
변경:
pendingImageAliasKeys(meta) 추가
migration window 동안 alias 집합 관리
Valkey는 Lua script로 alias 전부를 원자적으로 claim/delete
In-memory는 mutex 안에서 동일하게 처리

핵심 인터페이스 방향:

func pendingImageAliasKeys(meta *messageContext) ([]string, error)
func (s *ValkeyPendingImageStore) Take(ctx context.Context, meta *messageContext) (*pendingImageQuestion, bool, error) // alias atomic claim
quota backend contract 정리
대상: internal/bot/quota_repo_postgres.go, internal/app/bot_builder_image.go, internal/app/app.go
변경:
NewPostgresQuotaRepo()에서 DDL 제거
MigrateQuota(ctx, db) 또는 별도 migration command 도입
buildQuotaEnforcer()를 error-returning constructor로 변경
strict mode에서는 init failure를 startup failure 또는 readiness degraded로 반영
quota DB pool config 일원화
대상: internal/app/app.go, 공용 DB helper 신설
변경:
memory store의 configureSQLDB()와 동일한 성격의 공용 helper로 통합
quota DB도 같은 pool 설정 적용
dependency status 확장
대상: internal/app/app.go, admin dependency status boundary
변경:
quota enabled 시 quota DB dependency 추가
image generation configured-but-unavailable 상태도 dependency snapshot에 반영
closeout packet 재현성 복구
대상: scripts/export-closeout-packet.sh, README, CI
변경:
스크립트 출력 구조와 README를 일치
clean tree에서만 생성
exported source/가 독립적으로 go test ./... 가능한 형태 보장
CI smoke test 추가
attachment trust boundary 명문화
대상: internal/bot/attachment.go
변경:
URL parse + https only
host allowlist
redirect policy 제한
Content-Type image/* 확인
9. Priority Action Plan
fix immediately
pending-image mixed-version rollout을 원자적 alias claim/delete 또는 배포 제약으로 막기
quota strict mode에서 backend init 실패를 readiness/startup에 반영
clean-tree 기반으로 closeout packet 재생성
next PR
quota DB pool config 공용화
dependency status에 quota/image dependency 반영
runtime quota reserve failure를 더 명확한 정책 오류로 표면화
structural refactor
internal/bot/sim_handler.go를 추가 절개
특히 state update / checkpoint / history append / prompt composition을 더 명확한 모듈 경계로 분리
lower-priority cleanup
validHNSWIterativeScanMode()가 off를 허용하지 않는 config drift 수정
prompt composer 테스트 중 구현 형태를 과하게 고정하는 부분 정리
attachment download 보안 hardening
10. Final Conclusion

이번 리비전은 실제로 좋아진 부분이 많습니다. coordination 계층, 메트릭 의미, 검색 계약, draw quota UX는 분명히 전진했습니다. 그래서 “부분 개선”이 아니라 “핵심 경계가 나아진 리비전”이라는 평가는 충분히 가능합니다.

하지만 이번 revision을 truly closed로 처리하면 안 됩니다. 남아 있는 핵심 오픈 항목은 세 가지입니다.
첫째, pending-image의 혼합 버전 배포 안전성.
둘째, quota 백엔드의 부팅/헬스/마이그레이션 계약.
셋째, clean-tree 재현 가능한 closeout 산출물.

가장 가치가 큰 다음 한 걸음은 pending-image rollout safety와 quota backend contract를 먼저 닫고, 그 뒤 clean-tree에서 closeout packet을 다시 뽑는 것입니다. 그 단계까지 가야 이번 작업을 승인 수준으로 볼 수 있습니다.