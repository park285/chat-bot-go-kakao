package webhookinbox

import (
	"fmt"
	"log/slog"
	"testing"
	"testing/synctest"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func TestRuntimeFinalizeSettlesBeforeAQueuedWrite(t *testing.T) {
	synctest.Test(t, func(t *testing.T) {
		repo, db := newTestRepository(t)
		message := &webhook.Message{Msg: testInboxMessage, Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "priority-settle"}}
		require.NoError(t, admitTestMessage(t.Context(), t, repo, message))

		claimed, err := repo.Claim(t.Context(), 1)
		require.NoError(t, err)
		require.Len(t, claimed.Items, 1)

		item := claimed.Items[0]
		held, unblock, holder := make(chan struct{}), make(chan struct{}), make(chan error, 1)

		go func() {
			holder <- statedb.Write(t.Context(), db, func(*statedb.Tx) error {
				close(held)
				<-unblock

				return nil
			})
		}()

		<-held

		observed, queued := make(chan string, 1), make(chan error, 1)

		go func() {
			queued <- statedb.Write(t.Context(), db, func(tx *statedb.Tx) error {
				var status string

				scanErr := tx.QueryRowContext(t.Context(), "SELECT status FROM iris_webhook_inbox WHERE id = ?1", item.ID).Scan(&status)
				observed <- status

				if scanErr != nil {
					return fmt.Errorf("read queued inbox status: %w", scanErr)
				}

				return nil
			})
		}()

		synctest.Wait()

		runtime := &Runtime{
			store: repo, config: testRuntimeConfig(), logger: slog.New(slog.DiscardHandler),
			outcomes: map[workerpool.JobOutcome]uint64{}, transitions: map[TransitionKind]uint64{}, deadReasons: map[DeadReason]uint64{},
		}
		settled := make(chan struct{})

		go func() {
			runtime.finalize(t.Context(), item, workerpool.JobOutcomeSuccess, true)
			close(settled)
		}()

		synctest.Wait()
		close(unblock)
		require.NoError(t, <-holder)
		<-settled
		require.NoError(t, <-queued)
		require.Equal(t, "completed", <-observed, "the inbox settlement must commit before the queued normal write")
		require.Equal(t, uint64(1), runtime.outcomes[workerpool.JobOutcomeSuccess])
	})
}
