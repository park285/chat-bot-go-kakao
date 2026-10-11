package usage

import (
	"testing"
	"time"
)

func TestPruneBeforeReportsDrawOperationBatchIntegration(t *testing.T) {
	for _, state := range []string{"provider_started", "reserved"} {
		t.Run(state, func(t *testing.T) {
			db := newUsageTestPool(t)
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

			repo := NewRepository(db)

			for batch, want := range []int64{1000, 1, 0} {
				got, err := repo.PruneBefore(t.Context(), time.Now().Add(-30*24*time.Hour), MaxPruneBatch)
				if err != nil || got != want {
					t.Fatalf("batch %d progress=%d error=%v, want matched operation count %d", batch+1, got, err, want)
				}
			}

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
				t.Fatalf("remaining active=%d quota=%d, want 0/%d", active, used, wantUsed)
			}
		})
	}
}
