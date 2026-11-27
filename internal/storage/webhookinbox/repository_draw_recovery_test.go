package webhookinbox

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func newDrawRecoveryFixture(t *testing.T) (*Repository, *statedb.DB, Item) {
	t.Helper()

	repo, db := newTestRepository(t)
	if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{Msg: "draw", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "draw-recovery"}}); err != nil {
		t.Fatal(err)
	}

	claim, err := repo.Claim(t.Context(), 1)
	if err != nil || len(claim.Items) != 1 {
		t.Fatalf("claim=%+v error=%v", claim, err)
	}

	item := claim.Items[0]
	insertTestDraw(t, db, item.MessageID, "provider_started", false, -1)

	return repo, db, item
}

func TestRuntimeDrawStaleClaimUsesDurableEvidence(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)

	item.CreatedAt = time.Now().Add(-time.Hour)

	config := testRuntimeConfig()
	runtime := &Runtime{
		store: repo, config: config, logger: config.Logger,
		outcomes: make(map[workerpool.JobOutcome]uint64), transitions: make(map[TransitionKind]uint64), deadReasons: make(map[DeadReason]uint64),
	}
	runtime.submit(t.Context(), item)
	assertDrawRecoveryState(t, db, "manual_review", "outcome_unknown")

	if got := runtime.Diagnostics().DeadReasons[DeadReasonUnknown]; got != 1 {
		t.Fatalf("unknown transition count=%d, want 1", got)
	}

	if got := runtime.WorkerTotalsSnapshot().Discarded.Stale; got != 0 {
		t.Fatalf("unknown recovery credited %d stale discards", got)
	}
}

func TestDrawPendingStaleSweepUsesDurableEvidence(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET status='pending',claim_token=NULL,lease_until=NULL,
		created_at=?1 WHERE id=?2`, msAgo(time.Hour), item.ID)

	config := testRuntimeConfig()
	runtime := &Runtime{
		store: repo, config: config, logger: config.Logger,
		outcomes: make(map[workerpool.JobOutcome]uint64), transitions: make(map[TransitionKind]uint64), deadReasons: make(map[DeadReason]uint64),
	}
	runtime.sweepStaleRows(t.Context(), time.Now())

	diagnostics := runtime.Diagnostics()
	if diagnostics.DeadReasons[DeadReasonUnknown] != 1 || diagnostics.Transitions[TransitionStale] != 0 {
		t.Fatalf("sweep diagnostics=%+v, want unknown rather than stale", diagnostics)
	}

	if got := runtime.WorkerTotalsSnapshot().Discarded.Stale; got != 0 {
		t.Fatalf("unknown sweep credited %d stale discards", got)
	}

	assertDrawRecoveryState(t, db, "manual_review", "outcome_unknown")
}

type drawRecoveryBlockScenario struct {
	name      string
	inboxLive bool
	drawLive  bool
}

func TestDrawRecoverySkipsLiveClaims(t *testing.T) {
	scenarios := []drawRecoveryBlockScenario{
		{name: "inbox_live", inboxLive: true},
		{name: "draw_live", drawLive: true},
	}
	for _, scenario := range scenarios {
		t.Run(scenario.name, func(t *testing.T) {
			repo, db, item := newDrawRecoveryFixture(t)
			prepareDrawRecoveryBlock(t, db, item.ID, scenario)

			result, err := repo.RecoverExpiredClaims(t.Context(), time.Now(), 6, 10)
			if err != nil || result.count() != 0 {
				t.Fatalf("recovery=%+v error=%v, want untouched claim", result, err)
			}

			assertDrawRecoveryState(t, db, "processing", "provider_started")
		})
	}
}

func prepareDrawRecoveryBlock(t *testing.T, db *statedb.DB, id int64, scenario drawRecoveryBlockScenario) {
	t.Helper()

	if !scenario.inboxLive {
		statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET lease_until=?1 WHERE id=?2`, msAgo(time.Second), id)
	}

	if scenario.drawLive {
		statedbtest.Exec(t, db, `UPDATE draw_operations SET claim_expires_at=?1`, msAgo(-time.Hour))
	}
}

func insertTestDraw(t *testing.T, db *statedb.DB, messageID, state string, charged bool, remaining int) {
	t.Helper()

	now := time.Now()

	var terminalAt any

	if state != "reserved" && state != "provider_started" {
		terminalAt = now.UnixMilli()
	}

	statedbtest.Exec(t, db, `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at,created_at,updated_at,terminal_at)
		VALUES (?1,'room','user','session','',0,?2,?3,?4,?5,'draw-token',?6,?7,?7,?8)`,
		messageID, testQuotaDate(), charged, remaining, state, now.Add(-time.Second).UnixMilli(), now.UnixMilli(), terminalAt)
}

func testQuotaDate() string {
	return time.Now().Format(time.DateOnly)
}

func TestDrawStaleClaimRejectsFormerOwner(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET claim_token='replacement' WHERE id=?1`, item.ID)

	if _, err := repo.MarkStaleClaim(t.Context(), item); !errors.Is(err, ErrClaimLost) {
		t.Fatalf("stale owner error=%v, want claim lost", err)
	}

	assertDrawRecoveryState(t, db, "processing", "provider_started")
}

func TestDrawRecoveryCompletesAfterTerminalSettlement(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET lease_until=?1 WHERE id=?2`, msAgo(time.Second), item.ID)
	statedbtest.Exec(t, db, `UPDATE draw_operations SET state='handoff_completed',terminal_at=?1 WHERE message_id=?2`, time.Now().UnixMilli(), item.MessageID)

	result, err := repo.RecoverExpiredClaims(t.Context(), time.Now(), 6, 10)
	if err != nil || result.Completed != 1 {
		t.Fatalf("recovery after settlement=%+v error=%v", result, err)
	}

	assertDrawRecoveryState(t, db, testInboxStatusCompleted, "handoff_completed")
}

func TestDrawRecoveryRollsBackWithoutMetadata(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	statedbtest.Exec(t, db, `DELETE FROM chatbot_webhook_inbox_metadata WHERE inbox_id=?1`, item.ID)

	if _, err := repo.MarkStaleClaim(t.Context(), item); err == nil {
		t.Fatal("missing metadata must roll back inbox and draw transitions")
	}

	assertDrawRecoveryState(t, db, "processing", "provider_started")
}

func TestDrawRecoveryBatchRollsBackRefundAndEarlierMetadataGroup(t *testing.T) {
	t.Parallel()

	repo, db, unknown := newDrawRecoveryFixture(t)
	if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{
		Msg: "reserved draw", Room: testInboxRoom + "-retry",
		JSON: &webhook.MessageJSON{MessageID: "draw-recovery-reserved"},
	}); err != nil {
		t.Fatal(err)
	}

	claims, claimErr := repo.Claim(t.Context(), 1)
	if claimErr != nil || len(claims.Items) != 1 {
		t.Fatalf("claim=%+v error=%v", claims, claimErr)
	}

	insertTestDraw(t, db, claims.Items[0].MessageID, "reserved", true, 0)
	statedbtest.Exec(t, db, `INSERT INTO image_quota_usage(user_id,used_date,usage_count) VALUES ('user',?1,1)`, testQuotaDate())
	statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET lease_until=?1`, msAgo(time.Second))
	statedbtest.Exec(t, db, `UPDATE chatbot_webhook_inbox_metadata SET last_error='before recovery',retry_scheduled=0`)
	statedbtest.Exec(t, db, `DELETE FROM chatbot_webhook_inbox_metadata WHERE inbox_id=?1`, unknown.ID)

	snapshot := func() string {
		t.Helper()

		//nolint:unqueryvet // whole-row snapshot must observe every column recovery could rewrite
		return querySnapshot(t, db, `SELECT i.*, d.*, m.*, q.*
			FROM iris_webhook_inbox i JOIN draw_operations d USING(message_id)
			LEFT JOIN chatbot_webhook_inbox_metadata m ON m.inbox_id=i.id
			JOIN image_quota_usage q ON q.user_id=d.user_id AND q.used_date=d.quota_date
			ORDER BY i.id`)
	}
	before := snapshot()

	result, err := repo.RecoverExpiredClaims(t.Context(), time.Now(), 6, 10)
	if err == nil || !strings.Contains(err.Error(), "metadata missing") || result != (RecoveryResult{}) {
		t.Fatalf("missing metadata recovery=%+v error=%v, want empty result and metadata rollback error", result, err)
	}

	if after := snapshot(); after != before {
		t.Fatal("failed batch changed inbox snapshots, draw receipts, quota, or earlier metadata group")
	}
}

func assertDrawRecoveryState(t *testing.T, db *statedb.DB, inboxState, drawState string) {
	t.Helper()

	var inbox, draw string

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT i.status,d.state FROM iris_webhook_inbox i JOIN draw_operations d USING(message_id)`).Scan(&inbox, &draw); err != nil {
		t.Fatal(err)
	}

	if inbox != inboxState || draw != drawState {
		t.Fatalf("inbox=%s draw=%s, want %s/%s", inbox, draw, inboxState, drawState)
	}
}

func TestDrawRecoveryLeavesManualResolutionToPrune(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	if _, err := repo.MarkRetry(t.Context(), item, string(JobOutcomeUnknown), time.Now(), 6); err != nil {
		t.Fatal(err)
	}

	statedbtest.Exec(t, db, `UPDATE draw_operations SET state='outcome_unknown',terminal_at=?1`, time.Now().UnixMilli())
	statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET terminal_at=?1`, msAgo(8*24*time.Hour))
	statedbtest.Exec(t, db, `UPDATE chatbot_webhook_inbox_metadata
		SET resolved_at=?1,resolved_by='operator',resolution_disposition='closed_without_replay' WHERE inbox_id=?2`, time.Now().UnixMilli(), item.ID)

	if result, err := repo.RecoverExpiredClaims(t.Context(), time.Now(), 6, 10); err != nil || result.count() != 0 {
		t.Fatalf("recovery after manual resolution=%+v error=%v", result, err)
	}

	if result, err := repo.MarkStaleBefore(t.Context(), time.Now(), 10); err != nil || result.count() != 0 {
		t.Fatalf("sweep after manual resolution=%+v error=%v", result, err)
	}

	assertDrawRecoveryState(t, db, "manual_review", "outcome_unknown")

	if n, err := repo.PruneTerminalBefore(t.Context(), time.Now(), 10); err != nil || n != 1 {
		t.Fatalf("prune after resolution=%d error=%v", n, err)
	}

	var state string

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT state FROM draw_operations WHERE message_id=?1`, item.MessageID).Scan(&state); err != nil || state != "outcome_unknown" {
		t.Fatalf("retained draw receipt=%s error=%v", state, err)
	}
}
