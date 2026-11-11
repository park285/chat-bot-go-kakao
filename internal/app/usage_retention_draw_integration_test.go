package app

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
)

func TestPruneBeforeReportsDrawOperationBatchIntegration(t *testing.T) {
	for _, state := range []string{"provider_started", "reserved"} {
		t.Run(state, func(t *testing.T) {
			db := newUsageRetentionTestPool(t)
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
			db := newUsageRetentionTestPool(t)
			seedExpiredDrawBatch(t, db, state)

			pruner := &question.State{Retention: newUsageRetention(db), RetentionDays: 30, PruneTimeout: 5 * time.Second}
			if err := pruner.ExecutePrunePass(t.Context(), time.Now(), nil, nil); err != nil {
				t.Fatal(err)
			}

			assertExpiredDrawBatchSettled(t, db, state, "normal prune pass remaining")
		})
	}
}

// 보존 기간이 지난 날짜라도 결과 불명 draw가 참조하는 사용량은 남고, 시도하지 않은 예약은 환불된다.
func TestPruneKeepsUnknownDrawUsageAndRefundsUnattemptedReservation(t *testing.T) {
	db := newUsageRetentionTestPool(t)

	if _, err := db.Exec(t.Context(), `INSERT INTO image_quota_usage(user_id,used_date,usage_count)
		VALUES ('started',current_date-40,1), ('unstarted',current_date-40,1)`); err != nil {
		t.Fatal(err)
	}

	if _, err := db.Exec(t.Context(), `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at)
		VALUES ('started','room','started','session','',0,current_date-40,true,4,'provider_started','token-started',now()-interval '1 second'),
		       ('unstarted','room','unstarted','session','',0,current_date-40,true,4,'reserved','token-unstarted',now()-interval '1 second')`); err != nil {
		t.Fatal(err)
	}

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

		if err := db.QueryRow(t.Context(), `SELECT d.state, COALESCE((SELECT sum(q.usage_count) FROM image_quota_usage q WHERE q.user_id=d.user_id),0)
			FROM draw_operations d WHERE d.message_id=$1`, tc.user).Scan(&state, &usage); err != nil {
			t.Fatal(err)
		}

		if state != tc.state || usage != tc.usage {
			t.Fatalf("%s: state=%s usage=%d, want %s/%d", tc.user, state, usage, tc.state, tc.usage)
		}
	}
}

func seedExpiredDrawBatch(t *testing.T, db *pgxpool.Pool, state string) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `INSERT INTO image_quota_usage(user_id,used_date,usage_count)
		VALUES ('batch-user',current_date,1001)`); err != nil {
		t.Fatal(err)
	}

	if _, err := db.Exec(t.Context(), `INSERT INTO draw_operations
		(message_id,room_id,user_id,session_id,thread_id,thread_scope,quota_date,charged,remaining,state,claim_token,claim_expires_at)
		SELECT 'batch:'||n,'room','batch-user','session','',0,current_date,true,0,$1,'token:'||n,now()-interval '1 second'
		FROM generate_series(1,1001) n`, state); err != nil {
		t.Fatal(err)
	}
}

func assertExpiredDrawBatchSettled(t *testing.T, db *pgxpool.Pool, state, phase string) {
	t.Helper()

	var active, used int

	if err := db.QueryRow(t.Context(), `SELECT count(*) FROM draw_operations WHERE state IN ('reserved','provider_started')`).Scan(&active); err != nil {
		t.Fatal(err)
	}

	if err := db.QueryRow(t.Context(), `SELECT usage_count FROM image_quota_usage WHERE user_id='batch-user'`).Scan(&used); err != nil {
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
