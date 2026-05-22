# Plan C — Retry/Backoff Consolidation (chat-bot-go-kakao)

**Date:** 2026-05-22
**Status:** Proposed
**Independent of:** Plan A, Plan B, Plan D (no contract dependency)
**Parallel-safe:** yes

---

## Goal

cbgk의 3중 retry/backoff 구현(`internal/gemini/retry.go`, `internal/memoryqueue/retry.go`)을 단일 공통 helper(`hololive-bot/shared-go/pkg/backoff`)로 통합한다. `internal/beopmang/client.go:287 retryWithChallenge`는 PoW 챌린지 솔버라 retry 범주가 아니므로 **scope 제외**한다.

## Architecture

- **단계 0 (사전 검증):** shared-go가 cbgk 외부 import 가능한지 확인. module path는 `github.com/park285/llm-kakao-bots/shared-go`이고 git remote는 `github.com/park285/hololive-bot`이라 mismatch가 있다. go.mod에서 직접 import 가능한지, `go.work`에 의존해야 하는지, 별도 replace directive가 필요한지 결정.
- **단계 1 (jitter 전략 결정):** cbgk 기존 jitter는 `base/2 + rand[0, base/2) = [0.5×, 1.0×]base` (decorrelated-style). shared-go `ComputeExponentialBackoff`의 jitter는 `candidate + rand[0, jitter)` (additive). 둘은 분포가 다르다. 두 옵션:
  - (a) shared-go에 cbgk와 동일한 jitter 전략 헬퍼(`ComputeExponentialBackoffHalfJitter`)를 추가하여 동작 보존.
  - (b) cbgk가 shared-go의 additive jitter로 동작 변경(production 관측으로 검증).
  - **추천:** (a) — 행동 보존 우선. 새 헬퍼 추가는 shared-go에 작은 PR로 분리.
- **단계 2 (migration):** gemini, memoryqueue가 shared-go 헬퍼를 호출하도록 교체. 기존 helper 정의는 제거. 회귀 테스트로 보호.

## Tech Stack

Go 1.26.3, shared-go `pkg/backoff`, math/rand/v2, time.

## Execution

`subagent-driven-development`. Task 1(사전 검증)은 blocking. 결과에 따라 Task 2~5 worktree 병렬.

---

## Success Criteria

1. cbgk `internal/gemini/retry.go`의 `retryDelay(attempt)`가 shared-go 헬퍼를 호출하거나, shared-go에 새로 추가된 동등 헬퍼를 호출.
2. cbgk `internal/memoryqueue/retry.go`의 `consumerRetryDelay(consecutiveErrors)`가 같은 helper로 통합.
3. behavior parity 테스트 — 동일 `attempt`/`base`/`max` 입력에 대해 기존 함수와 신규 helper의 분포가 `±5%` 이내(empirical, 1000회 sample).
4. `internal/gemini/retry.go`, `internal/memoryqueue/retry.go`의 jitter/backoff 로컬 함수가 제거됨(grep 0건).
5. `beopmang/client.go retryWithChallenge`는 변경 없음.
6. `go test ./internal/gemini ./internal/memoryqueue -count=1 -race` 통과.
7. `./scripts/pre-commit-go-checks.sh` 통과.

## File Map

- **Modify (조건부, 단계 1-a 선택 시):** `hololive-bot/shared-go/pkg/backoff/backoff.go` — 새 함수 `ComputeExponentialBackoffHalfJitter(attempt int, base, maxInterval time.Duration) time.Duration` 추가.
- **Modify (조건부):** `hololive-bot/shared-go/pkg/backoff/backoff_test.go` — 새 함수 단위 테스트.
- **Modify:** `chat-bot-go-kakao/go.mod`, `go.sum` — shared-go 의존성 추가(또는 replace directive).
- **Modify:** `chat-bot-go-kakao/internal/gemini/retry.go` — local `retryDelay` 정의 제거, shared-go 호출.
- **Modify:** `chat-bot-go-kakao/internal/gemini/retry_test.go` — parity 테스트 추가.
- **Modify:** `chat-bot-go-kakao/internal/memoryqueue/retry.go` — local `consumerRetryDelay` 정의 제거, shared-go 호출.
- **Modify:** `chat-bot-go-kakao/internal/memoryqueue/retry_test.go` (없으면 생성) — parity 테스트 추가.

---

## Task 1 — shared-go 외부 import 가능성 사전 검증 (BLOCKING)

**Files:**
- 조사: `hololive-bot/shared-go/go.mod`, `hololive-bot/.git/config`, `chat-bot-go-kakao/go.work`

- [ ] **Step 1.1: 가설 검증 — 외부 `go get github.com/park285/llm-kakao-bots/shared-go@latest`가 실패할 것**

Run (격리된 디렉터리에서):
```bash
mkdir /tmp/sg-test && cd /tmp/sg-test
go mod init sgtest
go get github.com/park285/llm-kakao-bots/shared-go@latest
```
Expected: 404 또는 path mismatch 실패. 이유: git remote `park285/hololive-bot`은 module path `llm-kakao-bots/shared-go`와 불일치.

- [ ] **Step 1.2: 가능한 consumption 경로 3개 평가**

| 경로 | 장점 | 단점 | 결정 기준 |
|---|---|---|---|
| **(A) go.work 의존** | 추가 작업 0 | local dev only, CI/prod build 불가 | NO — production 의존성 필요 |
| **(B) cbgk go.mod에 replace directive** | local + CI 동작 | submodule path 의존, 재배포 시 깨질 수 있음 | 임시 OK |
| **(C) shared-go를 별도 git repo로 분리** | 가장 정통적, semver 가능 | 분리 작업 + maintenance overhead | 장기적으로 옳음 |

- [ ] **Step 1.3: 결정**

추천 결정: **(C) 별도 repo 분리**. 단, 이 plan 안에서는 우선 (B)로 진행하고 (C)는 follow-up task로 기록. 이유: Plan C의 범위는 통합이지 인프라 재구성이 아님. 별도 plan(Plan E?)으로 분리.

**Stop rule:** (C)를 이 세션에서 즉시 한다면 Plan C 전체 일시 중단 → 분리 plan 작성 후 복귀. 사용자에게 명시 확인 필요.

- [ ] **Step 1.4: cbgk go.mod에 replace directive 추가 (B 선택 시)**

```go
// go.mod
require github.com/park285/llm-kakao-bots/shared-go v0.0.0-00010101000000-000000000000

replace github.com/park285/llm-kakao-bots/shared-go => ../hololive-bot/shared-go
```

`go mod tidy` 실행. `go build ./...` 확인.

- [ ] **Step 1.5: cbgk CI 빌드 컨텍스트 확인 (risk-gate #7) — BLOCKING**

cbgk가 production에서 어떻게 빌드되는지 확인. 후보 경로:
- `Dockerfile` 안에서 `COPY . /src && go build`만 한다면 → hololive-bot 디렉터리 미존재 → replace directive 실패.
- `scripts/chatbotgo-redeploy.sh`가 monorepo 전체를 image로 묶는다면 → OK.
- CI(`github actions` 등)가 cbgk submodule만 checkout한다면 → 실패.

Run:
```bash
ls /home/kapu/work/iris-stack/chat-bot-go-kakao/Dockerfile 2>/dev/null
grep -rn "shared-go\|hololive-bot" /home/kapu/work/iris-stack/chat-bot-go-kakao/Dockerfile* \
  /home/kapu/work/iris-stack/chat-bot-go-kakao/scripts/ 2>/dev/null
```

판정:
- 결과가 (A) cbgk 단독 빌드면 → **Plan C 즉시 중단**, (C) 별도 publish path follow-up plan으로 우선순위 격상(risk-gate #8).
- 결과가 (B) iris-stack 전체 컨텍스트 빌드면 → 계속 진행.

---

## Task 2 — shared-go에 half-jitter 헬퍼 추가

**Files:**
- Modify: `hololive-bot/shared-go/pkg/backoff/backoff.go`
- Modify: `hololive-bot/shared-go/pkg/backoff/backoff_test.go`

- [ ] **Step 2.1: failing test 작성 (shared-go 측)**

```go
func TestComputeExponentialBackoffHalfJitter_RangeIsHalfToFullOfCappedBase(t *testing.T) {
	base := 1 * time.Second
	maxInterval := 4 * time.Second

	for attempt := 0; attempt < 4; attempt++ {
		expectedCap := base
		for range attempt {
			expectedCap = min(expectedCap*2, maxInterval)
		}
		for i := 0; i < 1000; i++ {
			d := ComputeExponentialBackoffHalfJitter(attempt, base, maxInterval)
			if d < expectedCap/2 || d > expectedCap {
				t.Fatalf("attempt=%d d=%v outside [%v, %v]", attempt, d, expectedCap/2, expectedCap)
			}
		}
	}
}

func TestComputeExponentialBackoffHalfJitter_ZeroBaseReturnsZero(t *testing.T) {
	if d := ComputeExponentialBackoffHalfJitter(0, 0, time.Second); d != 0 {
		t.Fatalf("expected 0, got %v", d)
	}
}
```

- [ ] **Step 2.2: RED → 구현 → GREEN**

shared-go `backoff.go`에 추가:

```go
// ComputeExponentialBackoffHalfJitter는 base*2^attempt 값을 maxInterval로 cap한 뒤
// 결과의 절반에서 전체 사이 범위로 jitter를 적용합니다 ([0.5×, 1.0×] capped).
// "decorrelated half-jitter" 분포로, 동일한 attempt에서 burst를 분산시킵니다.
func ComputeExponentialBackoffHalfJitter(attempt int, base, maxInterval time.Duration) time.Duration {
	if invalidAttempt(attempt, base) {
		return 0
	}
	cap := capInterval(computeCandidate(attempt, base, maxInterval), maxInterval)
	if cap <= 0 {
		return 0
	}
	return cap/2 + time.Duration(rand.Int63n(int64(cap/2)))
}
```

`math/rand/v2`로 마이그레이션 검토 — 기존 backoff.go가 v1 `math/rand`를 쓰므로 일관성 위해 v1 유지.

- [ ] **Step 2.3: 검증**

Run: `cd /home/kapu/work/iris-stack/hololive-bot/shared-go && go test ./pkg/backoff -count=1 -race`
Expected: all PASS.

---

## Task 3 — gemini retry 통합 + parity test

**Files:**
- Modify: `chat-bot-go-kakao/internal/gemini/retry.go`
- Modify: `chat-bot-go-kakao/internal/gemini/retry_test.go`

- [ ] **Step 3.1: failing test — parity (분포가 기존 retryDelay와 동등) — risk-gate #6: p50/p99 비교 추가**

```go
func TestRetryDelay_MatchesSharedBackoff(t *testing.T) {
	const samples = 5000
	for attempt := 0; attempt < 3; attempt++ {
		oldSamples := sampleDurations(samples, func() time.Duration { return legacyRetryDelay(attempt) })
		newSamples := sampleDurations(samples, func() time.Duration { return retryDelay(attempt) })
		sort.Slice(oldSamples, func(i, j int) bool { return oldSamples[i] < oldSamples[j] })
		sort.Slice(newSamples, func(i, j int) bool { return newSamples[i] < newSamples[j] })

		// min, p50, p99, max 모두 ±5% 이내
		for _, p := range []struct{ name string; idx int }{
			{"min", 0},
			{"p50", samples / 2},
			{"p99", samples - samples/100},
			{"max", samples - 1},
		} {
			assertWithinTolerance(t, oldSamples[p.idx], newSamples[p.idx], 0.05,
				fmt.Sprintf("attempt=%d %s", attempt, p.name))
		}
	}
}

func sampleDurations(n int, f func() time.Duration) []time.Duration {
	out := make([]time.Duration, n)
	for i := 0; i < n; i++ { out[i] = f() }
	return out
}

func legacyRetryDelay(attempt int) time.Duration {
	// 기존 retry.go 로직을 그대로 복사 (test 전용)
	if attempt < 0 { attempt = 0 }
	base := min(retryBaseDelay<<uint(attempt), retryMaxDelay)
	jitter := time.Duration(rand.Int64N(int64(base / 2)))
	return base/2 + jitter
}
```

- [ ] **Step 3.2: RED 확인 — 기존 `retryDelay` 그대로면 비교 불가 → 의미상 trivially PASS, but `retryDelay`를 shared-go 호출로 바꾸기 전이면 어떤 값이 나오는지 측정만**

이 task는 RED-GREEN보다 측정-기반 마이그레이션 task다. 단계 분해:

  a. 신규 `retryDelay`를 shared-go 호출로 변경:
  ```go
  func retryDelay(attempt int) time.Duration {
      return backoff.ComputeExponentialBackoffHalfJitter(attempt, retryBaseDelay, retryMaxDelay)
  }
  ```
  b. parity test 실행. 분포 범위 비교.

- [ ] **Step 3.3: 기존 jitter 정의 제거**

`retry.go`에서 local jitter/rand 코드 제거. `math/rand/v2` import 제거(다른 곳에서 안 쓰면).

- [ ] **Step 3.4: 회귀 테스트 — retry가 실제로 retry하는지**

기존 `gemini/retry_test.go`의 retry behavior 테스트 그대로 통과해야 함.

Run: `cd /home/kapu/work/iris-stack/chat-bot-go-kakao && go test ./internal/gemini -count=1 -race`
Expected: all PASS.

---

## Task 4 — memoryqueue retry 통합 + parity test

**Files:**
- Modify: `chat-bot-go-kakao/internal/memoryqueue/retry.go`
- Create/Modify: `chat-bot-go-kakao/internal/memoryqueue/retry_test.go`

- [ ] **Step 4.1: parity test 추가** (Task 3과 동일 패턴)

```go
func TestConsumerRetryDelay_MatchesSharedBackoff(t *testing.T) {
    // attempts 0~5, base=500ms, max=30s 영역에서 분포 비교
}
```

- [ ] **Step 4.2: `consumerRetryDelay`를 shared-go 호출로 교체**

```go
func consumerRetryDelay(consecutiveErrors int) time.Duration {
	return backoff.ComputeExponentialBackoffHalfJitter(consecutiveErrors, consumerRetryBaseDelay, consumerRetryMaxDelay)
}
```

- [ ] **Step 4.3: local jitter 정의 제거**

- [ ] **Step 4.4: 회귀 테스트**

Run: `cd /home/kapu/work/iris-stack/chat-bot-go-kakao && go test ./internal/memoryqueue -count=1 -race`
Expected: all PASS.

---

## Task 5 — 전체 검증 + commit

- [ ] **Step 5.1: 전체 테스트**

```bash
cd /home/kapu/work/iris-stack/chat-bot-go-kakao
go test ./... -count=1 -race
go vet ./...
golangci-lint run
./scripts/pre-commit-go-checks.sh
```
Expected: clean.

- [ ] **Step 5.2: shared-go 측 변경 확인**

```bash
cd /home/kapu/work/iris-stack/hololive-bot/shared-go
go test ./pkg/backoff -count=1
go vet ./...
```
Expected: clean.

- [ ] **Step 5.3: 사용자 승인 후 commit 분리**

3개 commit (cbgk):
- `chore(deps): add shared-go via replace directive`
- `refactor(gemini): adopt shared-go backoff helper`
- `refactor(memoryqueue): adopt shared-go backoff helper`

1개 commit (shared-go):
- `feat(backoff): add ComputeExponentialBackoffHalfJitter`

shared-go commit이 먼저 들어가야 cbgk가 빌드된다. PR 순서:
1. shared-go PR(hololive-bot 레포 안의 shared-go/) merge
2. cbgk PR 생성

---

## Validation

```bash
# shared-go (hololive-bot 레포)
cd /home/kapu/work/iris-stack/hololive-bot && ./build-all.sh --no-bump

# cbgk
cd /home/kapu/work/iris-stack/chat-bot-go-kakao && ./scripts/build-go-binaries.sh && ./scripts/pre-commit-go-checks.sh
```

## Stop Rules

- **Task 1.5 cbgk CI가 단독 컨텍스트 빌드:** 즉시 중단, (C) 별도 publish path를 우선순위 격상한 follow-up plan으로 분리 (risk-gate #8).
- **Task 1 결정이 (C) 별도 repo 분리:** 즉시 중단, follow-up plan으로 분리, 사용자 승인 후 재개.
- **Parity test가 5% 허용을 벗어남 (min/p50/p99/max 어느 것이든):** jitter 구현이 의도와 다르게 동작. 분포 histogram 출력 후 재설계.
- **shared-go 측 PR이 hololive Phase 2.B와 충돌:** Phase 2.B가 backoff helper를 다른 형태로 만들 계획이면 그쪽과 통합. 이 plan은 일시 hold.

## Risk Gates

| Gate | Trigger | Mitigation |
|---|---|---|
| **Cross-repo dependency** | cbgk가 shared-go에 처음 의존 | replace directive로 시작, 별도 repo 분리는 follow-up. CI 빌드 검증 필수. |
| **Behavior parity** | jitter 분포 변경 가능성 | empirical parity test로 ±5% 이내 보장. 실패 시 helper 재설계. |
| **shared-go module path** | git remote와 module path mismatch | Task 1에서 명시. 외부 publish 시 path 정합 필요. |
| **beopmang scope** | retryWithChallenge가 PoW 솔버라 backoff 범주 아님 | 명시적 제외, 변경 없음. |
