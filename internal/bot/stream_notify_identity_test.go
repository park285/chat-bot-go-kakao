package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/require"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

// Iris와 같이 같은 ID의 다른 본문을 거절하고 동일 본문의 재전송은 중복으로 확인한다.
type deduplicatingProgressReplier struct {
	stubReplier

	accepted  map[string]types.ReplyCommand
	conflicts int
}

func (r *deduplicatingProgressReplier) SendReplyConfirmed(_ context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if previous, found := r.accepted[command.ClientRequestID]; found {
		if previous != command {
			r.conflicts++

			return irisreply.DeliveryConflict, nil
		}

		return irisreply.DeliveryDuplicate, nil
	}

	r.accepted[command.ClientRequestID] = command

	return irisreply.DeliveryFresh, nil
}

func TestProgressNoticesDoNotSuppressTerminalFailure(t *testing.T) {
	t.Parallel()

	for _, finalizer := range []bool{false, true} {
		name := "generation deadline"

		if finalizer {
			name = "command timeout finalizer"
		}

		t.Run(name, func(t *testing.T) {
			t.Parallel()

			replier := &deduplicatingProgressReplier{accepted: make(map[string]types.ReplyCommand)}
			svc := newMinimalServiceWithStreamGen(t, &stubReplier{}, &stubStreamGenerator{})

			svc.irisClient = replier
			svc.streamNotifyFirstDelay = time.Millisecond
			svc.streamNotifySecondDelay = 2 * time.Millisecond

			meta := &types.MessageContext{
				CanonicalMessageID: "message:progress-timeout", RoomID: captureTestRoomID,
				UserID: captureTestUserID, ThreadID: "123", ThreadScope: 1,
			}
			controller := answerpipeline.Controller{Deps: answerDepsVal(svc)}

			// 같은 canonical message의 재진입에도 각 단계의 안내는 한 번만 전달되어야 한다.
			for range 2 {
				controller.RunStreamNotifiers(t.Context(), meta, make(chan struct{}))

				if finalizer {
					outcome := commandInboxOutcome(t.Context(), svc, "ask", meta, workerpool.JobOutcomeTimeout)
					require.Equal(t, webhookinbox.JobOutcomePermanentFailure, outcome)
				} else {
					svc.handleGenerationError(t.Context(), meta, "question", time.Minute, context.DeadlineExceeded)
				}
			}

			require.Zero(t, replier.conflicts, "progress and failure replies must not reuse an ID for different bodies")
			require.Len(t, replier.accepted, 3)

			messages := make([]string, 0, len(replier.accepted))
			for _, command := range replier.accepted {
				messages = append(messages, command.Message)
				require.Equal(t, meta.RoomID, command.RoomID)
				require.Equal(t, meta.ThreadID, command.ThreadID)
			}

			require.ElementsMatch(t, []string{
				svc.messages.Get("bot.notify.progress"), svc.messages.Get("bot.notify.progress_extended"),
				svc.messages.Get("bot.errors.generation_failed"),
			}, messages)
		})
	}
}
