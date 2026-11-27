package app

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestPruneBeforeReportsDrawOperationBatchIntegration(t *testing.T) {
	for _, state := range []string{"provider_started", "reserved"} {
		t.Run(state, func(t *testing.T) {
			db := newUsageRetentionTestDB(t)
			seedExpiredDrawBatch(t, db, state)

			retention := newUsageRetention(db)

			for batch, want := range []int64{1000, 1, 0} {
				got, err := retention.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), question.MaxPruneBatch)
				if err != nil || got != want {
					t.Fatalf("batch %d progress=%d error=%v, want matched operation count %d", batch+1, got, err, want)
				}
			}

			assertExpiredDrawBatchSettled(t, db, state, "remaining")
		})
	}
}

func TestDrawReconciliationNormalPrunePass(t *testing.T) {
	for _, state := range []string{"provider_started", "reserved"} {
		t.Run(state, func(t *testing.T) {
			db := newUsageRetentionTestDB(t)
			seedExpiredDrawBatch(t, db, state)

			pruner := &question.State{Retention: newUsageRetention(db), RetentionDays: 30, PruneTimeout: 5 * time.Second}
			if err := pruner.ExecutePrunePass(t.Context(), time.Now(), nil, nil); err != nil {
				t.Fatal(err)
			}

			assertExpiredDrawBatchSettled(t, db, state, "normal prune pass remaining")
		})
	}
}

func TestPruneKeepsUnknownDrawUsageAndRefundsUnattemptedReservation(t *testing.T) {
	db := newUsageRetentionTestDB(t)
	now := time.Now()

	statedbtest.Exec(t, db, `INSERT INTO image_quota_usage(user_id,used_date,usage_count)
		VALUES ('started',?1,1), ('unstarted',?1,1)`, retentionQuotaDay(-40))
	statedbtest.Exec(t, db, `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at,created_at,updated_at)
		VALUES ('started','room','started','session','',0,?1,1,4,'provider_started','token-started',?2,?3,?3),
		       ('unstarted','room','unstarted','session','',0,?1,1,4,'reserved','token-unstarted',?2,?3,?3)`,
		retentionQuotaDay(-40), now.Add(-time.Second).UnixMilli(), now.UnixMilli())

	retention := newUsageRetention(db)

	for range 2 {
		if _, err := retention.PruneBefore(t.Context(), time.Now().AddDate(0, 0, -30), 100); err != nil {
			t.Fatal(err)
		}
	}

	for _, tc := range []struct {
		user, state string
		usage       int
	}{
		{user: "started", state: "outcome_unknown", usage: 1},
		{user: "unstarted", state: "released", usage: 0},
	} {
		var (
			state string
			usage int
		)

		if err := db.Reader().QueryRowContext(t.Context(), `SELECT d.state, COALESCE((SELECT sum(q.usage_count) FROM image_quota_usage q WHERE q.user_id=d.user_id),0)
			FROM draw_operations d WHERE d.message_id=?1`, tc.user).Scan(&state, &usage); err != nil {
			t.Fatal(err)
		}

		if state != tc.state || usage != tc.usage {
			t.Fatalf("%s: state=%s usage=%d, want %s/%d", tc.user, state, usage, tc.state, tc.usage)
		}
	}
}

func seedExpiredDrawBatch(t *testing.T, db *statedb.DB, state string) {
	t.Helper()

	now := time.Now()

	statedbtest.Exec(t, db, `INSERT INTO image_quota_usage(user_id,used_date,usage_count)
		VALUES ('batch-user',?1,1001)`, retentionQuotaDay(0))
	statedbtest.Exec(t, db, `WITH RECURSIVE series(n) AS (SELECT 1 UNION ALL SELECT n + 1 FROM series WHERE n < 1001)
		INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at,created_at,updated_at)
		SELECT 'batch:'||n,'room','batch-user','session','',0,?2,1,0,?1,'token:'||n,?3,?4,?4
		FROM series`, state, retentionQuotaDay(0), now.Add(-time.Second).UnixMilli(), now.UnixMilli())
}

func assertExpiredDrawBatchSettled(t *testing.T, db *statedb.DB, state, phase string) {
	t.Helper()

	var active, used int

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT count(*) FROM draw_operations WHERE state IN ('reserved','provider_started')`).Scan(&active); err != nil {
		t.Fatal(err)
	}

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT usage_count FROM image_quota_usage WHERE user_id='batch-user'`).Scan(&used); err != nil {
		t.Fatal(err)
	}

	wantUsed := 1001

	if state == "reserved" {
		wantUsed = 0
	}

	if active != 0 || used != wantUsed {
		t.Fatalf("%s active=%d quota=%d, want 0/%d", phase, active, used, wantUsed)
	}
}
