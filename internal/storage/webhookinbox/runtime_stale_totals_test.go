package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestRuntimeStaleDiscardCountsCommittedRowsOnce(t *testing.T) {
	for _, path := range []string{"claim", "pool", "sweep"} {
		t.Run(path, func(t *testing.T) {
			repo, db := newTestRepository(t)
			if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{
				Msg: "expired", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "expired"},
			}); err != nil {
				t.Fatal(err)
			}

			claim, err := repo.Claim(t.Context(), 1)
			require.NoError(t, err)
			require.Len(t, claim.Items, 1)

			item := claim.Items[0]

			item.CreatedAt = time.Now().Add(-time.Hour)

			if path == "sweep" {
				statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET status='pending',
					claim_token=NULL,lease_until=NULL,created_at=?2 WHERE id=?1`, item.ID, item.CreatedAt.UnixMilli())
			}

			cfg := testRuntimeConfig()
			runtime := &Runtime{
				store: repo, config: cfg, logger: cfg.Logger,
				outcomes: make(map[workerpool.JobOutcome]uint64), transitions: make(map[TransitionKind]uint64), deadReasons: make(map[DeadReason]uint64),
			}
			discard := func(ctx context.Context) {
				switch path {
				case "claim":
					runtime.submit(ctx, item)
				case "pool":
					runtime.finalize(ctx, item, workerpool.JobOutcomeStale, false)
				case "sweep":
					runtime.sweepStaleRows(ctx, time.Now())
				}
			}

			ctx, cancel := context.WithCancel(t.Context())
			cancel()
			discard(ctx)

			require.Equal(t, workercontract.WorkerTotals{}, runtime.WorkerTotalsSnapshot())

			discard(t.Context())
			discard(t.Context())

			want := workercontract.WorkerTotals{}

			want.Discarded.Stale = 1

			require.Equal(t, want, runtime.WorkerTotalsSnapshot())
			require.EqualValues(t, 1, runtime.Diagnostics().Transitions[TransitionStale])

			var status string

			require.NoError(t, db.Reader().QueryRowContext(t.Context(), `SELECT status FROM iris_webhook_inbox WHERE id=?1`, item.ID).Scan(&status))
			require.Equal(t, testInboxStatusCompleted, status)
		})
	}
}

func TestRuntimePoolStaleFinalizationPreservesDurableEvidence(t *testing.T) {
	for _, state := range []string{"provider_started", "handoff_completed"} {
		t.Run(state, func(t *testing.T) {
			repo, db, item := seedDrawRestartScenario(t, state)
			statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET lease_until=?1 WHERE id=?2`, msAgo(-time.Minute), item.ID)

			cfg := testRuntimeConfig()
			runtime := &Runtime{
				store: repo, config: cfg, logger: cfg.Logger,
				outcomes: make(map[workerpool.JobOutcome]uint64), transitions: make(map[TransitionKind]uint64), deadReasons: make(map[DeadReason]uint64),
			}
			runtime.finalize(t.Context(), item, workerpool.JobOutcomeStale, false)

			if got := runtime.WorkerTotalsSnapshot(); got != (workercontract.WorkerTotals{}) {
				t.Fatalf("durable %s evidence counted as discard or attempt: %+v", state, got)
			}

			kind := TransitionSucceeded

			if state == "provider_started" {
				kind = TransitionDead
			}

			if got := runtime.Diagnostics().Transitions[kind]; got != 1 {
				t.Fatalf("durable %s transition count=%d, want 1", kind, got)
			}
		})
	}
}
