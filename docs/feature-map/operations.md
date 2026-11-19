# 운영자 준비 상태와 정기 작업

운영자는 프로세스 생존과 작업 가능 상태를 구분하고, 자동 정리 뒤 남은 기록을 확인한다.

## 하위 기능

- 기동 전 DB 마이그레이션·worker profile·공급자 사전 점검, readiness 캐시 갱신, writer guard와 작업자 지표.
- 세션 목록의 유령 항목 정리, 멘션·분석·질문 usage·outbox·이미지 quota·inbox 보존 기간 정리, stale claim 회수, 대화 문맥 압축. 사용자가 보는 목록·사용량·다음 질문의 문맥에 영향을 준다.

## 사용자 경로

- 주 H3: `GET /health`, `/ready`, `/ready/runtime`, `/metrics`(선택). 진단 listener: `/metrics`, `/diagnostics/workers`; 별도 인증된 pprof listener: `/debug/pprof/`와 `cmdline`, `profile`, `symbol`, `trace`, 등록된 개별 프로필. [주 라우터](../../internal/app/app_routes.go) · [지표](../../internal/app/app_metrics_server.go) · [pprof](../../internal/app/app_pprof_server.go).
- `cmd/bot --check-worker-profile` 및 `--check-ai-providers`, `cmd/db-migrate`와 읽기 전용 `--verify`, `--check-database-transport runtime|migration`, `cmd/healthcheck`가 운영 CLI다. 단일 writer가 기동한 뒤 DB/Valkey의 예약 작업이 돈다. `scripts/systemd/chatbotgo-daily-log-rollup.timer`는 별도 호스트 타이머(00:05)다. 수동 종단 처리의 SQL 절차는 [inbox 운영 문서](../current/runbooks/webhook-inbox.md)를 따른다.

## verify 스크립트로 구동

```bash
scripts/verify/chatbotgo-runtime.sh api GET /ready/runtime '' 200 '"status":"ready"'
scripts/verify/chatbotgo-runtime.sh --released-db api GET /ready/runtime '' 200 '"status":"ready"'
GOWORK=off scripts/verify/chatbotgo-runtime.sh --installed-app "$CANDIDATE_IMMUTABLE_IMAGE_ID" preference
GOWORK=off scripts/verify/chatbotgo-runtime.sh --installed-app "$CANDIDATE_IMMUTABLE_IMAGE_ID" missing-db-default
```

각 명령은 격리된 새 DB를 만듭니다. 첫째는 신규 baseline, 둘째는 기존 고정 릴리스로 완료한 52행의 일반 수용을 검증합니다. 셋째는 로컬에 보존한 공식 v12.1.0 arm64 OCI와 현재 checkout의 정확한 후보 OCI에서 bot·migrator 바이너리를 가져옵니다(다른 아키텍처에서는 기존 binfmt 지원 필요). 실제 구 writer의 인증된 readiness, 자격 불일치 거부, 후보의 정지 전후 `--verify`, `ledger.before`와 `ledger.after`의 바이트 일치, 새 writer의 doctor·webhook·inbox·선호 설정을 확인합니다. 이때 후보의 일반 migration은 실행하지 않습니다. systemd job·mount·결과 불명 경계는 별도의 `go test ./scripts -run '^TestChatbotgoInstalledApp$'` fixture 대상입니다. 두 검증 모두 운영 배포가 아닙니다.

네 번째 명령은 별도의 격리 DB에서만 `0046`의 DB 기본값을 없애 `0ms`를 재현합니다. 후보의 `schema-refusal.log`, 기존 writer의 인증된 `incumbent.after-refusal`, 같은 52행 `ledger.before`/`ledger.after`, 복구되지 않은 `0ms`를 확인합니다. 신규 writer는 기동하지 않습니다.

`scripts/verify/chatbotgo-installed-writer.sh`는 kapu에서 시간 제한된 전용 delegated cgroup과 UDS의 사설 systemd manager로 writer 정책을 검증합니다. 기존 writer를 정지한 뒤 미사용 허가·사라진 부팅 상태로 새 manager를 시작해 boot target의 기동 거부를 확인합니다. 이어서 두 start가 같은 job으로 병합돼도 기동 횟수는 한 번인지, 실패 시 자동 restart 및 허가 재사용은 거절되는지, 수용 뒤에만 원래 restart가 복원되는지 실제 invocation·횟수로 대조합니다. 운영 서비스나 Podman을 호출하지 않습니다.

드라이버가 출력한 `evidence=` 디렉터리는 transient unit이 종료되어도 남습니다. 실패 시 `stages`의 scenario·stage·line·종료 코드부터 확인한 후 해당 `*.manager.log`(격리 manager 자체 stderr), `*.driver.stderr`, `*.start-jobs`와 `delegation`을 대조합니다. 외부 unit이 실행되지 못한 경우에는 `launcher.stderr`와 `fixture.journal`을 확인합니다.

## 함정

`/health`만으로 데이터·인증·worker 준비를 판정하지 않는다. 로컬 드라이버는 metrics/pprof 별도 리스너와 systemd를 열지 않으며 시계를 진행시켜 보존 기한·재시작·로그 롤업을 시험하지 않는다. 운영 자료나 배포 스크립트에 연결하지 않는다.
