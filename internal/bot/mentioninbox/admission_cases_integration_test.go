package mentioninbox_test

import (
	"errors"
	"maps"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

const (
	counterRecordStored    = "record:" + mentioninbox.RecordResultStored
	counterRecordDuplicate = "record:" + mentioninbox.RecordResultDuplicate
	counterRecordSkipped   = "record:" + mentioninbox.RecordResultSkipped
	counterResolveExpired  = "resolve:" + mentioninbox.ResolutionExpired
	counterResolveRecent   = "resolve:" + mentioninbox.ResolutionRecentReturn
	counterClaimEmpty      = "claim:" + mentioninbox.ClaimResultEmpty
	counterClaimCreated    = "claim:" + mentioninbox.ClaimResultCreated
	counterClaimActive     = "claim:" + mentioninbox.ClaimResultActiveExists
	counterPolicyUser      = "policy:" + mentioninbox.PolicyPhaseAdmission + ":" + mentioninbox.PolicyScopeUser
)

type admissionCounterRecorder struct {
	counts map[string]int
}

func (recorder *admissionCounterRecorder) ObserveMentionInboxRecord(result string, count int) {
	recorder.counts["record:"+result] += count
}

func (recorder *admissionCounterRecorder) ObserveMentionInboxResolve(reason string, count int) {
	recorder.counts["resolve:"+reason] += count
}

func (recorder *admissionCounterRecorder) ObserveMentionDigestClaim(result string) {
	recorder.counts["claim:"+result]++
}

func (recorder *admissionCounterRecorder) ObserveMentionInboxPolicyBlock(phase, scope string, count int) {
	recorder.counts["policy:"+phase+":"+scope] += count
}

type admissionItemRow struct {
	SourceMessageID string
	TargetUserID    string
	State           string
	Reason          string
	Claimed         bool
}

type admissionClaimRow struct {
	ReturnMessageID string
	TargetUserID    string
	State           string
	Remaining       int
}

type admissionCaseStep struct {
	name       string
	message    *webhook.Message
	admittedAt time.Time
	counters   map[string]int
	items      []admissionItemRow
	claims     []admissionClaimRow
}

// 멘션 없음, 멘션 수집, 중복 재전달, 복귀(만료·최근·due), 활성 claim 존재를 한 흐름으로 지나며
// 단계마다 남는 행 전체와 커밋 후 훅 계수 전체를 고정한다.
func TestAdmissionRecorderKeepsRowsAndHookCountersPerAdmissionCase(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	metrics := &admissionCounterRecorder{counts: make(map[string]int)}
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{
		Enabled:         true,
		DisabledUserIDs: []string{"7001"},
		RecentWindow:    10 * time.Minute,
		Retention:       24 * time.Hour,
	}, metrics)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	steps := admissionCaseSteps(returnedAt)

	for _, step := range steps {
		clear(metrics.counts)
		applyAdmission(t, pool, recorder, step.message, step.admittedAt)

		if !maps.Equal(metrics.counts, step.counters) {
			t.Fatalf("%s: hook counters = %v, want %v", step.name, metrics.counts, step.counters)
		}

		assertAdmissionCaseRows(t, pool, step.name, step.items, step.claims)
	}

	last := steps[len(steps)-1]

	clear(metrics.counts)
	admitReturnWhileClaimIsActive(t, pool, recorder, returnWebhook("return-second", "201", "9001"), returnedAt.Add(30*time.Minute))

	if want := map[string]int{counterClaimActive: 1}; !maps.Equal(metrics.counts, want) {
		t.Fatalf("return while claim is active: hook counters = %v, want %v", metrics.counts, want)
	}

	assertAdmissionCaseRows(t, pool, "return while claim is active", last.items, last.claims)
}

var (
	caseFirstTarget  = admissionItemRow{SourceMessageID: "100", TargetUserID: "9001", State: mentioninbox.ItemStatePending}
	caseSecondTarget = admissionItemRow{SourceMessageID: "100", TargetUserID: "9002", State: mentioninbox.ItemStatePending}
	caseExpired      = admissionItemRow{SourceMessageID: "101", TargetUserID: "9001", State: mentioninbox.ItemStatePending}
	caseRecent       = admissionItemRow{SourceMessageID: "102", TargetUserID: "9001", State: mentioninbox.ItemStatePending}
	caseLate         = admissionItemRow{SourceMessageID: "103", TargetUserID: "9001", State: mentioninbox.ItemStatePending}

	caseClaimedFirstTarget = admissionItemRow{SourceMessageID: "100", TargetUserID: "9001", State: mentioninbox.ItemStateClaimed, Claimed: true}
	caseIgnoredExpired     = admissionItemRow{SourceMessageID: "101", TargetUserID: "9001", State: mentioninbox.ItemStateIgnored, Reason: mentioninbox.ResolutionExpired}
	caseIgnoredRecent      = admissionItemRow{SourceMessageID: "102", TargetUserID: "9001", State: mentioninbox.ItemStateIgnored, Reason: mentioninbox.ResolutionRecentReturn}
)

func admissionCaseSteps(returnedAt time.Time) []admissionCaseStep {
	return append(admissionCaptureSteps(returnedAt), admissionReturnSteps(returnedAt)...)
}

func admissionCaptureSteps(returnedAt time.Time) []admissionCaseStep {
	twoTargets := mentionWebhook("capture-two", "1", "100", "8001", "민수", "9001")

	twoTargets.JSON.Mentions = append(twoTargets.JSON.Mentions, webhook.WebhookMention{UserID: "9002"})

	return []admissionCaseStep{
		{
			name:       "opted-out sender without mention",
			message:    returnWebhook("plain-opted-out", "50", "7001"),
			admittedAt: returnedAt.Add(-3 * time.Hour),
			counters:   map[string]int{counterRecordSkipped: 1, counterPolicyUser: 1},
		},
		{
			name:       "two mentions",
			message:    twoTargets,
			admittedAt: returnedAt.Add(-2 * time.Hour),
			counters:   map[string]int{counterRecordStored: 2, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseFirstTarget, caseSecondTarget},
		},
		{
			name:       "redelivered mentions",
			message:    twoTargets,
			admittedAt: returnedAt.Add(-2 * time.Hour),
			counters:   map[string]int{counterRecordDuplicate: 2, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseFirstTarget, caseSecondTarget},
		},
		{
			name:       "mention older than retention",
			message:    mentionWebhook("capture-expired", "1", "101", "8002", "영희", "9001"),
			admittedAt: returnedAt.Add(-25 * time.Hour),
			counters:   map[string]int{counterRecordStored: 1, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseFirstTarget, caseSecondTarget, caseExpired},
		},
		{
			name:       "mention inside recent window",
			message:    mentionWebhook("capture-recent", "1", "102", "8003", "철수", "9001"),
			admittedAt: returnedAt.Add(-5 * time.Minute),
			counters:   map[string]int{counterRecordStored: 1, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseFirstTarget, caseSecondTarget, caseExpired, caseRecent},
		},
	}
}

func admissionReturnSteps(returnedAt time.Time) []admissionCaseStep {
	activeClaim := []admissionClaimRow{{ReturnMessageID: "200", TargetUserID: "9001", State: mentioninbox.ClaimStatePreparing}}

	return []admissionCaseStep{
		{
			name:       "return with expired, recent and due items",
			message:    returnWebhook("return-first", "200", "9001"),
			admittedAt: returnedAt,
			counters:   map[string]int{counterResolveExpired: 1, counterResolveRecent: 1, counterClaimCreated: 1},
			items:      []admissionItemRow{caseClaimedFirstTarget, caseSecondTarget, caseIgnoredExpired, caseIgnoredRecent},
			claims:     activeClaim,
		},
		{
			name:       "mention while claim is active",
			message:    mentionWebhook("capture-late", "1", "103", "8004", "지수", "9001"),
			admittedAt: returnedAt.Add(time.Minute),
			counters:   map[string]int{counterRecordStored: 1, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseClaimedFirstTarget, caseSecondTarget, caseIgnoredExpired, caseIgnoredRecent, caseLate},
			claims:     activeClaim,
		},
	}
}

// 활성 claim이 있는 복귀는 due 항목을 잠그지 않는다. 잠그면 커밋 전까지 동시 정리 작업의 SKIP LOCKED가
// 그 항목을 건너뛴다.
func admitReturnWhileClaimIsActive(
	t *testing.T,
	pool *pgxpool.Pool,
	recorder *mentioninbox.AdmissionRecorder,
	message *webhook.Message,
	admittedAt time.Time,
) {
	t.Helper()

	tx, err := pool.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin admission transaction: %v", err)
	}

	defer rollbackAdmissionTestTx(t, tx)

	hook, err := recorder.RecordAdmission(t.Context(), tx, message, admittedAt)
	if err != nil {
		t.Fatalf("RecordAdmission() error = %v", err)
	}

	var unlockedPending int

	if err := pool.QueryRow(t.Context(), `
		SELECT count(*)
		FROM (
			SELECT id
			FROM mention_inbox_items
			WHERE target_user_id = '9001' AND state = 'pending'
			FOR UPDATE SKIP LOCKED
		) AS unlocked`).Scan(&unlockedPending); err != nil {
		t.Fatalf("probe pending item locks: %v", err)
	}

	if unlockedPending != 1 {
		t.Fatalf("unlocked pending items during active-claim return = %d, want 1", unlockedPending)
	}

	if err := tx.Commit(t.Context()); err != nil {
		t.Fatalf("commit admission transaction: %v", err)
	}

	hook()
}

func assertAdmissionCaseRows(t *testing.T, pool *pgxpool.Pool, name string, wantItems []admissionItemRow, wantClaims []admissionClaimRow) {
	t.Helper()

	itemRows, err := pool.Query(t.Context(), `
		SELECT source_message_id, target_user_id, state, COALESCE(resolution_reason, ''), claim_id IS NOT NULL
		FROM mention_inbox_items
		ORDER BY source_message_id, target_user_id`)
	if err != nil {
		t.Fatalf("%s: query mention inbox items: %v", name, err)
	}

	items, err := pgx.CollectRows(itemRows, pgx.RowToStructByPos[admissionItemRow])
	if err != nil {
		t.Fatalf("%s: collect mention inbox items: %v", name, err)
	}

	if !slices.Equal(items, wantItems) {
		t.Fatalf("%s: mention inbox items = %+v, want %+v", name, items, wantItems)
	}

	claimRows, err := pool.Query(t.Context(), `
		SELECT return_message_id, target_user_id, state, remaining_count
		FROM mention_digest_claims
		ORDER BY return_message_id`)
	if err != nil {
		t.Fatalf("%s: query mention digest claims: %v", name, err)
	}

	claims, err := pgx.CollectRows(claimRows, pgx.RowToStructByPos[admissionClaimRow])
	if err != nil {
		t.Fatalf("%s: collect mention digest claims: %v", name, err)
	}

	if !slices.Equal(claims, wantClaims) {
		t.Fatalf("%s: mention digest claims = %+v, want %+v", name, claims, wantClaims)
	}
}

// 수락 문장 하나가 실패하면 수락 전체가 실패하고, 같은 트랜잭션을 그대로 롤백할 수 있어야 한다.
func TestAdmissionRecorderFailsWholeAdmissionWhenLockStatementFails(t *testing.T) {
	pool := newMentionInboxTestPool(t)
	metrics := &admissionCounterRecorder{counts: make(map[string]int)}
	recorder := mentioninbox.NewAdmissionRecorder(mentioninbox.Policy{Enabled: true}, metrics)
	admittedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	message := mentionWebhook("capture-blocked", "1", "100", "8001", "민수", "9001")

	holder, err := pool.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin lock holder: %v", err)
	}

	defer rollbackAdmissionTestTx(t, holder)

	if _, holdErr := holder.Exec(t.Context(), "SELECT pg_advisory_xact_lock(hashtextextended($1, 0))", "1\x1f9001"); holdErr != nil {
		t.Fatalf("hold target admission scope: %v", holdErr)
	}

	tx, err := pool.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin admission transaction: %v", err)
	}

	defer rollbackAdmissionTestTx(t, tx)

	if _, timeoutErr := tx.Exec(t.Context(), "SET LOCAL lock_timeout = '50ms'"); timeoutErr != nil {
		t.Fatalf("set lock timeout: %v", timeoutErr)
	}

	hook, err := recorder.RecordAdmission(t.Context(), tx, message, admittedAt)

	pgErr, isPgErr := errors.AsType[*pgconn.PgError](err)
	if hook != nil || !isPgErr || pgErr.Code != "55P03" || !strings.Contains(err.Error(), "lock mention inbox admission scope") {
		t.Fatalf("RecordAdmission() = hook %t, error %v; want lock_not_available from the scope lock", hook != nil, err)
	}

	rollbackAdmissionTestTx(t, tx)
	rollbackAdmissionTestTx(t, holder)

	assertAdmissionCaseRows(t, pool, "failed admission", nil, nil)

	applyAdmission(t, pool, recorder, message, admittedAt)

	if want := map[string]int{counterRecordStored: 1, counterClaimEmpty: 1}; !maps.Equal(metrics.counts, want) {
		t.Fatalf("admission after failure: hook counters = %v, want %v", metrics.counts, want)
	}
}

func rollbackAdmissionTestTx(t *testing.T, tx pgx.Tx) {
	t.Helper()

	if err := pgxdb.Rollback(t.Context(), tx); err != nil {
		t.Errorf("Rollback() error = %v", err)
	}
}
