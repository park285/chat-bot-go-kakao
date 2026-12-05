# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **프롬프트 가드 단일 실행과 캐시 축출:** 같은 입력을 한 번만 검사하도록 잡아 두는 진행 중 표시가 검사 중 패닉이 나면 지워지지 않고 남았고, 캐시가 가득 찬 뒤에는 새 항목마다 전체 항목을 훑고 임의의 항목을 버렸습니다(Go도 같음). 이제 진행 중 표시는 패닉에도 풀리고, 캐시는 삽입 순서를 따로 들고 있어 만료된 항목과 가장 오래된 항목부터 상수 시간에 버립니다. Fallback delta: none.
- **Valkey 클라이언트 생성 오류 분류:** 연결 정보 변환이나 TLS를 쓰지 않는 클라이언트 생성에서 난 오류도 `valkey CA file is not usable`로 보고했습니다. 이제 이런 오류는 `build valkey client`로 보고하고, CA 묶음으로 TLS 클라이언트를 만들 때만 인증서 오류로 봅니다. Fallback delta: none.
- **압축 뒤 영상 허용 판단과 교정 지표:** 생성 전 압축을 세 번 하고도 끝나지 않으면, 마지막 압축 전에 센 토큰 수로 영상 요청의 허용 여부를 정해 실제로 보낼 요청이 한도를 넘어도 보낼 수 있었습니다(Go도 같음). 이제 마지막 요청을 다시 세어 허용 한도 미만일 때만 보내고, 다시 센 결과도 입력 토큰 사전 계산 지표에 셉니다. 약속 교정 답이 출력 보호 검사에 걸리면 `chat_bot_answer_promise_correction_terminal_total{status="still_promise"}`로 세던 것을 새 `status="restricted"`로 셉니다. Fallback delta: none.
- **답변 출력 보호 범위:** 출력 보호 인덱스를 합성 직후의 메시지로 만들어, 그 뒤에 더하는 웹 검색 근거 지시문과 영상 지시문을 답변이 그대로 되풀이해도 막지 못했습니다(Go도 같음). 이제 공급자에 실제로 보내는 요청의 지시문으로 보호 인덱스를 만들고, 약속 교정을 거친 답은 교정 요청의 인덱스로 검사합니다. 지시문으로 보호 인덱스를 만들 수 없으면 지금처럼 웹 검색 근거 조회나 생성 전에 답변을 막습니다. 보호 인덱스 생성과 출력 검사는 Tokio 작업자 대신 blocking pool에서 실행합니다. Fallback delta: none.
- **`!주식` 큐 포화 안내:** 명령 대기열이 가득 차 `!주식` 작업을 받지 못하면 Go처럼 아무 안내 없이 넘어갔습니다. 이제 `!질문`과 같이 대기열 포화 안내를 보냅니다(방별 안내 창 적용). Fallback delta: none.
- **세션 메모리 패치 상한:** 패치 텍스트를 앞뒤 공백을 뺀 길이로 재던 탓에, 공백을 덧붙인 텍스트가 상한을 넘겨 저장됐습니다. 목표, 결정과 주제, 산출물의 종류·이름·값에는 상한이 아예 없었고, `evidence_turn_ids`는 병합할 때마다 늘기만 했습니다(Go도 같음). 이제 요약과 항목 텍스트는 저장되는 바이트 그대로 재어 상한(요약 6,000바이트, 항목 4,000바이트)을 넘으면 Go처럼 패치를 거절합니다. 새로 상한을 둔 필드가 4,000바이트를 넘으면 그 항목만 버리고 나머지 패치는 저장하며, 버린 수는 `session_memoryv2_patch_content_omitted` 로그의 `oversized_items`로 남깁니다. 근거 turn은 최근 32개만 남깁니다. Fallback delta: none.
- **작업 전 패닉 안내:** `!질문`·이미지 질문·`!주식` 작업이 부수 효과 전에 패닉하면, Go처럼 안내 없이 재시도하다 데드레터가 되었습니다. 이제 저장된 답장이 없으면 생성 실패 안내를 한 번 보내고 영구 종결합니다. 부수 효과가 생긴 뒤의 패닉은 저장된 답장을 먼저 전달하도록 지금처럼 재시도합니다. Fallback delta: none.
- **`!요약` 재시도 전달:** 실패 안내와 최종 요약이 같은 Iris 멱등 키를 써서, 시간 초과·패닉 안내 뒤 재시도가 만든 요약이 409로 거절되었습니다(Go도 같음). 이제 최종 요약은 별도 키로 보내 재시도에서도 전달됩니다. 최종 요약을 보내는 중에 작업 시간이 끝나면 요약이 이미 전달됐을 수 있으므로 실패 안내를 보내지 않고 재시도에 맡깁니다. Fallback delta: none.
- **큐 포화 안내의 Iris 멱등 키:** 큐 포화 안내가 메시지의 기본 답장 키를 써서, 재시도한 명령의 실패 안내나 오류 답장이 같은 키에 다른 내용으로 409 충돌이 나 전달되지 않았습니다(Go도 같음). 이제 큐 포화 안내는 `queue-full` 키로 보냅니다. 안내를 보내거나 방별 안내 창을 푸는 도중 처리가 중단되어도 예약한 안내 창을 다시 풉니다. Fallback delta: none.
- **보내지 않은 draw 오류 환불:** 이미지 생성·편집 요청을 공급자에 보내기 전에 난 오류(차단기 열림, 잘못된 요청, 미지원, 지시문 오류)를 Go는 `outcome_unknown`과 inbox `manual_review`로 남기고 과금을 유지했습니다. 이제는 `released`로 정산해 사용량을 돌려주고, 실패 안내와 남은 횟수를 보냅니다. 앞 시도를 보낸 뒤 재시도가 차단기에 막힌 경우는 공급자가 요청을 받았을 수 있으므로 계속 `outcome_unknown`입니다. Fallback delta: none.
- **`!팩콘` 이모티콘 명령의 Rust 이식:** r1.0.23·r1.0.24의 Go `!팩콘` 기능을 `chatbot/src/bot/emoticon`과 `bot/service/commands/emoticon.rs`로 옮겼습니다. 명령 문법, 목록·카테고리·미등록 키·레이트 리미트·오류 안내 문구, `EMOTICON_DIR`(비우면 `/app/state/emoticons`) 팩 구조와 `manifest.json` 검증, 인당 1분 2장 슬라이딩 윈도우, 방 루트 전송, `chat_bot_emoticon_*` 지표 이름과 라벨은 그대로입니다. 매니페스트 해석, 캐시 조회, 파일 읽기는 bounded blocking pool에서 실행합니다. 팩 밖을 가리키는 경로와 심볼릭 링크는 거절합니다. 매니페스트는 1 MiB, 항목 4096개, 카테고리 256개로 제한하고, 크기가 0인 이미지 파일은 오류로 처리합니다. 레이트 리미터가 추적하는 대상은 4096개로 제한합니다. 불투명 PNG는 이전처럼 JPEG(Q88)로 다시 인코딩해 10% 이상 작아질 때만 JPEG로 보냅니다. 인코더가 순수 Rust `jpeg-encoder`로 바뀌어 결과 바이트는 이전과 다릅니다. 디코드 전에 PNG 헤더로 4096×4096, 8 Mi 픽셀 상한을 확인합니다. Fallback delta: none.
- **Go 소스 제거:** `cmd/`, `internal/`, `go.mod`, `go.sum`, `scripts/*.go`, `scripts/verify/wire/*.go`를 지웠습니다. Rust가 읽는 SQL·마이그레이션·자산·시험 자료 186개는 내용을 바꾸지 않고 각 Rust 모듈 옆(`chatbot/src/**/queries/`, `chatbot/src/storage/statedb/migrations/` 등)으로 옮겼습니다. 저장 DB 스키마와 SQL 바이트는 같습니다. Iris 부하 측정과 프로필 이미지 점검은 `chatbot-tools http3-loadtest`·`iris-profile-media-smoke`가 맡습니다. TLA+ 모델의 COVERAGE 대응표는 Rust 함수와 경로로 다시 썼습니다.
- **빌드·배포·검사 경로의 Rust 전환:** 운영 이미지는 `deploy/docker/Dockerfile`이 Rust workspace를 `cargo auditable build --locked --release`로 `$BUILDPLATFORM`에서 `linux/arm64`·`linux/amd64`로 교차 컴파일해 만들고, 실행 image는 digest로 고정한 `gcr.io/distroless/cc-debian13`입니다. 각 바이너리는 의존성 목록과 빌드에 쓴 `Cargo.lock`의 SHA-256을 담으며, `scripts/chatbotgo-redeploy.sh`는 후보 이미지를 바인딩한 직후 호스트를 바꾸기 전에 `chat-bot`·`healthcheck`를 `scripts/lib/chatbotgo-binary-provenance.py`로 checkout의 `Cargo.lock`과 대조합니다. 일치하지 않으면 writer를 멈추기 전에 거절합니다. 이미지 빌드는 `chat-bot`·`healthcheck`가 GLIBC 2.39보다 새 버전을 요구하면 `readelf`로 잡아 실패합니다. 호스트 Go 빌드와 `go version -m` 검사, 개발용 `bot-workspace` target, `/app/build-modules.txt`는 없앴고 호스트 요구 도구는 `go` 대신 `python3`입니다. pre-push는 scan·formal·`chatbot-tools check-sql`·Rust 게이트·`cargo audit`·`cargo deny`를 실행하고, `ci`·`security` workflow도 Rust 검사로 바꿨습니다. 런타임 검증 스크립트는 고정한 Rust Alpine image에서 정적 musl `chat-bot`·`chatbot-tools`를 빌드해 씁니다. 수동 스모크 runner는 Rust 대응 테스트가 있는 `claude-live`·`openai-live`·`vertex-live`·`gemini-live`만 남겼습니다. Quadlet runtime 설정에서 Rust 봇이 읽지 않는 `GOMEMLIMIT`·`GOMAXPROCS`를 뺐습니다. Fallback delta: none.

## r1.0.25 - 2026-12-05

- **분석 비용 문자열을 정확한 10진 표기로 변경:** `GET /admin/analytics`의 `estimatedCostUsd`가 PostgreSQL 나눗셈의 표시 자릿수(유효숫자 16자리, 소수 최대 28자리)를 흉내 내지 않고, 비용 합계의 정확한 값을 끝자리 0 없이 씁니다(0은 `"0"`, 소수 최대 10자리). 비용 합이 0이거나 1.1e-8 USD 미만인 구간이 소수 28자리로 나가 Iris Console이 30일 조회를 `UPSTREAM_INVALID_RESPONSE`로 거절하던 문제를 고쳤습니다. PostgreSQL 비교 fixture의 비용 기대값은 같은 수치의 새 표기로 옮겼으며 값이 바뀐 항목은 없습니다. Fallback delta: none.

## r1.0.24 - 2026-12-04

- **`!팩콘` 이미지 캐시·동시성·I/O·관측성 개선:** `internal/bot/emoticon`의 인메모리 캐시를 `container/list`에서 침습형 이중 연결 리스트 기반 O(1) LRU로 교체하고, 바이트 상한(32 MiB)과 항목 수 상한(512건)을 함께 적용하며 구조체 키(`imageCacheKey`)로 조회 시 0-alloc을 달성했습니다. `Prepare`+`SelectPrepared` 통합과 `CategorySummary.Command`로 명령당 중복 `os.Stat`·후보 해석·`Catalog()` 호출을 제거하고 운영 조립에 2초 `stat` 점검 주기(`WithStatCheckInterval`)를 적용해 캐시 히트 조회 지연과 할당을 크게 줄였습니다. 팩 읽기(`packsMu`)·리로드/삭제 직렬화(`reloadMu` + 동일 파일 디스크립터 `file.Stat()`)·직전 선택 기록(`lastPickedMu`, 무할당 2-pass 선택) 락을 분리해 리로드·선택 경합과 삭제 팩 부활/stale 덮어쓰기를 막고, `WarmPack`의 `os.OpenRoot` 단일 재사용·대용량 스킵 후 후속 워밍, `inflight` 대기의 `ctx.Done()` 존중, PNG→JPEG 변환용 상한 2 MiB `sync.Pool` 버퍼 재사용을 도입했습니다. `observability.Metrics`에 `chat_bot_emoticon_cache_requests_total{path="request|prewarm",result="hit|miss"}` 등 `!팩콘` 전용 Prometheus 지표를 추가했습니다. Fallback delta: none.

## r1.0.23 - 2026-12-03

- **`!팩콘` 응답을 방 루트로 전송:** `handleEmoticonCommand`가 이식된 `ThreadID`나 기존 쓰레드 문맥을 복사본에서 제거한 뒤 이미지와 안내 텍스트(목록·카테고리·미등록 키·레이트 리미트·오류)를 전송하도록 변경하고, `!팩콘` 명령의 불필요한 쓰레드 응답 설정 조회를 건너뛰도록 했습니다. 호출자의 원본 `MessageContext`는 변경하지 않습니다. Fallback delta: none.
- **이모티콘 이미지 불투명도 검사 nil 방어:** `internal/bot/emoticon/optimize.go`의 `isOpaqueImage` 픽셀 순회 경로에서 `img.At(x, y)`가 `nil`을 반환할 때 역참조하지 않도록 가드를 추가했습니다. Fallback delta: none.
