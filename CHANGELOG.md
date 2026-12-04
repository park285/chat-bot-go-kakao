# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

## r1.0.25 - 2026-12-05

- **분석 비용 문자열을 정확한 10진 표기로 변경:** `GET /admin/analytics`의 `estimatedCostUsd`가 PostgreSQL 나눗셈의 표시 자릿수(유효숫자 16자리, 소수 최대 28자리)를 흉내 내지 않고, 비용 합계의 정확한 값을 끝자리 0 없이 씁니다(0은 `"0"`, 소수 최대 10자리). 비용 합이 0이거나 1.1e-8 USD 미만인 구간이 소수 28자리로 나가 Iris Console이 30일 조회를 `UPSTREAM_INVALID_RESPONSE`로 거절하던 문제를 고쳤습니다. PostgreSQL 비교 fixture의 비용 기대값은 같은 수치의 새 표기로 옮겼으며 값이 바뀐 항목은 없습니다. Fallback delta: none.

## r1.0.24 - 2026-12-04

- **`!팩콘` 이미지 캐시·동시성·I/O·관측성 개선:** `internal/bot/emoticon`의 인메모리 캐시를 `container/list`에서 침습형 이중 연결 리스트 기반 O(1) LRU로 교체하고, 바이트 상한(32 MiB)과 항목 수 상한(512건)을 함께 적용하며 구조체 키(`imageCacheKey`)로 조회 시 0-alloc을 달성했습니다. `Prepare`+`SelectPrepared` 통합과 `CategorySummary.Command`로 명령당 중복 `os.Stat`·후보 해석·`Catalog()` 호출을 제거하고 운영 조립에 2초 `stat` 점검 주기(`WithStatCheckInterval`)를 적용해 캐시 히트 조회 지연과 할당을 크게 줄였습니다. 팩 읽기(`packsMu`)·리로드/삭제 직렬화(`reloadMu` + 동일 파일 디스크립터 `file.Stat()`)·직전 선택 기록(`lastPickedMu`, 무할당 2-pass 선택) 락을 분리해 리로드·선택 경합과 삭제 팩 부활/stale 덮어쓰기를 막고, `WarmPack`의 `os.OpenRoot` 단일 재사용·대용량 스킵 후 후속 워밍, `inflight` 대기의 `ctx.Done()` 존중, PNG→JPEG 변환용 상한 2 MiB `sync.Pool` 버퍼 재사용을 도입했습니다. `observability.Metrics`에 `chat_bot_emoticon_cache_requests_total{path="request|prewarm",result="hit|miss"}` 등 `!팩콘` 전용 Prometheus 지표를 추가했습니다. Fallback delta: none.

## r1.0.23 - 2026-12-03

- **`!팩콘` 응답을 방 루트로 전송:** `handleEmoticonCommand`가 이식된 `ThreadID`나 기존 쓰레드 문맥을 복사본에서 제거한 뒤 이미지와 안내 텍스트(목록·카테고리·미등록 키·레이트 리미트·오류)를 전송하도록 변경하고, `!팩콘` 명령의 불필요한 쓰레드 응답 설정 조회를 건너뛰도록 했습니다. 호출자의 원본 `MessageContext`는 변경하지 않습니다. Fallback delta: none.
- **이모티콘 이미지 불투명도 검사 nil 방어:** `internal/bot/emoticon/optimize.go`의 `isOpaqueImage` 픽셀 순회 경로에서 `img.At(x, y)`가 `nil`을 반환할 때 역참조하지 않도록 가드를 추가했습니다. Fallback delta: none.
