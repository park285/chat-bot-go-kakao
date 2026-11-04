# 로그 롤링 정책

hololive-bot의 로그 롤링 기준을 동일하게 반영한 ChatBotGo 로그 보존·회전 정책. 2026-06-05 수립.

기준 출처(hololive-bot):
- compose json-file 앵커: `hololive-bot/deploy/compose/docker-compose.prod.yml` `x-logging`(5m/3), `x-app-file-log-env`(LOG_MAX_*)
- 파일 로그 구현: `shared-go/pkg/logging` (`EnableFileLogging*`, lumberjack + archive)
- 일일 롤업: `hololive-bot/scripts/logs/daily-rollup-logs.sh` + `hololive-daily-log-rollup.timer` (이 호스트에 설치·가동 중)

## 3계층 구조

| 계층 | 메커니즘 | 기준값 | 오버라이드 |
|---|---|---|---|
| 1. 컨테이너 stdout | podman `journald` 드라이버(Quadlet `LogDriver=journald`) | host journald 보존 정책, unit `LogRateLimitIntervalSec=30s`·`LogRateLimitBurst=20000` | Quadlet unit 수정 |
| 2. 앱 파일 로그 | `shared-go/pkg/logging` lumberjack — 일중 크기 안전판 | 활성 5MB 도달 시 회전, 백업 5개, 30일 보존, gzip 압축 | env: `LOG_MAX_SIZE_MB`(5) `LOG_MAX_BACKUPS`(5) `LOG_MAX_AGE_DAYS`(30) `LOG_COMPRESS`(true) |
| 3. 일일 롤업 | systemd timer `chatbotgo-daily-log-rollup.timer` (00:05 KST, `Persistent=true`) | `logs/*.log` → `logs/archive/<service>-YYYY-MM-DD.log.tar.gz` 압축 후 활성 파일 truncate, 30일 경과 아카이브 삭제 | unit env: `LOG_ROLLUP_FILES`, `LOG_ARCHIVE_RETENTION_DAYS` |

주 롤링은 계층 3(일일)이고, 계층 2는 하루 안에 5MB를 넘는 경우의 분할 안전판이다. lumberjack이 만든 `.gz` 백업은 `shared-go/pkg/logging`의 내부 archive 처리기(v1.27.0에서 `pkg/logging/internal/archive`로 내부화)가 `logs/archive/`로 이동·정리한다.

## ChatBotGo 적용 지점

- 로거: `internal/runtimekit/logger.go` → `logging.EnableFileLoggingWithOptions(AsyncStdout: true)` 위임.
  - stdout lane은 drop-on-full 비동기 writer(stdout fd 정체 방어, shared-go로 이관), 파일 lane은 동기.
  - SanitizeHandler(bearer 토큰·query secret·민감 키 마스킹)가 함께 적용된다.
  - 회전값이 0 이하면 부팅 에러(config validate + shared-go 이중 가드).
- env 로드: `internal/config/load_shared.go` `LOG_MAX_*` (hololive-shared와 동일 키·기본값).
- 인코딩: `LOG_FORMAT`(기본 `json`)이 `internal/runtimekit/logger.go`를 거쳐 stdout·파일 두 lane에
  동일하게 적용된다. v0.2.0 이전에는 이 인자가 logger 생성에서 버려져 값과 무관하게 text로 기록됐고,
  v0.2.0부터 기본값 json이 실제로 반영되므로 아카이브된 과거 로그와 신규 로그의 포맷이 다르다.
  허용 값은 `json`(기본)뿐이며 `text`를 포함한 그 외 값은 config validate에서 부팅을 거부한다
  (shared-go 로깅의 text 인코더 제거에 따른 JSON 단일 계약).
- Quadlet: application log rotation env(`LOG_MAX_*`)는 `chatbotgo-bot` unit(helper가 렌더링한 `bot-interpolated.env`)만 소유하며, `chatbotgo-postgres` unit은 container stdout의 journald 설정만 소유한다.
- 타임스탬프 KST는 코드 변환이 아니라 `deploy/docker/Dockerfile`의 `ENV TZ=Asia/Seoul`(+운영 Quadlet `TZ`)로 보장한다.

## 운영 절차

설치(1회, sudo 필요):

```bash
sudo cp scripts/systemd/chatbotgo-daily-log-rollup.{service,timer} /etc/systemd/system/
sudo systemctl daemon-reload
sudo systemctl enable --now chatbotgo-daily-log-rollup.timer
```

검증:

```bash
systemctl list-timers chatbotgo-daily-log-rollup.timer
LOG_ROOT=$(pwd)/logs LOG_ROLLUP_DATE=$(date -d yesterday +%F) scripts/logs/daily-rollup-logs.sh once  # 수동 1회
ls -la logs/archive/
```

## 배포 전제

`internal/runtimekit/logger.go`가 shared-go의 `EnableFileLoggingWithOptions`(신규 API)를 사용하므로, 프로덕션 Docker 빌드(`GOWORK=off`)는 shared-go 신규 태그 push 후 `go.mod` bump가 선행되어야 한다. 로컬 빌드·테스트는 `go.work` 경유로 즉시 동작한다.
