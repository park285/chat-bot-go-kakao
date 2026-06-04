# 로깅 관측성 전수 검수 / 해결 플랜 작업 문서 — chat-bot-go-kakao

작성일: 2026-06-04
대상 저장소: `park285/chat-bot-go-kakao`
대상 런타임: `bot-chatbotgo`
기준 커밋: `2938ad874` (1차 `c90fd7598`, 2차 `2938ad874` 반영 후)
상태: **P1·P2·P3 전체 구현 완료 (3차, 2026-06-04) — §9 처리 결과 참조. 배포 대기**

## 1. 목적

운영 로그에서 기능 호출 추적이 사라졌다는 보고에서 출발해, 다음 세 가지를 완결한다.

1. 로그 연결 누락(기능 호출·실패가 운영 레벨에서 비가시인 경로)을 전수 식별하고 제거한다.
2. 로그 컨벤션(snake_case 이벤트명 + `slog.Attr` 구조화 필드)을 코드 전반에 정합시킨다.
3. 로깅 기인 성능 이슈 존재 여부를 실측으로 판정하고, 잔여 작업을 우선순위와 함께 확정한다.

## 2. 1차 수정 — 로그 누락 복원·컨벤션 정합 (`c90fd7598`)

### 2.1 원인 규명

- `answer_pipeline_stage`가 커밋 `da13d4fb3`(2026-04-03, 무관한 refactor 커밋)에 섞여 Info→Debug로 강등되었다. 운영 `LOG_LEVEL=info`에서 `generation_started`/`generation_succeeded`/`reply_sent` 등 질문 처리 추적이 2026-04-03 11:06 이후 운영 로그에서 소멸 — 보고된 "로그 누락"의 직접 원인.
- 이미지 첨부 lane(`internal/bot/service_runtime.go` `handleIncomingAttachedImage`)이 명령 미처리 시에도 `return true`로 끝나 `bot_message_received` 수신 로그가 전혀 남지 않았다.
- 문장형 로그 메시지 약 150종(`"send answer failed"` 류 failureLog)이 snake_case 이벤트명 컨벤션을 위반했다.
- admin API 인가 실패(401/403)가 무로그로 반환되었다.

### 2.2 적용 내역

- `internal/bot/service_pipeline.go` — `answer_pipeline_stage` Info 복원.
- `internal/bot/service_runtime.go` — 이미지 첨부 lane에 `logIncomingMessage` 연결(plain 이미지는 Debug, 명령 포함은 Info — 기존 설계 유지).
- failureLog 문장형 문자열 전수 snake_case 치환(코드·테스트 동시). `fmt.Errorf`/`errors.New` 에러 문자열은 불변.
- 직접 호출 문장형 이벤트 정리: `admin_json_encode_failed`, `app_json_encode_failed`, `runtime_bootstrap_close_failed`, `admin_chat_command_failed`, `admin_audit_append_failed`, `lawindex_alias_glob_failed` 외 lawindex 4종. raw `"error", err` 스타일은 `slog.Any`로 통일.
- `internal/admin/handler_routes.go` — `admin_request_denied` Warn(path/method/status) 추가.

의도적 강등으로 판정해 유지한 것: `image_download_attempt`/`image_download_success`(2026-05-08 강등), `contextual_image_skipped`(2026-04-26 강등) — 이미지 1건당 다중 INFO 라인 노이즈 감소 목적이며, 호출 가시성은 `bot_message_received` + `answer_pipeline_stage`로 충분.

## 3. 2차 수정 — 전수 검수 후속 (`2938ad874`)

### 3.1 검수 방법론 4종

1. **운영 로그 ↔ 코드 교차 대조**: `logs/bot-chatbotgo.log` 전 구간(2026-03-17~06-04, 78개 이벤트)의 이벤트명·레벨·최종 출현 시점을 현재 코드(172개 이벤트)와 대조.
2. **git 전 이력 강등 스캔**: 575개 커밋의 diff에서 동일 이벤트의 레벨 변경(Info→Debug, Error→Warn 등) 전수 추출.
3. **로거 wiring 전수 점검**: 전 패키지 `Logger` 필드/파라미터의 composition root 배선, `slog.Default()` 폴백 시점.
4. **침묵 에러 경로 점검**: `_ =` 폐기, goroutine 무로그 반환, 핸들러 경계 silent return.

### 3.2 결과

- 레벨 강등 회귀: 전 이력에서 Info→Debug 5건(전부 기식별·처리됨), Error/Warn 하향 0건. **추가 회귀 없음 확정.**
- 코드에서 소실된 이벤트 15종: 전부 의도적 기능 제거/개명(prompt preparer 제거, lawbot retrieval 개편, nickname Iris SSOT 컷오버, sim checkpoint 개편 등)으로 확인.
- 침묵 에러 4건 수정:
  - `internal/bot/sessioncmd/session_catalog_commands.go` — `upsertSessionMetadataBestEffort` 무로그 스왈로우 → `session_metadata_upsert_failed` Warn.
  - `internal/app/app_law_prompts.go` — YAML 읽기/파싱 실패 → `law_prompts_read_failed`/`law_prompts_parse_failed` Warn, `law_index_unavailable`에 마지막 에러 첨부.
  - `cmd/bot/main.go` — `Run` 실패를 stderr 전용에서 `app_run_failed` `slog.Error`로 전환(파일 로그 잔존).
  - `internal/app/iris_dependency.go` — raw key-value 1건 `slog.Any` 정리.

## 4. 교차 검수 판정 — 독립 검수 3건 상호 반박

기준 커밋(`2938ad874`)에 대해 명제 "(a) 기능 호출·실패가 info 레벨에서 충분히 추적되고, (b) 침묵 에러 경로가 더는 없으며, (c) 로깅이 성능 문제를 일으키지 않는다"를 독립 검수 3건이 각자 판정한 뒤 결론을 교차 전달해 상호 반박·재검증했다.

### 4.1 명제별 최종 판정

| 명제 | 판정 | 근거 |
|---|---|---|
| (a) info 추적 충분성 | 부분동의 | 정상·실패 경로 대부분 추적. 단 command pool 포화/shutdown drain 시 ask·law·sim·image 드롭이 운영 레벨 비가시 |
| (b) 침묵 에러 부재 | 반대 (심각도 중) | `enqueueCommandJob` TrySubmit 실패 분기(`internal/bot/command_dispatch.go:180-189`)가 로그·메트릭 0으로 침묵 — 검수 3건 만장일치 코드 사실 |
| (c) 성능 무해 | 동의 (만장일치) | 5절 실측 참조 |

### 4.2 토론에서 생존한 발견

- **command queue full 침묵 + 오분류**: TrySubmit 실패 시 사용자에게 `bot.errors.generation_failed`가 전송되어 운영자가 큐 포화와 생성 실패를 구분 불가. failureLog(`send_*_queue_full_message_failed`)는 응답 전송 자체가 실패할 때만 기록되므로 큐 포화 사실은 어디에도 남지 않음. 운영 로그 8.4MB에서 `queue_full` 매칭 0건.
- **도달성**: 기본 BotPool Workers=10/QueueSize=100(=110 inflight) 대비 실측 피크 ask 분당 3건 — 정상 부하 포화는 희박. 단 (i) LLM stall 버스트(generation timeout 90s × 10 worker 블록), (ii) graceful shutdown drain(`StopAndWait` 후 pool closed → 전 인입 false)은 실재 시나리오.
- **메트릭 비대칭**: `ObserveBotAskAccepted()`가 enqueue **이전** 호출(`internal/bot/service_runtime.go:284`) — 드롭도 accepted로 집계. law는 enqueue 성공 후 호출로 정확(비대칭).
- **draw TrySubmit 포화는 메트릭만**: `internal/bot/draw/commands.go:107,152` — `ObserveDrawQueueFull()`만 있고 로그 없음. (quota/reserve 단계 포화 `commands.go:69`는 `bot.draw.queue_full` 메시지 보유.)
- **신규 침묵-에러 이벤트 5종 회귀 테스트 0건** — 검수 3건이 공통으로 꼽은 가장 견고한 발견. 재발 방지 장치 부재.
- **`newLogger` 동일 구현 2벌**: `internal/runtimekit/logger.go` ↔ `internal/app/app_logger.go` — 드리프트 위험.

### 4.3 토론에서 기각·격하된 주장

- "`admin_request_denied`가 전역 slog 의존이라 파일 로그 누락 가능" → 기각. `slog.SetDefault`가 prod 양 부트스트랩 경로(`app_logger.go:59`, `runtimekit/logger.go:57`)에서 항상 호출됨. 전역 의존 fragility로만 잔존.
- "lifecycle goroutine recover 필요" → 격하. `ListenAndServe` 단일 호출이라 panic 표면이 거의 없고 errCh로 가시화됨.
- "`hashForLog` SHA-256 인자 선평가" → 사실이나 실효 0(ask 분당 3건). P3.
- "`PendingLookupScopes` err 무로그" → 도달성 낮음(수신부에서 RoomID 빈 메시지 조기 차단), 읽기 nil은 안전 처리. P3.

## 5. 성능 판정 — 로깅 기인 이슈 없음

- 실측 로그율: 피크 분당 127줄(~2줄/초), 비스톰 최대 분당 85줄. `bot_message_received` 2.5개월 2,404건.
- 마이크로벤치: 로그 1줄 ~7.1µs/31 allocs(`AddSource:true`), AddSource 오버헤드 ~0.46µs/4 allocs. 지배 비용은 tint 포맷팅 + `runtime.Callers`이며 I/O 아님.
- 과거 폭주원이던 `member_identity_nickname_change_received`(29,701건)는 dedup 도입 리팩토링으로 소스 제거 — 재발 불가(신규 이벤트 `member_nickname_updated_received`는 4주 66건).
- 구조적 단서(미발현): `io.MultiWriter(os.Stdout, lumberjack)` + handler mutex 직렬화는 stdout이 느린 fd에 묶이면 전 로깅이 블로킹되는 구조. 현 데몬/컨테이너 환경에서는 발현하지 않음 — 조건부 P3.

## 6. 잔여 해결 플랜

### P1 — command queue full 가시화 (유일한 잔존 침묵 경로)

1. `internal/bot/command_dispatch.go:185` TrySubmit 실패 분기에 `command_queue_full` Warn(`command_kind`/`room`/`user_id`) + 전용 메트릭을 중앙 1곳 추가.
2. 호출부 5곳(ask `service_runtime.go:288`, law `law/handler.go:68`, sim `sim/commands.go:60,95,175`, image `image/question_async.go:31`)의 사용자 메시지를 `bot.errors.generation_failed` → 큐 포화 전용 키로 분리.
- 효과: shutdown drain·LLM stall 시 침묵 드롭 제거, 생성 실패와의 오분류 해소. 리스크: 낮음(빈발 포화 시 로그 폭증은 메트릭 우선으로 완화).

### P2

1. `ObserveBotAskAccepted()`를 enqueue 성공 분기로 이동(`service_runtime.go:284`) — law와 대칭화, 드롭 과대집계 제거.
2. draw TrySubmit 포화에 `draw_queue_full` Warn 병기(`draw/commands.go:107,152`).
3. 회귀 테스트: 신규 5종(`session_metadata_upsert_failed`, `law_prompts_read_failed`, `law_prompts_parse_failed`, `app_run_failed`, `admin_request_denied`) + `answer_pipeline_stage` Info 레벨 + 신설 `command_queue_full`에 slog capture 어서션(`quota_enforcer_test.go` 패턴 / `DecodeJSONLogLines` 하니스 재사용).
4. `newLogger` 중복 2벌 통합(import 사이클 확인 후).

### P3 — 정합성·조건부 (착수 선택)

- MultiWriter stdout 블로킹 방어(컨테이너 stdout 수집기가 느려지는 환경에서만 의미).
- `hashForLog` 지연 평가(`LogValuer` 또는 `Enabled` 가드) — 메시지율 수십 배 증가 시 착수.
- `PendingLookupScopes` 실패 Debug 1줄.
- admin `Handler`에 logger 주입(전역 의존 fragility 해소).
- `runStreamNotifiers`/ghost prune goroutine recover 래퍼(command pool 경로는 `queued_pool.go` `safeRun`이 이미 recover+Error 로깅).

## 7. 로그 컨벤션 (명문화)

이번 검수로 확정한 규칙. 위반 신설을 막기 위해 기록한다.

1. **이벤트명**: snake_case 단일 토큰(`bot_message_received`, `generation_failed`). 문장형 메시지 금지.
2. **필드**: `slog.Attr` 생성자(`slog.String`/`slog.Any` 등)만 사용. raw key-value 가변 인자 금지. 에러는 `slog.Any("error", err)`.
3. **레벨 정책**: 기능 호출·완료·운영자 행동 = Info / 회복 가능 실패·폴백·드롭 = Warn / 응답 실패·생성 실패 등 사용자 영향 실패 = Error / 고빈도 추적(이미지 다운로드 단계, plain 이미지 수신 등) = Debug.
4. **레벨 변경은 단독 커밋으로**: 레벨 강등·승격은 refactor에 섞지 않고 커밋 메시지에 명시한다(이번 사건의 직접 교훈 — `da13d4fb3`).
5. **failureLog 의미**: 사용자 응답 *전송 실패* 기록 전용이다. 도메인 실패(큐 포화, 생성 실패)는 별도 이벤트로 직접 로깅한다.
6. **에러 wrap 문자열은 별개**: `fmt.Errorf`/`errors.New`는 Go 표준(소문자 구문) 유지 — 로그 이벤트명 규칙의 적용 대상이 아니다.

## 8. 검증 기록

- 1차(`c90fd7598`): 40 files ±179/170, build·전체 테스트·lint 통과, 배포 후 기동 로그·실트래픽 `bot_message_received` 확인.
- 2차(`2938ad874`): 6 files +23/−10, build·전체 테스트·lint 통과, 배포 후 기동 확인(2026-06-04 18:00 KST).
- 교차 검수: 독립 판정 3건 → 상호 반박 1라운드 → 수렴. 유일한 우선순위 이견(P1 vs P2, 큐 포화 가시화)은 "수정 비용 낮음 + 침묵 경로 0 목표 완결" 근거로 P1 채택.
- 3차(P1·P2·P3 구현): TDD red-green으로 진행. `./scripts/build-go-binaries.sh` 통과(responsibility gate 포함), `./scripts/pre-commit-go-checks.sh` 통과, `go test -count=1 ./...` 50개 패키지 전부 ok, `golangci-lint run` 0 issues, `-race`(bot/draw/runtimekit/admin) 통과.

## 9. 잔여 플랜 처리 결과 (3차, 2026-06-04)

### P1 — command queue full 가시화 (완료)

- `enqueueCommandJob`(`internal/bot/command_dispatch.go`)에 `commandKind` 파라미터 추가, TrySubmit 실패 분기에서 `observeCommandQueueFull()` 1곳으로 `command_queue_full` Warn(`command_kind`/`room`/`user_id`) + 전용 메트릭 `chat_bot_command_queue_full_total` 기록.
- image lane의 중복 큐 로직(`image_adapter.go` 인라인 TrySubmit)을 중앙 `enqueueCommandJob`으로 통합 — image deps `EnqueueCommandJob`이 `(ctx, meta, task)`를 받도록 변경. 레인별 kind: `ask`/`law`/`sim`/`image`.
- 큐 포화 사용자 메시지를 `bot.errors.generation_failed` → 신설 `bot.errors.queue_full`로 분리(ask 1·law 1·sim 3·image 1, 총 6곳). draw는 기존 `bot.draw.queue_full` 유지.

### P2 (완료)

1. `ObserveBotAskAccepted()`를 enqueue 성공 분기로 이동(`service_runtime.go`) — law와 대칭, 드롭 과대집계 제거.
2. draw TrySubmit 포화 2곳(`draw/commands.go`)에 `draw_queue_full` Warn(`room`/`user_id`) 병기 — responsibility gate(메서드 40 제한) 때문에 패키지 함수 `logDrawQueueFull`로 구현.
3. 회귀 테스트(slog JSON capture + `DecodeJSONLogLines`):
   - `command_queue_full`: `internal/bot/command_queue_full_test.go` + `ask_command_test.go` 갱신
   - 레인별 큐 포화 응답 키: law/sim/image 패키지 테스트
   - `session_metadata_upsert_failed`: `sessioncmd/session_metadata_upsert_log_test.go`
   - `law_prompts_read_failed`/`law_prompts_parse_failed`: `app/app_law_prompts_log_test.go`(`t.Chdir` + 전역 logger 캡처)
   - `app_run_failed`: `cmd/bot/main.go`에 `reportAppRunFailure` seam 추출 + `main_test.go`
   - `admin_request_denied`: `admin/handler_denied_log_test.go`(주입 logger 경유)
   - `answer_pipeline_stage` Info 레벨: `service_pipeline_test.go` `TestAnswerPipelineStageLogsAtInfoLevel`
   - `draw_queue_full`: `draw_handler_async_errors_part2_test.go`
4. `newLogger` 2벌 통합: canonical은 `runtimekit.NewLogger`(export), `app`은 위임(`app_logger.go`). import 사이클 없음(app→runtimekit 기존 방향).

### P3 (완료)

- MultiWriter stdout 블로킹 방어: `runtimekit/logger_async_writer.go` — stdout lane을 drop-on-full 비동기 writer(큐 256)로 감싸 stdout fd 정체 시에도 파일 로깅·핸들러가 블로킹되지 않음. Close 시 잔여 드레인(2s 상한). 파일(lumberjack) lane은 동기 유지.
- `hashForLog` 지연 평가: `lazyHash`(`slog.LogValuer`) 도입 — `bot_message_received` `question_hash`, `generation_failed` `question_hash`, memberidentity `payload_hash` 3곳. 레벨 미달 레코드에서 SHA-256 선평가 제거, emit 출력은 기존과 동일(기존 해시 동일성 테스트 유지 통과).
- admin `Handler` logger 주입: `NewHandlerWithAuthorizer`에 logger 파라미터 추가(prod 유일 호출부 `app_routes.go`는 `a.logger` 전달), nil이면 `slog.Default()` 폴백 — 전역 의존 fragility 해소.
- goroutine recover 래퍼: `runtimekit.RecoverLogged`(`goroutine_panic_recovered` Error + stack) 신설, `answer/pipeline.go` stream notifier·`app_ghost_prune.go` ghost prune loop에 적용.
- `PendingLookupScopes` 실패 Debug: **이행하지 않음(근거 있는 기각)**. 현재 코드에서 `PendingLookupScopes`는 테스트 전용 — 라이브 경로(`pending_valkey.go` `Store`/`StoreWithKind`/`Take`)는 `PendingStoreKeys`/`PendingTakeScopes`를 사용해 에러를 wrap·전파한다. 스왈로우 경로가 운영에서 도달 불가하므로 로그 추가는 무의미. 함수 자체 제거는 별도 정리 항목으로 남김.

### 신설 관측 표면 요약

| 종류 | 이름 |
|---|---|
| 로그 이벤트 | `command_queue_full`(Warn), `draw_queue_full`(Warn), `goroutine_panic_recovered`(Error) |
| 메트릭 | `chat_bot_command_queue_full_total` |
| 메시지 키 | `bot.errors.queue_full` |
