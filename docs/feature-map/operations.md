# 운영자 준비 상태와 정기 작업

운영자는 프로세스 생존과 작업 가능 상태를 구분하고, 자동 정리 뒤 남은 기록을 확인한다.

## 하위 기능

- 기동 전 DB 마이그레이션·worker profile·공급자 사전 점검, readiness 캐시 갱신, writer guard와 작업자 지표.
- 세션 목록의 유령 항목 정리, 멘션·분석·질문 usage·outbox·이미지 quota·inbox 보존 기간 정리, stale claim 회수, 대화 문맥 압축. 사용자가 보는 목록·사용량·다음 질문의 문맥에 영향을 준다.

## 사용자 경로

- 주 H3: `GET /health`, `/ready`, `/ready/runtime`, `/metrics`(선택). 진단 listener: `/metrics`, `/diagnostics/workers`; 별도 인증된 pprof listener: `/debug/pprof/`와 `cmdline`, `profile`, `symbol`, `trace`, 등록된 개별 프로필. [주 라우터](../../internal/app/app_routes.go) · [지표](../../internal/app/app_metrics_server.go) · [pprof](../../internal/app/app_pprof_server.go).
- `cmd/bot --check-worker-profile` 및 `--check-ai-providers`, `cmd/db-migrate`와 `--check-database-transport runtime|migration`, `cmd/healthcheck`가 운영 CLI다. 단일 writer가 기동한 뒤 DB/Valkey의 예약 작업이 돈다. `scripts/systemd/chatbotgo-daily-log-rollup.timer`는 별도 호스트 타이머(00:05)다. 수동 종단 처리의 SQL 절차는 [inbox 운영 문서](../current/runbooks/webhook-inbox.md)를 따른다.

## verify 스크립트로 구동

```bash
scripts/verify/chatbotgo-runtime.sh api GET /ready/runtime '' 200 '"status":"ready"'
```

빈 DB에 실제 migrator 적용, fake 공급자에 사전 점검, 관리자 인증 뒤 같은 빌드의 런타임 준비 상태를 읽는다. `migration.log`, `provider-check.json`, `doctor.json`, `api-response.txt`를 비교한다.

## 함정

`/health`만으로 데이터·인증·worker 준비를 판정하지 않는다. 로컬 드라이버는 metrics/pprof 별도 리스너와 systemd를 열지 않으며 시계를 진행시켜 보존 기한·재시작·로그 롤업을 시험하지 않는다. 운영 자료나 배포 스크립트에 연결하지 않는다.
