package bot

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type deduplicatingProgressReplier struct {
	stubReplier

	accepted  map[string]types.ReplyCommand
	conflicts int
	sent      chan string
}

func (r *deduplicatingProgressReplier) SendReplyConfirmed(_ context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	select {
	case r.sent <- command.Message:
	default:
	}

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

			replier := &deduplicatingProgressReplier{accepted: make(map[string]types.ReplyCommand), sent: make(chan string, 8)}
			svc := newMinimalServiceWithStreamGen(t, &stubReplier{}, &stubStreamGenerator{})

			svc.irisClient = replier
			svc.streamNotifyFirstDelay = time.Millisecond
			svc.streamNotifySecondDelay = 2 * time.Millisecond

			meta := &types.MessageContext{
				CanonicalMessageID: "message:progress-timeout", RoomID: captureTestRoomID,
				UserID: captureTestUserID, ThreadID: "123", ThreadScope: 1,
			}
			notifier := botanswer.ProgressNotifier{Deps: answerDepsVal(svc)}
			extended := svc.messages.Get("bot.notify.progress_extended")

			// 같은 canonical message의 재진입에도 각 단계의 안내는 한 번만 전달되어야 한다.
			for range 2 {
				_, err := notifier.Run(t.Context(), meta, func() (ai.CompletionResult, error) {
					return ai.CompletionResult{}, awaitSentMessage(replier.sent, extended)
				})
				require.NoError(t, err)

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

// awaitSentMessage는 진행 안내 goroutine이 want 본문을 보낼 때까지 생성 완료를 늦춘다.
func awaitSentMessage(sent <-chan string, want string) error {
	timeout := time.After(time.Second)

	for {
		select {
		case message := <-sent:
			if message == want {
				return nil
			}
		case <-timeout:
			return errors.New("progress notice was not sent")
		}
	}
}
