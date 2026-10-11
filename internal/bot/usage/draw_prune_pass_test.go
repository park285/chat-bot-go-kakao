package usage_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestDrawReconciliationNormalPrunePass(t *testing.T) {
	for _, state := range []string{"provider_started", "reserved"} {
		t.Run(state, func(t *testing.T) {
			db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
			if err := dbmigrate.Apply(t.Context(), db); err != nil {
				t.Fatal(err)
			}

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

			pruner := &question.State{Usage: usage.NewRepository(db), RetentionDays: 30, PruneTimeout: 5 * time.Second}
			if err := pruner.ExecutePrunePass(t.Context(), time.Now(), nil, nil); err != nil {
				t.Fatal(err)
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
				t.Fatalf("normal prune pass remaining active=%d quota=%d, want 0/%d", active, used, wantUsed)
			}
		})
	}
}
