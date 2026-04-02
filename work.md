핵심 원칙은 세 가지입니다.

PR 하나당 의미 있는 변경 하나만 넣는다.
기능 변경 PR와 의미 정리 PR를 섞지 않는다.
각 PR은 단독으로 리뷰 가능하고, 타협 없이 머지 기준을 통과해야 한다.

먼저 전체 의존성을 정리하면 이렇습니다.

PR-1은 제일 먼저 들어가야 합니다.
PR-2 다음에 PR-3이 와야 합니다.
PR-6은 lock/coordination 의미를 이해한 뒤 보는 게 좋으므로 PR-2 뒤가 좋습니다.
PR-7은 PR-1 이후가 좋습니다.
PR-8은 마지막입니다.

권장 순서는:

PR-1 → PR-2 → PR-3 → PR-4 → PR-5 → PR-6 → PR-7 → PR-8

병렬화가 필요하면:

라인 A: PR-1 → PR-7
라인 B: PR-2 → PR-3 → PR-6
라인 C: PR-4
라인 D: PR-5
마지막: PR-8
PR-1
fix/config-image-quota-contract
목표

이미지 quota의 운영 계약을 명시적으로 고정합니다.

현재 문제는 이렇습니다.

IMAGE_QUOTA_DAILY 기본값이 켜져 있음
bot validation은 DATABASE_URL을 강제하지 않음
런타임에서는 QuotaDB == nil이면 unavailable enforcer로 떨어짐
결과적으로 부팅과 validation은 성공하지만 !그림은 unusable 해질 수 있음

이 PR의 목적은 이 모호함을 없애는 것입니다.

수정 파일
internal/config/load_sections.go
internal/config/validate.go
internal/config/config_test.go
internal/app/bot_builder_image.go

패킷 밖 실제 저장소에 있으면 함께 보강:

.env.example
운영 README / deploy guide
구현 포인트
1) quota 기본값을 opt-in으로 바꾼다

대상 함수:

applyBotImageEnvConfig

바꿀 내용:

IMAGE_QUOTA_DAILY 기본값을 5에서 0으로 바꿉니다.

핵심 변경:

cfg.ImageQuotaDaily = envInt("IMAGE_QUOTA_DAILY", 0)

이 의미는 단순히 숫자를 바꾸는 게 아닙니다.

기본 환경에서는 quota가 비활성
quota를 쓰려는 운영자만 명시적으로 켠다
새 환경이 DB 누락 때문에 의도치 않게 quota_unavailable로 떨어지는 일을 줄인다
2) quota 활성화 시 DB를 validation에서 강제한다

대상 함수:

validateBotSpecific
새 함수 validateBotImageQuota

바꿀 내용:

ImageQuotaDaily > 0이면 DatabaseURL이 반드시 있어야 함

핵심 규칙:

if c.ImageQuotaDaily > 0 && strings.TrimSpace(c.DatabaseURL) == "" {
    problems = append(problems, "DATABASE_URL is required when IMAGE_QUOTA_DAILY > 0")
}
3) 런타임 warning을 강화한다

대상 함수:

buildQuotaEnforcer

바꿀 내용:

QuotaDB == nil일 때 단순 unavailable enforcer 반환만 하지 말고
현재 정책을 함께 로그로 남깁니다

필수 속성:

image_quota_daily
image_quota_fail_open

권장 이벤트명:

image_quota_database_missing
quota_repo_bootstrap_failed

이벤트명은 현재 코드처럼 너무 일반적이면 안 됩니다.
운영자가 로그 한 줄만 보고도 “quota가 켜져 있었고 DB가 없어서 unavailable로 떨어졌구나”를 이해할 수 있어야 합니다.

예상 충돌 테스트

가장 먼저 깨질 가능성이 높은 것은 config test입니다.

직접 영향 받는 기존 테스트:

TestValidateBotAllowsSplitRuntimeWithoutDatabaseOrGemini
TestValidateBotAllowsEmptyIrisBaseURL
TestValidateBotRejectsInvalidIrisBaseURL

여기서 핵심은 첫 번째 테스트입니다.
현재 이름과 의미가 애매합니다.
quota가 disabled인 split runtime만 허용하는 방향으로 테스트 이름과 준비 코드 둘 다 바꿔야 합니다.

추가해야 할 테스트:

TestValidateBotRequiresDatabaseWhenImageQuotaEnabled
TestApplyBotImageEnvConfig_DefaultsQuotaDisabled
리뷰 포인트

리뷰어는 아래 네 가지만 보면 됩니다.

기본값이 정말 0인가
ImageQuotaDaily > 0일 때 validation이 DATABASE_URL을 강제하는가
buildQuotaEnforcer()가 unavailable로 떨어지는 원인을 로그에서 바로 알 수 있는가
quota disabled일 때 draw path가 기존처럼 정상 동작하는가

여기서 가장 중요한 건 4번입니다.
이 PR은 quota 정책을 명확하게 하는 것이지, 기본 !그림 UX를 망치는 PR이면 안 됩니다.

머지 기준

이 PR은 아래 조건을 전부 만족해야 머지할 수 있습니다.

기본 config에서 ImageQuotaDaily == 0
ValidateBot()는 ImageQuotaDaily > 0 && DatabaseURL == ""를 거부
quota DB가 없을 때 build 단계에서 정책 로그가 남음
split runtime bot config가 quota disabled 상태에서는 여전히 유효
targeted config/app tests 통과
확인 명령
go test ./internal/config -run 'TestValidateBot|TestApplyBotImageEnvConfig_DefaultsQuotaDisabled'
go test ./internal/app -run 'TestBuildImageRuntime_UsesUnavailableQuotaEnforcerWhenQuotaDBMissing'
PR-2
fix/bot-fail-loud-on-image-coordination-and-lock-key-errors
목표

coordination layer의 silent no-op를 제거합니다.

현재 문제는 다음과 같습니다.

pending image key가 비어도 그냥 nil
user lock key가 비어도 그냥 success
Valkey client가 nil이어도 noop success
즉 분산 coordination이 깨졌는데 사용자와 운영자 모두 잘 모른다

이 PR의 목적은 coordination failure를 더 이상 정상처럼 보이지 않게 만드는 것입니다.

수정 파일
internal/bot/pending_image.go
internal/bot/pending_image_memory.go
internal/bot/pending_image_valkey.go
internal/bot/image_handler.go
internal/bot/user_lock.go
internal/bot/user_lock_memory.go
internal/bot/user_lock_valkey.go
internal/bot/service.go
internal/bot/pending_image_contract_test.go
새 파일: internal/bot/user_lock_memory_test.go
internal/bot/user_lock_valkey_test.go
구현 포인트
1) pending image key failure를 sentinel error로 바꾼다

대상 파일:

pending_image.go

추가할 sentinel:

ErrPendingImageCoordinationKey

추가할 helper:

pendingImageStoreKey(meta) (string, error)
pendingImageTakeScopes(meta) ([]string, error)

이 PR 단계에서는 pendingImageTakeScopes()가 새 key 형식만 보도록 두면 됩니다.
legacy rollout fallback은 PR-3으로 분리합니다.

핵심 방향:

key가 비면 그냥 "" 반환으로 끝내지 않는다
explicit error를 반환한다
2) in-memory / Valkey pending store가 invalid meta를 error로 돌리게 바꾼다

현재는:

Store()에서 key 없으면 그냥 nil
Take()에서 key scope 없으면 그냥 (nil, false, nil)

이걸 바꿔야 합니다.

정책:

malformed metadata → ErrPendingImageCoordinationKey
backend unavailable → 일반 error

즉 “pending이 없다”와 “coordination 자체가 불가능하다”를 구분해야 합니다.

3) image handler가 coordination failure를 구분 로그로 남기게 한다

대상 함수:

handleAskImageCommand
handleIncomingImage

필수 로그 이벤트 예시:

pending_image_store_key_unavailable
pending_image_store_failed
pending_image_take_key_unavailable
pending_image_take_failed

로그에 반드시 남길 필드:

room
user_id
thread_id
필요시 chat_log_id, observed_thread_id
4) user lock도 key / backend error를 explicit하게 만든다

대상 파일:

user_lock.go
user_lock_memory.go
user_lock_valkey.go

추가할 sentinel:

ErrUserLockKeyUnavailable
ErrUserLockBackendUnavailable

추가할 helper:

resolveUserLockKey(meta, scope) (string, error)

정책:

empty key면 success가 아니라 error
nil backend면 success가 아니라 error
5) Service.acquireUserLock()이 더 이상 key-empty를 정상으로 취급하지 않게 한다

현재는:

if key == "" {
    return func() {}, true
}

이 경로가 가장 위험합니다.
이 PR에서 반드시 제거해야 합니다.

대신:

structured warning 로그
generic failure reply
(nil, false) 반환

즉 coordination layer가 꺼졌으면 요청도 더 진행하지 않게 만들어야 합니다.

예상 충돌 테스트

기존 테스트 중 의미가 달라질 수 있는 것들:

TestHandleAskImageCommand_RecordsAskAccepted
TestHandleIncomingImage_UserLockContention
TestServiceRejectsAskWhenUserAlreadyProcessing
TestValkeyUserLocker_AcquireRelease
TestValkeyUserLocker_ForeignReleaseDoesNotDelete
TestValkeyUserLocker_SecondAcquireFailsUntilRelease
pending store contract tests 전체

특히 pending contract test는 지금까지 “invalid meta도 그냥 not found처럼 보이는 구조”였다면
이 PR 이후에는 error expectation으로 바뀌어야 합니다.

추가해야 할 테스트:

store rejects invalid coordination meta
take rejects invalid coordination meta
TestInMemoryUserLocker_AcquireRejectsEmptyKey
TestValkeyUserLocker_AcquireRejectsEmptyKey
TestValkeyUserLocker_AcquireRejectsNilBackend
리뷰 포인트

이 PR에서 리뷰어가 꼭 봐야 할 것은 다음입니다.

정상적인 not-found와 malformed metadata가 구분되는가
backend unavailable을 더 이상 success처럼 취급하지 않는가
user-facing failure가 과도하게 noisy하지 않은가
release path는 여전히 안전한가
lock handle nil
release failure logging
not-found/duplicate release 등

가장 중요한 포인트는 1번입니다.
not-found는 여전히 정상 동작이어야 하고, malformed coordination만 loud failure가 되어야 합니다.

머지 기준
pending store invalid meta는 반드시 error
user lock invalid key / nil backend는 반드시 error
acquireUserLock()에 더 이상 empty-key success path가 없음
image handler에서 coordination failure가 structured log로 남음
pending / user lock contract tests가 새로운 계약 기준으로 통과
확인 명령
go test ./internal/bot -run 'TestInMemoryPendingImageStoreContract|TestValkeyPendingImageStoreContract|TestInMemoryUserLocker_AcquireRejectsEmptyKey|TestValkeyUserLocker_|TestServiceRejectsAskWhenUserAlreadyProcessing'
PR-3
fix/bot-read-legacy-pending-image-keys-during-rollout
목표

pending image key 형식 변경에 롤링 배포 호환성을 넣습니다.

현재 새 key 형식 자체는 맞습니다.
문제는 구 key를 읽지 않는다는 점입니다.

즉 배포 중에:

구버전 인스턴스가 !이미지 pending 저장
신버전 인스턴스가 실제 이미지 수신
신버전은 새 key만 찾음
pending miss

가 가능합니다.

이 PR의 목적은 write-new / read-both 전략을 넣는 것입니다.

수정 파일
internal/bot/pending_image.go
internal/bot/pending_image_key_test.go

필요 시:

internal/bot/pending_image_contract_test.go 보강 가능
구현 포인트
1) legacy lookup helper를 추가한다

대상 파일:

pending_image.go

추가할 함수:

pendingImageLegacyLookupScopes(meta)

의미:

prefix 없이
raw segment 기준
기존 구버전 key 형식을 그대로 재현
2) pendingImageTakeScopes()를 read-both로 바꾼다

현재 PR-2에서 만든 pendingImageTakeScopes()는 새 key만 봅니다.

이 PR에서 바꿀 내용:

새 key scope 목록
legacy key scope 목록
둘을 merge
중복 제거
순서는 새 key 먼저, 구 key 나중

정리하면:

저장은 항상 새 key
조회는 새 key → legacy key

이 순서가 중요합니다.
새 배포가 이미 저장한 값을 구 형식보다 우선해서 읽어야 하기 때문입니다.

3) unique merge helper를 넣는다

추가 함수:

uniquePendingImageScopes(scopes []string) []string

이 helper는 단순 편의가 아니라 실제 의미를 보호합니다.

새 key와 구 key가 우연히 같은 값이 될 가능성은 낮지만
중복 scope가 생기면 unnecessary GETDEL 시도가 발생할 수 있습니다.
예상 충돌 테스트

기존 테스트 중 직접 깨질 가능성은 낮습니다.
이 PR은 회귀 방지 테스트를 새로 추가하는 성격이 강합니다.

반드시 추가해야 할 테스트:

TestValkeyPendingImageStore_ReadsLegacyPendingKeyDuringRollout

이 테스트는 다음을 검증해야 합니다.

legacy key에 record를 직접 주입
Take() 호출
신버전 store가 그 legacy key를 정상 소비

이 테스트가 없으면, 이 PR은 구조만 있고 배포 안전성은 검증되지 않습니다.

리뷰 포인트
write path는 새 key only 인가
read path는 새 key → legacy key 순서인가
merge 과정에서 중복 scope를 제거하는가
legacy fallback은 rollout용이며 영구 write path가 아닌가

가장 중요한 건 4번입니다.
이 PR은 “구 key를 계속 유지하자”가 아니라,
배포 전환 중 기능이 깨지지 않게 하자는 목적입니다.

머지 기준
저장은 새 key 형식만 사용
조회는 새 key와 legacy key를 모두 시도
legacy rollout test 통과
기존 cross-service pending test는 계속 통과
확인 명령
go test ./internal/bot -run 'TestHandleIncomingImage_CrossServicePendingWorks|TestValkeyPendingImageStore_ReadsLegacyPendingKeyDuringRollout|TestValkeyPendingImageStoreContract'
PR-4
refactor/memory-value-based-search-options
목표

memory search API를 value-based 계약으로 끝까지 정리합니다.

현재는 이전보다 나아졌지만 아직 반쪽입니다.

variadic shim은 사라졌지만
내부 core 함수들이 *SearchOptions, *searchPlan, nil-safe normalized()에 기대고 있음

이건 여전히 “nil이 내부 구현을 지배하는 구조”입니다.
이 PR의 목적은 boundary에서 defaulting하고, core는 value type만 받는 구조로 마무리하는 것입니다.

수정 파일
internal/memory/service.go
internal/memory/store_search.go
internal/memory/store_search_scoring.go
internal/memory/store_records.go
internal/memory/service_test.go
internal/memory/store_test.go
internal/memory/store_integration_test.go

필요하면:

fake store implementations가 있는 다른 test file들
구현 포인트
1) serviceStore 인터페이스부터 value-based로 바꾼다

대상 파일:

service.go

현재:

SearchCandidates(..., opts *SearchOptions)

변경:

SearchCandidates(..., opts SearchOptions)

중요한 이유:

service boundary가 nil semantics를 끌고 들어오지 않게 하기 위함
2) Store.Search, SearchCandidates, searchInternal 모두 value-based로 바꾼다

대상 파일:

store_search.go

핵심 원칙:

entry point에서 SearchOptions{}를 zero value로 사용
내부에서는 포인터로 넘기지 않음
nil check가 사라짐

바꿔야 할 대표 함수:

Search
SearchCandidates
searchInternal
newSearchPlan
runSearchPlan
applySearchSessionSettings
scanSearchRows
searchFinalScoreProjection
buildSearchResults
buildSearchResult
3) normalized()도 value receiver로 바꾼다

현재는 func (o *SearchOptions) normalized()

바꿔야 하는 방향:

func (o SearchOptions) normalized() SearchOptions

이게 핵심입니다.
이렇게 해야 nil-safe normalization 문화가 내부에서 사라집니다.

4) store_records.go의 nil 호출을 제거한다

대표 항목:

applySearchSessionSettings(ctx, tx, nil)

이건:

applySearchSessionSettings(ctx, tx, SearchOptions{})

로 바꿔야 합니다.

예상 충돌 테스트

가장 먼저 컴파일이 깨질 수 있는 곳은 fake store와 integration test입니다.

직접 영향 받는 테스트:

TestServiceRetrieve
TestSearchOptionsNormalized
TestNewSearchPlan
TestApplySearchSessionSettingsRejectsInvalidMode
TestBuildSearchResults
TestScoreSearchRow
TestStoreSearchIntegration

특히 fakeServiceStore는 시그니처가 바뀌므로 거의 확실히 손봐야 합니다.

리뷰 포인트
defaulting은 boundary에서만 하는가
core search 함수에 nil pointer contract가 사라졌는가
score / projection / ordering semantics는 바뀌지 않았는가
public behavior는 유지하면서 내부 표현만 정리했는가

가장 중요한 건 3번입니다.
이 PR은 구조 정리 PR이므로, score semantics가 바뀌면 안 됩니다.

머지 기준
core search 함수에 더 이상 *SearchOptions / *searchPlan가 없음
normalized()는 value receiver
fake store / integration tests 컴파일 및 통과
ranking / projection 결과 회귀 없음
확인 명령
go test ./internal/memory -run 'TestSearchOptionsNormalized|TestNewSearchPlan|TestApplySearchSessionSettingsRejectsInvalidMode|TestBuildSearchResults|TestScoreSearchRow|TestStoreSearchIntegration|TestServiceRetrieve'
go test ./internal/memory
PR-5
refactor/bot-simulation-turn-staging
목표

runSimulationPipeline()의 핫스팟을 실제로 줄이기 위한 2차 절개를 합니다.

현재 상태는 helper 두 개 정도만 뽑은 수준이라,
핫스팟이 본질적으로 해소됐다고 보긴 어렵습니다.

이 PR의 목적은 행동을 바꾸지 않는 범위에서 시뮬레이션 turn을 준비 / 생성 / 커밋 단계로 나누는 것입니다.

수정 파일
internal/bot/sim_handler.go
필요 시 internal/bot/sim_service_test.go
구현 포인트
1) turn state/result DTO를 만든다

추가할 type:

simulationTurnState
simulationTurnResult

이 DTO의 목적은 “구조체 예쁘게 만들기”가 아닙니다.
지금 한 함수에 흩어진 중간 상태를 이름 붙여서 경계로 올리는 것입니다.

권장 필드:

state / hasState / terminal
narrative
nextState
stateUpdated
stateUpdateFailed
2) 준비 단계를 loadSimulationTurnState()로 분리한다

이 함수가 담당해야 할 것:

state load
state guard
terminal 판정
auto checkpoint before turn

즉 “LLM 호출 전에 끝나는 준비 단계”를 한 함수로 닫습니다.

3) 마감 단계를 commitSimulationTurn()으로 분리한다

이 함수가 담당해야 할 것:

reply text 조합
sendAnswer
rollback
session append
history append

즉 “생성 이후 저장/전송/복구 마감 단계”를 한 함수로 닫습니다.

4) runSimulationPipeline()은 orchestration만 남긴다

최종적으로 이 함수가 읽히는 순서는 이 정도여야 합니다.

precondition / guard
loadSimulationTurnState
loadSimulationSession
compose prompt
generate narrative
generate state update
persist
commitSimulationTurn

즉 전체 흐름은 남되, 상세한 상태 전이는 하위 helper에 내려가야 합니다.

예상 충돌 테스트

직접 영향 받는 테스트는 sim 계열 전체입니다.

우선적으로 봐야 할 테스트:

TestServiceSimStateMutationsRespectUserLock
narrative/state update failure 관련 테스트
terminal state / reset / checkpoint 관련 테스트
session append / history append 관련 테스트

패킷 구조상 sim 테스트가 꽤 많으므로, 이 PR은 시뮬레이션 테스트 전체 회귀를 보는 게 맞습니다.

리뷰 포인트
동작은 유지되고 구조만 좋아졌는가
rollback 시점이 바뀌지 않았는가
session/history append 순서가 유지되는가
terminal / auto-checkpoint 정책이 그대로인가

이 PR은 절대 “동시에 정책도 바꾸는 PR”이 되면 안 됩니다.

머지 기준
runSimulationPipeline()가 준비/생성/커밋 단계로 눈에 띄게 정리됨
기존 sim behavior test 회귀 없음
rollback, append, terminal 메시지 순서가 유지됨
확인 명령
go test ./internal/bot -run 'Test.*Sim.*|TestSimulation'
go test ./internal/bot
PR-6
fix/bot-metrics-admitted-after-lock
목표

ObserveBotAskAccepted()의 의미를 **“실행 큐에 admitted 된 요청”**으로 정리합니다.

현재는 일부 경로에서 accepted가 lock 전에 증가합니다.
그러면 already_processing으로 막힌 요청도 accepted로 잡힙니다.

이건 운영 대시보드 의미를 흐립니다.

수정 파일
internal/bot/service.go
internal/bot/draw_handler.go
internal/bot/sim_handler.go
internal/bot/service_test.go
internal/bot/draw_handler_test.go
internal/bot/sim_service_test.go
구현 포인트
1) ask flow에서 accepted를 lock 이후로 옮긴다

대상 함수:

handleAskCommand

현재:

accepted
acquire lock
run

변경:

acquire lock 성공
accepted
run
2) draw flow에서도 동일하게 바꾼다

대상 함수:

handleDrawImageCommand

이 경로는 지금 lock 전에 accepted가 찍히므로 반드시 옮겨야 합니다.

3) sim start/action flow도 같은 의미로 정리한다

대상 함수:

handleSimStartCommand
handleSimActionCommand

sim reset/load 계열은 성격이 다르니 이 PR에서는 ask-like generation 경로만 대상으로 보는 게 좋습니다.

4) ask image flow는 그대로 둔다

handleAskImageCommand는 lock 기반 flow가 아니라 pending store 기반입니다.
여기까지 한 PR에서 의미를 바꾸면 metric 정의가 흔들립니다.

즉 이 PR의 범위는 lock-gated generation flows로 한정해야 합니다.

예상 충돌 테스트

직접 영향 받는 테스트:

TestServiceRejectsAskWhenUserAlreadyProcessing
TestHandleDrawImage_AlreadyProcessing
sim already-processing 관련 테스트들

추가해야 할 테스트:

sim already-processing 시 askAccepted == 0 검증
ask already-processing에서 accepted가 첫 요청 한 건만 잡히는지 검증
draw already-processing에서 accepted가 증가하지 않는지 검증
리뷰 포인트
accepted의 의미가 정말 “admitted”로 정리됐는가
already_processing은 accepted를 증가시키지 않는가
성공 경로의 accepted는 여전히 잡히는가
lock 없는 flow는 이 PR에서 건드리지 않았는가

리뷰 시 가장 중요한 것은 4번입니다.
metric 리네이밍/재정의는 단계적으로 해야지, 한 PR에서 범위를 너무 넓히면 위험합니다.

머지 기준
ask/draw/sim generation 경로의 accepted는 lock 성공 이후에만 증가
already_processing 테스트에서 accepted가 부풀지 않음
운영자 입장에서 accepted == admitted로 읽어도 무리가 없음
확인 명령
go test ./internal/bot -run 'TestServiceRejectsAskWhenUserAlreadyProcessing|TestHandleDrawImage_AlreadyProcessing|TestServiceSimStartAlreadyProcessing_DoesNotIncrementAskAccepted'
PR-7
fix/bot-draw-quota-remaining-on-post-reserve-failures
목표

quota가 이미 reserve된 뒤 실패한 경로에서도 사용자에게 remaining을 보여줍니다.

현재 quota path는 시도 기준 차감입니다.
이건 비용 통제 관점에서는 타당합니다.

문제는 사용자 경험입니다.

생성 실패
이미지 전송 실패
image data 없음

같은 경우에도 quota가 이미 차감됐을 수 있는데,
사용자는 남은 quota를 즉시 알기 어렵습니다.

이 PR의 목적은 구조를 바꾸는 게 아니라,
현재 정책을 사용자에게 덜 불투명하게 보이게 하는 것입니다.

수정 파일
internal/bot/draw_handler.go
internal/bot/draw_handler_test.go

메시지 파일 수정은 필요 없습니다.
기존 bot.draw.quota_remaining를 재사용하면 됩니다.

구현 포인트
1) sendDrawQuotaRemainingIfKnown() helper를 만든다

대상 파일:

draw_handler.go

정책:

remaining < 0이면 아무 것도 안 함
quotaEnforcer == nil이면 아무 것도 안 함
그 외에는 bot.draw.quota_remaining 전송

이 helper는 성공 경로뿐 아니라 post-reserve failure 경로에서도 재사용할 수 있어야 합니다.

2) generation failure 뒤에도 remaining을 보낸다

현재는 generic failure reply만 보냅니다.
이 뒤에 remaining을 함께 보내야 합니다.

3) image send failure / no-image path 뒤에도 remaining을 보낸다

이건 sendDrawResult()의 반환값과 현재 흐름을 보고 조심해서 넣어야 합니다.

핵심은:

실패 메시지는 기존대로 유지
그 다음 remaining 메시지를 하나 더 보냄
4) quota exceeded / quota unavailable에서는 보내지 않는다

이 경로는 reserve 성공이 아니므로 remaining 메시지를 보내면 안 됩니다.

즉 이 PR에서 남길 기준은 “reserve가 끝났고 remaining이 계산 가능한 경우” 입니다.

예상 충돌 테스트

기존 테스트:

TestHandleDrawImage_QuotaSuccess_ShowsRemaining
TestHandleDrawImage_QuotaExceeded
TestHandleDrawImage_QuotaBackendUnavailable_StrictMode

추가해야 할 테스트:

generation failed + remaining
image send failed + remaining
no-image + remaining
리뷰 포인트
remaining 메시지가 reserve 성공 이후 실패 경로에만 붙는가
quota unavailable / exceeded에는 붙지 않는가
reply 순서가 사용자 입장에서 자연스러운가
한 요청에 reply 개수가 불필요하게 늘어나지 않는가

여기서 핵심은 2번입니다.
remaining을 아무 실패에나 붙이면 오히려 메시지 의미가 흐려집니다.

머지 기준
quota success는 기존대로 remaining 유지
reserve 후 failure 경로에서도 remaining 전송
unavailable / exceeded / quota disabled 경로는 unchanged
draw handler tests 통과
확인 명령
go test ./internal/bot -run 'TestHandleDrawImage_Quota'
PR-8
chore/closeout-packet-reproducibility
목표

closeout packet을 clean commit 기반 재현 가능 아티팩트로 정리합니다.

현재 가장 큰 문제는 코드가 아니라 패키징입니다.

패킷 README 자체가 이미 말하듯:

clean commit만이 아니라
working tree change까지 포함
working-tree.patch로 재현

이건 리뷰 패킷으로는 솔직하지만,
종결 아티팩트로는 약합니다.

이 PR의 목적은 “이번 closeout이 무엇을 대표하는지”를 깔끔하게 만드는 것입니다.

수정 파일

패킷 안:

closeout-20260402/README.md
closeout-20260402/artifacts/patches/working-tree.patch 제거
metadata 재생성

실제 저장소 루트:

새 파일 scripts/export-closeout-packet.sh
필요 시 docs/closeout-process.md 또는 release 문서
구현 포인트
1) working tree change를 정식 커밋으로 올린다

이게 가장 중요합니다.

스크립트보다 먼저 해야 할 일:

현재 working tree-only 변경을 commit으로 승격
clean tree를 만든 뒤 packet 재생성

이걸 하지 않으면 어떤 스크립트를 넣어도 본질은 안 닫힙니다.

2) clean tree 아니면 packet export를 실패시키는 스크립트를 추가한다

권장 파일:

scripts/export-closeout-packet.sh

핵심 정책:

git diff --quiet
git diff --cached --quiet
둘 중 하나라도 dirty면 즉시 실패
3) README를 “Dirty Tree Note”가 아니라 “Clean Tree Guarantee” 기준으로 바꾼다

현재 closeout packet의 가장 큰 약점은
패킷이 clean HEAD의 완전한 대표자가 아니라는 점입니다.

이 PR은 그걸 제거하는 PR이어야 합니다.

4) regenerated packet에는 working-tree.patch를 넣지 않는다

이 파일이 남아 있으면, clean packet이라고 말할 수 없습니다.

예상 충돌 테스트

이 PR은 unit test보다 프로세스 검증이 중요합니다.

필수 확인:

clean tree에서 export script 성공
dirty tree에서 export script 실패
새 packet에 working-tree.patch 없음
README가 clean tree 기준으로 바뀜

스크립트 테스트를 shell test로 만들 여력이 있으면 좋지만,
최소한 CI 단계에서 실행 로그를 첨부하는 것이 맞습니다.

리뷰 포인트
packet이 정말 clean HEAD의 산출물인가
working tree patch 의존이 완전히 사라졌는가
README가 실제 상태를 과장 없이 설명하는가
재생성 절차가 누가 해도 동일한 결과를 내는가

이 PR은 기술보다 신뢰의 문제입니다.
리뷰어가 “이 packet이 무엇을 대표하는지”를 바로 이해할 수 있어야 합니다.

머지 기준
working tree clean 상태에서 packet 재생성
packet 내 working-tree.patch 제거
README의 dirty note 제거
export 절차가 스크립트로 고정
closeout 아티팩트가 clean commit을 대표함
확인 명령
git diff --quiet && git diff --cached --quiet
bash scripts/export-closeout-packet.sh /tmp/closeout-test
find /tmp/closeout-test -type f | sort

dirty tree에서 의도적으로 실패도 확인해야 합니다.

PR별 추천 커밋 메시지

개발팀이 실제로 쓰기 편하게, 메시지도 같이 적겠습니다.

PR-1: fix(config): make image quota opt-in and require DATABASE_URL when enabled
PR-2: fix(bot): fail loud on pending-image and user-lock coordination errors
PR-3: fix(bot): read legacy pending-image keys during rollout
PR-4: refactor(memory): make search options value-based end-to-end
PR-5: refactor(bot): stage simulation turn loading and commit paths
PR-6: fix(bot): count ask accepted only after lock admission
PR-7: fix(bot): show quota remaining after post-reserve draw failures
PR-8: chore(release): generate closeout packet from clean working tree only
최종 머지 전략

이 PR들은 그냥 순서대로만 머지하면 되는 게 아니라, 의미가 흐트러지지 않게 머지해야 합니다.

가장 안전한 전략은 아래입니다.

PR-1 먼저
quota contract를 고정하지 않으면 이후 draw 관련 PR의 의미가 흔들립니다.
PR-2와 PR-3
coordination failure semantics를 먼저 고정
그 다음 rollout compatibility 추가
PR-4
memory는 bot 흐름과 상대적으로 독립적이라 중간에 넣기 좋습니다.
PR-5
simulation hotspot 절개는 독립 리팩터링으로 처리
PR-6
metrics semantics 정리
PR-7
quota transparency 보강
PR-8 마지막
실제 closeout packet을 clean commit 기준으로 다시 생성
가장 중요한 리뷰 원칙 하나

이 8개 PR 모두에 공통으로 적용할 원칙이 하나 있습니다.

“정책 변경 PR와 구조 정리 PR를 섞지 말 것.”

예를 들면:

PR-4에서 search scoring까지 바꾸면 안 됩니다.
PR-5에서 simulation 정책까지 바꾸면 안 됩니다.
PR-6에서 metric 이름까지 한꺼번에 바꾸면 안 됩니다.
PR-7에서 quota reserve/finalize 모델까지 건드리면 안 됩니다.

이렇게 해야 리뷰가 명확하고, 실패했을 때도 원인을 바로 찾을 수 있습니다.

한 줄 결론

지금 해야 할 일은 “다시 크게 뜯어고치기”가 아니라,
남아 있는 핵심 이슈를 의미 단위로 잘게 나눠서 닫는 것입니다.

이 8개 PR로 가면,

운영 계약이 명확해지고
분산 coordination failure가 더 이상 조용히 숨지 않으며
배포 전환 안정성이 올라가고
half-step refactor가 마무리되고
closeout 패킷도 신뢰 가능한 산출물이 됩니다.