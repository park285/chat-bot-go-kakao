# Image Quota + Fallback Chain Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Add per-user daily image generation quota and a two-tier fallback chain (API key primary, Vertex AI fallback) to the `!그림` command.

**Architecture:** Decorator pattern for fallback chain (`chainedImageCreator` wrapping two `imageCreator` implementations), handler-level `QuotaEnforcer` with PostgreSQL-backed quota repo. Nil-safe design: missing DB → unlimited, missing API key → Vertex-only.

**Tech Stack:** Go, PostgreSQL (pgx driver), google/genai SDK, slog structured logging

**Spec:** `docs/superpowers/specs/2026-03-27-image-quota-fallback-design.md`

---

## File Map

### New Files

| File | Responsibility |
|---|---|
| `internal/bot/chained_image_creator.go` | `chainedImageCreator`: fallback chain with timeout budget + error classification |
| `internal/bot/chained_image_creator_test.go` | Unit tests for chain + timeout + error classification |
| `internal/bot/quota_enforcer.go` | `QuotaEnforcer`, `QuotaRepo` interface, `QuotaExceededError`, `kstToday()` |
| `internal/bot/quota_enforcer_test.go` | Unit tests for enforcer logic + KST date boundary |
| `internal/bot/quota_repo_postgres.go` | `PostgresQuotaRepo`: DB implementation + DDL bootstrap |
| `internal/bot/quota_repo_postgres_test.go` | Integration test (requires running PostgreSQL) |

### Modified Files

| File | Change |
|---|---|
| `internal/config/config.go` | Add `GeminiImageAPIKey`, `GeminiImageFallbackModel`, `ImageQuotaDaily`, `DatabaseURL` fields |
| `internal/config/load_sections.go` | Load new env vars with defaults + alias |
| `internal/gemini/client.go` | Add `NewImageOnlyClient()` constructor for API-key-only image generation |
| `internal/bot/service.go` | Add `quotaEnforcer` field to `Service`, `QuotaEnforcer` to `Options` |
| `internal/bot/draw_handler.go` | Integrate quota enforcer, quota exceeded handling, remaining-count reply |
| `internal/bot/draw_handler_test.go` | Add test cases for quota scenarios |
| `configs/messages.ko.yml` | Add `bot.draw.quota_exceeded`, `bot.draw.quota_remaining` keys |
| `internal/app/app.go` | Wire DB pool, chain creator, quota enforcer; update required message keys; add DB close to `App.Close()` |
| `.env.example` | Document new env vars |

---

## Task 1: Config — New Environment Variables

**Files:**
- Modify: `internal/config/config.go`
- Modify: `internal/config/load_sections.go`

- [ ] **Step 1: Add new fields to Config struct**

In `internal/config/config.go`, add the following fields to the `Config` struct alongside the existing Gemini fields:

```go
GeminiImageAPIKey      string
GeminiImageFallbackModel string
ImageQuotaDaily        int
DatabaseURL            string
```

- [ ] **Step 2: Load new env vars in `applyMemoryGeminiEnvConfig`**

In `internal/config/load_sections.go`, add loading logic. Follow the existing `envOrFile` pattern for the API key and the `envOr` pattern for defaults:

```go
// Inside applyMemoryGeminiEnvConfig, after existing GeminiImageGenModel loading:

if v := envOrFile("GEMINI_IMAGE_API_KEY", "GEMINI_IMAGE_APIKEY"); v != "" {
    cfg.GeminiImageAPIKey = v
}
cfg.GeminiImageFallbackModel = envOr("GEMINI_IMAGE_FALLBACK_MODEL", "gemini-3-pro-image-preview")

// In a new function or alongside existing bot env loading:
if v := envOr("IMAGE_QUOTA_DAILY", "5"); v != "" {
    n, err := strconv.Atoi(v)
    if err == nil && n > 0 {
        cfg.ImageQuotaDaily = n
    }
}
if v := envOrFile("DATABASE_URL", "DATABASE_URL_FILE"); v != "" {
    cfg.DatabaseURL = v
}
```

Note: The config already loads `DATABASE_URL` for memory-service. Check if `cfg.DatabaseURL` already exists. If it does, reuse it. If it's only in the memory-service config path, add it to the bot config path too.

- [ ] **Step 3: Verify build passes**

Run: `go build ./...`
Expected: PASS, no compilation errors

- [ ] **Step 4: Commit**

```bash
git add internal/config/config.go internal/config/load_sections.go
git commit -m "feat(config): add image quota and fallback env vars"
```

---

## Task 2: Quota Foundation — Types, KST Util, Enforcer

**Files:**
- Create: `internal/bot/quota_enforcer.go`
- Create: `internal/bot/quota_enforcer_test.go`

- [ ] **Step 1: Write the failing test for `kstToday`**

Create `internal/bot/quota_enforcer_test.go`:

```go
package bot

import (
    "testing"
    "time"
)

func TestKstToday(t *testing.T) {
    // 2026-03-27 23:30 UTC = 2026-03-28 08:30 KST -> KST date is 2026-03-28
    utcTime := time.Date(2026, 3, 27, 23, 30, 0, 0, time.UTC)
    got := kstToday(utcTime)
    want := time.Date(2026, 3, 28, 0, 0, 0, 0, kstLoc)
    if !got.Equal(want) {
        t.Errorf("kstToday(%v) = %v, want %v", utcTime, got, want)
    }
}

func TestKstToday_BeforeMidnight(t *testing.T) {
    // 2026-03-27 14:59 UTC = 2026-03-27 23:59 KST -> KST date is still 2026-03-27
    utcTime := time.Date(2026, 3, 27, 14, 59, 0, 0, time.UTC)
    got := kstToday(utcTime)
    want := time.Date(2026, 3, 27, 0, 0, 0, 0, kstLoc)
    if !got.Equal(want) {
        t.Errorf("kstToday(%v) = %v, want %v", utcTime, got, want)
    }
}

func TestKstToday_ExactMidnight(t *testing.T) {
    // 2026-03-27 15:00 UTC = 2026-03-28 00:00 KST -> KST date is 2026-03-28
    utcTime := time.Date(2026, 3, 27, 15, 0, 0, 0, time.UTC)
    got := kstToday(utcTime)
    want := time.Date(2026, 3, 28, 0, 0, 0, 0, kstLoc)
    if !got.Equal(want) {
        t.Errorf("kstToday(%v) = %v, want %v", utcTime, got, want)
    }
}
```

- [ ] **Step 2: Run test to verify it fails**

Run: `go test ./internal/bot/ -run TestKstToday -v`
Expected: FAIL — `kstToday` undefined

- [ ] **Step 3: Implement `kstToday` and `QuotaExceededError`**

Create `internal/bot/quota_enforcer.go`:

```go
package bot

import (
    "context"
    "errors"
    "fmt"
    "log/slog"
    "time"
)

var kstLoc = time.FixedZone("KST", 9*60*60)

// kstToday returns the KST midnight for the given time.
func kstToday(now time.Time) time.Time {
    y, m, d := now.In(kstLoc).Date()
    return time.Date(y, m, d, 0, 0, 0, 0, kstLoc)
}

// ErrQuotaExceeded is the sentinel for errors.Is matching.
var ErrQuotaExceeded = errors.New("image quota exceeded")

// QuotaExceededError carries Used/Limit for message rendering.
type QuotaExceededError struct {
    Used  int
    Limit int
}

func (e *QuotaExceededError) Error() string {
    return fmt.Sprintf("image quota exceeded: used %d of %d", e.Used, e.Limit)
}

func (e *QuotaExceededError) Unwrap() error { return ErrQuotaExceeded }

// QuotaRepo abstracts daily quota persistence.
type QuotaRepo interface {
    GetUsage(ctx context.Context, userID string, date time.Time) (int, error)
    Increment(ctx context.Context, userID string, date time.Time) (newCount int, err error)
}

// QuotaEnforcer gates image generation by per-user daily quota.
type QuotaEnforcer struct {
    repo   QuotaRepo
    limit  int
    now    func() time.Time // injectable for testing
    logger *slog.Logger
}

// NewQuotaEnforcer creates a quota enforcer. repo must not be nil.
func NewQuotaEnforcer(repo QuotaRepo, limit int, logger *slog.Logger) *QuotaEnforcer {
    return &QuotaEnforcer{
        repo:   repo,
        limit:  limit,
        now:    time.Now,
        logger: logger,
    }
}

// Limit returns the configured daily quota limit.
func (e *QuotaEnforcer) Limit() int { return e.limit }

// Execute checks quota, runs fn, deducts on success, returns remaining count.
// remaining is -1 if quota state is unknown (DB error).
func (e *QuotaEnforcer) Execute(ctx context.Context, userID string, fn func() (*DrawImageResult, error)) (result *DrawImageResult, remaining int, err error) {
    today := kstToday(e.now())

    used, err := e.repo.GetUsage(ctx, userID, today)
    if err != nil {
        e.logger.LogAttrs(ctx, slog.LevelWarn, "quota_check_failed",
            slog.String("user_id", userID),
            slog.String("error", err.Error()))
        r, fnErr := fn()
        return r, -1, fnErr
    }

    if used >= e.limit {
        return nil, 0, &QuotaExceededError{Used: used, Limit: e.limit}
    }

    result, fnErr := fn()
    if fnErr != nil {
        return nil, 0, fnErr
    }

    newCount, err := e.repo.Increment(ctx, userID, today)
    if err != nil {
        e.logger.LogAttrs(ctx, slog.LevelError, "quota_deduct_failed",
            slog.String("user_id", userID),
            slog.String("error", err.Error()))
        return result, -1, nil
    }

    return result, e.limit - newCount, nil
}
```

- [ ] **Step 4: Run kstToday tests to verify they pass**

Run: `go test ./internal/bot/ -run TestKstToday -v`
Expected: PASS

- [ ] **Step 5: Write the failing tests for `QuotaEnforcer`**

Append to `internal/bot/quota_enforcer_test.go`:

```go
import (
    "context"
    "errors"
    "testing"
    "time"
    "log/slog"
)

type stubQuotaRepo struct {
    usage     int
    usageErr  error
    incrCount int
    incrErr   error
    incrCalls int
}

func (r *stubQuotaRepo) GetUsage(_ context.Context, _ string, _ time.Time) (int, error) {
    return r.usage, r.usageErr
}

func (r *stubQuotaRepo) Increment(_ context.Context, _ string, _ time.Time) (int, error) {
    r.incrCalls++
    return r.incrCount, r.incrErr
}

func fixedNow() time.Time {
    return time.Date(2026, 3, 27, 12, 0, 0, 0, kstLoc)
}

func newTestEnforcer(repo QuotaRepo, limit int) *QuotaEnforcer {
    e := NewQuotaEnforcer(repo, limit, slog.Default())
    e.now = fixedNow
    return e
}

var dummyResult = &DrawImageResult{Text: "ok", ImageData: []byte("img"), MIMEType: "image/png"}

func TestQuotaEnforcer_Success(t *testing.T) {
    repo := &stubQuotaRepo{usage: 2, incrCount: 3}
    e := newTestEnforcer(repo, 5)

    result, remaining, err := e.Execute(context.Background(), "user1", func() (*DrawImageResult, error) {
        return dummyResult, nil
    })
    if err != nil {
        t.Fatalf("unexpected error: %v", err)
    }
    if result != dummyResult {
        t.Error("expected dummyResult")
    }
    if remaining != 2 { // 5 - 3
        t.Errorf("remaining = %d, want 2", remaining)
    }
    if repo.incrCalls != 1 {
        t.Errorf("incrCalls = %d, want 1", repo.incrCalls)
    }
}

func TestQuotaEnforcer_Exceeded(t *testing.T) {
    repo := &stubQuotaRepo{usage: 5}
    e := newTestEnforcer(repo, 5)

    called := false
    _, _, err := e.Execute(context.Background(), "user1", func() (*DrawImageResult, error) {
        called = true
        return dummyResult, nil
    })
    if !errors.Is(err, ErrQuotaExceeded) {
        t.Fatalf("expected ErrQuotaExceeded, got %v", err)
    }
    var qe *QuotaExceededError
    if !errors.As(err, &qe) {
        t.Fatal("expected QuotaExceededError")
    }
    if qe.Used != 5 || qe.Limit != 5 {
        t.Errorf("QuotaExceededError = {%d, %d}, want {5, 5}", qe.Used, qe.Limit)
    }
    if called {
        t.Error("fn should not be called when quota exceeded")
    }
}

func TestQuotaEnforcer_GenerationFails_NoDeduct(t *testing.T) {
    repo := &stubQuotaRepo{usage: 0, incrCount: 1}
    e := newTestEnforcer(repo, 5)
    genErr := errors.New("generation failed")

    _, _, err := e.Execute(context.Background(), "user1", func() (*DrawImageResult, error) {
        return nil, genErr
    })
    if !errors.Is(err, genErr) {
        t.Fatalf("expected genErr, got %v", err)
    }
    if repo.incrCalls != 0 {
        t.Errorf("incrCalls = %d, want 0 (no deduct on failure)", repo.incrCalls)
    }
}

func TestQuotaEnforcer_CheckDBError_ContinuesUnlimited(t *testing.T) {
    repo := &stubQuotaRepo{usageErr: errors.New("db down")}
    e := newTestEnforcer(repo, 5)

    result, remaining, err := e.Execute(context.Background(), "user1", func() (*DrawImageResult, error) {
        return dummyResult, nil
    })
    if err != nil {
        t.Fatalf("unexpected error: %v", err)
    }
    if result != dummyResult {
        t.Error("expected dummyResult")
    }
    if remaining != -1 {
        t.Errorf("remaining = %d, want -1 (unknown)", remaining)
    }
}

func TestQuotaEnforcer_DeductDBError_StillReturnsResult(t *testing.T) {
    repo := &stubQuotaRepo{usage: 0, incrErr: errors.New("db down")}
    e := newTestEnforcer(repo, 5)

    result, remaining, err := e.Execute(context.Background(), "user1", func() (*DrawImageResult, error) {
        return dummyResult, nil
    })
    if err != nil {
        t.Fatalf("unexpected error: %v", err)
    }
    if result != dummyResult {
        t.Error("expected dummyResult")
    }
    if remaining != -1 {
        t.Errorf("remaining = %d, want -1 (unknown due to deduct failure)", remaining)
    }
}
```

- [ ] **Step 6: Run enforcer tests to verify they pass**

Run: `go test ./internal/bot/ -run TestQuotaEnforcer -v`
Expected: PASS (all 5 tests)

- [ ] **Step 7: Run full pre-commit checks**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: PASS

- [ ] **Step 8: Commit**

```bash
git add internal/bot/quota_enforcer.go internal/bot/quota_enforcer_test.go
git commit -m "feat(bot): add QuotaEnforcer with KST daily quota logic"
```

---

## Task 3: Chained Image Creator

**Files:**
- Create: `internal/bot/chained_image_creator.go`
- Create: `internal/bot/chained_image_creator_test.go`

- [ ] **Step 1: Write the failing tests**

Create `internal/bot/chained_image_creator_test.go`:

```go
package bot

import (
    "context"
    "errors"
    "log/slog"
    "testing"
    "time"

    "github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

// controllableImageCreator allows controlling delay and error for testing.
type controllableImageCreator struct {
    result *DrawImageResult
    err    error
    delay  time.Duration
    calls  int
}

func (c *controllableImageCreator) GenerateImage(ctx context.Context, _, _ string) (*DrawImageResult, error) {
    c.calls++
    if c.delay > 0 {
        select {
        case <-time.After(c.delay):
        case <-ctx.Done():
            return nil, ctx.Err()
        }
    }
    return c.result, c.err
}

var chainResult = &DrawImageResult{Text: "ok", ImageData: []byte("img"), MIMEType: "image/png"}

func TestChainedImageCreator_PrimarySuccess(t *testing.T) {
    primary := &controllableImageCreator{result: chainResult}
    fallback := &controllableImageCreator{result: chainResult}
    c := NewChainedImageCreator(primary, fallback, 90*time.Second, 90*time.Second, slog.Default())

    ctx, cancel := context.WithTimeout(context.Background(), 3*time.Minute)
    defer cancel()

    result, err := c.GenerateImage(ctx, "prompt", "sys")
    if err != nil {
        t.Fatalf("unexpected error: %v", err)
    }
    if result != chainResult {
        t.Error("expected chainResult")
    }
    if primary.calls != 1 {
        t.Errorf("primary.calls = %d, want 1", primary.calls)
    }
    if fallback.calls != 0 {
        t.Errorf("fallback.calls = %d, want 0", fallback.calls)
    }
}

func TestChainedImageCreator_PrimaryFails_FallbackSuccess(t *testing.T) {
    primary := &controllableImageCreator{err: errors.New("api error")}
    fallback := &controllableImageCreator{result: chainResult}
    c := NewChainedImageCreator(primary, fallback, 90*time.Second, 90*time.Second, slog.Default())

    ctx, cancel := context.WithTimeout(context.Background(), 3*time.Minute)
    defer cancel()

    result, err := c.GenerateImage(ctx, "prompt", "sys")
    if err != nil {
        t.Fatalf("unexpected error: %v", err)
    }
    if result != chainResult {
        t.Error("expected chainResult")
    }
    if fallback.calls != 1 {
        t.Errorf("fallback.calls = %d, want 1", fallback.calls)
    }
}

func TestChainedImageCreator_BothFail(t *testing.T) {
    primary := &controllableImageCreator{err: errors.New("primary fail")}
    fallback := &controllableImageCreator{err: errors.New("fallback fail")}
    c := NewChainedImageCreator(primary, fallback, 90*time.Second, 90*time.Second, slog.Default())

    ctx, cancel := context.WithTimeout(context.Background(), 3*time.Minute)
    defer cancel()

    _, err := c.GenerateImage(ctx, "prompt", "sys")
    if err == nil {
        t.Fatal("expected error")
    }
}

func TestChainedImageCreator_NoFallbackOnCancel(t *testing.T) {
    ctx, cancel := context.WithCancel(context.Background())
    cancel() // pre-cancel

    primary := &controllableImageCreator{err: context.Canceled}
    fallback := &controllableImageCreator{result: chainResult}
    c := NewChainedImageCreator(primary, fallback, 90*time.Second, 90*time.Second, slog.Default())

    _, err := c.GenerateImage(ctx, "prompt", "sys")
    if !errors.Is(err, context.Canceled) {
        t.Fatalf("expected context.Canceled, got %v", err)
    }
    if fallback.calls != 0 {
        t.Errorf("fallback.calls = %d, want 0 (no fallback on cancel)", fallback.calls)
    }
}

func TestChainedImageCreator_NoFallbackOnErrNoImagePart(t *testing.T) {
    primary := &controllableImageCreator{err: gemini.ErrNoImagePart}
    fallback := &controllableImageCreator{result: chainResult}
    c := NewChainedImageCreator(primary, fallback, 90*time.Second, 90*time.Second, slog.Default())

    ctx, cancel := context.WithTimeout(context.Background(), 3*time.Minute)
    defer cancel()

    _, err := c.GenerateImage(ctx, "prompt", "sys")
    if !errors.Is(err, gemini.ErrNoImagePart) {
        t.Fatalf("expected ErrNoImagePart, got %v", err)
    }
    if fallback.calls != 0 {
        t.Errorf("fallback.calls = %d, want 0 (no fallback on ErrNoImagePart)", fallback.calls)
    }
}

func TestChainedImageCreator_TimeoutBudget_SkipFallbackWhenInsufficient(t *testing.T) {
    // Set a very short overall deadline so that after primary timeout there's not enough for fallback
    ctx, cancel := context.WithTimeout(context.Background(), 100*time.Millisecond)
    defer cancel()

    primary := &controllableImageCreator{delay: 80 * time.Millisecond, err: errors.New("slow fail")}
    fallback := &controllableImageCreator{result: chainResult}
    // primaryTimeout=50ms, minFallback=90s (won't have enough budget)
    c := NewChainedImageCreator(primary, fallback, 50*time.Millisecond, 90*time.Second, slog.Default())

    _, err := c.GenerateImage(ctx, "prompt", "sys")
    if err == nil {
        t.Fatal("expected error")
    }
    // Fallback should be skipped because remaining budget < minFallback
    if fallback.calls != 0 {
        t.Errorf("fallback.calls = %d, want 0 (insufficient budget)", fallback.calls)
    }
}

func TestChainedImageCreator_NilFallback_PrimaryOnly(t *testing.T) {
    primary := &controllableImageCreator{err: errors.New("fail")}
    c := NewChainedImageCreator(primary, nil, 90*time.Second, 90*time.Second, slog.Default())

    ctx, cancel := context.WithTimeout(context.Background(), 3*time.Minute)
    defer cancel()

    _, err := c.GenerateImage(ctx, "prompt", "sys")
    if err == nil {
        t.Fatal("expected error when primary fails and fallback is nil")
    }
}
```

- [ ] **Step 2: Run test to verify it fails**

Run: `go test ./internal/bot/ -run TestChainedImageCreator -v`
Expected: FAIL — `newChainedImageCreator` undefined

- [ ] **Step 3: Implement `chainedImageCreator`**

Create `internal/bot/chained_image_creator.go`:

```go
package bot

import (
    "context"
    "errors"
    "log/slog"
    "time"

    "github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

type chainedImageCreator struct {
    primary        imageCreator
    fallback       imageCreator
    primaryTimeout time.Duration
    minFallback    time.Duration
    logger         *slog.Logger
}

func NewChainedImageCreator(primary, fallback imageCreator, primaryTimeout, minFallback time.Duration, logger *slog.Logger) *chainedImageCreator {
    return &chainedImageCreator{
        primary:        primary,
        fallback:       fallback,
        primaryTimeout: primaryTimeout,
        minFallback:    minFallback,
        logger:         logger,
    }
}

func (c *chainedImageCreator) GenerateImage(ctx context.Context, prompt, systemInstruction string) (*DrawImageResult, error) {
    primaryCtx, cancel := context.WithTimeout(ctx, c.primaryTimeout)
    result, err := c.primary.GenerateImage(primaryCtx, prompt, systemInstruction)
    cancel()

    if err == nil {
        return result, nil
    }

    if !c.shouldFallback(ctx, err) {
        return nil, err
    }

    if c.fallback == nil {
        return nil, err
    }

    if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) < c.minFallback {
        c.logger.LogAttrs(ctx, slog.LevelWarn, "draw_primary_failed",
            slog.String("error", err.Error()),
            slog.Bool("fallback_attempted", false),
            slog.String("reason", "insufficient_budget"))
        return nil, err
    }

    c.logger.LogAttrs(ctx, slog.LevelWarn, "draw_primary_failed",
        slog.String("error", err.Error()),
        slog.Bool("fallback_attempted", true))

    result, fallbackErr := c.fallback.GenerateImage(ctx, prompt, systemInstruction)
    if fallbackErr != nil {
        c.logger.LogAttrs(ctx, slog.LevelError, "draw_fallback_used",
            slog.String("outcome", "failed"),
            slog.String("error", fallbackErr.Error()))
        return nil, fallbackErr
    }

    c.logger.LogAttrs(ctx, slog.LevelInfo, "draw_fallback_used",
        slog.String("outcome", "success"))
    return result, nil
}

func (c *chainedImageCreator) shouldFallback(ctx context.Context, err error) bool {
    if errors.Is(err, context.Canceled) {
        return false
    }
    if errors.Is(err, gemini.ErrNoImagePart) {
        return false
    }
    if ctx.Err() == context.Canceled {
        return false
    }
    return true
}
```

- [ ] **Step 4: Run tests to verify they pass**

Run: `go test ./internal/bot/ -run TestChainedImageCreator -v`
Expected: PASS (all 7 tests)

- [ ] **Step 5: Run full pre-commit checks**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: PASS

- [ ] **Step 6: Commit**

```bash
git add internal/bot/chained_image_creator.go internal/bot/chained_image_creator_test.go
git commit -m "feat(bot): add chainedImageCreator with timeout budget and error classification"
```

---

## Task 4: PostgreSQL Quota Repo

**Files:**
- Create: `internal/bot/quota_repo_postgres.go`
- Create: `internal/bot/quota_repo_postgres_test.go`

- [ ] **Step 1: Implement `PostgresQuotaRepo`**

Create `internal/bot/quota_repo_postgres.go`:

```go
package bot

import (
    "context"
    "database/sql"
    "fmt"
    "time"
)

const quotaDDL = `CREATE TABLE IF NOT EXISTS image_quota_usage (
    user_id     TEXT NOT NULL,
    used_date   DATE NOT NULL,
    usage_count INT  NOT NULL DEFAULT 0,
    PRIMARY KEY (user_id, used_date)
)`

// PostgresQuotaRepo implements QuotaRepo backed by PostgreSQL.
type PostgresQuotaRepo struct {
    db *sql.DB
}

// NewPostgresQuotaRepo creates a new repo and ensures the table exists.
func NewPostgresQuotaRepo(ctx context.Context, db *sql.DB) (*PostgresQuotaRepo, error) {
    if _, err := db.ExecContext(ctx, quotaDDL); err != nil {
        return nil, fmt.Errorf("bootstrap image_quota_usage: %w", err)
    }
    return &PostgresQuotaRepo{db: db}, nil
}

func (r *PostgresQuotaRepo) GetUsage(ctx context.Context, userID string, date time.Time) (int, error) {
    var count int
    err := r.db.QueryRowContext(ctx,
        "SELECT usage_count FROM image_quota_usage WHERE user_id = $1 AND used_date = $2",
        userID, date,
    ).Scan(&count)
    if err == sql.ErrNoRows {
        return 0, nil
    }
    return count, err
}

func (r *PostgresQuotaRepo) Increment(ctx context.Context, userID string, date time.Time) (int, error) {
    var count int
    err := r.db.QueryRowContext(ctx,
        `INSERT INTO image_quota_usage (user_id, used_date, usage_count)
         VALUES ($1, $2, 1)
         ON CONFLICT (user_id, used_date)
         DO UPDATE SET usage_count = image_quota_usage.usage_count + 1
         RETURNING usage_count`,
        userID, date,
    ).Scan(&count)
    return count, err
}
```

- [ ] **Step 2: Write integration test (skipped without DB)**

Create `internal/bot/quota_repo_postgres_test.go`:

```go
package bot

import (
    "context"
    "database/sql"
    "os"
    "testing"
    "time"

    _ "github.com/jackc/pgx/v5/stdlib"
)

func testDB(t *testing.T) *sql.DB {
    t.Helper()
    dsn := os.Getenv("TEST_DATABASE_URL")
    if dsn == "" {
        t.Skip("TEST_DATABASE_URL not set, skipping integration test")
    }
    db, err := sql.Open("pgx", dsn)
    if err != nil {
        t.Fatalf("open db: %v", err)
    }
    t.Cleanup(func() {
        db.Exec("DROP TABLE IF EXISTS image_quota_usage")
        db.Close()
    })
    return db
}

func TestPostgresQuotaRepo_IncrementAndGet(t *testing.T) {
    db := testDB(t)
    ctx := context.Background()
    repo, err := NewPostgresQuotaRepo(ctx, db)
    if err != nil {
        t.Fatalf("new repo: %v", err)
    }

    today := kstToday(time.Now())

    // Initially zero
    usage, err := repo.GetUsage(ctx, "user1", today)
    if err != nil {
        t.Fatalf("get usage: %v", err)
    }
    if usage != 0 {
        t.Errorf("usage = %d, want 0", usage)
    }

    // Increment once
    count, err := repo.Increment(ctx, "user1", today)
    if err != nil {
        t.Fatalf("increment: %v", err)
    }
    if count != 1 {
        t.Errorf("count = %d, want 1", count)
    }

    // Increment again
    count, err = repo.Increment(ctx, "user1", today)
    if err != nil {
        t.Fatalf("increment: %v", err)
    }
    if count != 2 {
        t.Errorf("count = %d, want 2", count)
    }

    // Verify GetUsage
    usage, err = repo.GetUsage(ctx, "user1", today)
    if err != nil {
        t.Fatalf("get usage: %v", err)
    }
    if usage != 2 {
        t.Errorf("usage = %d, want 2", usage)
    }

    // Different user has zero
    usage, err = repo.GetUsage(ctx, "user2", today)
    if err != nil {
        t.Fatalf("get usage: %v", err)
    }
    if usage != 0 {
        t.Errorf("user2 usage = %d, want 0", usage)
    }
}

func TestPostgresQuotaRepo_DifferentDates(t *testing.T) {
    db := testDB(t)
    ctx := context.Background()
    repo, err := NewPostgresQuotaRepo(ctx, db)
    if err != nil {
        t.Fatalf("new repo: %v", err)
    }

    day1 := time.Date(2026, 3, 27, 0, 0, 0, 0, kstLoc)
    day2 := time.Date(2026, 3, 28, 0, 0, 0, 0, kstLoc)

    repo.Increment(ctx, "user1", day1)
    repo.Increment(ctx, "user1", day1)
    repo.Increment(ctx, "user1", day2)

    usage1, _ := repo.GetUsage(ctx, "user1", day1)
    usage2, _ := repo.GetUsage(ctx, "user1", day2)

    if usage1 != 2 {
        t.Errorf("day1 usage = %d, want 2", usage1)
    }
    if usage2 != 1 {
        t.Errorf("day2 usage = %d, want 1", usage2)
    }
}
```

- [ ] **Step 3: Verify build passes**

Run: `go build ./...`
Expected: PASS

- [ ] **Step 4: Run unit tests (integration tests skip without DB)**

Run: `go test ./internal/bot/ -run TestPostgresQuotaRepo -v`
Expected: SKIP (no TEST_DATABASE_URL) or PASS if DB is available

- [ ] **Step 5: Commit**

```bash
git add internal/bot/quota_repo_postgres.go internal/bot/quota_repo_postgres_test.go
git commit -m "feat(bot): add PostgresQuotaRepo with DDL bootstrap"
```

---

## Task 5: Gemini API Key Image Client

**Files:**
- Modify: `internal/gemini/client.go`

- [ ] **Step 1: Add `NewImageOnlyClient` constructor**

In `internal/gemini/client.go`, add a new constructor after the existing `NewClient` function:

```go
// NewImageOnlyClient creates a Client that only supports image generation
// via the provided modelAPI. Used for API-key-based image generation
// where a full Vertex AI project is not required.
func NewImageOnlyClient(imageModels modelAPI, imageGenModel string, logger *slog.Logger) *Client {
    return &Client{
        imageModels:  imageModels,
        imageGenModel: imageGenModel,
        logger:       logger,
    }
}
```

This is safe because `GenerateImage` only accesses `imageAPI()` (which returns `imageModels` when set), `imageGenModel`, and does not use `models`, `prompts`, or other fields.

- [ ] **Step 2: Verify build and existing tests pass**

Run: `go build ./... && go test ./internal/gemini/ -v`
Expected: PASS — no existing tests broken

- [ ] **Step 3: Commit**

```bash
git add internal/gemini/client.go
git commit -m "feat(gemini): add NewImageOnlyClient for API-key-only image generation"
```

---

## Task 6: Message Templates

**Files:**
- Modify: `configs/messages.ko.yml`

- [ ] **Step 1: Add quota message keys**

In `configs/messages.ko.yml`, under the `bot.draw` section, add:

```yaml
    quota_exceeded: "일일 이미지 생성 한도에 도달했습니다. ({{.Used}}/{{.Limit}})"
    quota_remaining: "(남은 횟수: {{.Remaining}}/{{.Limit}})"
```

These go right after the existing `image_send_failed` key in the `bot.draw` block.

- [ ] **Step 2: Verify message loading works**

Run: `go test ./internal/app/ -v`
Expected: May fail if required-key validation is strict — that's OK, we fix it in Task 8.

- [ ] **Step 3: Commit**

```bash
git add configs/messages.ko.yml
git commit -m "feat(messages): add quota exceeded and remaining templates"
```

---

## Task 7: Service + Draw Handler Integration

**Files:**
- Modify: `internal/bot/service.go`
- Modify: `internal/bot/draw_handler.go`
- Modify: `internal/bot/draw_handler_test.go`

- [ ] **Step 1: Add `QuotaEnforcer` to `Options` and `Service`**

In `internal/bot/service.go`:

Add to `Options` struct:
```go
QuotaEnforcer *QuotaEnforcer
```

Add to `Service` struct:
```go
quotaEnforcer *QuotaEnforcer
```

In `NewService`, add assignment:
```go
s.quotaEnforcer = opts.QuotaEnforcer
```

- [ ] **Step 2: Modify `handleDraw` to integrate quota**

In `internal/bot/draw_handler.go`, replace the `handleDraw` function body. The new flow:

1. Guard check (unchanged)
2. Load system instruction (unchanged)
3. Create timeout context (unchanged)
4. If `s.quotaEnforcer == nil`: existing behavior (no quota)
5. If `s.quotaEnforcer != nil`: wrap GenerateImage in `Execute`, handle `QuotaExceededError`, send remaining count on success

```go
func (s *Service) handleDraw(ctx context.Context, meta IncomingMessage, promptText string) {
    if err := s.guard.EnsureSafeFrom(promptText, "draw"); err != nil {
        s.sendReply(ctx, meta, s.messages.Get("bot.errors.safety_blocked"))
        s.metrics.ObserveDrawSafetyBlocked()
        return
    }

    systemInstruction := s.loadDrawSystemInstruction()
    genCtx, cancel := context.WithTimeout(ctx, drawImageTimeout)
    defer cancel()

    if s.quotaEnforcer == nil {
        result, err := s.imageCreator.GenerateImage(genCtx, promptText, systemInstruction)
        if err != nil {
            s.handleDrawGenerationError(ctx, meta, err)
            return
        }
        s.sendDrawResult(ctx, meta, result)
        return
    }

    result, remaining, err := s.quotaEnforcer.Execute(genCtx, meta.UserID, func() (*DrawImageResult, error) {
        return s.imageCreator.GenerateImage(genCtx, promptText, systemInstruction)
    })
    if err != nil {
        var qe *QuotaExceededError
        if errors.As(err, &qe) {
            msg := s.messages.Format("bot.draw.quota_exceeded", map[string]any{
                "Used":  qe.Used,
                "Limit": qe.Limit,
            })
            s.sendReply(ctx, meta, msg)
            return
        }
        s.handleDrawGenerationError(ctx, meta, err)
        return
    }

    s.sendDrawResult(ctx, meta, result)

    if remaining >= 0 {
        msg := s.messages.Format("bot.draw.quota_remaining", map[string]any{
            "Remaining": remaining,
            "Limit":     s.quotaEnforcer.Limit(),
        })
        s.sendReply(ctx, meta, msg)
    }
}
```

Note: Check how `s.messages.Format` or `s.messages.Get` works in the codebase. The existing code uses `s.messages.Get(key)` for plain strings. If template rendering with parameters is supported, use it. If not, use `fmt.Sprintf` with the raw message. Inspect `messageprovider.Provider` to confirm the API.

- [ ] **Step 3: Write failing tests for quota scenarios**

Append to `internal/bot/draw_handler_test.go`:

```go
func TestHandleDrawCommand_QuotaExceeded(t *testing.T) {
    imgCreator := &stubImageCreator{result: &DrawImageResult{
        Text: "cat", ImageData: []byte("img"), MIMEType: "image/png",
    }}
    imgReplier := &stubImageReplier{}
    replier := &stubReplier{}
    guard := &stubGuard{}

    repo := &stubQuotaRepo{usage: 5}
    enforcer := newTestEnforcer(repo, 5)

    svc := newDrawTestService(t, replier, imgCreator, imgReplier, guard, noopBotMetrics{})
    svc.quotaEnforcer = enforcer

    meta := IncomingMessage{UserID: "user1", RoomID: "room1", Text: "!그림 고양이"}
    svc.handleDrawImageCommand(context.Background(), meta, "고양이")

    // Should send quota exceeded message, NOT call image creator
    assertSingleReply(t, replier.messages, "quota_exceeded")
    if imgCreator.calls != 0 {
        t.Errorf("imgCreator.calls = %d, want 0", imgCreator.calls)
    }
}

func TestHandleDrawCommand_QuotaSuccess_ShowsRemaining(t *testing.T) {
    imgCreator := &stubImageCreator{result: &DrawImageResult{
        Text: "cat", ImageData: []byte("img"), MIMEType: "image/png",
    }}
    imgReplier := &stubImageReplier{}
    replier := &stubReplier{}
    guard := &stubGuard{}

    repo := &stubQuotaRepo{usage: 2, incrCount: 3}
    enforcer := newTestEnforcer(repo, 5)

    svc := newDrawTestService(t, replier, imgCreator, imgReplier, guard, noopBotMetrics{})
    svc.quotaEnforcer = enforcer

    meta := IncomingMessage{UserID: "user1", RoomID: "room1", Text: "!그림 고양이"}
    svc.handleDrawImageCommand(context.Background(), meta, "고양이")

    // Should send image + remaining count reply
    if imgReplier.commands == nil || len(imgReplier.commands) == 0 {
        t.Error("expected image reply")
    }
    // Check that remaining message was sent (second reply)
    found := false
    for _, msg := range replier.messages {
        if containsSubstring(msg, "남은") || containsSubstring(msg, "remaining") || containsSubstring(msg, "quota_remaining") {
            found = true
            break
        }
    }
    if !found {
        t.Error("expected quota remaining message in replies")
    }
}

func TestHandleDrawCommand_QuotaNil_NoQuotaLogic(t *testing.T) {
    imgCreator := &stubImageCreator{result: &DrawImageResult{
        Text: "cat", ImageData: []byte("img"), MIMEType: "image/png",
    }}
    imgReplier := &stubImageReplier{}
    replier := &stubReplier{}
    guard := &stubGuard{}

    svc := newDrawTestService(t, replier, imgCreator, imgReplier, guard, noopBotMetrics{})
    // quotaEnforcer is nil (default)

    meta := IncomingMessage{UserID: "user1", RoomID: "room1", Text: "!그림 고양이"}
    svc.handleDrawImageCommand(context.Background(), meta, "고양이")

    // Should work without quota - just send image
    if imgReplier.commands == nil || len(imgReplier.commands) == 0 {
        t.Error("expected image reply")
    }
}

func containsSubstring(s, sub string) bool {
    return len(s) >= len(sub) && (s == sub || len(s) > 0 && findSubstring(s, sub))
}

func findSubstring(s, sub string) bool {
    for i := 0; i <= len(s)-len(sub); i++ {
        if s[i:i+len(sub)] == sub {
            return true
        }
    }
    return false
}
```

Note: Adapt these tests to match the exact test helper patterns already in `draw_handler_test.go`. The stub types (`stubReplier`, `stubGuard`, etc.) and assertion helpers (`assertSingleReply`) are already defined there — reuse them. The `stubQuotaRepo` is defined in `quota_enforcer_test.go` in the same package.

- [ ] **Step 4: Run tests**

Run: `go test ./internal/bot/ -run TestHandleDrawCommand_Quota -v`
Expected: PASS

- [ ] **Step 5: Run full test suite**

Run: `go test ./internal/bot/ -v`
Expected: PASS (all existing + new tests)

- [ ] **Step 6: Run pre-commit checks**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: PASS

- [ ] **Step 7: Commit**

```bash
git add internal/bot/service.go internal/bot/draw_handler.go internal/bot/draw_handler_test.go
git commit -m "feat(bot): integrate QuotaEnforcer into draw handler"
```

---

## Task 8: App Wiring

**Files:**
- Modify: `internal/app/app.go`
- Modify: `.env.example`

This is the final assembly task. It wires together all components created in Tasks 1–7.

- [ ] **Step 1: Add DB pool creation and close**

In `internal/app/app.go`:

Add a `db *sql.DB` field to the `App` struct (or wherever the bot app state lives). Add import for `database/sql` and `_ "github.com/jackc/pgx/v5/stdlib"`.

In the bot app initialization path, after config loading:

```go
var quotaDB *sql.DB
if cfg.DatabaseURL != "" {
    var err error
    quotaDB, err = sql.Open("pgx", cfg.DatabaseURL)
    if err != nil {
        logger.Warn("quota DB open failed, quota disabled", "error", err)
    } else if err = quotaDB.PingContext(ctx); err != nil {
        logger.Warn("quota DB ping failed, quota disabled", "error", err)
        quotaDB.Close()
        quotaDB = nil
    }
}
```

In `App.Close()`:
```go
if a.quotaDB != nil {
    a.quotaDB.Close()
}
```

- [ ] **Step 2: Wire image creator chain**

Replace the existing `imgCreator` wiring logic. The new logic handles 4 initialization modes:

```go
var imgCreator bot.ImageCreator  // keep existing type

// Mode determination based on env vars
var primaryImageCreator, fallbackImageCreator bot.ImageCreator

// Primary: API key based (independent of GCP_PROJECT)
if cfg.GeminiImageAPIKey != "" && cfg.GeminiImageGenModel != "" {
    apiKeyModels, err := gemini.NewAPIKeyModelAPI(ctx, cfg.GeminiImageAPIKey, cfg.GeminiTimeout, logger)
    if err != nil {
        logger.Warn("image API key client init failed, skipping primary", "error", err)
    } else {
        apiKeyClient := gemini.NewImageOnlyClient(apiKeyModels, cfg.GeminiImageGenModel, logger)
        primaryImageCreator = &geminiImageCreatorAdapter{client: apiKeyClient}
    }
}

// Fallback: Vertex AI based (requires GCP_PROJECT)
if cfg.GCPProject != "" {
    // buildGeminiClient already creates the Vertex client
    // Use it with the fallback model
    fallbackModel := cfg.GeminiImageFallbackModel
    if fallbackModel == "" {
        fallbackModel = "gemini-3-pro-image-preview"
    }
    // Create a separate Vertex client for fallback with the fallback model
    fallbackClient, err := buildGeminiFallbackClient(ctx, cfg, fallbackModel, promptStore, logger)
    if err != nil {
        logger.Warn("fallback image client init failed", "error", err)
    } else {
        fallbackImageCreator = &geminiImageCreatorAdapter{client: fallbackClient}
    }
}

// Assemble final imgCreator
switch {
case primaryImageCreator != nil && fallbackImageCreator != nil:
    imgCreator = bot.NewChainedImageCreator(primaryImageCreator, fallbackImageCreator,
        90*time.Second, 90*time.Second, logger)
case primaryImageCreator != nil:
    imgCreator = primaryImageCreator
case fallbackImageCreator != nil:
    imgCreator = fallbackImageCreator
    // Also handle existing vision-only Gemini client for non-image features
}
```

Note: The exact wiring depends on how `buildGeminiClient` is structured. The fallback client needs the `GeminiImageFallbackModel` instead of the default `GeminiImageGenModel`. This may require a new helper `buildGeminiFallbackClient` or parameterizing the existing builder.

Adjust `newChainedImageCreator` to be exported as `NewChainedImageCreator` if called from `app.go` (different package). Alternatively, keep it unexported and add a constructor function in `bot` package.

- [ ] **Step 3: Wire quota enforcer**

```go
var quotaEnforcer *bot.QuotaEnforcer
if quotaDB != nil {
    quotaRepo, err := bot.NewPostgresQuotaRepo(ctx, quotaDB)
    if err != nil {
        logger.Warn("quota repo bootstrap failed, quota disabled", "error", err)
    } else {
        limit := cfg.ImageQuotaDaily
        if limit <= 0 {
            limit = 5
        }
        quotaEnforcer = bot.NewQuotaEnforcer(quotaRepo, limit, logger)
    }
}
```

Pass to `bot.Options`:
```go
bot.Options{
    // ... existing fields ...
    ImageCreator:  imgCreator,
    QuotaEnforcer: quotaEnforcer,
}
```

- [ ] **Step 4: Update required message keys**

Find the message key validation in `app.go` (likely in `loadBotStores` or similar). Add the two new keys:

```go
"bot.draw.quota_exceeded",
"bot.draw.quota_remaining",
```

Note: Only add these to the required list if the validation is a hard check. If messages are optional (template fallback), skip this step.

- [ ] **Step 5: Update `.env.example`**

Add to `.env.example` in the Gemini section:

```bash
# --- Image Generation Fallback Chain ---
# Primary: API key based (Nano Banana 2). If empty, Vertex AI only.
# GEMINI_IMAGE_API_KEY=replace_me
# GEMINI_IMAGE_API_KEY_FILE=/run/secrets/gemini_image_api_key
# Fallback model (Vertex AI, Nano Banana Pro)
# GEMINI_IMAGE_FALLBACK_MODEL=gemini-3-pro-image-preview

# --- Image Quota ---
# Per-user daily image generation limit (default: 5)
# IMAGE_QUOTA_DAILY=5
# PostgreSQL for quota storage (if empty, quota disabled = unlimited)
# DATABASE_URL=postgres://user:pass@localhost:5432/chatbot?sslmode=disable
```

- [ ] **Step 6: Verify build**

Run: `go build ./...`
Expected: PASS

- [ ] **Step 7: Run full test suite**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: PASS

- [ ] **Step 8: Commit**

```bash
git add internal/app/app.go .env.example
git commit -m "feat(app): wire image fallback chain and quota enforcer"
```

---

## Task 9: Final Verification

- [ ] **Step 1: Run all tests**

Run: `go test ./... -v`
Expected: PASS

- [ ] **Step 2: Run linter**

Run: `golangci-lint run`
Expected: 0 issues

- [ ] **Step 3: Build binaries**

Run: `./scripts/build-go-binaries.sh`
Expected: PASS

- [ ] **Step 4: Verify backward compatibility**

Confirm these scenarios work by reading the code path:

1. No `GEMINI_IMAGE_API_KEY`, no `DATABASE_URL` → existing Vertex-only behavior, no quota
2. `GEMINI_IMAGE_API_KEY` set, no `GCP_PROJECT` → API-key-only mode, no fallback
3. Both set, no `DATABASE_URL` → chain works, no quota
4. All three set → full chain + quota

- [ ] **Step 5: Full pre-commit gate**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: PASS
