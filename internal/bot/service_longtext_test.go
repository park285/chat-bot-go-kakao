package bot

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"net/http"
	"strings"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type longTextAnalyticsStub struct {
	summaryThrottleAnalyticsStub

	event iris.RoomEventRecord
	err   error
}

func (s longTextAnalyticsStub) GetRoomUserEventsBefore(context.Context, int64, int64, int, int64) ([]iris.RoomEventRecord, error) {
	return []iris.RoomEventRecord{s.event}, s.err
}

type longTextRoundTrip func(*http.Request) (*http.Response, error)

func (f longTextRoundTrip) RoundTrip(r *http.Request) (*http.Response, error) { return f(r) }

func TestLongQuestionReachesModelOnlyAfterCompleteSourceRestoration(t *testing.T) {
	t.Parallel()

	preview := "!질문 " + strings.Repeat("가", 3995)
	full := preview + strings.Repeat(" 나머지 조건", 4500) + " 마지막 질문을 반드시 확인"

	for _, test := range []struct {
		name           string
		lookupErr      error
		body           string
		wantGeneration bool
	}{
		{name: "full question", body: full, wantGeneration: true},
		{name: "lookup failure", lookupErr: errors.New("unavailable"), body: full},
		{name: "preview only", body: preview},
		{name: "different source", body: "another person's complete text"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			payload, err := jsonv2.Marshal(map[string]any{
				"sourceLogId": int64(100), "rawSourceLogId": int64(50), "sourceGenerationId": int64(3),
				"chatLogId": "log-100", "text": preview, "type": "1", "attachment": fmt.Sprintf(`{"sd":true,"s":%d,"path":"/test/long.txt"}`, len(full)),
			})
			require.NoError(t, err)

			analytics := longTextAnalyticsStub{event: iris.RoomEventRecord{ID: 100, ChatID: 1, UserID: 7, EventType: "1", Payload: string(payload)}, err: test.lookupErr}
			generator := &stubGenerator{reply: structuredAnswerPayload(t, "answer")}
			replier := &stubReplier{}
			sessions := &stubSessionStore{}
			service := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{ChatAnalytics: analytics})
			t.Cleanup(func() { require.NoError(t, service.Close()) })

			service.longText.Client = &http.Client{Transport: longTextRoundTrip(func(*http.Request) (*http.Response, error) {
				return &http.Response{StatusCode: http.StatusOK, Header: http.Header{"Content-Type": []string{"longtext/plain"}}, Body: io.NopCloser(strings.NewReader(test.body))}, nil
			})}

			incoming := &types.IncomingMessage{
				Text: preview, RoomID: "1", UserID: "7", Type: "1", ChatLogID: "log-100",
				SourceLogID: new(int64(100)), RawSourceLogID: new(int64(50)), SourceGenerationID: new(int64(3)), CanonicalMessageID: "long-question",
			}
			service.HandleIncoming(withInlineCommandJobs(t.Context()), incoming)
			require.Equal(t, preview, incoming.Text, "caller-owned webhook must remain unchanged")

			if !test.wantGeneration {
				require.Zero(t, generator.calls)
				require.Equal(t, []string{"long_text_unavailable"}, replier.messages)

				return
			}

			require.Equal(t, 1, generator.calls)
			require.NotEmpty(t, generator.input.Messages)
			require.Equal(t, strings.TrimPrefix(full, "!질문 "), generator.input.Messages[len(generator.input.Messages)-1].Content)
			require.Equal(t, strings.TrimPrefix(full, "!질문 "), sessions.appendedPrompt)
		})
	}
}

func TestLongTextFailurePreservesPendingAnswerRecovery(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "must not regenerate"}
	replier := &stubReplier{}
	service := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	t.Cleanup(func() { require.NoError(t, service.Close()) })

	pending := &auditPendingOutbox{}

	pending.staged.ReplyText = "original pending answer"
	service.questionStatus.Usage = pending

	reports := 0

	service.questionStatus.ReportFailure = func(context.Context) { reports++ }
	service.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text: "!질문 " + strings.Repeat("가", 3995), Type: "1", RoomID: "1", UserID: "7", CanonicalMessageID: "pending-long-question",
	})
	require.Equal(t, 1, reports)
	require.Zero(t, generator.calls)
	require.Empty(t, replier.messages)
	require.Equal(t, "original pending answer", pending.staged.ReplyText)
}
