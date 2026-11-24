# 운영자 준비 상태와 정기 작업

운영자는 프로세스 생존과 작업 가능 상태를 구분하고, 자동 정리 뒤 남은 기록을 확인한다.

## 하위 기능

- 기동 전 DB 마이그레이션·worker profile·공급자 사전 점검, readiness 캐시 갱신, writer guard와 작업자 지표.
- 세션 목록의 유령 항목 정리, 멘션·분석·질문 usage·outbox·이미지 quota·inbox 보존 기간 정리, stale claim 회수, 대화 문맥 압축. 사용자가 보는 목록·사용량·다음 질문의 문맥에 영향을 준다.

## 사용자 경로

- 주 H3: `GET /health`, `/ready`, `/ready/runtime`, `/metrics`(선택). 진단 listener: `/metrics`, `/diagnostics/workers`; 별도 인증된 pprof listener: `/debug/pprof/`와 `cmdline`, `profile`, `symbol`, `trace`, 등록된 개별 프로필. [주 라우터](../../internal/app/app_routes.go) · [지표](../../internal/app/app_metrics_server.go) · [pprof](../../internal/app/app_pprof_server.go).
- `cmd/bot --check-worker-profile` 및 `--check-ai-providers`, `cmd/db-migrate`와 읽기 전용 `--verify`, `--check-database-transport runtime|migration`, `cmd/healthcheck`가 운영 CLI다. 스키마가 준비돼도 `chatbot_valkey_cutover` 영수증이 없거나 미완료이면 writer를 시작하지 않는다. [이관 CLI](../../cmd/bot/main.go)와 [영수증 처리](../../internal/app/app_state_cutover.go)가 별도 단계다. `scripts/systemd/chatbotgo-daily-log-rollup.timer`는 별도 호스트 타이머(00:05)다. 수동 종단 처리의 SQL 절차는 [inbox 운영 문서](../current/runbooks/webhook-inbox.md)를 따른다.

## verify 스크립트로 구동

```bash
scripts/verify/chatbotgo-runtime.sh cold-start
scripts/verify/chatbotgo-runtime.sh --released-app cold-start
scripts/verify/chatbotgo-runtime.sh --released-db cold-start
scripts/verify/chatbotgo-runtime.sh --installed-app "$CANDIDATE_IMMUTABLE_IMAGE_ID" cold-start
scripts/verify/chatbotgo-runtime.sh --installed-app "$CANDIDATE_IMMUTABLE_IMAGE_ID" missing-db-default
bash scripts/verify/chatbotgo-lineage.sh
```

각 명령은 전용 DB·캐시·암호·CA를 만들며 원격 Podman·운영 자격·환경 파일을 사용하지 않는다. `--released-app`은 기존 r1.0.0 바이너리와 checkout에서 빌드한 후보를 PostgreSQL에 직접 연결한다. PgBouncer는 필요 없다. 로컬 r1.0.0 이미지의 태그와 revision을 확인하고, 실제 TLS/SCRAM 세션에서 `SYSTEM_USER`를 대조한다. `--installed-app`은 설치된 후보 이미지 검증 경로다. 깨끗한 checkout과 일치하는 후보 `sha256:<64자리>` OCI가 필요하며 runtime도 PostgreSQL에 직접 연결한다. v12.0.1 migrator는 과거 52행 원장을 만드는 데만 사용한다(arm64 실행 지원 필요).

- **신규:** 빈 DB에 `0055`와 `0056`–`0060`을 실행한다. `pending_fresh`에서 writer 기동 거절을 확인하고 실제 `chat-bot --import-valkey-state --fresh-install`로 `fresh` 영수증을 받아야 한다.
- **기존 DB:** 후보는 52개 원본 파일명과 적용 시각을 그대로 보존하고 다섯 증분만 실행해야 한다. `pending_legacy`에 `--fresh-install`을 쓰는 시도는 거절이 정상이다. `--released-db`에는 구 앱이 없으며 격리 AOF primary에 미디어·감사·차단 카운터·nonce 표본을 심는다. `--source-run-id`는 이 primary의 `INFO server`에서 읽은 소문자 40자리 값이다. 다른 ID, 틀린 이관 암호, 남은 구 writer guard, 완료된 이관을 다시 요청하는 경우도 각각 거절해야 한다.
- **설치된 앱:** r1.0.0 writer가 먼저 실제 질문과 고정 명령을 처리한다. 설치된 migrator의 정지 전후 52행 head 영수증이 같고 후보의 정지 전 head 검사가 정확히 `0056` 보류로 거절돼야 한다. 프로세스 세대 종료·구 자격의 guard 쓰기 거부 후에만 후보를 적용한다. 57행 head 확인과 이관을 마친 뒤 원본 Valkey를 새 빈 컨테이너로 교체한다. `preference`도 같은 전환을 거쳐 선호 설정을 검증하지만 질문·고정 시나리오는 `cold-start`에서만 구동한다.

`ledger.before`·`ledger.after`, `cutover.before.json`·`cutover.after.json`, `source.samples`·`imported.samples`을 대조한다. 설치 앱의 `cold-start`는 정지한 원본의 `source.turns`와 이관된 `imported.turns`의 내용·순서도 비교한다. `valkey-generations`의 서로 다른 두 run ID, [스레드 문맥](sessions.md), [중복 영수증](admission.md)까지 확인한다. 이관기는 합성 TLS CA와 writer와 다른 읽기 전용 계정의 비밀번호 파일을 사용한다. `import-write-refusal`, `import-auth-refusal.log`, `source-writer-fenced`는 각각 이관 계정의 쓰기, 잘못된 암호, 퇴역 writer 자격의 거절을 기록한다. `chatbotgo-lineage.sh`는 별도로 실제 release 스키마·신규 스키마·권한, 원본 영수증, 채워 둔 애플리케이션 행과 시퀀스, 증분 후 재기동 무변경을 대조한다. 스키마 검증만으로 데이터 이관을 수납하지 않는다.

`missing-db-default`는 격리 DB의 `0046` 기본값을 없애 `0ms`를 재현한다. `trust-migrator`, `trust-runtime`은 각각 한 role의 인증에만 trust를 주입한다. 거절 이유, 구 writer의 인증된 `incumbent.after-refusal`과 동일 프로세스 세대, 그대로인 52행 원장을 확인한다. 후보를 기동하거나 DB를 수리하지 않는다.

`scripts/verify/chatbotgo-installed-writer.sh`는 kapu에서 시간 제한된 전용 delegated cgroup과 UDS의 사설 systemd manager로 writer 정책을 검증합니다. 기존 writer를 정지한 뒤 미사용 허가·사라진 부팅 상태로 새 manager를 시작해 boot target의 기동 거부를 확인합니다. 이어서 두 start가 같은 job으로 병합돼도 기동 횟수는 한 번인지, 실패 시 자동 restart 및 허가 재사용은 거절되는지, 수용 뒤에만 원래 restart가 복원되는지 실제 invocation·횟수로 대조합니다. 운영 서비스나 Podman을 호출하지 않습니다.

드라이버가 출력한 `evidence=` 디렉터리는 transient unit이 종료되어도 남습니다. 실패 시 `stages`의 scenario·stage·line·종료 코드부터 확인한 후 해당 `*.manager.log`(격리 manager 자체 stderr), `*.driver.stderr`, `*.start-jobs`와 `delegation`을 대조합니다. 외부 unit이 실행되지 못한 경우에는 `launcher.stderr`와 `fixture.journal`을 확인합니다.

## 함정

성공은 `exit-codes.txt`의 `drive=0`과 `cleanup=0` 모두가 있어야 한다. `/health`나 컨테이너 기동만으로 판정하지 않는다. 표본은 한 방·사용자·스레드의 질문 두 개와 고정 하나, 합성 draw/observed 레코드·감사 이벤트·카운터·nonce다. 전체 데이터량, TTL 경계·압축 세그먼트·대용량 첨부, 실제 모델/카카오 전달, 다중 writer 장애, 운영 ACL·Sentinel·백업·systemd 배포는 이 명령이 검증하지 않는다. 원본이나 이미지가 없거나 검사가 실패하면 해당 경로는 미검증이다.
