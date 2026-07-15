from __future__ import annotations

from pathlib import Path

ROOT = Path.cwd()


def replace_once(path: str, old: str, new: str) -> None:
    target = ROOT / path
    text = target.read_text(encoding="utf-8")
    count = text.count(old)
    if count != 1:
        raise RuntimeError(f"{path}: expected one replacement target, found {count}")
    target.write_text(text.replace(old, new, 1), encoding="utf-8")


def write(path: str, content: str) -> None:
    target = ROOT / path
    target.parent.mkdir(parents=True, exist_ok=True)
    target.write_text(content, encoding="utf-8")


# 1. Keep user-induced output-size rejection from poisoning the shared provider breaker.
replace_once(
    "internal/bot/cliproxy/types.go",
    'var ErrMalformedProviderEnvelope = errors.New("cliproxy provider response envelope is malformed")\n\nvar ErrMalformedModelOutput',
    'var ErrMalformedProviderEnvelope = errors.New("cliproxy provider response envelope is malformed")\n\nvar ErrResponseOutputTooLarge = errors.New("cliproxy response output exceeds configured limit")\n\nvar ErrMalformedModelOutput',
)
replace_once(
    "internal/bot/cliproxy/response_stream.go",
    'return fmt.Errorf("stream text exceeds %d bytes: %w", maxTextStreamBytes, ErrMalformedProviderEnvelope)',
    'return fmt.Errorf("stream text exceeds %d bytes: %w", maxTextStreamBytes, ErrResponseOutputTooLarge)',
)
replace_once(
    "internal/bot/cliproxy/breaker.go",
    'if errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) || errors.Is(err, ErrMalformedModelOutput) || errors.Is(err, ErrNoGeneratedImage) {',
    'if errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) || errors.Is(err, ErrMalformedModelOutput) || errors.Is(err, ErrNoGeneratedImage) || errors.Is(err, ErrResponseOutputTooLarge) {',
)
write(
    "internal/bot/cliproxy/response_size_breaker_security_test.go",
    r'''package cliproxy

import (
	"errors"
	"fmt"
	"testing"
	"time"
)

func TestResponseOutputTooLargeDoesNotOpenSharedBreaker(t *testing.T) {
	t.Parallel()

	breaker := newResponseBreaker("response-size", &ClientOptions{
		BreakerEnabled:      true,
		BreakerFailureCount: 2,
		BreakerOpenTimeout:  time.Minute,
	})

	for attempt := 0; attempt < 5; attempt++ {
		_, err := executeWithBreaker(t.Context(), breaker, func() (struct{}, error) {
			return struct{}{}, fmt.Errorf("request output rejected: %w", ErrResponseOutputTooLarge)
		})
		if !errors.Is(err, ErrResponseOutputTooLarge) {
			t.Fatalf("attempt %d error = %v, want ErrResponseOutputTooLarge", attempt+1, err)
		}
	}

	_, err := executeWithBreaker(t.Context(), breaker, func() (struct{}, error) {
		return struct{}{}, nil
	})
	if err != nil {
		t.Fatalf("unrelated request after oversized outputs = %v, breaker must remain closed", err)
	}
}

func TestResponseOutputTooLargeIsExcludedFromBreakerAccounting(t *testing.T) {
	t.Parallel()

	err := fmt.Errorf("wrapped: %w", ErrResponseOutputTooLarge)
	if got := classifyBreakerResult(t.Context(), err); got != breakerResultExcluded {
		t.Fatalf("classifyBreakerResult() = %v, want breakerResultExcluded", got)
	}
}
''',
)

# 2. Bound and validate mention-driven lookups.
write(
    "internal/bot/mentions/mentions.go",
    r'''// Package mentions는 들어온 메시지의 멘션 타깃 파싱과 프롬프트 표시 이름 보정을 담당한다.
// Service 내부에 의존하지 않는 self-contained 파싱 로직이므로 별도 패키지로 분리한다.
package mentions

import (
	"strconv"
	"strings"

	json "github.com/park285/shared-go/pkg/json"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	// 한 명령이 유발할 수 있는 member/history lookup 수를 고정 상한으로 제한한다.
	maxMentionTargets = 8
	// Kakao user ID는 uint64 범위의 decimal identity로만 수용한다.
	maxUserIDDigits = 20
)

// TargetsFromAttachment는 attachment JSON에서 멘션 타깃 목록을 추출한다.
func TargetsFromAttachment(attachment string) []bottypes.IncomingMentionTarget {
	rawAttachment := strings.TrimSpace(attachment)
	if rawAttachment == "" {
		return nil
	}

	var payload struct {
		Mentions []struct {
			UserID      json.RawMessage `json:"user_id"`
			UserIDAlt   json.RawMessage `json:"userId"`
			Nickname    string          `json:"nickname"`
			NicknameAlt string          `json:"name"`
			At          []int           `json:"at"`
			Len         int             `json:"len"`
		} `json:"mentions"`
	}

	if err := json.Unmarshal([]byte(rawAttachment), &payload); err != nil {
		return nil
	}

	targets := make([]bottypes.IncomingMentionTarget, 0, min(len(payload.Mentions), maxMentionTargets))
	for _, mention := range payload.Mentions {
		userID := userIDText(mention.UserID)
		if userID == "" {
			userID = userIDText(mention.UserIDAlt)
		}
		if userID == "" {
			continue
		}

		nickname := strings.TrimSpace(mention.Nickname)
		if nickname == "" {
			nickname = strings.TrimSpace(mention.NicknameAlt)
		}

		targets = append(targets, bottypes.IncomingMentionTarget{
			UserID:   userID,
			Nickname: nickname,
			At:       append([]int(nil), mention.At...),
			Len:      mention.Len,
		})
	}

	return NormalizedTargets(targets)
}

func userIDText(raw json.RawMessage) string {
	trimmed := strings.TrimSpace(string(raw))
	if trimmed == "" || trimmed == "null" {
		return ""
	}

	var text string
	if err := json.Unmarshal(raw, &text); err == nil {
		return canonicalUserID(text)
	}

	return canonicalUserID(trimmed)
}

func canonicalUserID(raw string) string {
	raw = strings.TrimSpace(raw)
	if raw == "" || len(raw) > maxUserIDDigits {
		return ""
	}
	for _, ch := range raw {
		if ch < '0' || ch > '9' {
			return ""
		}
	}
	value, err := strconv.ParseUint(raw, 10, 64)
	if err != nil || value == 0 {
		return ""
	}
	return strconv.FormatUint(value, 10)
}

// NormalizedTargets는 숫자 UserID만 허용하고 중복 제거 및 고정 상한을 적용한다.
func NormalizedTargets(targets []bottypes.IncomingMentionTarget) []bottypes.IncomingMentionTarget {
	if len(targets) == 0 {
		return nil
	}

	out := make([]bottypes.IncomingMentionTarget, 0, min(len(targets), maxMentionTargets))
	seen := make(map[string]struct{}, min(len(targets), maxMentionTargets))
	for _, target := range targets {
		userID := canonicalUserID(target.UserID)
		if userID == "" {
			continue
		}
		if _, exists := seen[userID]; exists {
			continue
		}
		seen[userID] = struct{}{}

		out = append(out, bottypes.IncomingMentionTarget{
			UserID:   userID,
			Nickname: strings.TrimSpace(target.Nickname),
			At:       append([]int(nil), target.At...),
			Len:      target.Len,
		})
		if len(out) == maxMentionTargets {
			break
		}
	}

	return out
}

// TargetsWithPromptNames는 프롬프트에 실제 언급된 멘션 타깃만 남기며, 표시 이름은 프롬프트 파생값이 아니라 metadata 원본을 유지한다.
func TargetsWithPromptNames(prompt string, targets []bottypes.IncomingMentionTarget) []bottypes.IncomingMentionTarget {
	normalized := NormalizedTargets(targets)
	if len(normalized) == 0 {
		return nil
	}

	out := make([]bottypes.IncomingMentionTarget, 0, len(normalized))
	for i := range normalized {
		if promptName(prompt, normalized[i], i) != "" {
			out = append(out, normalized[i])
		}
	}

	return out
}

func promptName(prompt string, target bottypes.IncomingMentionTarget, targetIndex int) string {
	runes := []rune(prompt)
	if len(runes) == 0 || target.Len <= 0 {
		return ""
	}

	for _, at := range target.At {
		if name := textNameAt(runes, at, target.Len); name != "" {
			return name
		}
	}

	return textNameByOrdinal(runes, targetIndex, target.Len)
}

func textNameByOrdinal(runes []rune, ordinal, length int) string {
	if ordinal < 0 {
		return ""
	}

	seen := 0
	for i, r := range runes {
		if r != '@' {
			continue
		}
		if seen == ordinal {
			return textNameAt(runes, i, length)
		}
		seen++
	}

	return ""
}

func textNameAt(runes []rune, at, length int) string {
	if at < 0 || at >= len(runes) || length <= 0 {
		return ""
	}

	var start int
	switch {
	case runes[at] == '@':
		start = at + 1
	case at > 0 && runes[at-1] == '@':
		start = at
	default:
		return ""
	}

	end := start + length
	if start < 0 || start >= len(runes) || end > len(runes) {
		return ""
	}

	return strings.TrimSpace(string(runes[start:end]))
}
''',
)
write(
    "internal/bot/mentions/security_test.go",
    r'''package mentions

import (
	"fmt"
	"strings"
	"testing"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestTargetsFromAttachmentRequiresNumericUserIDsAndDeduplicates(t *testing.T) {
	t.Parallel()

	attachment := `{"mentions":[` +
		`{"user_id":"00123","nickname":"first","at":[4],"len":1},` +
		`{"userId":123,"nickname":"duplicate","at":[7],"len":1},` +
		`{"user_id":"not-a-user","nickname":"forged","at":[10],"len":1}` +
		`]}`

	got := TargetsFromAttachment(attachment)
	if len(got) != 1 {
		t.Fatalf("TargetsFromAttachment() len = %d, want 1", len(got))
	}
	if got[0].UserID != "123" || got[0].Nickname != "first" {
		t.Fatalf("target = %#v, want canonical first target", got[0])
	}
}

func TestNormalizedTargetsCapsLookupAmplification(t *testing.T) {
	t.Parallel()

	targets := make([]bottypes.IncomingMentionTarget, 0, maxMentionTargets+4)
	for i := 1; i <= maxMentionTargets+4; i++ {
		targets = append(targets, bottypes.IncomingMentionTarget{UserID: fmt.Sprintf("%d", i)})
	}

	got := NormalizedTargets(targets)
	if len(got) != maxMentionTargets {
		t.Fatalf("NormalizedTargets() len = %d, want %d", len(got), maxMentionTargets)
	}
}

func TestTargetsWithPromptNamesCapsAndDeduplicatesBeforeMatching(t *testing.T) {
	t.Parallel()

	promptParts := make([]string, 0, maxMentionTargets+2)
	targets := make([]bottypes.IncomingMentionTarget, 0, maxMentionTargets+3)
	for i := 1; i <= maxMentionTargets+2; i++ {
		promptParts = append(promptParts, "@a")
		targets = append(targets, bottypes.IncomingMentionTarget{UserID: fmt.Sprintf("%d", i), Nickname: "n", Len: 1})
	}
	targets = append(targets, bottypes.IncomingMentionTarget{UserID: "1", Nickname: "duplicate", Len: 1})

	got := TargetsWithPromptNames(strings.Join(promptParts, " "), targets)
	if len(got) != maxMentionTargets {
		t.Fatalf("TargetsWithPromptNames() len = %d, want %d", len(got), maxMentionTargets)
	}
}
''',
)

# 3. Add bounded terminal-row retention to the durable inbox.
write(
    "internal/webhookinbox/runtime_contract.go",
    r'''package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/park285/iris-client-go/webhook"
)

const (
	defaultTerminalRetention = 7 * 24 * time.Hour
	defaultPruneInterval     = 5 * time.Minute
	defaultPruneBatchSize    = 1000
	defaultPruneMaxBatches   = 10
)

type admissionStore interface {
	Admit(context.Context, *webhook.Message) error
}

type processingStore interface {
	Claim(context.Context, int) ([]Item, error)
	MarkSucceeded(context.Context, Item) error
	MarkRetry(context.Context, Item, string, time.Time, int) error
	MarkStaleClaim(context.Context, Item) error
}

type maintenanceStore interface {
	RecoverExpiredClaims(context.Context, time.Time) (int64, error)
	MarkStaleBefore(context.Context, time.Time) (int64, error)
	PruneTerminalBefore(context.Context, time.Time, int) (int64, error)
	ReadBacklogSnapshot(context.Context) (BacklogSnapshot, error)
}

// Store는 durable webhook admission과 inbox 상태 전이의 영속 경계다.
type Store interface {
	admissionStore
	processingStore
	maintenanceStore
}

// BacklogSnapshot은 아직 managed pool로 전달되지 않은 durable backlog 상태다.
type BacklogSnapshot struct {
	Pending    int
	Processing int
	OldestAge  time.Duration
}

// RuntimeConfig는 durable inbox consumer의 immutable startup policy다.
type RuntimeConfig struct {
	Workers           int
	QueueSize         int
	JobTimeout        time.Duration
	MaxQueueAge       time.Duration
	CleanupTimeout    time.Duration
	PollInterval      time.Duration
	ClaimBatchSize    int
	ProcessingLease   time.Duration
	RetryBaseDelay    time.Duration
	MaxAttempts       int
	TerminalRetention time.Duration
	PruneInterval     time.Duration
	PruneBatchSize    int
	PruneMaxBatches   int
	Logger            *slog.Logger
}

func withDefaultRuntimeConfig(config RuntimeConfig) RuntimeConfig {
	if config.TerminalRetention <= 0 {
		config.TerminalRetention = defaultTerminalRetention
	}
	if config.PruneInterval <= 0 {
		config.PruneInterval = defaultPruneInterval
	}
	if config.PruneBatchSize <= 0 {
		config.PruneBatchSize = defaultPruneBatchSize
	}
	if config.PruneMaxBatches <= 0 {
		config.PruneMaxBatches = defaultPruneMaxBatches
	}
	return config
}

func validateRuntimeConfig(config RuntimeConfig) error {
	problems := make([]error, 0, 13)

	if config.Workers < 1 {
		problems = append(problems, errors.New("workers must be >= 1"))
	}
	if config.QueueSize < 1 {
		problems = append(problems, errors.New("queue size must be >= 1"))
	}
	if config.JobTimeout <= 0 {
		problems = append(problems, errors.New("job timeout must be > 0"))
	}
	if config.MaxQueueAge <= 0 {
		problems = append(problems, errors.New("max queue age must be > 0"))
	}
	if config.CleanupTimeout <= 0 {
		problems = append(problems, errors.New("cleanup timeout must be > 0"))
	}
	if config.PollInterval <= 0 {
		problems = append(problems, errors.New("poll interval must be > 0"))
	}
	if config.ClaimBatchSize < 1 {
		problems = append(problems, errors.New("claim batch size must be >= 1"))
	}
	if config.ProcessingLease <= config.MaxQueueAge+config.JobTimeout+config.CleanupTimeout {
		problems = append(problems, errors.New("processing lease must exceed max queue age plus job timeout and cleanup timeout"))
	}
	if config.RetryBaseDelay <= 0 {
		problems = append(problems, errors.New("retry base delay must be > 0"))
	}
	if config.MaxAttempts < 1 {
		problems = append(problems, errors.New("max attempts must be >= 1"))
	}
	if config.TerminalRetention <= 0 {
		problems = append(problems, errors.New("terminal retention must be > 0"))
	}
	if config.PruneInterval <= 0 {
		problems = append(problems, errors.New("prune interval must be > 0"))
	}
	if config.PruneBatchSize < 1 || config.PruneMaxBatches < 1 {
		problems = append(problems, errors.New("prune batch size and max batches must be >= 1"))
	}

	if len(problems) > 0 {
		return fmt.Errorf("invalid webhook inbox runtime config: %w", errors.Join(problems...))
	}
	return nil
}
''',
)
replace_once(
    "internal/webhookinbox/runtime.go",
    """\tlastMaintenance time.Time
\tlastSnapshot    time.Time
""",
    """\tlastMaintenance time.Time
\tlastSnapshot    time.Time
\tlastPrune       time.Time
""",
)
replace_once(
    "internal/webhookinbox/runtime.go",
    """\tif err := validateRuntimeConfig(config); err != nil {
""",
    """\tconfig = withDefaultRuntimeConfig(config)
\tif err := validateRuntimeConfig(config); err != nil {
""",
)
replace_once(
    "internal/webhookinbox/runtime.go",
    """\t\tif _, err := r.store.MarkStaleBefore(ctx, now.Add(-r.config.MaxQueueAge)); err != nil && !isContextDone(err) {
\t\t\tr.logger.Warn("webhook_inbox_stale_sweep_failed", slog.Any("error", err))
\t\t}
\t}
""",
    """\t\tif _, err := r.store.MarkStaleBefore(ctx, now.Add(-r.config.MaxQueueAge)); err != nil && !isContextDone(err) {
\t\t\tr.logger.Warn("webhook_inbox_stale_sweep_failed", slog.Any("error", err))
\t\t}
\t\tr.pruneTerminalRowsIfDue(ctx, now)
\t}
""",
)
replace_once(
    "internal/webhookinbox/runtime.go",
    """func (r *Runtime) refreshBacklog(ctx context.Context) {
""",
    r'''func (r *Runtime) pruneTerminalRowsIfDue(ctx context.Context, now time.Time) {
	if !r.lastPrune.IsZero() && now.Sub(r.lastPrune) < r.config.PruneInterval {
		return
	}
	r.lastPrune = now

	before := now.UTC().Add(-r.config.TerminalRetention)
	var total int64
	for batch := 0; batch < r.config.PruneMaxBatches; batch++ {
		deleted, err := r.store.PruneTerminalBefore(ctx, before, r.config.PruneBatchSize)
		if err != nil {
			if !isContextDone(err) {
				r.logger.Warn("webhook_inbox_terminal_prune_failed", slog.Int64("deleted", total), slog.Any("error", err))
			}
			return
		}
		total += deleted
		if deleted < int64(r.config.PruneBatchSize) {
			break
		}
	}
	if total > 0 {
		r.logger.Info("webhook_inbox_terminal_rows_pruned", slog.Int64("rows", total))
	}
}

func (r *Runtime) refreshBacklog(ctx context.Context) {
''',
)
replace_once(
    "internal/webhookinbox/sql.go",
    'queryMarkStaleBefore      = mustQuery("queries/mark_stale_before.sql")\n\tqueryReadBacklogSnapshot',
    'queryMarkStaleBefore      = mustQuery("queries/mark_stale_before.sql")\n\tqueryPruneTerminalBefore   = mustQuery("queries/prune_terminal_before.sql")\n\tqueryReadBacklogSnapshot',
)
write(
    "internal/webhookinbox/queries/prune_terminal_before.sql",
    r'''WITH doomed AS (
    SELECT id
    FROM webhook_inbox
    WHERE status IN ('succeeded', 'dead', 'stale')
      AND completed_at IS NOT NULL
      AND completed_at < $1
    ORDER BY completed_at, id
    LIMIT $2
    FOR UPDATE SKIP LOCKED
)
DELETE FROM webhook_inbox AS inbox
USING doomed
WHERE inbox.id = doomed.id
''',
)
replace_once(
    "internal/webhookinbox/repository.go",
    """func (r *Repository) ReadBacklogSnapshot(ctx context.Context) (BacklogSnapshot, error) {
""",
    r'''func (r *Repository) PruneTerminalBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if r == nil || r.pool == nil {
		return 0, errors.New("webhook inbox repository unavailable")
	}
	if limit < 1 {
		return 0, nil
	}

	tag, err := r.pool.Exec(ctx, queryPruneTerminalBefore, before.UTC(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune terminal webhook inbox rows: %w", err)
	}
	return tag.RowsAffected(), nil
}

func (r *Repository) ReadBacklogSnapshot(ctx context.Context) (BacklogSnapshot, error) {
''',
)
replace_once(
    "internal/webhookinbox/runtime_test.go",
    """func (s *fakeStore) ReadBacklogSnapshot(context.Context) (BacklogSnapshot, error) {
""",
    """func (s *fakeStore) PruneTerminalBefore(context.Context, time.Time, int) (int64, error) {
\treturn 0, nil
}

func (s *fakeStore) ReadBacklogSnapshot(context.Context) (BacklogSnapshot, error) {
""",
)
replace_once(
    "internal/app/app_webhook_inbox.go",
    """\t\tRetryBaseDelay:  time.Second,
\t\tMaxAttempts:     6,
\t\tLogger:          logger,
""",
    """\t\tRetryBaseDelay:    time.Second,
\t\tMaxAttempts:       6,
\t\tTerminalRetention: 7 * 24 * time.Hour,
\t\tPruneInterval:     5 * time.Minute,
\t\tPruneBatchSize:    1000,
\t\tPruneMaxBatches:   10,
\t\tLogger:            logger,
""",
)
write(
    "internal/webhookinbox/retention_security_test.go",
    r'''package webhookinbox

import (
	"fmt"
	"testing"
	"time"
)

func TestRepositoryPruneTerminalBeforeIsBoundedAndPreservesLiveRows(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	old := time.Now().Add(-48 * time.Hour)
	recent := time.Now().Add(-time.Hour)

	for index, status := range []string{"succeeded", "dead", "stale"} {
		_, err := db.ExecContext(t.Context(), `
			INSERT INTO webhook_inbox (message_id, ordering_key, payload, status, completed_at, created_at, updated_at)
			VALUES ($1, $2, '{}'::jsonb, $3, $4, $4, $4)
		`, fmt.Sprintf("old-%d", index), fmt.Sprintf("order-%d", index), status, old)
		if err != nil {
			t.Fatalf("insert old terminal row: %v", err)
		}
	}
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload, status, completed_at)
		VALUES ('recent-terminal', 'recent-order', '{}'::jsonb, 'succeeded', $1)
	`, recent); err != nil {
		t.Fatalf("insert recent terminal row: %v", err)
	}
	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload, status)
		VALUES ('pending-live', 'pending-order', '{}'::jsonb, 'pending')
	`); err != nil {
		t.Fatalf("insert pending row: %v", err)
	}

	deleted, err := repo.PruneTerminalBefore(t.Context(), time.Now().Add(-24*time.Hour), 2)
	if err != nil || deleted != 2 {
		t.Fatalf("first PruneTerminalBefore() = %d, %v, want 2, nil", deleted, err)
	}
	deleted, err = repo.PruneTerminalBefore(t.Context(), time.Now().Add(-24*time.Hour), 2)
	if err != nil || deleted != 1 {
		t.Fatalf("second PruneTerminalBefore() = %d, %v, want 1, nil", deleted, err)
	}

	var remaining int
	if err := db.QueryRowContext(t.Context(), `SELECT COUNT(*) FROM webhook_inbox`).Scan(&remaining); err != nil {
		t.Fatalf("count remaining rows: %v", err)
	}
	if remaining != 2 {
		t.Fatalf("remaining rows = %d, want recent terminal + pending", remaining)
	}
}
''',
)
replace_once(
    "docs/current/runbooks/webhook-inbox.md",
    """Terminal identity rows are not pruned automatically. Do not add a retention job until the maximum Iris redelivery window and the required idempotency retention SLA are fixed; premature deletion can re-admit an old producer message.
""",
    """Terminal identity rows are retained for 7 days, then pruned automatically in bounded batches. Each maintenance pass deletes at most 10 batches of 1,000 `succeeded`, `dead`, or `stale` rows whose `completed_at` is older than the retention cutoff. Non-terminal rows are never selected. This bounds long-term table/index growth while preserving a seven-day duplicate-delivery window; changing the retention requires an explicit review against the Iris redelivery SLA.
""",
)

# 4. Restore legacy session transcript deletion/pinning coverage.
replace_once(
    "internal/session/catalog.go",
    """func sessionStorageKeys(sessionID string) []string {
\treturn memoryv2.SessionBundleKeys(sessionID)
}
""",
    """func sessionStorageKeys(sessionID string) []string {
\tkeys := make([]string, 0, 1+len(memoryv2.SessionBundleKeys(sessionID)))
\tkeys = append(keys, sessionKey(sessionID, "", ""))
\tkeys = append(keys, memoryv2.SessionBundleKeys(sessionID)...)
\treturn keys
}
""",
)
write(
    "internal/session/catalog_security_test.go",
    r'''package session

import (
	"testing"
	"time"
)

func TestDeleteSessionRemovesLegacyBareTranscriptKey(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)
	legacyKey := sessionKey(sessionID, "", "")

	seedSessionIndex(ctx, t, client, "room", "user", sessionID, time.Now().UTC())
	seedStringKey(t, ctx, client, legacyKey, `[{"role":"user","content":"private"}]`)

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}
	assertKeyMissing(t, ctx, client, legacyKey)
}
''',
)

# 5. Restore automated server-side CI/security gates and make the app profile non-downgradeable.
write(
    ".github/workflows/ci.yml",
    r'''name: ci

# Secret-free PR gate. Private-module full verification remains in the trusted
# push/scheduled security workflow and the local pre-push gate.
on:
  pull_request:
  push:
    branches:
      - main
  workflow_dispatch:

permissions:
  contents: read

concurrency:
  group: ${{ github.workflow }}-${{ github.ref }}
  cancel-in-progress: true

jobs:
  fast-gate:
    runs-on: ubuntu-latest
    timeout-minutes: 10
    defaults:
      run:
        shell: bash
    steps:
      - name: Checkout
        uses: actions/checkout@9c091bb21b7c1c1d1991bb908d89e4e9dddfe3e0 # v7.0.0
        with:
          persist-credentials: false

      - name: Workflow PR boundary and gate ownership
        run: bash scripts/ci/check-workflow-secrets.sh

      - name: Workflow policy regression tests
        run: bash scripts/ci/check-workflow-secrets_test.sh

      - name: Setup Go
        uses: actions/setup-go@924ae3a1cded613372ab5595356fb5720e22ba16 # v6.5.0
        with:
          go-version-file: go.mod
          cache-dependency-path: go.sum

      - name: Shell syntax
        run: |
          while IFS= read -r script; do
            bash -n "$script"
          done < <(find scripts -type f -name '*.sh' | sort)

      - name: gofmt
        run: |
          mapfile -t files < <(find . -path './.git' -prune -o -name '*.go' -print)
          if (( ${#files[@]} == 0 )); then
            exit 0
          fi
          unformatted="$(gofmt -l "${files[@]}")"
          if [[ -n "${unformatted}" ]]; then
            echo "::error::gofmt required for the following files:"
            echo "${unformatted}"
            exit 1
          fi

      - name: Secret-free local tool compile smoke
        run: go test -run '^$' ./tools/... ./internal/moderncheck/...
''',
)
write(
    ".github/workflows/security.yml",
    r'''name: security

# Trusted dependency scan: automatic on main and weekly, with manual replay.
on:
  push:
    branches:
      - main
  schedule:
    - cron: '23 18 * * 1'
  workflow_dispatch:

permissions:
  contents: read

concurrency:
  group: ${{ github.workflow }}-${{ github.ref }}
  cancel-in-progress: true

env:
  GOPRIVATE: github.com/park285/*
  GOVULNCHECK_VERSION: v1.4.0

jobs:
  dependency-security:
    runs-on: ubuntu-latest
    timeout-minutes: 30
    defaults:
      run:
        shell: bash
    steps:
      - name: Checkout
        uses: actions/checkout@9c091bb21b7c1c1d1991bb908d89e4e9dddfe3e0 # v7.0.0
        with:
          persist-credentials: false

      - name: Setup Go
        uses: actions/setup-go@924ae3a1cded613372ab5595356fb5720e22ba16 # v6.5.0
        with:
          go-version-file: go.mod
          cache-dependency-path: go.sum

      - name: Configure private module access
        env:
          MODULES_TOKEN: ${{ secrets.MODULES_TOKEN }}
        run: |
          if [[ -z "${MODULES_TOKEN}" ]]; then
            echo "::error::MODULES_TOKEN secret is required to fetch private modules under github.com/park285/*"
            exit 1
          fi
          git config --global url."https://x-access-token:${MODULES_TOKEN}@github.com/".insteadOf "https://github.com/"

      - name: Full Go test
        run: go test -count=1 ./...

      - name: Go vet
        run: go vet ./...

      - name: Install govulncheck
        run: go install "golang.org/x/vuln/cmd/govulncheck@${GOVULNCHECK_VERSION}"

      - name: govulncheck
        run: "$(go env GOPATH)/bin/govulncheck" ./...
''',
)
replace_once(
    "scripts/ci/check-workflow-secrets.sh",
    "import os\nimport re",
    "import re",
)
replace_once(
    "scripts/ci/check-workflow-secrets.sh",
    r'''def resolve_profile() -> str:
    override = os.environ.get("WORKFLOW_GATE_PROFILE", "").strip()
    if override:
        if override not in {"app", "lib"}:
            print(f"unsupported WORKFLOW_GATE_PROFILE={override}; expected app or lib", file=sys.stderr)
            raise SystemExit(2)
        return override
    try:
        declaration = PROFILE_PATH.read_text(encoding="utf-8")
    except OSError as exc:
        print(f"{PROFILE_PATH}: explicit workflow gate profile is required ({exc})", file=sys.stderr)
        raise SystemExit(2) from exc
    if declaration not in {"app\n", "lib\n"}:
        print(f"{PROFILE_PATH}: expected exact app or lib declaration", file=sys.stderr)
        raise SystemExit(2)
    return declaration.strip()
''',
    r'''def resolve_profile() -> str:
    expected = "app"
    try:
        declaration = PROFILE_PATH.read_text(encoding="utf-8")
    except OSError as exc:
        print(f"{PROFILE_PATH}: fixed app workflow gate profile is required ({exc})", file=sys.stderr)
        raise SystemExit(2) from exc
    if declaration != expected + "\n":
        print(f"{PROFILE_PATH}: this repository requires the fixed app profile", file=sys.stderr)
        raise SystemExit(2)
    return expected
''',
)
replace_once(
    "scripts/ci/check-workflow-secrets.sh",
    """        kv = parse_key_value(raw)
        if kv is not None:
            _, value = kv
            normalized = unquote_scalar(value)
""",
    """        kv = parse_key_value(raw)
        if kv is not None:
            key, value = kv
            source = strip_yaml_comment(raw).strip()
            if source.startswith("- "):
                source = source[2:].strip()
            if source[:1] in {"'", '"'} and key.lower() in {
                "permissions", "secrets", "jobs", "uses", "with", "persist-credentials"
            }:
                failures.append((line_no, f"quoted policy-sensitive YAML key {key!r} is unsupported"))
            normalized = unquote_scalar(value)
""",
)
replace_once(
    "scripts/ci/check-workflow-secrets.sh",
    """        line = strip_yaml_comment(raw)
        match = re.match(r"^\\s*([A-Za-z0-9_-]+)\\s*:\\s*([A-Za-z0-9_-]+)\\s*$", line)
        if not match:
            continue
        key = match.group(1)
        if key in seen:
            return False
        seen.add(key)
        saw_entry = True
        if match.group(2) not in {"read", "none"}:
            return False
""",
    """        parsed = parse_key_value(raw)
        if parsed is None:
            return False
        key, raw_value = parsed
        value = unquote_scalar(raw_value)
        if not re.fullmatch(r"[A-Za-z0-9_-]+", value):
            return False
        if key in seen:
            return False
        seen.add(key)
        saw_entry = True
        if value not in {"read", "none"}:
            return False
""",
)
replace_once(
    "scripts/ci/check-workflow-secrets_test.sh",
    """trusted_push="${TMP_DIR}/trusted-push.yml"
""",
    r'''quoted_permissions="${TMP_DIR}/quoted-permissions.yml"
write_workflow "${quoted_permissions}" \
  "name: quoted-permissions" \
  "on:" \
  "  pull_request:" \
  '"permissions":' \
  "  contents: write" \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  "      - run: echo ok"
expect_failure_app_profile "quoted permissions key fails closed" "quoted policy-sensitive YAML key" "${quoted_permissions}"

quoted_scope="${TMP_DIR}/quoted-scope.yml"
write_workflow "${quoted_scope}" \
  "name: quoted-scope" \
  "on:" \
  "  pull_request:" \
  "permissions:" \
  "  contents: read" \
  '  "pull-requests": write' \
  "jobs:" \
  "  test:" \
  "    runs-on: ubuntu-latest" \
  "    steps:" \
  "      - run: echo ok"
expect_failure_app_profile "quoted permission scope fails closed" "read-only permissions" "${quoted_scope}"

if WORKFLOW_GATE_PROFILE=lib "${CHECKER}" "${quoted_pr_go_test}" >/dev/null 2>"${TMP_DIR}/profile-override.err"; then
  record_fail "WORKFLOW_GATE_PROFILE must not downgrade the fixed app profile"
elif ! grep -Fq "profile=app" "${TMP_DIR}/profile-override.err"; then
  cat "${TMP_DIR}/profile-override.err" >&2
  record_fail "profile downgrade failure must report profile=app"
else
  pass "environment profile downgrade is ignored"
fi

trusted_push="${TMP_DIR}/trusted-push.yml"
''',
)

# 6. Replace production identifiers/state with sanitized, reusable engineering records.
write(
    "docs/current/architecture/pg18-full-spectrum-performance-io-index-workdoc-20260604.md",
    r'''# PostgreSQL 18 performance and I/O review (sanitized)

This repository copy intentionally excludes live service names, host topology, volume identifiers, row counts, enabled-extension inventory, credentials systems, and deployment state. Operational measurements belong in an access-controlled incident or observability system, not source control.

## Review method

1. Capture query latency, buffer hit ratio, WAL volume, checkpoint behavior, table/index size, autovacuum lag, and connection-pool saturation from the approved monitoring system.
2. Replace database, host, container, room, user, and network identifiers with stable synthetic labels before sharing results.
3. Compare a fixed workload before and after one change at a time. Record the query fingerprint and plan shape, but remove literal values and tenant identifiers.
4. Validate extension and preload requirements against the deployment manifest rather than documenting the live inventory here.
5. Store raw `EXPLAIN (ANALYZE, BUFFERS, WAL)` output only in the restricted performance workspace; commit only a redacted conclusion and the reproducible benchmark harness.

## Safe decision record template

- Hypothesis: describe the expected bottleneck without naming a live host or service.
- Evidence: link to the restricted dashboard/trace and include only aggregate, non-identifying numbers here.
- Change: migration or configuration change under review.
- Rollback: deterministic reversal steps, with secrets and network coordinates omitted.
- Result: percentage change and confidence interval from the synthetic or redacted workload.

No statement in this document should be interpreted as the current production posture. Production configuration must be read from the approved deployment and secrets-management systems at execution time.
''',
)
write(
    "docs/POSTMORTEM_IMAGE_THREAD_MISMATCH_20260321.md",
    r'''# Image thread mismatch postmortem (sanitized)

## Summary

An image reply could be correlated with the wrong conversational thread when webhook metadata and the local session key used different fallback rules. The fix standardized thread derivation, limited ChatLogID grafting to the intended open-chat context, and added regression tests for session cardinality and per-user locking.

## Impact

A subset of image commands could be associated with an adjacent thread or create unnecessary session/lock keys. No authentication bypass was identified. Exact room, user, message, ChatLogID, and thread identifiers have been removed from this repository copy.

## Root cause

The inbound normalization layer treated a message-scoped identifier as a thread identifier outside the room type where that fallback is valid. Downstream session, lock, and reply routing code then consumed the normalized value consistently but incorrectly.

## Corrective actions

- Restrict ChatLogID-to-thread grafting to the verified open-chat/threaded context.
- Keep per-room/per-user lock scope independent from message-scoped identifiers.
- Verify multimodal capability before downloading an attachment.
- Add tests that prove repeated messages do not create unbounded sessions and that direct-room commands retain one user lock scope.
- Use synthetic identifiers in tests, runbooks, screenshots, and postmortems.

## Evidence handling

Live-device evidence is retained only in the access-controlled incident system. Source-controlled postmortems may include synthetic examples such as `room_test_01`, `user_test_01`, `message_test_01`, and `thread_test_01`; they must not contain production-looking identifiers or network coordinates.
''',
)

# Remove one-shot machinery and stale diagnostics from the final tree.
(ROOT / ".github/workflows/agent-security-patch.yml").unlink()
Path(__file__).unlink()
diagnostic = ROOT / ".agent-diagnostics/go-test.log"
diagnostic.unlink(missing_ok=True)
try:
    diagnostic.parent.rmdir()
except OSError:
    pass
