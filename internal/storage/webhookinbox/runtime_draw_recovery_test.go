package webhookinbox

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

const (
	drawRecoveryCompleted    = "completed"
	drawRecoveryManualReview = "manual_review"
)

type drawRestartScenario struct {
	state string
	inbox string
	draw  string
	used  int
}

func TestRuntimeDrawRestartPastQueueAge(t *testing.T) {
	scenarios := []drawRestartScenario{
		{state: "provider_started", inbox: drawRecoveryManualReview, draw: "outcome_unknown", used: 1},
		{state: "outcome_unknown", inbox: drawRecoveryManualReview, draw: "outcome_unknown", used: 1},
		{state: "reserved", inbox: drawRecoveryCompleted, draw: "released", used: 0},
		{state: "released", inbox: drawRecoveryCompleted, draw: "released", used: 0},
		{state: "handoff_completed", inbox: drawRecoveryCompleted, draw: "handoff_completed", used: 1},
		{state: "failed", inbox: drawRecoveryCompleted, draw: "failed", used: 1},
	}
	for _, scenario := range scenarios {
		t.Run(scenario.state, func(t *testing.T) {
			repo, db, item := seedDrawRestartScenario(t, scenario.state)
			handler := startDrawRestartRuntime(t, repo)
			settlement := waitForDrawRestartSettlement(t, db, item.ID)
			assertDrawRestartSettlement(t, settlement, scenario)

			select {
			case got := <-handler.called:
				t.Fatalf("over-age draw was dispatched again: %+v", got)
			default:
			}
		})
	}
}

func seedDrawRestartScenario(t *testing.T, state string) (*Repository, *pgxpool.Pool, Item) {
	t.Helper()

	repo, db := newTestRepositoryWithPolicy(t, InboxPolicy{Lease: 1920 * time.Second, TerminalRetention: 8 * 24 * time.Hour})
	message := &webhook.Message{Msg: "draw crash evidence", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "draw-crash"}}

	if err := admitTestMessage(t.Context(), t, repo, message); err != nil {
		t.Fatal(err)
	}

	claimed, claimErr := repo.Claim(t.Context(), 1)
	if claimErr != nil || len(claimed.Items) != 1 {
		t.Fatalf("claim=%+v error=%v", claimed, claimErr)
	}

	item := claimed.Items[0]
	// 실제 lease 1920초 > 최대 대기 600초 관계를 유지한 채 재시작 시각을 이동한다.
	if _, err := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET
		created_at=now()-interval '1921 seconds', updated_at=now()-interval '1921 seconds',
		lease_until=now()-interval '1 second' WHERE id=$1`, item.ID); err != nil {
		t.Fatal(err)
	}

	if _, err := db.Exec(t.Context(), `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at,terminal_at)
		VALUES ($1,'room','user','session','',0,current_date,true,0,$2,'draw-token',now()-interval '1 second',
		CASE WHEN $2 IN ('reserved','provider_started') THEN NULL ELSE now() END)`, item.MessageID, state); err != nil {
		t.Fatal(err)
	}

	used := 1

	if state == "released" {
		used = 0
	}

	if _, err := db.Exec(t.Context(), `INSERT INTO image_quota_usage(user_id,used_date,usage_count) VALUES ('user',current_date,$1)`, used); err != nil {
		t.Fatal(err)
	}

	return repo, db, item
}

func startDrawRestartRuntime(t *testing.T, repo *Repository) *recordingHandler {
	t.Helper()

	handler := &recordingHandler{called: make(chan *webhook.Message, 1)}
	config := testRuntimeConfig()

	config.ProcessingLease = 1920 * time.Second
	config.MaxQueueAge = 600 * time.Second

	runtime, err := NewRuntime(t.Context(), repo, handler, config)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	return handler
}

type drawRestartSettlement struct {
	status    string
	payload   string
	drawState string
	used      int
}

func waitForDrawRestartSettlement(t *testing.T, db *pgxpool.Pool, id int64) drawRestartSettlement {
	t.Helper()

	deadline := time.Now().Add(3 * time.Second)

	for {
		var settlement drawRestartSettlement

		err := db.QueryRow(t.Context(), `SELECT i.status,i.payload::text,d.state,q.usage_count
			FROM iris_webhook_inbox i JOIN draw_operations d USING(message_id)
			JOIN image_quota_usage q ON q.user_id=d.user_id AND q.used_date=d.quota_date
			WHERE i.id=$1`, id).Scan(&settlement.status, &settlement.payload, &settlement.drawState, &settlement.used)
		if err != nil {
			t.Fatal(err)
		}

		if settlement.status == drawRecoveryCompleted || settlement.status == drawRecoveryManualReview {
			return settlement
		}

		if time.Now().After(deadline) {
			t.Fatalf("restart did not settle: inbox=%s draw=%s", settlement.status, settlement.drawState)
		}

		time.Sleep(time.Millisecond)
	}
}

func assertDrawRestartSettlement(t *testing.T, got drawRestartSettlement, want drawRestartScenario) {
	t.Helper()

	if got.status != want.inbox || got.drawState != want.draw || got.used != want.used {
		t.Fatalf("restart inbox=%s draw=%s quota=%d, want %s/%s/%d", got.status, got.drawState, got.used, want.inbox, want.draw, want.used)
	}

	if got.payload != "{}" {
		t.Fatalf("restart status=%s: terminal payload must remain redacted", got.status)
	}
}

func TestRuntimeUnknownCanonicalAttemptTotals(t *testing.T) {
	for _, lostClaim := range []bool{false, true} {
		name := "settled"

		if lostClaim {
			name = "settlement_failed"
		}

		t.Run(name, func(t *testing.T) {
			repo, db := newTestRepository(t)
			if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{Msg: "draw", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: name}}); err != nil {
				t.Fatal(err)
			}

			claim, err := repo.Claim(t.Context(), 1)
			if err != nil || len(claim.Items) != 1 {
				t.Fatalf("claim=%+v error=%v", claim, err)
			}

			item := claim.Items[0]

			if lostClaim {
				item.ClaimToken = "stale-claim-token"
			}

			config := testRuntimeConfig()
			runtime := &Runtime{
				store: repo, config: config, logger: config.Logger,
				outcomes: make(map[workerpool.JobOutcome]uint64), transitions: make(map[TransitionKind]uint64), deadReasons: make(map[DeadReason]uint64),
			}
			tracked, tracker := withProcessingTracker(t.Context(), func(outcome workerpool.JobOutcome) {
				runtime.finalizeTracked(t.Context(), item, outcome, true)
			})
			finish := BeginManagedChild(tracked)

			tracker.finishParent(workerpool.JobOutcomeSuccess)
			finish(JobOutcomeUnknown)

			var canonical workercontract.Counters

			canonical.RecordAttempt(workercontract.AttemptOutcomeUnknown)

			if got, want := runtime.WorkerTotalsSnapshot().Attempts, canonical.Snapshot().Attempts; got != want {
				t.Fatalf("canonical attempt totals=%+v, want %+v", got, want)
			}

			var status string

			if queryErr := db.QueryRow(t.Context(), `SELECT status FROM iris_webhook_inbox WHERE id=$1`, item.ID).Scan(&status); queryErr != nil {
				t.Fatal(queryErr)
			}

			wantStatus := drawRecoveryManualReview

			if lostClaim {
				wantStatus = "processing"
			}

			if status != wantStatus {
				t.Fatalf("settlement status=%s, want %s", status, wantStatus)
			}
		})
	}
}
