# Deploy Assets

## Docker

- `docker/Dockerfile`: checksum-verified production target `bot` and explicit sibling-source development target `bot-workspace`. Production Compose always selects `bot`; `bot-workspace` requires manually supplied `shared_go_workspace` and `iris_client_go_workspace` contexts.

## Compose

- `compose/infra.yml`: shared infrastructure only (`valkey`, `postgres`).
- `compose/chatbotgo.yml`: production ChatBotGo lane (`bot-chatbotgo`) that joins the infra network.

Valkey 기본 이미지는 Hololive의 공통 recipe로 빌드하는
`iris-stack-valkey:9.1.3-zlib1.3.2-r1`입니다. `RESTORE` 서버 중단 결함 수정과
기존 musl·zlib·CA bundle 고정값을 함께 유지합니다. Valkey만 업데이트할 때는
현재 배포 설정에서 해당 서비스만 교체하며 PostgreSQL·앱·미적용 정책을
함께 전환하지 않습니다. 지속성이 꺼진 현재 구성에는 세션 원본도 있으므로,
재생성 전에 쓰기 중지와 승인된 메모리 상태 보존 절차가 필요합니다.

The production metrics listener binds inside the container and requires a bearer token of at least 32 bytes. By default, Compose reads it through `CHATBOTGO_METRICS_AUTH_TOKEN_FILE=/run/chatbotgo/certs/metrics-auth-token`; health and readiness endpoints remain on their existing listeners and do not use this token.

`cmd/bot` requires `/run/chatbotgo/worker-profile/stack-worker-profile.json`. Compose binds only the dedicated host directory `/etc/stack-secrets/chatbotgo/worker-profile`, read-only with missing-source creation disabled. Atomic replacement of the file is visible through this directory mount; the running process still loads it only at startup. The redeploy script validates the exact candidate image/profile before stopping the bot. Credentials retain their separate certs/secrets/vertex mounts; the bot never receives the migrator directory or the whole secret root.

AI 설정은 [직접 API 일괄 전환](../README.md#직접-api-설정-일괄-전환) 계약을 따릅니다. `CLIPROXY_*`와 `CHAT_PROVIDER=cliproxy`를 새 바이너리와 함께 사용할 수 없으며 자동 변환·호환 경로는 없습니다. OpenAI 답변 또는 활성 draw에는 `OPENAI_API_KEY[_FILE]`, DeepSeek 답변에는 별도의 `DEEPSEEK_API_KEY[_FILE]`가 필요합니다. native-only·draw 비활성은 이 두 키를 요구하지 않습니다.

재배포 preflight는 검증된 immutable 후보 이미지의 `/app/chat-bot --check-ai-providers`를 기존 bot 중지·인프라 변경 전에 실행합니다. 실제 Compose가 주석·변수 보간·환경변수 우선순위를 해석한 결과와 컨테이너의 secret mount를 `config.LoadBot()`으로 읽으며, canonical worker profile의 draw 활성 상태에 따라 필요한 공급자의 공식 HTTPS models endpoint만 인증 검사합니다. 호스트에서 Go 소스를 컴파일하거나 모듈을 내려받지 않으므로 `--no-build`는 이미지 내부 바이너리로 검증합니다. 기존 이미지 provenance 검사의 `go version -m`용 Go 도구는 계속 필요합니다.

공급자별 요청 제한은 전체 5초, 연결·TLS handshake 각각 2초이며 재시도나 redirect는 허용하지 않습니다. 인증 실패 시 응답 본문·키를 출력하지 않고 배포를 중단합니다. 이 검사는 생성·편집 모델의 가용성과 비용을 검증하지 않습니다. 운영 키·모델·환경변수 전환과 배포는 별도 승인 대상입니다.

2026-10-23 09:58 KST에 kt032를 `f07ca6c7d54e20f90084aca9548f01acfcdadd9b`의 `release-f07ca6c7d54e-r1` 이미지로 전환했습니다. 기존 eMudhra CA 차단 bundle·실행 설정을 보존한 amd64 후보를 kapu에서 빌드·검증하고 전송했으며 원격 빌드는 없었습니다. 승인된 `common.env`·`bot.env` 이관 후 후보의 공식 OpenAI models 인증, H3 health/readiness, 인증된 `/ready/runtime`, metrics의 무인증 401·인증 200, 기존 worker profile hash 일치를 확인했습니다. 실행 환경의 `CLIPROXY_*`는 0개이며 일반 답변의 Vertex 모델과 그림 모델·timeout·프로필은 바꾸지 않았습니다. PostgreSQL·Valkey는 기존 보안 이미지를 유지했고 재생성되지 않았습니다. 유료 생성·메시지 발송 스모크는 하지 않았습니다.

당시 공유 infra 설정의 immutable ID를 유지하기 위해 배포 호출에는 정본 `POSTGRES_IMAGE=iris-stack-postgres:18.6-gosu-abfbf36aa6e8db5967697d0a8bca82d3c2c9c2b8`를 명시했습니다. 이 태그가 실행 중인 보안 이미지와 같은 ID임을 먼저 확인했고, helper의 provenance·전환 검사가 이를 다시 검증했습니다. `ALLOW_PG_IMAGE_SWAP`은 사용하지 않았습니다.

첫 직접 API 전환 당시의 직전 복구 이미지는 CA 차단을 포함한 `release-c25aee241d97-r2`였습니다. 아래 후속 배포 후 현재·직전 두 release만 남기는 보존 정책에 따라 해당 태그를 양 호스트에서 제거했습니다. 더 오래된 proxy 기반 바이너리를 복구하려면 검증된 이미지 재준비, 전용 proxy의 명시적 재활성화, 구형 AI 설정 이름·키 파일 참조 복원을 함께 승인받아야 합니다. 비밀값 없는 이전 설정 자료는 kapu의 `/home/kapu/work/releases/chatbotgo-direct-ai-f07ca6c7d54e/rollback-ai-settings.json`에 보존했습니다. 이미지나 구 설정만 되돌려서는 복구되지 않습니다.

### 전용 CLIProxy 퇴역 — 2026-10-23

제공된 `local://dedicated-proxy-retirement-results.json`과 `local://proxy-retirement-consumer-health.json`의 완료 기록에 따르면 kapu·kt032 양쪽의 `cliproxy-chatbotgo-compose.service`는 disabled·inactive(dead)이며, 전용 컨테이너와 8788 listener는 각각 0개입니다. 전용 bind 데이터·설정·이미지·launcher는 복구용으로 보존했습니다. kapu의 공유 8787과 공개 API는 그대로 유지하며, 다른 봇 컨테이너는 재생성하지 않았습니다. 제공된 후속 상태 기록은 ChatBotGo·TwentyQ의 healthy 및 health/readiness 성공, Hololive 내부 readiness 성공, 공유 공개 API health `ok`를 보고합니다. 이는 기존 관측 기록이며 이 문서 수정에서 다시 조회하거나 유료 생성·메시지 발송을 한 결과가 아닙니다.

2026-10-23 13:29 KST에 후속 정리 revision `a4efff5edf9cffe9722a9a04a2b36f9d1f3c7a75`를 kt032에 배포했습니다. 영상 full-static 초안은 폐기했고 기존 정책을 유지하며 실패 안내 문구·grounding 테스트 fixture만 독립적으로 반영했습니다. kapu의 전체 게시 게이트(PostgreSQL 통합·generation 포함 race·lint·NilAway·취약점 검사)와 실제 메시지 로더 스모크를 통과한 소스로 이미지를 만들었습니다. 기존 CA bundle·런타임 설정·source layer 보존과 이미지 안 메시지 파일 일치를 확인한 뒤 원격 no-build helper로 적용했습니다.

배포 후 실제 H3 health/readiness, 무인증 `/ready/runtime`의 401과 관리자 인증 성공, 배포된 메시지 로더, metrics의 무인증 401·인증 200, loaded/source worker profile hash 일치를 확인했습니다. 기존 모델·timeout·프로필과 CA 차단을 유지했으며 PostgreSQL·Valkey는 재생성하지 않았습니다. 기동 이후 새 오류는 관측되지 않았고 유료 생성·메시지 발송은 하지 않았습니다.

현재 `release-a4efff5edf9c-r1`과 직전 `release-f07ca6c7d54e-r1`을 양 호스트에 보존합니다. 즉시 롤백은 `f07ca6c7d54e` checkout·이미지와 현재 직접 API 설정을 사용하므로 전용 proxy 재기동이 필요하지 않습니다. 운영 코드나 실패 경로의 신규 fallback은 없습니다.

Use repository scripts for operational restarts:

```bash
./scripts/chatbotgo-redeploy.sh
```

For direct read-only/status or local Compose operations, use the canonical wrapper so non-secret topology
and runtime identity are derived and validated consistently:

```bash
./scripts/chatbotgo-compose.sh --infra ps
./scripts/chatbotgo-compose.sh ps bot-chatbotgo
```

## Prepared database and cache policy (not deployed)

These source changes do **not** authorize production migration, sync, recreation, HBA reload or policy activation. The normal redeploy command will activate the prepared infrastructure flags and run new migrations; do not run it against production until the prerequisites below are approved. Keep the previous image, Compose files and compatible profile as one rollback unit.

### Worker-profile path migration (W-17)

Before using this Compose layout, the secrets owner must prepare the following approved move, not copy credentials into a new tree:

- Master: `/home/kapu/work/stack-secrets/hosts/kt032/chatbotgo/stack-worker-profile.json` → `chatbotgo/worker-profile/stack-worker-profile.json` under the same host master.
- Host: `/etc/stack-secrets/chatbotgo/worker-profile/stack-worker-profile.json`; container: `/run/chatbotgo/worker-profile/stack-worker-profile.json`.
- In `/home/kapu/work/stack-secrets/hosts/kt032/manifest`, replace the old file row with the new relative file path and add the `chatbotgo/worker-profile` directory row. Prepared metadata is directory `0750 root:chatbotgo-runtime`, file `0640 root:chatbotgo-runtime`; encode the verified numeric runtime group GID in the manifest's `<mode> <uid> <gid> <relative-path>` format. Do not guess a GID or change existing credential rows. The wrapper already resolves this runtime group.
- This directory contains only the profile, not env files, credentials, symlinks to credentials, or private keys. Preserve the directory inode when atomically replacing its profile file. Separately approve master/manifest edits and scoped sync; none were performed here.
- Validate the selected image with the new path and a compatible profile, and rehearse atomic file replacement in a disposable bind mount. Rollback must select the prior compatible image/profile/layout together; an old image alone is insufficient. Remove the obsolete source/manifest path only as part of the approved paired cutover.

### PostgreSQL transport and session policy (D-03/D-06/D-07/D-14)

- Redeploy invokes `/app/db-migrate --check-database-transport runtime` in the bot service and `--check-database-transport migration` in the migrator service, before stopping anything. Both image targets already contain this binary. This path reads only the selected database credential with existing inline/file conflict semantics, uses `pgxdb.ParseConfig`, and checks the actual TLS config and loaded CA. It does not connect, run migrations or load the bot profile. Parser/CA failures omit DSNs and paths. Existing shell endpoint checks still require a single direct `postgres:5432` URI and reject routing overrides; quoted env values and migrator-only secret-file handling are unchanged. No multi-host or keyword-DSN deployment policy expansion is implied by the shared parser accepting those forms.
- Both credentials must explicitly select `sslmode=verify-full` and a readable, approved `sslrootcert` under the existing certs mount. Parsing rejects plaintext fallback, CA-less TLS and hostname-unverified TLS. Activation additionally needs real TLS authentication/SAN validation for `postgres` and any exporter network identity; config validation alone does not prove the server certificate or credentials work.
- `compose/pg_hba.conf` retains local socket `postgres` administration/bootstrap and `iris_db_nightly`, allows TLS/SCRAM TCP for `chatbot_runtime`, `chatbot_migrator` and `postgres_exporter`, and rejects other TCP access including physical replication. The health probe retains loopback runtime access with explicit TLS and `chatbotgo-postgres-health` identity. Preserve an authorized admin socket recovery session during a later HBA cutover. Existing database ownership, runtime CREATE rejection and migrator SET ROLE rejection remain in `01-init-chatbot-roles.sh`; no credentials were merged.
- Migration **0046_database_idle_transaction_timeout.sql** sets the dynamically quoted current database's `idle_in_transaction_session_timeout=5min` as owner. This is a backstop for **new sessions**; refresh pools after approved migration. Runtime statement timeout and migrator command/advisory/session budgets remain independent; no new global lock timeout is introduced.
- Server command flags prepare TCP keepalive **60s/10s/6**. No `tcp_user_timeout`, WAL, logging or work_mem change is included. Recreation affects all clients and requires separate approval.
- Compose provides `PGAPPNAME=chatbotgo-bot` and `chatbotgo-migrator`. DSN application-name overrides must not erase those identities; per-pool metadata/quota attribution belongs to the runtime pool configuration. Exporter/nightly identities remain with their existing external owners. `application_name` does not split pg_stat_statements query identities.

### Connection budget (D-08)

`max_connections=100` makes the existing intended ceiling explicit, not larger. With default `superuser_reserved_connections=3` and `reserved_connections=0`, ordinary slots are 97. Confirm those reserve values during authorized rollout. Source defaults are metadata pool **8** + quota pool **4** (one bot process), migrator **1**, exporter planned **1**, nightly maximum **2**, and transient health probe **1** = **17** ordinary slots, leaving **80** before bounded maintenance/operator connections. This is a planning inventory, not a production measurement or enforced role-limit claim. Budget ordinary maintenance/admin sessions from that remainder and retain the three emergency superuser slots; do not double count the two runtime pools as one.

Reconcile actual pool overrides, exporter concurrency, nightly limits, deployment overlap, and maintenance concurrency before activation. Keep the single-writer bot topology. Capture representative connection peaks, pool acquire wait/cancellation and settlement latency before changing pool or role limits; worker count is not a valid pool-size equation. Preserve 4GiB container memory, 1GiB shared buffers and current work_mem: 100 connections do not imply 100 simultaneous memory-heavy queries are safe. Review per-operation sort/hash/parallel-worker memory plus backend and maintenance overhead rather than treating work_mem as a per-connection cap.

### Valkey noeviction candidate (D-11)

Source prepares `noeviction`, retaining **448MiB maxmemory / 512MiB container limit**, persistence settings and the single existing instance. This is **not yet a validated production memory policy**. The nominal 64MiB gap is not evidence of sufficient RSS/allocator/client-buffer headroom. Writer guard, nonce/dedup and session/usage state share the instance; a different database number does not isolate eviction or memory.

Before rollout, retain dated evidence covering representative peaks and TTL/retry cycles: used_memory/peak/dataset/overhead, used_memory_rss and fragmentation, client/output buffers, key count and expiration rates, evicted_keys, rejected/OOM commands, container memory peak/OOM/restarts, workload/concurrency and collection coverage. Demonstrate that these fit both caps with a reviewed reserve; do not blindly raise either cap. Prove existing-stack alert coverage for memory-to-maxmemory **and** container/RSS headroom, absent/stale exporter data and OOM/write errors, with owner, labels, thresholds, pending duration, delivery route and a delivered test alert recorded. Alert deployment/coverage evidence is a rollout prerequisite, not claimed by this repository.

**Activation blocked — 2026-10-18 supplied parent inspection:** Prometheus queries for `redis_memory_used_bytes`, max-memory and RSS metrics, and the 30-day `evicted_keys` window returned empty vectors. A bounded existing-rule search found `HostOOMKilled` but no Redis/Valkey memory/noeviction alert owner. Empty vectors do not prove low memory usage or zero eviction; a host OOM alert does not prove advance warning or write-failure coverage. Establish actual target coverage and the memory/alert evidence above before activation. This evidence was supplied by the coordinating inspection; no production probe was run by this source change.

Local preparation now includes the bounded in-process numeric sampler and existing-stack Prometheus/Grafana rules. A real 4MiB Valkey smoke verified OOM write rejection without losing the existing coordination lease, RESP3 INFO handling, HTTP metric omission on a 2s query timeout, recovery, and sampler-before-client shutdown. The 17 source and generated-query PromQL timelines cover thresholds, initial positive counters, resets, observation outages and recovery; generated healthy samples are explicit zeroes. This is not production peak/RSS headroom evidence, a live Grafana evaluation, or a delivered alert. Those activation prerequisites remain.

At the cap, **new writes can fail** rather than evict coordination state. Exercise a disposable small real Valkey instance: fill to OOM, confirm existing guard/nonce keys are not evicted, guard acquisition/renewal remains fail-closed, and session/usage writes return failures rather than success. Health PING alone does not prove write availability. No fallback to eviction, second instance dependency, DB-number isolation claim or automatic retry is added. Obtain separate approval to activate this policy after memory and alert evidence is accepted.

### Historical pricing and index retirement (D-24)

Analytics SQL bounds each model's price at the next `since` (inclusive start, exclusive end); the Go estimator selects the latest effective price without sorting/copying the table per observation. Persisted cost/version remain immutable; only eligible unpriced historical rows are estimated. Tests cover version boundaries, reversed price order, other models, unchanged saved receipts, overflow/search-partial cases and equal observation counts across summary/series/groups.

Migration **0047_drop_mention_digest_active_return.sql** is a standalone `DROP INDEX CONCURRENTLY IF EXISTS public.idx_mention_digest_claims_active_return`; applied migration history remains unchanged. Guarded audit evidence supplied to this work identifies it as nonunique, valid and zero-scan over a long statistics window. The new migration is local preparation only, not a live drop authorization. Reconfirm dependencies/workload window and retain a reviewed recreation definition before any later approved operational drop.

Historical spill evidence uses `$1::jsonb`; current owner SQL uses `$4::jsonb`. Their source/build attribution remains unresolved. Measure corrected current SQL with synthetic representative binds using EXPLAIN (ANALYZE, BUFFERS, SETTINGS) before considering transaction-local work_mem; no speculative memory setting is included.

### Verification handoff

Local integration exercised the affected and full Go race suites with owned PostgreSQL, real runtime/migrator/exporter verify-full authentication, rejected plaintext/other-role/replication connections, admin/nightly socket access, and owner-applied migration 0046 with a fresh runtime session reporting 5min. Actual runtime pools exposed distinct application names and acquired/released transitions over HTTP. Synthetic Compose/deploy fixtures, current profile CLI, capped Valkey recovery and alert-expression timelines also passed. These results do not authorize production cutover or replace the production memory, alert-delivery and release/pin prerequisites above.
