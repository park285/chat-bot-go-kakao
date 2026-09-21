package chatstats

import (
	"context"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type incrementalSummaryAnalytics struct {
	orderingSummaryAnalytics

	requests []iris.QueryRecentMessagesRequest
}

func (a *incrementalSummaryAnalytics) QueryRecentMessages(_ context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	a.requests = append(a.requests, req)

	start := int64(511)

	if req.AfterID != nil {
		start = *req.AfterID + 1
	}

	messages := make([]iris.RecentMessage, 0, req.Limit)
	for id := start; id <= 1510 && len(messages) < req.Limit; id++ {
		messages = append(messages, iris.RecentMessage{SequenceID: id, UserID: 7, Message: "대화", CreatedAt: time.Now().Unix()})
	}

	return &iris.RecentMessagesResponse{Messages: messages}, nil
}

func TestIncrementalSummaryKeepsFirstFullPageAndContinuesWithoutGaps(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: "1", UserID: "7"}
	scope := ScopeFromMeta(meta)
	cursors := NewInMemoryCursorStore()
	require.NoError(t, cursors.Store(t.Context(), scope, 10))

	analytics := &incrementalSummaryAnalytics{}
	controller := Controller{Deps: Deps{Analytics: analytics, Cursors: cursors}}

	first, rebase, err := controller.loadChatSummaryMessages(t.Context(), meta, 1, scope)
	require.NoError(t, err)
	require.False(t, rebase)
	require.Len(t, first, 1000)
	require.Equal(t, int64(11), first[0].SequenceID)
	require.Equal(t, int64(1010), first[len(first)-1].SequenceID)
	require.Len(t, analytics.requests, 1, "full incremental page must not be replaced by latest page")

	require.NoError(t, cursors.Store(t.Context(), scope, maxChatSummaryMessageID(first)))

	second, rebase, err := controller.loadChatSummaryMessages(t.Context(), meta, 1, scope)
	require.NoError(t, err)
	require.False(t, rebase)
	require.Len(t, second, 500)
	require.Equal(t, int64(1011), second[0].SequenceID)
	require.Equal(t, int64(1510), second[len(second)-1].SequenceID)
}
