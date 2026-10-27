package webhookinbox

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func newDrawRecoveryFixture(t *testing.T) (*Repository, *pgxpool.Pool, Item) {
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
	if _, insertErr := db.Exec(t.Context(), `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at)
		VALUES ($1,'room','user','session','',0,current_date,false,-1,'provider_started','draw-token',now()-interval '1 second')`, item.MessageID); insertErr != nil {
		t.Fatal(insertErr)
	}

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
	// maintenance와 claim 사이에 만료된 행도 실제 submit의 나이 검사에서 처리한다.
	runtime.submit(t.Context(), item, time.Now())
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
	if _, err := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET status='pending',claim_token=NULL,lease_until=NULL,
		created_at=now()-interval '1 hour' WHERE id=$1`, item.ID); err != nil {
		t.Fatal(err)
	}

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
	lockQuery string
}

func TestDrawRecoverySkipsLiveAndLockedClaims(t *testing.T) {
	scenarios := []drawRecoveryBlockScenario{
		{name: "inbox_live", inboxLive: true},
		{name: "draw_live", drawLive: true},
		{name: "draw_locked", lockQuery: `SELECT message_id FROM draw_operations FOR UPDATE`},
		{name: "inbox_locked", lockQuery: `SELECT message_id FROM iris_webhook_inbox FOR UPDATE`},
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

func prepareDrawRecoveryBlock(t *testing.T, db *pgxpool.Pool, id int64, scenario drawRecoveryBlockScenario) {
	t.Helper()

	if !scenario.inboxLive {
		if _, err := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET lease_until=now()-interval '1 second' WHERE id=$1`, id); err != nil {
			t.Fatal(err)
		}
	}

	if scenario.drawLive {
		if _, err := db.Exec(t.Context(), `UPDATE draw_operations SET claim_expires_at=now()+interval '1 hour'`); err != nil {
			t.Fatal(err)
		}
	}

	if scenario.lockQuery != "" {
		tx := beginDrawRecoveryTransaction(t, db)
		if _, err := tx.Exec(t.Context(), scenario.lockQuery); err != nil {
			t.Fatal(err)
		}
	}
}

func beginDrawRecoveryTransaction(t *testing.T, db *pgxpool.Pool) pgx.Tx {
	t.Helper()

	tx, err := db.Begin(t.Context())
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		if rollbackErr := pgxdb.Rollback(t.Context(), tx); rollbackErr != nil {
			t.Errorf("rollback draw recovery transaction: %v", rollbackErr)
		}
	})

	return tx
}

func TestDrawStaleClaimRejectsFormerOwner(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	if _, err := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET claim_token='replacement' WHERE id=$1`, item.ID); err != nil {
		t.Fatal(err)
	}

	if _, err := repo.MarkStaleClaim(t.Context(), item); !errors.Is(err, ErrClaimLost) {
		t.Fatalf("stale owner error=%v, want claim lost", err)
	}

	assertDrawRecoveryState(t, db, "processing", "provider_started")
}

func TestDrawRecoveryPreservesConcurrentTerminalSettlement(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	if _, err := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET lease_until=now()-interval '1 second' WHERE id=$1`, item.ID); err != nil {
		t.Fatal(err)
	}

	tx := beginDrawRecoveryTransaction(t, db)
	if _, err := tx.Exec(t.Context(), `UPDATE draw_operations SET state='handoff_completed',terminal_at=now() WHERE message_id=$1`, item.MessageID); err != nil {
		t.Fatal(err)
	}

	result, err := repo.RecoverExpiredClaims(t.Context(), time.Now(), 6, 10)
	if err != nil || result.count() != 0 {
		t.Fatalf("recovery while settling=%+v error=%v", result, err)
	}

	if commitErr := tx.Commit(t.Context()); commitErr != nil {
		t.Fatal(commitErr)
	}

	result, err = repo.RecoverExpiredClaims(t.Context(), time.Now(), 6, 10)
	if err != nil || result.Completed != 1 {
		t.Fatalf("recovery after settlement=%+v error=%v", result, err)
	}

	assertDrawRecoveryState(t, db, drawRecoveryCompleted, "handoff_completed")
}

func TestDrawRecoveryRollsBackWithoutMetadata(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	if _, err := db.Exec(t.Context(), `DELETE FROM chatbot_webhook_inbox_metadata WHERE inbox_id=$1`, item.ID); err != nil {
		t.Fatal(err)
	}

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

	if _, err := db.Exec(t.Context(), `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at)
		VALUES ($1,'room','user','session','',0,current_date,true,0,'reserved','reserved-token',now()-interval '1 second')`,
		claims.Items[0].MessageID); err != nil {
		t.Fatal(err)
	}

	if _, err := db.Exec(t.Context(), `
		INSERT INTO image_quota_usage(user_id,used_date,usage_count) VALUES ('user',current_date,1);
		UPDATE iris_webhook_inbox SET lease_until=now()-interval '1 second';
		UPDATE chatbot_webhook_inbox_metadata SET last_error='before recovery',retry_scheduled=false`); err != nil {
		t.Fatal(err)
	}

	// pending metadata가 먼저 갱신된 뒤 unknown metadata 누락으로 전체 batch를 되돌려야 한다.
	if _, err := db.Exec(t.Context(), `DELETE FROM chatbot_webhook_inbox_metadata WHERE inbox_id=$1`, unknown.ID); err != nil {
		t.Fatal(err)
	}

	snapshot := func() string {
		t.Helper()

		var state string

		if err := db.QueryRow(t.Context(), `SELECT jsonb_agg(jsonb_build_object(
			'inbox',to_jsonb(i),'draw',to_jsonb(d),'metadata',to_jsonb(m),'quota',to_jsonb(q)) ORDER BY i.id)::text
			FROM iris_webhook_inbox i JOIN draw_operations d USING(message_id)
			LEFT JOIN chatbot_webhook_inbox_metadata m ON m.inbox_id=i.id
			JOIN image_quota_usage q ON q.user_id=d.user_id AND q.used_date=d.quota_date`).Scan(&state); err != nil {
			t.Fatal(err)
		}

		return state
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

func assertDrawRecoveryState(t *testing.T, db *pgxpool.Pool, inboxState, drawState string) {
	t.Helper()

	var inbox, draw string

	if err := db.QueryRow(t.Context(), `SELECT i.status,d.state FROM iris_webhook_inbox i JOIN draw_operations d USING(message_id)`).Scan(&inbox, &draw); err != nil {
		t.Fatal(err)
	}

	if inbox != inboxState || draw != drawState {
		t.Fatalf("inbox=%s draw=%s, want %s/%s", inbox, draw, inboxState, drawState)
	}
}

func TestDrawRecoveryDoesNotRaceManualResolutionOrPrune(t *testing.T) {
	t.Parallel()

	repo, db, item := newDrawRecoveryFixture(t)
	if _, err := repo.MarkRetry(t.Context(), item, string(JobOutcomeUnknown), time.Now(), 6); err != nil {
		t.Fatal(err)
	}

	if _, err := db.Exec(t.Context(), `UPDATE draw_operations SET state='outcome_unknown',terminal_at=now();
		UPDATE iris_webhook_inbox SET terminal_at=now()-interval '8 days'`); err != nil {
		t.Fatal(err)
	}

	tx := beginDrawRecoveryTransaction(t, db)
	if _, err := tx.Exec(t.Context(), `SELECT id FROM iris_webhook_inbox FOR UPDATE`); err != nil {
		t.Fatal(err)
	}

	if _, err := tx.Exec(t.Context(), `UPDATE chatbot_webhook_inbox_metadata
		SET resolved_at=now(),resolved_by='operator',resolution_disposition='closed_without_replay' WHERE inbox_id=$1`, item.ID); err != nil {
		t.Fatal(err)
	}

	if result, err := repo.RecoverExpiredClaims(t.Context(), time.Now(), 6, 10); err != nil || result.count() != 0 {
		t.Fatalf("recovery during manual resolution=%+v error=%v", result, err)
	}

	if result, err := repo.MarkStaleBefore(t.Context(), time.Now(), 10); err != nil || result.count() != 0 {
		t.Fatalf("sweep during manual resolution=%+v error=%v", result, err)
	}

	if n, err := repo.PruneTerminalBefore(t.Context(), time.Now(), 10); err != nil || n != 0 {
		t.Fatalf("prune during manual resolution=%d error=%v", n, err)
	}

	if err := tx.Commit(t.Context()); err != nil {
		t.Fatal(err)
	}

	assertDrawRecoveryState(t, db, "manual_review", "outcome_unknown")

	if n, err := repo.PruneTerminalBefore(t.Context(), time.Now(), 10); err != nil || n != 1 {
		t.Fatalf("prune after resolution=%d error=%v", n, err)
	}

	var state string

	if err := db.QueryRow(t.Context(), `SELECT state FROM draw_operations WHERE message_id=$1`, item.MessageID).Scan(&state); err != nil || state != "outcome_unknown" {
		t.Fatalf("retained draw receipt=%s error=%v", state, err)
	}
}
