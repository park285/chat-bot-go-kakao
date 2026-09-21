package bot

import (
	"context"
	"errors"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// 실제 Iris처럼 같은 요청 ID의 다른 본문을 거절하며, 테스트 중 외부 발송은 하지 않는다.
type summaryDeduplicatingReplier struct {
	accepted       map[string]types.ReplyCommand
	delivered      []types.ReplyCommand
	conflicts      int
	rejectTerminal bool
}

func (r *summaryDeduplicatingReplier) SendReplyConfirmed(_ context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if r.rejectTerminal && len(r.delivered) > 0 {
		return irisreply.DeliveryUnknown, errors.New("terminal delivery unconfirmed")
	}

	if previous, exists := r.accepted[command.ClientRequestID]; exists {
		if previous != command {
			r.conflicts++
			return irisreply.DeliveryConflict, nil
		}

		return irisreply.DeliveryDuplicate, nil
	}

	r.accepted[command.ClientRequestID] = command
	r.delivered = append(r.delivered, command)

	return irisreply.DeliveryFresh, nil
}

type summaryDeliveryAnalytics struct {
	summaryThrottleAnalyticsStub

	messages []iris.RecentMessage
}

func (a summaryDeliveryAnalytics) QueryRecentMessages(context.Context, iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	return &iris.RecentMessagesResponse{Messages: a.messages}, nil
}

func TestSummaryProgressDoesNotConsumeTerminalReplyIdentity(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name           string
		empty          bool
		generationErr  error
		want           string
		wantCursor     bool
		rejectTerminal bool
	}{
		{name: "summary", want: "요약 결과", wantCursor: true},
		{name: "empty", empty: true, want: "chat_summary_empty"},
		{name: "generation failure", generationErr: errors.New("provider unavailable"), want: "generation_failed"},
		{name: "unconfirmed final", rejectTerminal: true},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			replier := &summaryDeduplicatingReplier{accepted: make(map[string]types.ReplyCommand), rejectTerminal: test.rejectTerminal}
			generator := &stubGenerator{reply: "요약 결과", err: test.generationErr}
			analytics := summaryDeliveryAnalytics{}

			if !test.empty {
				analytics.messages = []iris.RecentMessage{{SequenceID: 10, UserID: 7, Message: "대화 원문", CreatedAt: time.Now().Unix()}}
			}

			cursors := chatstats.NewInMemoryCursorStore()
			service := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{
				ChatAnalytics: analytics, ChatSummaryCursorStore: cursors,
			})
			t.Cleanup(func() { require.NoError(t, service.Close()) })

			queue := &summaryRecordingQueue{}

			service.chatSummaryPool = queue

			meta := &types.MessageContext{RoomID: "1", UserID: "7", CanonicalMessageID: "summary-delivery"}
			service.controllers.chatStats.HandleChatSummaryCommand(t.Context(), meta, parse.ParsedCommand{}, nil)
			require.Len(t, queue.tasks, 1)

			job := queue.tasks[0]
			job.Run(job.Context)
			job.Finalize(t.Context(), workerpool.JobOutcomeSuccess)

			require.Zero(t, replier.conflicts)

			_, found, err := cursors.Load(t.Context(), chatstats.ScopeFromMeta(meta))
			require.NoError(t, err)
			require.Equal(t, test.wantCursor, found)

			if test.rejectTerminal {
				require.Len(t, replier.delivered, 1)

				return
			}

			require.Len(t, replier.delivered, 2)
			require.Equal(t, "chat_summary_progress", replier.delivered[0].Message)
			require.Contains(t, replier.delivered[1].Message, test.want)
			require.NotEmpty(t, replier.delivered[0].ClientRequestID)
			require.NotEqual(t, replier.delivered[0].ClientRequestID, replier.delivered[1].ClientRequestID)
		})
	}
}
