package usage

import (
	"testing"
	"time"
)

// 보존 기간이 지난 날짜라도 결과 불명 draw가 참조하는 사용량은 남고, 시도하지 않은 예약은 환불된다.
func TestPruneKeepsUnknownDrawUsageAndRefundsUnattemptedReservation(t *testing.T) {
	db := newUsageTestPool(t)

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

	repo := NewRepository(db)

	for range 2 {
		if _, err := repo.PruneBefore(t.Context(), time.Now().AddDate(0, 0, -30), 100); err != nil {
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
